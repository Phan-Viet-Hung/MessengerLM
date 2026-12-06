package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6194N5y implements InterfaceC7007Nbc {
    public final String A00;
    public final String A01;
    public final List A02;

    public C6194N5y(String str, String str2, List list) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = list;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "html";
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
            if (obj instanceof C6194N5y) {
                C6194N5y c6194N5y = (C6194N5y) obj;
                if (!this.A00.equals(c6194N5y.A00) || !csz.areEqual(this.A01, c6194N5y.A01) || !this.A02.equals(c6194N5y.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, (18k.A0A(this.A00) + 18o.A03(this.A01)) * 31);
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A01;
        List list = this.A02;
        StringBuilder sbA0w = 001.A0w("HtmlSectionContent(payload=", str);
        sbA0w.append(", url=");
        sbA0w.append(str2);
        return 18n.A0U(list, ", trustedSources=", sbA0w);
    }
}
