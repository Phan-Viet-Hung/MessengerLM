package X;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dsp.core.ColorData;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.foa.cds.CdsOpenScreenDismissCallback;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ma8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4699Ma8 {
    public Context A00;
    public Handler A01;
    public 19I A02;
    public 19I A03;
    public 19I A04;
    public 0Jy A05;
    public Runnable A06;
    public boolean A07;

    public static final boolean A00(C4699Ma8 c4699Ma8) {
        PackageManager packageManager = c4699Ma8.A00.getPackageManager();
        csz.A0a(packageManager);
        boolean zA00 = Uo7.A00(packageManager);
        0Jy r3 = c4699Ma8.A05;
        if (18k.A1Y(18k.A0V(r3), 18305906529812212L) || 18k.A1Y(18k.A0V(r3), 18305094781254462L) || zA00) {
            return false;
        }
        return !((1Fr) 190.A03(180249)).A03() || 18k.A1Y(18k.A0V(c4699Ma8.A05), 18305094781057851L);
    }

    public final void A01(FbUserSession fbUserSession, String str) {
        String strA00;
        QuickPerformanceLogger quickPerformanceLoggerA0D = 19I.A0D(this.A04);
        String strA01 = fv3.A00(24);
        quickPerformanceLoggerA0D.markerAnnotate(896612552, strA01, str);
        19I.A0D(this.A04).markerPoint(896612552, "launching_native_login_screen_start");
        Context context = this.A00;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing()) {
                strA00 = "finishing";
            } else if (activity.isDestroyed()) {
                strA00 = "destroyed";
            } else {
                strA00 = !activity.hasWindowFocus() ? 4HV.A00(237) : "normal";
            }
            19I.A0D(this.A04).markerAnnotate(896612552, "activity_status", strA00);
        }
        if (this.A07) {
            19I.A0H(this.A03);
            Integer num = 0Rv.A0K;
            HashMap mapA0r = AbstractC1603L6w.A0r("fallback");
            mapA0r.put(strA01, str);
            mapA0r.put("will_show_layered_design", String.valueOf(false));
            Ro0.A01(fbUserSession, num, mapA0r);
        }
        T1m t1m = T1m.A05;
        MEJ mej = MEJ.Default;
        U9o u9o = T1o.A0e;
        U9p u9p = T1o.A0b;
        T1n t1n = T1o.A0d;
        T0l t0l = T0l.A03;
        CdsBottomSheetDimmingBehaviour.Default r9 = CdsBottomSheetDimmingBehaviour.Default.A00;
        if (1ez.A00.FyU()) {
            t0l = T0l.A04;
        }
        C6058N0g c6058N0g = new C6058N0g(new T1o((T1k) null, (T1k) null, (ColorData) null, (ColorData) null, (ColorData) null, r9, (CdsBottomSheetTopSpan) null, u9p, (CdsOpenScreenConfig.BottomSheetMargins) null, t0l, t1n, u9o, (U9o) null, t1m, (CdsOpenScreenDismissCallback) null, mej, (Float) null, (Float) null, (Integer) null, (Integer) null, (String) null, (Function1) null, -1, false, false, false, false, false, false, false, false, false, false, false, false, false, false).A01(), null, null, "FoaCdsContainer");
        N8C n8c = new N8C(this);
        QJa qJa = QJa.A00;
        boolean z = this.A07;
        N0P n0p = new N0P();
        n0p.A01 = n8c;
        n0p.A03 = qJa;
        n0p.A00 = false;
        n0p.A04 = z;
        n0p.A02 = "";
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC4944MeE.A00(this.A00, n0p, c6058N0g, fbUserSession, C6566NMo.A07(102));
    }
}
