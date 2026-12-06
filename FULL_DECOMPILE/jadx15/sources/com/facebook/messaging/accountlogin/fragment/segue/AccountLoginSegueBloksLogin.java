package com.facebook.messaging.accountlogin.fragment.segue;

import X.0Jy;
import X.0Rv;
import X.18j;
import X.18k;
import X.18w;
import X.195;
import X.19I;
import X.1B2;
import X.1FV;
import X.1KK;
import X.1MX;
import X.1Mb;
import X.1Os;
import X.1S7;
import X.1TO;
import X.3g6;
import X.4NS;
import X.5jn;
import X.7Bs;
import X.8U6;
import X.8U7;
import X.AbstractC1603L6w;
import X.AbstractC4969Med;
import X.C1797LFp;
import X.C2525Le9;
import X.C4646MXu;
import X.C4699Ma8;
import X.C5214Mjq;
import X.HqA;
import X.L74;
import X.ML1;
import X.NCR;
import X.QML;
import X.QNr;
import X.R4p;
import X.RgD;
import X.Rj3;
import X.RnH;
import X.Ro0;
import X.RunnableC6322NAx;
import X.RyM;
import X.SMo;
import X.SbN;
import X.Uuq;
import X.csz;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBloksLogin;
import com.facebook.messaging.analytics.ttrc.surface.maa.event.LaunchCAAStartupScreen;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AccountLoginSegueBloksLogin extends AccountLoginSegueBase {
    public int A00;
    public RnH A01;
    public final 0Jy A02;
    public final 0Jy A03;
    public final 0Jy A04;

    public AccountLoginSegueBloksLogin() {
        super(R4p.A03, true);
        this.A00 = 1;
        this.A03 = 1B2.A01();
        this.A04 = 18w.A00(16427);
        this.A02 = 18w.A00(131313);
    }

    public static void A00(FbUserSession fbUserSession, AccountLoginSegueBloksLogin accountLoginSegueBloksLogin, SbN sbN) {
        String strA0s;
        0Jy r0 = accountLoginSegueBloksLogin.A02;
        r0.get();
        csz.A0n(fbUserSession);
        Integer num = 0Rv.A0B;
        Integer num2 = 0Rv.A00;
        Ro0.A01(fbUserSession, num, (Map) null);
        AccountLoginActivity accountLoginActivity = (AccountLoginActivity) sbN;
        accountLoginSegueBloksLogin.A01 = new RnH();
        QML.A00(accountLoginActivity);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) 195.A02(163914);
        Rj3 rj3 = Rj3.A01;
        boolean z = sbN instanceof Activity;
        String strA00 = 18j.A00(407);
        if (z) {
            Activity activity = (Activity) sbN;
            strA0s = activity.getIntent().getStringExtra(strA00);
            activity.getIntent().removeExtra(strA00);
        } else {
            strA0s = null;
        }
        if (1S7.A08(strA0s)) {
            strA0s = 7Bs.A0s((FbSharedPreferences) 195.A02(163914), RgD.A00);
        }
        String strA03 = L74.A00.A03(num2, null, strA0s);
        5jn r1 = ((FbSharedPreferences) 195.A02(163914)).edit();
        r1.FU8(RgD.A00);
        r1.commit();
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) 195.A02(16479);
        quickPerformanceLogger.markerStart(896612552);
        Activity activity2 = (Activity) sbN;
        quickPerformanceLogger.markerAnnotate(896612552, "is_from_account_switcher", activity2.getIntent().getBooleanExtra("caa_add_account_flow", false));
        RyM ryM = new RyM();
        String strA04 = ((1MX) 19I.A0F(ryM.A02)).A03(fbUserSession, 1Os.A0X);
        if (strA04 == null) {
            strA04 = 1Mb.A00((1Mb) 19I.A0F(ryM.A05)).A01;
        }
        quickPerformanceLogger.markerAnnotate(896612552, "family_device_id", strA04);
        if (!strA0s.isEmpty()) {
            quickPerformanceLogger.markerAnnotate(896612552, strA00, strA0s);
        }
        HashMap mapA03 = AbstractC4969Med.A00.A03(accountLoginActivity, fbUserSession, fbSharedPreferences, accountLoginActivity.A0C, 18j.A00(162), strA03);
        mapA03.put("disable_auto_login", Boolean.valueOf(fbSharedPreferences.BA7(3g6.A0Z, false)));
        if (18k.A1Y(18k.A0V(accountLoginSegueBloksLogin.A03), 18305094781123388L)) {
            ((C4699Ma8) 1FV.A01(accountLoginActivity, 131316)).A01(fbUserSession, "maa_fbmsgr_fallback_login_screen_behavior.always_show_fallback_screen is on");
        } else if (z) {
            String strDA3 = fbSharedPreferences.DA3(1TO.A0C);
            fbSharedPreferences.DA3(1TO.A0B);
            if (activity2.getIntent().getBooleanExtra("flow_from_fb4a_redirect", false)) {
                activity2.getIntent().removeExtra("flow_from_fb4a_redirect");
                mapA03.put("deeplink_auto_login_credential_type", "facebook_active_session");
            }
            boolean booleanExtra = activity2.getIntent().getBooleanExtra("caa_add_account_flow", false);
            8U7 r2 = 8U6.A00(accountLoginActivity);
            if (r2.A01 && r2.A02) {
                Uuq.A00(accountLoginActivity, "com.bloks.www.caa.login.oxygen_preloads_terms_of_service", "CAA_OXYGEN_PRELOADS_TERMS_OF_SERVICE_SCREEN", mapA03);
            } else {
                1S7.A08(strDA3);
                C5214Mjq c5214Mjq = (C5214Mjq) 1FV.A01(accountLoginActivity, 131314);
                Context context = c5214Mjq.A00;
                if (context instanceof FragmentActivity) {
                    Activity activity3 = (Activity) context;
                    View viewA04 = HqA.A04(activity3);
                    csz.A0a(viewA04);
                    if (viewA04 instanceof FrameLayout) {
                        if (!c5214Mjq.A04) {
                            C5214Mjq.A01(c5214Mjq);
                        }
                        if (booleanExtra) {
                            activity3.overridePendingTransition(0, 0);
                            19I.A0H(c5214Mjq.A02);
                            Ro0.A01(fbUserSession, 0Rv.A0H, AbstractC1603L6w.A0r("cds_loading"));
                        }
                        ML1 ml1 = c5214Mjq.A01;
                        ml1.A01.post(new RunnableC6322NAx((FrameLayout) viewA04, ml1, false));
                    }
                }
                accountLoginSegueBloksLogin.A00 = 2;
                if (accountLoginSegueBloksLogin.A01 == null) {
                    accountLoginSegueBloksLogin.A01 = new RnH();
                }
                if (sbN instanceof FragmentActivity) {
                    r0.get();
                    Ro0.A01(fbUserSession, 0Rv.A0D, (Map) null);
                    QuickPerformanceLogger quickPerformanceLogger2 = (QuickPerformanceLogger) 195.A02(16479);
                    quickPerformanceLogger2.markerPoint(896612552, "client_data_fetch_start");
                    accountLoginSegueBloksLogin.A01.A01(accountLoginActivity, fbUserSession, (String) null, new NCR(1, accountLoginActivity, fbUserSession, accountLoginSegueBloksLogin, sbN, quickPerformanceLogger2, mapA03), true);
                }
            }
        }
        1KK.A00(fbUserSession).FOQ(new LaunchCAAStartupScreen());
    }

    public static void A01(final FbUserSession fbUserSession, final AccountLoginSegueBloksLogin accountLoginSegueBloksLogin, final SbN sbN) {
        if (sbN instanceof Activity) {
            AccountLoginActivity accountLoginActivity = (AccountLoginActivity) sbN;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) 195.A02(163914);
            C5214Mjq c5214Mjq = (C5214Mjq) 1FV.A01(accountLoginActivity, 131314);
            Runnable runnable = new Runnable() { // from class: X.NB6
                public static final String __redex_internal_original_name = "AccountLoginSegueBloksLogin$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    AccountLoginSegueBloksLogin.A01(fbUserSession, accountLoginSegueBloksLogin, sbN);
                }
            };
            JSONObject jSONObject = new JSONObject(AbstractC4969Med.A00(accountLoginActivity, fbUserSession, fbSharedPreferences, accountLoginActivity.A0C, ""));
            QNr qNr = (QNr) 195.A02(165185);
            C2525Le9 c2525Le9 = new C2525Le9();
            c2525Le9.A00 = "com.bloks.www.fb_and_messenger.onboarding.spectra.entry.async";
            c2525Le9.A01 = jSONObject;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C1797LFp c1797LFp = new C1797LFp((Activity) sbN, fbUserSession, accountLoginSegueBloksLogin, c5214Mjq, runnable);
            ExecutorService executorService = (ExecutorService) accountLoginSegueBloksLogin.A04.get();
            csz.A0i(executorService);
            executorService.execute(new SMo(accountLoginActivity, fbUserSession, c1797LFp, c2525Le9, qNr, (C4646MXu) null, (Integer) null, 4NS.A0N(), executorService));
        }
    }

    public int A03() {
        return this.A00;
    }

    public AccountLoginSegueBase A04(R4p r4p) {
        return null;
    }

    public boolean A05(FbUserSession fbUserSession, SbN sbN) {
        if ((sbN instanceof Activity) && ((Activity) sbN).getIntent().getBooleanExtra("is_spectra_creation_flow", false)) {
            A01(fbUserSession, this, sbN);
            return true;
        }
        18k.A0V(this.A03).BA3(18305382543801551L);
        A00(fbUserSession, this, sbN);
        return true;
    }

    public int describeContents() {
        return 0;
    }
}
