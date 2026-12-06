package X;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mxa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5913Mxa implements 52v {
    public final /* synthetic */ Function1 A00;

    public C5913Mxa(Function1 function1) {
        this.A00 = function1;
    }

    public /* synthetic */ 2bA ARi(1RF r5, Object obj, Object obj2) {
        csz.A0o(r5);
        View view = (View) obj;
        boolean zA1U = 18m.A1U(r5, view);
        Function1 function1 = this.A00;
        ViewTreeObserverOnGlobalLayoutListenerC5463MqI viewTreeObserverOnGlobalLayoutListenerC5463MqI = new ViewTreeObserverOnGlobalLayoutListenerC5463MqI();
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A02 = view;
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A00 = 0.0f;
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A05 = zA1U;
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A04 = function1;
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A01 = new Rect();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        viewTreeObserverOnGlobalLayoutListenerC5463MqI.A01();
        return C6569NMr.A01(function1, viewTreeObserverOnGlobalLayoutListenerC5463MqI, 132);
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
