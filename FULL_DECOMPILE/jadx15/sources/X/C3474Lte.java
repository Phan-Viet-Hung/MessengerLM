package X;

import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.widget.TextView;
import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lte, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3474Lte extends 1NX {
    public TextView.OnEditorActionListener A00;
    public 1Rt A01;
    public L9P A02;
    public T1F A03;
    public InterfaceC7001NbU A04;
    public MC3 A05;
    public CharSequence A06;
    public CharSequence A07;
    public CharSequence A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public boolean A0D;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029  */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:8:0x000a  */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
    
        if (r2 != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0057, code lost:
    
        if (r18 != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final X.2IP A03(X.1Rt r14, X.NT1 r15, X.C6047Mzv r16, java.lang.Integer r17, boolean r18, boolean r19, boolean r20) throws X.0Up {
        /*
            r13 = this;
            r4 = 0
            if (r15 == 0) goto L5f
            r2 = r19 ^ 1
            if (r19 != 0) goto La
            r1 = 1
            if (r20 == 0) goto Lb
        La:
            r1 = 0
        Lb:
            java.lang.Integer r0 = r15.DXL()
            int r0 = r0.intValue()
            switch(r0) {
                case 0: goto L19;
                case 1: goto L55;
                case 2: goto L52;
                case 3: goto L4f;
                case 4: goto L4c;
                case 5: goto L17;
                default: goto L16;
            }
        L16:
            r2 = r1
        L17:
            if (r2 == 0) goto L5f
        L19:
            r0 = r16
            java.lang.Object r2 = r15.DYe(r0)
            int r1 = r17.intValue()
            r0 = 0
            if (r1 == r0) goto L49
            r0 = 1
            if (r1 == r0) goto L46
            r0 = 2
            if (r1 != r0) goto L5a
            X.2JR r8 = X.2JR.A05
        L2e:
            java.lang.Float r0 = X.ANR.A0i()
            X.1Rt r3 = X.2QL.A0Q(r14, r4, r4, r0, r4)
            java.util.ArrayList r11 = X.18l.A0w(r2)
            r12 = 0
            X.2IP r2 = new X.2IP
            r5 = r4
            r6 = r4
            r7 = r4
            r9 = r4
            r10 = r4
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r2
        L46:
            X.2JR r8 = X.2JR.A03
            goto L2e
        L49:
            X.2JR r8 = X.2JR.A06
            goto L2e
        L4c:
            if (r1 != 0) goto L19
            goto L57
        L4f:
            if (r19 == 0) goto L19
            goto L57
        L52:
            if (r1 == 0) goto L5f
            goto L57
        L55:
            if (r19 != 0) goto L5f
        L57:
            if (r18 == 0) goto L5f
            goto L19
        L5a:
            X.0Up r0 = X.18k.A1A()
            throw r0
        L5f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C3474Lte.A03(X.1Rt, X.NT1, X.Mzv, java.lang.Integer, boolean, boolean, boolean):X.2IP");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:101:0x034d  */
    /* JADX WARN: Code duplicated, block: B:113:0x036b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x036d  */
    /* JADX WARN: Code duplicated, block: B:118:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:121:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:131:0x0497  */
    /* JADX WARN: Code duplicated, block: B:132:0x049b  */
    /* JADX WARN: Code duplicated, block: B:136:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x0244  */
    /* JADX WARN: Code duplicated, block: B:68:0x0263  */
    /* JADX WARN: Code duplicated, block: B:71:0x0270  */
    /* JADX WARN: Code duplicated, block: B:74:0x027a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0281  */
    /* JADX WARN: Code duplicated, block: B:78:0x0286  */
    /* JADX WARN: Code duplicated, block: B:80:0x028a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0293  */
    /* JADX WARN: Code duplicated, block: B:82:0x0296  */
    /* JADX WARN: Code duplicated, block: B:83:0x0299  */
    /* JADX WARN: Code duplicated, block: B:84:0x029c  */
    /* JADX WARN: Code duplicated, block: B:85:0x029f  */
    /* JADX WARN: Code duplicated, block: B:86:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:87:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:88:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:89:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:90:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:91:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:92:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:93:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:98:0x0315  */
    public 1Jx render(2Gk r70) throws 0Up {
        Float fValueOf;
        boolean z;
        1Rt r17;
        CharSequence charSequence;
        Float fValueOf2;
        MC3 mc3;
        L9M l9m;
        1Rt r3;
        ArrayList arrayListA0z;
        20X r12;
        2IP r0;
        Integer num;
        2JR r45;
        ArrayList arrayListA0z2;
        InterfaceC7000NbT interfaceC7000NbT;
        CharSequence charSequence2;
        InterfaceC7000NbT interfaceC7000NbT2;
        CharSequence charSequence3;
        2IP r1;
        Object c3487Ltr;
        int iIntValue;
        DisplayMetrics displayMetricsA0D = 7Bs.A0D(Fv3.A0N(r70).A0B);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r70);
        r70.A09(-402216564, 0);
        try {
            L7G l7gA03 = L7G.A03(this, 134);
            Object[] objArr = 1OA.A00;
            2Vu r25 = ANR.A0U(r70, l7gA03, objArr);
            r70.A09(-402216563, 0);
            L9P l9p = this.A02;
            C6047Mzv c6047Mzv = (C6047Mzv) C1664L9f.A01(r70, r25, this, new Object[]{l9p, r25.getValue()}, 120);
            r70.A07();
            r70.A09(-402216562, 0);
            MQK mqk = (MQK) AbstractC5253Mkf.A02(r70, this.A04);
            r70.A07();
            InterfaceC7000NbT interfaceC7000NbT3 = mqk.A0M;
            InterfaceC7000NbT interfaceC7000NbT4 = mqk.A0K;
            r70.A09(-402216561, 0);
            0V3 r6 = (0V3) 2Gp.A00(r70, C6571NMt.A02(ns1A00, interfaceC7000NbT3, r70, 80), new Object[]{interfaceC7000NbT3, ns1A00});
            r70.A07();
            r70.A09(-402216560, 0);
            0V3 r4 = (0V3) 2Gp.A00(r70, C6571NMt.A02(ns1A00, interfaceC7000NbT4, r70, 78), new Object[]{interfaceC7000NbT4, ns1A00});
            r70.A07();
            boolean z2 = this.A0D;
            C4426MPb c4426MPb = (C4426MPb) (z2 ? r6.getValue() : r4.getValue());
            2RC r5 = c4426MPb.A04;
            if (r5 instanceof 2RC) {
                fValueOf = Float.valueOf(r5.A00);
            } else {
                if (!(r5 instanceof C1662L9d)) {
                    throw 18k.A1A();
                }
                fValueOf = null;
            }
            L9N l9n = null;
            Integer numValueOf = fValueOf != null ? Integer.valueOf(Fv5.A02(r70, fValueOf.floatValue())) : null;
            int i = mqk.A09;
            C4773MbQ c4773MbQ = mqk.A0P;
            r70.A09(-402216559, 0);
            Drawable drawableA06 = Fv6.A06(r70, new NMO(r70, c4773MbQ, this, i, 9), new Object[]{Integer.valueOf(i), c4773MbQ});
            int i2 = mqk.A0J;
            C4773MbQ c4773MbQ2 = mqk.A0Q;
            r70.A09(-402216558, 0);
            Drawable drawableA07 = Fv6.A06(r70, new NMO(r70, c4773MbQ2, this, i2, 10), new Object[]{Integer.valueOf(i2), c4773MbQ2});
            int i3 = mqk.A02;
            C4773MbQ c4773MbQ3 = mqk.A0O;
            r70.A09(-402216557, 0);
            0V3 r11 = (0V3) 2Gp.A00(r70, new NMO(r70, c4773MbQ3, this, i3, 8), new Object[]{Integer.valueOf(i3), c4773MbQ3});
            r70.A07();
            Integer num2 = mqk.A0W;
            Rect rect = new Rect(0, 0, 0, 0);
            csz.A0p(displayMetricsA0D);
            float fFzs = c4426MPb.A01 / (r70.Fzs(2J6.A0b(c4426MPb.A00)) / displayMetricsA0D.scaledDensity);
            r70.A09(-402216556, 0);
            2Vu r58 = C6567NMp.A04(r70, objArr, 16);
            r70.A09(-402216555, 0);
            2Vu r21 = Fv5.A0I(r70, C1664L9f.A03(mqk, this, 118), objArr);
            r70.A09(416188483, 0);
            2Vu r20 = ANR.A0U(r70, C1664L9f.A03(mqk, this, 119), objArr);
            r70.A09(416188484, 0);
            1PX r19 = Fv7.A0Q(r70, AbstractC1602L6v.A01(4HX.A1X(r20) ? 1 : 0));
            r70.A09(416188485, 0);
            1PX r18 = Fv7.A0Q(r70, Dhh.A01(4HX.A1X(r20) ? 1 : 0));
            int iIntValue2 = num2.intValue();
            if (iIntValue2 == 0) {
                z = true;
            } else {
                if (iIntValue2 != 1) {
                    throw 18k.A1A();
                }
                z = false;
            }
            r70.A09(416188486, 0);
            Function0 function0A11 = Fv3.A11(r70, new NLK(8, r58, r19, r18, this, z));
            r70.A09(416188487, 0);
            Function0 function0A12 = Fv3.A11(r70, new NMT(8, r18, r58, r19, this, r20, z));
            r70.A09(416188488, 0);
            Function0 function0A13 = Fv3.A11(r70, L7M.A00(r21, this, mqk, r20, 33));
            if (z2) {
                if (4HX.A1X(r58)) {
                }
                r17 = 20Y.A02(drawableA07, AbstractC1601L6u.A0T(2H1.A0w(this.A01, Fv7.A0x(mqk.A0H), Fv7.A0x(mqk.A0I), Fv7.A0x(mqk.A04), Fv7.A0x(mqk.A00)), mqk.A0F));
                if (iIntValue2 != 0) {
                    charSequence = this.A08;
                } else {
                    charSequence = null;
                }
                int i4 = mqk.A0A;
                boolean zA0q = 002.A0q(i4, 1);
                CharSequence charSequence4 = this.A07;
                L9L l9l = new L9L(c4426MPb.A00);
                int i5 = c4426MPb.A02;
                int i6 = mqk.A01;
                Typeface typeface = c4426MPb.A03;
                Float fValueOf3 = numValueOf != null ? Float.valueOf(numValueOf.intValue()) : null;
                if (r5 instanceof 2RC) {
                    fValueOf2 = null;
                } else {
                    if (r5 instanceof C1662L9d) {
                        throw 18k.A1A();
                    }
                    fValueOf2 = Float.valueOf(((C1662L9d) r5).A00);
                }
                mc3 = (MC3) r25.getValue();
                if (mc3 != null) {
                    switch (mc3.ordinal()) {
                        case 0:
                            l9n = L9N.TEXT;
                            break;
                        case TonePalette.NEUTRAL /* 1 */:
                            l9n = L9N.NUMBER;
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            l9n = L9N.EMAIL;
                            break;
                        case 3:
                            l9n = L9N.PHONE;
                            break;
                        case 4:
                            l9n = L9N.PASSWORD;
                            break;
                        case 5:
                            l9n = L9N.PASSCODE;
                            break;
                        case 6:
                            l9n = L9N.AMOUNT;
                            break;
                        case 7:
                            l9n = L9N.DATE;
                            break;
                        case 8:
                            l9n = L9N.CAP_WORDS;
                            break;
                        case 9:
                            l9n = L9N.CAP_SENTENCES;
                            break;
                        case 10:
                            l9n = L9N.CAP_LETTERS;
                            break;
                        case 11:
                            l9n = L9N.TEXT_NO_SUGGESTIONS;
                            break;
                        default:
                            throw 18k.A1A();
                    }
                }
                l9m = new L9M(rect, typeface, this.A00, T1E.A02, this.A03, l9n, null, l9l, charSequence4, charSequence, Float.valueOf(fFzs), fValueOf3, fValueOf2, Integer.valueOf(i5), null, mqk.A0V, mqk.A0U, null, null, Integer.valueOf(i6), Integer.valueOf(i4), null, null, null, function0A11, function0A12, function0A13, null, zA0q, z2, false, !zA0q);
                r70.A09(416188489, 0);
                r3 = (1Rt) L7G.A01(r70, this, new Object[]{this.A06}, 135);
                r70.A07();
                if (this.A09 != null) {
                    r17 = r17.A00(C1612L7f.A00(1Rt.A02, this, 54));
                }
                arrayListA0z = 001.A0z();
                boolean zA1X = 4HX.A1X(r58);
                boolean zA1X2 = 4HX.A1X(r20);
                boolean zA1X3 = 4HX.A1X(r21);
                NT1 nt1 = mqk.A0S;
                Integer num3 = mqk.A0X;
                r12 = 1Rt.A02;
                r0 = A03(2H1.A0M(r12, Fv7.A0x(mqk.A0G)), nt1, c6047Mzv, num3, zA1X, zA1X2, zA1X3);
                if (r0 != null) {
                    arrayListA0z.add(r0);
                }
                num = mqk.A0Y;
                if (num != null || (iIntValue = num.intValue()) == -1) {
                    r45 = null;
                } else if (iIntValue == 0) {
                    r45 = 2JR.A06;
                } else if (iIntValue == 1) {
                    r45 = 2JR.A03;
                } else {
                    if (iIntValue != 2) {
                        throw 18k.A1A();
                    }
                    r45 = 2JR.A05;
                }
                arrayListA0z2 = 001.A0z();
                if (iIntValue2 != 0) {
                    interfaceC7000NbT = mqk.A0N;
                    charSequence2 = this.A08;
                    if (charSequence2 != null && interfaceC7000NbT != null) {
                        arrayListA0z2.add(new C3487Ltr(null, null, null, 5H5.A00(r19, Fv6.A0M(r12, Fv3.A04(mqk.A0B))), 1QN.A07, null, 1RT.A03, interfaceC7000NbT, new M3b(Fv3.A04(mqk.A0D), Fv3.A04(mqk.A0C)), charSequence2, null, null, null, mqk.A0E, 0, 0, false, false));
                    }
                    arrayListA0z2.add(new C3679Lwz(r3, l9p, l9m));
                    interfaceC7000NbT2 = mqk.A0L;
                    charSequence3 = this.A08;
                    if (charSequence3 != null && interfaceC7000NbT2 != null) {
                        c3487Ltr = new C3487Ltr(null, null, null, 5H5.A00(r18, 2QL.A0J(2QL.A06(r12), Fv8.A0o(), Fv7.A0x(mqk.A08))), 1QN.A07, null, 1RT.A03, interfaceC7000NbT2, new M3b(Fv3.A04(mqk.A06), Fv3.A04(mqk.A05)), charSequence3, null, null, null, mqk.A07, 0, 0, false, false);
                    }
                    2IP r7 = new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r45, (5tT) null, (String) null, arrayListA0z2, false);
                    AjZ.A00(r7, "ti_col");
                    arrayListA0z.add(r7);
                    r1 = A03(2H1.A0I(r12, Fv7.A0x(mqk.A03)), mqk.A0R, c6047Mzv, mqk.A0T, 4HX.A1X(r58), 4HX.A1X(r20), 4HX.A1X(r21));
                    if (r1 != null) {
                        arrayListA0z.add(r1);
                    }
                    return new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (iIntValue2 == 1) {
                    throw 18k.A1A();
                }
                c3487Ltr = new C3679Lwz(r3, l9p, l9m);
                arrayListA0z2.add(c3487Ltr);
                2IP r8 = new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r45, (5tT) null, (String) null, arrayListA0z2, false);
                AjZ.A00(r8, "ti_col");
                arrayListA0z.add(r8);
                r1 = A03(2H1.A0I(r12, Fv7.A0x(mqk.A03)), mqk.A0R, c6047Mzv, mqk.A0T, 4HX.A1X(r58), 4HX.A1X(r20), 4HX.A1X(r21));
                if (r1 != null) {
                    arrayListA0z.add(r1);
                }
                return new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            drawableA06 = (Drawable) r11.getValue();
            drawableA07 = drawableA06;
            r17 = 20Y.A02(drawableA07, AbstractC1601L6u.A0T(2H1.A0w(this.A01, Fv7.A0x(mqk.A0H), Fv7.A0x(mqk.A0I), Fv7.A0x(mqk.A04), Fv7.A0x(mqk.A00)), mqk.A0F));
            if (iIntValue2 != 0) {
                charSequence = this.A08;
            } else {
                charSequence = null;
            }
            int i7 = mqk.A0A;
            boolean zA0q2 = 002.A0q(i7, 1);
            CharSequence charSequence5 = this.A07;
            L9L l9l2 = new L9L(c4426MPb.A00);
            int i8 = c4426MPb.A02;
            int i9 = mqk.A01;
            Typeface typeface2 = c4426MPb.A03;
            if (numValueOf != null) {
            }
            if (r5 instanceof 2RC) {
                fValueOf2 = null;
            } else {
                if (r5 instanceof C1662L9d) {
                    throw 18k.A1A();
                }
                fValueOf2 = Float.valueOf(((C1662L9d) r5).A00);
            }
            mc3 = (MC3) r25.getValue();
            if (mc3 != null) {
                switch (mc3.ordinal()) {
                    case 0:
                        l9n = L9N.TEXT;
                        break;
                    case TonePalette.NEUTRAL /* 1 */:
                        l9n = L9N.NUMBER;
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        l9n = L9N.EMAIL;
                        break;
                    case 3:
                        l9n = L9N.PHONE;
                        break;
                    case 4:
                        l9n = L9N.PASSWORD;
                        break;
                    case 5:
                        l9n = L9N.PASSCODE;
                        break;
                    case 6:
                        l9n = L9N.AMOUNT;
                        break;
                    case 7:
                        l9n = L9N.DATE;
                        break;
                    case 8:
                        l9n = L9N.CAP_WORDS;
                        break;
                    case 9:
                        l9n = L9N.CAP_SENTENCES;
                        break;
                    case 10:
                        l9n = L9N.CAP_LETTERS;
                        break;
                    case 11:
                        l9n = L9N.TEXT_NO_SUGGESTIONS;
                        break;
                    default:
                        throw 18k.A1A();
                }
            }
            l9m = new L9M(rect, typeface2, this.A00, T1E.A02, this.A03, l9n, null, l9l2, charSequence5, charSequence, Float.valueOf(fFzs), fValueOf3, fValueOf2, Integer.valueOf(i8), null, mqk.A0V, mqk.A0U, null, null, Integer.valueOf(i9), Integer.valueOf(i7), null, null, null, function0A11, function0A12, function0A13, null, zA0q2, z2, false, !zA0q2);
            r70.A09(416188489, 0);
            r3 = (1Rt) L7G.A01(r70, this, new Object[]{this.A06}, 135);
            r70.A07();
            if (this.A09 != null) {
                r17 = r17.A00(C1612L7f.A00(1Rt.A02, this, 54));
            }
            arrayListA0z = 001.A0z();
            boolean zA1X4 = 4HX.A1X(r58);
            boolean zA1X5 = 4HX.A1X(r20);
            boolean zA1X6 = 4HX.A1X(r21);
            NT1 nt2 = mqk.A0S;
            Integer num4 = mqk.A0X;
            r12 = 1Rt.A02;
            r0 = A03(2H1.A0M(r12, Fv7.A0x(mqk.A0G)), nt2, c6047Mzv, num4, zA1X4, zA1X5, zA1X6);
            if (r0 != null) {
                arrayListA0z.add(r0);
            }
            num = mqk.A0Y;
            if (num != null) {
                r45 = null;
            } else {
                r45 = null;
            }
            arrayListA0z2 = 001.A0z();
            if (iIntValue2 != 0) {
                interfaceC7000NbT = mqk.A0N;
                charSequence2 = this.A08;
                if (charSequence2 != null) {
                    arrayListA0z2.add(new C3487Ltr(null, null, null, 5H5.A00(r19, Fv6.A0M(r12, Fv3.A04(mqk.A0B))), 1QN.A07, null, 1RT.A03, interfaceC7000NbT, new M3b(Fv3.A04(mqk.A0D), Fv3.A04(mqk.A0C)), charSequence2, null, null, null, mqk.A0E, 0, 0, false, false));
                }
                arrayListA0z2.add(new C3679Lwz(r3, l9p, l9m));
                interfaceC7000NbT2 = mqk.A0L;
                charSequence3 = this.A08;
                if (charSequence3 != null) {
                    c3487Ltr = new C3487Ltr(null, null, null, 5H5.A00(r18, 2QL.A0J(2QL.A06(r12), Fv8.A0o(), Fv7.A0x(mqk.A08))), 1QN.A07, null, 1RT.A03, interfaceC7000NbT2, new M3b(Fv3.A04(mqk.A06), Fv3.A04(mqk.A05)), charSequence3, null, null, null, mqk.A07, 0, 0, false, false);
                }
                2IP r9 = new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r45, (5tT) null, (String) null, arrayListA0z2, false);
                AjZ.A00(r9, "ti_col");
                arrayListA0z.add(r9);
                r1 = A03(2H1.A0I(r12, Fv7.A0x(mqk.A03)), mqk.A0R, c6047Mzv, mqk.A0T, 4HX.A1X(r58), 4HX.A1X(r20), 4HX.A1X(r21));
                if (r1 != null) {
                    arrayListA0z.add(r1);
                }
                return new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (iIntValue2 == 1) {
                throw 18k.A1A();
            }
            c3487Ltr = new C3679Lwz(r3, l9p, l9m);
            arrayListA0z2.add(c3487Ltr);
            2IP r10 = new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r45, (5tT) null, (String) null, arrayListA0z2, false);
            AjZ.A00(r10, "ti_col");
            arrayListA0z.add(r10);
            r1 = A03(2H1.A0I(r12, Fv7.A0x(mqk.A03)), mqk.A0R, c6047Mzv, mqk.A0T, 4HX.A1X(r58), 4HX.A1X(r20), 4HX.A1X(r21));
            if (r1 != null) {
                arrayListA0z.add(r1);
            }
            return new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r70.A07();
            throw th;
        }
    }
}
