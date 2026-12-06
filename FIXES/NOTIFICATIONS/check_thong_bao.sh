#!/usr/bin/env bash
# Kiểm tra trạng thái thông báo của MessengerLM (bản mod) qua ADB.
# Cách dùng:  bash check_thong_bao.sh [package]
# Mặc định:  com.messenger.lovemeizu
set -u

PKG="${1:-com.messenger.lovemeizu}"
ORIG="com.facebook.orca"

say() { printf '\n== %s ==\n' "$*"; }
ok()  { printf '  [OK]   %s\n' "$*"; }
bad() { printf '  [LỖI]  %s\n' "$*"; }
warn(){ printf '  [!]    %s\n' "$*"; }

if ! command -v adb >/dev/null 2>&1; then
  echo "Không tìm thấy adb. Cài Android platform-tools hoặc bật Wireless debugging."
  exit 1
fi
if ! adb get-state >/dev/null 2>&1; then
  echo "Chưa có thiết bị ADB. Cắm cáp / bật Wireless debugging rồi chạy lại."
  exit 1
fi

say "Thiết bị"
adb shell getprop ro.product.model 2>/dev/null | tr -d '\r'
adb shell getprop ro.build.version.release 2>/dev/null | tr -d '\r'
adb shell getprop ro.build.version.sdk 2>/dev/null | tr -d '\r'

say "Package"
if adb shell pm list packages 2>/dev/null | tr -d '\r' | grep -qx "package:$PKG"; then
  ok "$PKG đã cài"
else
  bad "$PKG KHÔNG cài trên máy"
  exit 1
fi
adb shell dumpsys package "$PKG" 2>/dev/null | tr -d '\r' | grep -m1 -E 'versionName=|versionCode=' || true
[ "$PKG" = "$ORIG" ] && ok "Đây là bản KHÔNG đổi tên package (push được)" \
                      || warn "Đây là bản CLONE đổi tên package — Hush không bảo đảm push"

say "Quyền thông báo"
adb shell dumpsys package "$PKG" 2>/dev/null | tr -d '\r' | grep -m3 'POST_NOTIFICATIONS' || warn "Không đọc được mục POST_NOTIFICATIONS"
adb shell cmd appops get "$PKG" POST_NOTIFICATION 2>/dev/null | tr -d '\r' || true

say "Kênh thông báo"
if adb shell cmd notification get_notification_channels "$PKG" >/dev/null 2>&1; then
  adb shell cmd notification get_notification_channels "$PKG" 2>/dev/null | tr -d '\r'
else
  adb shell dumpsys notification --noredact 2>/dev/null | tr -d '\r' \
    | grep -A6 -m1 "pkg=$PKG" || warn "ROM không cho đọc chi tiết kênh"
fi

say "Pin / chạy nền"
if adb shell dumpsys deviceidle whitelist 2>/dev/null | tr -d '\r' | grep -q "$PKG"; then
  ok "$PKG nằm trong whitelist pin"
else
  bad "$PKG KHÔNG nằm trong whitelist pin"
fi
adb shell cmd appops get "$PKG" RUN_IN_BACKGROUND 2>/dev/null | tr -d '\r' || true
adb shell cmd appops get "$PKG" RUN_ANY_IN_BACKGROUND 2>/dev/null | tr -d '\r' || true

say "Tiến trình"
PID="$(adb shell pidof "$PKG" 2>/dev/null | tr -d '\r')"
[ -n "$PID" ] && ok "Đang chạy (pid $PID)" || warn "Không chạy nền lúc kiểm tra"

say "Xung đột với Messenger gốc"
if adb shell pm list packages 2>/dev/null | tr -d '\r' | grep -qx "package:$ORIG"; then
  warn "Có Messenger gốc ($ORIG) — push có thể dồn về app gốc"
else
  ok "Không có Messenger gốc"
fi

say "Tóm tắt"
cat <<'EOF'
  - Nếu quyền/kênh/pin đều OK mà vẫn không có thông báo, nguyên nhân là
    bản CLONE đổi tên package (xem FIXES/NOTIFICATIONS/README.md).
  - Kiểm tra thêm trong app: Quiet mode, Hide messages with your words,
    chat bị mute, Notify for restricted chats, chế độ Không làm phiền.
EOF
