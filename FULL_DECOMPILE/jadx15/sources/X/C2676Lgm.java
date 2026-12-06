package X;

import android.animation.ValueAnimator;
import java.util.ArrayList;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lgm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2676Lgm extends 1NX {
    public int A00;
    public int A01;

    public 1Jx render(2Gk r18) {
        csz.A0q(r18, 0);
        4O7 r6 = Fv7.A0y();
        float fA01 = 2ZT.A01(r18, 2132410427);
        int iA01 = 2ZT.A01(r18, 2132410382);
        boolean zA0o = 002.A0o(ValueAnimator.areAnimatorsEnabled() ? 1 : 0);
        r18.A09(-1408892397, 0);
        try {
            1PX r7 = (1PX) 2Gp.A00(r18, new ctY(3, fA01, zA0o), new Object[0]);
            r18.A07();
            r18.A09(-1408892396, 0);
            2Vw.A00(r18, C1617L7k.A04(r7, 53), new Object[]{Unit.INSTANCE});
            1Rt r8 = 5H5.A06(r7, 2H1.A0k(Fv3.A0R(r18), 4HX.A0S(r18, 2132410431), 1S9.A06(Fv5.A06(iA01))));
            ArrayList arrayListA0z = 001.A0z();
            int i = this.A01;
            int i2 = this.A00 - iA01;
            csz.A0f(r6);
            C3347Lrb c3347Lrb = new C3347Lrb();
            c3347Lrb.A02 = 2132036011;
            c3347Lrb.A01 = i;
            c3347Lrb.A04 = r6;
            c3347Lrb.A03 = null;
            c3347Lrb.A00 = i2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3347Lrb);
            return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r18.A07();
            throw th;
        }
    }
}
