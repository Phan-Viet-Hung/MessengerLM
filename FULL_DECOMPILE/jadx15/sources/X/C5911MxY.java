package X;

import android.view.View;
import com.facebook.litho.ComponentHost;

/* JADX INFO: renamed from: X.MxY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5911MxY implements 52v {
    public final /* synthetic */ Object A00;

    public C5911MxY(Object obj) {
        this.A00 = obj;
    }

    public /* bridge */ 2bA ARi(1RF r6, Object obj, Object obj2) {
        ComponentHost componentHost;
        csz.A0o(r6);
        ComponentHost componentHost2 = (View) obj;
        boolean zA1Q = 18m.A1Q(r6, componentHost2);
        Object obj3 = this.A00;
        if (componentHost2 instanceof ComponentHost) {
            componentHost = componentHost2;
            componentHost.A0I = zA1Q;
        } else {
            componentHost = null;
        }
        try {
            componentHost2.setTag(obj3);
            return C6557NMf.A00(componentHost2, 117);
        } finally {
            if (componentHost != null) {
                componentHost.A0I = false;
            }
        }
    }

    public /* bridge */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
