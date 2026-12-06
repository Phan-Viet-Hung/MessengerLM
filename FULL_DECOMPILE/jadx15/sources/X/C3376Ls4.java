package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ls4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3376Ls4 extends 1NX {
    public final int A00;
    public final C4731Maj A01;
    public final String A02;
    public final fum A03;
    public final Yod A04;
    public final 1Rt A05;

    public C3376Ls4(1Rt r1, C4731Maj c4731Maj, String str, fum fumVar, Yod yod, int i) {
        4HX.A1P(yod, fumVar, r1);
        csz.A0i(c4731Maj);
        this.A04 = yod;
        this.A00 = i;
        this.A03 = fumVar;
        this.A02 = str;
        this.A05 = r1;
        this.A01 = c4731Maj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r54) throws 0S4 {
        csz.A0q(r54, 0);
        r54.A09(-2105486129, 0);
        try {
            62i r28 = AbstractC1601L6u.A0b(r54);
            r54.A09(-2105486128, 0);
            C6567NMp c6567NMpA08 = C6567NMp.A08(100);
            Object[] objArr = 1OA.A00;
            2Vu r5 = ANR.A0U(r54, c6567NMpA08, objArr);
            r54.A09(-2105486127, 0);
            2Vu r7 = 2Vk.A01(r54, C6567NMp.A08(99), objArr);
            boolean zA1W = Fv8.A1W(r54, r7);
            Boolean bool = (Boolean) r5.getValue();
            boolean zBooleanValue = bool.booleanValue();
            r54.A09(-2105486126, 0);
            int i = this.A00;
            2Vw.A00(r54, new NLI(6, r28, this, r7, zBooleanValue, zA1W), new Object[]{Integer.valueOf(i), bool});
            r54.A07();
            1Rt r23 = 2QL.A0Q(AbstractC5346Mmq.A0H(r54, 2H1.A0U(Fv5.A0U(2H1.A02(this.A05), 52), Fv5.A0u()), MGY.A3K, null), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
            C1618L7l c1618L7lA04 = C1618L7l.A04(r5, 64);
            long jA07 = ANS.A07();
            6C6 r18 = 8et.A0U;
            1PS r9 = r54.A0D;
            04s r1 = r9.A03.A01;
            XTE xte = r1.A06;
            boolean z = r1.A0O;
            boolean z2 = r1.A0g;
            Integer num = 0Rv.A00;
            8ek r8 = Fv3.A0b(r9);
            int i2 = 0;
            for (Object obj : this.A04) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                M4Q m4q = (M4Q) obj;
                String str = this.A02;
                boolean zA0q = 002.A0q(i2, i);
                fum fumVar = this.A03;
                C4731Maj c4731Maj = this.A01;
                csz.A0q(m4q, 1);
                csz.A0h(fumVar);
                csz.A0i(c4731Maj);
                C3020LmK c3020LmK = new C3020LmK();
                c3020LmK.A00 = i2;
                c3020LmK.A02 = m4q;
                c3020LmK.A05 = zA0q;
                c3020LmK.A03 = str;
                c3020LmK.A04 = fumVar;
                c3020LmK.A01 = c4731Maj;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                8ek.A02(c3020LmK, r8, m4q.A03);
                i2 = i3;
            }
            return new 8er(r18, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r23, (2rI) null, (5pK) null, 9Pv.A06(r9, xte, AbstractC1601L6u.A03(r9, 1, jA07), z, z2), r8.A01, r28, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, c1618L7lA04, (1X4) null, (1X4) null, true, true, false, true, false);
        } catch (Throwable th) {
            r54.A07();
            throw th;
        }
    }
}
