package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5F implements InterfaceC6685NRf {
    public String A00;
    public String A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N5F) {
                N5F n5f = (N5F) obj;
                if (!csz.areEqual(this.A00, n5f.A00) || !csz.areEqual(this.A01, n5f.A01) || !csz.areEqual(this.A02, n5f.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A06(this.A01, 18k.A0A(this.A00)));
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A01;
        List list = this.A02;
        StringBuilder sbA0w = 001.A0w("CodeWidgetParams(codeContent=", str);
        sbA0w.append(ANQ.A00(187));
        sbA0w.append(str2);
        return 18n.A0U(list, ", snippets=", sbA0w);
    }
}
