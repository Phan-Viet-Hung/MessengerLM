package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.viewer.animation.MontageViewerReactionsComposerEmojiView;
import com.facebook.widget.CustomFrameLayout;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M2V extends CustomFrameLayout implements Q8V {
    public AnimatorSet A00;
    public FbUserSession A01;
    public VgX A02;
    public MontageViewerReactionsComposerEmojiView A03;
    public boolean A04;

    public static final ObjectAnimator A00(View view, float f, float f2, long j) {
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", f, f2), PropertyValuesHolder.ofFloat("scaleY", f, f2)).setDuration(j);
        csz.A0a(duration);
        return duration;
    }

    public void Fjj(VgX vgX) {
        this.A02 = vgX;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Multi-variable type inference failed */
    public void Fsu(Rect rect, String str, int i, int i2, int i3) throws 0S4 {
        AnimatorSet animatorSetA0I;
        int i4;
        csz.A0q(str, 0);
        reset();
        MontageViewerReactionsComposerEmojiView montageViewerReactionsComposerEmojiView = this.A03;
        if (montageViewerReactionsComposerEmojiView != null) {
            4bk r1 = (4bk) 190.A03(213005);
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            montageViewerReactionsComposerEmojiView.A07(str, true, r1.A06(fbUserSession));
            if (rect != null) {
                montageViewerReactionsComposerEmojiView.setTranslationX(-(i2 - rect.right));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "translationX", -(i2 / 2.0f));
                AbstractC1601L6u.A1B(objectAnimatorOfFloat);
                objectAnimatorOfFloat.setDuration(1300L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "translationY", (-i3) / 2.0f);
                objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.0f, 0.5f, 0.75f, 0.95f));
                objectAnimatorOfFloat2.setDuration(650L);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "scaleX", 4.0f);
                objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.0f, 0.5f, 0.75f, 0.95f));
                objectAnimatorOfFloat3.setDuration(650L);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "scaleY", 4.0f);
                objectAnimatorOfFloat4.setInterpolator(new PathInterpolator(0.0f, 0.5f, 0.75f, 0.95f));
                objectAnimatorOfFloat4.setDuration(650L);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "translationY", -i3);
                objectAnimatorOfFloat5.setInterpolator(new PathInterpolator(0.25f, 0.05f, 1.0f, 0.5f));
                objectAnimatorOfFloat5.setDuration(650L);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "scaleX", 0.5f);
                objectAnimatorOfFloat6.setInterpolator(new PathInterpolator(0.25f, 0.05f, 1.0f, 0.5f));
                objectAnimatorOfFloat6.setDuration(650L);
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "scaleY", 0.5f);
                objectAnimatorOfFloat7.setInterpolator(new PathInterpolator(0.25f, 0.05f, 1.0f, 0.5f));
                objectAnimatorOfFloat7.setDuration(650L);
                animatorSetA0I = new AnimatorSet();
                animatorSetA0I.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                animatorSetA0I.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
                animatorSetA0I.play(objectAnimatorOfFloat2).before(objectAnimatorOfFloat5);
                animatorSetA0I.play(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6).with(objectAnimatorOfFloat7);
                i4 = 4;
            } else {
                ViewGroup.LayoutParams layoutParams = montageViewerReactionsComposerEmojiView.getLayoutParams();
                int iA02 = layoutParams != null ? layoutParams.width : 4al.A02(18l.A0A(getContext()), 40.0f);
                float f = (iA02 - i2) / 2;
                float f2 = (iA02 - i3) / 2;
                Context context = getContext();
                int iA03 = 4al.A02(18l.A0A(context), 20.0f);
                float f3 = iA03;
                AnimatorSet animatorSet = new AnimatorSet();
                float f4 = f2 - f3;
                ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(montageViewerReactionsComposerEmojiView, PropertyValuesHolder.ofFloat("translationX", f, f), PropertyValuesHolder.ofFloat("translationY", f2, f4)).setDuration(200L);
                csz.A0a(duration);
                ObjectAnimator duration2 = ObjectAnimator.ofPropertyValuesHolder(montageViewerReactionsComposerEmojiView, PropertyValuesHolder.ofFloat("translationX", f, f), PropertyValuesHolder.ofFloat("translationY", f4, f2 - (f3 / 2.0f))).setDuration(200L);
                csz.A0a(duration2);
                animatorSet.playTogether(AbstractC1602L6v.A0I(duration, duration2), AbstractC1602L6v.A0I(A00(montageViewerReactionsComposerEmojiView, 1.0f, 1.1f, 200L), A00(montageViewerReactionsComposerEmojiView, 1.1f, 1.0f, 200L)));
                float fA02 = (4al.A02(18l.A0A(context), 40.0f) + iA02) - i3;
                float fA03 = (4al.A02(18l.A0A(context), 16.0f) + iA02) - i2;
                float f5 = f - fA03;
                float f6 = (f2 - (iA03 / 2)) - fA02;
                float f7 = fA03 - f5;
                float f8 = (2.0f * f6) + fA02;
                float f9 = 90.0f;
                float f10 = 0.0f;
                if (f5 < 0.0f) {
                    f10 = 180.0f;
                    if (f6 < 0.0f) {
                        f8 = fA02;
                        fA02 = f8;
                        f10 = -90.0f;
                    }
                } else {
                    f7 = f;
                    f = f7;
                    if (f6 < 0.0f) {
                        f8 = fA02;
                        fA02 = f8;
                    } else {
                        f9 = -90.0f;
                    }
                }
                Path pathA0G = AbstractC1600L6t.A0G();
                pathA0G.arcTo(new RectF(f, fA02, f7, f8), f10, f9);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new C5352Mmw(montageViewerReactionsComposerEmojiView, pathA0G, 3));
                valueAnimatorOfFloat.setDuration(500L);
                ObjectAnimator objectAnimatorA00 = A00(montageViewerReactionsComposerEmojiView, 1.0f, 0.5f, 500L);
                ObjectAnimator duration3 = ObjectAnimator.ofFloat(montageViewerReactionsComposerEmojiView, "alpha", 1.0f, 0.5f).setDuration(500L);
                csz.A0a(duration3);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(valueAnimatorOfFloat, objectAnimatorA00, duration3);
                animatorSetA0I = AbstractC1602L6v.A0I(animatorSet, animatorSet2);
                i4 = 5;
            }
            animatorSetA0I.addListener(new L8Z(this, i4));
            this.A00 = animatorSetA0I;
            0Hq.A00(animatorSetA0I);
        }
    }

    public void reset() {
        this.A04 = true;
        AnimatorSet animatorSet = this.A00;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.A00 = null;
        this.A04 = false;
        MontageViewerReactionsComposerEmojiView montageViewerReactionsComposerEmojiView = this.A03;
        if (montageViewerReactionsComposerEmojiView != null) {
            montageViewerReactionsComposerEmojiView.setTranslationX(0.0f);
            montageViewerReactionsComposerEmojiView.setTranslationY(0.0f);
            montageViewerReactionsComposerEmojiView.setScaleX(1.0f);
            montageViewerReactionsComposerEmojiView.setScaleY(1.0f);
            montageViewerReactionsComposerEmojiView.setAlpha(1.0f);
            montageViewerReactionsComposerEmojiView.setImageDrawable(null);
            montageViewerReactionsComposerEmojiView.A00 = -1;
            montageViewerReactionsComposerEmojiView.A03 = null;
            montageViewerReactionsComposerEmojiView.A04 = false;
            montageViewerReactionsComposerEmojiView.A05 = false;
        }
    }
}
