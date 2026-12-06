#!/usr/bin/env bash
# Rebuild the five DEX files that cite the clone package name.
#
# A plain in-place string replacement shortens strings and breaks the required
# ascending order of string_ids. Baksmali/smali rebuilds the pool correctly.
#
# Requirements:
#   * SRC_ALL_DEX: directory with the extracted original classes*.dex (17 files)
#   * apktool.jar: provides dexlib2 + baksmali/smali classes
#   * DexTool.java compiled next to this script (javac -cp apktool.jar DexTool.java)
set -euo pipefail
: "${SRC_ALL_DEX:?set SRC_ALL_DEX to the directory holding the original classes*.dex}"
OUT="${NEWDEX_DIR:-$PWD/newdex}"
CP="${DEXTOOL_CLASSPATH:-$PWD/apktool.jar:$PWD}"
mkdir -p "$OUT"
for n in classes classes2 classes10 classes14 classes15; do
  echo "===== $n"
  rm -rf "$OUT/$n"
  java -Xmx3g -cp "$CP" DexTool dis "$SRC_ALL_DEX/$n.dex" "$OUT/$n"
  echo "smali files: $(find "$OUT/$n" -name '*.smali' | wc -l)"
  grep -rl 'com\.messenger\.lovemeizu' "$OUT/$n" > "$OUT/$n.hits" || true
  echo "files with clone string: $(wc -l < "$OUT/$n.hits")"
  while IFS= read -r f; do
    sed -i 's/com\.messenger\.lovemeizu/com.facebook.orca/g' "$f"
  done < "$OUT/$n.hits"
  java -Xmx3g -cp "$CP" DexTool asm "$OUT/$n" "$OUT/$n.dex" 23
  ls -l "$OUT/$n.dex"
done
echo "ALL_DONE"
