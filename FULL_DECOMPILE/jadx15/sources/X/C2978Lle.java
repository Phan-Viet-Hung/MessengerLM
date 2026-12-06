package X;

import android.animation.ValueAnimator;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lle, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2978Lle extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public fum A04;

    public 1Jx render(2Gk r18) {
        csz.A0n(r18);
        NPS nps = new NPS(this, 11);
        if (!ValueAnimator.areAnimatorsEnabled()) {
            return (1Jx) nps.invoke(r18, Integer.valueOf(this.A01));
        }
        int iFzs = r18.Fzs(AbstractC5346Mmq.A08(r18, MGW.A1X)) * (18l.A09(r18.A0D.A0B).getLayoutDirection() == 1 ? -1 : 1);
        Integer num = 0Rv.A00;
        csz.A0n(r18);
        long jA00 = 1MO.A00((int) AbstractC5253Mkf.A01(r18).Ajq(num));
        int i = this.A01;
        1Rt r9 = 20Y.A0c(2QL.A0Q(Fv4.A0R(Fv3.A0W(1Rt.A02, this.A03), this.A00), (1S9) null, (Float) null, ANR.A0i(), (Float) null), true);
        AtomicLong atomicLong = dOp.A08;
        return new dOp(r9, num, Integer.valueOf(i), "AnimatedContent", new NN2(iFzs, jA00, 2), C6608NOf.A01(18), (Function1) null, new NPS(nps, 10));
    }
}
