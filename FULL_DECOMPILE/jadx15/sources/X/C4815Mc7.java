package X;

/* JADX INFO: renamed from: X.Mc7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4815Mc7 {
    public final long A00;
    public final 7HS A01;
    public final EnumC4210MGc A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    public C4815Mc7(7HS r1, EnumC4210MGc enumC4210MGc, String str, String str2, long j, boolean z) {
        csz.A0g(str);
        csz.A0h(str2);
        this.A00 = j;
        this.A02 = enumC4210MGc;
        this.A05 = z;
        this.A04 = str;
        this.A03 = str2;
        this.A01 = r1;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4815Mc7) {
                C4815Mc7 c4815Mc7 = (C4815Mc7) obj;
                if (this.A00 != c4815Mc7.A00 || this.A02 != c4815Mc7.A02 || this.A05 != c4815Mc7.A05 || !this.A04.equals(c4815Mc7.A04) || !this.A03.equals(c4815Mc7.A03) || this.A01 != c4815Mc7.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 002.A06(this.A03, 002.A06(this.A04, 2n6.A03(this.A05, 002.A05(this.A02, 7Bt.A04(this.A00))))));
    }

    public String toString() {
        long j = this.A00;
        EnumC4210MGc enumC4210MGc = this.A02;
        boolean z = this.A05;
        String str = this.A04;
        String str2 = this.A03;
        7HS r2 = this.A01;
        StringBuilder sbA0t = 18l.A0t("MetaAIMode(modeId=", j);
        sbA0t.append(", type=");
        sbA0t.append(enumC4210MGc);
        sbA0t.append(", isExperimental=");
        sbA0t.append(z);
        sbA0t.append(", title=");
        sbA0t.append(str);
        AbstractC1604L6x.A1Q(sbA0t, str2);
        return 18n.A0U(r2, ", icon=", sbA0t);
    }
}
