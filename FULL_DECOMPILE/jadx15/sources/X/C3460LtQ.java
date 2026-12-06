package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LtQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3460LtQ extends 1NX {
    public static final long A0B;
    public static final long A0C;
    public static final long A0D;
    public static final long A0E = 2J6.A0G();
    public static final long A0F = 2J6.A0J();
    public int A00;
    public 1Rt A01;
    public L9P A02;
    public String A03;
    public List A04;
    public Function0 A05;
    public Function0 A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;

    static {
        long jA0E = 2J6.A0E();
        A0D = jA0E;
        A0C = jA0E;
        A0B = 2J6.A09();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0160  */
    /* JADX WARN: Code duplicated, block: B:8:0x0035  */
    public 1Jx render(2Gk r88) {
        boolean z;
        long j;
        long jA06;
        float f;
        boolean z2;
        csz.A0q(r88, 0);
        r88.A09(1655972601, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r88, C6558NMg.A02(r88, 98), new Object[]{7HS.A1h});
            String str = this.A03;
            boolean zA19 = QJX.A19(str);
            boolean z3 = this.A09;
            if (z3) {
                z = zA19 ? false : true;
            }
            float[] fArr = null;
            int iA06 = AbstractC5346Mmq.A06(r88, MGY.A3K, null);
            r88.A09(1655972602, 0);
            Integer numValueOf = Integer.valueOf(iA06);
            boolean z4 = this.A0A;
            int[] iArr = (int[]) 2Gp.A00(r88, L7X.A00(this, iA06, 39), new Object[]{numValueOf, Boolean.valueOf(z4)});
            r88.A07();
            C6565NMn c6565NMnA00 = C6565NMn.A00(this, 38, z);
            1Rt r4 = 2QL.A06(this.A01);
            long jA07 = ANS.A07();
            1Rt r77 = 2H1.A02(AbstractC1603L6w.A0I(r4, jA07));
            if (z4) {
                jA06 = A0E;
                j = jA06;
            } else {
                int i = this.A00;
                j = A0E;
                jA06 = Fv5.A06(i + r88.Fzs(j));
            }
            ArrayList arrayListA0z = 001.A0z();
            20X r8 = 1Rt.A02;
            1Rt r27 = 2H1.A02(2QL.A0O(2QL.A06(r8), 1S9.A06(jA07), 1S9.A06(jA07), 1S9.A06(jA07), 1S9.A06(jA07)));
            ArrayList arrayListA0z2 = 001.A0z();
            List list = this.A04;
            if (list.isEmpty()) {
                f = 100.0f;
                arrayListA0z2.add(new C3692LxC(fArr, iArr, 14));
            } else {
                f = 100.0f;
                arrayListA0z2.add(new 2IP(20Y.A0G(2H1.A02(2QL.A0Q(r8, (1S9) null, AbstractC1604L6x.A0a(new 2IP(2H1.A02(2H1.A09(r8, A0F)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, AbstractC1603L6w.A0q(iArr), false), arrayListA0z2), (Float) null, (Float) null)), iA06), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            1Rt r67 = 2H1.A08(Fv6.A0h(r8, AbstractC1601L6u.A0i(new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z, j), 1S9.A06(j), jA06), f);
            ArrayList arrayListA0z3 = 001.A0z();
            1Rt r5 = AbstractC5346Mmq.A0H(r88, 2H1.A08(r8, f), MGY.A0M, null);
            MGT mgt = MGT.A0J;
            1Rt r57 = AbstractC1601L6u.A0R(new G2i(Fv5.A02(r88, AbstractC5346Mmq.A00(r88, mgt))), r5);
            ArrayList arrayListA0z4 = 001.A0z();
            if (!list.isEmpty()) {
                long j2 = C3304Lqu.A04;
                Function1 function1 = this.A07;
                1Rt r6 = 2H1.A0n(r8, 1S9.A06(A0C), 1S9.A06(A0D), 1S9.A06(A0B));
                csz.A0q(function1, 1);
                C3304Lqu c3304Lqu = new C3304Lqu();
                c3304Lqu.A01 = list;
                c3304Lqu.A02 = function1;
                c3304Lqu.A00 = r6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z4.add(c3304Lqu);
            }
            String strA0I = 2ZT.A0I(r88, 2132029212);
            L9P l9p = this.A02;
            T1F t1f = T1F.A06;
            C5466MqL c5466MqL = new C5466MqL(c6565NMnA00, 5);
            if (z3) {
                z2 = list.size() < 9;
            }
            C5031Mfi c5031Mfi = new C5031Mfi(drawableA00, this.A05, z2);
            7HS r43 = 7HS.A0m;
            MGY mgy = MGY.A2W;
            MGY mgy2 = MGY.A2U;
            MGT mgt2 = MGT.A0Y;
            MGX mgx = MGX.A1N;
            Integer num = 0Rv.A01;
            String strA0I2 = 2ZT.A0I(r88, 2132029807);
            MGW mgw = MGW.A0w;
            C4036M9h c4036M9h = new C4036M9h(r43, mgy2, mgy, mgt2, MGU.A1D, mgw, mgw, mgx, mgx, 0Rv.A0j, num, strA0I2, c6565NMnA00, z);
            MGW mgw2 = MGW.A1B;
            MGY mgy3 = MGY.A3c;
            arrayListA0z4.add(new C3490Ltu(c5466MqL, 2H1.A08(r8, f), l9p, t1f, MGY.A07, mgy3, mgy3, mgy3, mgt, mgw2, C6050Mzy.A0G, C6050Mzy.A0H, c4036M9h, c5031Mfi, strA0I, str, null, C6558NMg.A02(this, 97), null, null, 3, z3));
            arrayListA0z3.add(new 2IP(r57, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z.add(new 2IP(r67, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r77, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r88.A07();
            throw th;
        }
    }
}
