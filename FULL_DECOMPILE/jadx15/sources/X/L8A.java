package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;
import app.hushmessenger.extension.TonePalette;
import com.fbpay.w3c.CardDetails;
import com.meta.metaai.aistudio.immersivethread.view.NetworkImageView;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8A extends Sl8 {
    public final int $t;
    public final Object A00;

    public L8A(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void Edm(Drawable drawable, Throwable th, long j) {
        Function0 function0;
        String strA00;
        switch (this.$t) {
            case 0:
                C2986Llm c2986Llm = (C2986Llm) this.A00;
                emx emxVar = c2986Llm.A00;
                Integer num = 0Rv.A00;
                Integer num2 = 0Rv.A01;
                CardDetails cardDetails = c2986Llm.A01;
                e9u.A00(emxVar, cardDetails.A06, cardDetails.A03, num, num2, cardDetails.A0C);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                function0 = (Function0) this.A00;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((G5S) this.A00).A08.getValue();
                bMz.A01(400895408, (short) 467);
                return;
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 10:
            default:
                return;
            case 7:
                5vP r1 = (5vP) this.A00;
                r1.A06 = false;
                JiI jiI = r1.A05;
                if (jiI != null) {
                    I0h i0h = jiI.A00;
                    if (i0h.A0B) {
                        return;
                    }
                    i0h.A0B = true;
                    RqG rqGA05 = I0h.A05(i0h);
                    int i = i0h.A0F;
                    if (th == null || (strA00 = th.getMessage()) == null) {
                        strA00 = ANQ.A00(142);
                    }
                    RqG.A03(rqGA05, strA00, 475540147, i);
                    return;
                }
                return;
            case 8:
                LAG lag = (LAG) this.A00;
                if (lag.A00) {
                    lag.A00 = false;
                    lag.invalidateSelf();
                    return;
                }
                return;
            case 11:
                function0 = ((GZA) this.A00).A07;
                if (function0 == null) {
                    return;
                }
                break;
            case 12:
                EPA epa = (EPA) this.A00;
                Dhh.A1Q(epa.A08);
                epa.A0A = false;
                if (th == null) {
                    th = new IOException("Idea image decode failed");
                }
                epa.A04.Fpa(th);
                return;
            case 13:
                Function3 function3 = ((NetworkImageView) this.A00).A03;
                if (function3 != null) {
                    function3.invoke(Long.valueOf(j), drawable, th);
                    return;
                }
                return;
            case 14:
                MKZ mkz = ((MLI) this.A00).A01;
                MDK mdk = MDK.LOAD_FAILED;
                if (Dhh.A1Z(mkz.A00)) {
                    mkz.A01.invoke(mdk);
                    return;
                }
                return;
        }
        function0.invoke();
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [android.widget.ImageView, com.meta.metaai.aistudio.immersivethread.view.NetworkImageView] */
    public void Eej(Drawable drawable, 5Md r10, int i, long j) {
        Function1 function1;
        Object objValueOf;
        String str;
        switch (this.$t) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((G5S) this.A00).A08.getValue();
                bMz.A01(400895408, (short) 467);
                return;
            case 3:
                if (drawable != null) {
                    ((MK4) this.A00).A00.setBackground(drawable);
                    return;
                }
                return;
            case 4:
                if (drawable instanceof 5TU) {
                    ANR.A1M(this.A00, drawable);
                    return;
                }
                return;
            case 5:
                C6608NOf.A02((2Vu) this.A00, 80);
                return;
            case 6:
                if (drawable instanceof 5TU) {
                    C4654MYc c4654MYc = (C4654MYc) this.A00;
                    if (c4654MYc.A00 == null) {
                        Drawable drawable2 = (5TU) drawable;
                        c4654MYc.A00 = drawable2;
                        drawable2.A02(new 6Kz(((5TU) drawable2).A02));
                        ((5TU) drawable2).A0F = new C5631Mt1(c4654MYc);
                        79P r0 = ((5TU) drawable2).A02;
                        if (r0 != null) {
                            r0.FMe();
                        }
                        C4608MWh c4608MWh = c4654MYc.A01;
                        if (c4608MWh != null) {
                            C1731LCa c1731LCa = c4608MWh.A00;
                            float f = NestedScrollView.A0T;
                            c1731LCa.A0K.setImageDrawable(drawable2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                5vP r4 = (5vP) this.A00;
                5vP.A00(r10, r4);
                r4.A06 = true;
                JiI jiI = r4.A05;
                if (jiI != null) {
                    switch (i) {
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            str = "network";
                            break;
                        case 3:
                            str = "disk_cache";
                            break;
                        case 4:
                        case 5:
                        case 6:
                            str = "memory_cache";
                            break;
                        case 7:
                            str = "local";
                            break;
                        default:
                            str = "unknown";
                            break;
                    }
                    I0h i0h = jiI.A00;
                    if (!i0h.A0B) {
                        i0h.A0B = true;
                        RqG rqGA05 = I0h.A05(i0h);
                        int i2 = i0h.A0F;
                        rqGA05.A0C(i2, "pipeline_state", str);
                        RqG.A00(I0h.A05(i0h)).markerPoint(475540147, i2, "image_load_end");
                        RqG.A01(I0h.A05(i0h), 475540147, i2);
                    }
                }
                if (r4.A07 && !r4.A08) {
                    r4.A01();
                }
                if (drawable != null) {
                    Rect rectCopyBounds = drawable.copyBounds();
                    csz.A0a(rectCopyBounds);
                    try {
                        int intrinsicWidth = drawable.getIntrinsicWidth();
                        if (intrinsicWidth < 1) {
                            intrinsicWidth = 1;
                        }
                        int intrinsicHeight = drawable.getIntrinsicHeight();
                        if (intrinsicHeight < 1) {
                            intrinsicHeight = 1;
                        }
                        float fMax = 100.0f / Math.max(intrinsicWidth, intrinsicHeight);
                        if (fMax > 1.0f) {
                            fMax = 1.0f;
                        }
                        int i3 = (int) (intrinsicWidth * fMax);
                        if (i3 < 1) {
                            i3 = 1;
                        }
                        int i4 = (int) (intrinsicHeight * fMax);
                        if (i4 < 1) {
                            i4 = 1;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                        csz.A0a(bitmapCreateBitmap);
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        Rect rectCopyBounds2 = drawable.copyBounds();
                        csz.A0a(rectCopyBounds2);
                        try {
                            drawable.setBounds(0, 0, i3, i4);
                            drawable.draw(canvas);
                            drawable.setBounds(rectCopyBounds2);
                            drawable.setBounds(rectCopyBounds);
                            try {
                                TZU tzuA02 = UsE.A02(bitmapCreateBitmap);
                                r4.setBackground(Fv6.A08(GradientDrawable.Orientation.TOP_BOTTOM, tzuA02.A00, tzuA02.A01));
                                return;
                            } finally {
                                bitmapCreateBitmap.recycle();
                            }
                        } catch (Throwable th) {
                            drawable.setBounds(rectCopyBounds2);
                            throw th;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            case 8:
                LAG lag = (LAG) this.A00;
                boolean zA1T = 001.A1T(drawable);
                if (lag.A00 != zA1T) {
                    lag.A00 = zA1T;
                    lag.invalidateSelf();
                    return;
                }
                return;
            case 9:
                ((C5326MmW) this.A00).A0B(0Rv.A00);
                return;
            case 10:
                Fv3.A1W(this.A00);
                return;
            case 11:
                function1 = ((GZA) this.A00).A08;
                if (function1 == null) {
                    return;
                } else {
                    objValueOf = Integer.valueOf(i);
                }
                break;
            case 12:
                EPA epa = (EPA) this.A00;
                5Jf r1 = epa.A08;
                if (r1 != null) {
                    r1.AUe((CancellationException) null);
                }
                epa.A0A = true;
                epa.A00 = 0;
                epa.A01(false);
                epa.A00(false);
                epa.A04.Fpa((Object) null);
                return;
            case 13:
                if (r10 == null) {
                    ((ImageView) this.A00).setScaleType(ImageView.ScaleType.CENTER_CROP);
                    return;
                }
                int width = r10.getWidth();
                int height = r10.getHeight();
                ?? r2 = (NetworkImageView) this.A00;
                r2.A01 = AbstractC1603L6w.A0s(width, height);
                r2.setScaleType(r2.A04 ? ImageView.ScaleType.MATRIX : width > height ? ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP);
                if (r2.A04) {
                    NetworkImageView.A01(r2, width, height);
                }
                function1 = r2.A02;
                if (function1 == null) {
                    return;
                }
                02y r3 = r2.A05.A00;
                objValueOf = r3 == null ? null : r3.second;
                break;
                break;
            case 14:
                MKZ mkz = ((MLI) this.A00).A01;
                MDK mdk = drawable == null ? MDK.EMPTY_RESULT : MDK.LOADED;
                if (Dhh.A1Z(mkz.A00)) {
                    mkz.A01.invoke(mdk);
                    return;
                }
                return;
            default:
                return;
        }
        function1.invoke(objValueOf);
    }

    public void Ejg(long j, Throwable th) {
    }

    public void Ejk(5Md r3, long j) {
        switch (this.$t) {
            case 7:
                5vP r1 = (5vP) this.A00;
                if (!r1.A06) {
                    5vP.A00(r3, r1);
                    r1.A06 = true;
                    if (r1.A07 && !r1.A08) {
                        r1.A01();
                        break;
                    }
                }
                break;
            case 12:
                EPA epa = (EPA) this.A00;
                Dhh.A1Q(epa.A08);
                epa.A01(false);
                break;
        }
    }

    public void EvI(Drawable drawable, long j) {
        if (12 - this.$t != 0 || drawable == null || drawable == 8vM.A00) {
            return;
        }
        EPA epa = (EPA) this.A00;
        Dhh.A1Q(epa.A08);
        epa.A01(false);
    }

    public void F04(long j) {
        if (8 - this.$t == 0) {
            LAG lag = (LAG) this.A00;
            if (lag.A00) {
                lag.A00 = false;
                lag.invalidateSelf();
            }
        }
    }

    public void F8t(long j, Object obj) {
        switch (this.$t) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((G5S) this.A00).A08.getValue();
                bMz.A00(400895408);
                break;
            case 8:
                LAG lag = (LAG) this.A00;
                if (lag.A00) {
                    lag.A00 = false;
                    lag.invalidateSelf();
                }
                break;
            case 12:
                ((EPA) this.A00).A00(false);
                break;
        }
    }
}
