package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.McI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4826McI {
    public long A00;
    public 1Rt A01;
    public MBP A02;
    public Integer A03;
    public String A04;
    public String A05;
    public Function0 A06;
    public boolean A07;
    public boolean A08;

    public /* synthetic */ C4826McI(1Rt r5, MBP mbp, Integer num, String str, String str2, Function0 function0, int i, boolean z, boolean z2) {
        z = (i & 4) != 0 ? true : z;
        boolean zA1P = Dhg.A1P(i & 8, z2);
        str2 = (i & 16) != 0 ? null : str2;
        num = (i & 32) != 0 ? null : num;
        long jA0d = 2J6.A0d(22);
        mbp = (i & 128) != 0 ? MBP.DEFAULT : mbp;
        r5 = (i & 256) != 0 ? 1Rt.A02 : r5;
        AbstractC1602L6v.A1S(str, function0, mbp);
        csz.A0l(r5);
        this.A05 = str;
        this.A06 = function0;
        this.A07 = z;
        this.A08 = zA1P;
        this.A04 = str2;
        this.A03 = num;
        this.A00 = jA0d;
        this.A02 = mbp;
        this.A01 = r5;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4826McI) {
                C4826McI c4826McI = (C4826McI) obj;
                if (!csz.areEqual(this.A05, c4826McI.A05) || !csz.areEqual(this.A06, c4826McI.A06) || this.A07 != c4826McI.A07 || this.A08 != c4826McI.A08 || !csz.areEqual(this.A04, c4826McI.A04) || this.A03 != c4826McI.A03 || this.A00 != c4826McI.A00 || this.A02 != c4826McI.A02 || !csz.areEqual(this.A01, c4826McI.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (2n6.A03(this.A08, 2n6.A03(this.A07, 002.A05(this.A06, 18k.A0A(this.A05)))) + 18o.A03(this.A04)) * 31;
        Integer num = this.A03;
        return 18k.A08(this.A01, 002.A05(this.A02, Dhl.A03(this.A00, (iA03 + (num != null ? 4HX.A06(num, AbstractC4507MSi.A00(num)) : 0)) * 31)));
    }

    public String toString() {
        String str = this.A05;
        Function0 function0 = this.A06;
        boolean z = this.A07;
        boolean z2 = this.A08;
        String str2 = this.A04;
        Integer num = this.A03;
        String strA09 = 1S9.A09(this.A00);
        MBP mbp = this.A02;
        1Rt r2 = this.A01;
        StringBuilder sbA0w = 001.A0w("ArenaFoaPickButtonProps(text=", str);
        AbstractC1604L6x.A1J(sbA0w, function0);
        sbA0w.append(", enabled=");
        sbA0w.append(z);
        sbA0w.append(", loading=");
        sbA0w.append(z2);
        AbstractC1604L6x.A1U(sbA0w, str2);
        sbA0w.append(", icon=");
        sbA0w.append(num != null ? AbstractC4507MSi.A00(num) : "null");
        sbA0w.append(", cornerRadius=");
        sbA0w.append(strA09);
        sbA0w.append(", background=");
        sbA0w.append(mbp);
        return 18n.A0U(r2, ", style=", sbA0w);
    }
}
