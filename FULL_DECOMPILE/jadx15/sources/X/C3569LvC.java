package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3569LvC extends 1NX {
    public final 0YG A00;
    public final InterfaceC6707NSb A01;
    public final C4713MaP A02;
    public final InterfaceC7030Nbz A03;
    public final C6403NEb A04;
    public final String A05;
    public final C4855Mcm A06;
    public final C4818McA A07;
    public final C5309Mm7 A08;
    public final MGN A09;
    public final MPH A0A;
    public final Hq8 A0B;

    public C3569LvC(0YG r1, InterfaceC6707NSb interfaceC6707NSb, C4713MaP c4713MaP, InterfaceC7030Nbz interfaceC7030Nbz, Hq8 hq8, C6403NEb c6403NEb, String str, C4855Mcm c4855Mcm, C4818McA c4818McA, C5309Mm7 c5309Mm7, MGN mgn, MPH mph) {
        csz.A0n(c4855Mcm);
        csz.A0f(interfaceC6707NSb);
        this.A06 = c4855Mcm;
        this.A03 = interfaceC7030Nbz;
        this.A01 = interfaceC6707NSb;
        this.A04 = c6403NEb;
        this.A0B = hq8;
        this.A08 = c5309Mm7;
        this.A02 = c4713MaP;
        this.A09 = mgn;
        this.A05 = str;
        this.A07 = c4818McA;
        this.A0A = mph;
        this.A00 = r1;
    }

    public static final C2718LhS A03(65P r13, C3569LvC c3569LvC, C4855Mcm c4855Mcm, boolean z) {
        C6403NEb c6403NEbA00 = C6403NEb.A00(null, c3569LvC.A04, null, null, null, null, null, null, null, null, null, null, null, c3569LvC.A09, 0.0f, -1, -1, -9, false, false, false, false, false, false, false, false, false);
        Hq8 hq8 = c3569LvC.A0B;
        C5309Mm7 c5309Mm7 = c3569LvC.A08;
        if (hq8 != null) {
            C5309Mm7 c5309Mm8 = new C5309Mm7(c5309Mm7.A01);
            c5309Mm8.A00.putAll(c5309Mm7.A00);
            c5309Mm7 = c5309Mm8;
            c5309Mm8.A04(hq8);
        }
        C4713MaP c4713MaP = new C4713MaP();
        String str = c3569LvC.A06.A02;
        if (str != null && str.length() != 0) {
            MGM mgm = MGM.ResponseId;
            java.util.Map mapA13 = c4713MaP.A02;
            if (mapA13 == null) {
                mapA13 = 18k.A13();
                c4713MaP.A02 = mapA13;
            }
            mapA13.put(mgm, str);
        }
        c4713MaP.A00(c3569LvC.A02);
        c4713MaP.A00(AbstractC5256Mki.A00(r13));
        NMT nmt = new NMT(10, c6403NEbA00, new C6407NEf(c3569LvC.A01, c4713MaP, c3569LvC.A03, c6403NEbA00, c4855Mcm.A06, c5309Mm7), c4855Mcm, c3569LvC, c5309Mm7, z);
        C2718LhS c2718LhS = new C2718LhS();
        c2718LhS.A00 = c4713MaP;
        c2718LhS.A01 = nmt;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2718LhS;
    }

    public 1Jx render(2Gk r6) {
        csz.A0q(r6, 0);
        return Fv3.A0Y(new C3248Lq0(MEJ.Default, new Fvv(r6, this, 132)), (02y[]) null, 02y.A01(new 2CW(7HR.class), 1Y8.A0A("IMPLEMENTATION")));
    }
}
