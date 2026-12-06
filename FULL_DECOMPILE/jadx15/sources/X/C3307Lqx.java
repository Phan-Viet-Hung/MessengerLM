package X;

import android.text.SpannableStringBuilder;

/* JADX INFO: renamed from: X.Lqx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3307Lqx extends 1NX {
    public final int A00;
    public final emx A01;
    public final 2Qs A02;
    public final String A03;

    public C3307Lqx(emx emxVar, 2Qs r2, String str, int i) {
        csz.A0n(emxVar);
        this.A01 = emxVar;
        this.A00 = i;
        this.A02 = r2;
        this.A03 = str;
    }

    public 1Jx render(2Gk r14) {
        csz.A0q(r14, 0);
        C5329MmZ c5329MmZ = C5329MmZ.A00;
        emx emxVar = this.A01;
        SpannableStringBuilder spannableStringBuilderA06 = c5329MmZ.A06(emxVar, this.A03, this.A00);
        int iA00 = C4850Mch.A00(emxVar.A0O, 1js.A2C);
        long jA02 = 2J6.A02();
        1PS r0 = r14.A0D;
        return 8hY.A04(AbstractC1602L6v.A0M(r0.A0B, 4MF.A01(r0), MEL.BODY4), r14, 1Rt.A02, this.A02, spannableStringBuilderA06, iA00, 0, -1072, jA02);
    }
}
