package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPZ {
    public 1Rt A00;
    public Integer A01;
    public String A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPZ) {
                MPZ mpz = (MPZ) obj;
                if (this.A01 != mpz.A01 || !this.A02.equals(mpz.A02) || !this.A03.equals(mpz.A03) || this.A04 != mpz.A04 || this.A05 != mpz.A05 || !this.A00.equals(mpz.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return 18k.A08(this.A00, 2n6.A03(this.A05, 2n6.A03(this.A04, 002.A05(this.A03, 002.A06(this.A02, 4HX.A06(num, AbstractC4507MSi.A00(num)) * 31)))));
    }

    public String toString() {
        Integer num = this.A01;
        String str = this.A02;
        Function1 function1 = this.A03;
        boolean z = this.A04;
        boolean z2 = this.A05;
        1Rt r2 = this.A00;
        StringBuilder sbA0v = 001.A0v("ArenaFoaPickIconButtonProps(icon=");
        sbA0v.append(AbstractC4507MSi.A00(num));
        AbstractC1604L6x.A1U(sbA0v, str);
        AbstractC1604L6x.A1J(sbA0v, function1);
        sbA0v.append(", enabled=");
        sbA0v.append(z);
        sbA0v.append(", selected=");
        sbA0v.append(z2);
        return 18n.A0U(r2, ", style=", sbA0v);
    }
}
