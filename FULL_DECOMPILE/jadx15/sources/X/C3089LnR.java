package X;

import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3089LnR extends 1NX {
    public float A00;
    public long A01;
    public 1Rt A02;
    public C5135MhZ A03;
    public MGY A04;
    public List A05;
    public java.util.Map A06;
    public fum A07;

    public 1Jx render(2Gk r38) {
        csz.A0q(r38, 0);
        r38.A09(613976431, 0);
        try {
            float f = this.A00;
            float fA01 = Fv8.A01(r38, C6570NMs.A00(r38, this, 6), new Object[]{Float.valueOf(f)});
            r38.A09(613976432, 0);
            float fA02 = Fv8.A01(r38, C1618L7l.A04(r38, 124), new Object[0]);
            r38.A09(613976433, 0);
            1PX r2 = Fv7.A0Q(r38, 0.0f);
            r38.A09(613976434, 0);
            2np r1 = C6567NMp.A02(r38, 139);
            r38.A09(613976435, 0);
            2Vw.A00(r38, new FdB(r1, r2, fA01, 3), new Object[]{Float.valueOf(fA01), 7Bs.A0i(this.A05)});
            r38.A07();
            1Rt r27 = 20Y.A0d(Fv6.A0J(this.A02, f), true);
            ArrayList arrayListA0z = 001.A0z();
            1S9 r18 = Fv6.A0t();
            20X r6 = 1Rt.A02;
            1Rt r17 = 5H5.A06(r2, 2QL.A0N(2QL.A06(r6), 1S9.A06(9221401712017801216L), 1S9.A06(9221401712017801216L), 1S9.A06(9221401712017801216L)));
            ArrayList arrayListA0z2 = 001.A0z();
            List list = this.A05;
            java.util.Map map = this.A06;
            int size = list.size();
            1Rt r11 = 2QR.A03(r6, new FeR(r2, r1, fA02, fA01, 1));
            long j = this.A01;
            MGY mgy = this.A04;
            C5135MhZ c5135MhZ = this.A03;
            fum fumVar = this.A07;
            long j2 = C3425Lsr.A08;
            csz.A0h(mgy);
            csz.A0j(map);
            csz.A0k(fumVar);
            C3425Lsr c3425Lsr = new C3425Lsr();
            c3425Lsr.A05 = list;
            c3425Lsr.A00 = size;
            c3425Lsr.A02 = r11;
            c3425Lsr.A01 = j;
            c3425Lsr.A04 = mgy;
            c3425Lsr.A03 = c5135MhZ;
            c3425Lsr.A06 = map;
            c3425Lsr.A07 = fumVar;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3425Lsr);
            List list2 = this.A05;
            java.util.Map map2 = this.A06;
            int size2 = list2.size();
            long j3 = this.A01;
            MGY mgy2 = this.A04;
            C5135MhZ c5135MhZ2 = this.A03;
            fum fumVar2 = this.A07;
            csz.A0h(mgy2);
            csz.A0j(map2);
            csz.A0k(fumVar2);
            C3425Lsr c3425Lsr2 = new C3425Lsr();
            c3425Lsr2.A05 = list2;
            c3425Lsr2.A00 = size2;
            c3425Lsr2.A02 = r6;
            c3425Lsr2.A01 = j3;
            c3425Lsr2.A04 = mgy2;
            c3425Lsr2.A03 = c5135MhZ2;
            c3425Lsr2.A06 = map2;
            c3425Lsr2.A07 = fumVar2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3425Lsr2);
            arrayListA0z.add(new 2IP(r17, r18, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r38.A07();
            throw th;
        }
    }
}
