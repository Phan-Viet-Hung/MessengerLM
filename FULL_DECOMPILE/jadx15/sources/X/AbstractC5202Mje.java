package X;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mje, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5202Mje {
    public static final 0V3 A00 = C6566NMo.A06(97);
    public static final 0V3 A01 = C6566NMo.A06(98);

    public static final void A00(Typeface typeface, 3DF r11, int i, int i2, int i3) {
        csz.A0h(r11);
        1kA r5 = 1kA.A00();
        NTL ntl = r5.A00;
        if (!ntl.E2A()) {
            ntl.G0H("fds_text_apply_cap_height_baseline_spacing", new NNV(typeface, r5, r11, i, i2, i3, 0));
            return;
        }
        int[] iArrA01 = A01(typeface, r5, i);
        int i4 = iArrA01[2];
        r11.A1d(2J8.A09, i2 - iArrA01[1]);
        r11.A1d(2J8.A03, i3 - i4);
    }

    public static final int[] A01(Typeface typeface, 1kA r14, int i) {
        Object objG0G;
        Object obj;
        int size;
        csz.A0q(typeface, 1);
        C2366Lap c2366Lap = new C2366Lap();
        c2366Lap.A00 = i;
        c2366Lap.A01 = typeface;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        NTL ntl = r14.A00;
        if (ntl.E2A()) {
            0V3 r8 = A00;
            synchronized (r8.getValue()) {
                obj = ((java.util.Map) r8.getValue()).get(c2366Lap);
                size = ((java.util.Map) r8.getValue()).size();
            }
            if (obj != null) {
                r14.A01("cache_result", "hit");
                r14.A01("cache_size", String.valueOf(size));
                objG0G = (int[]) obj;
            } else {
                r14.A01("cache_result", "miss");
                r14.A01("cache_size", String.valueOf(size));
                r14.A01("text_size_px", String.valueOf(i));
                AbstractC1603L6w.A0z(typeface, r14);
                0V3 r7 = A01;
                MY7 my7 = (MY7) ((0Kp) r7.getValue()).A5R();
                if (my7 == null) {
                    my7 = new MY7();
                    r14.A01("pool_result", "miss");
                } else {
                    r14.A01("pool_result", "hit");
                }
                Paint paint = my7.A01;
                Rect rect = my7.A02;
                Paint.FontMetricsInt fontMetricsInt = my7.A00;
                paint.setTextSize(i);
                paint.setTypeface(typeface);
                paint.getFontMetricsInt(fontMetricsInt);
                paint.getTextBounds("T", 0, "T".length(), rect);
                int iHeight = rect.height();
                objG0G = new int[]{iHeight, (-fontMetricsInt.ascent) - iHeight, fontMetricsInt.descent};
                ((0Kp) r7.getValue()).FSf(my7);
                synchronized (r8.getValue()) {
                    ((java.util.Map) r8.getValue()).put(c2366Lap, objG0G);
                }
            }
        } else {
            objG0G = ntl.G0G("fds_text_cache_cap_height_lookup", new NMO(i, 1, typeface, r14, c2366Lap));
        }
        return (int[]) objG0G;
    }
}
