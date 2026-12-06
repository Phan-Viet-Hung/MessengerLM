package X;

import X.0Rv;
import X.1PS;
import X.1Pk;
import X.1Rt;
import X.1uG;
import X.2LP;
import X.5T1;
import X.8sO;
import X.AbstractC1602L6v;
import X.AbstractC1825LGr;
import X.AbstractC4862Mct;
import X.C1822LGo;
import X.C5210Mjm;
import X.C5598MsU;
import X.EnumC4127MCw;
import X.Fv7;
import X.LGD;
import X.LHQ;
import X.LHp;
import X.MWO;
import X.MXK;
import X.QLX;
import X.adz;
import X.csz;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBT implements Runnable {
    public static final String __redex_internal_original_name = "CloseFriendsPickerImplementation$addMutationCallback$1$onSuccess$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MXW A01;
    public final /* synthetic */ LHp A02;
    public final /* synthetic */ boolean A03;

    public NBT(Context context, MXW mxw, LHp lHp, boolean z) {
        this.A00 = context;
        this.A02 = lHp;
        this.A03 = z;
        this.A01 = mxw;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        final int i;
        if (09Y.A01(this.A00)) {
            LHp lHp = this.A02;
            final boolean z = true;
            lHp.A0L = true;
            boolean z2 = this.A03;
            lHp.A0K = z2;
            AbstractC1838LHq.A04(this.A01, lHp);
            if (!lHp.A0O) {
                if (!lHp.A0N) {
                    return;
                } else {
                    z = false;
                }
            }
            02y r3 = Dhh.A0s(Boolean.valueOf(z2), z);
            Boolean boolA0M = 001.A0M();
            if (r3.equals(new 02y(boolA0M, boolA0M))) {
                i = 2132021003;
            } else {
                Boolean boolA0L = 001.A0L();
                if (r3.equals(02y.A00(boolA0L, boolA0M))) {
                    i = 2132021005;
                } else {
                    boolean zEquals = r3.equals(02y.A00(boolA0M, boolA0L));
                    i = 2132021006;
                    if (zEquals) {
                        i = 2132021004;
                    }
                }
            }
            Context context = lHp.A02;
            if (context == null) {
                AbstractC1600L6t.A1A();
                throw 0S4.createAndThrow();
            }
            Context applicationContext = context.getApplicationContext();
            csz.A0t(applicationContext, "null cannot be cast to non-null type android.app.Application");
            final Application application = (Application) applicationContext;
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.facebook.inspiration.closefriends.CloseFriendsPickerImplementation$showSaveSuccessToast$1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    csz.A0n(activity);
                    application.unregisterActivityLifecycleCallbacks(this);
                    if (activity.isFinishing()) {
                        return;
                    }
                    1PS r6 = new 1PS(activity, (1uG) null, (1Pk) null);
                    C1822LGo c1822LGo = new C1822LGo(r6);
                    c1822LGo.A04.A02 = activity.getString(i);
                    5T1 r2 = new 5T1(r6, (String) null);
                    r2.A27(Fv7.A0e(8sO.A02(r6, LHQ.A03(adz.A03, 0Rv.A0C)), AbstractC1602L6v.A0b(1Rt.A02)));
                    C5598MsU c5598MsU = new C5598MsU();
                    c5598MsU.A00 = r2;
                    c1822LGo.A02 = C5210Mjm.A00(c5598MsU, null);
                    if (!z) {
                        LGD lgd = new LGD(r6);
                        lgd.A05 = activity.getString(2132021019);
                        lgd.A0W(activity.getString(2132021019));
                        ((AbstractC1825LGr) lgd).A03 = new 2LP((1PS) null, (Function0) null, new QLX(activity, 11));
                        ((AbstractC1825LGr) lgd).A02 = EnumC4127MCw.ONE_LINE;
                        c1822LGo.A03 = MWO.A00(lgd);
                    }
                    AbstractC4862Mct.A00(LHp.A0P, MXK.A01, c1822LGo, null, null, r6, null).A01();
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                }
            });
        }
    }
}
