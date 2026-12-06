package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.meta.metaai.aistudio.immersivethread.embodiment.render.AlphaMaskTextureViewRenderer;
import com.meta.metaai.aistudio.immersivethread.view.StackedMediaView;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.webrtc.EglThread;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCC extends FrameLayout implements ifp {
    public CountDownTimer A00;
    public ImageView A01;
    public LinearLayout A02;
    public LinearLayout A03;
    public TextView A04;
    public TextView A05;
    public C4705MaH A06;
    public C4601MWa A07;
    public C5281Ml8 A08;
    public AlphaMaskTextureViewRenderer A09;
    public C4732Mak A0A;
    public StackedMediaView A0B;
    public List A0C;
    public boolean A0D;
    public boolean A0E;
    public Integer A0F;

    public static final void A00(LCC lcc, Integer num) {
        int iIntValue;
        C4732Mak c4732Mak = lcc.A0A;
        if (c4732Mak != null) {
            boolean z = true;
            if (!c4732Mak.A00 || num == null) {
                return;
            }
            int iIntValue2 = num.intValue();
            if (iIntValue2 >= 5) {
                C4601MWa c4601MWa = lcc.A07;
                if (c4601MWa != null) {
                    Bundle bundleA06 = 001.A06();
                    bundleA06.putString("game_mode", "WIN");
                    c4601MWa.A00.getParentFragmentManager().A1T("game_result", bundleA06);
                }
                if (iIntValue2 > 5) {
                    return;
                }
            }
            Integer num2 = lcc.A0F;
            int i = 0;
            if (num2 == null) {
                iIntValue = 0;
            } else {
                z = num2.intValue() != iIntValue2;
                iIntValue = num2.intValue();
            }
            lcc.A0F = num;
            int i2 = 0;
            for (Object obj : lcc.A0C) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                ImageView imageView = (ImageView) obj;
                int i4 = 2132542255;
                if (i2 < iIntValue2) {
                    i4 = 2132542256;
                }
                imageView.setImageResource(i4);
                i2 = i3;
            }
            LinearLayout linearLayout = lcc.A02;
            if (iIntValue2 <= 0 && iIntValue2 != 0) {
                i = 8;
            }
            linearLayout.setVisibility(i);
            if (!z || iIntValue2 <= iIntValue) {
                return;
            }
            for (int i5 = iIntValue; i5 < iIntValue2; i5++) {
                ImageView imageView2 = (ImageView) lcc.A0C.get(i5);
                imageView2.clearAnimation();
                imageView2.setImageResource(2132542255);
                imageView2.setScaleX(1.0f);
                imageView2.setScaleY(1.0f);
                imageView2.setAlpha(1.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "scaleX", 1.0f, 2.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView2, "scaleY", 1.0f, 2.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView2, "alpha", 1.0f, 0.1f);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView2, "scaleX", 2.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView2, "scaleY", 2.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView2, "alpha", 0.1f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                animatorSet.setDuration(200L);
                animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                animatorSet2.setDuration(300L);
                animatorSet2.setInterpolator(new BounceInterpolator());
                C1677L9t.A00(animatorSet, imageView2, 12);
                AnimatorSet animatorSetA0I = AbstractC1602L6v.A0I(animatorSet, animatorSet2);
                animatorSetA0I.setStartDelay(((long) (i5 - iIntValue)) * 100);
                0Hq.A00(animatorSetA0I);
            }
            LinearLayout linearLayout2 = lcc.A02;
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(linearLayout2, "scaleX", 1.0f, 1.02f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(linearLayout2, "scaleY", 1.0f, 1.02f, 1.0f);
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8);
            animatorSet3.setDuration(500L);
            animatorSet3.setInterpolator(new AccelerateDecelerateInterpolator());
            0Hq.A00(animatorSet3);
        }
    }

    public void AQX(Function0 function0) {
        AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer = this.A09;
        alphaMaskTextureViewRenderer.setVisibility(0);
        alphaMaskTextureViewRenderer.setAlpha(0.0f);
        alphaMaskTextureViewRenderer.A00();
        alphaMaskTextureViewRenderer.A01();
        alphaMaskTextureViewRenderer.A00 = C1664L9f.A03(function0, this, 165);
        C4705MaH c4705MaH = this.A06;
        if (c4705MaH != null) {
            c4705MaH.A01(alphaMaskTextureViewRenderer, "0");
        }
    }

    public void AhA() {
        1ww r0;
        Function1 function1;
        Function0 function0;
        setKeepScreenOn(false);
        this.A0D = false;
        AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer = this.A09;
        AbstractC1600L6t.A1O(alphaMaskTextureViewRenderer);
        alphaMaskTextureViewRenderer.setAlpha(0.0f);
        this.A0B.setAlpha(1.0f);
        C4705MaH c4705MaH = this.A06;
        if (c4705MaH != null && (r0 = AbstractC1601L6u.A0c(c4705MaH.A00).A0A.A02) != null) {
            C5166Mi5 c5166Mi5 = ((MetaAiRsysSdkRealTimeSession) r0).A0C;
            java.util.Map map = c5166Mi5.A07;
            csz.A0Z(map);
            synchronized (map) {
                MMV mmv = new MMV();
                mmv.A00 = alphaMaskTextureViewRenderer;
                mmv.A01 = "0";
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1 = (Function1) map.remove(mmv);
            }
            if (function1 != null) {
                c5166Mi5.A00.A01.remove(function1);
            }
            MMV mmv2 = new MMV();
            mmv2.A00 = alphaMaskTextureViewRenderer;
            mmv2.A01 = "0";
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            synchronized (c5166Mi5.A04) {
                c5166Mi5.A09.remove(mmv2);
                function0 = (Function0) c5166Mi5.A08.remove(mmv2);
            }
            if (function0 != null) {
                function0.invoke();
            }
            VideoRenderSurface videoRenderSurface = c5166Mi5.A03;
            if (videoRenderSurface != null) {
                videoRenderSurface.removeRenderItem("0", new StreamInfo(1, (String) null));
            }
        }
        if (alphaMaskTextureViewRenderer.A02) {
            iUG iug = alphaMaskTextureViewRenderer.A06;
            iUG.A02(iug, "Releasing.");
            CountDownLatch countDownLatch = new CountDownLatch(1);
            synchronized (iug.A0I) {
                EglThread eglThread = iug.A0Q;
                if (eglThread == null) {
                    iUG.A02(iug, "Already released");
                } else {
                    eglThread.handler.removeCallbacks(iug.A0K);
                    eglThread.removeExceptionCallback(iug.A0J);
                    eglThread.handler.postAtFrontOfQueue(new c1S(iug, countDownLatch));
                    eglThread.release();
                    iug.A0Q = null;
                    ThreadUtils.awaitUninterruptibly(countDownLatch);
                    synchronized (iug.A0F) {
                        VideoFrame videoFrame = iug.A0V;
                        if (videoFrame != null) {
                            videoFrame.release();
                        }
                        iug.A0V = null;
                    }
                    iUG.A02(iug, "Releasing done.");
                }
            }
            alphaMaskTextureViewRenderer.A02 = false;
        }
    }

    public void FDp() {
        C5281Ml8 c5281Ml8 = this.A08;
        StackedMediaView stackedMediaView = c5281Ml8.A05;
        AppCompatImageView appCompatImageView = stackedMediaView.A02;
        Interpolator interpolator = iTx.A00;
        iTx.A02(appCompatImageView, C6567NMp.A08(119));
        iTx.A02(stackedMediaView.A01, C6567NMp.A08(119));
        iTx.A02(c5281Ml8.A00, C6567NMp.A08(119));
        CountDownTimer countDownTimer = this.A00;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.A00 = null;
        this.A0E = false;
    }

    public void FLx(Runnable runnable) {
        super.post(runnable);
    }

    public void G35(C5155Mhu c5155Mhu) {
        int iIntValue;
        int iIntValue2;
        C5281Ml8 c5281Ml8 = this.A08;
        ConcurrentLinkedQueue concurrentLinkedQueue = c5281Ml8.A06;
        concurrentLinkedQueue.add(c5155Mhu);
        if (!c5281Ml8.A08 && !concurrentLinkedQueue.isEmpty()) {
            C5281Ml8.A01(c5281Ml8);
        }
        boolean z = c5155Mhu.A08;
        if (this.A0D != z) {
            this.A0D = z;
            if (z) {
                AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer = this.A09;
                alphaMaskTextureViewRenderer.setVisibility(0);
                alphaMaskTextureViewRenderer.setAlpha(1.0f);
            } else {
                StackedMediaView stackedMediaView = this.A0B;
                AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer2 = this.A09;
                Interpolator interpolator = iTx.A00;
                iTx.A05(stackedMediaView, alphaMaskTextureViewRenderer2, C6567NMp.A08(114));
            }
        }
        Integer num = c5155Mhu.A03;
        Integer num2 = c5155Mhu.A05;
        if (num == null || (iIntValue = num.intValue()) < 0 || num2 == null || (iIntValue2 = num2.intValue()) < 1) {
            this.A04.animate().alpha(0.0f).withEndAction(new N9N(this)).start();
        } else {
            int i = iIntValue + 1;
            if (i > iIntValue2) {
                i = iIntValue2;
            }
            TextView textView = this.A04;
            textView.animate().alpha(1.0f).start();
            textView.setText(Fv4.A0l(getContext(), Integer.valueOf(i), num2, 2132020535));
        }
        A00(this, c5155Mhu.A04);
    }
}
