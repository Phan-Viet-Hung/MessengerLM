#!/usr/bin/env bash
# Rebuild MessengerLM with Studio Chat Vault + chat-list image/video/Liquid Glass.
# Never modifies SRC_APK or original messengerlmv100modmenu.zip/apk; writes a new APK.
set -euo pipefail

: "${SRC_APK:?set SRC_APK to the vault-panic MessengerLM APK}"
: "${APKTOOL_JAR:?set APKTOOL_JAR}"
: "${DEXTOOL_DIR:?set DEXTOOL_DIR}"
: "${ANDROID_JAR:?set ANDROID_JAR}"
: "${D8_JAR:?set D8_JAR}"
: "${KEYSTORE:?set KEYSTORE}"
WORK=${WORK:-$PWD/studio-chatlist-build}
HERE=$(cd "$(dirname "$0")" && pwd)
VAULT=$(cd "$HERE/../../VAULT_PANIC" && pwd)
CP="$APKTOOL_JAR:$DEXTOOL_DIR"

mkdir -p "$WORK"/{src,stubs,stubsout,classesout,dex18,dis,out_dex,stage,apk,orig_dex}

# New classes + ChatVault additions in classes18.
cp "$VAULT/src/app/hushmessenger/extension/ChatVault.java" "$WORK/src/app/hushmessenger/extension/" 2>/dev/null || {
  mkdir -p "$WORK/src/app/hushmessenger/extension"; cp "$VAULT/src/app/hushmessenger/extension/ChatVault.java" "$WORK/src/app/hushmessenger/extension/";
}
mkdir -p "$WORK/src/app/hushmessenger/extension" "$WORK/stubs/app/hushmessenger/extension"
cp "$HERE/../src/app/hushmessenger/extension/"*.java "$WORK/src/app/hushmessenger/extension/"
cp "$VAULT/src-stub/app/hushmessenger/extension/ChatHiding.java" "$WORK/stubs/app/hushmessenger/extension/"
cp "$HERE/../src-stub/app/hushmessenger/extension/"*.java "$WORK/stubs/app/hushmessenger/extension/"

javac -encoding UTF-8 -source 8 -target 8 -classpath "$ANDROID_JAR" -d "$WORK/stubsout" \
  "$WORK/stubs/app/hushmessenger/extension/"*.java
javac -encoding UTF-8 -source 8 -target 8 -Xlint:-options -classpath "$WORK/stubsout:$ANDROID_JAR" \
  -d "$WORK/classesout" "$WORK/src/app/hushmessenger/extension/"*.java
java -cp "$D8_JAR" com.android.tools.r8.D8 --min-api 28 --lib "$ANDROID_JAR" \
  --output "$WORK/dex18" $(find "$WORK/classesout" -name '*.class')
cp "$WORK/dex18/classes.dex" "$WORK/stage/classes18.dex"

# Decode only the host dex files we patch. Original APK is read, never written.
unzip -o -q "$SRC_APK" 'classes17.dex' 'classes6.dex' 'classes10.dex' -d "$WORK/orig_dex"
java -Xmx4g -cp "$CP" DexTool dis "$WORK/orig_dex/classes17.dex" "$WORK/dis/classes17"
java -Xmx4g -cp "$CP" DexTool dis "$WORK/orig_dex/classes6.dex" "$WORK/dis/classes6"
java -Xmx4g -cp "$CP" DexTool dis "$WORK/orig_dex/classes10.dex" "$WORK/dis/classes10"
( cd "$WORK" && python3 "$HERE/apply_patches.py" )
java -Xmx5g -cp "$CP" DexTool asm "$WORK/dis/classes17" "$WORK/out_dex/classes17.dex" 23
java -Xmx5g -cp "$CP" DexTool asm "$WORK/dis/classes6" "$WORK/out_dex/classes6.dex" 23
java -Xmx5g -cp "$CP" DexTool asm "$WORK/dis/classes10" "$WORK/out_dex/classes10.dex" 23
cp "$WORK/out_dex/classes17.dex" "$WORK/out_dex/classes6.dex" "$WORK/out_dex/classes10.dex" "$WORK/stage/"

# New output; SRC_APK is copied, never modified in place.
cp "$SRC_APK" "$WORK/apk/studio-chatlist-unsigned.apk"
( cd "$WORK/stage" && zip -X -9 "$WORK/apk/studio-chatlist-unsigned.apk" classes17.dex classes6.dex classes10.dex classes18.dex >/dev/null )
zipalign -p -f 4 "$WORK/apk/studio-chatlist-unsigned.apk" "$WORK/apk/studio-chatlist-aligned.apk"
apksigner sign --ks "$KEYSTORE" --ks-pass pass:messengerlm --key-pass pass:messengerlm \
  --ks-key-alias messengerlm --v1-signing-enabled false --v2-signing-enabled true --v3-signing-enabled true \
  --out "$WORK/apk/MessengerLM-1.0.0-studio-chatlist-log-arm64-v8a.apk" \
  "$WORK/apk/studio-chatlist-aligned.apk"
apksigner verify --verbose --print-certs "$WORK/apk/MessengerLM-1.0.0-studio-chatlist-log-arm64-v8a.apk"
