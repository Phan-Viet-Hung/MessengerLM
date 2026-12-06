package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N63 implements InterfaceC7007Nbc {
    public final String A00;
    public final List A01;
    public final String A02;
    public final List A03 = QJa.A00;

    public N63(String str, List list, String str2) {
        this.A00 = str;
        this.A01 = list;
        this.A02 = str2;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "code";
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
            if (obj instanceof N63) {
                N63 n63 = (N63) obj;
                if (!this.A00.equals(n63.A00) || !csz.areEqual(this.A01, n63.A01) || !csz.areEqual(this.A02, n63.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 18k.A0A(this.A00)) + 18o.A03(this.A02);
    }

    public String toString() {
        String str = this.A00;
        List list = this.A01;
        String str2 = this.A02;
        StringBuilder sbA0w = 001.A0w("CodeSectionContent(language=", str);
        sbA0w.append(", codeBlocks=");
        sbA0w.append(list);
        return 4HX.A0l(", title=", str2, sbA0w);
    }
}
