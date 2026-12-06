package X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.util.Patterns;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBloksLogin;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCR implements 0V4, Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public NCR(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.$t = i;
        this.A00 = obj3;
        this.A01 = obj5;
        this.A02 = obj2;
        this.A03 = obj;
        this.A04 = obj4;
        this.A05 = obj6;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final Object invoke(Object obj) throws 0S4 {
        if (this.$t != 0) {
            final AccountLoginSegueBloksLogin accountLoginSegueBloksLogin = (AccountLoginSegueBloksLogin) this.A00;
            QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) this.A01;
            final FbUserSession fbUserSession = (FbUserSession) this.A02;
            Context context = (Context) this.A03;
            final Activity activity = (SbN) this.A04;
            java.util.Map map = (java.util.Map) this.A05;
            List list = (List) obj;
            quickPerformanceLogger.markerPoint(896612552, "client_data_fetch_end");
            if (accountLoginSegueBloksLogin.A01 == null) {
                accountLoginSegueBloksLogin.A01 = new RnH();
            }
            Activity activity2 = activity;
            JSONObject jSONObject = new JSONObject(map);
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(new JSONObject((java.util.Map) it.next()));
                }
                jSONObject.put("account_list", jSONArray);
                String strA00 = QJC.A00(402);
                RnH rnH = accountLoginSegueBloksLogin.A01;
                csz.A0f(activity2);
                5w3 r7 = ((6BK) 19I.A0F(rnH.A02)).A01(activity2);
                TreeSet treeSet = new TreeSet();
                if (r7.DoJ(RnH.A0E)) {
                    AccountManager accountManager = AccountManager.get(context);
                    csz.A0a(accountManager);
                    Account[] accounts = accountManager.getAccounts();
                    csz.A0p(accounts);
                    for (Account account : accounts) {
                        if (18m.A1N(account.name, Patterns.EMAIL_ADDRESS)) {
                            treeSet.add(account.name);
                        }
                    }
                }
                jSONObject.put(strA00, new JSONArray((Collection) treeSet));
                jSONObject.put("INTERNAL_INFRA_THEME", "THREE_NEUTRAL_GRAY");
                jSONObject.put(QJC.A00(515), new JSONObject(001.A12()));
            } catch (JSONException e) {
                0sS.A05(AccountLoginSegueBloksLogin.class, QJC.A00(283), e);
            }
            QuickPerformanceLogger quickPerformanceLogger2 = (QuickPerformanceLogger) 195.A02(16479);
            QNr qNr = (QNr) 195.A02(165185);
            C2525Le9 c2525Le9 = new C2525Le9();
            c2525Le9.A00 = "com.bloks.www.bloks.caa.login.process_client_data_and_redirect";
            c2525Le9.A01 = jSONObject;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Runnable runnable = new Runnable() { // from class: X.NB7
                public static final String __redex_internal_original_name = "AccountLoginSegueBloksLogin$$ExternalSyntheticLambda2";

                @Override // java.lang.Runnable
                public final void run() {
                    AccountLoginSegueBloksLogin.A00(fbUserSession, accountLoginSegueBloksLogin, activity);
                }
            };
            C4699Ma8 c4699Ma8 = (C4699Ma8) 1FV.A01(activity2, 131316);
            C5214Mjq c5214Mjq = (C5214Mjq) 1FV.A01(context, 131314);
            MX5 mx5 = (MX5) 1DJ.A06(fbUserSession, 131317);
            quickPerformanceLogger2.markerPoint(896612552, "request_login_screen_start");
            C1798LFq c1798LFq = new C1798LFq(activity2, fbUserSession, accountLoginSegueBloksLogin, c5214Mjq, c4699Ma8, quickPerformanceLogger2, mx5, runnable);
            mx5.A00 = new MX4();
            c4699Ma8.A07 = activity2.getIntent().getBooleanExtra("caa_add_account_flow", false);
            c4699Ma8.A06 = new NB8(fbUserSession, c4699Ma8, runnable);
            long j = C4699Ma8.A00(c4699Ma8) ? 4000L : 60000L;
            Handler handler = c4699Ma8.A01;
            Runnable runnable2 = c4699Ma8.A06;
            if (runnable2 == null) {
                csz.A0x("timeoutRunnable");
                throw 0S4.createAndThrow();
            }
            handler.postDelayed(runnable2, j);
            C4646MXu c4646MXu = mx5.A00.A00;
            ExecutorService executorService = (ExecutorService) accountLoginSegueBloksLogin.A04.get();
            csz.A0i(executorService);
            executorService.execute(new SMo(context, fbUserSession, c1798LFq, c2525Le9, qNr, c4646MXu, 896612552, 4NS.A0N(), executorService));
        } else {
            XtP[] xtPArr = (XtP[]) this.A00;
            List list2 = (List) this.A01;
            Yj5 yj5 = (Yj5) this.A02;
            2D0 r8 = (2D0) this.A03;
            2D0 r6 = (2D0) this.A04;
            F2E f2e = (F2E) this.A05;
            Xuu xuu = (Xuu) obj;
            int length = xtPArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                XtP xtP = xtPArr[i];
                csz.A0t(xtP, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                Exm.A04(f2e.A00, (Fts) list2.get(i2), xuu, xtP, yj5.C3O(), r8.element, r6.element);
                i++;
                i2++;
            }
        }
        return Unit.INSTANCE;
    }
}
