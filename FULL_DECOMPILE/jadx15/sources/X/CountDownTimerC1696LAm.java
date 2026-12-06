package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: X.LAm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class CountDownTimerC1696LAm extends CountDownTimer {
    public final int $t = 1;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC1696LAm(LCC lcc) {
        super(180000L, 1000L);
        this.A00 = lcc;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        int i = this.$t;
        Object obj = this.A00;
        if (i == 0) {
            QRc qRc = (QRc) obj;
            View view = qRc.A03;
            if (view != null) {
                view.setVisibility(0);
            }
            qRc.setVisibility(8);
            return;
        }
        LCC lcc = (LCC) obj;
        lcc.A05.setText(String.format(Locale.ROOT, "%d:%02d", Arrays.copyOf(new Object[]{0, 0}, 2)));
        lcc.A0E = false;
        TextView textView = lcc.A05;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "scaleX", 1.0f, 1.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "scaleY", 1.0f, 1.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.3f, 1.0f);
        ImageView imageView = lcc.A01;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, 1.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, 1.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.3f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
        animatorSet.setDuration(1000L);
        animatorSet.setInterpolator(new BounceInterpolator());
        0Hq.A00(animatorSet);
        C4601MWa c4601MWa = lcc.A07;
        if (c4601MWa != null) {
            Bundle bundleA06 = 001.A06();
            bundleA06.putString("game_mode", "LOSE");
            c4601MWa.A00.getParentFragmentManager().A1T("game_result", bundleA06);
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) {
        if (this.$t == 0) {
            long jA0E = 18k.A0E(j);
            long j2 = jA0E / 60;
            long j3 = jA0E - (60 * j2);
            QRc qRc = (QRc) this.A00;
            String str = qRc.A05;
            if (str != null) {
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d:%02d", Long.valueOf(j2), Long.valueOf(j3));
                csz.A0p(strLocaleSafe);
                qRc.setText(3C9.A0H(str, "%1$s", strLocaleSafe));
                return;
            }
            return;
        }
        long jA0E2 = 18k.A0E(j);
        String str2 = String.format(Locale.ROOT, "%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jA0E2 / 60), Long.valueOf(jA0E2 % 60)}, 2));
        LCC lcc = (LCC) this.A00;
        lcc.A05.setText(str2);
        lcc.A03.setVisibility(0);
        if (jA0E2 > 0) {
            TextView textView = lcc.A05;
            List listA0D = 39F.A0D(textView.getText().toString(), ":", 0);
            if ((listA0D.size() == 2 ? (18n.A01(Skh.A1Q(18k.A0y(listA0D, 0))) * 60) + 18n.A01(Skh.A1Q(18k.A0y(listA0D, 1))) : 0) % 5 == 0) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.5f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "scaleX", 1.0f, 1.15f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView, "scaleY", 1.0f, 1.15f, 1.0f);
                ImageView imageView = lcc.A01;
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.5f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, 1.15f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, 1.15f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                animatorSet.setDuration(400L);
                animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
                0Hq.A00(animatorSet);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC1696LAm(QRc qRc, long j) {
        super(j, 1000L);
        this.A00 = qRc;
    }
}
