#!/usr/bin/env bash
# Cấp quyền thông báo + whitelist pin cho MessengerLM qua ADB.
# Cách dùng:  bash fix_thong_bao.sh [package]
set -u

PKG="${1:-com.messenger.lovemeizu}"

if ! command -v adb >/dev/null 2>&1 || ! adb get-state >/dev/null 2>&1; then
  echo "Cần adb và thiết bị đã kết nối."
  exit 1
fi

echo "== Cấp POST_NOTIFICATIONS =="
adb shell pm grant "$PKG" android.permission.POST_NOTIFICATIONS 2>&1 | tr -d '\r' || true

echo "== AppOps thông báo =="
adb shell cmd appops set "$PKG" POST_NOTIFICATION allow 2>&1 | tr -d '\r' || true

echo "== Whitelist pin =="
adb shell cmd deviceidle whitelist +"$PKG" 2>&1 | tr -d '\r' || true

echo "== Mở màn hình cài đặt thông báo của app =="
adb shell am start -a android.settings.APP_NOTIFICATION_SETTINGS \
  --es android.provider.extra.APP_PACKAGE "$PKG" 2>&1 | tr -d '\r' || true

cat <<'EOF'

Đã xong phần Android. Nhớ kiểm tra trong app:
  - Quiet mode đang tắt
  - Hide messages with your words không chứa từ khóa rộng
  - Chat không bị mute
  - Notify for restricted chats (nếu cần)

Lưu ý: nếu đây là bản clone đổi tên package, các bước trên chỉ giúp app
hiển thị thông báo khi nó nhận được push; không làm Meta gửi push tới
package clone. Xem FIXES/NOTIFICATIONS/README.md.
EOF
