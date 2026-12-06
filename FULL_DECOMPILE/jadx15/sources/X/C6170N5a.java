package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6170N5a implements InterfaceC7007Nbc {
    public String A00;
    public String A01;
    public List A02;
    public List A03;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "p13n_transparency";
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
            if (obj instanceof C6170N5a) {
                C6170N5a c6170N5a = (C6170N5a) obj;
                if (!csz.areEqual(this.A00, c6170N5a.A00) || !csz.areEqual(this.A03, c6170N5a.A03) || !csz.areEqual(this.A01, c6170N5a.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A05(this.A03, 18k.A0A(this.A00)));
    }

    public String toString() {
        String str = this.A00;
        List list = this.A03;
        String str2 = this.A01;
        StringBuilder sbA0w = 001.A0w("GenAIP13NTransparencySectionContent(annotation=", str);
        sbA0w.append(", signals=");
        sbA0w.append(list);
        return 4HX.A0l(", responseId=", str2, sbA0w);
    }
}
