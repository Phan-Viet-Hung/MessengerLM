package X;

import android.view.View;
import com.facebook.litho.ComponentHost;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MxS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5905MxS implements 52v {
    public final /* synthetic */ Function1 A00;

    public C5905MxS(Function1 function1) {
        this.A00 = function1;
    }

    public /* bridge */ 2bA ARi(1RF r6, Object obj, Object obj2) {
        ComponentHost componentHost;
        csz.A0o(r6);
        ComponentHost componentHost2 = (View) obj;
        boolean zA1Q = 18m.A1Q(r6, componentHost2);
        Function1 function1 = this.A00;
        if (componentHost2 instanceof ComponentHost) {
            componentHost = componentHost2;
            componentHost.A0I = zA1Q;
        } else {
            componentHost = null;
        }
        try {
            componentHost2.setOnFocusChangeListener(new ViewOnFocusChangeListenerC5444Mpz(function1, 0));
            return C6557NMf.A00(componentHost2, 110);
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
