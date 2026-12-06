package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LqE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3262LqE extends 1NX {
    public static final long A02 = 2J6.A0c(132.0f);
    public static final long A03 = 2J6.A0c(3.0f);
    public int A00;
    public int A01;

    public 1Jx render(2Gk r37) {
        1PS r1 = Fv3.A0N(r37);
        float fA00 = 18m.A00(r1.A0B);
        r37.A09(-2104648549, 0);
        try {
            int iA04 = AbstractC5343Mmn.A04(1js.A0l, r1, r37);
            r37.A09(-2104648548, 0);
            LA1 la1 = (LA1) 2Gp.A00(r37, new C6513NKn(fA00, iA04, 10), new Object[]{Integer.valueOf(iA04), Float.valueOf(fA00)});
            r37.A07();
            2JS r30 = 2JS.A04;
            20X r4 = 1Rt.A02;
            1Rt r10 = 2QL.A06(r4);
            int i = this.A01;
            1S9 r11 = 1S9.A06(i == 0 ? A02 : ANS.A07());
            long jA07 = ANS.A07();
            long j = jA07;
            1S9 r2 = 1S9.A06(jA07);
            if (i == this.A00 - 1) {
                j = A02;
            }
            1Rt r25 = 2QL.A0O(r10, r11, r2, 1S9.A06(j), 1S9.A06(jA07));
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new 2JV(Fv5.A0K(la1, 2H1.A09(r4, A03)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            return new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r30, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r37.A07();
            throw th;
        }
    }
}
