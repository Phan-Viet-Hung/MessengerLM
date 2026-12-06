package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.icu.text.NumberFormat;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.meta.arenafoa.market.models.ArenaMarketOutcome;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3154LoU extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public ArenaMarketOutcome A03;
    public Float A04;
    public Integer A05;
    public Integer A06;
    public String A07;
    public List A08;
    public Function0 A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:100:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:102:0x0304  */
    /* JADX WARN: Code duplicated, block: B:106:0x0327  */
    /* JADX WARN: Code duplicated, block: B:109:0x0374  */
    /* JADX WARN: Code duplicated, block: B:112:0x0395 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0397  */
    /* JADX WARN: Code duplicated, block: B:114:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:115:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:116:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:117:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:119:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:120:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:121:0x0400  */
    /* JADX WARN: Code duplicated, block: B:41:0x011c  */
    /* JADX WARN: Code duplicated, block: B:42:0x011f A[Catch: all -> 0x0409, TryCatch #1 {all -> 0x0409, blocks: (B:3:0x000c, B:5:0x0018, B:7:0x0024, B:9:0x0030, B:11:0x003e, B:13:0x004a, B:15:0x0056, B:17:0x0062, B:19:0x0083, B:21:0x00a2, B:23:0x00b1, B:25:0x00c0, B:27:0x00cf, B:29:0x00dc, B:31:0x00e9, B:32:0x00f2, B:35:0x0105, B:39:0x0110, B:43:0x0123, B:45:0x0148, B:47:0x0161, B:49:0x0166, B:50:0x016a, B:52:0x0172, B:55:0x017d, B:57:0x0186, B:59:0x018a, B:61:0x018e, B:65:0x0198, B:56:0x0182, B:53:0x0177, B:42:0x011f, B:33:0x00f5, B:123:0x0405, B:124:0x0408, B:20:0x009e, B:22:0x00ab, B:24:0x00ba, B:26:0x00c9, B:28:0x00d8, B:44:0x0129, B:46:0x0151), top: B:130:0x000c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0166 A[Catch: all -> 0x0409, TryCatch #1 {all -> 0x0409, blocks: (B:3:0x000c, B:5:0x0018, B:7:0x0024, B:9:0x0030, B:11:0x003e, B:13:0x004a, B:15:0x0056, B:17:0x0062, B:19:0x0083, B:21:0x00a2, B:23:0x00b1, B:25:0x00c0, B:27:0x00cf, B:29:0x00dc, B:31:0x00e9, B:32:0x00f2, B:35:0x0105, B:39:0x0110, B:43:0x0123, B:45:0x0148, B:47:0x0161, B:49:0x0166, B:50:0x016a, B:52:0x0172, B:55:0x017d, B:57:0x0186, B:59:0x018a, B:61:0x018e, B:65:0x0198, B:56:0x0182, B:53:0x0177, B:42:0x011f, B:33:0x00f5, B:123:0x0405, B:124:0x0408, B:20:0x009e, B:22:0x00ab, B:24:0x00ba, B:26:0x00c9, B:28:0x00d8, B:44:0x0129, B:46:0x0151), top: B:130:0x000c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0172 A[Catch: all -> 0x0409, TryCatch #1 {all -> 0x0409, blocks: (B:3:0x000c, B:5:0x0018, B:7:0x0024, B:9:0x0030, B:11:0x003e, B:13:0x004a, B:15:0x0056, B:17:0x0062, B:19:0x0083, B:21:0x00a2, B:23:0x00b1, B:25:0x00c0, B:27:0x00cf, B:29:0x00dc, B:31:0x00e9, B:32:0x00f2, B:35:0x0105, B:39:0x0110, B:43:0x0123, B:45:0x0148, B:47:0x0161, B:49:0x0166, B:50:0x016a, B:52:0x0172, B:55:0x017d, B:57:0x0186, B:59:0x018a, B:61:0x018e, B:65:0x0198, B:56:0x0182, B:53:0x0177, B:42:0x011f, B:33:0x00f5, B:123:0x0405, B:124:0x0408, B:20:0x009e, B:22:0x00ab, B:24:0x00ba, B:26:0x00c9, B:28:0x00d8, B:44:0x0129, B:46:0x0151), top: B:130:0x000c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0177 A[Catch: all -> 0x0409, TryCatch #1 {all -> 0x0409, blocks: (B:3:0x000c, B:5:0x0018, B:7:0x0024, B:9:0x0030, B:11:0x003e, B:13:0x004a, B:15:0x0056, B:17:0x0062, B:19:0x0083, B:21:0x00a2, B:23:0x00b1, B:25:0x00c0, B:27:0x00cf, B:29:0x00dc, B:31:0x00e9, B:32:0x00f2, B:35:0x0105, B:39:0x0110, B:43:0x0123, B:45:0x0148, B:47:0x0161, B:49:0x0166, B:50:0x016a, B:52:0x0172, B:55:0x017d, B:57:0x0186, B:59:0x018a, B:61:0x018e, B:65:0x0198, B:56:0x0182, B:53:0x0177, B:42:0x011f, B:33:0x00f5, B:123:0x0405, B:124:0x0408, B:20:0x009e, B:22:0x00ab, B:24:0x00ba, B:26:0x00c9, B:28:0x00d8, B:44:0x0129, B:46:0x0151), top: B:130:0x000c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x017d A[Catch: all -> 0x0409, TryCatch #1 {all -> 0x0409, blocks: (B:3:0x000c, B:5:0x0018, B:7:0x0024, B:9:0x0030, B:11:0x003e, B:13:0x004a, B:15:0x0056, B:17:0x0062, B:19:0x0083, B:21:0x00a2, B:23:0x00b1, B:25:0x00c0, B:27:0x00cf, B:29:0x00dc, B:31:0x00e9, B:32:0x00f2, B:35:0x0105, B:39:0x0110, B:43:0x0123, B:45:0x0148, B:47:0x0161, B:49:0x0166, B:50:0x016a, B:52:0x0172, B:55:0x017d, B:57:0x0186, B:59:0x018a, B:61:0x018e, B:65:0x0198, B:56:0x0182, B:53:0x0177, B:42:0x011f, B:33:0x00f5, B:123:0x0405, B:124:0x0408, B:20:0x009e, B:22:0x00ab, B:24:0x00ba, B:26:0x00c9, B:28:0x00d8, B:44:0x0129, B:46:0x0151), top: B:130:0x000c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0182 A[Catch: all -> 0x0409, TryCatch #1 {all -> 0x0409, blocks: (B:3:0x000c, B:5:0x0018, B:7:0x0024, B:9:0x0030, B:11:0x003e, B:13:0x004a, B:15:0x0056, B:17:0x0062, B:19:0x0083, B:21:0x00a2, B:23:0x00b1, B:25:0x00c0, B:27:0x00cf, B:29:0x00dc, B:31:0x00e9, B:32:0x00f2, B:35:0x0105, B:39:0x0110, B:43:0x0123, B:45:0x0148, B:47:0x0161, B:49:0x0166, B:50:0x016a, B:52:0x0172, B:55:0x017d, B:57:0x0186, B:59:0x018a, B:61:0x018e, B:65:0x0198, B:56:0x0182, B:53:0x0177, B:42:0x011f, B:33:0x00f5, B:123:0x0405, B:124:0x0408, B:20:0x009e, B:22:0x00ab, B:24:0x00ba, B:26:0x00c9, B:28:0x00d8, B:44:0x0129, B:46:0x0151), top: B:130:0x000c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0194  */
    /* JADX WARN: Code duplicated, block: B:65:0x0198 A[Catch: all -> 0x0409, TRY_LEAVE, TryCatch #1 {all -> 0x0409, blocks: (B:3:0x000c, B:5:0x0018, B:7:0x0024, B:9:0x0030, B:11:0x003e, B:13:0x004a, B:15:0x0056, B:17:0x0062, B:19:0x0083, B:21:0x00a2, B:23:0x00b1, B:25:0x00c0, B:27:0x00cf, B:29:0x00dc, B:31:0x00e9, B:32:0x00f2, B:35:0x0105, B:39:0x0110, B:43:0x0123, B:45:0x0148, B:47:0x0161, B:49:0x0166, B:50:0x016a, B:52:0x0172, B:55:0x017d, B:57:0x0186, B:59:0x018a, B:61:0x018e, B:65:0x0198, B:56:0x0182, B:53:0x0177, B:42:0x011f, B:33:0x00f5, B:123:0x0405, B:124:0x0408, B:20:0x009e, B:22:0x00ab, B:24:0x00ba, B:26:0x00c9, B:28:0x00d8, B:44:0x0129, B:46:0x0151), top: B:130:0x000c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x023f  */
    /* JADX WARN: Code duplicated, block: B:94:0x029f  */
    /* JADX WARN: Code duplicated, block: B:97:0x02aa  */
    public 1Jx render(2Gk r51) throws 0Up {
        MKP mkp;
        int i;
        String strA12;
        boolean zEqualsIgnoreCase;
        String str;
        int iIntValue;
        int iIntValue2;
        int i2;
        float fA00;
        boolean z;
        Float fValueOf;
        Float f;
        1Rt r15;
        1Jx c3193Lp7;
        String strA0I;
        Float f2;
        1Jx c3007Lm7;
        2IP r8;
        boolean z2;
        C3457LtN c3457LtNA00;
        String strA0J;
        1Rt r4;
        String str2;
        csz.A0q(r51, 0);
        r51.A09(30868958, 0);
        try {
            MCS mcs = MCS.BUTTON_TERTIARY_BG;
            int iA00 = AbstractC5293Mln.A00(r51, mcs);
            r51.A09(30868959, 0);
            int iA01 = AbstractC5293Mln.A00(r51, MCS.SURFACE_PAGE);
            r51.A09(30868960, 0);
            int iA02 = AbstractC5293Mln.A00(r51, MCS.BUTTON_SECONDARY_BG);
            r51.A09(30868961, 0);
            MCS mcs2 = MCS.BUTTON_SECONDARY_TEXT;
            int iA03 = AbstractC5293Mln.A00(r51, mcs2);
            r51.A09(30868962, 0);
            int iA04 = AbstractC5293Mln.A00(r51, MCS.ACCENT);
            r51.A09(30868963, 0);
            MCS mcs3 = MCS.TEXT_PRIMARY;
            int iA05 = AbstractC5293Mln.A00(r51, mcs3);
            r51.A09(30868964, 0);
            int iA06 = AbstractC5293Mln.A00(r51, MCS.TEXT_PLACEHOLDER);
            r51.A09(30868965, 0);
            MAP map = MAP.A02;
            NTV ntv = (NTV) AbstractC1601L6u.A0y(r51, AbstractC4597MVw.A01);
            csz.A0q(ntv, 2);
            long jA03 = Fv3.A03(ntv.Aam(map));
            r51.A07();
            r51.A09(30868966, 0);
            ArenaMarketOutcome arenaMarketOutcome = this.A03;
            String str3 = this.A07;
            int i3 = this.A01;
            Integer num = this.A05;
            Integer num2 = this.A06;
            csz.A0q(arenaMarketOutcome, 1);
            csz.A0q(str3, 2);
            r51.A09(-109361688, 0);
            try {
                int iA07 = AbstractC5293Mln.A01(r51, mcs);
                r51.A07();
                r51.A09(-109361687, 0);
                int iA08 = AbstractC5293Mln.A01(r51, MCS.TEXT_ON_MEDIA);
                r51.A07();
                r51.A09(-109361686, 0);
                int iA09 = AbstractC5293Mln.A01(r51, MCS.ICON_PRIMARY);
                r51.A07();
                r51.A09(-109361685, 0);
                int iA010 = AbstractC5293Mln.A01(r51, MCS.SURFACE_INSET);
                r51.A07();
                r51.A09(-109361684, 0);
                int iA011 = AbstractC5293Mln.A01(r51, mcs3);
                r51.A07();
                String str4 = arenaMarketOutcome.A0B;
                String str5 = arenaMarketOutcome.A0F;
                int iA012 = AbstractC4982Mer.A00(str4, str5);
                if (i3 >= 2) {
                    mkp = new MKP();
                    mkp.A00 = iA07;
                    mkp.A01 = iA011;
                } else {
                    int iA013 = AbstractC4982Mer.A00(str4, str5);
                    mkp = new MKP();
                    mkp.A00 = iA013;
                    mkp.A01 = iA08;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (num2 == null) {
                    i = iA012;
                    if (i3 >= 2) {
                    }
                    csz.A0n(str3);
                    strA12 = 4HW.A12(str3);
                    if (strA12 == null) {
                        zEqualsIgnoreCase = false;
                    } else {
                        zEqualsIgnoreCase = strA12.equalsIgnoreCase("yes");
                    }
                    r51.A09(-109361683, 0);
                    Drawable drawable = (Drawable) 2Gp.A00(r51, new fbc(r51, str3, i, 1, zEqualsIgnoreCase), new Object[]{str3, Integer.valueOf(i)});
                    r51.A07();
                    r51.A09(-109361682, 0);
                    str = arenaMarketOutcome.A0E;
                    Fqo fqo = (Fqo) L7G.A01(r51, arenaMarketOutcome, new Object[]{str}, 96);
                    r51.A07();
                    if (num != null) {
                        iA010 = num.intValue();
                    }
                    String strA00 = AbstractC5002MfB.A00(str3);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = mkp.A00;
                    }
                    if (num2 != null) {
                        iIntValue2 = num2.intValue();
                    } else {
                        iIntValue2 = mkp.A01;
                    }
                    if (arenaMarketOutcome.A0C != null || (str2 = arenaMarketOutcome.A0E) == null || str2.length() == 0) {
                        str = null;
                    }
                    C4744Maw c4744Maw = zEqualsIgnoreCase ? MWB.A00 : null;
                    r51.A07();
                    i2 = arenaMarketOutcome.A00;
                    fA00 = Dhg.A00(i2, 10000.0f);
                    if (i3 != 0) {
                        iA06 = iA04;
                    } else if (i3 != 1) {
                        iA06 = iA05;
                    } else if (i3 != 2) {
                        iA06 = iA012;
                    }
                    long jA0H = 2J6.A0H();
                    CallerContext callerContext = MVP.A00;
                    z = arenaMarketOutcome.A0M;
                    C6003MzD c6003MzD = C6003MzD.A00;
                    fValueOf = Float.valueOf(fA00);
                    f = null;
                    if (fA00 >= 0.005f) {
                        f = fValueOf;
                    }
                    long jA04 = Fv3.A04(this.A02);
                    long jA07 = ANS.A07();
                    Integer num3 = 0Rv.A0j;
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    r15 = 1Rt.A02;
                    c3193Lp7 = new C3193Lp7();
                    c3193Lp7.A0O = str3;
                    c3193Lp7.A00 = 32.0f;
                    c3193Lp7.A08 = jA0H;
                    c3193Lp7.A02 = i;
                    c3193Lp7.A01 = iA010;
                    c3193Lp7.A0M = strA00;
                    c3193Lp7.A03 = iIntValue;
                    c3193Lp7.A04 = iIntValue2;
                    c3193Lp7.A0E = callerContext;
                    c3193Lp7.A07 = iA012;
                    c3193Lp7.A06 = iA06;
                    c3193Lp7.A0F = fqo;
                    c3193Lp7.A0N = str;
                    c3193Lp7.A0C = drawable;
                    c3193Lp7.A0I = c4744Maw;
                    c3193Lp7.A0P = z;
                    c3193Lp7.A0L = num3;
                    c3193Lp7.A0H = mcs3;
                    c3193Lp7.A05 = 1;
                    c3193Lp7.A0D = truncateAt;
                    c3193Lp7.A0J = c6003MzD;
                    c3193Lp7.A0K = f;
                    c3193Lp7.A0A = jA04;
                    c3193Lp7.A09 = jA07;
                    c3193Lp7.A0B = jA07;
                    c3193Lp7.A0Q = true;
                    c3193Lp7.A0G = r15;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (z) {
                        mcs3 = MCS.TEXT_PRIMARY_ON_COLOR;
                    } else {
                        iA03 = iA00;
                        if (i3 == 0) {
                            iA03 = iA02;
                            mcs3 = mcs2;
                        }
                    }
                    Resources resourcesA08 = Fv7.A08(r51);
                    Integer numValueOf = Integer.valueOf(this.A00);
                    if (i2 >= 0 || i2 >= 10001) {
                        strA0I = 2ZT.A0I(r51, 2132019146);
                    } else {
                        BigDecimal bigDecimal = C5221Mk0.A01;
                        C5221Mk0 c5221Mk0 = new C5221Mk0(HA9.A01(resourcesA08));
                        if (50 > i2 || i2 >= 9950) {
                            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(i2, 2);
                            csz.A0a(bigDecimalValueOf);
                            strA0I = c5221Mk0.A01(bigDecimalValueOf);
                            if (strA0I == null) {
                            }
                        } else {
                            int iIntValue3 = numValueOf.intValue();
                            if (iIntValue3 >= 0 && iIntValue3 < 101) {
                                if (iIntValue3 == 0 || iIntValue3 == 100) {
                                    BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(i2, 2);
                                    csz.A0a(bigDecimalValueOf2);
                                    strA0I = c5221Mk0.A01(bigDecimalValueOf2);
                                } else {
                                    BigDecimal bigDecimalValueOf3 = BigDecimal.valueOf(iIntValue3);
                                    csz.A0a(bigDecimalValueOf3);
                                    NumberFormat percentInstance = NumberFormat.getPercentInstance((Locale) 18k.A0q(c5221Mk0.A00));
                                    percentInstance.setMinimumFractionDigits(0);
                                    percentInstance.setMaximumFractionDigits(2);
                                    percentInstance.setRoundingMode(4);
                                    strA0I = percentInstance.format(bigDecimalValueOf3.movePointLeft(2));
                                    csz.A0a(strA0I);
                                }
                                if (strA0I == null) {
                                }
                            }
                        }
                        strA0I = 2ZT.A0I(r51, 2132019146);
                    }
                    f2 = this.A04;
                    if (f2 != null) {
                        jA03 = Fv3.A03(f2.floatValue());
                    }
                    C3428Lsu c3428LsuA03 = AbstractC5293Mln.A03(r15, mcs3, strA0I, 0Rv.A03);
                    long jA0L = 2J6.A0L();
                    long jA0N = 2J6.A0N();
                    1Rt r12 = 20Y.A0N(r15, Fv5.A0r());
                    c3007Lm7 = new C3007Lm7();
                    c3007Lm7.A04 = c3428LsuA03;
                    c3007Lm7.A00 = iA03;
                    c3007Lm7.A01 = jA03;
                    c3007Lm7.A03 = jA0L;
                    c3007Lm7.A02 = jA0N;
                    c3007Lm7.A05 = r12;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (this.A0C) {
                        c3457LtNA00 = AbstractC4984Met.A00(Integer.valueOf(iA01), this.A08);
                        strA0J = 2ZT.A0J(r51, str3, 2132019188);
                        2JS r21 = 2JS.A06;
                        2JR r22 = 2JR.A03;
                        1Rt r5 = Fv4.A0S(r15, 2J6.A0D());
                        if (c3457LtNA00 != null) {
                            r4 = 2Jv.A07(r15, strA0J);
                        } else {
                            r4 = r15;
                        }
                        r8 = new 2IP(r5.A00(r4), (1S9) null, (1S9) null, (2JS) null, r21, r22, (5tT) null, (String) null, ANS.A0v(c3457LtNA00), false);
                    } else {
                        r8 = null;
                    }
                    z2 = this.A0B;
                    if (z2) {
                        2JV r38 = new 2JV(2H1.A0C(r15, 2J6.A0D()), (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3193Lp7), false);
                        EnumC4211MGe enumC4211MGe = EnumC4211MGe.A0P;
                        c3193Lp7 = AbstractC4938Me8.A00(r38, r51, null, C5288MlZ.A00(enumC4211MGe, 0Rv.A00, C5288MlZ.A01(enumC4211MGe)), C4985Meu.A00, 0Rv.A0C, null, C1612L7f.A03(this, 39), 2J6.A09(), false);
                    }
                    if (this.A0A) {
                        c3007Lm7 = null;
                    } else if (z2) {
                        2IP r16 = new 2IP(2H1.A0C(r15, 2J6.A0D()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, 2JR.A03, (5tT) null, (String) null, 18l.A0w(c3007Lm7), false);
                        EnumC4211MGe enumC4211MGe2 = EnumC4211MGe.A0P;
                        Integer num4 = 0Rv.A00;
                        c3007Lm7 = AbstractC4938Me8.A00(r16, r51, null, C5288MlZ.A00(enumC4211MGe2, num4, C5288MlZ.A01(enumC4211MGe2)), C4985Meu.A00, num4, strA0I, C1612L7f.A03(this, 38), 2J6.A0d(100), false);
                    }
                    1Rt r2 = 20Y.A0G(2H1.A0H(r15, Fv5.A0l()), iA01);
                    C2867Ljr c2867Ljr = new C2867Ljr();
                    c2867Ljr.A01 = c3193Lp7;
                    c2867Ljr.A02 = r8;
                    c2867Ljr.A00 = c3007Lm7;
                    c2867Ljr.A03 = r2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c2867Ljr;
                }
                iA09 = num2.intValue();
                i = iA09;
                csz.A0n(str3);
                strA12 = 4HW.A12(str3);
                if (strA12 == null) {
                    zEqualsIgnoreCase = false;
                } else {
                    zEqualsIgnoreCase = strA12.equalsIgnoreCase("yes");
                }
                r51.A09(-109361683, 0);
                Drawable drawable2 = (Drawable) 2Gp.A00(r51, new fbc(r51, str3, i, 1, zEqualsIgnoreCase), new Object[]{str3, Integer.valueOf(i)});
                r51.A07();
                r51.A09(-109361682, 0);
                str = arenaMarketOutcome.A0E;
                Fqo fqo2 = (Fqo) L7G.A01(r51, arenaMarketOutcome, new Object[]{str}, 96);
                r51.A07();
                if (num != null) {
                    iA010 = num.intValue();
                }
                String strA01 = AbstractC5002MfB.A00(str3);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = mkp.A00;
                }
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = mkp.A01;
                }
                if (arenaMarketOutcome.A0C != null) {
                    str = null;
                } else {
                    str = null;
                }
                if (zEqualsIgnoreCase) {
                }
                r51.A07();
                i2 = arenaMarketOutcome.A00;
                fA00 = Dhg.A00(i2, 10000.0f);
                if (i3 != 0) {
                    iA06 = iA04;
                } else if (i3 != 1) {
                    iA06 = iA05;
                } else if (i3 != 2) {
                    iA06 = iA012;
                }
                long jA0H2 = 2J6.A0H();
                CallerContext callerContext2 = MVP.A00;
                z = arenaMarketOutcome.A0M;
                C6003MzD c6003MzD2 = C6003MzD.A00;
                fValueOf = Float.valueOf(fA00);
                f = null;
                if (fA00 >= 0.005f) {
                    f = fValueOf;
                }
                long jA05 = Fv3.A04(this.A02);
                long jA08 = ANS.A07();
                Integer num5 = 0Rv.A0j;
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                r15 = 1Rt.A02;
                c3193Lp7 = new C3193Lp7();
                c3193Lp7.A0O = str3;
                c3193Lp7.A00 = 32.0f;
                c3193Lp7.A08 = jA0H2;
                c3193Lp7.A02 = i;
                c3193Lp7.A01 = iA010;
                c3193Lp7.A0M = strA01;
                c3193Lp7.A03 = iIntValue;
                c3193Lp7.A04 = iIntValue2;
                c3193Lp7.A0E = callerContext2;
                c3193Lp7.A07 = iA012;
                c3193Lp7.A06 = iA06;
                c3193Lp7.A0F = fqo2;
                c3193Lp7.A0N = str;
                c3193Lp7.A0C = drawable2;
                c3193Lp7.A0I = c4744Maw;
                c3193Lp7.A0P = z;
                c3193Lp7.A0L = num5;
                c3193Lp7.A0H = mcs3;
                c3193Lp7.A05 = 1;
                c3193Lp7.A0D = truncateAt2;
                c3193Lp7.A0J = c6003MzD2;
                c3193Lp7.A0K = f;
                c3193Lp7.A0A = jA05;
                c3193Lp7.A09 = jA08;
                c3193Lp7.A0B = jA08;
                c3193Lp7.A0Q = true;
                c3193Lp7.A0G = r15;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (z) {
                    mcs3 = MCS.TEXT_PRIMARY_ON_COLOR;
                } else {
                    iA03 = iA00;
                    if (i3 == 0) {
                        iA03 = iA02;
                        mcs3 = mcs2;
                    }
                }
                Resources resourcesA09 = Fv7.A08(r51);
                Integer numValueOf2 = Integer.valueOf(this.A00);
                if (i2 >= 0) {
                    strA0I = 2ZT.A0I(r51, 2132019146);
                } else {
                    strA0I = 2ZT.A0I(r51, 2132019146);
                }
                f2 = this.A04;
                if (f2 != null) {
                    jA03 = Fv3.A03(f2.floatValue());
                }
                C3428Lsu c3428LsuA04 = AbstractC5293Mln.A03(r15, mcs3, strA0I, 0Rv.A03);
                long jA0L2 = 2J6.A0L();
                long jA0N2 = 2J6.A0N();
                1Rt r13 = 20Y.A0N(r15, Fv5.A0r());
                c3007Lm7 = new C3007Lm7();
                c3007Lm7.A04 = c3428LsuA04;
                c3007Lm7.A00 = iA03;
                c3007Lm7.A01 = jA03;
                c3007Lm7.A03 = jA0L2;
                c3007Lm7.A02 = jA0N2;
                c3007Lm7.A05 = r13;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (this.A0C) {
                    c3457LtNA00 = AbstractC4984Met.A00(Integer.valueOf(iA01), this.A08);
                    strA0J = 2ZT.A0J(r51, str3, 2132019188);
                    2JS r23 = 2JS.A06;
                    2JR r24 = 2JR.A03;
                    1Rt r6 = Fv4.A0S(r15, 2J6.A0D());
                    if (c3457LtNA00 != null) {
                        r4 = 2Jv.A07(r15, strA0J);
                    } else {
                        r4 = r15;
                    }
                    r8 = new 2IP(r6.A00(r4), (1S9) null, (1S9) null, (2JS) null, r23, r24, (5tT) null, (String) null, ANS.A0v(c3457LtNA00), false);
                } else {
                    r8 = null;
                }
                z2 = this.A0B;
                if (z2) {
                    2JV r39 = new 2JV(2H1.A0C(r15, 2J6.A0D()), (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3193Lp7), false);
                    EnumC4211MGe enumC4211MGe3 = EnumC4211MGe.A0P;
                    c3193Lp7 = AbstractC4938Me8.A00(r39, r51, null, C5288MlZ.A00(enumC4211MGe3, 0Rv.A00, C5288MlZ.A01(enumC4211MGe3)), C4985Meu.A00, 0Rv.A0C, null, C1612L7f.A03(this, 39), 2J6.A09(), false);
                }
                if (this.A0A) {
                    c3007Lm7 = null;
                } else if (z2) {
                    2IP r17 = new 2IP(2H1.A0C(r15, 2J6.A0D()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, 2JR.A03, (5tT) null, (String) null, 18l.A0w(c3007Lm7), false);
                    EnumC4211MGe enumC4211MGe4 = EnumC4211MGe.A0P;
                    Integer num6 = 0Rv.A00;
                    c3007Lm7 = AbstractC4938Me8.A00(r17, r51, null, C5288MlZ.A00(enumC4211MGe4, num6, C5288MlZ.A01(enumC4211MGe4)), C4985Meu.A00, num6, strA0I, C1612L7f.A03(this, 38), 2J6.A0d(100), false);
                }
                1Rt r3 = 20Y.A0G(2H1.A0H(r15, Fv5.A0l()), iA01);
                C2867Ljr c2867Ljr2 = new C2867Ljr();
                c2867Ljr2.A01 = c3193Lp7;
                c2867Ljr2.A02 = r8;
                c2867Ljr2.A00 = c3007Lm7;
                c2867Ljr2.A03 = r3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2867Ljr2;
            } catch (Throwable th) {
                r51.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r51.A07();
            throw th2;
        }
    }
}
