package X;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mxm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5925Mxm implements 52v {
    public final /* synthetic */ float A00;
    public final /* synthetic */ C4669MYr A01;
    public final /* synthetic */ Function1 A02;

    public C5925Mxm(C4669MYr c4669MYr, Function1 function1, float f) {
        this.A00 = f;
        this.A01 = c4669MYr;
        this.A02 = function1;
    }

    public /* synthetic */ 2bA ARi(1RF r12, Object obj, Object obj2) {
        csz.A0o(r12);
        View view = (View) obj;
        boolean zA1S = 18m.A1S(r12, view);
        float f = this.A00;
        C4669MYr c4669MYr = this.A01;
        C6569NMr c6569NMrA03 = C6569NMr.A03(this.A02, view, 133);
        1G5 r2 = 7Br.A1D();
        C1629L7w c1629L7wA03 = C1629L7w.A03(r2, 165);
        int i = c4669MYr.A00;
        c4669MYr.A00 = i + 1;
        ViewOnAttachStateChangeListenerC5485Mqe viewOnAttachStateChangeListenerC5485Mqe = new ViewOnAttachStateChangeListenerC5485Mqe(view, c4669MYr, c1629L7wA03, c6569NMrA03, i);
        c4669MYr.A05.add(viewOnAttachStateChangeListenerC5485Mqe);
        viewOnAttachStateChangeListenerC5485Mqe.A03.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC5485Mqe);
        ViewOnAttachStateChangeListenerC5485Mqe.A00(viewOnAttachStateChangeListenerC5485Mqe);
        NIY niyA13 = AbstractC1600L6t.A13(viewOnAttachStateChangeListenerC5485Mqe, 14);
        ViewTreeObserverOnGlobalLayoutListenerC5463MqI viewTreeObserverOnGlobalLayoutListenerC5463MqI = new ViewTreeObserverOnGlobalLayoutListenerC5463MqI();
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A02 = view;
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A00 = f;
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A05 = zA1S;
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A04 = niyA13;
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A01 = new Rect();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r2.element = viewTreeObserverOnGlobalLayoutListenerC5463MqI;
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A01();
        return AbstractC1600L6t.A0a(C1629L7w.A03(C6569NMr.A03(viewOnAttachStateChangeListenerC5485Mqe, r2, 134), 164));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
