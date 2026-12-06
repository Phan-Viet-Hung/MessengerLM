package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LjJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2833LjJ extends 1NX {
    public List A00;
    public Function1 A01;
    public Function1 A02;

    public 1Jx render(2Gk r74) {
        csz.A0q(r74, 0);
        r74.A09(-1226094003, 0);
        try {
            62i r31 = (62i) 2Gp.A00(r74, C1655L8w.A01(88), new Object[0]);
            r74.A07();
            r74.A09(-1226094002, 0);
            C1655L8w c1655L8wA01 = C1655L8w.A01(87);
            Object[] objArr = 1OA.A00;
            2Vu r19 = Fv5.A0I(r74, c1655L8wA01, objArr);
            int iA01 = Fv4.A01(r74, 116);
            int iA02 = Fv4.A01(r74, 132);
            int iA03 = Fv4.A01(r74, 72);
            long jA0J = 2J6.A0J();
            int iFzs = r74.Fzs(jA0J);
            long jA0d = 2J6.A0d(2);
            int iFzs2 = r74.Fzs(jA0d);
            int iFzs3 = r74.Fzs(jA0d);
            int iA04 = Fv4.A01(r74, 1);
            int iA06 = AbstractC5346Mmq.A06(r74, MGY.A3s, null);
            float f = iA01 / iA03;
            7HS r5 = 7HS.A1M;
            r74.A09(-1226094001, 0);
            Drawable drawableA00 = AbstractC5189MiZ.A00(r74, new NMJ(r74, r5), new Object[]{r5, null});
            r74.A09(-1226094000, 0);
            2Vu r62 = ANR.A0U(r74, C1655L8w.A01(89), objArr);
            r74.A09(-1226093999, 0);
            List listA15 = Fv6.A15(r74, new NMG(r19, this, f, 15), new Object[0]);
            r74.A09(-1226093998, 0);
            List listA13 = Fv7.A13(r74, C6568NMq.A01(r19, this, 92), new Object[0]);
            LEO leo = new LEO(r19, r62, r31, this, listA15, listA13, f, iA01, iA03, iFzs, iFzs2, iFzs3);
            r74.A09(-1226093997, 0);
            C3818LzF c3818LzF = (C3818LzF) 2Gp.A00(r74, new NL3(iA03, iFzs3, iFzs, 2, f), new Object[]{Unit.INSTANCE});
            20X r10 = Fv3.A0R(r74);
            ArrayList arrayListA0z = 001.A0z();
            2As r60 = 2As.A03;
            long jA07 = ANS.A07();
            6C6 r21 = 8et.A0U;
            1PS r4 = r74.A0D;
            04s r1 = r4.A03.A01;
            XTE xte = r1.A06;
            boolean z = r1.A0O;
            boolean z2 = r1.A0g;
            Integer num = 0Rv.A00;
            8ek r2 = Fv3.A0b(r4);
            List list = this.A00;
            8ek.A04(r2, list, C6607NOe.A02(60), C6609NOg.A01(listA15, 64), new NPJ(drawableA00, r31, this, listA15, listA13, f, iFzs, iA03, iFzs2, iFzs3, iA02, iA06, iA04));
            arrayListA0z.add(new 8er(r21, c3818LzF, (5yA) null, leo, (2Cj) null, r10, (2rI) null, (5pK) null, 9Pv.A04((Vxs) null, r4, xte, r60, 2147483646, AbstractC1601L6u.A03(r4, 1, jA07), z, z2), r2.A01, r31, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            String str = ((C4436MPl) list.get(Fv7.A04(r19))).A05;
            MGY mgy = MGY.A2d;
            MGV mgv = MGV.A0b;
            1QN r24 = 1QN.A01;
            1Rt r23 = ANS.A0P(r10, jA0J);
            1RT r26 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z.add(new C3489Ltt(null, null, r23, r24, null, r26, mgy, mgv, gqK, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            String str2 = ((C4436MPl) list.get(Fv7.A04(r19))).A02;
            if (str2 != null) {
                arrayListA0z.add(new C3489Ltt(null, null, ANS.A0P(r10, 2J6.A0E()), r24, null, r26, MGY.A2p, MGV.A0v, gqK, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r74.A07();
            throw th;
        }
    }
}
