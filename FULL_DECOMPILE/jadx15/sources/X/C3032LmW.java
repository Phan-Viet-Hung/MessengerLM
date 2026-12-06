package X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3032LmW extends 1NX {
    public InterfaceC6707NSb A00;
    public C6403NEb A01;
    public N69 A02;
    public C5309Mm7 A03;
    public NTK A04;
    public boolean A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:18:0x0099  */
    public 1Jx render(2Gk r68) throws 0Up {
        1Rt r57;
        1Rt r3;
        C4814Mc6 c4814Mc6;
        String string;
        csz.A0q(r68, 0);
        if (this.A05) {
            C6403NEb c6403NEb = this.A01;
            if (!c6403NEb.A0l || c6403NEb.A0o) {
                r57 = 1Rt.A02;
                r3 = r57;
            } else {
                r3 = 1Rt.A02;
                r57 = 2H1.A0U(r3, AbstractC5346Mmq.A0K(r68, MGX.A1B));
            }
        } else {
            r57 = 1Rt.A02;
            r3 = r57;
        }
        ArrayList arrayListA0z = 001.A0z();
        2JS r39 = 2JS.A04;
        2JR r40 = 2JR.A03;
        1Rt r6 = AbstractC5346Mmq.A0J(r68, r3, MGW.A23);
        C6403NEb c6403NEb2 = this.A01;
        1Rt r7 = 2H1.A0f(r6, 4HX.A0R(c6403NEb2.A0l ? AbstractC5346Mmq.A03(r68, MGX.A1B) * (-1.0f) : 0.0d), AbstractC5346Mmq.A0K(r68, MGX.A0w));
        MGY mgy = MGY.A3K;
        arrayListA0z.add(new 2JV(AbstractC5346Mmq.A0H(r68, r7, mgy, c6403NEb2.A0S), (1S9) null, (1S9) null, (1S9) null, (2JS) null, r39, r40, (5tT) null, (String) null, 001.A0z(), false));
        2JR r52 = 2JR.A08;
        ArrayList arrayListA0z2 = 001.A0z();
        2JR r47 = 2JR.A06;
        ArrayList arrayListA0z3 = 001.A0z();
        int iIntValue = c6403NEb2.A0F.intValue();
        if (iIntValue != 0 && iIntValue != 1) {
            throw 18k.A1A();
        }
        C5267Mkt.A00();
        N69 n69 = this.A02;
        C6403NEb c6403NEb3 = this.A01;
        if (c6403NEb3.A0o) {
            c4814Mc6 = new C4814Mc6();
            c4814Mc6.A05 = null;
            c4814Mc6.A01 = null;
            c4814Mc6.A02 = null;
            c4814Mc6.A03 = null;
            c4814Mc6.A04 = null;
            c4814Mc6.A00 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            MGY mgy2 = MGY.A38;
            MGV mgv = MGV.A1W;
            MGY mgy3 = MGY.A3E;
            float fA02 = AbstractC5346Mmq.A02(r68, MGW.A24);
            1Rt r2 = 2H1.A0s(r3, AbstractC5346Mmq.A0K(r68, MGX.A26), AbstractC5346Mmq.A0K(r68, MGX.A0x), AbstractC5346Mmq.A0K(r68, MGX.A0v));
            Float fValueOf = Float.valueOf(fA02);
            c4814Mc6 = new C4814Mc6();
            c4814Mc6.A05 = null;
            c4814Mc6.A01 = mgy2;
            c4814Mc6.A02 = mgy3;
            c4814Mc6.A03 = mgv;
            c4814Mc6.A04 = fValueOf;
            c4814Mc6.A00 = r2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        List list = n69.A03;
        List list2 = n69.A02;
        C4740Mas c4740Mas = n69.A04;
        ArrayList arrayListA0z4 = null;
        InterfaceC6704NRy interfaceC6704NRy = c4740Mas != null ? c4740Mas.A00 : null;
        NEU neu = interfaceC6704NRy instanceof NEU ? (NEU) interfaceC6704NRy : null;
        List list3 = n69.A01;
        if (list3 != null) {
            arrayListA0z4 = 001.A0z();
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                String strA00 = C5152Mhr.A00((C5152Mhr) it.next());
                if (strA00 != null) {
                    Uri uriA04 = null;
                    try {
                        uriA04 = 09E.A04(strA00);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 != null && (string = uriA04.toString()) != null) {
                        Dhi.A1F(string, arrayListA0z4);
                    }
                }
            }
        }
        C5167Mi6 c5167Mi6A0C = 1Y8.A0C();
        if (this.A01.A0o) {
            c5167Mi6A0C = new C5167Mi6(false, false, true, true, true, true, true, false, true, false, true, false, true, false, false, false, false, false);
        }
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        NTK ntk = this.A04;
        C5309Mm7 c5309Mm7 = this.A03;
        csz.A0g(c5309Mm7);
        C3568LvB c3568LvB = new C3568LvB();
        c3568LvB.A06 = list;
        c3568LvB.A05 = list2;
        c3568LvB.A09 = c5309Mm7;
        c3568LvB.A08 = neu;
        c3568LvB.A03 = c4814Mc6;
        c3568LvB.A04 = arrayListA0z4;
        c3568LvB.A01 = c5167Mi6A0C;
        c3568LvB.A00 = interfaceC6707NSb;
        c3568LvB.A07 = null;
        c3568LvB.A0A = ntk;
        c3568LvB.A02 = c6403NEb3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z3.add(c3568LvB);
        arrayListA0z2.add(new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r47, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z.add(new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r39, r52, (5tT) null, (String) null, arrayListA0z2, false));
        if (18k.A1Y(18k.A0Z(this.A00), 36319677974461456L)) {
            1Rt r4 = AbstractC5346Mmq.A0H(r68, Fv8.A0T(2QL.A06(r3), ANS.A07()), mgy, this.A01.A0S);
            ArrayList arrayListA0z5 = 001.A0z();
            arrayListA0z5.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A0y, GqK.A00, "[UR][S]", null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
        }
        return new 2IP(r57, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
