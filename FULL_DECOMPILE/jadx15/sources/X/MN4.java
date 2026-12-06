package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MN4 {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MN4) && this.A00 == ((MN4) obj).A00);
    }

    public int hashCode() {
        int iIntValue = this.A00.intValue();
        return Dhk.A08(1 != iIntValue ? "HORIZONTAL_LINE" : "DOT", iIntValue) + 2n6.A00();
    }

    public String toString() {
        String str;
        Integer num = this.A00;
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "HORIZONTAL_LINE" : "DOT";
        } else {
            str = "null";
        }
        return 0SF.A1K("UnifiedResponseDividerUiState(dividerType=", str, ", hasContainerSpacing=", ")", false);
    }
}
