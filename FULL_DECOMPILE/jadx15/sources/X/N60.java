package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N60 implements InterfaceC7007Nbc {
    public final List A00;
    public final String A01;
    public final List A02 = QJa.A00;

    public N60(List list, String str) {
        this.A00 = list;
        this.A01 = str;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "table";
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
            if (obj instanceof N60) {
                N60 n60 = (N60) obj;
                if (!csz.areEqual(this.A00, n60.A00) || !csz.areEqual(this.A01, n60.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A00) + 18o.A03(this.A01);
    }

    public String toString() {
        return 4HX.A0l(", title=", this.A01, 001.A0t(this.A00, "TableSectionContent(rows="));
    }
}
