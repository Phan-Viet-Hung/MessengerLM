package X;

import android.content.Context;
import android.os.IBinder;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBR implements Runnable {
    public static final String __redex_internal_original_name = "FDSLargeContentViewerWrapper$render$debounceRunnable$1";
    public final /* synthetic */ C3342LrW A00;
    public final /* synthetic */ 2Gk A01;
    public final /* synthetic */ 2np A02;
    public final /* synthetic */ Function0 A03;

    public NBR(C3342LrW c3342LrW, 2Gk r2, 2np r3, Function0 function0) {
        this.A01 = r2;
        this.A02 = r3;
        this.A00 = c3342LrW;
        this.A03 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.A01.A0D.A0B;
        if (1QE.A01(context) != null) {
            2np r3 = this.A02;
            LHl lHl = (LHl) this.A00.A01;
            String str = lHl.A01;
            5Hc r0 = lHl.A00;
            18m.A1A(context, str, r0);
            C4698Ma6 c4698Ma6 = new C4698Ma6();
            c4698Ma6.A01 = context;
            c4698Ma6.A05 = str;
            c4698Ma6.A03 = r0;
            c4698Ma6.A00 = new L8Z(c4698Ma6, 0);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r3.A03(c4698Ma6);
            C4698Ma6 c4698Ma7 = (C4698Ma6) Fv3.A0u(r3);
            if (c4698Ma7 != null && c4698Ma7.A04 == null) {
                Context context2 = c4698Ma7.A01;
                String str2 = c4698Ma7.A05;
                5Hc r4 = c4698Ma7.A03;
                csz.A0n(str2);
                csz.A0o(r4);
                LH4 lh4 = new LH4("FDSLargeContentViewerPopover");
                lh4.A01 = str2;
                lh4.A00 = r4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                LithoView lithoViewA00 = 1uA.A00(context2, lh4);
                c4698Ma7.A04 = lithoViewA00;
                lithoViewA00.setAlpha(0.0f);
                MWP mwp = new MWP(c4698Ma7);
                Object systemService = context2.getSystemService("window");
                csz.A0t(systemService, ANQ.A00(0));
                WindowManager windowManager = (WindowManager) systemService;
                C1727LBu c1727LBu = new C1727LBu(context2);
                c1727LBu.A01 = mwp;
                c1727LBu.A00 = lithoViewA00;
                AbstractC1601L6u.A1K(c1727LBu, lithoViewA00, -2);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1727LBu.setVisibility(4);
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.setTitle("");
                layoutParams.type = 1000;
                layoutParams.flags = 262656;
                layoutParams.format = -2;
                layoutParams.x = 0;
                layoutParams.y = 0;
                IBinder windowToken = lithoViewA00.getWindowToken();
                if (windowToken != null) {
                    layoutParams.token = windowToken;
                }
                windowManager.addView(c1727LBu, layoutParams);
                35U.A01(lithoViewA00, new NB3(lithoViewA00, c1727LBu, mwp));
                1xf r1 = new 1xf();
                c1727LBu.A02 = C6557NMf.A02(r1, 86);
                c4698Ma7.A02 = new MY6(windowManager, c1727LBu, r1);
                ViewPropertyAnimator interpolator = lithoViewA00.animate().alpha(1.0f).setDuration(4MF.A01(lithoViewA00.A0B).A07(5aM.A02)).setInterpolator(7YF.A06.value);
                csz.A0a(interpolator);
                interpolator.start();
            }
            this.A03.invoke();
        }
    }
}
