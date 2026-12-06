package X;

import android.view.View;
import com.facebook.litho.ComponentHost;

/* JADX INFO: renamed from: X.MxR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5904MxR implements 52v {
    public final /* synthetic */ boolean A00;

    public C5904MxR(boolean z) {
        this.A00 = z;
    }

    public /* bridge */ 2bA ARi(1RF r7, Object obj, Object obj2) {
        ComponentHost componentHost;
        csz.A0o(r7);
        ComponentHost componentHost2 = (View) obj;
        boolean zA1Q = 18m.A1Q(r7, componentHost2);
        boolean zIsEnabled = componentHost2.isEnabled();
        boolean z = this.A00;
        if (componentHost2 instanceof ComponentHost) {
            componentHost = componentHost2;
            componentHost.A0I = zA1Q;
        } else {
            componentHost = null;
        }
        try {
            componentHost2.setEnabled(z);
            return AbstractC1600L6t.A0a(C6565NMn.A00(componentHost2, 6, zIsEnabled));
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
