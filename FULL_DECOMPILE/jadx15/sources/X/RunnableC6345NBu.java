package X;

import android.app.Activity;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.zerobalance.ui.AutoflexOptinInterstitial;
import com.facebook.zero.zerobalance.ui.BloksOptinInterstitial;

/* JADX INFO: renamed from: X.NBu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6345NBu implements Runnable {
    public static final String __redex_internal_original_name = "AutoFlexAndFreemiumDialogs$5";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Activity A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ a7X A03;
    public final /* synthetic */ C5232MkB A04;

    public RunnableC6345NBu(Activity activity, FbUserSession fbUserSession, a7X a7x, C5232MkB c5232MkB, int i) {
        this.A02 = fbUserSession;
        this.A03 = a7x;
        this.A00 = i;
        this.A01 = activity;
        this.A04 = c5232MkB;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0076  */
    /* JADX WARN: Code duplicated, block: B:21:0x00c2  */
    @Override // java.lang.Runnable
    public void run() {
        Activity activity;
        boolean zA1Y;
        long j;
        int i;
        Intent intent;
        C5232MkB c5232MkB = this.A04;
        ((C4772MbP) c5232MkB.A02.get()).A02("optin_dialog_attempted");
        5k2 r2 = 1B2.A09();
        if ("ZeroOlympusOptin".equals(this.A03.A0C) && 18k.A1Y(r2, 36310503941604315L)) {
            int i2 = this.A00;
            C5232MkB.A01(c5232MkB, "new_bloks", i2);
            activity = this.A01;
            intent = new Intent(activity, (Class<?>) BloksOptinInterstitial.class);
            intent.putExtra("optin_qpl_instance_key", i2);
        } else {
            activity = this.A01;
            5k2 r3 = 1B2.A09();
            0Jy r1 = c5232MkB.A05;
            if ("ZeroAutoFlexOptin".equals(a7X.A00(activity, 18k.A0d(r1)).A0C)) {
                j = 36310503931904926L;
            } else {
                if ("ZeroOlympusOptin".equals(a7X.A00(activity, 18k.A0d(r1)).A0C)) {
                    j = 36310503932167071L;
                } else {
                    zA1Y = false;
                }
                i = this.A00;
                if (zA1Y) {
                    C5232MkB.A01(c5232MkB, "old_bloks", i);
                    18m.A0v(ANS.A0K(), 18m.A0K().edit(), 18m.A0L(18m.A0N().A04));
                    18k.A0e(c5232MkB.A06).markerPoint(238954909, i, "bloks_optin_flow");
                    c5232MkB.A07.get();
                    activity.getApplicationContext();
                    return;
                }
                C5232MkB.A01(c5232MkB, "native", i);
                intent = new Intent(activity, (Class<?>) AutoflexOptinInterstitial.class);
                intent.putExtra("optin_qpl_instance_key", i);
                18k.A0e(c5232MkB.A06).markerPoint(238954909, i, "native_optin_flow");
            }
            zA1Y = 18k.A1Y(r3, j);
            i = this.A00;
            if (zA1Y) {
                C5232MkB.A01(c5232MkB, "old_bloks", i);
                18m.A0v(ANS.A0K(), 18m.A0K().edit(), 18m.A0L(18m.A0N().A04));
                18k.A0e(c5232MkB.A06).markerPoint(238954909, i, "bloks_optin_flow");
                c5232MkB.A07.get();
                activity.getApplicationContext();
                return;
            }
            C5232MkB.A01(c5232MkB, "native", i);
            intent = new Intent(activity, (Class<?>) AutoflexOptinInterstitial.class);
            intent.putExtra("optin_qpl_instance_key", i);
            18k.A0e(c5232MkB.A06).markerPoint(238954909, i, "native_optin_flow");
        }
        18l.A0Q().A0A(activity, intent);
    }
}
