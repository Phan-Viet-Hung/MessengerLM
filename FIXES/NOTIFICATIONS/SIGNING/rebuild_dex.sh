#!/usr/bin/env bash
set -euo pipefail
J=/data/user/0/ai.antigem/files/usr/share/java/apktool.jar
SRC="$TMPDIR/apkwork/all_dex"
OUT="$TMPDIR/noclone/newdex"
mkdir -p "$OUT"
for n in classes classes2 classes3 classes5 classes10 classes12 classes13 classes14 classes15; do
  echo "===== $n"
  rm -rf "$OUT/$n"
  java -Xmx3g -cp "$J:$TMPDIR/noclone" DexTool dis "$SRC/$n.dex" "$OUT/$n"
  echo "smali files: $(find "$OUT/$n" -name '*.smali' | wc -l)"
  # replace the clone package in every string literal
  grep -rlE 'com\.messenger\.lovemeizu|com\.facebook\.lovemeizu' "$OUT/$n" > "$OUT/$n.hits" || true
  echo "files with clone string: $(wc -l < "$OUT/$n.hits")"
  while IFS= read -r f; do
    sed -i -e 's/com\.messenger\.lovemeizu/com.facebook.orca/g' \
             -e 's/com\.facebook\.lovemeizu/com.facebook.katana/g' "$f"
  done < "$OUT/$n.hits"
  java -Xmx3g -cp "$J:$TMPDIR/noclone" DexTool asm "$OUT/$n" "$OUT/$n.dex" 23
  ls -l "$OUT/$n.dex"
done
echo "ALL_DONE"
