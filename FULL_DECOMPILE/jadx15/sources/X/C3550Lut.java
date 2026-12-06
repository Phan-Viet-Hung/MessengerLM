package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lut, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3550Lut extends 1NX {
    public static final ViewOutlineProvider A08 = new L7W(14);
    public 1Rt A00;
    public C4713MaP A01;
    public Hq8 A02;
    public Integer A03;
    public List A04;
    public java.util.Map A05;
    public Function1 A06;
    public fum A07;

    public static final 1Jx A03(65P r57, C3550Lut c3550Lut, C4825McH c4825McH, int i) {
        boolean z;
        String strA0n;
        String str;
        Integer num = c4825McH.A00;
        if (num == 0Rv.A1P) {
            z = true;
            String str2 = c4825McH.A04;
            str = c4825McH.A06;
            strA0n = AbstractC1603L6w.A0n(r57, str2, str);
        } else {
            z = false;
            strA0n = c4825McH.A06;
            str = strA0n;
        }
        long jA03 = Fv3.A03(AbstractC5346Mmq.A02(r57, MGW.A1m));
        2JS r47 = 2JS.A04;
        20X r0 = 1Rt.A02;
        long jA0G = 2J6.A0G();
        MGW mgw = MGW.A1n;
        1Rt r42 = AbstractC5346Mmq.A0H(r57, 2H1.A0w(r0, 1S9.A06(jA0G), 1S9.A06(AbstractC5346Mmq.A08(r57, mgw)), 1S9.A06(jA0G), 1S9.A06(AbstractC5346Mmq.A08(r57, mgw))), MGY.A3C, null);
        1S9 r43 = 1S9.A06(jA03);
        ArrayList arrayListA0z = 001.A0z();
        if (z) {
            AbstractC1601L6u.A1R(Fv7.A0V(r0), 9uC.A00(c4825McH.A04, str), null, arrayListA0z);
        } else {
            EnumC4209MGb enumC4209MGbA00 = EnumC4209MGb.A00(num);
            long jA08 = AbstractC5346Mmq.A08(r57, MGW.A1g);
            String str3 = c4825McH.A01;
            if (str3 == null || str3.length() <= 0) {
                str3 = c4825McH.A03;
            }
            1Rt r6 = Fv4.A0S(r0, jA08);
            ViewOutlineProvider viewOutlineProvider = A08;
            1Rt r7 = 20Y.A0d(20Y.A05(viewOutlineProvider, r6), true).A00(r0);
            GZk c3288Lqe = (str3 == null || str3.length() == 0) ? new C3288Lqe(r7, 7HS.A1N, AbstractC5346Mmq.A0N(r57, MGY.A2p, null)) : new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, 8f3.A04(str3, c3550Lut.A05), (1Jx) null, r7, MC9.ICON, (CharSequence) null, (Object) null, "richCitationsAvatar", (Function1) null, 0, true, false, true, false, false);
            long jA09 = AbstractC5346Mmq.A08(r57, MGW.A1i);
            long jA010 = AbstractC5346Mmq.A08(r57, MGW.A1h);
            1Rt r30 = Fv4.A0S(r0, jA08).A00(r0);
            ArrayList arrayListA0w = 18l.A0w(c3288Lqe);
            if (enumC4209MGbA00 != null) {
                2JR r25 = 2JR.A03;
                1Rt r20 = 2QL.A06(2QL.A0H(AbstractC1601L6u.A0R(viewOutlineProvider, AbstractC5346Mmq.A0H(r57, Fv4.A0S(r0, jA09), MGY.A3K, null)), 1S9.A06(1S9.A04(2J6.A08(), -1)), 1S9.A06(1S9.A04(2J6.A0d(3), -1))));
                ArrayList arrayListA0z2 = 001.A0z();
                AbstractC1601L6u.A1R(Fv4.A0S(r0, jA010), enumC4209MGbA00.iconName, null, arrayListA0z2);
                arrayListA0w.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, r47, r25, (5tT) null, (String) null, arrayListA0z2, false));
            }
            arrayListA0z.add(new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false));
        }
        Float fA0d = 7Bs.A0d();
        1Rt r49 = 2QL.A0Q(r0, (1S9) null, fA0d, fA0d, (Float) null);
        ArrayList arrayListA0z3 = 001.A0z();
        MGV mgv = MGV.A1J;
        MGY mgy = MGY.A2d;
        1QN r23 = 1QN.A07;
        1RT r26 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z3.add(new C3489Ltt(null, null, null, r23, null, r26, mgy, mgv, gqK, strA0n, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        if (!z) {
            String host = c4825McH.A05;
            if (host == null) {
                String str4 = c4825McH.A07;
                Uri uriA04 = null;
                try {
                    uriA04 = 09E.A04(str4);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null || (host = uriA04.getHost()) == null) {
                    host = str4;
                }
            }
            arrayListA0z3.add(new C3489Ltt(null, null, null, r23, null, r26, MGY.A2p, MGV.A1U, gqK, host, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        }
        arrayListA0z.add(new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        2JV r4 = new 2JV(r42, r43, (1S9) null, (1S9) null, (2JS) null, r47, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        1Rt r9 = z ? 2Jv.A07(r0, strA0n) : 2QR.A04(2Jv.A07(r0, str), new NNK(i, 6, c4825McH, r57, c3550Lut));
        fum fumVar = c3550Lut.A07;
        if (fumVar == null || c4825McH.A07.length() <= 0) {
            fumVar = null;
        }
        if (z) {
            return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r4), false);
        }
        return AbstractC1600L6t.A0c(r4, Fv3.A0U(r9), new Y8I(0Rv.A0C, 0.8f, 0.98f), new NNK(i, 5, c4825McH, r57, c3550Lut), fumVar != null ? C6615NOm.A04(fumVar, c4825McH, 148) : null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r65) throws 0S4 {
        C4395MNw c4395MNw;
        C4395MNw c4395MNw2;
        csz.A0q(r65, 0);
        List listA1O = QJb.A1O(QJb.A1a(this.A04));
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : listA1O) {
            if (EnumC4209MGb.A00(((C4825McH) ((1xS) obj).A01).A00) != null) {
                arrayListA0z.add(obj);
            }
        }
        ArrayList arrayListA0z2 = 001.A0z();
        for (Object obj2 : listA1O) {
            if (((C4825McH) ((1xS) obj2).A01).A00 == 0Rv.A1P) {
                arrayListA0z2.add(obj2);
            }
        }
        HashSet hashSetA13 = 001.A13();
        ArrayList arrayListA0z3 = 001.A0z();
        for (Object obj3 : arrayListA0z2) {
            C4825McH c4825McH = (C4825McH) ((1xS) obj3).A01;
            7Bt.A1R(AbstractC5311MmE.A04(c4825McH.A04, c4825McH.A06), obj3, hashSetA13, arrayListA0z3);
        }
        ArrayList arrayListA0z4 = 001.A0z();
        for (Object obj4 : listA1O) {
            Integer num = ((C4825McH) ((1xS) obj4).A01).A00;
            if (EnumC4209MGb.A00(num) == null && num != 0Rv.A1P) {
                arrayListA0z4.add(obj4);
            }
        }
        C4395MNw c4395MNw3 = null;
        if (arrayListA0z.isEmpty()) {
            c4395MNw = null;
        } else {
            Integer num2 = 0Rv.A00;
            c4395MNw = new C4395MNw();
            c4395MNw.A00 = num2;
            c4395MNw.A01 = arrayListA0z;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (arrayListA0z4.isEmpty()) {
            c4395MNw2 = null;
        } else {
            Integer num3 = 0Rv.A01;
            c4395MNw2 = new C4395MNw();
            c4395MNw2.A00 = num3;
            c4395MNw2.A01 = arrayListA0z4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (!arrayListA0z3.isEmpty()) {
            Integer num4 = 0Rv.A0C;
            c4395MNw3 = new C4395MNw();
            c4395MNw3.A00 = num4;
            c4395MNw3.A01 = arrayListA0z3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        List listA0L = 18r.A0L(new C4395MNw[]{c4395MNw, c4395MNw2, c4395MNw3});
        int i = 0;
        boolean z = true;
        if (listA0L.size() <= 1) {
            C4395MNw c4395MNw4 = (C4395MNw) QJb.A12(listA0L);
            if ((c4395MNw4 != null ? c4395MNw4.A00 : null) != 0Rv.A0C) {
                z = false;
            }
        }
        1Rt r2 = this.A00;
        20X r4 = 1Rt.A02;
        1Rt r54 = r2.A00(C6615NOm.A00(r4, r65, this, 147));
        1Rz r3 = Fv3.A0a();
        for (Object obj5 : listA0L) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            C4395MNw c4395MNw5 = (C4395MNw) obj5;
            if (z) {
                String strA0I = 2ZT.A0I(r65, MUB.A00(c4395MNw5.A00));
                2JS r48 = 2JS.A06;
                long jA0G = 2J6.A0G();
                1Rt r43 = 2Jv.A0A(2H1.A0w(r4, 1S9.A06(jA0G), 1S9.A06(2J6.A07()), 1S9.A06(jA0G), 1S9.A06(2J6.A0F())), true);
                ArrayList arrayListA0z5 = 001.A0z();
                arrayListA0z5.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A1I, GqK.A00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                r3.A00(new 2JV(r43, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r48, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            }
            for (1xS r0 : c4395MNw5.A01) {
                r3.A00(A03(r65, this, (C4825McH) r0.A01, r0.A00));
            }
            if (z && i < 18k.A0C(listA0L) && AbstractC5346Mmq.A0P(r65, MGU.A18)) {
                1Rt r32 = AbstractC1603L6w.A0J(r4, 2J6.A09());
                ArrayList arrayListA0z6 = 001.A0z();
                arrayListA0z6.add(new 2JV(AbstractC5346Mmq.A0H(r65, 2H1.A09(r4, Double.doubleToRawLongBits(0.5d)), MGY.A1N, null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                r3.A00(new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            }
            i = i2;
        }
        return new 1Ro(new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r3.A00, false), (1Rt) null, (9B0) null, (fum) null, (Function3) null, 65530, false, true, false, false, false);
    }
}
