package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lo5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3129Lo5 extends 1NX {
    public int A00;
    public int A01;
    public 6CF A02;
    public 1Rt A03;
    public List A04;
    public Function0 A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;

    public 1Jx render(2Gk r54) {
        csz.A0q(r54, 0);
        r54.A09(829558093, 0);
        try {
            62i r13 = AbstractC1601L6u.A0b(r54);
            r54.A09(829558094, 0);
            2Vu r5 = Fv5.A0H(r54, C1655L8w.A01(40));
            r54.A09(829558095, 0);
            C5737Muj c5737Muj = (C5737Muj) 2Gp.A00(r54, C6562NMk.A04(r54, 75), new Object[0]);
            r54.A07();
            r54.A09(829558096, 0);
            Boolean boolValueOf = Boolean.valueOf(this.A09);
            Integer numValueOf = Integer.valueOf(this.A00);
            2Vw.A00(r54, new NMJ(8, r13, this, r5), new Object[]{boolValueOf, numValueOf, r5.getValue()});
            r54.A07();
            r54.A09(829558097, 0);
            LER ler = (LER) 2Gp.A00(r54, C6562NMk.A04(c5737Muj, 74), new Object[0]);
            r54.A07();
            r54.A09(829558098, 0);
            LEG leg = (LEG) 2Gp.A00(r54, new NMJ(9, ler, this, r5), new Object[]{r5.getValue(), numValueOf});
            r54.A07();
            1Rt r4 = this.A03;
            ArrayList arrayListA0z = 001.A0z();
            int i = this.A01;
            WFb wFb = new WFb();
            6CF r6 = this.A02;
            2As r25 = 2As.A03;
            1Rt r21 = Fv7.A0W(1Rt.A02);
            C6562NMk c6562NMkA04 = C6562NMk.A04(r5, 73);
            long jA07 = ANS.A07();
            6C6 r16 = 8et.A0U;
            1PS r7 = r54.A0D;
            04s r8 = r7.A03.A01;
            XTE xte = r8.A06;
            boolean z = r8.A0O;
            boolean z2 = r8.A0g;
            Integer num = 0Rv.A00;
            8ek r3 = Fv3.A0b(r7);
            8ek.A05(r3, this.A04, C6609NOg.A01(this, 5), new NPS(this, 23));
            arrayListA0z.add(new 8er(r16, r6, ler, leg, (2Cj) null, r21, (2rI) null, c5737Muj, 9Pv.A04(wFb, r7, xte, r25, i, AbstractC1601L6u.A03(r7, 1, jA07), z, z2), r3.A01, r13, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, c6562NMkA04, (1X4) null, (1X4) null, true, true, true, true, false));
            return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r54.A07();
            throw th;
        }
    }
}
