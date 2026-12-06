package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N07 implements NR4 {
    public 1Rt A00;
    public EnumC4078MAy A01;
    public MBU A02;
    public EnumC4079MAz A03;
    public CharSequence A04;
    public Function0 A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N07) {
                N07 n07 = (N07) obj;
                if (csz.areEqual(this.A04, n07.A04) && this.A02 == n07.A02 && this.A01 == n07.A01 && this.A06 == n07.A06 && this.A03 == n07.A03 && csz.areEqual(this.A05, n07.A05)) {
                    1Rt r1 = this.A00;
                    1Rt r0 = n07.A00;
                    if (r1 != null ? r0 == null || !r1.equals(r0) : r0 != null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = (002.A05(this.A03, 2n6.A03(this.A06, 002.A05(this.A01, 002.A05(this.A02, 18k.A07(this.A04))))) + 002.A04(this.A05)) * 31;
        1Rt r1 = this.A00;
        return iA05 + (r1 != null ? r1.hashCode() : 0);
    }

    public String toString() {
        CharSequence charSequence = this.A04;
        MBU mbu = this.A02;
        EnumC4078MAy enumC4078MAy = this.A01;
        boolean z = this.A06;
        EnumC4079MAz enumC4079MAz = this.A03;
        Function0 function0 = this.A05;
        1Rt r1 = this.A00;
        String strA0V = r1 == null ? "null" : 18n.A0V("DSStyle(wrappedStyle=", r1);
        StringBuilder sbA0t = 001.A0t(charSequence, "FallbackHostButtonModel(label=");
        sbA0t.append(", type=");
        sbA0t.append(mbu);
        sbA0t.append(", size=");
        sbA0t.append(enumC4078MAy);
        sbA0t.append(", enabled=");
        sbA0t.append(z);
        sbA0t.append(", widthMode=");
        sbA0t.append(enumC4079MAz);
        AbstractC1604L6x.A1J(sbA0t, function0);
        return 4HX.A0l(", style=", strA0V, sbA0t);
    }
}
