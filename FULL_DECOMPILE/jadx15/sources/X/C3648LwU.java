package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LwU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3648LwU extends 579 {
    public 1Rt A00;
    public 1Px A01;
    public CharSequence A02;
    public boolean A03;

    public 2L5 A08(2Ks r13) {
        csz.A0q(r13, 0);
        r13.A09(1946523682, 0);
        try {
            0V3 r2 = (0V3) 2Gp.A00(r13, C6557NMf.A02(r13, 120), new Object[0]);
            r13.A07();
            long jA0B = r13.A0B();
            CharSequence charSequence = this.A02;
            1Px r5 = this.A01;
            if (r5 == null) {
                r5 = (1Px) r2.getValue();
            }
            boolean z = this.A03;
            boolean z2 = 04s.useAutoMinSize;
            boolean zA1Z = ANS.A1Z(charSequence, r5);
            return new 2L5(this.A00, new 1RD(new 1Rp(r5, charSequence, z, z2, false, false), new 1RG(new 1Rc(1SN.A00, Y4U.A00, (Function1) null, 30, zA1Z), L82.A01(38), jA0B)));
        } catch (Throwable th) {
            r13.A07();
            throw th;
        }
    }
}
