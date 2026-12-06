package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N3H implements NRN {
    public int A00;
    public EnumC4208MGa A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N3H) {
                N3H n3h = (N3H) obj;
                if (!csz.areEqual(this.A02, n3h.A02) || !csz.areEqual(this.A03, n3h.A03) || this.A01 != n3h.A01 || this.A00 != n3h.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 002.A06(this.A03, 18k.A0A(this.A02))) + this.A00;
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A03;
        EnumC4208MGa enumC4208MGa = this.A01;
        int i = this.A00;
        StringBuilder sbA0v = 001.A0v("SuggestionPillClicked(id=");
        AbstractC1604L6x.A1D(str, str2, sbA0v);
        sbA0v.append(", type=");
        sbA0v.append(enumC4208MGa);
        return AbstractC1604L6x.A0j(", pillIndex=", sbA0v, i);
    }
}
