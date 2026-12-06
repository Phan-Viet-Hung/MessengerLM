package X;

import android.os.Handler;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LjG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2830LjG extends 1NX {
    public int A00;
    public C4414MOp A01;
    public List A02;

    public 1Jx render(2Gk r29) {
        csz.A0q(r29, 0);
        r29.A09(-904899036, 0);
        try {
            XLx xLx = (XLx) 2Gp.A00(r29, C1655L8w.A01(84), new Object[0]);
            r29.A07();
            r29.A09(-904899035, 0);
            Handler handler = (Handler) 2Gp.A00(r29, C1655L8w.A01(83), new Object[0]);
            r29.A07();
            r29.A09(-904899034, 0);
            2np r23 = C1655L8w.A00(r29, 82);
            r29.A09(-904899033, 0);
            Runnable runnable = (Runnable) 2Gp.A00(r29, NMD.A00(xLx, 19), new Object[0]);
            r29.A07();
            r29.A09(-904899032, 0);
            Runnable runnable2 = (Runnable) 2Gp.A00(r29, C6568NMq.A01(runnable, handler, 87), new Object[0]);
            r29.A07();
            r29.A09(-904899031, 0);
            Runnable runnable3 = (Runnable) 2Gp.A00(r29, new DiY(60, r23, handler, runnable, runnable2), new Object[0]);
            r29.A07();
            r29.A09(-904899030, 0);
            Function1 function1 = (Function1) 2Gp.A00(r29, new Fvv(handler, runnable3, 149), new Object[0]);
            r29.A07();
            r29.A09(-904899029, 0);
            2Vw.A00(r29, new C6554NMc(31, runnable, runnable3, runnable2, r23, handler), new Object[]{Unit.INSTANCE});
            r29.A07();
            r29.A09(-904899028, 0);
            2Vw.A00(r29, new NMJ(13, handler, runnable2, runnable), new Object[]{this.A02});
            return AbstractC5327MmX.A00(r29, AbstractC5010MfJ.A01.A00(Fv3.A0T()), xLx, null, C6615NOm.A04(function1, this, 160), null, null, null, 1, ANS.A07(), 2J6.A07(), false, true, true, false, true, true);
        } finally {
            r29.A07();
        }
    }
}
