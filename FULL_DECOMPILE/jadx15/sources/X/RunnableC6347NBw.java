package X;

import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NBw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6347NBw implements Runnable {
    public static final String __redex_internal_original_name = "AutofillToastLauncher$showToastWithIconOnUiThread$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ emx A01;
    public final /* synthetic */ eUa A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Function0 A05;

    public RunnableC6347NBw(emx emxVar, eUa eua, String str, String str2, Function0 function0, int i) {
        this.A02 = eua;
        this.A01 = emxVar;
        this.A04 = str;
        this.A00 = i;
        this.A03 = str2;
        this.A05 = function0;
    }

    @Override // java.lang.Runnable
    public void run() {
        8f0 r2;
        eUa eua = this.A02;
        String str = this.A04;
        int i = this.A00;
        String str2 = this.A03;
        Function0 function0 = this.A05;
        csz.A0q(str, 1);
        Context context = ((C1804LFw) eua).A00;
        if (context != null) {
            1PS r4 = new 1PS(context, (1uG) null, (1Pk) null);
            if (str2 != null) {
                8f2 r1 = 8f0.A05(r4);
                r1.A24(Uri.parse(str2));
                r1.A28(CallerContext.A0A("FBAutofillToastLauncher"));
                ANS.A1A(r1, AbstractC1602L6v.A0T());
                r1.A25(function0 != null ? new L8A(function0, 1) : null);
                r1.A0f(40.0f);
                r1.A0S(28.0f);
                r1.A0B();
                r2 = r1.A00;
                csz.A0p(r2);
            } else {
                r2 = new 2Km(8sO.A02(r4, i), ImageView.ScaleType.FIT_CENTER, Fv5.A0U(2H1.A0E(1Rt.A02, 2J6.A0B()), 28), true);
            }
            5T1 r3 = new 5T1(r4, (String) null);
            r3.A27(r2);
            C5598MsU c5598MsU = new C5598MsU();
            c5598MsU.A00 = r3;
            C5210Mjm c5210MjmA00 = C5210Mjm.A00(c5598MsU, null);
            C1822LGo c1822LGoA0D = AbstractC5347Mmr.A0D(r4, str);
            c1822LGoA0D.A05 = new 2LP((1PS) null, (Function0) null, C6608NOf.A01(5));
            c1822LGoA0D.A02 = c5210MjmA00;
            c1822LGoA0D.A03 = null;
            MXK mxk = new MXK();
            mxk.A00 = Integer.MAX_VALUE;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC4862Mct.A01(CallerContext.A0A("FBAutofillToastLauncher"), mxk, c1822LGoA0D, new C5627Msx(), r4).A01();
        }
    }
}
