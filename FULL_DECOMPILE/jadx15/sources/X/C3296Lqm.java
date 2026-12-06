package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lqm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3296Lqm extends 1NX {
    public static final CallerContext A03 = CallerContext.A0A("StatusBubbleMusicControlButtonComponent");
    public 1Rt A00;
    public EnumC4096MBq A01;
    public Function0 A02;

    public 1Jx render(2Gk r24) {
        csz.A0q(r24, 0);
        EnumC4096MBq enumC4096MBq = this.A01;
        boolean zA1W = 001.A1W(enumC4096MBq, EnumC4096MBq.PLAYING);
        boolean zA1W2 = 001.A1W(enumC4096MBq, EnumC4096MBq.LOADING);
        r24.A09(-445368314, 0);
        try {
            1PX r7 = Fv7.A0Q(r24, 1.0f);
            r24.A09(-445368313, 0);
            2Vw.A00(r24, new FwG(20, r7, zA1W2), new Object[]{enumC4096MBq});
            r24.A07();
            2JR r13 = 2JR.A03;
            1Rt r8 = this.A00.A00(20Y.A0E(5H5.A00(r7, 1Rt.A02), 0.5f));
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new LHK(zA1W ? ady.AJr : ady.AGT, EnumC4250MHz.FILLED, MDS.A04, EnumC4104MBy.MEDIA_OVERLAY, null, new C5087Mgl("Music control button", C6611NOi.A03(this, 29)), 0Rv.A00, false));
            if (zA1W2) {
                C1821LGn c1821LGnA0G = AbstractC5347Mmr.A0G(r24.A0D);
                c1821LGnA0G.A01 = EnumC4155MDz.A02;
                c1821LGnA0G.A0O(2ZX.A02);
                c1821LGnA0G.AAd(2JS.A04);
                LH3.A09(A03, c1821LGnA0G, arrayListA0z);
            }
            return new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r13, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r24.A07();
            throw th;
        }
    }
}
