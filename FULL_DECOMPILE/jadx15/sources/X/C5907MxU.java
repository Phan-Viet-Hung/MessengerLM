package X;

import com.facebook.litho.ComponentHost;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MxU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5907MxU implements 52v {
    public final /* synthetic */ Function1 A00;

    public C5907MxU(Function1 function1) {
        this.A00 = function1;
    }

    public /* bridge */ 2bA ARi(1RF r5, Object obj, Object obj2) {
        ComponentHost componentHostA07 = 18o.A07(r5, obj);
        if (componentHostA07 instanceof ComponentHost) {
            ComponentHost componentHost = componentHostA07;
            1QT r1 = componentHost.A09;
            if (r1 == null) {
                r1 = new 1QT();
                componentHost.A0Z(r1);
            }
            r1.A00 = ANR.A0T(this.A00);
        } else {
            componentHostA07.setOnTouchListener(new ViewOnTouchListenerC5452Mq7(this.A00, 3));
        }
        return C6557NMf.A00(componentHostA07, 112);
    }

    public /* bridge */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
