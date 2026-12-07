#!/usr/bin/env bash
# Rebuild MessengerLM on the v1.0.0-vault base with the Cube dissolve extension.
#
# Inputs
#   SRC_APK        MessengerLM-1.0.0-vault-panic-arm64-v8a.apk (com.facebook.orca)
#   APKTOOL_JAR    apktool 2.x jar (bundles smali/dexlib2)
#   DEXTOOL_DIR    directory holding DexTool.class (dis/asm helper)
#   ANDROID_JAR    platform android.jar (API 35 used here)
#   D8_JAR         build-tools lib/d8.jar
#   KEYSTORE       messengerlm-noclone.jks, alias messengerlm / pass messengerlm
#
# Output
#   $WORK/apk/MessengerLM-1.0.0-vault-cube-arm64-v8a.apk
set -euo pipefail

: "${SRC_APK:?set SRC_APK}"
: "${APKTOOL_JAR:?set APKTOOL_JAR}"
: "${DEXTOOL_DIR:?set DEXTOOL_DIR}"
: "${ANDROID_JAR:?set ANDROID_JAR}"
: "${D8_JAR:?set D8_JAR}"
: "${KEYSTORE:?set KEYSTORE}"
WORK=${WORK:-$PWD/cubebuild}
HERE=$(cd "$(dirname "$0")" && pwd)
ROOT=$(cd "$HERE/../../.." && pwd)
CP="$APKTOOL_JAR:$DEXTOOL_DIR"

mkdir -p "$WORK"
rm -rf "$WORK"/{src,stubs,stubsout,classesout,dex18,dis,out_dex,stage,apk,orig_dex}
mkdir -p "$WORK"/{src,stubs,stubsout,classesout,dex18,dis,out_dex,stage,apk,orig_dex}

# 1. New classes -------------------------------------------------------------
# CubeDissolve + CubeDissolveStudio on the exact v1.0.0-vault ChatVault source
# (commit 553d8721) with one added CubeDissolve.install call. Later releases'
# ChatVault changes (error log, Studio vault API) are intentionally not used.
cp "$ROOT/FIXES/CUBE_DISSOLVE/src/app/hushmessenger/extension/"*.java "$WORK/src/"
cp "$ROOT/FIXES/CUBE_DISSOLVE/src-vault/app/hushmessenger/extension/ChatVault.java" "$WORK/src/"
cp "$ROOT/FIXES/CUBE_DISSOLVE/src-stub/app/hushmessenger/extension/"*.java "$WORK/stubs/"
cp "$ROOT/FIXES/VAULT_PANIC/src-stub/app/hushmessenger/extension/ChatHiding.java" "$WORK/stubs/"

javac -encoding UTF-8 -source 8 -target 8 -classpath "$ANDROID_JAR" -d "$WORK/stubsout" "$WORK/stubs/"*.java
javac -encoding UTF-8 -source 8 -target 8 -Xlint:-options \
  -classpath "$WORK/stubsout:$ANDROID_JAR" -d "$WORK/classesout" "$WORK/src/"*.java
java -cp "$D8_JAR" com.android.tools.r8.D8 --min-api 28 --lib "$ANDROID_JAR" \
  --output "$WORK/dex18" $(find "$WORK/classesout" -name '*.class')
mv "$WORK/dex18/classes.dex" "$WORK/dex18/classes18.dex"

# 2. Decode, patch and re-encode the Studio and chat-fragment dexes ----------
unzip -o -q "$SRC_APK" 'classes9.dex' 'classes17.dex' -d "$WORK/orig_dex"
java -Xmx4g -cp "$CP" DexTool dis "$WORK/orig_dex/classes9.dex" "$WORK/dis/classes9"
java -Xmx4g -cp "$CP" DexTool dis "$WORK/orig_dex/classes17.dex" "$WORK/dis/classes17"
( cd "$WORK" && python3 "$HERE/apply_patches.py" )
java -Xmx5g -cp "$CP" DexTool asm "$WORK/dis/classes9" "$WORK/out_dex/classes9.dex" 23
java -Xmx5g -cp "$CP" DexTool asm "$WORK/dis/classes17" "$WORK/out_dex/classes17.dex" 23

cp "$WORK/out_dex/classes9.dex" "$WORK/out_dex/classes17.dex" "$WORK/dex18/classes18.dex" "$WORK/stage/"

# 3. Replace the dex entries and sign ---------------------------------------
cp "$SRC_APK" "$WORK/apk/cube-unsigned.apk"
( cd "$WORK/stage" && zip -X -9 "$WORK/apk/cube-unsigned.apk" \
    classes9.dex classes17.dex classes18.dex >/dev/null )
zipalign -p -f 4 "$WORK/apk/cube-unsigned.apk" "$WORK/apk/cube-aligned.apk"
apksigner sign --ks "$KEYSTORE" --ks-pass pass:messengerlm --key-pass pass:messengerlm \
  --ks-key-alias messengerlm --v1-signing-enabled false --v2-signing-enabled true \
  --v3-signing-enabled true \
  --out "$WORK/apk/MessengerLM-1.0.0-vault-cube-arm64-v8a.apk" \
  "$WORK/apk/cube-aligned.apk"
apksigner verify --verbose --print-certs "$WORK/apk/MessengerLM-1.0.0-vault-cube-arm64-v8a.apk"

# 4. Optional static checks --------------------------------------------------
python3 - "$WORK" "$ROOT/FIXES/VAULT_PANIC/patches/check_dex.py" <<'PY'
import importlib.util
import sys
from pathlib import Path

work = Path(sys.argv[1])
spec = importlib.util.spec_from_file_location('check_dex', sys.argv[2])
module = importlib.util.module_from_spec(spec)
spec.loader.exec_module(module)
module.check(work / 'orig_dex/classes17.dex', work / 'out_dex/classes17.dex')
PY
