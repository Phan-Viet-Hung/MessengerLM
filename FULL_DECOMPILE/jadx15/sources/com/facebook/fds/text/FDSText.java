package com.facebook.fds.text;

import X.001;
import X.0Rv;
import X.0Up;
import X.18k;
import X.18m;
import X.195;
import X.1Jx;
import X.1PS;
import X.1PW;
import X.1PX;
import X.1Rt;
import X.1S9;
import X.1js;
import X.1k7;
import X.1kA;
import X.20T;
import X.20X;
import X.20Y;
import X.2Gk;
import X.2H1;
import X.2J6;
import X.2J8;
import X.2QN;
import X.2Qs;
import X.4MF;
import X.4O7;
import X.5Hc;
import X.5dD;
import X.6jp;
import X.8hY;
import X.ANS;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.AbstractC3495Ltz;
import X.AbstractC4867Mcy;
import X.AbstractC5202Mje;
import X.AbstractC5347Mmr;
import X.C1826LGs;
import X.C2496Ld7;
import X.C2507LdI;
import X.C2529LeD;
import X.C5174MiE;
import X.C5224Mk3;
import X.Fv5;
import X.Fv6;
import X.L78;
import X.MBF;
import X.MCC;
import X.MD7;
import X.MEL;
import X.MM5;
import X.MXY;
import X.SzD;
import X.csz;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextUtils;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSText extends AbstractC3495Ltz {
    public final 1js A00;
    public final L78 A01;
    public final 5Hc A02;
    public final MXY A03;
    public final MBF A04;
    public final C2496Ld7 A05;
    public final CharSequence A06;

    /* JADX WARN: Illegal instructions before constructor call */
    public FDSText(1js r9, L78 l78, 5Hc r11, MBF mbf, C2496Ld7 c2496Ld7, CharSequence charSequence) {
        MBF mbf2 = mbf;
        18m.A1A(charSequence, r11, r9);
        this(r9, l78, r11, null, mbf == null ? MBF.ON_SURFACE : mbf2, c2496Ld7, charSequence);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020 A[PHI: r1
      0x0020: PHI (r1v1 X.2J8) = (r1v0 X.2J8), (r1v2 X.2J8) binds: [B:13:0x001e, B:24:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0033  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0042, code lost:
    
        if (r2.get(r4) != null) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long A03(X.2J8 r4) {
        /*
            r3 = this;
            X.L78 r0 = r3.A01
            if (r0 == 0) goto L49
            X.L7A r0 = r0.A00
            java.util.Map r2 = r0.A06
            if (r2 == 0) goto L49
            java.lang.Object r0 = r2.get(r4)
            if (r0 != 0) goto L44
            X.2J8 r0 = X.2J8.A09
            if (r4 == r0) goto L18
            X.2J8 r0 = X.2J8.A03
            if (r4 != r0) goto L2b
        L18:
            X.2J8 r1 = X.2J8.A0A
            java.lang.Object r0 = r2.get(r1)
            if (r0 == 0) goto L2b
        L20:
            java.lang.Object r0 = r2.get(r1)
        L24:
            X.1S9 r0 = (X.1S9) r0
            if (r0 == 0) goto L49
            long r0 = r0.A00
            return r0
        L2b:
            X.2J8 r0 = X.2J8.A08
            if (r4 == r0) goto L33
            X.2J8 r0 = X.2J8.A04
            if (r4 != r0) goto L3c
        L33:
            X.2J8 r1 = X.2J8.A05
            java.lang.Object r0 = r2.get(r1)
            if (r0 == 0) goto L3c
            goto L20
        L3c:
            X.2J8 r4 = X.2J8.A02
            java.lang.Object r0 = r2.get(r4)
            if (r0 == 0) goto L49
        L44:
            java.lang.Object r0 = r2.get(r4)
            goto L24
        L49:
            long r0 = X.ANS.A07()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.fds.text.FDSText.A03(X.2J8):long");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MEL A04(5Hc r0) throws 0Up {
        switch (r0.ordinal()) {
            case 0:
                return MEL.BODY1;
            case TonePalette.NEUTRAL /* 1 */:
                return MEL.BODY1_LINK;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MEL.BODY2;
            case 3:
                return MEL.BODY2_LINK;
            case 4:
                return MEL.BODY3;
            case 5:
                return MEL.BODY3_LINK;
            case 6:
                return MEL.BODY4;
            case 7:
                return MEL.BODY4_LINK;
            case 8:
                return MEL.BUTTON1;
            case 9:
                return MEL.BUTTON2;
            case 10:
                return MEL.BUTTON3;
            case 11:
                return MEL.HEADLINE0_DEEMPHASIZED;
            case 12:
                return MEL.HEADLINE0;
            case 13:
                return MEL.HEADLINE1;
            case 14:
                return MEL.HEADLINE2;
            case 15:
                return MEL.HEADLINE3;
            case 16:
                return MEL.HEADLINE3_DEEMPHASIZED;
            case 17:
                return MEL.HEADLINE3_EMPHASIZED;
            case 18:
                return MEL.HEADLINE4;
            case 19:
                return MEL.HEADLINE4_DEEMPHASIZED;
            case 20:
                return MEL.HEADLINE4_EMPHASIZED;
            case 21:
                return MEL.META1;
            case 22:
                return MEL.META2;
            case 23:
                return MEL.META3;
            case 24:
                return MEL.META3_LINK;
            case 25:
                return MEL.META4;
            case 26:
                return MEL.META4_LINK;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C5174MiE A05(1js r5, C2496Ld7 c2496Ld7, 1PW r7) throws 0Up {
        Integer num;
        Integer num2;
        Integer num3;
        MD7 md7;
        boolean zA1Q = 18m.A1Q(r7, r5);
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        if (c2496Ld7 != null) {
            c5174MiEA00.A0F = c2496Ld7.A0E;
            c5174MiEA00.A0G = false;
            2QN r0 = c2496Ld7.A07;
            csz.A0q(r0, 0);
            c5174MiEA00.A08 = r0;
            TextUtils.TruncateAt truncateAt = c2496Ld7.A04;
            csz.A0q(truncateAt, 0);
            c5174MiEA00.A04 = truncateAt;
            c5174MiEA00.A0A = c2496Ld7.A08;
            c5174MiEA00.A02 = c2496Ld7.A01;
            c5174MiEA00.A01 = c2496Ld7.A00;
            c5174MiEA00.A00 = 2J6.A00(r7, c2496Ld7.A02);
            int iIntValue = c2496Ld7.A0B.intValue();
            if (iIntValue == 0) {
                num = 0Rv.A00;
            } else if (iIntValue == zA1Q) {
                num = 0Rv.A01;
            } else {
                if (iIntValue != 2) {
                    throw 18k.A1A();
                }
                num = 0Rv.A0C;
            }
            c5174MiEA00.A0C = num;
            int iIntValue2 = c2496Ld7.A09.intValue();
            if (iIntValue2 == 0) {
                num2 = 0Rv.A00;
            } else if (iIntValue2 == zA1Q) {
                num2 = 0Rv.A01;
            } else {
                if (iIntValue2 != 2) {
                    throw 18k.A1A();
                }
                num2 = 0Rv.A0C;
            }
            c5174MiEA00.A0B = num2;
            int iIntValue3 = c2496Ld7.A0C.intValue();
            if (iIntValue3 == 0) {
                num3 = 0Rv.A00;
            } else {
                if (iIntValue3 != zA1Q) {
                    throw 18k.A1A();
                }
                num3 = 0Rv.A01;
            }
            c5174MiEA00.A0D = num3;
            c5174MiEA00.A07 = c2496Ld7.A06;
            int iIntValue4 = c2496Ld7.A0A.intValue();
            if (iIntValue4 == 0) {
                md7 = MD7.A03;
            } else {
                if (iIntValue4 != zA1Q) {
                    throw 18k.A1A();
                }
                md7 = MD7.A02;
            }
            c5174MiEA00.A05 = md7.locale;
            c5174MiEA00.A0H = false;
            c5174MiEA00.A09 = null;
            c5174MiEA00.A03 = 20T.A01(r7.A01(2J6.A00(r7, c2496Ld7.A03)));
            c5174MiEA00.A0E = c2496Ld7.A0D;
            C2529LeD c2529LeD = c2496Ld7.A05;
            if (c2529LeD != null) {
                c5174MiEA00.A06 = new C5224Mk3(c2529LeD.A01, c2529LeD.A00);
                return c5174MiEA00;
            }
        }
        c5174MiEA00.A02(r5);
        return c5174MiEA00;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:100:0x01e3 A[PHI: r5 r44 r48
      0x01e3: PHI (r5v10 X.2Qs) = (r5v6 X.2Qs), (r5v11 X.2Qs), (r5v11 X.2Qs), (r5v11 X.2Qs) binds: [B:124:0x025f, B:117:0x024e, B:116:0x024b, B:99:0x01e1] A[DONT_GENERATE, DONT_INLINE]
      0x01e3: PHI (r44v5 int) = (r44v1 int), (r44v6 int), (r44v6 int), (r44v6 int) binds: [B:124:0x025f, B:117:0x024e, B:116:0x024b, B:99:0x01e1] A[DONT_GENERATE, DONT_INLINE]
      0x01e3: PHI (r48v4 int) = (r48v0 int), (r48v5 int), (r48v6 int), (r48v7 int) binds: [B:124:0x025f, B:117:0x024e, B:116:0x024b, B:99:0x01e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:102:0x01e7 A[PHI: r5 r44 r48
      0x01e7: PHI (r5v9 X.2Qs) = (r5v6 X.2Qs), (r5v10 X.2Qs) binds: [B:124:0x025f, B:101:0x01e5] A[DONT_GENERATE, DONT_INLINE]
      0x01e7: PHI (r44v4 int) = (r44v1 int), (r44v5 int) binds: [B:124:0x025f, B:101:0x01e5] A[DONT_GENERATE, DONT_INLINE]
      0x01e7: PHI (r48v3 int) = (r48v0 int), (r48v4 int) binds: [B:124:0x025f, B:101:0x01e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:110:0x0206  */
    /* JADX WARN: Code duplicated, block: B:113:0x023c  */
    /* JADX WARN: Code duplicated, block: B:114:0x023f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0242 A[PHI: r4 r5 r44 r48
      0x0242: PHI (r4v3 X.2QN) = (r4v5 X.2QN), (r4v6 X.2QN) binds: [B:103:0x01e9, B:101:0x01e5] A[DONT_GENERATE, DONT_INLINE]
      0x0242: PHI (r5v7 X.2Qs) = (r5v9 X.2Qs), (r5v10 X.2Qs) binds: [B:103:0x01e9, B:101:0x01e5] A[DONT_GENERATE, DONT_INLINE]
      0x0242: PHI (r44v2 int) = (r44v4 int), (r44v5 int) binds: [B:103:0x01e9, B:101:0x01e5] A[DONT_GENERATE, DONT_INLINE]
      0x0242: PHI (r48v1 int) = (r48v3 int), (r48v4 int) binds: [B:103:0x01e9, B:101:0x01e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x024b  */
    /* JADX WARN: Code duplicated, block: B:117:0x024e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0251  */
    /* JADX WARN: Code duplicated, block: B:119:0x0254  */
    /* JADX WARN: Code duplicated, block: B:120:0x0257 A[PHI: r5
      0x0257: PHI (r5v5 X.2Qs) = (r5v4 X.2Qs), (r5v12 X.2Qs) binds: [B:89:0x01c7, B:91:0x01cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x025d A[PHI: r5 r44
      0x025d: PHI (r5v6 X.2Qs) = (r5v5 X.2Qs), (r5v11 X.2Qs) binds: [B:121:0x0259, B:96:0x01d8] A[DONT_GENERATE, DONT_INLINE]
      0x025d: PHI (r44v1 int) = (r44v0 int), (r44v6 int) binds: [B:121:0x0259, B:96:0x01d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:126:0x0262  */
    /* JADX WARN: Code duplicated, block: B:127:0x0266  */
    /* JADX WARN: Code duplicated, block: B:128:0x026b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0284  */
    /* JADX WARN: Code duplicated, block: B:133:0x028d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0293  */
    /* JADX WARN: Code duplicated, block: B:188:0x0271 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00df A[PHI: r32
      0x00df: PHI (r32v2 X.1S9) = (r32v0 X.1S9), (r32v3 X.1S9) binds: [B:134:0x028f, B:50:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Code duplicated, block: B:64:0x011a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0151  */
    /* JADX WARN: Code duplicated, block: B:70:0x018e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0196  */
    /* JADX WARN: Code duplicated, block: B:77:0x019e  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c9 A[PHI: r5
      0x01c9: PHI (r5v12 X.2Qs) = (r5v4 X.2Qs), (r5v13 X.2Qs) binds: [B:89:0x01c7, B:87:0x01c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d6 A[PHI: r5 r44
      0x01d6: PHI (r5v11 X.2Qs) = (r5v5 X.2Qs), (r5v12 X.2Qs), (r5v12 X.2Qs), (r5v12 X.2Qs) binds: [B:121:0x0259, B:119:0x0254, B:118:0x0251, B:94:0x01d4] A[DONT_GENERATE, DONT_INLINE]
      0x01d6: PHI (r44v6 int) = (r44v0 int), (r44v7 int), (r44v8 int), (r44v9 int) binds: [B:121:0x0259, B:119:0x0254, B:118:0x0251, B:94:0x01d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x01da  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e1  */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x0116, please report this as an issue */
    /* JADX WARN: Switch 'out' block B:100:0x01e3 for B:98:0x01de already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:95:0x01d6 for B:93:0x01d1 already processed. Defaulting to fallback option. */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r66, MM5 mm5) throws 0Up {
        1PS r0;
        1PS r8;
        MCC mcc;
        Map map;
        MXY mxy;
        1js r3;
        float f;
        float f2;
        float f3;
        float f4;
        C2507LdI c2507LdI;
        Float f5;
        int iA04;
        1S9 r32;
        CharSequence charSequence;
        CharSequence charSequenceEHG;
        boolean z;
        long j;
        Integer numValueOf;
        SzD[] szDArr;
        20X r9;
        boolean z2;
        2J8 r12;
        2J8 r11;
        1js r1;
        int iA01;
        float f6;
        int iA07;
        double d;
        int i;
        int i2;
        2QN r4;
        TextUtils.TruncateAt truncateAt;
        int i3;
        int i4;
        CharSequence charSequence2;
        float f7;
        Integer numValueOf2;
        double d2;
        Integer num;
        Integer num2;
        Boolean bool;
        C2529LeD c2529LeD;
        csz.A0q(r66, 0);
        Boolean bool2 = true;
        if (!18k.A1Y(AbstractC1603L6w.A0S(), 72340933030649339L) || ((mxy = this.A03) != null && bool2.equals(null))) {
            5Hc r2 = this.A02;
            csz.A0q(r2, 0);
            MEL melA04 = A04(r2);
            MXY mxy2 = this.A03;
            if (mxy2 == null || !bool2.equals(null)) {
                r0 = r66.A0D;
                r8 = r0;
            } else {
                r8 = r66.A0D;
                r0 = new 1PS(1k7.A02(r8.A0B), r8.A03, r8.A06);
            }
            C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r0);
            CharSequence charSequence3 = this.A06;
            if (charSequence3 == null) {
                ((AbstractC5347Mmr) c1826LGsA0I).A00 = true;
            }
            c1826LGsA0I.A06 = charSequence3;
            c1826LGsA0I.A03 = melA04;
            switch (this.A04.ordinal()) {
                case 0:
                    mcc = MCC.ON_SURFACE;
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    mcc = MCC.ON_COLOR;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    mcc = MCC.ON_MEDIA;
                    break;
                case 3:
                    mcc = MCC.ON_OVERLAY;
                    break;
                case 4:
                    mcc = MCC.ON_OVERLAY_LIGHT;
                    break;
                case 5:
                    mcc = MCC.ON_OVERLAY_EXTRA_LIGHT;
                    break;
                default:
                    throw 18k.A1A();
            }
            c1826LGsA0I.A02 = mcc;
            1PW r10 = r8.A0E;
            c1826LGsA0I.A04 = A05(this.A00, this.A05, r10).A01();
            L78 l78 = this.A01;
            c1826LGsA0I.A0J(l78 != null ? l78.A01 : null);
            if (mxy2 != null && bool2.equals(null)) {
                c1826LGsA0I.A09 = true;
            }
            if (l78 != null && (map = l78.A00.A06) != null) {
                Iterator itA17 = 001.A17(map);
                while (itA17.hasNext()) {
                    Map.Entry entryA1A = 001.A1A(itA17);
                    c1826LGsA0I.A0M((2J8) entryA1A.getKey(), AbstractC1600L6t.A08(r10, 1, ((1S9) entryA1A.getValue()).A00));
                }
            }
            if (mxy2 != null) {
                Boolean bool3 = mxy2.A00;
                if (bool3 != null) {
                    c1826LGsA0I.A08 = bool3.booleanValue();
                    c1826LGsA0I.A0D(CallerContext.A08);
                }
                Float f8 = mxy2.A01;
                if (f8 != null) {
                    c1826LGsA0I.A07 = f8;
                    c1826LGsA0I.A0D(CallerContext.A08);
                }
            }
            return c1826LGsA0I.A0D(CallerContext.A08);
        }
        1PS r5 = r66.A0D;
        4MF r13 = 4MF.A01(r5);
        C2496Ld7 c2496Ld7 = this.A05;
        1Rt r14 = null;
        C5224Mk3 c5224Mk3 = (c2496Ld7 == null || (c2529LeD = c2496Ld7.A05) == null) ? new C5224Mk3(this.A00) : new C5224Mk3(c2529LeD.A01, c2529LeD.A00);
        5Hc r6 = this.A02;
        csz.A0q(r6, 0);
        MEL melA05 = A04(r6);
        Context context = r5.A0B;
        Typeface typefaceA04 = 6jp.A04(context, r13, melA05);
        int iOrdinal = (((mxy == null || (bool = mxy.A00) == null || bool.booleanValue()) && (r3 = c5224Mk3.A02) != null && (r3 == 1js.A11 || r3 == 1js.A1O || r3 == 1js.A1j || r3 == 1js.A2E || r3 == 1js.A1g || r3 == 1js.A24) && this.A04 == MBF.ON_SURFACE) ? MBF.ON_MEDIA : this.A04).ordinal();
        if (iOrdinal != 2 && iOrdinal != 4) {
            if (iOrdinal != 5) {
                c2507LdI = C2507LdI.A04;
            } else {
                f = 0.3f;
                f2 = 0.7f;
                f3 = 0.4f;
                f4 = 0.5f;
            }
            float fA01 = 6jp.A01(r13, melA05);
            if (mxy != null) {
                f5 = mxy.A01;
            } else {
                f5 = null;
            }
            Resources resourcesA04 = r5.A04();
            float fA02 = AbstractC4867Mcy.A01(f5, fA01, resourcesA04.getConfiguration().fontScale);
            1PW r15 = r5.A0E;
            iA04 = r15.A04(fA02);
            if (mxy != null || !18m.A1V((Object) null, false)) {
                r32 = null;
                if (mxy != null) {
                }
                charSequence = this.A06;
                charSequenceEHG = charSequence;
                if (!(charSequence instanceof Spanned) && c2496Ld7 != null && c2496Ld7.A0D) {
                    z = true;
                    j = c2496Ld7.A02;
                    numValueOf = Integer.valueOf(Fv5.A01(1js.A1A, r5));
                    Spanned spanned = (Spanned) charSequenceEHG;
                    if (spanned != null) {
                        szDArr = (SzD[]) spanned.getSpans(0, charSequenceEHG.length(), SzD.class);
                    }
                    r9 = 1Rt.A02;
                    if (szDArr != null) {
                        z2 = szDArr.length == 0;
                    }
                    1Rt r22 = 20Y.A0f(r9, !z2);
                    r12 = 2J8.A09;
                    long jA03 = A03(r12);
                    r11 = 2J8.A03;
                    1Rt r16 = 2H1.A0v(r22, 1S9.A06(A03(2J8.A08)), 1S9.A06(jA03), 1S9.A06(A03(2J8.A04)), 1S9.A06(A03(r11)));
                    if (typefaceA04 != null) {
                        int iFzs = r66.Fzs(A03(r12));
                        int iFzs2 = r66.Fzs(A03(r11));
                        int[] iArrA01 = AbstractC5202Mje.A01(typefaceA04, 1kA.A00(), iA04);
                        r14 = Fv6.A0c(r9, AbstractC1600L6t.A0Z(iFzs - iArrA01[1]), ((long) (iFzs2 - iArrA01[2])) | 9221401712017801216L);
                    }
                    1Rt r17 = r16.A00(r14);
                    L78 l79 = this.A01;
                    1Rt r29 = r17.A00(l79 != null ? l79.A01 : null);
                    if (c2496Ld7 != null || !c2496Ld7.A0E) {
                        Object objA02 = 195.A02(98844);
                        csz.A0a(objA02);
                        charSequenceEHG = ((4O7) objA02).EHG(iA04, charSequenceEHG);
                    }
                    r1 = c5224Mk3.A02;
                    if (r1 == null) {
                        iA01 = c5224Mk3.A01(context);
                    } else {
                        iA01 = Fv5.A01(r1, r5);
                    }
                    long jA0b = 2J6.A0b(fA02);
                    f6 = c2507LdI.A03;
                    if (f6 > 0.0f) {
                        iA07 = AbstractC1602L6v.A07(c2507LdI.A02);
                    } else {
                        iA07 = -7829368;
                    }
                    if (f6 > 0.0f) {
                        d = f6;
                    } else {
                        d = 0.0d;
                    }
                    long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
                    if (c2496Ld7 != null || (2qs = c2496Ld7.A06) == null) {
                        2Qs r7 = 2Qs.A04;
                        if (c2496Ld7 == null) {
                            i = 0;
                            if (c2496Ld7 != null) {
                            }
                            r4 = 2QN.A04;
                            if (c2496Ld7 == null) {
                                truncateAt = null;
                                i3 = Integer.MIN_VALUE;
                                i4 = Integer.MAX_VALUE;
                                charSequence2 = null;
                            } else {
                                truncateAt = c2496Ld7.A04;
                                i3 = c2496Ld7.A01;
                                i4 = c2496Ld7.A00;
                                charSequence2 = c2496Ld7.A08;
                            }
                            f7 = c2507LdI.A01;
                            if (f7 > 0.0f) {
                                numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                            } else {
                                numValueOf2 = null;
                            }
                            if (f7 > 0.0f) {
                                d2 = f7;
                            } else {
                                d2 = 0.0d;
                            }
                            long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(d2);
                            long jA07 = ANS.A07();
                            return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r29, r7, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b, jDoubleToRawLongBits, jA07, jA07, jDoubleToRawLongBits2, j, false, false, z, false);
                        }
                        num2 = c2496Ld7.A09;
                        if (num2 != null) {
                            i = 0;
                            if (c2496Ld7 != null) {
                            }
                            r4 = 2QN.A04;
                            if (c2496Ld7 == null) {
                                truncateAt = null;
                                i3 = Integer.MIN_VALUE;
                                i4 = Integer.MAX_VALUE;
                                charSequence2 = null;
                            } else {
                                truncateAt = c2496Ld7.A04;
                                i3 = c2496Ld7.A01;
                                i4 = c2496Ld7.A00;
                                charSequence2 = c2496Ld7.A08;
                            }
                            f7 = c2507LdI.A01;
                            if (f7 > 0.0f) {
                                numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                            } else {
                                numValueOf2 = null;
                            }
                            if (f7 > 0.0f) {
                                d2 = f7;
                            } else {
                                d2 = 0.0d;
                            }
                            long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(d2);
                            long jA08 = ANS.A07();
                            return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r29, r7, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b, jDoubleToRawLongBits, jA08, jA08, jDoubleToRawLongBits3, j, false, false, z, false);
                        }
                        switch (num2.intValue()) {
                            case TonePalette.NEUTRAL /* 1 */:
                                i = 1;
                                break;
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                i = 2;
                                break;
                            default:
                                i = 0;
                                break;
                        }
                        i2 = 0;
                        if (c2496Ld7 == null) {
                            r4 = c2496Ld7.A07;
                            if (r4 != null) {
                                r4 = 2QN.A04;
                                if (c2496Ld7 == null) {
                                    truncateAt = null;
                                    i3 = Integer.MIN_VALUE;
                                    i4 = Integer.MAX_VALUE;
                                    charSequence2 = null;
                                } else {
                                    truncateAt = c2496Ld7.A04;
                                    i3 = c2496Ld7.A01;
                                    i4 = c2496Ld7.A00;
                                    charSequence2 = c2496Ld7.A08;
                                }
                            } else {
                                truncateAt = c2496Ld7.A04;
                                i3 = c2496Ld7.A01;
                                i4 = c2496Ld7.A00;
                                charSequence2 = c2496Ld7.A08;
                            }
                        } else {
                            r4 = 2QN.A04;
                            if (c2496Ld7 == null) {
                                truncateAt = null;
                                i3 = Integer.MIN_VALUE;
                                i4 = Integer.MAX_VALUE;
                                charSequence2 = null;
                            } else {
                                truncateAt = c2496Ld7.A04;
                                i3 = c2496Ld7.A01;
                                i4 = c2496Ld7.A00;
                                charSequence2 = c2496Ld7.A08;
                            }
                        }
                        f7 = c2507LdI.A01;
                        if (f7 > 0.0f) {
                            numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                        } else {
                            numValueOf2 = null;
                        }
                        if (f7 > 0.0f) {
                            d2 = f7;
                        } else {
                            d2 = 0.0d;
                        }
                        long jDoubleToRawLongBits4 = Double.doubleToRawLongBits(d2);
                        long jA09 = ANS.A07();
                        return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r29, r7, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b, jDoubleToRawLongBits, jA09, jA09, jDoubleToRawLongBits4, j, false, false, z, false);
                    }
                    num2 = c2496Ld7.A09;
                    if (num2 != null) {
                        i = 0;
                        if (c2496Ld7 != null) {
                            i2 = 0;
                            if (c2496Ld7 == null) {
                                r4 = c2496Ld7.A07;
                                if (r4 != null) {
                                    truncateAt = c2496Ld7.A04;
                                    i3 = c2496Ld7.A01;
                                    i4 = c2496Ld7.A00;
                                    charSequence2 = c2496Ld7.A08;
                                }
                            }
                            f7 = c2507LdI.A01;
                            if (f7 > 0.0f) {
                                numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                            } else {
                                numValueOf2 = null;
                            }
                            if (f7 > 0.0f) {
                                d2 = f7;
                            } else {
                                d2 = 0.0d;
                            }
                            long jDoubleToRawLongBits5 = Double.doubleToRawLongBits(d2);
                            long jA010 = ANS.A07();
                            return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r29, r7, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b, jDoubleToRawLongBits, jA010, jA010, jDoubleToRawLongBits5, j, false, false, z, false);
                        }
                        r4 = 2QN.A04;
                        if (c2496Ld7 == null) {
                            truncateAt = null;
                            i3 = Integer.MIN_VALUE;
                            i4 = Integer.MAX_VALUE;
                            charSequence2 = null;
                        } else {
                            truncateAt = c2496Ld7.A04;
                            i3 = c2496Ld7.A01;
                            i4 = c2496Ld7.A00;
                            charSequence2 = c2496Ld7.A08;
                        }
                        f7 = c2507LdI.A01;
                        if (f7 > 0.0f) {
                            numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                        } else {
                            numValueOf2 = null;
                        }
                        if (f7 > 0.0f) {
                            d2 = f7;
                        } else {
                            d2 = 0.0d;
                        }
                        long jDoubleToRawLongBits6 = Double.doubleToRawLongBits(d2);
                        long jA011 = ANS.A07();
                        return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r29, r7, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b, jDoubleToRawLongBits, jA011, jA011, jDoubleToRawLongBits6, j, false, false, z, false);
                    }
                    switch (num2.intValue()) {
                        case TonePalette.NEUTRAL /* 1 */:
                            i = 1;
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            i = 2;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                    num = c2496Ld7.A0B;
                    if (num != null) {
                        i2 = 0;
                        if (c2496Ld7 == null) {
                            r4 = 2QN.A04;
                            if (c2496Ld7 == null) {
                                truncateAt = null;
                                i3 = Integer.MIN_VALUE;
                                i4 = Integer.MAX_VALUE;
                                charSequence2 = null;
                            } else {
                                truncateAt = c2496Ld7.A04;
                                i3 = c2496Ld7.A01;
                                i4 = c2496Ld7.A00;
                                charSequence2 = c2496Ld7.A08;
                            }
                        }
                        f7 = c2507LdI.A01;
                        if (f7 > 0.0f) {
                            numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                        } else {
                            numValueOf2 = null;
                        }
                        if (f7 > 0.0f) {
                            d2 = f7;
                        } else {
                            d2 = 0.0d;
                        }
                        long jDoubleToRawLongBits7 = Double.doubleToRawLongBits(d2);
                        long jA012 = ANS.A07();
                        return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r29, r7, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b, jDoubleToRawLongBits, jA012, jA012, jDoubleToRawLongBits7, j, false, false, z, false);
                    }
                    switch (num.intValue()) {
                        case TonePalette.NEUTRAL /* 1 */:
                            i2 = 1;
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            i2 = 2;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    r4 = c2496Ld7.A07;
                    if (r4 != null) {
                        r4 = 2QN.A04;
                        if (c2496Ld7 == null) {
                            truncateAt = null;
                            i3 = Integer.MIN_VALUE;
                            i4 = Integer.MAX_VALUE;
                            charSequence2 = null;
                        } else {
                            truncateAt = c2496Ld7.A04;
                            i3 = c2496Ld7.A01;
                            i4 = c2496Ld7.A00;
                            charSequence2 = c2496Ld7.A08;
                        }
                    } else {
                        truncateAt = c2496Ld7.A04;
                        i3 = c2496Ld7.A01;
                        i4 = c2496Ld7.A00;
                        charSequence2 = c2496Ld7.A08;
                    }
                    f7 = c2507LdI.A01;
                    if (f7 > 0.0f) {
                        numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                    } else {
                        numValueOf2 = null;
                    }
                    if (f7 > 0.0f) {
                        d2 = f7;
                    } else {
                        d2 = 0.0d;
                    }
                    long jDoubleToRawLongBits8 = Double.doubleToRawLongBits(d2);
                    long jA013 = ANS.A07();
                    return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r29, r7, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b, jDoubleToRawLongBits, jA013, jA013, jDoubleToRawLongBits8, j, false, false, z, false);
                }
                z = false;
                j = 9221401712017801216L;
                numValueOf = null;
                szDArr = null;
                r9 = 1Rt.A02;
                if (szDArr != null) {
                    if (szDArr.length == 0) {
                    }
                }
                1Rt r23 = 20Y.A0f(r9, !z2);
                r12 = 2J8.A09;
                long jA04 = A03(r12);
                r11 = 2J8.A03;
                1Rt r18 = 2H1.A0v(r23, 1S9.A06(A03(2J8.A08)), 1S9.A06(jA04), 1S9.A06(A03(2J8.A04)), 1S9.A06(A03(r11)));
                if (typefaceA04 != null) {
                    int iFzs3 = r66.Fzs(A03(r12));
                    int iFzs4 = r66.Fzs(A03(r11));
                    int[] iArrA02 = AbstractC5202Mje.A01(typefaceA04, 1kA.A00(), iA04);
                    r14 = Fv6.A0c(r9, AbstractC1600L6t.A0Z(iFzs3 - iArrA02[1]), ((long) (iFzs4 - iArrA02[2])) | 9221401712017801216L);
                }
                1Rt r19 = r18.A00(r14);
                L78 l710 = this.A01;
                1Rt r210 = r19.A00(l710 != null ? l710.A01 : null);
                if (c2496Ld7 != null) {
                    Object objA03 = 195.A02(98844);
                    csz.A0a(objA03);
                    charSequenceEHG = ((4O7) objA03).EHG(iA04, charSequenceEHG);
                } else {
                    Object objA04 = 195.A02(98844);
                    csz.A0a(objA04);
                    charSequenceEHG = ((4O7) objA04).EHG(iA04, charSequenceEHG);
                }
                r1 = c5224Mk3.A02;
                if (r1 == null) {
                    iA01 = c5224Mk3.A01(context);
                } else {
                    iA01 = Fv5.A01(r1, r5);
                }
                long jA0b2 = 2J6.A0b(fA02);
                f6 = c2507LdI.A03;
                if (f6 > 0.0f) {
                    iA07 = AbstractC1602L6v.A07(c2507LdI.A02);
                } else {
                    iA07 = -7829368;
                }
                if (f6 > 0.0f) {
                    d = f6;
                } else {
                    d = 0.0d;
                }
                long jDoubleToRawLongBits9 = Double.doubleToRawLongBits(d);
                if (c2496Ld7 != null) {
                    2Qs r20 = 2Qs.A04;
                    if (c2496Ld7 == null) {
                        num2 = c2496Ld7.A09;
                        if (num2 != null) {
                            switch (num2.intValue()) {
                                case TonePalette.NEUTRAL /* 1 */:
                                    i = 1;
                                    break;
                                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                    i = 2;
                                    break;
                                default:
                                    i = 0;
                                    break;
                            }
                        }
                        num = c2496Ld7.A0B;
                        if (num != null) {
                            switch (num.intValue()) {
                                case TonePalette.NEUTRAL /* 1 */:
                                    i2 = 1;
                                    break;
                                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                    i2 = 2;
                                    break;
                                default:
                                    i2 = 0;
                                    break;
                            }
                        }
                        r4 = c2496Ld7.A07;
                        if (r4 != null) {
                            r4 = 2QN.A04;
                            if (c2496Ld7 == null) {
                                truncateAt = null;
                                i3 = Integer.MIN_VALUE;
                                i4 = Integer.MAX_VALUE;
                                charSequence2 = null;
                            } else {
                                truncateAt = c2496Ld7.A04;
                                i3 = c2496Ld7.A01;
                                i4 = c2496Ld7.A00;
                                charSequence2 = c2496Ld7.A08;
                            }
                        } else {
                            truncateAt = c2496Ld7.A04;
                            i3 = c2496Ld7.A01;
                            i4 = c2496Ld7.A00;
                            charSequence2 = c2496Ld7.A08;
                        }
                        f7 = c2507LdI.A01;
                        if (f7 > 0.0f) {
                            numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                        } else {
                            numValueOf2 = null;
                        }
                        if (f7 > 0.0f) {
                            d2 = f7;
                        } else {
                            d2 = 0.0d;
                        }
                        long jDoubleToRawLongBits10 = Double.doubleToRawLongBits(d2);
                        long jA014 = ANS.A07();
                        return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r210, r20, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b2, jDoubleToRawLongBits9, jA014, jA014, jDoubleToRawLongBits10, j, false, false, z, false);
                    }
                    i2 = 0;
                    if (c2496Ld7 == null) {
                        r4 = c2496Ld7.A07;
                        if (r4 != null) {
                            r4 = 2QN.A04;
                            if (c2496Ld7 == null) {
                                truncateAt = null;
                                i3 = Integer.MIN_VALUE;
                                i4 = Integer.MAX_VALUE;
                                charSequence2 = null;
                            } else {
                                truncateAt = c2496Ld7.A04;
                                i3 = c2496Ld7.A01;
                                i4 = c2496Ld7.A00;
                                charSequence2 = c2496Ld7.A08;
                            }
                        } else {
                            truncateAt = c2496Ld7.A04;
                            i3 = c2496Ld7.A01;
                            i4 = c2496Ld7.A00;
                            charSequence2 = c2496Ld7.A08;
                        }
                    } else {
                        r4 = 2QN.A04;
                        if (c2496Ld7 == null) {
                            truncateAt = null;
                            i3 = Integer.MIN_VALUE;
                            i4 = Integer.MAX_VALUE;
                            charSequence2 = null;
                        } else {
                            truncateAt = c2496Ld7.A04;
                            i3 = c2496Ld7.A01;
                            i4 = c2496Ld7.A00;
                            charSequence2 = c2496Ld7.A08;
                        }
                    }
                    f7 = c2507LdI.A01;
                    if (f7 > 0.0f) {
                        numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                    } else {
                        numValueOf2 = null;
                    }
                    if (f7 > 0.0f) {
                        d2 = f7;
                    } else {
                        d2 = 0.0d;
                    }
                    long jDoubleToRawLongBits11 = Double.doubleToRawLongBits(d2);
                    long jA015 = ANS.A07();
                    return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r210, r20, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b2, jDoubleToRawLongBits9, jA015, jA015, jDoubleToRawLongBits11, j, false, false, z, false);
                }
                2Qs r21 = 2Qs.A04;
                if (c2496Ld7 == null) {
                    num2 = c2496Ld7.A09;
                    if (num2 != null) {
                        switch (num2.intValue()) {
                            case TonePalette.NEUTRAL /* 1 */:
                                i = 1;
                                break;
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                i = 2;
                                break;
                            default:
                                i = 0;
                                break;
                        }
                    }
                    num = c2496Ld7.A0B;
                    if (num != null) {
                        switch (num.intValue()) {
                            case TonePalette.NEUTRAL /* 1 */:
                                i2 = 1;
                                break;
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                i2 = 2;
                                break;
                            default:
                                i2 = 0;
                                break;
                        }
                    }
                    r4 = c2496Ld7.A07;
                    if (r4 != null) {
                        r4 = 2QN.A04;
                        if (c2496Ld7 == null) {
                            truncateAt = null;
                            i3 = Integer.MIN_VALUE;
                            i4 = Integer.MAX_VALUE;
                            charSequence2 = null;
                        } else {
                            truncateAt = c2496Ld7.A04;
                            i3 = c2496Ld7.A01;
                            i4 = c2496Ld7.A00;
                            charSequence2 = c2496Ld7.A08;
                        }
                    } else {
                        truncateAt = c2496Ld7.A04;
                        i3 = c2496Ld7.A01;
                        i4 = c2496Ld7.A00;
                        charSequence2 = c2496Ld7.A08;
                    }
                    f7 = c2507LdI.A01;
                    if (f7 > 0.0f) {
                        numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                    } else {
                        numValueOf2 = null;
                    }
                    if (f7 > 0.0f) {
                        d2 = f7;
                    } else {
                        d2 = 0.0d;
                    }
                    long jDoubleToRawLongBits12 = Double.doubleToRawLongBits(d2);
                    long jA016 = ANS.A07();
                    return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r210, r21, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b2, jDoubleToRawLongBits9, jA016, jA016, jDoubleToRawLongBits12, j, false, false, z, false);
                }
                i2 = 0;
                if (c2496Ld7 == null) {
                    r4 = c2496Ld7.A07;
                    if (r4 != null) {
                        r4 = 2QN.A04;
                        if (c2496Ld7 == null) {
                            truncateAt = null;
                            i3 = Integer.MIN_VALUE;
                            i4 = Integer.MAX_VALUE;
                            charSequence2 = null;
                        } else {
                            truncateAt = c2496Ld7.A04;
                            i3 = c2496Ld7.A01;
                            i4 = c2496Ld7.A00;
                            charSequence2 = c2496Ld7.A08;
                        }
                    } else {
                        truncateAt = c2496Ld7.A04;
                        i3 = c2496Ld7.A01;
                        i4 = c2496Ld7.A00;
                        charSequence2 = c2496Ld7.A08;
                    }
                } else {
                    r4 = 2QN.A04;
                    if (c2496Ld7 == null) {
                        truncateAt = null;
                        i3 = Integer.MIN_VALUE;
                        i4 = Integer.MAX_VALUE;
                        charSequence2 = null;
                    } else {
                        truncateAt = c2496Ld7.A04;
                        i3 = c2496Ld7.A01;
                        i4 = c2496Ld7.A00;
                        charSequence2 = c2496Ld7.A08;
                    }
                }
                f7 = c2507LdI.A01;
                if (f7 > 0.0f) {
                    numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                } else {
                    numValueOf2 = null;
                }
                if (f7 > 0.0f) {
                    d2 = f7;
                } else {
                    d2 = 0.0d;
                }
                long jDoubleToRawLongBits13 = Double.doubleToRawLongBits(d2);
                long jA017 = ANS.A07();
                return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r210, r21, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b2, jDoubleToRawLongBits9, jA017, jA017, jDoubleToRawLongBits13, j, false, false, z, false);
                i = 0;
                if (c2496Ld7 != null) {
                    i2 = 0;
                    if (c2496Ld7 == null) {
                        r4 = c2496Ld7.A07;
                        if (r4 != null) {
                            truncateAt = c2496Ld7.A04;
                            i3 = c2496Ld7.A01;
                            i4 = c2496Ld7.A00;
                            charSequence2 = c2496Ld7.A08;
                        }
                    }
                    f7 = c2507LdI.A01;
                    if (f7 > 0.0f) {
                        numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                    } else {
                        numValueOf2 = null;
                    }
                    if (f7 > 0.0f) {
                        d2 = f7;
                    } else {
                        d2 = 0.0d;
                    }
                    long jDoubleToRawLongBits14 = Double.doubleToRawLongBits(d2);
                    long jA018 = ANS.A07();
                    return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r210, r21, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b2, jDoubleToRawLongBits9, jA018, jA018, jDoubleToRawLongBits14, j, false, false, z, false);
                }
                num = c2496Ld7.A0B;
                if (num != null) {
                    i2 = 0;
                    if (c2496Ld7 == null) {
                    }
                    f7 = c2507LdI.A01;
                    if (f7 > 0.0f) {
                        numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                    } else {
                        numValueOf2 = null;
                    }
                    if (f7 > 0.0f) {
                        d2 = f7;
                    } else {
                        d2 = 0.0d;
                    }
                    long jDoubleToRawLongBits15 = Double.doubleToRawLongBits(d2);
                    long jA019 = ANS.A07();
                    return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r210, r21, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b2, jDoubleToRawLongBits9, jA019, jA019, jDoubleToRawLongBits15, j, false, false, z, false);
                }
                switch (num.intValue()) {
                    case TonePalette.NEUTRAL /* 1 */:
                        i2 = 1;
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        i2 = 2;
                        break;
                    default:
                        i2 = 0;
                        break;
                }
                r4 = c2496Ld7.A07;
                if (r4 != null) {
                    truncateAt = c2496Ld7.A04;
                    i3 = c2496Ld7.A01;
                    i4 = c2496Ld7.A00;
                    charSequence2 = c2496Ld7.A08;
                }
                f7 = c2507LdI.A01;
                if (f7 > 0.0f) {
                    numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                } else {
                    numValueOf2 = null;
                }
                if (f7 > 0.0f) {
                    d2 = f7;
                } else {
                    d2 = 0.0d;
                }
                long jDoubleToRawLongBits16 = Double.doubleToRawLongBits(d2);
                long jA0110 = ANS.A07();
                return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r210, r21, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b2, jDoubleToRawLongBits9, jA0110, jA0110, jDoubleToRawLongBits16, j, false, false, z, false);
                r4 = 2QN.A04;
                if (c2496Ld7 == null) {
                    truncateAt = null;
                    i3 = Integer.MIN_VALUE;
                    i4 = Integer.MAX_VALUE;
                    charSequence2 = null;
                } else {
                    truncateAt = c2496Ld7.A04;
                    i3 = c2496Ld7.A01;
                    i4 = c2496Ld7.A00;
                    charSequence2 = c2496Ld7.A08;
                }
                f7 = c2507LdI.A01;
                if (f7 > 0.0f) {
                    numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                } else {
                    numValueOf2 = null;
                }
                if (f7 > 0.0f) {
                    d2 = f7;
                } else {
                    d2 = 0.0d;
                }
                long jDoubleToRawLongBits17 = Double.doubleToRawLongBits(d2);
                long jA0111 = ANS.A07();
                return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r210, r21, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b2, jDoubleToRawLongBits9, jA0111, jA0111, jDoubleToRawLongBits17, j, false, false, z, false);
            }
            r32 = 1S9.A06(2J6.A0b(AbstractC4867Mcy.A00(mxy.A01, 6jp.A02(r13, melA05) + r15.A07(2131492885), resourcesA04.getConfiguration().fontScale)));
            bool2.equals(null);
            charSequence = this.A06;
            charSequenceEHG = charSequence;
            if (!(charSequence instanceof Spanned)) {
                z = false;
                j = 9221401712017801216L;
                numValueOf = null;
                szDArr = null;
            } else {
                z = false;
                j = 9221401712017801216L;
                numValueOf = null;
                szDArr = null;
            }
            r9 = 1Rt.A02;
            if (szDArr != null) {
                if (szDArr.length == 0) {
                }
            }
            1Rt r24 = 20Y.A0f(r9, !z2);
            r12 = 2J8.A09;
            long jA05 = A03(r12);
            r11 = 2J8.A03;
            1Rt r110 = 2H1.A0v(r24, 1S9.A06(A03(2J8.A08)), 1S9.A06(jA05), 1S9.A06(A03(2J8.A04)), 1S9.A06(A03(r11)));
            if (typefaceA04 != null) {
                int iFzs5 = r66.Fzs(A03(r12));
                int iFzs6 = r66.Fzs(A03(r11));
                int[] iArrA03 = AbstractC5202Mje.A01(typefaceA04, 1kA.A00(), iA04);
                r14 = Fv6.A0c(r9, AbstractC1600L6t.A0Z(iFzs5 - iArrA03[1]), ((long) (iFzs6 - iArrA03[2])) | 9221401712017801216L);
            }
            1Rt r111 = r110.A00(r14);
            L78 l711 = this.A01;
            1Rt r211 = r111.A00(l711 != null ? l711.A01 : null);
            if (c2496Ld7 != null) {
                Object objA05 = 195.A02(98844);
                csz.A0a(objA05);
                charSequenceEHG = ((4O7) objA05).EHG(iA04, charSequenceEHG);
            } else {
                Object objA06 = 195.A02(98844);
                csz.A0a(objA06);
                charSequenceEHG = ((4O7) objA06).EHG(iA04, charSequenceEHG);
            }
            r1 = c5224Mk3.A02;
            if (r1 == null) {
                iA01 = c5224Mk3.A01(context);
            } else {
                iA01 = Fv5.A01(r1, r5);
            }
            long jA0b3 = 2J6.A0b(fA02);
            f6 = c2507LdI.A03;
            if (f6 > 0.0f) {
                iA07 = AbstractC1602L6v.A07(c2507LdI.A02);
            } else {
                iA07 = -7829368;
            }
            if (f6 > 0.0f) {
                d = f6;
            } else {
                d = 0.0d;
            }
            long jDoubleToRawLongBits18 = Double.doubleToRawLongBits(d);
            if (c2496Ld7 != null) {
                2Qs r25 = 2Qs.A04;
                if (c2496Ld7 == null) {
                    num2 = c2496Ld7.A09;
                    if (num2 != null) {
                        switch (num2.intValue()) {
                            case TonePalette.NEUTRAL /* 1 */:
                                i = 1;
                                break;
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                i = 2;
                                break;
                            default:
                                i = 0;
                                break;
                        }
                    }
                    num = c2496Ld7.A0B;
                    if (num != null) {
                        switch (num.intValue()) {
                            case TonePalette.NEUTRAL /* 1 */:
                                i2 = 1;
                                break;
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                i2 = 2;
                                break;
                            default:
                                i2 = 0;
                                break;
                        }
                    }
                    r4 = c2496Ld7.A07;
                    if (r4 != null) {
                        r4 = 2QN.A04;
                        if (c2496Ld7 == null) {
                            truncateAt = null;
                            i3 = Integer.MIN_VALUE;
                            i4 = Integer.MAX_VALUE;
                            charSequence2 = null;
                        } else {
                            truncateAt = c2496Ld7.A04;
                            i3 = c2496Ld7.A01;
                            i4 = c2496Ld7.A00;
                            charSequence2 = c2496Ld7.A08;
                        }
                    } else {
                        truncateAt = c2496Ld7.A04;
                        i3 = c2496Ld7.A01;
                        i4 = c2496Ld7.A00;
                        charSequence2 = c2496Ld7.A08;
                    }
                    f7 = c2507LdI.A01;
                    if (f7 > 0.0f) {
                        numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                    } else {
                        numValueOf2 = null;
                    }
                    if (f7 > 0.0f) {
                        d2 = f7;
                    } else {
                        d2 = 0.0d;
                    }
                    long jDoubleToRawLongBits19 = Double.doubleToRawLongBits(d2);
                    long jA0112 = ANS.A07();
                    return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r211, r25, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b3, jDoubleToRawLongBits18, jA0112, jA0112, jDoubleToRawLongBits19, j, false, false, z, false);
                }
                i2 = 0;
                if (c2496Ld7 == null) {
                    r4 = c2496Ld7.A07;
                    if (r4 != null) {
                        r4 = 2QN.A04;
                        if (c2496Ld7 == null) {
                            truncateAt = null;
                            i3 = Integer.MIN_VALUE;
                            i4 = Integer.MAX_VALUE;
                            charSequence2 = null;
                        } else {
                            truncateAt = c2496Ld7.A04;
                            i3 = c2496Ld7.A01;
                            i4 = c2496Ld7.A00;
                            charSequence2 = c2496Ld7.A08;
                        }
                    } else {
                        truncateAt = c2496Ld7.A04;
                        i3 = c2496Ld7.A01;
                        i4 = c2496Ld7.A00;
                        charSequence2 = c2496Ld7.A08;
                    }
                } else {
                    r4 = 2QN.A04;
                    if (c2496Ld7 == null) {
                        truncateAt = null;
                        i3 = Integer.MIN_VALUE;
                        i4 = Integer.MAX_VALUE;
                        charSequence2 = null;
                    } else {
                        truncateAt = c2496Ld7.A04;
                        i3 = c2496Ld7.A01;
                        i4 = c2496Ld7.A00;
                        charSequence2 = c2496Ld7.A08;
                    }
                }
                f7 = c2507LdI.A01;
                if (f7 > 0.0f) {
                    numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                } else {
                    numValueOf2 = null;
                }
                if (f7 > 0.0f) {
                    d2 = f7;
                } else {
                    d2 = 0.0d;
                }
                long jDoubleToRawLongBits110 = Double.doubleToRawLongBits(d2);
                long jA0113 = ANS.A07();
                return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r211, r25, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b3, jDoubleToRawLongBits18, jA0113, jA0113, jDoubleToRawLongBits110, j, false, false, z, false);
            }
            2Qs r26 = 2Qs.A04;
            if (c2496Ld7 == null) {
                num2 = c2496Ld7.A09;
                if (num2 != null) {
                    switch (num2.intValue()) {
                        case TonePalette.NEUTRAL /* 1 */:
                            i = 1;
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            i = 2;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                }
                num = c2496Ld7.A0B;
                if (num != null) {
                    switch (num.intValue()) {
                        case TonePalette.NEUTRAL /* 1 */:
                            i2 = 1;
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            i2 = 2;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                }
                r4 = c2496Ld7.A07;
                if (r4 != null) {
                    r4 = 2QN.A04;
                    if (c2496Ld7 == null) {
                        truncateAt = null;
                        i3 = Integer.MIN_VALUE;
                        i4 = Integer.MAX_VALUE;
                        charSequence2 = null;
                    } else {
                        truncateAt = c2496Ld7.A04;
                        i3 = c2496Ld7.A01;
                        i4 = c2496Ld7.A00;
                        charSequence2 = c2496Ld7.A08;
                    }
                } else {
                    truncateAt = c2496Ld7.A04;
                    i3 = c2496Ld7.A01;
                    i4 = c2496Ld7.A00;
                    charSequence2 = c2496Ld7.A08;
                }
                f7 = c2507LdI.A01;
                if (f7 > 0.0f) {
                    numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                } else {
                    numValueOf2 = null;
                }
                if (f7 > 0.0f) {
                    d2 = f7;
                } else {
                    d2 = 0.0d;
                }
                long jDoubleToRawLongBits111 = Double.doubleToRawLongBits(d2);
                long jA0114 = ANS.A07();
                return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r211, r26, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b3, jDoubleToRawLongBits18, jA0114, jA0114, jDoubleToRawLongBits111, j, false, false, z, false);
            }
            i2 = 0;
            if (c2496Ld7 == null) {
                r4 = c2496Ld7.A07;
                if (r4 != null) {
                    r4 = 2QN.A04;
                    if (c2496Ld7 == null) {
                        truncateAt = null;
                        i3 = Integer.MIN_VALUE;
                        i4 = Integer.MAX_VALUE;
                        charSequence2 = null;
                    } else {
                        truncateAt = c2496Ld7.A04;
                        i3 = c2496Ld7.A01;
                        i4 = c2496Ld7.A00;
                        charSequence2 = c2496Ld7.A08;
                    }
                } else {
                    truncateAt = c2496Ld7.A04;
                    i3 = c2496Ld7.A01;
                    i4 = c2496Ld7.A00;
                    charSequence2 = c2496Ld7.A08;
                }
            } else {
                r4 = 2QN.A04;
                if (c2496Ld7 == null) {
                    truncateAt = null;
                    i3 = Integer.MIN_VALUE;
                    i4 = Integer.MAX_VALUE;
                    charSequence2 = null;
                } else {
                    truncateAt = c2496Ld7.A04;
                    i3 = c2496Ld7.A01;
                    i4 = c2496Ld7.A00;
                    charSequence2 = c2496Ld7.A08;
                }
            }
            f7 = c2507LdI.A01;
            if (f7 > 0.0f) {
                numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
            } else {
                numValueOf2 = null;
            }
            if (f7 > 0.0f) {
                d2 = f7;
            } else {
                d2 = 0.0d;
            }
            long jDoubleToRawLongBits112 = Double.doubleToRawLongBits(d2);
            long jA0115 = ANS.A07();
            return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r211, r26, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b3, jDoubleToRawLongBits18, jA0115, jA0115, jDoubleToRawLongBits112, j, false, false, z, false);
            i = 0;
            if (c2496Ld7 != null) {
                i2 = 0;
                if (c2496Ld7 == null) {
                    r4 = c2496Ld7.A07;
                    if (r4 != null) {
                        truncateAt = c2496Ld7.A04;
                        i3 = c2496Ld7.A01;
                        i4 = c2496Ld7.A00;
                        charSequence2 = c2496Ld7.A08;
                    }
                }
                f7 = c2507LdI.A01;
                if (f7 > 0.0f) {
                    numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                } else {
                    numValueOf2 = null;
                }
                if (f7 > 0.0f) {
                    d2 = f7;
                } else {
                    d2 = 0.0d;
                }
                long jDoubleToRawLongBits113 = Double.doubleToRawLongBits(d2);
                long jA0116 = ANS.A07();
                return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r211, r26, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b3, jDoubleToRawLongBits18, jA0116, jA0116, jDoubleToRawLongBits113, j, false, false, z, false);
            }
            num = c2496Ld7.A0B;
            if (num != null) {
                i2 = 0;
                if (c2496Ld7 == null) {
                }
                f7 = c2507LdI.A01;
                if (f7 > 0.0f) {
                    numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                } else {
                    numValueOf2 = null;
                }
                if (f7 > 0.0f) {
                    d2 = f7;
                } else {
                    d2 = 0.0d;
                }
                long jDoubleToRawLongBits114 = Double.doubleToRawLongBits(d2);
                long jA0117 = ANS.A07();
                return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r211, r26, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b3, jDoubleToRawLongBits18, jA0117, jA0117, jDoubleToRawLongBits114, j, false, false, z, false);
            }
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    i2 = 1;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    i2 = 2;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            r4 = c2496Ld7.A07;
            if (r4 != null) {
                truncateAt = c2496Ld7.A04;
                i3 = c2496Ld7.A01;
                i4 = c2496Ld7.A00;
                charSequence2 = c2496Ld7.A08;
            }
            f7 = c2507LdI.A01;
            if (f7 > 0.0f) {
                numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
            } else {
                numValueOf2 = null;
            }
            if (f7 > 0.0f) {
                d2 = f7;
            } else {
                d2 = 0.0d;
            }
            long jDoubleToRawLongBits115 = Double.doubleToRawLongBits(d2);
            long jA0118 = ANS.A07();
            return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r211, r26, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b3, jDoubleToRawLongBits18, jA0118, jA0118, jDoubleToRawLongBits115, j, false, false, z, false);
            r4 = 2QN.A04;
            if (c2496Ld7 == null) {
                truncateAt = null;
                i3 = Integer.MIN_VALUE;
                i4 = Integer.MAX_VALUE;
                charSequence2 = null;
            } else {
                truncateAt = c2496Ld7.A04;
                i3 = c2496Ld7.A01;
                i4 = c2496Ld7.A00;
                charSequence2 = c2496Ld7.A08;
            }
            f7 = c2507LdI.A01;
            if (f7 > 0.0f) {
                numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
            } else {
                numValueOf2 = null;
            }
            if (f7 > 0.0f) {
                d2 = f7;
            } else {
                d2 = 0.0d;
            }
            long jDoubleToRawLongBits116 = Double.doubleToRawLongBits(d2);
            long jA0119 = ANS.A07();
            return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r211, r26, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b3, jDoubleToRawLongBits18, jA0119, jA0119, jDoubleToRawLongBits116, j, false, false, z, false);
        }
        f = 0.15f;
        f2 = 0.65f;
        f3 = 0.5f;
        f4 = 1.0f;
        c2507LdI = new C2507LdI(f3, f4, f, f2);
        float fA03 = 6jp.A01(r13, melA05);
        if (mxy != null) {
            f5 = mxy.A01;
        } else {
            f5 = null;
        }
        Resources resourcesA05 = r5.A04();
        float fA04 = AbstractC4867Mcy.A01(f5, fA03, resourcesA05.getConfiguration().fontScale);
        1PW r112 = r5.A0E;
        iA04 = r112.A04(fA04);
        if (mxy != null) {
            r32 = null;
            if (mxy != null) {
                bool2.equals(null);
            }
        } else {
            r32 = null;
            if (mxy != null) {
                bool2.equals(null);
            }
        }
        charSequence = this.A06;
        charSequenceEHG = charSequence;
        if (!(charSequence instanceof Spanned)) {
            z = false;
            j = 9221401712017801216L;
            numValueOf = null;
            szDArr = null;
        } else {
            z = false;
            j = 9221401712017801216L;
            numValueOf = null;
            szDArr = null;
        }
        r9 = 1Rt.A02;
        if (szDArr != null) {
            if (szDArr.length == 0) {
            }
        }
        1Rt r27 = 20Y.A0f(r9, !z2);
        r12 = 2J8.A09;
        long jA06 = A03(r12);
        r11 = 2J8.A03;
        1Rt r113 = 2H1.A0v(r27, 1S9.A06(A03(2J8.A08)), 1S9.A06(jA06), 1S9.A06(A03(2J8.A04)), 1S9.A06(A03(r11)));
        if (typefaceA04 != null) {
            int iFzs7 = r66.Fzs(A03(r12));
            int iFzs8 = r66.Fzs(A03(r11));
            int[] iArrA04 = AbstractC5202Mje.A01(typefaceA04, 1kA.A00(), iA04);
            r14 = Fv6.A0c(r9, AbstractC1600L6t.A0Z(iFzs7 - iArrA04[1]), ((long) (iFzs8 - iArrA04[2])) | 9221401712017801216L);
        }
        1Rt r114 = r113.A00(r14);
        L78 l712 = this.A01;
        1Rt r212 = r114.A00(l712 != null ? l712.A01 : null);
        if (c2496Ld7 != null) {
            Object objA07 = 195.A02(98844);
            csz.A0a(objA07);
            charSequenceEHG = ((4O7) objA07).EHG(iA04, charSequenceEHG);
        } else {
            Object objA08 = 195.A02(98844);
            csz.A0a(objA08);
            charSequenceEHG = ((4O7) objA08).EHG(iA04, charSequenceEHG);
        }
        r1 = c5224Mk3.A02;
        if (r1 == null) {
            iA01 = c5224Mk3.A01(context);
        } else {
            iA01 = Fv5.A01(r1, r5);
        }
        long jA0b4 = 2J6.A0b(fA04);
        f6 = c2507LdI.A03;
        if (f6 > 0.0f) {
            iA07 = AbstractC1602L6v.A07(c2507LdI.A02);
        } else {
            iA07 = -7829368;
        }
        if (f6 > 0.0f) {
            d = f6;
        } else {
            d = 0.0d;
        }
        long jDoubleToRawLongBits117 = Double.doubleToRawLongBits(d);
        if (c2496Ld7 != null) {
            2Qs r28 = 2Qs.A04;
            if (c2496Ld7 == null) {
                num2 = c2496Ld7.A09;
                if (num2 != null) {
                    switch (num2.intValue()) {
                        case TonePalette.NEUTRAL /* 1 */:
                            i = 1;
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            i = 2;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                }
                num = c2496Ld7.A0B;
                if (num != null) {
                    switch (num.intValue()) {
                        case TonePalette.NEUTRAL /* 1 */:
                            i2 = 1;
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            i2 = 2;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                }
                r4 = c2496Ld7.A07;
                if (r4 != null) {
                    r4 = 2QN.A04;
                    if (c2496Ld7 == null) {
                        truncateAt = null;
                        i3 = Integer.MIN_VALUE;
                        i4 = Integer.MAX_VALUE;
                        charSequence2 = null;
                    } else {
                        truncateAt = c2496Ld7.A04;
                        i3 = c2496Ld7.A01;
                        i4 = c2496Ld7.A00;
                        charSequence2 = c2496Ld7.A08;
                    }
                } else {
                    truncateAt = c2496Ld7.A04;
                    i3 = c2496Ld7.A01;
                    i4 = c2496Ld7.A00;
                    charSequence2 = c2496Ld7.A08;
                }
                f7 = c2507LdI.A01;
                if (f7 > 0.0f) {
                    numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
                } else {
                    numValueOf2 = null;
                }
                if (f7 > 0.0f) {
                    d2 = f7;
                } else {
                    d2 = 0.0d;
                }
                long jDoubleToRawLongBits118 = Double.doubleToRawLongBits(d2);
                long jA01110 = ANS.A07();
                return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r212, r28, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b4, jDoubleToRawLongBits117, jA01110, jA01110, jDoubleToRawLongBits118, j, false, false, z, false);
            }
            i2 = 0;
            if (c2496Ld7 == null) {
                r4 = c2496Ld7.A07;
                if (r4 != null) {
                    r4 = 2QN.A04;
                    if (c2496Ld7 == null) {
                        truncateAt = null;
                        i3 = Integer.MIN_VALUE;
                        i4 = Integer.MAX_VALUE;
                        charSequence2 = null;
                    } else {
                        truncateAt = c2496Ld7.A04;
                        i3 = c2496Ld7.A01;
                        i4 = c2496Ld7.A00;
                        charSequence2 = c2496Ld7.A08;
                    }
                } else {
                    truncateAt = c2496Ld7.A04;
                    i3 = c2496Ld7.A01;
                    i4 = c2496Ld7.A00;
                    charSequence2 = c2496Ld7.A08;
                }
            } else {
                r4 = 2QN.A04;
                if (c2496Ld7 == null) {
                    truncateAt = null;
                    i3 = Integer.MIN_VALUE;
                    i4 = Integer.MAX_VALUE;
                    charSequence2 = null;
                } else {
                    truncateAt = c2496Ld7.A04;
                    i3 = c2496Ld7.A01;
                    i4 = c2496Ld7.A00;
                    charSequence2 = c2496Ld7.A08;
                }
            }
            f7 = c2507LdI.A01;
            if (f7 > 0.0f) {
                numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
            } else {
                numValueOf2 = null;
            }
            if (f7 > 0.0f) {
                d2 = f7;
            } else {
                d2 = 0.0d;
            }
            long jDoubleToRawLongBits119 = Double.doubleToRawLongBits(d2);
            long jA01111 = ANS.A07();
            return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r212, r28, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b4, jDoubleToRawLongBits117, jA01111, jA01111, jDoubleToRawLongBits119, j, false, false, z, false);
        }
        2Qs r213 = 2Qs.A04;
        if (c2496Ld7 == null) {
            num2 = c2496Ld7.A09;
            if (num2 != null) {
                switch (num2.intValue()) {
                    case TonePalette.NEUTRAL /* 1 */:
                        i = 1;
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        i = 2;
                        break;
                    default:
                        i = 0;
                        break;
                }
            }
            num = c2496Ld7.A0B;
            if (num != null) {
                switch (num.intValue()) {
                    case TonePalette.NEUTRAL /* 1 */:
                        i2 = 1;
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        i2 = 2;
                        break;
                    default:
                        i2 = 0;
                        break;
                }
            }
            r4 = c2496Ld7.A07;
            if (r4 != null) {
                r4 = 2QN.A04;
                if (c2496Ld7 == null) {
                    truncateAt = null;
                    i3 = Integer.MIN_VALUE;
                    i4 = Integer.MAX_VALUE;
                    charSequence2 = null;
                } else {
                    truncateAt = c2496Ld7.A04;
                    i3 = c2496Ld7.A01;
                    i4 = c2496Ld7.A00;
                    charSequence2 = c2496Ld7.A08;
                }
            } else {
                truncateAt = c2496Ld7.A04;
                i3 = c2496Ld7.A01;
                i4 = c2496Ld7.A00;
                charSequence2 = c2496Ld7.A08;
            }
            f7 = c2507LdI.A01;
            if (f7 > 0.0f) {
                numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
            } else {
                numValueOf2 = null;
            }
            if (f7 > 0.0f) {
                d2 = f7;
            } else {
                d2 = 0.0d;
            }
            long jDoubleToRawLongBits1110 = Double.doubleToRawLongBits(d2);
            long jA01112 = ANS.A07();
            return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r212, r213, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b4, jDoubleToRawLongBits117, jA01112, jA01112, jDoubleToRawLongBits1110, j, false, false, z, false);
        }
        i2 = 0;
        if (c2496Ld7 == null) {
            r4 = c2496Ld7.A07;
            if (r4 != null) {
                r4 = 2QN.A04;
                if (c2496Ld7 == null) {
                    truncateAt = null;
                    i3 = Integer.MIN_VALUE;
                    i4 = Integer.MAX_VALUE;
                    charSequence2 = null;
                } else {
                    truncateAt = c2496Ld7.A04;
                    i3 = c2496Ld7.A01;
                    i4 = c2496Ld7.A00;
                    charSequence2 = c2496Ld7.A08;
                }
            } else {
                truncateAt = c2496Ld7.A04;
                i3 = c2496Ld7.A01;
                i4 = c2496Ld7.A00;
                charSequence2 = c2496Ld7.A08;
            }
        } else {
            r4 = 2QN.A04;
            if (c2496Ld7 == null) {
                truncateAt = null;
                i3 = Integer.MIN_VALUE;
                i4 = Integer.MAX_VALUE;
                charSequence2 = null;
            } else {
                truncateAt = c2496Ld7.A04;
                i3 = c2496Ld7.A01;
                i4 = c2496Ld7.A00;
                charSequence2 = c2496Ld7.A08;
            }
        }
        f7 = c2507LdI.A01;
        if (f7 > 0.0f) {
            numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
        } else {
            numValueOf2 = null;
        }
        if (f7 > 0.0f) {
            d2 = f7;
        } else {
            d2 = 0.0d;
        }
        long jDoubleToRawLongBits1111 = Double.doubleToRawLongBits(d2);
        long jA01113 = ANS.A07();
        return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r212, r213, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b4, jDoubleToRawLongBits117, jA01113, jA01113, jDoubleToRawLongBits1111, j, false, false, z, false);
        i = 0;
        if (c2496Ld7 != null) {
            i2 = 0;
            if (c2496Ld7 == null) {
                r4 = c2496Ld7.A07;
                if (r4 != null) {
                    truncateAt = c2496Ld7.A04;
                    i3 = c2496Ld7.A01;
                    i4 = c2496Ld7.A00;
                    charSequence2 = c2496Ld7.A08;
                }
            }
            f7 = c2507LdI.A01;
            if (f7 > 0.0f) {
                numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
            } else {
                numValueOf2 = null;
            }
            if (f7 > 0.0f) {
                d2 = f7;
            } else {
                d2 = 0.0d;
            }
            long jDoubleToRawLongBits1112 = Double.doubleToRawLongBits(d2);
            long jA01114 = ANS.A07();
            return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r212, r213, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b4, jDoubleToRawLongBits117, jA01114, jA01114, jDoubleToRawLongBits1112, j, false, false, z, false);
        }
        num = c2496Ld7.A0B;
        if (num != null) {
            i2 = 0;
            if (c2496Ld7 == null) {
            }
            f7 = c2507LdI.A01;
            if (f7 > 0.0f) {
                numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
            } else {
                numValueOf2 = null;
            }
            if (f7 > 0.0f) {
                d2 = f7;
            } else {
                d2 = 0.0d;
            }
            long jDoubleToRawLongBits1113 = Double.doubleToRawLongBits(d2);
            long jA01115 = ANS.A07();
            return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r212, r213, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b4, jDoubleToRawLongBits117, jA01115, jA01115, jDoubleToRawLongBits1113, j, false, false, z, false);
        }
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                i2 = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i2 = 2;
                break;
            default:
                i2 = 0;
                break;
        }
        r4 = c2496Ld7.A07;
        if (r4 != null) {
            truncateAt = c2496Ld7.A04;
            i3 = c2496Ld7.A01;
            i4 = c2496Ld7.A00;
            charSequence2 = c2496Ld7.A08;
        }
        f7 = c2507LdI.A01;
        if (f7 > 0.0f) {
            numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
        } else {
            numValueOf2 = null;
        }
        if (f7 > 0.0f) {
            d2 = f7;
        } else {
            d2 = 0.0d;
        }
        long jDoubleToRawLongBits1114 = Double.doubleToRawLongBits(d2);
        long jA01116 = ANS.A07();
        return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r212, r213, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b4, jDoubleToRawLongBits117, jA01116, jA01116, jDoubleToRawLongBits1114, j, false, false, z, false);
        r4 = 2QN.A04;
        if (c2496Ld7 == null) {
            truncateAt = null;
            i3 = Integer.MIN_VALUE;
            i4 = Integer.MAX_VALUE;
            charSequence2 = null;
        } else {
            truncateAt = c2496Ld7.A04;
            i3 = c2496Ld7.A01;
            i4 = c2496Ld7.A00;
            charSequence2 = c2496Ld7.A08;
        }
        f7 = c2507LdI.A01;
        if (f7 > 0.0f) {
            numValueOf2 = Integer.valueOf(AbstractC1602L6v.A07(c2507LdI.A00));
        } else {
            numValueOf2 = null;
        }
        if (f7 > 0.0f) {
            d2 = f7;
        } else {
            d2 = 0.0d;
        }
        long jDoubleToRawLongBits1115 = Double.doubleToRawLongBits(d2);
        long jA01117 = ANS.A07();
        return 8hY.A00(typefaceA04, truncateAt, (5dD) null, (1PX) null, r66, r212, r213, r4, r32, (1S9) null, charSequenceEHG, charSequence2, numValueOf, numValueOf2, (String) null, 1.0f, 0.0f, iA01, 0, iA07, i, i3, i4, 0, i2, jA0b4, jDoubleToRawLongBits117, jA01117, jA01117, jDoubleToRawLongBits1115, j, false, false, z, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FDSText(1js r2, L78 l78, 5Hc r4, MXY mxy, MBF mbf, C2496Ld7 c2496Ld7, CharSequence charSequence) {
        super("FDSText");
        18m.A1A(charSequence, r4, r2);
        this.A06 = charSequence;
        this.A02 = r4;
        this.A00 = r2;
        this.A04 = mbf;
        this.A05 = c2496Ld7;
        this.A03 = mxy;
        this.A01 = l78;
    }
}
