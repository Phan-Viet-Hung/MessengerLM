package X;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.AppCompatImageView;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.aistudio.immersivethread.view.StackedMediaView;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ml8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5281Ml8 {
    public View A00;
    public View A01;
    public MCE A02;
    public MCE A03;
    public MCE A04;
    public StackedMediaView A05;
    public ConcurrentLinkedQueue A06;
    public Function1 A07;
    public boolean A08;

    public static long A00(View view) {
        Interpolator interpolator = iTx.A00;
        ViewPropertyAnimator viewPropertyAnimatorA03 = iTx.A03(view, new C6567NMp(115));
        if (viewPropertyAnimatorA03 == null) {
            return 0L;
        }
        viewPropertyAnimatorA03.start();
        return 500L;
    }

    public static final void A01(C5281Ml8 c5281Ml8) {
        C5155Mhu c5155Mhu = (C5155Mhu) c5281Ml8.A06.peek();
        if (c5155Mhu == null) {
            c5281Ml8.A08 = false;
            return;
        }
        C1618L7l c1618L7lA04 = C1618L7l.A04(c5281Ml8, 86);
        if (c5155Mhu.A07) {
            A03(c5281Ml8, c5155Mhu, C6571NMt.A02(c5155Mhu, c1618L7lA04, c5281Ml8, 94));
        } else {
            A02(c5281Ml8, c5155Mhu, C6571NMt.A02(c5155Mhu, c1618L7lA04, c5281Ml8, 93));
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    public static final void A02(C5281Ml8 c5281Ml8, C5155Mhu c5155Mhu, Function0 function0) {
        long jA02;
        c5281Ml8.A08 = true;
        MCE mce = c5155Mhu.A02;
        AppCompatImageView appCompatImageView = c5281Ml8.A05.A02;
        long jA01 = 0;
        if (c5281Ml8.A03 != mce && appCompatImageView.getVisibility() == 0) {
            c5281Ml8.A03 = mce;
            switch (mce.ordinal()) {
                case TonePalette.NEUTRAL /* 1 */:
                case 8:
                    Interpolator interpolator = iTx.A00;
                    jA01 = iTx.A02(appCompatImageView, C6567NMp.A08(119));
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    Interpolator interpolator2 = iTx.A00;
                    C6567NMp c6567NMpA08 = C6567NMp.A08(120);
                    iTx.A04(appCompatImageView);
                    ViewPropertyAnimator viewPropertyAnimatorWithEndAction = appCompatImageView.animate().x(0.0f).y(0.0f).alpha(1.0f).scaleX(1.25f).scaleY(1.25f).setDuration(1200L).setInterpolator(iTx.A00).withEndAction(new N9S(c6567NMpA08));
                    csz.A0a(viewPropertyAnimatorWithEndAction);
                    viewPropertyAnimatorWithEndAction.start();
                    jA01 = 1200;
                    break;
                case 3:
                    jA01 = A00(appCompatImageView);
                    break;
                case 5:
                    Interpolator interpolator3 = iTx.A00;
                    appCompatImageView.setAlpha(0.0f);
                    break;
                case 6:
                    View view = c5281Ml8.A01;
                    Interpolator interpolator4 = iTx.A00;
                    jA01 = iTx.A00(appCompatImageView, view, C6567NMp.A08(116));
                    break;
                case 7:
                    Interpolator interpolator5 = iTx.A00;
                    jA01 = iTx.A01(appCompatImageView, C6567NMp.A08(118));
                    break;
            }
        }
        if (c5155Mhu.A08) {
            jA02 = 0;
            if (c5281Ml8.A04 != mce) {
                View view2 = c5281Ml8.A00;
                if (view2.getVisibility() == 0) {
                    boolean zA1U = 001.A1U(c5281Ml8.A04);
                    c5281Ml8.A04 = mce;
                    switch (mce.ordinal()) {
                        case TonePalette.NEUTRAL /* 1 */:
                        case 8:
                            Interpolator interpolator6 = iTx.A00;
                            jA02 = iTx.A02(view2, C6567NMp.A08(119));
                            break;
                        case 3:
                            jA02 = A00(view2);
                            break;
                        case 4:
                        case 5:
                            Interpolator interpolator7 = iTx.A00;
                            view2.setAlpha(0.0f);
                            break;
                        case 6:
                            View view3 = c5281Ml8.A01;
                            Interpolator interpolator8 = iTx.A00;
                            if (!zA1U) {
                                jA02 = iTx.A00(view2, view3, C6567NMp.A08(116));
                            } else {
                                C6567NMp c6567NMpA09 = C6567NMp.A08(117);
                                csz.A0q(view3, 1);
                                view2.post(new VV3(view2, view3, c6567NMpA09));
                                jA02 = 0;
                            }
                            break;
                        case 7:
                            Interpolator interpolator9 = iTx.A00;
                            jA02 = iTx.A01(view2, C6567NMp.A08(118));
                            break;
                    }
                }
            }
        } else {
            c5281Ml8.A04 = MCE.HIDE;
            View view4 = c5281Ml8.A00;
            Interpolator interpolator10 = iTx.A00;
            csz.A0n(view4);
            view4.setAlpha(0.0f);
            jA02 = 0;
        }
        MCE mce2 = c5155Mhu.A01;
        C1729LBx c1729LBx = c5281Ml8.A05.A01;
        long jA03 = 0;
        if (c5281Ml8.A02 != mce2 && c1729LBx.getVisibility() == 0) {
            c5281Ml8.A02 = mce2;
            int iOrdinal = mce2.ordinal();
            if (iOrdinal == 8) {
                Interpolator interpolator11 = iTx.A00;
                jA03 = iTx.A02(c1729LBx, C6567NMp.A08(119));
            } else if (iOrdinal == 3) {
                jA03 = A00(c1729LBx);
            } else if (iOrdinal == 1) {
                Interpolator interpolator12 = iTx.A00;
                jA03 = iTx.A02(c1729LBx, C6567NMp.A08(119));
            }
        }
        c5281Ml8.A01.postDelayed(new N9M(function0), Math.max(jA01, Math.max(jA03, jA02)));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.view.NetworkImageView] */
    public static final void A03(C5281Ml8 c5281Ml8, C5155Mhu c5155Mhu, Function0 function0) {
        Number numberA0b;
        boolean z;
        StackedMediaView stackedMediaView = c5281Ml8.A05;
        C4751Mb3 c4751Mb3 = c5155Mhu.A00;
        C6615NOm c6615NOmA04 = C6615NOm.A04(function0, c5281Ml8, 42);
        L82 l82A01 = L82.A01(111);
        C1729LBx c1729LBx = stackedMediaView.A01;
        c1729LBx.A06 = c6615NOmA04;
        c1729LBx.A05 = l82A01;
        c1729LBx.setVisibility(001.A1T(c4751Mb3) ? 0 : 8);
        ?? r3 = stackedMediaView.A02;
        r3.setVisibility(8);
        if (c4751Mb3 != null) {
            int i = 0;
            MZa mZa = c1729LBx.A02;
            String str = c4751Mb3.A01;
            boolean zA00 = mZa.A00(str);
            if (zA00 && 18m.A1V(c1729LBx.A03, false)) {
                Function1 function1 = c1729LBx.A06;
                if (function1 != null) {
                    function1.invoke(c4751Mb3);
                }
            } else {
                if (zA00) {
                    z = 18m.A1V(c1729LBx.A03, false) ? false : true;
                }
                c1729LBx.A03 = false;
                List list = c1729LBx.A04;
                C1730LBy c1730LBy = (C1730LBy) list.get(c1729LBx.A00);
                02y r0 = mZa.A00;
                boolean z2 = (r0 == null || r0.second == null || z) ? false : true;
                mZa.A00 = 02y.A00(Long.valueOf(002.A08()), str);
                int i2 = (c1729LBx.A00 + 1) % 2;
                C1730LBy c1730LBy2 = (C1730LBy) list.get(i2);
                if (z2) {
                    c1730LBy.A02 = null;
                    c1730LBy.A01 = null;
                    c1730LBy2.A02 = new NNK(i2, 4, c1730LBy, c1730LBy2, c1729LBx);
                    c1730LBy2.A00(c4751Mb3);
                    c1730LBy2.A01 = c1729LBx.A05;
                    i = 500;
                } else {
                    c1730LBy.setAlpha(1.0f);
                    c1730LBy.A02 = c1729LBx.A06;
                    c1730LBy.A01 = c1729LBx.A05;
                    c1730LBy.A00(c4751Mb3);
                }
            }
            numberA0b = Integer.valueOf(i);
        } else {
            numberA0b = 18m.A0b();
        }
        r3.A02(null);
        numberA0b.longValue();
    }
}
