package X;

/* JADX INFO: renamed from: X.McU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4838McU {
    public final 7HS A00;
    public final MGY A01;
    public final MGY A02;
    public final MGY A03;
    public final MGT A04;
    public final MGX A05;
    public final MGX A06;
    public final MGV A07;
    public final CharSequence A08;
    public final Integer A09;
    public final String A0A;
    public final fum A0B;
    public final boolean A0C;

    public C4838McU(7HS r1, MGY mgy, MGY mgy2, MGY mgy3, MGT mgt, MGX mgx, MGX mgx2, MGV mgv, CharSequence charSequence, Integer num, String str, fum fumVar, boolean z) {
        csz.A0o(str);
        this.A09 = num;
        this.A0A = str;
        this.A00 = r1;
        this.A0C = z;
        this.A03 = mgy;
        this.A08 = charSequence;
        this.A07 = mgv;
        this.A02 = mgy2;
        this.A01 = mgy3;
        this.A04 = mgt;
        this.A06 = mgx;
        this.A05 = mgx2;
        this.A0B = fumVar;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4838McU) {
                C4838McU c4838McU = (C4838McU) obj;
                if (this.A09 != c4838McU.A09 || !this.A0A.equals(c4838McU.A0A) || this.A00 != c4838McU.A00 || this.A0C != c4838McU.A0C || this.A03 != c4838McU.A03 || !csz.areEqual(this.A08, c4838McU.A08) || this.A07 != c4838McU.A07 || this.A02 != c4838McU.A02 || this.A01 != c4838McU.A01 || this.A04 != c4838McU.A04 || this.A06 != c4838McU.A06 || this.A05 != c4838McU.A05 || !csz.areEqual(this.A0B, c4838McU.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.A06, 002.A05(this.A04, (002.A05(this.A02, 002.A05(this.A07, (002.A05(this.A03, 2n6.A03(this.A0C, (002.A06(this.A0A, AbstractC4959MeT.A00(this.A09) * 31) + 002.A04(this.A00)) * 31)) + 002.A04(this.A08)) * 31)) + 002.A04(this.A01)) * 31)) + 002.A04(this.A05)) * 31) + 18l.A04(this.A0B);
    }

    public String toString() {
        Integer num = this.A09;
        String str = this.A0A;
        7HS r12 = this.A00;
        boolean z = this.A0C;
        MGY mgy = this.A03;
        CharSequence charSequence = this.A08;
        MGV mgv = this.A07;
        MGY mgy2 = this.A02;
        MGY mgy3 = this.A01;
        MGT mgt = this.A04;
        MGX mgx = this.A06;
        MGX mgx2 = this.A05;
        fum fumVar = this.A0B;
        StringBuilder sbA0v = 001.A0v("MetaAiActionButtonConfig(buttonType=");
        sbA0v.append(AbstractC4959MeT.A01(num));
        sbA0v.append(", buttonAccessAbilityLabel=");
        sbA0v.append(str);
        sbA0v.append(", buttonIconName=");
        sbA0v.append(r12);
        sbA0v.append(", isEnabled=");
        sbA0v.append(z);
        sbA0v.append(", iconTintColor=");
        sbA0v.append(mgy);
        AbstractC1604L6x.A10(charSequence, mgv, ", buttonText=", sbA0v);
        sbA0v.append(", buttonTextColor=");
        sbA0v.append(mgy2);
        AbstractC1604L6x.A1L(sbA0v, mgy3);
        sbA0v.append(", cornerRadius=");
        sbA0v.append(mgt);
        sbA0v.append(", paddingEnd=");
        sbA0v.append(mgx);
        sbA0v.append(", marginEnd=");
        sbA0v.append(mgx2);
        return 18n.A0U(fumVar, ", onClick=", sbA0v);
    }
}
