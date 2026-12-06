package X;

import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.quicksnap.consumption.archive.cardviewer.MsgrQuicksnapArchiveCardLazyListFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLU extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final float A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLU(Object obj, Object obj2, Object obj3, Object obj4, float f, float f2, int i) {
        super(0);
        this.$t = i;
        this.A04 = obj3;
        this.A05 = obj4;
        this.A01 = f;
        this.A03 = obj;
        this.A02 = obj2;
        this.A00 = f2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final Object invoke() throws 0Up {
        C4439MPo c4439MPo;
        float f;
        Object objG0G;
        Object objG0G2;
        switch (this.$t) {
            case 0:
                NTL ntl = ((1kA) this.A04).A00;
                boolean zE2A = ntl.E2A();
                AbstractC1831LGx abstractC1831LGx = (AbstractC1831LGx) this.A05;
                if (zE2A) {
                    9BM r4 = 1Oi.A01(((LH3) abstractC1831LGx).A02);
                    2J8 r2 = 2J8.A02;
                    c4439MPo = (C4439MPo) this.A03;
                    AbstractC5347Mmr.A0V(c4439MPo, (1js) this.A02, abstractC1831LGx, r4, r2);
                    f = this.A00;
                    r4.A02(f);
                    objG0G = r4.A01();
                } else {
                    c4439MPo = (C4439MPo) this.A03;
                    Object obj = this.A02;
                    f = this.A00;
                    objG0G = ntl.G0G("profile_photo_border_creation", new NL4(obj, c4439MPo, abstractC1831LGx, f, 0));
                }
                1Oi r5 = (1Oi) objG0G;
                Fqo fqo = (Fqo) (zE2A ? 8f3.A01(abstractC1831LGx.A04) : ntl.G0G("profile_photo_image_source_creation", C6557NMf.A02(abstractC1831LGx, 96)));
                if (zE2A) {
                    1PS r11 = ((LH3) abstractC1831LGx).A02;
                    EnumC4154MDx enumC4154MDx = abstractC1831LGx.A09;
                    boolean zA07 = AbstractC1831LGx.A07(abstractC1831LGx);
                    boolean z = abstractC1831LGx.A0G;
                    Drawable drawable = abstractC1831LGx.A03;
                    if (abstractC1831LGx.A07 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    objG0G2 = AbstractC1831LGx.A02(drawable, c4439MPo, enumC4154MDx, abstractC1831LGx.A0B, r11, f, zA07, z);
                } else {
                    objG0G2 = ntl.G0G("profile_photo_image_options_creation", new NMG(c4439MPo, abstractC1831LGx, f, 2));
                }
                2Qp r3 = (2Qp) objG0G2;
                8f2 r7 = 8f0.A05(((LH3) abstractC1831LGx).A02);
                float f2 = this.A01;
                r7.A0f(f2);
                r7.A0S(f2);
                CallerContext callerContext = abstractC1831LGx.A05;
                if (callerContext == null && (callerContext = c4439MPo.A00) == null) {
                    callerContext = CallerContext.A08;
                }
                r7.A28(callerContext);
                r7.A25((InterfaceC6733NTb) null);
                r7.A1H(r5);
                r7.A27(fqo);
                r7.A26(r3);
                return r7;
            case TonePalette.NEUTRAL /* 1 */:
                float f3 = this.A00;
                float f4 = this.A01;
                Function0 function0 = (Function0) this.A03;
                Function0 function1 = (Function0) this.A04;
                Function1 function2 = (Function1) this.A02;
                Gww gww = (Gww) this.A05;
                DecelerateInterpolator decelerateInterpolator = C5526MrJ.A0B;
                18m.A19(function0, function1, function2);
                csz.A0i(gww);
                C5526MrJ c5526MrJ = new C5526MrJ();
                c5526MrJ.A01 = f3;
                c5526MrJ.A00 = f4;
                c5526MrJ.A06 = function0;
                c5526MrJ.A07 = function1;
                c5526MrJ.A08 = function2;
                c5526MrJ.A04 = gww;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5526MrJ;
            default:
                MsgrQuicksnapArchiveCardLazyListFragment msgrQuicksnapArchiveCardLazyListFragment = (MsgrQuicksnapArchiveCardLazyListFragment) this.A05;
                MsgrQuicksnapArchive msgrQuicksnapArchive = (MsgrQuicksnapArchive) this.A02;
                Function0 function3 = (Function0) this.A04;
                float f5 = this.A00;
                float f6 = this.A01;
                Function0 function4 = (Function0) this.A03;
                if (!msgrQuicksnapArchiveCardLazyListFragment.A1o(msgrQuicksnapArchive, function3, function4, f5, f6)) {
                    function4.invoke();
                }
                return Unit.INSTANCE;
        }
    }
}
