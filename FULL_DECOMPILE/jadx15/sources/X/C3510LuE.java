package X;

import android.graphics.ColorFilter;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: X.LuE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3510LuE extends 1NX {
    public static final Integer A03 = 0Rv.A0V;
    public C6403NEb A00;
    public N6K A01;
    public Function1 A02;

    public static final GZk A03(65P r25, String str) {
        return new GZk(8f3.A04(str, (java.util.Map) null), "meta_ai_professional_consent_card", (ImageView.ScaleType) null, (8f6) null, (C4363MMp) null, (C4363MMp) null, (InterfaceC6733NTb) null, (5Tr) null, 0, false, (ColorFilter) null, 2Jv.A03(2H1.A0O(Fv4.A0S(1Rt.A02, AbstractC5346Mmq.A08(r25, MGW.A10)), Fv6.A0t())), false, (MC9) null, (Function1) null, false, false, (1Jx) null, (Object) null, false, false, (CharSequence) null, 4192252, (DefaultConstructorMarker) null);
    }

    public 1Jx render(2Gk r50) {
        csz.A0q(r50, 0);
        r50.A09(1455752703, 0);
        try {
            C1655L8w c1655L8wA01 = C1655L8w.A01(4);
            Object[] objArr = 1OA.A00;
            2Vu r9 = Fv5.A0I(r50, c1655L8wA01, objArr);
            r50.A09(1455752704, 0);
            2Vu r41 = ANR.A0U(r50, C1655L8w.A01(5), objArr);
            r50.A09(1455752705, 0);
            float fA00 = AbstractC5346Mmq.A00(r50, MGT.A0P);
            float fA03 = AbstractC1602L6v.A03(r50, fA00);
            r50.A09(1787534203, 0);
            try {
                ViewOutlineProvider viewOutlineProvider = (ViewOutlineProvider) 2Gp.A00(r50, new NMA(fA03, 13), new Object[]{Float.valueOf(fA03)});
                r50.A07();
                float fA02 = AbstractC5346Mmq.A02(r50, MGW.A0y);
                MGY mgy = MGY.A1n;
                C6403NEb c6403NEb = this.A00;
                int iA06 = AbstractC5346Mmq.A06(r50, mgy, c6403NEb != null ? c6403NEb.A0S : null);
                9BM r2 = 1Oi.A01(r50.A0D);
                2J8 r1 = 2J8.A02;
                r2.A06(r1, fA02);
                r2.A07(r1, iA06);
                r2.A02(fA00);
                1Oi r3 = r2.A01();
                20X r4 = 1Rt.A02;
                1Rt r6 = 2QL.A00(r3, AbstractC1601L6u.A0R(viewOutlineProvider, r4));
                boolean z = Fv8.A1W(r50, r9) || this.A01.A00 == 0Rv.A01;
                2JS r43 = 2JS.A04;
                1Rt r7 = 2QL.A03(r6);
                MGX mgx = MGX.A1B;
                1Rt r38 = 2QR.A07(2H1.A0m(r7, AbstractC5346Mmq.A0K(r50, mgx), AbstractC5346Mmq.A0K(r50, MGX.A1D)), new Hjs(15, r50, this, r41, z), 0.0f, 0.0f);
                ArrayList arrayListA0z = 001.A0z();
                N6K n6k = this.A01;
                String str = n6k.A03;
                if (str != null && str.length() != 0) {
                    arrayListA0z.add(A03(r50, str));
                }
                String str2 = n6k.A04;
                if (str2 != null && str2.length() != 0) {
                    MGV mgv = MGV.A0i;
                    MGY mgy2 = MGY.A2d;
                    Float fA0d = 7Bs.A0d();
                    arrayListA0z.add(new C3489Ltt(null, null, 2QL.A0Q(r4, (1S9) null, fA0d, fA0d, (Float) null), 1QN.A07, null, 1RT.A03, mgy2, mgv, GqK.A00, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                }
                String str3 = n6k.A02;
                String str4 = n6k.A01;
                if (z) {
                    if (str4 != null && str4.length() != 0) {
                        float fA04 = AbstractC1602L6v.A03(r50, AbstractC5346Mmq.A00(r50, MGT.A0Y));
                        1Rt r5 = 2QL.A0Q(Fv6.A0V(2H1.A0m(r4, AbstractC5346Mmq.A0K(r50, mgx), AbstractC5346Mmq.A0K(r50, MGX.A1x)), 2J6.A0U()), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
                        MGY mgy3 = MGY.A36;
                        C6403NEb c6403NEb2 = this.A00;
                        1Rt r8 = AbstractC1601L6u.A0R(new G2g(0Rv.A00, fA04), AbstractC5346Mmq.A0H(r50, r5, mgy3, c6403NEb2 != null ? c6403NEb2.A0S : null));
                        ArrayList arrayListA0z2 = 001.A0z();
                        arrayListA0z2.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A1O, GqK.A00, str4, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                        arrayListA0z.add(new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r43, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    }
                } else if (str3 != null && str3.length() != 0) {
                    1Rt r10 = 2QL.A0Q(Fv6.A0T(r4, 2J6.A0U()), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
                    ArrayList arrayListA0z3 = 001.A0z();
                    Integer num = 0Rv.A00;
                    arrayListA0z3.add(new C3485Ltp(null, null, null, null, null, null, MGT.A0Y, null, str3, num, num, num, 4, 4, new Fvu(130, r9, this, r50), true, false));
                    arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                }
                return new 2JV(r38, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r43, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            } catch (Throwable th) {
                r50.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r50.A07();
            throw th2;
        }
    }
}
