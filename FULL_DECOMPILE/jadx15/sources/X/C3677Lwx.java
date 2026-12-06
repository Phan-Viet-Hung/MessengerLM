package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lwx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3677Lwx extends 579 {
    public final float A00;
    public final 1Jx A01;
    public final 1Rt A02;

    public C3677Lwx(1Jx r1, 1Rt r2, float f) {
        this.A00 = f;
        this.A01 = r1;
        this.A02 = r2;
    }

    public 2L5 A08(2Ks r8) {
        csz.A0q(r8, 0);
        r8.A09(-992162006, 0);
        try {
            Float fValueOf = Float.valueOf(this.A00);
            1PS r6 = ((2Gk) r8).A0D;
            Context context = (Context) C1664L9f.A02(r8, this, new Object[]{fValueOf, r6.A0B}, 32);
            r8.A07();
            r8.A09(-992162005, 0);
            02y r0 = 9Aq.A00(context, this.A01, r8, r6.A06, r6.A03.A01);
            r8.A07();
            Object obj = r0.first;
            2Lu r1 = (2Lu) r0.second;
            csz.A0q(r1, 0);
            3yF r2 = new 3yF();
            r2.A00 = r1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC1600L6t.A0Q(this.A02, r2, AbstractC1602L6v.A0o(r8, AbstractC1602L6v.A0p(Y4T.A00, null, false), C6611NOi.A03(obj, 13)));
        } catch (Throwable th) {
            r8.A07();
            throw th;
        }
    }
}
