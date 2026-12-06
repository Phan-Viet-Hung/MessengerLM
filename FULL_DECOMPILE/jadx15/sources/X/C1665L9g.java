package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import app.hushmessenger.extension.TonePalette;
import com.facebook.litho.ComponentTree;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.L9g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1665L9g extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1665L9g(Object obj, Object obj2, int i) {
        super(1);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:39:0x00f3  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        boolean z;
        MBO mbo;
        boolean zA00;
        switch (this.$t) {
            case 0:
                1RE r4 = AbstractC1601L6u.A0j(obj);
                r4.A01 = true;
                8sg r3 = (8sg) this.A01;
                1Jx r0 = r3.A00;
                ComponentTree componentTree = (ComponentTree) this.A00;
                L81.A0L(r4, componentTree, r3, new Object[]{r0, componentTree}, 14);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                MZN mzn = (MZN) obj;
                csz.A0n(mzn);
                An2 an2 = (An2) this.A01;
                AtomicBoolean atomicBoolean = (AtomicBoolean) Fv3.A0w(this.A00);
                View viewA00 = mzn.A00();
                ViewParent parent = viewA00.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                viewA00.setPressed(true);
                atomicBoolean.set(true);
                Function1 function1 = an2.A03;
                if (function1 != null) {
                    function1.invoke(MBO.START);
                }
                Function0 function0 = an2.A02;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1PO r12 = (1PO) obj;
                csz.A0q(r12, 0);
                An2 an3 = (An2) this.A01;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) Fv3.A0w(this.A00);
                MotionEvent motionEventA00 = r12.A00();
                View viewA01 = r12.A01();
                if (!an3.A04 && motionEventA00.getAction() == 0) {
                    AbstractC1602L6v.A1D(viewA01, true);
                    viewA01.setPressed(true);
                    atomicBoolean2.set(true);
                    Function1 function2 = an3.A03;
                    if (function2 != null) {
                        function2.invoke(MBO.START);
                    }
                } else if (atomicBoolean2.get()) {
                    float fA01 = AbstractC1601L6u.A01(viewA01.getContext());
                    float x = motionEventA00.getX();
                    float y = motionEventA00.getY();
                    float f = -fA01;
                    if (x >= f && y >= f && x < (viewA01.getRight() - viewA01.getLeft()) + fA01) {
                        z = y < ((float) (viewA01.getBottom() - viewA01.getTop())) + fA01;
                    }
                    if (motionEventA00.getAction() == 1 && z) {
                        mbo = MBO.SEND;
                    } else if ((motionEventA00.getAction() == 2 && !z) || motionEventA00.getAction() == 3) {
                        mbo = MBO.CANCEL;
                    }
                    AbstractC1602L6v.A1D(viewA01, false);
                    viewA01.setPressed(false);
                    atomicBoolean2.set(false);
                    Function1 function3 = an3.A03;
                    if (function3 != null) {
                        function3.invoke(mbo);
                    }
                }
                break;
            default:
                Uqe uqe = (Uqe) obj;
                csz.A0n(uqe);
                if (uqe.A00 == 2131430217) {
                    ((77M) this.A00).Ea2(((Ap8) this.A01).A04);
                    zA00 = true;
                } else {
                    zA00 = Uqe.A00(uqe);
                }
                return Boolean.valueOf(zA00);
        }
        return Unit.INSTANCE;
    }
}
