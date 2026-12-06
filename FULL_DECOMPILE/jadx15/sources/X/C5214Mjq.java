package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Mjq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5214Mjq {
    public Context A00;
    public ML1 A01;
    public 19I A02;
    public NSU A03;
    public boolean A04;

    public static final void A00(FbUserSession fbUserSession, C5214Mjq c5214Mjq, Runnable runnable, boolean z) {
        if (A02(c5214Mjq)) {
            return;
        }
        Context context = c5214Mjq.A00;
        if (context instanceof FragmentActivity) {
            View viewA04 = HqA.A04((Activity) context);
            csz.A0a(viewA04);
            if (viewA04 instanceof FrameLayout) {
                if (z) {
                    19I.A0H(c5214Mjq.A02);
                    Ro0.A01(fbUserSession, 0Rv.A0L, AbstractC1603L6w.A0r("error"));
                }
                ML1 ml1 = c5214Mjq.A01;
                ml1.A01.post(new RunnableC6240N7t(ml1));
                if (!c5214Mjq.A04) {
                    A01(c5214Mjq);
                }
                NSU nsu = c5214Mjq.A03;
                L9B l9b = new L9B(runnable, 1);
                csz.A0q(context, 0);
                csz.A0q(nsu, 1);
                new L9D(context, l9b, nsu, new C6059N0h(context)).A00((FrameLayout) viewA04, false, true);
            }
        }
    }

    public static final void A01(C5214Mjq c5214Mjq) {
        if (A02(c5214Mjq)) {
            return;
        }
        Context context = c5214Mjq.A00;
        if (context instanceof FragmentActivity) {
            Activity activity = (Activity) context;
            View viewA04 = HqA.A04(activity);
            csz.A0a(viewA04);
            if (viewA04 instanceof FrameLayout) {
                c5214Mjq.A04 = true;
                int iA02 = 1k7.A02.A02(context);
                Dhh.A14(viewA04, iA02);
                if (activity.getWindow() != null) {
                    activity.getWindow().setStatusBarColor(iA02);
                    activity.getWindow().setNavigationBarColor(iA02);
                }
            }
        }
    }

    public static final boolean A02(C5214Mjq c5214Mjq) {
        Context context = c5214Mjq.A00;
        if (!(context instanceof Activity)) {
            return true;
        }
        Activity activity = (Activity) context;
        return activity.isDestroyed() || activity.isFinishing();
    }
}
