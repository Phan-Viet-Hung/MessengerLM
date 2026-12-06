package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.text.FDSText;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.presence.status.data.model.StatusElementType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3607Lvo extends 1NX {
    public float A00;
    public int A01;
    public FbUserSession A02;
    public 1PX A03;
    public 1PX A04;
    public 1PX A05;
    public 1PX A06;
    public 1PX A07;
    public 1Pz A08;
    public MigColorScheme A09;
    public C2518LdT A0A;
    public C4356MMg A0B;
    public C5421Mpc A0C;
    public StatusElementModel A0D;
    public C5326MmW A0E;
    public Boolean A0F;
    public Function0 A0G;
    public Function0 A0H;
    public Function0 A0I;
    public Function0 A0J;
    public Function0 A0K;
    public Function1 A0L;
    public Function1 A0M;
    public Function1 A0N;
    public Function1 A0O;
    public Function1 A0P;
    public Function1 A0Q;
    public Function3 A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;

    /* JADX WARN: Code duplicated, block: B:18:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    public static final C2483Lcr A03(int i, int i2, boolean z) {
        Integer num;
        Float fValueOf;
        float f;
        EnumC4146MDp enumC4146MDp;
        2ZX r0;
        2JS r6;
        C2483Lcr c2483Lcr;
        Float fValueOf2;
        float f2 = z ? 0.0f : 5.0f;
        if (i2 < 3 || i != 0) {
            if (i2 < 3) {
                if (i != 1) {
                    num = 0Rv.A00;
                    fValueOf = null;
                    f = 2.0f;
                    enumC4146MDp = EnumC4146MDp.A02;
                } else {
                    num = 0Rv.A01;
                    enumC4146MDp = EnumC4146MDp.A05;
                    fValueOf = null;
                    f = -2.0f;
                }
            } else if (i == 1) {
                num = 0Rv.A00;
                r6 = 2JS.A07;
                enumC4146MDp = EnumC4146MDp.A03;
                fValueOf2 = Float.valueOf(50.0f);
                fValueOf = Float.valueOf(f2);
                f = 5.0f;
            } else if (i == 2) {
                num = 0Rv.A01;
                enumC4146MDp = EnumC4146MDp.A05;
                fValueOf = null;
                f = -2.0f;
            } else if (i != 1) {
                num = 0Rv.A00;
                fValueOf = null;
                f = 2.0f;
                enumC4146MDp = EnumC4146MDp.A02;
            } else {
                num = 0Rv.A01;
                enumC4146MDp = EnumC4146MDp.A05;
                fValueOf = null;
                f = -2.0f;
            }
            r0 = 2ZX.A02;
            r6 = 2JS.A04;
            c2483Lcr = new C2483Lcr();
            c2483Lcr.A05 = fValueOf;
            c2483Lcr.A04 = fValueOf;
            c2483Lcr.A06 = num;
            c2483Lcr.A00 = f;
            c2483Lcr.A01 = enumC4146MDp;
            c2483Lcr.A03 = r0;
            c2483Lcr.A02 = r6;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2483Lcr;
        }
        num = 0Rv.A00;
        r6 = 2JS.A06;
        enumC4146MDp = EnumC4146MDp.A04;
        fValueOf2 = Float.valueOf(f2);
        fValueOf = Float.valueOf(50.0f);
        f = -5.0f;
        r0 = 2ZX.A02;
        c2483Lcr = new C2483Lcr();
        c2483Lcr.A05 = fValueOf2;
        c2483Lcr.A04 = fValueOf;
        c2483Lcr.A06 = num;
        c2483Lcr.A00 = f;
        c2483Lcr.A01 = enumC4146MDp;
        c2483Lcr.A03 = r0;
        c2483Lcr.A02 = r6;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2483Lcr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C2484Lcs A04(1PS r32, StatusElementModel statusElementModel, int i, int i2) throws 0Up {
        long jA0L;
        long jA0H;
        long jA0d;
        float fMeasureText;
        csz.A0q(statusElementModel, 1);
        boolean z = statusElementModel instanceof StatusElementModel.StatusMusicElementModel;
        int i3 = 200;
        Float fValueOf = Float.valueOf(100.0f);
        if (!z) {
            if (!(statusElementModel instanceof StatusElementModel.StatusPhotoElementModel)) {
                if (statusElementModel instanceof StatusElementModel.StatusActivityElementModel) {
                    if (((StatusElementModel.StatusActivityElementModel) statusElementModel).A00 != null) {
                        long jA0N = 2J6.A0N();
                        long jA0T = 2J6.A0T();
                        return new C2484Lcs(null, jA0N, jA0N, jA0N, jA0N, jA0T, jA0T);
                    }
                    jA0L = 2J6.A0d(80);
                    jA0H = 2J6.A0H();
                    jA0d = 2J6.A0d(168);
                    if (i == 2 || i2 < 3) {
                        fValueOf = null;
                    }
                    i3 = 100;
                } else if (statusElementModel instanceof StatusElementModel.StatusLocationElementModel) {
                    jA0L = 2J6.A0L();
                    jA0H = 2J6.A0H();
                    jA0d = 2J6.A0d(168);
                } else if (!(statusElementModel instanceof StatusElementModel.StatusGifElementModel)) {
                    if (!(statusElementModel instanceof StatusElementModel$StatusAudioElementModel)) {
                        if (statusElementModel instanceof StatusElementModel.StatusEmojiElementModel) {
                            throw 001.A0O("Emoji element should not be rendered as a regular element");
                        }
                        throw 18k.A1A();
                    }
                    long jA0d2 = 2J6.A0d(80);
                    long jA0B = 2J6.A0B();
                    long jA0d3 = 2J6.A0d(168);
                    if (i == 2 || i2 < 3) {
                        fValueOf = null;
                    }
                    return new C2484Lcs(fValueOf, jA0d2, jA0d3, jA0B, 2J6.A0L(), AbstractC1602L6v.A0G(4MF.A01(r32), 69D.A19), AbstractC1602L6v.A0G(4MF.A01(r32), 69D.A1R));
                }
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(i3);
                long jA09 = 2J6.A09();
                return new C2484Lcs(fValueOf, jA0L, jA0d, jA0H, jDoubleToRawLongBits, jA09, jA09);
            }
            long jA07 = ANS.A07();
            long jA0L2 = 2J6.A0L();
            long jA0d4 = 2J6.A0d(5);
            return new C2484Lcs(null, jA07, jA0L2, jA07, jA0L2, jA0d4, jA0d4);
        }
        Context context = r32.A0B;
        StatusElementModel.StatusMusicElementModel statusMusicElementModel = (StatusElementModel.StatusMusicElementModel) statusElementModel;
        String str = statusMusicElementModel.A0G;
        if (str == null) {
            str = "";
        }
        boolean zA1V = 18m.A1V(statusMusicElementModel.A02, true);
        csz.A0q(context, 0);
        DisplayMetrics displayMetricsA0D = 7Bs.A0D(context);
        float f = displayMetricsA0D.density;
        20V r13 = 20V.A03;
        int i4 = 2R4.A04(r13).textSizeSp;
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(Fv5.A07(context, r13));
        textPaint.setTextSize(TypedValue.applyDimension(2, i4, displayMetricsA0D));
        float fMeasureText2 = textPaint.measureText(str, 0, str.length());
        if (zA1V) {
            textPaint.setTextSize(TypedValue.applyDimension(2, i4 - 2, displayMetricsA0D));
            fMeasureText = textPaint.measureText(Fv2.A00(71), 0, 3);
        } else {
            fMeasureText = 0.0f;
        }
        float fMax = Math.max(64.0f, (context.getResources().getDimensionPixelSize(2132410421) / f) + (context.getResources().getDimensionPixelSize(2132410372) / f) + ((((float) Math.ceil(fMeasureText2 + fMeasureText)) + 4.0f) / f)) + 48.0f;
        if (fMax > 300.0f) {
            fMax = 300.0f;
        }
        jA0L = 2J6.A0d(80);
        jA0H = 2J6.A0B();
        jA0d = Fv3.A03(fMax);
        if (i == 2 || i2 < 3) {
            fValueOf = null;
        }
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(i3);
        long jA010 = 2J6.A09();
        return new C2484Lcs(fValueOf, jA0L, jA0d, jA0H, jDoubleToRawLongBits2, jA010, jA010);
    }

    public static final 02y A05(int i, int i2, boolean z) {
        Float fValueOf;
        Float fValueOf2;
        float f = 15.0f;
        if (z) {
            f = 0.0f;
            if (i2 >= 3) {
                if (i == 0) {
                    fValueOf = Float.valueOf(0.0f);
                    fValueOf2 = Float.valueOf(4.0f);
                } else if (i == 1) {
                    fValueOf = Float.valueOf(4.0f);
                    fValueOf2 = Float.valueOf(0.0f);
                }
                return 02y.A00(fValueOf, fValueOf2);
            }
        }
        Float fValueOf3 = Float.valueOf(f);
        return new 02y(fValueOf3, fValueOf3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:101:0x0286  */
    /* JADX WARN: Code duplicated, block: B:104:0x028b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0291  */
    /* JADX WARN: Code duplicated, block: B:10:0x0081  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:120:0x0323  */
    /* JADX WARN: Code duplicated, block: B:122:0x032a  */
    /* JADX WARN: Code duplicated, block: B:126:0x037d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0390  */
    /* JADX WARN: Code duplicated, block: B:134:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:41:0x0139 A[PHI: r6 r23
      0x0139: PHI (r6v29 com.facebook.presence.status.data.model.StatusElementType) = 
      (r6v25 com.facebook.presence.status.data.model.StatusElementType)
      (r6v30 com.facebook.presence.status.data.model.StatusElementType)
     binds: [B:40:0x0137, B:38:0x0133] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r23v4 boolean) = (r23v0 boolean), (r23v5 boolean) binds: [B:40:0x0137, B:38:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x0145  */
    /* JADX WARN: Code duplicated, block: B:49:0x0155  */
    /* JADX WARN: Code duplicated, block: B:58:0x016a  */
    /* JADX WARN: Code duplicated, block: B:61:0x017f  */
    /* JADX WARN: Code duplicated, block: B:71:0x020c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x021e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0222  */
    /* JADX WARN: Code duplicated, block: B:81:0x0240 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x025e  */
    /* JADX WARN: Code duplicated, block: B:89:0x026c  */
    /* JADX WARN: Instruction removed from duplicated block: B:120:0x0323, please report this as an issue */
    public 1Jx render(2Gk r52) throws 0Up {
        boolean z;
        StatusElementType statusElementType;
        boolean z2;
        String str;
        Integer numValueOf;
        boolean z3;
        1Rt r10;
        FbUserSession fbUserSession;
        int iIntValue;
        1Rt r8;
        1PX r12;
        1PX r11;
        1PX r13;
        1PX r9;
        ArrayList arrayListA0z;
        boolean z4;
        C1664L9f c1664L9fA03;
        1PX r26;
        Function1 function1;
        String str2;
        1PX r14;
        csz.A0q(r52, 0);
        int i = this.A01;
        C2518LdT c2518LdT = this.A0A;
        List list = c2518LdT.A07;
        int size = list.size();
        boolean z5 = c2518LdT.A09;
        C2483Lcr c2483LcrA03 = A03(i, size, z5);
        02y r6 = A05(i, list.size(), z5);
        float fA02 = 18k.A02(r6.first);
        float fA03 = 18k.A02(r6.second);
        r52.A09(2068828125, 0);
        try {
            StatusElementModel.StatusActivityElementModel statusActivityElementModel = this.A0D;
            Integer numValueOf2 = Integer.valueOf(i);
            C2484Lcs c2484Lcs = (C2484Lcs) 2Gp.A00(r52, new C1664L9f(r52, this, 39), new Object[]{statusActivityElementModel, numValueOf2, 7Bs.A0i(list)});
            r52.A07();
            19I r15 = 19h.A00(98874);
            boolean z6 = c2518LdT.A0A;
            if (!z6) {
                2OW r7 = (2OW) 19I.A0F(r15);
                FbUserSession fbUserSession2 = this.A02;
                csz.A0q(fbUserSession2, 0);
                if (r7.A08(fbUserSession2)) {
                    z = 18k.A1Y(1B2.A06(), 72342522169339219L);
                }
            }
            r52.A09(2068828126, 0);
            1PX r46 = Fv7.A0Q(r52, 0.0f);
            r52.A09(2068828127, 0);
            2np r47 = L7B.A01(r52, 34);
            r52.A09(2068828128, 0);
            2Vw.A00(r52, new NLK(5, r52, r46, r47, this, z), new Object[]{Boolean.valueOf(z), numValueOf2});
            r52.A07();
            r52.A09(2068828129, 0);
            1PX r35 = Fv7.A0Q(r52, z6 ? 0.01f : 1.0f);
            r52.A09(2068828130, 0);
            2np r34 = L7B.A01(r52, 36);
            r52.A09(2068828131, 0);
            2Vu r25 = L7B.A02(r52, 35);
            r52.A09(2068828132, 0);
            2Vw.A00(r52, new NLK(6, r34, r35, r25, this, z6), new Object[]{c2483LcrA03, r25.getValue(), Boolean.valueOf(z6)});
            r52.A07();
            boolean z7 = statusActivityElementModel instanceof StatusElementModel.StatusActivityElementModel;
            StatusElementModel.StatusActivityElementModel statusActivityElementModel2 = z7 ? statusActivityElementModel : null;
            StatusElementModel statusElementModel = c2518LdT.A02;
            boolean zAreEqual = csz.areEqual(statusElementModel != null ? statusElementModel.A01() : null, statusActivityElementModel.A01());
            if (statusActivityElementModel2 != null) {
                statusElementType = statusActivityElementModel2.A00;
                if (statusActivityElementModel2.A09) {
                    z2 = true;
                    if (!zAreEqual) {
                        if (!statusActivityElementModel2.A0A || statusElementType != null) {
                            str = statusActivityElementModel2.A06;
                        }
                    }
                    if (z2) {
                        numValueOf = Integer.valueOf(Fv5.A01(1js.A0l, r52.A0D));
                    } else {
                        numValueOf = null;
                    }
                    if (!this.A0S || (statusActivityElementModel instanceof StatusElementModel.StatusMusicElementModel) || (statusActivityElementModel instanceof StatusElementModel.StatusLocationElementModel) || (statusActivityElementModel instanceof StatusElementModel.StatusGifElementModel) || (z7 && statusActivityElementModel.A00 != null)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    C6524NKy c6524NKy = new C6524NKy(11, r15, this, z6);
                    r52.A09(2068828133, 0);
                    0V3 r16 = (0V3) 2Gp.A00(r52, new C1664L9f(r52, this, 38), new Object[0]);
                    r52.A07();
                    C6571NMt c6571NMtA02 = C6571NMt.A02(r15, r16, this, 57);
                    C6524NKy c6524NKy2 = new C6524NKy(10, r15, this, z6);
                    float fA00 = Fv8.A00(r52);
                    int i2 = (int) (40.0f * fA00);
                    float f = fA00 * 8.0f;
                    r52.A09(2068828134, 0);
                    Drawable drawableA07 = Fv6.A07(r52, new NMG(statusElementType, r52, f, 6), new Object[]{statusElementType, Integer.valueOf(i2)});
                    2JS r17 = c2483LcrA03.A02;
                    1Rt r38 = 2QL.A0U(1Rt.A02, c2483LcrA03.A03);
                    Float f2 = c2483LcrA03.A05;
                    Float f3 = c2483LcrA03.A04;
                    r10 = 2QL.A0W(r38, (Float) null, f2, (Float) null, f3, (Float) null, (Float) null, (Float) null);
                    19I.A0H(r15);
                    fbUserSession = this.A02;
                    if (18k.A1Y(18k.A0X(fbUserSession, 0), 72342522171895149L) && f2 == null && f3 == null) {
                        r10 = 2H1.A02(r10);
                    }
                    iIntValue = c2483LcrA03.A06.intValue();
                    if (iIntValue == 0) {
                        r8 = 2H1.A0L(2QL.A0W(r10, (Float) null, (Float) null, (Float) null, (Float) null, Float.valueOf(50.0f), (Float) null, (Float) null), Fv7.A0w(this.A00));
                    } else {
                        if (iIntValue != 1) {
                            throw 18k.A1A();
                        }
                        r8 = 2H1.A0N(2QL.A0V(r10, (Float) null, Float.valueOf(50.0f)), Fv7.A0w(this.A00));
                    }
                    r12 = this.A06;
                    r11 = this.A07;
                    r13 = this.A05;
                    r9 = this.A03;
                    if (r12 != null && r11 != null && r13 != null && r9 != null) {
                        r8 = 5H5.A00(r9, Fv4.A0N(r13, 5H5.A06(r11, 5H5.A05(r12, 20Y.A0B(r8)))));
                        r14 = this.A04;
                        if (r14 != null) {
                            r8 = 5H5.A01(r14, r8);
                        }
                    }
                    arrayListA0z = 001.A0z();
                    MigColorScheme migColorScheme = this.A09;
                    if (this.A0V || c2518LdT.A0B || ((statusActivityElementModel2 != null && statusActivityElementModel2.A04 == null && !statusActivityElementModel2.A0A && statusElementType == null && ((str2 = statusActivityElementModel2.A07) == null || QJX.A19(str2))) || (c2518LdT.A0G && z7 && statusActivityElementModel.A04 != null))) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    boolean z8 = c2518LdT.A0F;
                    boolean z9 = statusElementType == null;
                    if ((statusActivityElementModel instanceof StatusElementModel.StatusMusicElementModel) || !((StatusElementModel.StatusMusicElementModel) statusActivityElementModel).A0K || (function1 = this.A0N) == null) {
                        c1664L9fA03 = null;
                    } else {
                        c1664L9fA03 = C1664L9f.A03(function1, this, 36);
                    }
                    EnumC4146MDp enumC4146MDp = c2483LcrA03.A01;
                    float f4 = c2483LcrA03.A00;
                    1PX r1 = z ? r46 : null;
                    r26 = null;
                    if (z6) {
                        r26 = r35;
                    }
                    C6559NMh c6559NMhA02 = C6559NMh.A02(this, 61);
                    C6559NMh c6559NMhA03 = C6559NMh.A02(r25, 62);
                    C6587NNk c6587NNk = new C6587NNk(2, drawableA07, r52, this, statusElementType, c6524NKy, c6571NMtA02, c6524NKy2, z3);
                    18m.A1A(fbUserSession, migColorScheme, c2484Lcs);
                    csz.A0l(enumC4146MDp);
                    C3488Lts c3488Lts = new C3488Lts();
                    c3488Lts.A03 = fbUserSession;
                    c3488Lts.A06 = migColorScheme;
                    c3488Lts.A07 = c2484Lcs;
                    c3488Lts.A0I = z4;
                    c3488Lts.A0J = z8;
                    c3488Lts.A0B = c6559NMhA02;
                    c3488Lts.A0C = c1664L9fA03;
                    c3488Lts.A0D = c6559NMhA03;
                    c3488Lts.A08 = enumC4146MDp;
                    c3488Lts.A00 = f4;
                    c3488Lts.A05 = r1;
                    c3488Lts.A04 = r26;
                    c3488Lts.A0G = z3;
                    c3488Lts.A0H = z2;
                    c3488Lts.A0A = str;
                    c3488Lts.A09 = numValueOf;
                    c3488Lts.A0F = z9;
                    c3488Lts.A02 = fA02;
                    c3488Lts.A01 = fA03;
                    c3488Lts.A0E = c6587NNk;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3488Lts);
                    if (statusElementType != null) {
                        arrayListA0z.add(new FDSText(1js.A2C, (L78) AbstractC1610L7d.A07(L78.A00, 1S9.A05(8.0f)), 5Hc.A08, null, new C2496Ld7(null, null, 2Qs.A02, null, null, null, 0, 516095, 0L, false, false), 2ZT.A0I(r52, statusElementType == StatusElementType.MUSIC ? 2132038422 : 2132038427)));
                    }
                    return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, r17, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                str = null;
                if (z2) {
                    numValueOf = Integer.valueOf(Fv5.A01(1js.A0l, r52.A0D));
                } else {
                    numValueOf = null;
                }
                if (this.A0S) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                C6524NKy c6524NKy3 = new C6524NKy(11, r15, this, z6);
                r52.A09(2068828133, 0);
                0V3 r18 = (0V3) 2Gp.A00(r52, new C1664L9f(r52, this, 38), new Object[0]);
                r52.A07();
                C6571NMt c6571NMtA03 = C6571NMt.A02(r15, r18, this, 57);
                C6524NKy c6524NKy4 = new C6524NKy(10, r15, this, z6);
                float fA01 = Fv8.A00(r52);
                int i3 = (int) (40.0f * fA01);
                float f5 = fA01 * 8.0f;
                r52.A09(2068828134, 0);
                Drawable drawableA08 = Fv6.A07(r52, new NMG(statusElementType, r52, f5, 6), new Object[]{statusElementType, Integer.valueOf(i3)});
                2JS r19 = c2483LcrA03.A02;
                1Rt r39 = 2QL.A0U(1Rt.A02, c2483LcrA03.A03);
                Float f6 = c2483LcrA03.A05;
                Float f7 = c2483LcrA03.A04;
                r10 = 2QL.A0W(r39, (Float) null, f6, (Float) null, f7, (Float) null, (Float) null, (Float) null);
                19I.A0H(r15);
                fbUserSession = this.A02;
                if (18k.A1Y(18k.A0X(fbUserSession, 0), 72342522171895149L)) {
                    r10 = 2H1.A02(r10);
                }
                iIntValue = c2483LcrA03.A06.intValue();
                if (iIntValue == 0) {
                    r8 = 2H1.A0L(2QL.A0W(r10, (Float) null, (Float) null, (Float) null, (Float) null, Float.valueOf(50.0f), (Float) null, (Float) null), Fv7.A0w(this.A00));
                } else {
                    if (iIntValue != 1) {
                        throw 18k.A1A();
                    }
                    r8 = 2H1.A0N(2QL.A0V(r10, (Float) null, Float.valueOf(50.0f)), Fv7.A0w(this.A00));
                }
                r12 = this.A06;
                r11 = this.A07;
                r13 = this.A05;
                r9 = this.A03;
                if (r12 != null) {
                    r8 = 5H5.A00(r9, Fv4.A0N(r13, 5H5.A06(r11, 5H5.A05(r12, 20Y.A0B(r8)))));
                    r14 = this.A04;
                    if (r14 != null) {
                        r8 = 5H5.A01(r14, r8);
                    }
                }
                arrayListA0z = 001.A0z();
                MigColorScheme migColorScheme2 = this.A09;
                if (this.A0V) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                boolean z10 = c2518LdT.A0F;
                if (statusElementType == null) {
                }
                if (statusActivityElementModel instanceof StatusElementModel.StatusMusicElementModel) {
                    c1664L9fA03 = null;
                } else {
                    c1664L9fA03 = null;
                }
                EnumC4146MDp enumC4146MDp2 = c2483LcrA03.A01;
                float f8 = c2483LcrA03.A00;
                if (z) {
                }
                r26 = null;
                if (z6) {
                    r26 = r35;
                }
                C6559NMh c6559NMhA04 = C6559NMh.A02(this, 61);
                C6559NMh c6559NMhA05 = C6559NMh.A02(r25, 62);
                C6587NNk c6587NNk2 = new C6587NNk(2, drawableA08, r52, this, statusElementType, c6524NKy3, c6571NMtA03, c6524NKy4, z3);
                18m.A1A(fbUserSession, migColorScheme2, c2484Lcs);
                csz.A0l(enumC4146MDp2);
                C3488Lts c3488Lts2 = new C3488Lts();
                c3488Lts2.A03 = fbUserSession;
                c3488Lts2.A06 = migColorScheme2;
                c3488Lts2.A07 = c2484Lcs;
                c3488Lts2.A0I = z4;
                c3488Lts2.A0J = z10;
                c3488Lts2.A0B = c6559NMhA04;
                c3488Lts2.A0C = c1664L9fA03;
                c3488Lts2.A0D = c6559NMhA05;
                c3488Lts2.A08 = enumC4146MDp2;
                c3488Lts2.A00 = f8;
                c3488Lts2.A05 = r1;
                c3488Lts2.A04 = r26;
                c3488Lts2.A0G = z3;
                c3488Lts2.A0H = z2;
                c3488Lts2.A0A = str;
                c3488Lts2.A09 = numValueOf;
                c3488Lts2.A0F = z9;
                c3488Lts2.A02 = fA02;
                c3488Lts2.A01 = fA03;
                c3488Lts2.A0E = c6587NNk2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3488Lts2);
                if (statusElementType != null) {
                    arrayListA0z.add(new FDSText(1js.A2C, (L78) AbstractC1610L7d.A07(L78.A00, 1S9.A05(8.0f)), 5Hc.A08, null, new C2496Ld7(null, null, 2Qs.A02, null, null, null, 0, 516095, 0L, false, false), 2ZT.A0I(r52, statusElementType == StatusElementType.MUSIC ? 2132038422 : 2132038427)));
                }
                return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, r19, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            statusElementType = null;
            z2 = false;
            if (statusActivityElementModel2 != null) {
                if (!statusActivityElementModel2.A0A) {
                }
                str = statusActivityElementModel2.A06;
            } else {
                str = null;
            }
            if (z2) {
                numValueOf = Integer.valueOf(Fv5.A01(1js.A0l, r52.A0D));
            } else {
                numValueOf = null;
            }
            if (this.A0S) {
                z3 = true;
            } else {
                z3 = true;
            }
            C6524NKy c6524NKy5 = new C6524NKy(11, r15, this, z6);
            r52.A09(2068828133, 0);
            0V3 r110 = (0V3) 2Gp.A00(r52, new C1664L9f(r52, this, 38), new Object[0]);
            r52.A07();
            C6571NMt c6571NMtA04 = C6571NMt.A02(r15, r110, this, 57);
            C6524NKy c6524NKy6 = new C6524NKy(10, r15, this, z6);
            float fA04 = Fv8.A00(r52);
            int i4 = (int) (40.0f * fA04);
            float f9 = fA04 * 8.0f;
            r52.A09(2068828134, 0);
            Drawable drawableA09 = Fv6.A07(r52, new NMG(statusElementType, r52, f9, 6), new Object[]{statusElementType, Integer.valueOf(i4)});
            2JS r111 = c2483LcrA03.A02;
            1Rt r310 = 2QL.A0U(1Rt.A02, c2483LcrA03.A03);
            Float f10 = c2483LcrA03.A05;
            Float f11 = c2483LcrA03.A04;
            r10 = 2QL.A0W(r310, (Float) null, f10, (Float) null, f11, (Float) null, (Float) null, (Float) null);
            19I.A0H(r15);
            fbUserSession = this.A02;
            if (18k.A1Y(18k.A0X(fbUserSession, 0), 72342522171895149L)) {
                r10 = 2H1.A02(r10);
            }
            iIntValue = c2483LcrA03.A06.intValue();
            if (iIntValue == 0) {
                r8 = 2H1.A0L(2QL.A0W(r10, (Float) null, (Float) null, (Float) null, (Float) null, Float.valueOf(50.0f), (Float) null, (Float) null), Fv7.A0w(this.A00));
            } else {
                if (iIntValue != 1) {
                    throw 18k.A1A();
                }
                r8 = 2H1.A0N(2QL.A0V(r10, (Float) null, Float.valueOf(50.0f)), Fv7.A0w(this.A00));
            }
            r12 = this.A06;
            r11 = this.A07;
            r13 = this.A05;
            r9 = this.A03;
            if (r12 != null) {
                r8 = 5H5.A00(r9, Fv4.A0N(r13, 5H5.A06(r11, 5H5.A05(r12, 20Y.A0B(r8)))));
                r14 = this.A04;
                if (r14 != null) {
                    r8 = 5H5.A01(r14, r8);
                }
            }
            arrayListA0z = 001.A0z();
            MigColorScheme migColorScheme3 = this.A09;
            if (this.A0V) {
                z4 = false;
            } else {
                z4 = false;
            }
            boolean z11 = c2518LdT.A0F;
            if (statusElementType == null) {
            }
            if (statusActivityElementModel instanceof StatusElementModel.StatusMusicElementModel) {
                c1664L9fA03 = null;
            } else {
                c1664L9fA03 = null;
            }
            EnumC4146MDp enumC4146MDp3 = c2483LcrA03.A01;
            float f12 = c2483LcrA03.A00;
            if (z) {
            }
            r26 = null;
            if (z6) {
                r26 = r35;
            }
            C6559NMh c6559NMhA06 = C6559NMh.A02(this, 61);
            C6559NMh c6559NMhA07 = C6559NMh.A02(r25, 62);
            C6587NNk c6587NNk3 = new C6587NNk(2, drawableA09, r52, this, statusElementType, c6524NKy5, c6571NMtA04, c6524NKy6, z3);
            18m.A1A(fbUserSession, migColorScheme3, c2484Lcs);
            csz.A0l(enumC4146MDp3);
            C3488Lts c3488Lts3 = new C3488Lts();
            c3488Lts3.A03 = fbUserSession;
            c3488Lts3.A06 = migColorScheme3;
            c3488Lts3.A07 = c2484Lcs;
            c3488Lts3.A0I = z4;
            c3488Lts3.A0J = z11;
            c3488Lts3.A0B = c6559NMhA06;
            c3488Lts3.A0C = c1664L9fA03;
            c3488Lts3.A0D = c6559NMhA07;
            c3488Lts3.A08 = enumC4146MDp3;
            c3488Lts3.A00 = f12;
            c3488Lts3.A05 = r1;
            c3488Lts3.A04 = r26;
            c3488Lts3.A0G = z3;
            c3488Lts3.A0H = z2;
            c3488Lts3.A0A = str;
            c3488Lts3.A09 = numValueOf;
            c3488Lts3.A0F = z9;
            c3488Lts3.A02 = fA02;
            c3488Lts3.A01 = fA03;
            c3488Lts3.A0E = c6587NNk3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3488Lts3);
            if (statusElementType != null) {
                arrayListA0z.add(new FDSText(1js.A2C, (L78) AbstractC1610L7d.A07(L78.A00, 1S9.A05(8.0f)), 5Hc.A08, null, new C2496Ld7(null, null, 2Qs.A02, null, null, null, 0, 516095, 0L, false, false), 2ZT.A0I(r52, statusElementType == StatusElementType.MUSIC ? 2132038422 : 2132038427)));
            }
            return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, r111, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r52.A07();
            throw th;
        }
    }
}
