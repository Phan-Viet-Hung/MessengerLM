package X;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LwH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3635LwH extends 1NX {
    public static final long A09;
    public static final long A0A;
    public static final long A0B;
    public static final long A0C;
    public static final long A0D;
    public static final float[] A0E;
    public static final long A0F;
    public static final long A0G;
    public static final long A0H;
    public static final long A0I;
    public static final long A0J;
    public InterfaceC6707NSb A00;
    public C4713MaP A01;
    public MGZ A02;
    public String A03;
    public String A04;
    public String A05;
    public Fuk A06;
    public C5309Mm7 A07;
    public boolean A08;

    static {
        long jA0G = 2J6.A0G();
        A09 = jA0G;
        A0J = 2J6.A0K();
        A0B = jA0G;
        A0F = 2J6.A0d(28);
        A0G = 2J6.A0d(22);
        A0A = 2J6.A0J();
        A0C = 2J6.A0F();
        A0D = 2J6.A09();
        A0E = new float[]{100.0f, 90.0f, 75.0f};
        A0I = 2J6.A0d(140);
        A0H = 2J6.A0I();
    }

    private final 1Jx A03(65P r37, MPB mpb, boolean z) {
        String str = mpb.A00;
        if (QJX.A19(str) && z) {
            1S9 r3 = 1S9.A06(A0I);
            1S9 r4 = 1S9.A06(A0H);
            float[] fArr = new float[8];
            int i = 0;
            do {
                fArr[i] = 4.0f;
                i++;
            } while (i < 8);
            return new C3522LuR(r3, r4, null, null, fArr);
        }
        boolean z2 = mpb.A03;
        2JS r30 = 2JS.A04;
        20X r10 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        MGV mgv = MGV.A1R;
        arrayListA0z.add(new C3489Ltt(null, null, r10, 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        if (z2) {
            long jA08 = AbstractC5346Mmq.A08(r37, MGW.A20);
            AbstractC1601L6u.A1R(2QL.A0Q(Fv6.A0V(Fv4.A0S(r10, jA08), 2J6.A06()), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), 7HS.A2P, AbstractC5346Mmq.A0N(r37, MGY.A3h, null), arrayListA0z);
        }
        return new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r30, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final 2IP A04(Fqo fqo, 65P r39) throws 0Up {
        7HS r3 = A07(this.A02);
        long jA08 = AbstractC5346Mmq.A08(r39, MGW.A1z);
        20X r2 = 1Rt.A02;
        1Rt r27 = Fv4.A0S(r2, jA08);
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A05, fqo, (1Jx) null, Fv4.A0S(r2, jA08), (MC9) null, (CharSequence) null, (Object) null, "SocialEntityProfile", (Function1) null, 0, true, false, true, false, false));
        if (r3 != null) {
            Integer numA0N = r3 == 7HS.A08 ? AbstractC5346Mmq.A0N(r39, MGY.A2b, null) : null;
            ShapeDrawable shapeDrawableA0B = Fv7.A0B();
            shapeDrawableA0B.getPaint().setColor(AbstractC5346Mmq.A06(r39, MGY.A3K, null));
            2JS r14 = 2JS.A04;
            2JR r15 = 2JR.A03;
            1Rt r10 = 2QL.A06(Fv8.A0U(AbstractC1602L6v.A0Z(shapeDrawableA0B, r2, A0F), ANS.A07()));
            ArrayList arrayListA0z2 = 001.A0z();
            AbstractC1601L6u.A1R(Fv4.A0S(r2, A0G), r3, numA0N, arrayListA0z2);
            arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, r14, r15, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:42:0x0128 A[PHI: r0
      0x0128: PHI (r0v20 java.lang.String) = (r0v19 java.lang.String), (r0v30 java.lang.String) binds: [B:39:0x0120, B:41:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
    private final 2IP A05(65P r88, MPB mpb, String str, List list) throws 0Up {
        EnumC4084MBe enumC4084MBe;
        String str2;
        1Jx c3368Lrw;
        ArrayList<MQE> arrayListA0z = 001.A0z();
        for (Object obj : list) {
            if (((MQE) obj).A04 != null) {
                arrayListA0z.add(obj);
            }
        }
        Context contextA05 = Fv3.A05(r88);
        C5309Mm7 c5309Mm7 = this.A07;
        switch (7Br.A07(this.A02, 0)) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                enumC4084MBe = EnumC4084MBe.FACEBOOK;
                break;
            case 3:
                enumC4084MBe = EnumC4084MBe.INSTAGRAM;
                break;
            case 4:
                enumC4084MBe = EnumC4084MBe.THREADS;
                break;
            case 5:
                enumC4084MBe = null;
                break;
            default:
                throw 18k.A1A();
        }
        20X r8 = 1Rt.A02;
        1Rt r77 = 2QL.A0Q(2H1.A0L(r8, Fv5.A0n()), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(new C3489Ltt(null, null, Fv6.A0O(Fv6.A0c(r8, Fv5.A0r(), 2J6.A0M()), A0B), 1QN.A07, null, 1RT.A03, MGY.A37, MGV.A1S, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        8ej r21 = AbstractC1603L6w.A0R(r88, Fv5.A0t(), A09);
        long jA07 = ANS.A07();
        6C6 r20 = 8et.A0U;
        1PS r3 = r88.BMg();
        04s r1 = r3.A03.A01;
        XTE xte = r1.A06;
        boolean z = r1.A0O;
        boolean z2 = r1.A0g;
        Integer num = 0Rv.A00;
        8ek r4 = Fv3.A0b(r3);
        for (MQE mqe : arrayListA0z) {
            EnumC4084MBe enumC4084MBe2 = enumC4084MBe;
            String str3 = mqe.A0A;
            Integer num2 = null;
            if (str3 != null) {
                int iHashCode = str3.hashCode();
                if (iHashCode != -1479469166) {
                    if (iHashCode != -619954295) {
                        if (iHashCode == 1279756998 && str3.equals("FACEBOOK")) {
                            enumC4084MBe2 = EnumC4084MBe.FACEBOOK;
                        }
                    } else if (str3.equals("THREADS")) {
                        enumC4084MBe2 = EnumC4084MBe.THREADS;
                    }
                } else if (str3.equals("INSTAGRAM")) {
                    enumC4084MBe2 = EnumC4084MBe.INSTAGRAM;
                }
            }
            String str4 = mqe.A05;
            if (str4 != null) {
                if (str4.equals("PORTRAIT")) {
                    num2 = 0Rv.A01;
                } else if (str4.equals("LANDSCAPE")) {
                    num2 = num;
                }
            }
            String str5 = mqe.A06;
            String str6 = mqe.A07;
            if (str6 == null) {
                str6 = "";
            }
            String str7 = mqe.A0C;
            if (str7 == null) {
                str7 = mqe.A04;
                str2 = str7 != null ? str7 : "";
            }
            String str8 = mqe.A09;
            String str9 = (str8 == null && (str8 = mpb.A01) == null) ? "" : str8;
            String str10 = mqe.A08;
            if (str10 == null) {
                str10 = mpb.A00;
            }
            N6L n6l = new N6L(null, enumC4084MBe2, null, num2, str5, str6, null, str2, str9, str10, mqe.A0B, null, null, null, null, null, null, null, null, null, QJa.A00, mqe.A01, mqe.A00, 0, 0, 0, mqe.A0D, mpb.A03, "REEL".equals(mqe.A03), false, false);
            String str11 = n6l.A0R ? "reel" : "post";
            NOT not = new NOT(contextA05, n6l, this, c5309Mm7, str11, 5);
            C6561NMj c6561NMj = new C6561NMj(c5309Mm7, n6l, this, str11, 14);
            if (n6l.A06 != null) {
                c3368Lrw = new C3609Lvq();
                c3368Lrw.A01 = n6l;
                c3368Lrw.A00 = null;
                c3368Lrw.A02 = "SocialEntityProfile";
                c3368Lrw.A04 = not;
                c3368Lrw.A03 = c6561NMj;
            } else {
                c3368Lrw = new C3368Lrw();
                c3368Lrw.A01 = n6l;
                c3368Lrw.A00 = null;
                c3368Lrw.A02 = "SocialEntityProfile";
                c3368Lrw.A04 = not;
                c3368Lrw.A03 = c6561NMj;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            8ek.A02(c3368Lrw, r4, mqe.A06);
        }
        arrayListA0z2.add(new 8er(r20, r21, (5yA) null, (9S6) null, (2Cj) null, r8, (2rI) null, (5pK) null, 9Pv.A07(r3, xte, AbstractC1600L6t.A08(r88.Ctt(), 1, jA07), z, z2), r4.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
        return new 2IP(r77, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
    }

    public static final 2IP A06(CharSequence charSequence, boolean z) {
        2JS r29 = z ? 2JS.A04 : 2JS.A07;
        20X r2 = 1Rt.A02;
        Float fA0i = ANR.A0i();
        1Rt r25 = 2QL.A0Q(r2, (1S9) null, (Float) null, fA0i, (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new C3489Ltt(null, null, 2QL.A0Q(r2, (1S9) null, (Float) null, fA0i, (Float) null), 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A1Q, GqK.A00, charSequence, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        return new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, r29, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final 7HS A07(MGZ mgz) throws 0Up {
        switch (4HW.A03(mgz)) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return 7HS.A04;
            case 3:
                return 7HS.A06;
            case 4:
                return 7HS.A08;
            case 5:
                return null;
            default:
                throw 18k.A1A();
        }
    }

    public static final C3522LuR A08(65P r9) {
        long jA08 = AbstractC5346Mmq.A08(r9, MGW.A1z);
        float fA01 = AbstractC1600L6t.A01(r9.Fzs(jA08));
        1S9 r5 = 1S9.A06(jA08);
        1S9 r6 = 1S9.A06(jA08);
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = fA01;
            i++;
        } while (i < 8);
        return new C3522LuR(r5, r6, null, null, fArr);
    }

    public static final C3489Ltt A09(String str) {
        MGV mgv = MGV.A0l;
        return new C3489Ltt(null, null, 1Rt.A02, 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:139:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:45:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x0135  */
    /* JADX WARN: Code duplicated, block: B:50:0x013d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0141  */
    /* JADX WARN: Code duplicated, block: B:55:0x0150  */
    /* JADX WARN: Code duplicated, block: B:74:0x0254  */
    public 1Jx render(2Gk r68) throws 0S4, 0Up {
        boolean z;
        2JS r44;
        long j;
        Drawable drawable;
        InterfaceC6733NTb interfaceC6733NTb;
        1Jx r28;
        2IP r0;
        int i;
        SpannableStringBuilder spannableStringBuilderA01;
        2IP r1;
        long jA0G;
        List list;
        String str;
        SpannableStringBuilder spannableStringBuilder;
        int i2;
        int i3;
        String str2;
        int iA0O;
        csz.A0q(r68, 0);
        r68.A09(-628400989, 0);
        try {
            C4835McR c4835McR = (C4835McR) 4a9.A01(r68, this.A06);
            r68.A07();
            r68.A09(-628400988, 0);
            long jA07 = AbstractC1604L6x.A07(r68, C6562NMk.A04(r68, 101), new Object[]{Unit.INSTANCE});
            String str3 = c4835McR.A04;
            String str4 = null;
            if (str3 == null || QJX.A19(str3)) {
                str3 = this.A03;
            }
            String str5 = c4835McR.A05;
            if (str5 == null || QJX.A19(str5)) {
                str5 = null;
            }
            String str6 = c4835McR.A06;
            if ((str6 != null && !QJX.A19(str6)) || ((str6 = this.A05) != null && !QJX.A19(str6))) {
                str4 = str6;
            }
            boolean z2 = c4835McR.A0A;
            if (!z2) {
                Boolean bool = c4835McR.A01;
                z = bool != null ? bool.booleanValue() : this.A08;
            }
            csz.A0q(str3, 0);
            MPB mpb = new MPB();
            mpb.A00 = str3;
            mpb.A02 = str5;
            mpb.A01 = str4;
            mpb.A03 = z;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r68.A09(-628400987, 0);
            Fqo fqoA0U = AbstractC1602L6v.A0U(r68, C6562NMk.A04(mpb, 102), new Object[]{mpb.A01});
            1Rt r4 = 1Rt.A02;
            1Rt r57 = 2H1.A0j(r4, 1S9.A06(A0J), 1S9.A06(jA07));
            1Rz r15 = Fv3.A0a();
            if (AbstractC5346Mmq.A0P(r68, MGU.A19)) {
                r44 = 2JS.A04;
                j = A0B;
                1Rt r32 = Fv6.A0M(Fv6.A0O(r4, j), 2J6.A0H());
                ArrayList arrayListA0z = 001.A0z();
                if (fqoA0U == null) {
                    if (z2) {
                        r1 = A08(r68);
                    } else {
                        jA0G = 2J6.A0G();
                        1Rt r22 = ANS.A0P(r4, jA0G);
                        ArrayList arrayListA0z2 = 001.A0z();
                        arrayListA0z2.add(A03(r68, mpb, z2));
                        drawable = null;
                        interfaceC6733NTb = null;
                        r28 = null;
                        arrayListA0z.add(new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                        list = c4835McR.A07;
                        if (!list.isEmpty()) {
                            1Rt r23 = Fv6.A0c(r4, Fv5.A0r(), jA0G);
                            ArrayList arrayListA0z3 = 001.A0z();
                            spannableStringBuilder = new SpannableStringBuilder();
                            i2 = 0;
                            for (Object obj : list) {
                                i3 = i2 + 1;
                                if (i2 < 0) {
                                    str2 = (String) obj;
                                    if (i2 > 0) {
                                        spannableStringBuilder.append((CharSequence) " · ");
                                    }
                                    iA0O = QJX.A0O(str2, ' ', 0);
                                    if (iA0O < 0) {
                                        iA0O = str2.length();
                                    }
                                    int length = spannableStringBuilder.length();
                                    spannableStringBuilder.append((CharSequence) str2);
                                    spannableStringBuilder.setSpan(AbstractC1600L6t.A0J(1), length, iA0O + length, 33);
                                    i2 = i3;
                                }
                            }
                            arrayListA0z3.add(A06(spannableStringBuilder, true));
                            arrayListA0z.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                        }
                        str = mpb.A02;
                        if (str != null) {
                            arrayListA0z.add(A09(str));
                        }
                        r0 = new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, r44, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                r1 = A04(fqoA0U, r68);
                arrayListA0z.add(r1);
                jA0G = 2J6.A0G();
                1Rt r24 = ANS.A0P(r4, jA0G);
                ArrayList arrayListA0z4 = 001.A0z();
                arrayListA0z4.add(A03(r68, mpb, z2));
                drawable = null;
                interfaceC6733NTb = null;
                r28 = null;
                arrayListA0z.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                list = c4835McR.A07;
                if (!list.isEmpty()) {
                    1Rt r25 = Fv6.A0c(r4, Fv5.A0r(), jA0G);
                    ArrayList arrayListA0z5 = 001.A0z();
                    spannableStringBuilder = new SpannableStringBuilder();
                    i2 = 0;
                    while (r17.hasNext()) {
                        i3 = i2 + 1;
                        if (i2 < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        str2 = (String) obj;
                        if (i2 > 0) {
                            spannableStringBuilder.append((CharSequence) " · ");
                        }
                        iA0O = QJX.A0O(str2, ' ', 0);
                        if (iA0O < 0) {
                            iA0O = str2.length();
                        }
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) str2);
                        spannableStringBuilder.setSpan(AbstractC1600L6t.A0J(1), length2, iA0O + length2, 33);
                        i2 = i3;
                    }
                    arrayListA0z5.add(A06(spannableStringBuilder, true));
                    arrayListA0z.add(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                }
                str = mpb.A02;
                if (str != null) {
                    arrayListA0z.add(A09(str));
                }
                r0 = new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, r44, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            } else {
                ArrayList arrayListA0z6 = 001.A0z();
                r44 = 2JS.A04;
                1Rt r2 = 2QL.A0Q(r4, (1S9) null, (Float) null, ANR.A0i(), (Float) null);
                j = A0B;
                1Rt r10 = Fv6.A0O(r2, j);
                long jA0E = 2J6.A0E();
                1Rt r39 = Fv6.A0M(r10, jA0E);
                ArrayList arrayListA0z7 = 001.A0z();
                if (fqoA0U != null) {
                    arrayListA0z7.add(A04(fqoA0U, r68));
                } else if (z2) {
                    arrayListA0z7.add(A08(r68));
                }
                1Rt r26 = Fv6.A0V(2QL.A0Q(r4, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), jA0E);
                ArrayList arrayListA0z8 = 001.A0z();
                arrayListA0z8.add(A03(r68, mpb, z2));
                String str7 = mpb.A02;
                if (str7 != null) {
                    arrayListA0z8.add(A09(str7));
                }
                drawable = null;
                interfaceC6733NTb = null;
                r28 = null;
                arrayListA0z7.add(new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                arrayListA0z6.add(new 2JV(r39, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r44, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                List list2 = c4835McR.A07;
                if (!list2.isEmpty()) {
                    1Rt r27 = Fv6.A0M(Fv6.A0O(r4, j), jA0E);
                    ArrayList arrayListA0z9 = 001.A0z();
                    arrayListA0z9.add(A06(39B.A01(" · ", list2), false));
                    arrayListA0z6.add(new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false));
                }
                r0 = new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false);
            }
            r15.A00(r0);
            gnP gnp = c4835McR.A00;
            if (gnp != null && !gnp.A02.isEmpty()) {
                1Rt r46 = 2H1.A0L(Fv6.A0O(r4, j), Fv5.A0l());
                ArrayList arrayListA0z10 = 001.A0z();
                List list3 = gnp.A02;
                int i4 = 0;
                for (Object obj2 : list3) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    String str8 = ((C4397MNy) obj2).A00;
                    if (str8 != null) {
                        arrayListA0z10.add(new GZk((ColorFilter) null, drawable, ImageView.ScaleType.CENTER_CROP, interfaceC6733NTb, 8f6.A05, 8f3.A03(09E.A04(str8), (java.util.Map) null), r28, 2H1.A0M(Fv4.A0S(r4, A0A), Fv7.A0x(i4 < 18k.A0C(list3) ? -3 : 4)), (MC9) null, (CharSequence) null, (Object) null, "SocialEntityFacepile", (Function1) null, 0, true, false, true, false, false));
                    }
                    i4 = i5;
                }
                String str9 = gnp.A01;
                if (str9 != null) {
                    arrayListA0z10.add(new C3489Ltt(null, drawable, 2QL.A0Q(r4, (1S9) null, (Float) null, 7Bs.A0d(), (Float) null), 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A0l, GqK.A00, str9, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                }
                r15.A00(new 2JV(r46, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r44, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
            }
            Context context = r68.A0D.A0B;
            boolean zA0P = AbstractC5346Mmq.A0P(r68, MGU.A1A);
            1Rt r310 = Fv6.A0M(Fv6.A0O(r4, j), AbstractC5346Mmq.A09(r68, MGX.A1z));
            ArrayList arrayListA0z11 = 001.A0z();
            String strA0I = 2ZT.A0I(r68, 2132029778);
            Integer num = 0Rv.A01;
            Integer num2 = zA0P ? 0Rv.A00 : 0Rv.A0N;
            Integer num3 = 0Rv.A00;
            7HS r29 = zA0P ? A07(this.A02) : null;
            C6568NMq c6568NMqA01 = C6568NMq.A01(context, this, 58);
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z11.add(new C3485Ltp(null, drawable, r29, null, null, null, null, null, strA0I, num, num2, num3, numA0w, numA0w, c6568NMqA01, true, zA0P));
            r15.A00(new 2IP(r310, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false));
            String str10 = c4835McR.A03;
            r68.A08(-628400986);
            2Vu r3 = Fv5.A0H(r68, C1655L8w.A01(47));
            if (str10 != null) {
                boolean zA1X = 4HX.A1X(r3);
                boolean z3 = !zA1X;
                1Rt r45 = 2QL.A0Q(Fv6.A0O(2H1.A0L(r4, AbstractC5346Mmq.A0K(r68, MGX.A1y)), j), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
                ArrayList arrayListA0z12 = 001.A0z();
                MGV mgv = MGV.A1P;
                MGY mgy = MGY.A2d;
                if (zA1X) {
                    i = 0;
                    spannableStringBuilderA01 = null;
                } else {
                    r4 = C6609NOg.A00(r4, r3, 19);
                    i = 4;
                    String strA0I2 = 2ZT.A0I(r68, 2132029774);
                    spannableStringBuilderA01 = AbstractC1605L6y.A01(SpannableString.valueOf(strA0I2), r68, new ForegroundColorSpan(AbstractC5346Mmq.A06(r68, MGY.A1W, null)), strA0I2);
                    csz.A0a(spannableStringBuilderA01);
                }
                arrayListA0z12.add(new C3489Ltt(null, drawable, r4, 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, str10, spannableStringBuilderA01, null, null, null, null, i, 0, 0, z3, false, false, false));
                r15.A00(new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false));
            } else if (z2) {
                float[] fArr = {4.0f, 4.0f, 4.0f, 4.0f, 4.0f, 4.0f, 4.0f, 4.0f};
                1Rt r33 = 2QL.A0Q(Fv6.A0O(2H1.A0L(r4, Fv5.A0m()), j), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
                ArrayList arrayListA0z13 = 001.A0z();
                int i6 = 0;
                do {
                    float f = A0E[i6];
                    long j2 = A0C;
                    RectF rectF = C3522LuR.A06;
                    arrayListA0z13.add(new C3522LuR(null, 1S9.A06(j2), Float.valueOf(f), null, fArr));
                    if (i6 >= 2) {
                        break;
                    }
                    arrayListA0z13.add(new 2IP(2H1.A09(r4, A0D), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    i6++;
                } while (i6 < 3);
                r15.A00(new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z13, false));
            }
            List list4 = c4835McR.A09;
            if (!list4.isEmpty()) {
                r15.A00(A05(r68, mpb, 2ZT.A0I(r68, 2132029777), list4));
            }
            List list5 = c4835McR.A08;
            if (!list5.isEmpty()) {
                String str11 = mpb.A00;
                r15.A00(A05(r68, mpb, !QJX.A19(str11) ? 2ZT.A0J(r68, str11, 2132029775) : 2ZT.A0I(r68, 2132029776), list5));
            }
            return new 1Ro(new 2IP(r57, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r15.A00, false), (1Rt) null, (9B0) null, (fum) null, (Function3) null, 65530, false, true, false, false, false);
        } catch (Throwable th) {
            r68.A07();
            throw th;
        }
    }
}
