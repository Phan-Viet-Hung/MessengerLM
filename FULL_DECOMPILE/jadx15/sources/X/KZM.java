package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZM implements Runnable {
    public static final String __redex_internal_original_name = "ChatFontCustomizationPickerFragment$benefitsListener$1$onActiveBenefitsUpdated$1";
    public final /* synthetic */ I0a A00;

    public KZM(I0a i0a) {
        this.A00 = i0a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        LithoView lithoView;
        I0a i0a = this.A00;
        LithoView lithoView2 = ((Fragment) i0a).mView;
        if (!(lithoView2 instanceof LithoView) || (lithoView = lithoView2) == null) {
            return;
        }
        boolean z = i0a.A04;
        FbUserSession fbUserSession = i0a.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        i0a.A04 = K3V.A00(fbUserSession);
        ComponentTree componentTree = lithoView.A01;
        if (componentTree != null) {
            componentTree.A0U(I0a.A02(i0a));
        }
        if (z || !i0a.A04) {
            return;
        }
        Context contextA08 = 18l.A08(lithoView);
        if (i0a.A00 == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        AbstractC4968Mec.A00(contextA08);
    }
}
