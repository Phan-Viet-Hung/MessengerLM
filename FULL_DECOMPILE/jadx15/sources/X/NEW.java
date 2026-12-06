package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEW implements InterfaceC6732NTa {
    public String A00;
    public String A01;
    public List A02;
    public boolean A03;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "list";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A03;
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
            if (obj instanceof NEW) {
                NEW r5 = (NEW) obj;
                if (!csz.areEqual(this.A01, r5.A01) || !csz.areEqual(this.A00, r5.A00) || !csz.areEqual(this.A02, r5.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, (18k.A0A(this.A01) + 18o.A03(this.A00)) * 31);
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A00;
        List list = this.A02;
        StringBuilder sbA0w = 001.A0w("ListSectionContent(listId=", str);
        sbA0w.append(", headerTitle=");
        sbA0w.append(str2);
        return 18n.A0U(list, ", rows=", sbA0w);
    }
}
