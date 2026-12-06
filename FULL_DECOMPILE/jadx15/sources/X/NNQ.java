package X;

import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNQ extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNQ(Object obj, Object obj2, String str, String str2, int i, boolean z) {
        super(1);
        this.$t = i;
        this.A01 = obj;
        this.A02 = str;
        this.A00 = obj2;
        this.A03 = str2;
        this.A04 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        if (this.$t != 0) {
            java.util.Map map = (java.util.Map) obj;
            C4338MLj c4338MLjA00 = MUF.A00(85X.A00());
            c4338MLjA00.A06 = this.A02;
            c4338MLjA00.A07 = this.A03;
            java.util.Map map2 = (java.util.Map) this.A00;
            1D6 r3 = new 1D6();
            r3.putAll(map2);
            String str = c4338MLjA00.A04;
            if (str != null) {
                r3.put("cta_label", str);
            }
            String str2 = c4338MLjA00.A03;
            if (str2 != null) {
                r3.put("cta_action", str2);
            }
            String str3 = c4338MLjA00.A05;
            if (str3 != null) {
                r3.put("cta_url", str3);
            }
            1D6 r4 = r3.A06();
            boolean z = this.A04;
            1D6 r0 = new 1D6();
            r0.putAll(r4);
            if (z && map != null) {
                r0.putAll(map);
            }
            java.util.Map mapA06 = r0.A06();
            if (mapA06.isEmpty()) {
                mapA06 = null;
            }
            ((K1K) this.A01).A01(86s.A0F, 86t.A02, mapA06);
            return Unit.INSTANCE;
        }
        65P r1 = (65P) obj;
        csz.A0q(r1, 0);
        2CW r5 = new 2CW(NS1.class);
        1PS r9 = r1.BMg();
        6wt r2 = AbstractC1602L6v.A0x(r9);
        C5583MsF c5583MsF = new C5583MsF();
        c5583MsF.A00 = r2;
        c5583MsF.A01 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        02y[] r22 = 02y.A01(r5, c5583MsF);
        C3326LrG c3326LrG = (C3326LrG) this.A01;
        String str4 = this.A02;
        C2512LdN c2512LdN = (C2512LdN) this.A00;
        String str5 = this.A03;
        boolean z2 = this.A04;
        20X r6 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        2QH r20 = 2QH.A04;
        1S9 r7 = 1S9.A07(r20);
        2QH r19 = 2QH.A05;
        1Rt r8 = 2H1.A0m(r6, r7, 1S9.A07(r19));
        2Ib r10 = 2IW.A00(r9);
        if (str4 != null) {
            str5 = str4;
        } else if (str5 == null) {
            str5 = "";
        }
        C6403NEb c6403NEb = new C6403NEb(null, -18, -1, z2, true, false, false, false, false, false, false, false, false, false);
        long j = C3326LrG.A04;
        FbUserSession fbUserSession = c3326LrG.A00;
        C5309Mm7 c5309Mm7A17 = Fv8.A17();
        MGV mgv = MGV.A0l;
        csz.A0n(fbUserSession);
        C3614Lvv c3614Lvv = new C3614Lvv(fbUserSession, null, c6403NEb, null, mgv, null, str5, null, c5309Mm7A17, true, false, false);
        if (str4 == null) {
            LDP ldp = c3326LrG.A02;
            int i = c2512LdN.A00;
            boolean z3 = !z2;
            C5235MkF.A01(AbstractC1601L6u.A0k(ldp), "total_chunk_rendered", String.valueOf(i));
            C5235MkF.A00(AbstractC1601L6u.A0k(ldp), String.format(Locale.US, "chunk_%d_rendered", Arrays.copyOf(001.A1Y(i), 1)));
            if (!ldp.A0O) {
                ldp.A0O = true;
                C5235MkF.A00(AbstractC1601L6u.A0k(ldp), "first_token_rendered");
            }
            if (z3 && !ldp.A0Q) {
                ldp.A0Q = true;
                C5235MkF.A00(AbstractC1601L6u.A0k(ldp), "last_token_rendered");
            }
        }
        arrayListA0z.add(Fv7.A0c(c3614Lvv, r8, r10));
        LDP ldp2 = c3326LrG.A02;
        if (18m.A1a(ldp2.A0C) && str4 == null) {
            List list = c2512LdN.A04;
            if (list != null) {
                1Rt r59 = 2H1.A0j(r6, Fv8.A0n(), 1S9.A07(r20));
                ArrayList arrayListA0z2 = 001.A0z();
                String strA0I = 2ZT.A0I(r1, 2132039650);
                20V r34 = 20V.A0E;
                2QF r32 = 2QF.A0B;
                MigColorScheme migColorScheme = c3326LrG.A03;
                int i2 = 0;
                arrayListA0z2.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0e(r6, 1S9.A07(r20), 1S9.A07(r19)), (2Qs) null, 2QN.A04, r32, (5Dq) null, r34, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                if (c3326LrG.A02.A02()) {
                    ArrayList arrayListA0z3 = 001.A0z();
                    for (Object obj2 : list) {
                        if (obj2 instanceof C3842Lzg) {
                            arrayListA0z3.add(obj2);
                        }
                    }
                    GradientDrawable gradientDrawableA09 = Fv3.A09();
                    int i3 = 0;
                    gradientDrawableA09.setShape(0);
                    MigColorScheme migColorScheme2 = c3326LrG.A03;
                    Fv4.A0x(gradientDrawableA09, 1gz.A07, migColorScheme2);
                    1PS r11 = r1.BMg();
                    AbstractC1601L6u.A1F(gradientDrawableA09, 4MF.A01(r11), 4MH.A09, r11);
                    1Rt r12 = 2H1.A0H(r6, 1S9.A07(r20));
                    long jA0G = 2J6.A0G();
                    1Rt r24 = 20Y.A02(gradientDrawableA09, Fv6.A0X(r12, jA0G));
                    ArrayList arrayListA0z4 = 001.A0z();
                    for (Object obj3 : arrayListA0z3) {
                        i2++;
                        if (i3 < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        C3842Lzg c3842Lzg = (C3842Lzg) obj3;
                        String str6 = c3842Lzg.A00;
                        String str7 = c3842Lzg.A01;
                        L7H l7hA02 = L7H.A02(c3326LrG, 34);
                        L8W l8wA03 = L8W.A03(c3326LrG, 84);
                        csz.A0q(str6, 0);
                        csz.A0q(str7, 1);
                        GOQ goq = new GOQ();
                        goq.A01 = str6;
                        goq.A02 = str7;
                        goq.A00 = migColorScheme2;
                        goq.A04 = l7hA02;
                        goq.A03 = l8wA03;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z4.add(goq);
                        if (i3 < 18k.A0C(arrayListA0z3)) {
                            Fv4.A1J(Fv6.A0W(r6, jA0G), migColorScheme2, arrayListA0z4, 0);
                        }
                        i3 = i2;
                    }
                    arrayListA0z2.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                } else {
                    2D0 r13 = new 2D0();
                    1Rt r29 = Fv9.A0Q(2H1.A0F(2H1.A09(r6, C3326LrG.A04), 1S9.A07(r19)), r20);
                    8ej r25 = 8ei.A00(r1, (1S9) null, 1S9.A07(r19), (1S9) null, 1S9.A07(r19));
                    long jA07 = ANS.A07();
                    6C6 r26 = 8et.A0U;
                    1PS r14 = r1.BMg();
                    04s r15 = r14.A03.A01;
                    XTE xte = r15.A06;
                    boolean z4 = r15.A0O;
                    boolean z5 = r15.A0g;
                    Integer num = 0Rv.A00;
                    8ek r16 = Fv3.A0b(r14);
                    8ek.A05(r16, list, C6608NOf.A01(167), L81.A0K(r13, c3326LrG, 15));
                    arrayListA0z2.add(new 8er(r26, r25, (5yA) null, (9S6) null, (2Cj) null, r29, (2rI) null, (5pK) null, 9Pv.A06(r14, xte, AbstractC1600L6t.A08(r1.Ctt(), 1, jA07), z4, z5), r16.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                }
                arrayListA0z.add(new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            } else if (c2512LdN.A06 && ldp2.A02()) {
                GradientDrawable gradientDrawableA010 = Fv3.A09();
                int i4 = 0;
                gradientDrawableA010.setShape(0);
                MigColorScheme migColorScheme3 = c3326LrG.A03;
                Fv4.A0x(gradientDrawableA010, 1gz.A07, migColorScheme3);
                1PS r17 = r1.BMg();
                AbstractC1601L6u.A1F(gradientDrawableA010, 4MF.A01(r17), 4MH.A09, r17);
                1Rt r54 = 2H1.A0j(r6, Fv8.A0n(), 1S9.A07(r20));
                ArrayList arrayListA0z5 = 001.A0z();
                String strA0I2 = 2ZT.A0I(r1, 2132039650);
                20V r35 = 20V.A0E;
                2QF r33 = 2QF.A0B;
                arrayListA0z5.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0e(r6, 1S9.A07(r20), 1S9.A07(r19)), (2Qs) null, 2QN.A04, r33, (5Dq) null, r35, migColorScheme3, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                1Rt r18 = 2H1.A0H(r6, 1S9.A07(r20));
                long jA0W = 2J6.A0W();
                1Rt r36 = 20Y.A02(gradientDrawableA010, Fv6.A0X(r18, jA0W));
                ArrayList arrayListA0z6 = 001.A0z();
                do {
                    2JS r210 = 2JS.A04;
                    ArrayList arrayListA0z7 = 001.A0z();
                    int i5 = i4 * 2;
                    ANb aNbA00 = ANb.A00(i5);
                    ANe aNe = ANe.A04;
                    int iA08 = 4MF.A01(r17).A08(4MH.A0E);
                    L79 l79 = L78.A00;
                    long jA0Q = 2J6.A0Q();
                    Fv9.A18(l79.A0Q(jA0Q).A0P(jA0Q), aNbA00, aNe, arrayListA0z7, iA08);
                    Fv9.A18((L78) AbstractC1610L7d.A0A(l79.A0Q(2J6.A0c(213.0f)).A0P(2J6.A0U()), 1S9.A06(jA0W)), ANb.A00(i5 + 1), aNe, arrayListA0z7, 4MF.A01(r17).A08(4MH.A0F));
                    arrayListA0z6.add(new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r210, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                    if (i4 >= 2) {
                        break;
                    }
                    Fv4.A1J(Fv6.A0W(r6, jA0W), migColorScheme3, arrayListA0z6, 0);
                    i4++;
                } while (i4 < 3);
                arrayListA0z5.add(new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                arrayListA0z.add(new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            }
        }
        return Fv3.A0Y(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r22);
    }
}
