package X;

import android.app.Activity;
import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mdm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4917Mdm {
    public static final int A00(Activity activity, String str) {
        csz.A0n(activity);
        csz.A0o(str);
        if (07q.A00(activity, str) == 0) {
            return 0;
        }
        return DiN.A08(activity, str) ? -1 : -2;
    }

    public static final ex6 A01(2Gk r12, String str, Function1 function1) {
        Context context = r12.A0D.A0B;
        r12.A09(-1480563830, 0);
        try {
            LifecycleOwner lifecycleOwner = (ComponentActivity) 2Gp.A00(r12, new Fws(context, 6), new Object[]{context});
            r12.A07();
            r12.A09(-1480563829, 0);
            e7R e7r = (e7R) 2Gp.A00(r12, new fbT(str, lifecycleOwner, 0), new Object[]{str, lifecycleOwner});
            r12.A07();
            r12.A09(-1480563828, 0);
            2Vu r3 = Fv5.A0H(r12, new cud(e7r, 94));
            r12.A09(-1480563827, 0);
            2Vw.A00(r12, new cuO(e7r, r3, 28), new Object[]{e7r, r3});
            r12.A07();
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) AbstractC1601L6u.A0y(r12, 20y.A00);
            if (lifecycleOwner2 == null) {
                lifecycleOwner2 = lifecycleOwner;
            }
            Lifecycle lifecycle = lifecycleOwner2.getLifecycle();
            r12.A09(-1480563826, 0);
            LifecycleEventObserver lifecycleEventObserver = (LifecycleEventObserver) 2Gp.A00(r12, new cud(e7r, 93), new Object[]{e7r});
            r12.A07();
            r12.A09(-1480563825, 0);
            2Vw.A00(r12, new cuO(lifecycle, lifecycleEventObserver, 30), new Object[]{lifecycle, lifecycleEventObserver});
            r12.A07();
            r12.A09(-1480563824, 0);
            String strA15 = AbstractC1602L6v.A15(r12, new ctN(53), new Object[0]);
            csz.A0p(strA15);
            r12.A09(-1480563823, 0);
            2Vw.A00(r12, new YTZ(lifecycleOwner, function1, e7r, strA15, 1), new Object[]{strA15, e7r, lifecycleOwner});
            int i = ((eTw) Fv4.A0i(r12, r3)).A00;
            csz.A0q(e7r, 1);
            ex6 ex6Var = new ex6();
            ex6Var.A00 = i;
            ex6Var.A01 = e7r;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ex6Var;
        } catch (Throwable th) {
            r12.A07();
            throw th;
        }
    }
}
