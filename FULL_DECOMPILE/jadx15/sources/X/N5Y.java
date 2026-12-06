package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5Y implements InterfaceC7007Nbc {
    public String A00;
    public String A01;
    public List A02;
    public List A03;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "action_group";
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
        if (this != obj) {
            if (obj instanceof N5Y) {
                N5Y n5y = (N5Y) obj;
                if (!csz.areEqual(this.A00, n5y.A00) || !csz.areEqual(this.A02, n5y.A02) || !csz.areEqual(this.A01, n5y.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A02, 18k.A0A(this.A00)) + 18o.A03(this.A01);
    }

    public String toString() {
        String str = this.A00;
        List list = this.A02;
        String str2 = this.A01;
        StringBuilder sbA0w = 001.A0w("ActionGroupSectionContent(groupId=", str);
        sbA0w.append(", buttons=");
        sbA0w.append(list);
        return 4HX.A0l(", recommendedActionId=", str2, sbA0w);
    }
}
