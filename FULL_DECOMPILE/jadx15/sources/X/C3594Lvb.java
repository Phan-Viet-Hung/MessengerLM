package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3594Lvb extends 1NX {
    public static final Integer A07 = 0Rv.A15;
    public int A00;
    public Hf7 A01;
    public InterfaceC6707NSb A02;
    public Hq8 A03;
    public C6403NEb A04;
    public List A05;
    public boolean A06;

    public static final 8f6 A03(65P r8, int i, int i2, int i3) {
        float fA00 = AbstractC5346Mmq.A00(r8, i == 0 ? MGT.A0M : MGT.A0N);
        float fA01 = AbstractC5346Mmq.A00(r8, i == i3 + (-1) ? MGT.A0M : MGT.A0N);
        int i4 = i2 % i3;
        float fA02 = AbstractC5346Mmq.A00(r8, (i4 != 1 ? !(i4 == 0 && i == i2 - i3) : i != 0) ? MGT.A0N : MGT.A0M);
        float fA03 = AbstractC5346Mmq.A00(r8, i == i2 - 1 ? MGT.A0M : MGT.A0N);
        long jA03 = Fv3.A03(fA00);
        1PW r6 = r8.Ctt();
        return 8f6.A01(AbstractC1600L6t.A08(r6, 1, jA03), AbstractC1600L6t.A08(r6, 1, Fv3.A03(fA01)), AbstractC1600L6t.A08(r6, 1, Fv3.A03(fA03)), AbstractC1600L6t.A08(r6, 1, Fv3.A03(fA02)));
    }

    public static final Float A04(C5152Mhr c5152Mhr) {
        if (c5152Mhr != null) {
            float f = c5152Mhr.A01;
            if (f > 0.0f) {
                float f2 = c5152Mhr.A00;
                if (f2 > 0.0f) {
                    float f3 = f / f2;
                    Float fValueOf = Float.valueOf(f3);
                    if (Math.abs(f3) <= Float.MAX_VALUE && f3 > 0.0f) {
                        return fValueOf;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01fb  */
    public 1Jx render(2Gk r69) {
        2IP r4;
        C5152Mhr c5152Mhr;
        C5152Mhr c5152Mhr2;
        java.util.Map mapA0N;
        fum fumVar;
        csz.A0q(r69, 0);
        List list = this.A05;
        if (list.isEmpty()) {
            return null;
        }
        r69.A09(-1221993362, 0);
        try {
            2Vu r60 = C6564NMm.A01(r69, 165);
            int i = list.size() == 1 ? 1 : 2;
            int size = list.size();
            if (size > 4) {
                size = 4;
            }
            r69.A09(-1221993361, 0);
            List listA15 = Fv6.A15(r69, new HiS(this, i, size, 9), new Object[]{Integer.valueOf(size), Integer.valueOf(i)});
            20X r12 = 1Rt.A02;
            1Rt r58 = 2QR.A07(r12, C6615NOm.A04(r69, this, 134), 0.0f, 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            List list2 = this.A05;
            int i2 = list2.size() == 1 ? 1 : 2;
            int size2 = list2.size();
            if (size2 > 4) {
                size2 = 4;
            }
            List listSubList = list2.subList(0, size2);
            int iFzs = r69.Fzs(AbstractC5346Mmq.A09(r69, MGX.A1H));
            float fA02 = AbstractC5346Mmq.A02(r69, MGW.A16);
            float fA03 = AbstractC5346Mmq.A02(r69, MGW.A15);
            float fA04 = AbstractC5346Mmq.A03(r69, MGX.A1G);
            float fA05 = this.A00 != 0 ? AbstractC5346Mmq.A03(r69, MGX.A1I) : 0.0f;
            int size3 = list2.size() - 3;
            if (size2 == 1) {
                N6F n6f = (N6F) listSubList.get(0);
                boolean zA03 = AbstractC5253Mkf.A03(r69);
                csz.A0q(n6f, 0);
                if (!zA03 || (c5152Mhr = n6f.A04) == null) {
                    c5152Mhr = n6f.A06;
                    c5152Mhr2 = n6f.A05;
                } else {
                    c5152Mhr2 = n6f.A03;
                }
                Float fA06 = A04(c5152Mhr);
                if (fA06 == null && (fA06 = A04(c5152Mhr2)) == null && (fA06 = A04(n6f.A06)) == null) {
                    fA06 = A04(n6f.A05);
                }
                if (fA06 != null) {
                    8f6 r23 = A03(r69, 0, 1, i2);
                    C6403NEb c6403NEb = this.A04;
                    String str = (c6403NEb == null || !c6403NEb.A1W || (fumVar = c6403NEb.A0c) == null) ? null : (String) fumVar.invoke(0, 1);
                    1Rt r33 = Fv6.A0c(2H1.A0B(r12, 2J6.A0d(500)), Fv7.A0w(fA05), Fv3.A03(fA04));
                    ArrayList arrayListA0z2 = 001.A0z();
                    N6F n6f2 = (N6F) listSubList.get(0);
                    InterfaceC6707NSb interfaceC6707NSb = this.A02;
                    if (c6403NEb == null || (mapA0N = c6403NEb.A0V) == null) {
                        mapA0N = 4NS.A0N();
                    }
                    arrayListA0z2.add(new C3564Lv7(r23, null, interfaceC6707NSb, n6f2, Float.valueOf(fA02), fA06, str, mapA0N, new NNO(r60, this, AbstractC5256Mki.A00(r69), 0, 2, false), this.A06));
                    r4 = new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                } else {
                    String strA0V = 0SF.A0V("LazyStaggeredGrid_", i2);
                    1Rt r28 = Fv6.A0c(2H1.A0B(Fv6.A0J(r12, fA02), 2J6.A0d(500)), Fv7.A0w(fA05), Fv3.A03(fA04));
                    HHe hHe = new HHe(iFzs);
                    csz.A0q(listA15, 1);
                    AUO auo = new AUO();
                    auo.A00 = iFzs;
                    auo.A01 = listA15;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    6C6 r24 = 8et.A0U;
                    1PS r7 = r69.A0D;
                    04s r9 = r7.A03.A01;
                    boolean z = r9.A0O;
                    XTE xte = r9.A06;
                    boolean z2 = r9.A0g;
                    Integer num = 0Rv.A00;
                    C5727MuZ c5727MuZ = new C5727MuZ(r7);
                    C5727MuZ.A02(c5727MuZ, QJb.A1a(listSubList), C6607NOe.A02(37), new NPC(r60, this, listSubList, fA02, fA03, size2, i2, size3));
                    r4 = new 8er(r24, auo, (5yA) null, (9S6) null, (2Cj) null, r28, (2rI) null, (5pK) null, new GdL(r7, xte, hHe, 1, i2, 0, z, z2), c5727MuZ.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
                    AjZ.A00(r4, strA0V);
                }
            } else {
                String strA0V2 = 0SF.A0V("LazyStaggeredGrid_", i2);
                1Rt r29 = Fv6.A0c(2H1.A0B(Fv6.A0J(r12, fA02), 2J6.A0d(500)), Fv7.A0w(fA05), Fv3.A03(fA04));
                HHe hHe2 = new HHe(iFzs);
                csz.A0q(listA15, 1);
                AUO auo2 = new AUO();
                auo2.A00 = iFzs;
                auo2.A01 = listA15;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                6C6 r25 = 8et.A0U;
                1PS r8 = r69.A0D;
                04s r10 = r8.A03.A01;
                boolean z3 = r10.A0O;
                XTE xte2 = r10.A06;
                boolean z4 = r10.A0g;
                Integer num2 = 0Rv.A00;
                C5727MuZ c5727MuZ2 = new C5727MuZ(r8);
                C5727MuZ.A02(c5727MuZ2, QJb.A1a(listSubList), C6607NOe.A02(37), new NPC(r60, this, listSubList, fA02, fA03, size2, i2, size3));
                r4 = new 8er(r25, auo2, (5yA) null, (9S6) null, (2Cj) null, r29, (2rI) null, (5pK) null, new GdL(r8, xte2, hHe2, 1, i2, 0, z3, z4), c5727MuZ2.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
                AjZ.A00(r4, strA0V2);
            }
            arrayListA0z.add(r4);
            if (4HX.A1X(r60)) {
                1Rt r22 = Fv7.A0W(2QL.A0C(2QL.A06(r12), Fv8.A0o()));
                2JS r26 = 2JS.A04;
                2JR r27 = 2JR.A03;
                ArrayList arrayListA0z3 = 001.A0z();
                MGY mgy = MGY.A1l;
                C6403NEb c6403NEb2 = this.A04;
                int iA06 = AbstractC5346Mmq.A06(r69, mgy, c6403NEb2 != null ? c6403NEb2.A0S : null);
                1Rt r6 = 2QL.A0Q(r12, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
                MGW mgw = MGW.A0x;
                Fv5.A1B((Drawable) null, Fv4.A0R(Fv3.A0W(r6, r69.Fzs(AbstractC5346Mmq.A08(r69, mgw))), r69.Fzs(AbstractC5346Mmq.A08(r69, mgw))), arrayListA0z3, iA06, 0);
                arrayListA0z.add(new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, r26, r27, (5tT) null, (String) null, arrayListA0z3, false));
            }
            return new 2IP(r58, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r69.A07();
            throw th;
        }
    }
}
