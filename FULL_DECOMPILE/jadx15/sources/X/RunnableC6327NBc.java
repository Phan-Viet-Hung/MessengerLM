package X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.NBc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6327NBc implements Runnable {
    public static final String __redex_internal_original_name = "MsgrQuicksnapPreviewCardStackComponent$render$6$autoWinkRunnable$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Qqj A02;
    public final /* synthetic */ 1G5 A03;

    public RunnableC6327NBc(Context context, Qqj qqj, 1G5 r3, float f) {
        this.A01 = context;
        this.A02 = qqj;
        this.A00 = f;
        this.A03 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView;
        View viewA1j;
        int width;
        Context context = this.A01;
        csz.A0q(context, 1);
        RecyclerView recyclerView2 = (View) ((RTi) 1FV.A01(context, 131322)).A00.get();
        if ((recyclerView2 instanceof RecyclerView) && (recyclerView = recyclerView2) != null && recyclerView.A0g() == 0) {
            6C7 r9 = recyclerView.A0J;
            if (!(r9 instanceof LinearLayoutManager) || r9 == null || (viewA1j = r9.A1j(0)) == null || (width = viewA1j.getWidth()) == 0) {
                return;
            }
            Qqj qqj = this.A02;
            FbUserSession fbUserSession = qqj.A01;
            csz.A0q(fbUserSession, 0);
            MJP.A00 = true;
            18m.A0v(ANS.A0K(), 18m.A0K().edit(), ((1RK) 1DJ.A06(fbUserSession, 164793)).A00("quicksnap_wink_last_shown_timestamp"));
            S39 s39 = qqj.A02;
            if (s39 != null) {
                s39.A03 = true;
            }
            float x = viewA1j.getX();
            float f = x - ((1tf.A01(context) ? 1 : -1) * (width * (this.A00 - 0.25f)));
            YA5 ya5 = new YA5();
            ya5.element = x;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(500L);
            AbstractC1601L6u.A1B(valueAnimatorOfFloat);
            valueAnimatorOfFloat.addUpdateListener(new RsQ(r9, recyclerView, f, x, 1));
            valueAnimatorOfFloat.addListener(new VyZ(r9, ya5, x, 1));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setStartDelay(300L);
            Fv7.A15(valueAnimatorOfFloat2, 600L);
            valueAnimatorOfFloat2.addUpdateListener(new RsY(r9, recyclerView, ya5, x, 1));
            C1677L9t.A00(valueAnimatorOfFloat2, qqj, 7);
            1G5 r1 = this.A03;
            AnimatorSet animatorSetA0I = AbstractC1602L6v.A0I(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            0Hq.A00(animatorSetA0I);
            r1.element = animatorSetA0I;
        }
    }
}
