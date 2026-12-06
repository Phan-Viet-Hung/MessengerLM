package X;

import android.graphics.Typeface;
import android.text.Layout;

/* JADX INFO: renamed from: X.Mjj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5207Mjj {
    public static volatile Typeface A04;
    public static volatile Typeface A05;
    public static volatile Typeface A06;
    public static volatile Typeface A07;
    public static final Typeface A02 = Typeface.DEFAULT;
    public static final Typeface A01 = Typeface.DEFAULT_BOLD;
    public static final float A00 = AbstractC1601L6u.A0E().scaledDensity;
    public static final java.util.Map A03 = 7Br.A1A();

    public static Typeface A00(Vln vln, int i) {
        int i2 = vln.getInt(i, 400);
        if (i2 == 100 || i2 == 200) {
            if (A07 == null) {
                A07 = Typeface.create("sans-serif-thin", 0);
            }
            return A07;
        }
        if (i2 == 300) {
            if (A05 == null) {
                A05 = Typeface.create("sans-serif-light", 0);
            }
            return A05;
        }
        if (i2 == 400) {
            return A02;
        }
        if (i2 == 500) {
            if (A06 == null) {
                A06 = Typeface.create("sans-serif-medium", 0);
            }
            return A06;
        }
        if (i2 == 600 || i2 == 700) {
            return A01;
        }
        if (i2 != 800 && i2 != 900) {
            throw 001.A0O(String.format("Unexpected font weight: %d", 001.A1Y(i2)));
        }
        if (A04 == null) {
            A04 = Typeface.create("sans-serif-black", 0);
        }
        return A04;
    }

    public static Layout.Alignment A01(String str) {
        char cCharAt = 0;
        try {
            cCharAt = str.charAt(0);
        } catch (Exception unused) {
        }
        if (cCharAt != 'C') {
            return (cCharAt == 'E' || cCharAt == 'R') ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }
}
