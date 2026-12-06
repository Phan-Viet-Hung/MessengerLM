package X;

/* JADX INFO: renamed from: X.N5h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6177N5h implements InterfaceC7007Nbc {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return this.A00;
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
            if (obj instanceof C6177N5h) {
                C6177N5h c6177N5h = (C6177N5h) obj;
                if (!csz.areEqual(this.A03, c6177N5h.A03) || !csz.areEqual(this.A01, c6177N5h.A01) || !csz.areEqual(this.A04, c6177N5h.A04) || !csz.areEqual(this.A02, c6177N5h.A02) || !csz.areEqual(this.A05, c6177N5h.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1602L6v.A08((002.A06(this.A04, 002.A06(this.A01, 18k.A0A(this.A03))) + 18o.A03(this.A02)) * 31, 4HW.A07(this.A05));
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A01;
        String str3 = this.A04;
        String str4 = this.A02;
        String str5 = this.A05;
        StringBuilder sbA0w = 001.A0w("BloksSectionContent(type=", str);
        sbA0w.append(000.A00(55));
        sbA0w.append(str2);
        sbA0w.append(", uuid=");
        sbA0w.append(str3);
        sbA0w.append(", initialResponse=");
        sbA0w.append(str4);
        sbA0w.append(", versioningId=");
        sbA0w.append(str5);
        return 7Bt.A0w(", scopeGranted=", sbA0w, false);
    }
}
