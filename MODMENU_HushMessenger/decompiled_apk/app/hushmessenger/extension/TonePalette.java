package app.hushmessenger.extension;

import android.R;
import android.content.Context;
import android.os.Build;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class TonePalette {
    public static final int ACCENT = 0;
    static final String FALLBACK = "000000 00184A 192E60 324578 4A5C92 6375AC 7C8FC8 97AAE4 B3C5FF DBE1FF EEF0FF FEFBFF FFFFFF;000000 1A1B21 2F3036 46464C 5D5E64 76767D 909097 ABAAB1 C6C6CD E3E2E9 F1F0F7 FEFBFF FFFFFF;000000 191B23 2E3038 45464F 5C5E67 757680 8F909A AAAAB4 C5C6D0 E2E2EC F0F0FA FEFBFF FFFFFF";
    static final double GREY_SEED = 4.0d;
    public static final int NEUTRAL = 1;
    static final double NEUTRAL_CHROMA = 6.0d;
    public static final int NEUTRAL_VARIANT = 2;
    private static final int STEPS = 1000;
    static final String[] STYLES;
    private static final double[][] STYLE_SPECS;
    private static final double XN = 0.95047d;
    private static final double ZN = 1.08883d;
    private volatile int[][] byLightness;
    public final boolean dynamic;
    private final int[][] tones;
    public static final int[] TONES = {0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 95, 99, 100};
    private static final double[] LINEAR = new double[256];

    static {
        for (int i = 0; i < 256; i++) {
            double d = ((double) i) / 255.0d;
            LINEAR[i] = d <= 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
        }
        STYLES = new String[]{"default", "tonal_spot", "neutral", "vibrant", "expressive", "rainbow", "fruit_salad", "monochrome"};
        STYLE_SPECS = new double[][]{new double[]{0.0d, 36.0d, 0.0d, NEUTRAL_CHROMA, 8.0d}, new double[]{0.0d, 12.0d, 0.0d, 2.0d, 2.0d}, new double[]{0.0d, 200.0d, 0.0d, 10.0d, 12.0d}, new double[]{240.0d, 40.0d, 15.0d, 8.0d, 12.0d}, new double[]{0.0d, 48.0d, 0.0d, 0.0d, 0.0d}, new double[]{-50.0d, 48.0d, 0.0d, 10.0d, 16.0d}, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d}};
    }

    TonePalette(int[][] iArr, boolean z) {
        if (iArr.length != 3) {
            throw new IllegalArgumentException("three families, not " + iArr.length);
        }
        for (int[] iArr2 : iArr) {
            if (iArr2.length != TONES.length) {
                throw new IllegalArgumentException("a family has " + iArr2.length + " tones");
            }
        }
        this.tones = new int[3][];
        for (int i = 0; i < 3; i++) {
            this.tones[i] = new int[TONES.length];
            for (int i2 = 0; i2 < TONES.length; i2++) {
                this.tones[i][i2] = iArr[i][i2] | (-16777216);
            }
        }
        this.dynamic = z;
    }

    public static TonePalette fallback() {
        String[] strArrSplit = FALLBACK.split(";");
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 3, TONES.length);
        for (int i = 0; i < 3; i++) {
            String[] strArrSplit2 = strArrSplit[i].trim().split(" ");
            for (int i2 = 0; i2 < TONES.length; i2++) {
                iArr[i][i2] = Integer.parseInt(strArrSplit2[i2], 16) | (-16777216);
            }
        }
        return new TonePalette(iArr, false);
    }

    public static TonePalette of(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                return system(context);
            } catch (RuntimeException e) {
                return fallback();
            }
        }
        return fallback();
    }

    private static TonePalette system(Context context) {
        int[][] iArr = {new int[]{R.color.system_accent1_1000, R.color.system_accent1_900, R.color.system_accent1_800, R.color.system_accent1_700, R.color.system_accent1_600, R.color.system_accent1_500, R.color.system_accent1_400, R.color.system_accent1_300, R.color.system_accent1_200, R.color.system_accent1_100, R.color.system_accent1_50, R.color.system_accent1_10, R.color.system_accent1_0}, new int[]{R.color.system_neutral1_1000, R.color.system_neutral1_900, R.color.system_neutral1_800, R.color.system_neutral1_700, R.color.system_neutral1_600, R.color.system_neutral1_500, R.color.system_neutral1_400, R.color.system_neutral1_300, R.color.system_neutral1_200, R.color.system_neutral1_100, R.color.system_neutral1_50, R.color.system_neutral1_10, R.color.system_neutral1_0}, new int[]{R.color.system_neutral2_1000, R.color.system_neutral2_900, R.color.system_neutral2_800, R.color.system_neutral2_700, R.color.system_neutral2_600, R.color.system_neutral2_500, R.color.system_neutral2_400, R.color.system_neutral2_300, R.color.system_neutral2_200, R.color.system_neutral2_100, R.color.system_neutral2_50, R.color.system_neutral2_10, R.color.system_neutral2_0}};
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 3, TONES.length);
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < TONES.length; i2++) {
                iArr2[i][i2] = context.getColor(iArr[i][i2]);
            }
        }
        return new TonePalette(iArr2, true);
    }

    public static TonePalette fromSeeds(int i, int i2) {
        int[] iArrFamily = family(i2, Double.MAX_VALUE);
        return new TonePalette(new int[][]{family(i, Double.MAX_VALUE), iArrFamily, iArrFamily}, false);
    }

    public static TonePalette fromAccent(int i) {
        int[] iArrFamily = family(i, NEUTRAL_CHROMA);
        return new TonePalette(new int[][]{family(i, Double.MAX_VALUE), iArrFamily, iArrFamily}, false);
    }

    TonePalette styled(String str) {
        int iIndexOf = str == null ? -1 : Arrays.asList(STYLES).indexOf(str);
        if (iIndexOf < 1) {
            return this;
        }
        double[] dArr = STYLE_SPECS[iIndexOf - 1];
        double[] dArrLab = lab(tone(0, 40));
        if (Math.hypot(dArrLab[1], dArrLab[2]) < GREY_SEED) {
            dArrLab = lab(-16226561);
        }
        double dAtan2 = Math.atan2(dArrLab[2], dArrLab[1]);
        return new TonePalette(new int[][]{hueFamily(Math.toRadians(dArr[0]) + dAtan2, dArr[1]), hueFamily(Math.toRadians(dArr[2]) + dAtan2, dArr[3]), hueFamily(dAtan2 + Math.toRadians(dArr[2]), dArr[4])}, this.dynamic);
    }

    private static int[] family(int i, double d) {
        double[] dArrLab = lab(i);
        return hueFamily(Math.atan2(dArrLab[2], dArrLab[1]), Math.min(d, Math.hypot(dArrLab[1], dArrLab[2])));
    }

    private static int[] hueFamily(double d, double d2) {
        double d3;
        double dCos = Math.cos(d);
        double dSin = Math.sin(d);
        int[] iArr = new int[TONES.length];
        for (int i = 0; i < TONES.length; i++) {
            double d4 = TONES[i];
            if (!inGamut(d4, d2 * dCos, d2 * dSin)) {
                double d5 = d2;
                d3 = 0.0d;
                for (int i2 = 0; i2 < 24; i2++) {
                    double d6 = (d3 + d5) / 2.0d;
                    if (inGamut(d4, d6 * dCos, d6 * dSin)) {
                        d3 = d6;
                    } else {
                        d5 = d6;
                    }
                }
            } else {
                d3 = d2;
            }
            iArr[i] = fromLab(d4, d3 * dCos, d3 * dSin);
        }
        return iArr;
    }

    public int tone(int i, int i2) {
        for (int i3 = 0; i3 < TONES.length; i3++) {
            if (TONES[i3] == i2) {
                return this.tones[i][i3];
            }
        }
        throw new IllegalArgumentException("no tone " + i2);
    }

    public int sameLightness(int i, int i2) {
        int[][] iArrBuildTables = this.byLightness;
        if (iArrBuildTables == null) {
            iArrBuildTables = buildTables();
        }
        int iRound = (int) Math.round(lstar(i2) * 10.0d);
        if (iRound < 0) {
            iRound = 0;
        }
        if (iRound > STEPS) {
            iRound = STEPS;
        }
        return (iArrBuildTables[i][iRound] & 16777215) | (i2 & (-16777216));
    }

    private synchronized int[][] buildTables() {
        if (this.byLightness != null) {
            return this.byLightness;
        }
        char c = 1;
        int i = 3;
        int i2 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 3, 1001);
        int i3 = 0;
        while (i3 < i) {
            int length = TONES.length;
            double[][] dArr = new double[length][];
            int i4 = i2;
            while (i4 < TONES.length) {
                int i5 = i3;
                dArr[i4] = lab(this.tones[i5][i4]);
                i4++;
                c = c;
                i3 = i5;
                i = 3;
                i2 = 0;
            }
            Arrays.sort(dArr, new Comparator() { // from class: app.hushmessenger.extension.TonePalette$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Double.compare(((double[]) obj)[0], ((double[]) obj2)[0]);
                }
            });
            int i6 = i2;
            int i7 = i6;
            while (i6 <= STEPS) {
                double d = ((double) i6) * 0.1d;
                while (i7 < length - 2) {
                    int i8 = i7 + 1;
                    if (d <= dArr[i8][i2]) {
                        break;
                    }
                    i7 = i8;
                }
                double[] dArr2 = dArr[i7];
                double[] dArr3 = dArr[i7 + 1];
                double d2 = dArr3[i2] - dArr2[i2];
                char c2 = c;
                double dMax = 0.0d;
                if (d2 > 0.0d) {
                    dMax = Math.max(0.0d, Math.min(1.0d, (d - dArr2[i2]) / d2));
                }
                iArr[i3][i6] = fromLab(d, dArr2[c2] + ((dArr3[c2] - dArr2[c2]) * dMax), dArr2[2] + ((dArr3[2] - dArr2[2]) * dMax));
                i6++;
                c = c2;
                i3 = i3;
                i = 3;
                i2 = 0;
            }
            i3++;
        }
        this.byLightness = iArr;
        return iArr;
    }

    public static double lstar(int i) {
        return yToLstar(luminance(i));
    }

    public static double luminance(int i) {
        return (LINEAR[(i >> 16) & 255] * 0.2126d) + (LINEAR[(i >> 8) & 255] * 0.7152d) + (LINEAR[i & 255] * 0.0722d);
    }

    private static double yToLstar(double d) {
        return d <= 0.008856451679035631d ? (d * 24389.0d) / 27.0d : (Math.cbrt(d) * 116.0d) - 16.0d;
    }

    static double[] lab(int i) {
        double d = LINEAR[(i >> 16) & 255];
        double d2 = LINEAR[(i >> 8) & 255];
        double d3 = LINEAR[i & 255];
        double d4 = (((0.4124d * d) + (0.3576d * d2)) + (0.1805d * d3)) / XN;
        double d5 = (0.2126d * d) + (0.7152d * d2) + (0.0722d * d3);
        double d6 = (((d * 0.0193d) + (d2 * 0.1192d)) + (d3 * 0.9505d)) / ZN;
        double dLabF = labF(d4);
        double dLabF2 = labF(d5);
        return new double[]{(116.0d * dLabF2) - 16.0d, (dLabF - dLabF2) * 500.0d, (dLabF2 - labF(d6)) * 200.0d};
    }

    private static double labF(double d) {
        return d > 0.008856451679035631d ? Math.cbrt(d) : ((d * 903.2962962962963d) + 16.0d) / 116.0d;
    }

    private static double labInverse(double d) {
        double d2 = d * d * d;
        return d2 > 0.008856451679035631d ? d2 : (((d * 116.0d) - 16.0d) * 27.0d) / 24389.0d;
    }

    private static int fromLab(double d, double d2, double d3) {
        double[] dArrLinearRgb = linearRgb(d, d2, d3);
        return channel(dArrLinearRgb[2]) | (channel(dArrLinearRgb[0]) << 16) | (-16777216) | (channel(dArrLinearRgb[1]) << 8);
    }

    private static boolean inGamut(double d, double d2, double d3) {
        for (double d4 : linearRgb(d, d2, d3)) {
            if (d4 < -1.0E-6d || d4 > 1.000001d) {
                return false;
            }
        }
        return true;
    }

    private static double[] linearRgb(double d, double d2, double d3) {
        double d4 = (d + 16.0d) / 116.0d;
        double dLabInverse = labInverse((d2 / 500.0d) + d4) * XN;
        double dLabInverse2 = labInverse(d4);
        double dLabInverse3 = labInverse(d4 - (d3 / 200.0d)) * ZN;
        return new double[]{((3.2406d * dLabInverse) - (1.5372d * dLabInverse2)) - (0.4986d * dLabInverse3), ((-0.9689d) * dLabInverse) + (1.8758d * dLabInverse2) + (0.0415d * dLabInverse3), ((dLabInverse * 0.0557d) - (dLabInverse2 * 0.204d)) + (dLabInverse3 * 1.057d)};
    }

    private static int channel(double d) {
        return (int) Math.round(Math.max(0.0d, Math.min(1.0d, d <= 0.0031308d ? d * 12.92d : (Math.pow(d, 0.4166666666666667d) * 1.055d) - 0.055d)) * 255.0d);
    }
}
