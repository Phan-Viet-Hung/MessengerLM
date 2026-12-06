package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5T implements InterfaceC7007Nbc {
    public Integer A00;
    public List A01;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "divider";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N5T) && this.A00 == ((N5T) obj).A00);
    }

    public int hashCode() {
        int iIntValue = this.A00.intValue();
        return Dhj.A08(1 != iIntValue ? "HORIZONTAL_LINE" : "DOT", iIntValue);
    }

    public String toString() {
        String str;
        Integer num = this.A00;
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "HORIZONTAL_LINE" : "DOT";
        } else {
            str = "null";
        }
        return 18k.A0x("DividerSectionContent(type=", str);
    }
}
