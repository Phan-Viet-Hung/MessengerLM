package X;

import com.facebook.litho.ComponentHost;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.Mxi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5921Mxi implements 52v {
    public final /* synthetic */ Function3 A00;

    public C5921Mxi(Function3 function3) {
        this.A00 = function3;
    }

    public /* bridge */ 2bA ARi(1RF r5, Object obj, Object obj2) {
        ComponentHost componentHostA07 = 18o.A07(r5, obj);
        if (componentHostA07 instanceof ComponentHost) {
            componentHostA07.A0a(this.A00);
        } else {
            componentHostA07.setOnKeyListener(new ViewOnKeyListenerC5446Mq1(this.A00, 1));
        }
        return AbstractC1600L6t.A0a(C6562NMk.A04(componentHostA07, 25));
    }

    public /* bridge */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
