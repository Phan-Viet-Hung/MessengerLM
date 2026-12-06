package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3136LoC extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public MigColorScheme A03;
    public String A04;
    public List A05;
    public List A06;
    public Function1 A07;
    public fum A08;
    public 1X4 A09;
    public boolean A0A;

    public 1Jx render(2Gk r38) {
        csz.A0q(r38, 0);
        List list = this.A06;
        int size = list.size();
        List list2 = this.A05;
        if (size != list2.size() + 1) {
            throw 001.A0O("expandedItemWidthsPx must include the search item plus one width per action");
        }
        r38.A09(-1309955692, 0);
        try {
            H2J h2j = (H2J) L7B.A04(r38, new Object[0], 149);
            r38.A07();
            r38.A09(-1309955691, 0);
            2Vu r27 = L7B.A02(r38, 150);
            boolean zA1Z = AbstractC1603L6w.A1Z(r38.A0D.A0B, 1);
            int iFzs = r38.Fzs(2J6.A0B());
            int iA02 = Fv5.A02(r38, 8.0d);
            int iA0d = (this.A01 * 2) + QJb.A0d(list);
            int iA0C = AbstractC1600L6t.A0C(list, 1);
            if (iA0C < 0) {
                iA0C = 0;
            }
            int i = iA0d + (iA02 * iA0C);
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                int iA03 = 18m.A03(it) - iFzs;
                if (iA03 < 0) {
                    iA03 = 0;
                }
                i2 += iA03;
            }
            int i3 = this.A02;
            int iMax = Math.max(i, i3 + i2);
            int i4 = iMax - i3;
            if (i4 < 0) {
                i4 = 0;
            }
            r38.A09(-1309955690, 0);
            2np r26 = Fv3.A0Q(r38, new NMB(i4, 14));
            r38.A09(-1309955689, 0);
            1PX r10 = Fv7.A0Q(r38, 0.0f);
            int iFzs2 = r38.Fzs(Fv6.A05(2QH.A04));
            int iFzs3 = r38.Fzs(2J6.A0Z());
            r38.A09(-1309955688, 0);
            List<C4326MKx> listA15 = Fv6.A15(r38, L7X.A00(this, iFzs, 23), new Object[]{list, list2, Integer.valueOf(iFzs)});
            ArrayList arrayListA02 = 39B.A02(listA15);
            for (C4326MKx c4326MKx : listA15) {
                r38.A08(-1953920709);
                1Ng r16 = r38.A05(c4326MKx.A02);
                try {
                    r38.A08(-1309955687);
                    try {
                        1PX r3 = 4qk.A00(r38, r10, new NOK(c4326MKx, iFzs, 7));
                        r38.A07();
                        r38.A08(-1309955686);
                        1PX r15 = 4qk.A00(r38, r3, new NOK(c4326MKx, iFzs, 6));
                        r38.A07();
                        r38.A08(-1309955685);
                        1PX r14 = 4qk.A00(r38, r3, new NN6(c4326MKx, iFzs, iFzs2, iFzs3));
                        r38.A07();
                        r38.A08(-1309955684);
                        1PX r1 = 4qk.A00(r38, r10, new C6604NOb(11, c4326MKx, zA1Z));
                        r38.A07();
                        r38.A08(-1309955683);
                        try {
                            MLD mld = (MLD) 2Gp.A00(r38, L7M.A00(r14, r3, r15, r1, 28), new Object[]{r3, r15, r14, r1});
                            r38.A07();
                            r38.A0A(r16, true);
                            r38.A07();
                            arrayListA02.add(mld);
                        } catch (Throwable th) {
                            r38.A07();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        r38.A07();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        r38.A0A(r16, false);
                        throw th4;
                    }
                }
            }
            if (arrayListA02.size() != list.size()) {
                throw 001.A0O("itemMotionValues must match expandedItemWidthsPx");
            }
            r38.A09(-1953920708, 0);
            1PX r4 = 4qk.A00(r38, r10, new fcu(i2, zA1Z, 2));
            r38.A07();
            r38.A09(-1953920707, 0);
            2Vw.A00(r38, new YTB(r26, h2j, r10, i4, 1, zA1Z), new Object[]{Integer.valueOf(this.A00), this.A04, Boolean.valueOf(this.A0A), Boolean.valueOf(zA1Z), list});
            r38.A07();
            YVX yvx = new YVX(1, h2j, r26, this, r10, zA1Z);
            Ng2 ng2 = new Ng2(r10, r26, r27, h2j, i4, 3, zA1Z);
            C5741Mun c5741Mun = new C5741Mun(r10, r26, h2j, this, iFzs, i4, zA1Z);
            1X4 r13 = this.A09;
            MigColorScheme migColorScheme = this.A03;
            int iA04 = Fv7.A04(r27);
            fum fumVar = this.A08;
            Function1 function1 = this.A07;
            csz.A0q(r13, 0);
            csz.A0q(migColorScheme, 2);
            csz.A0q(h2j, 3);
            csz.A0k(r4);
            csz.A0q(fumVar, 12);
            csz.A0q(function1, 13);
            C3165Lof c3165Lof = new C3165Lof();
            c3165Lof.A0D = r13;
            c3165Lof.A06 = list2;
            c3165Lof.A05 = migColorScheme;
            c3165Lof.A03 = h2j;
            c3165Lof.A0C = yvx;
            c3165Lof.A04 = c5741Mun;
            c3165Lof.A00 = iMax;
            c3165Lof.A02 = r4;
            c3165Lof.A07 = list;
            c3165Lof.A08 = arrayListA02;
            c3165Lof.A09 = ng2;
            c3165Lof.A01 = iA04;
            c3165Lof.A0B = fumVar;
            c3165Lof.A0A = function1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3165Lof;
        } catch (Throwable th5) {
            r38.A07();
            throw th5;
        }
    }
}
