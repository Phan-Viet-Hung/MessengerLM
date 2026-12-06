package X;

import android.animation.Animator;
import android.graphics.drawable.Drawable;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLG extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final float A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLG(Object obj, Object obj2, Object obj3, float f, float f2, int i) {
        super(0);
        this.$t = i;
        this.A04 = obj3;
        this.A03 = obj2;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke() throws 0Up {
        List listA1O;
        Object objG0G;
        switch (this.$t) {
            case 0:
                Animator animator = (Animator) this.A04;
                ArrayList<Animator.AnimatorListener> listeners = animator.getListeners();
                if (listeners != null && (listA1O = QJb.A1O(listeners)) != null) {
                    Iterator it = listA1O.iterator();
                    while (it.hasNext()) {
                        ((Animator.AnimatorListener) it.next()).onAnimationEnd(animator);
                    }
                }
                View view = (View) this.A03;
                if (view != null) {
                    view.post(new NBO((Drawable) this.A02, view, this.A00, this.A01));
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                return AbstractC1831LGx.A03((C4439MPo) ((1G5) this.A02).element, (1kA) this.A03, (AbstractC1831LGx) this.A04, this.A01, this.A00);
            default:
                AbstractC1831LGx abstractC1831LGx = (AbstractC1831LGx) this.A04;
                if (abstractC1831LGx.A09 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                1js r11 = abstractC1831LGx.A0B != null ? 1js.A08 : 1js.A15;
                1kA r12 = (1kA) this.A03;
                NTL ntl = r12.A00;
                if (ntl.E2A()) {
                    1PS r9 = ((LH3) abstractC1831LGx).A02;
                    9BM r2 = 1Oi.A01(r9);
                    2J8 r1 = 2J8.A02;
                    C4439MPo c4439MPo = (C4439MPo) this.A02;
                    AbstractC5347Mmr.A0V(c4439MPo, r11, abstractC1831LGx, r2, r1);
                    float f = this.A00;
                    r2.A02(f);
                    1Oi r3 = r2.A01();
                    Fqo fqoA01 = 8f3.A01(abstractC1831LGx.A04);
                    EnumC4154MDx enumC4154MDx = abstractC1831LGx.A09;
                    boolean zA07 = AbstractC1831LGx.A07(abstractC1831LGx);
                    boolean z = abstractC1831LGx.A0G;
                    Drawable drawable = abstractC1831LGx.A03;
                    if (abstractC1831LGx.A07 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    2Qp r4 = AbstractC1831LGx.A02(drawable, c4439MPo, enumC4154MDx, abstractC1831LGx.A0B, r9, f, zA07, z);
                    8f2 r5 = 8f0.A05(r9);
                    float f2 = this.A01;
                    r5.A0f(f2);
                    r5.A0S(f2);
                    CallerContext callerContext = abstractC1831LGx.A05;
                    if (callerContext == null && (callerContext = c4439MPo.A00) == null) {
                        callerContext = CallerContext.A08;
                    }
                    r5.A28(callerContext);
                    r5.A25((InterfaceC6733NTb) null);
                    r5.A1H(r3);
                    r5.A27(fqoA01);
                    r5.A26(r4);
                    objG0G = r5;
                } else {
                    objG0G = ntl.G0G("profile_photo_fresco_vito_creation", new NLU(this.A02, r11, r12, abstractC1831LGx, this.A01, this.A00, 0));
                }
                csz.A0c(objG0G);
                return (3DF) objG0G;
        }
    }
}
