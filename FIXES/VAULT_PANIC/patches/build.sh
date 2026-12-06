#!/usr/bin/env bash
# Rebuild MessengerLM with the Chat vault + Panic hide extension.
#
# Inputs
#   SRC_APK        the signed non-clone build (com.facebook.orca, versionCode 347617610)
#   APKTOOL_JAR    apktool 2.x jar (bundles smali/dexlib2)
#   DEXTOOL_DIR    directory holding DexTool.class (dis/asm helper used by the project)
#   ANDROID_JAR    platform android.jar (API 28+ is enough, API 35 used here)
#   D8_JAR         build-tools lib/d8.jar
#   KEYSTORE       messengerlm-noclone.jks, alias messengerlm / pass messengerlm
#
# Output
#   $WORK/apk/MessengerLM-1.0.0-vault-arm64-v8a.apk
set -euo pipefail

: "${SRC_APK:?set SRC_APK}"
: "${APKTOOL_JAR:?set APKTOOL_JAR}"
: "${DEXTOOL_DIR:?set DEXTOOL_DIR}"
: "${ANDROID_JAR:?set ANDROID_JAR}"
: "${D8_JAR:?set D8_JAR}"
: "${KEYSTORE:?set KEYSTORE}"
WORK=${WORK:-$PWD/vaultbuild}
HERE=$(cd "$(dirname "$0")" && pwd)
CP="$APKTOOL_JAR:$DEXTOOL_DIR"
DEXES="classes classes9 classes10 classes14"   # the four patched dex files

mkdir -p "$WORK"/{src,stubs,stubsout,classesout,dex18,dis,out_dex,stage,apk}

# 1. New classes -------------------------------------------------------------
# ChatVault.java is the implementation; the ChatHiding stub only satisfies javac.
cp "$HERE/../src/app/hushmessenger/extension/ChatVault.java" "$WORK/src/"
cp "$HERE/../src-stub/app/hushmessenger/extension/ChatHiding.java" "$WORK/stubs/"
javac -encoding UTF-8 -source 8 -target 8 -d "$WORK/stubsout" \
  "$WORK/stubs/app/hushmessenger/extension/ChatHiding.java"
javac -encoding UTF-8 -source 8 -target 8 -Xlint:-options \
  -classpath "$WORK/stubsout:$ANDROID_JAR" -d "$WORK/classesout" \
  "$WORK/src/app/hushmessenger/extension/ChatVault.java"
java -cp "$D8_JAR" com.android.tools.r8.D8 --min-api 28 --lib "$ANDROID_JAR" \
  --output "$WORK/dex18" $(find "$WORK/classesout" -name '*.class')
mv "$WORK/dex18/classes.dex" "$WORK/dex18/classes18.dex"

# 2. Decode, patch and re-encode the four host dex files ---------------------
rm -rf "$WORK/dis" "$WORK/out_dex"
mkdir -p "$WORK/dis" "$WORK/out_dex"
unzip -o -q "$SRC_APK" 'classes*.dex' -d "$WORK/orig_dex"
for d in $DEXES; do
  java -Xmx4g -cp "$CP" DexTool dis "$WORK/orig_dex/$d.dex" "$WORK/dis/$d"
done
mkdir -p "$WORK/newdex"
mv "$WORK/dis/classes14" "$WORK/newdex/classes14"
ln -sfn "$WORK/newdex/classes14" "$WORK/dis/classes14"
( cd "$WORK" && python3 "$HERE/apply_patches.py" )
for d in $DEXES; do
  java -Xmx5g -cp "$CP" DexTool asm "$WORK/dis/$d" "$WORK/out_dex/$d.dex" 23
done
cp "$WORK/out_dex/"*.dex "$WORK/dex18/classes18.dex" "$WORK/stage/"

# 3. Replace the dex entries and sign ---------------------------------------
cp "$SRC_APK" "$WORK/apk/MessengerLM-1.0.0-vault-unsigned.apk"
( cd "$WORK/stage" && zip -X -9 ../apk/MessengerLM-1.0.0-vault-unsigned.apk \
    classes.dex classes9.dex classes10.dex classes14.dex classes18.dex >/dev/null )
zipalign -p -f 4 "$WORK/apk/MessengerLM-1.0.0-vault-unsigned.apk" \
  "$WORK/apk/MessengerLM-1.0.0-vault-aligned.apk"
apksigner sign --ks "$KEYSTORE" --ks-pass pass:messengerlm --key-pass pass:messengerlm \
  --ks-key-alias messengerlm --v1-signing-enabled false --v2-signing-enabled true \
  --v3-signing-enabled true \
  --out "$WORK/apk/MessengerLM-1.0.0-vault-arm64-v8a.apk" \
  "$WORK/apk/MessengerLM-1.0.0-vault-aligned.apk"
apksigner verify --verbose --print-certs "$WORK/apk/MessengerLM-1.0.0-vault-arm64-v8a.apk"

# 4. Optional static checks --------------------------------------------------
# classes9.dex has only ~15 spare method ids after the patch; keep an eye on it.
python3 "$HERE/check_dex.py" "$WORK/orig_dex" "$WORK/out_dex"
