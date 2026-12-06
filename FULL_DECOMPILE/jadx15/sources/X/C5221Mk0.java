package X;

import android.icu.text.NumberFormat;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

/* JADX INFO: renamed from: X.Mk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5221Mk0 {
    public static final BigDecimal A01;
    public static final BigDecimal A02;
    public static final BigDecimal A03;
    public static final BigDecimal A04;
    public static final BigDecimal A05;
    public final 0V3 A00;

    static {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(100L);
        csz.A0a(bigDecimalValueOf);
        A02 = bigDecimalValueOf;
        BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(1000L);
        csz.A0a(bigDecimalValueOf2);
        A04 = bigDecimalValueOf2;
        BigDecimal bigDecimalValueOf3 = BigDecimal.valueOf(1000000L);
        csz.A0a(bigDecimalValueOf3);
        A03 = bigDecimalValueOf3;
        BigDecimal bigDecimalValueOf4 = BigDecimal.valueOf(1000000000L);
        csz.A0a(bigDecimalValueOf4);
        A01 = bigDecimalValueOf4;
        BigDecimal bigDecimalValueOf5 = BigDecimal.valueOf(1000000000000L);
        csz.A0a(bigDecimalValueOf5);
        A05 = bigDecimalValueOf5;
    }

    public C5221Mk0(Locale locale) {
        csz.A0n(locale);
        this.A00 = 0Uz.A00(0Rv.A01, new Di1(locale, 117));
    }

    public static final String A00(C5221Mk0 c5221Mk0, long j) {
        NumberFormat numberInstance = NumberFormat.getNumberInstance((Locale) 18k.A0q(c5221Mk0.A00));
        numberInstance.setMinimumFractionDigits(0);
        numberInstance.setMaximumFractionDigits(0);
        numberInstance.setGroupingUsed(true);
        numberInstance.setRoundingMode(4);
        String str = numberInstance.format(j);
        csz.A0a(str);
        return str;
    }

    public final String A01(BigDecimal bigDecimal) {
        RoundingMode roundingMode;
        BigDecimal bigDecimal2 = BigDecimal.ZERO;
        if (bigDecimal.compareTo(bigDecimal2) < 0) {
            return null;
        }
        BigDecimal bigDecimal3 = A02;
        if (bigDecimal.compareTo(bigDecimal3) > 0) {
            return null;
        }
        BigDecimal scale = bigDecimal.setScale(0, RoundingMode.HALF_UP);
        if (bigDecimal.compareTo(bigDecimal2) <= 0 || scale.signum() != 0) {
            if (bigDecimal.compareTo(bigDecimal3) < 0 && csz.areEqual(scale, bigDecimal3)) {
                roundingMode = RoundingMode.FLOOR;
            }
            csz.A0p(scale);
            NumberFormat percentInstance = NumberFormat.getPercentInstance((Locale) 18k.A0q(this.A00));
            percentInstance.setMinimumFractionDigits(0);
            percentInstance.setMaximumFractionDigits(2);
            percentInstance.setRoundingMode(4);
            String str = percentInstance.format(scale.movePointLeft(2));
            csz.A0a(str);
            return str;
        }
        roundingMode = RoundingMode.CEILING;
        scale = bigDecimal.setScale(2, roundingMode);
        csz.A0p(scale);
        NumberFormat percentInstance2 = NumberFormat.getPercentInstance((Locale) 18k.A0q(this.A00));
        percentInstance2.setMinimumFractionDigits(0);
        percentInstance2.setMaximumFractionDigits(2);
        percentInstance2.setRoundingMode(4);
        String str2 = percentInstance2.format(scale.movePointLeft(2));
        csz.A0a(str2);
        return str2;
    }
}
