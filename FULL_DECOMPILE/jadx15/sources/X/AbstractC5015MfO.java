package X;

import android.graphics.drawable.GradientDrawable;

/* JADX INFO: renamed from: X.MfO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5015MfO {
    public static final long A00;
    public static final long A01;
    public static final long A02;
    public static final long A03;
    public static final long A04;
    public static final long A05;
    public static final long A06;
    public static final long A07;
    public static final long A08;
    public static final MGY A09;
    public static final MGY A0A = MGY.A07;
    public static final MGY A0B;
    public static final MGY A0C;

    static {
        MGY mgy = MGY.A0D;
        A09 = mgy;
        A0B = mgy;
        long jA09 = 2J6.A09();
        A03 = jA09;
        A02 = jA09;
        long jA0E = 2J6.A0E();
        A07 = 2J6.A0M();
        A01 = jA0E;
        A00 = jA0E;
        A08 = jA0E;
        A0C = MGY.A0h;
        A06 = 2J6.A0G();
        A04 = jA0E;
        A05 = jA09;
    }

    public static final GradientDrawable A00(65P r4, Integer num, float f, int i, int i2) {
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        gradientDrawableA09.setShape(0);
        gradientDrawableA09.setCornerRadius(f);
        gradientDrawableA09.setColor(i);
        gradientDrawableA09.setStroke(Fv4.A02(r4, i2), 4HW.A04(num, 0));
        return gradientDrawableA09;
    }
}
