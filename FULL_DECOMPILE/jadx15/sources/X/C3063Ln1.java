package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Ln1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3063Ln1 extends 1NX {
    public int A00;
    public InterfaceC6707NSb A01;
    public C6403NEb A02;
    public MPU A03;
    public Integer A04;
    public fum A05;
    public C5309Mm7 A06;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:13:0x00ac  */
    public 1Jx render(2Gk r30) throws 0S4 {
        boolean z;
        csz.A0q(r30, 0);
        MPU mpu = this.A03;
        Integer numA01 = AbstractC5192Mic.A01(mpu, this.A04);
        20X r5 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        String strA0I = 2ZT.A0I(r30, 2132038735);
        C6403NEb c6403NEb = this.A02;
        arrayListA0z.add(AbstractC4961MeV.A01(MGY.A2p, MGV.A14, strA0I, c6403NEb.A0S));
        1Rt r16 = 2H1.A0N(r5, AbstractC5346Mmq.A0K(r30, MGX.A1g));
        ArrayList arrayListA0z2 = 001.A0z();
        C4853Mck c4853Mck = mpu.A01;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        C5309Mm7 c5309Mm7 = this.A06;
        arrayListA0z2.add(new C3378Ls6(interfaceC6707NSb, c6403NEb, c4853Mck, MGY.A2d, MGV.A1F, c5309Mm7));
        arrayListA0z.add(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        1S9 r20 = AbstractC5346Mmq.A0K(r30, MGX.A1c);
        1Rt r19 = 2H1.A0N(r5, AbstractC5346Mmq.A0K(r30, MGX.A1Y));
        ArrayList arrayListA0z3 = 001.A0z();
        int iA0B = 0;
        for (Object obj : mpu.A04) {
            int i = iA0B + 1;
            if (iA0B < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            C4853Mck c4853Mck2 = (C4853Mck) obj;
            if (numA01 != null) {
                z = true;
                if (numA01.intValue() != iA0B) {
                    z = false;
                }
            } else {
                z = false;
            }
            NMI nmi = new NMI(iA0B, 26, numA01, this);
            csz.A0o(c4853Mck2);
            C3111Lnn c3111Lnn = new C3111Lnn();
            c3111Lnn.A00 = iA0B;
            c3111Lnn.A03 = c4853Mck2;
            c3111Lnn.A02 = c6403NEb;
            c3111Lnn.A01 = interfaceC6707NSb;
            c3111Lnn.A05 = c5309Mm7;
            c3111Lnn.A08 = z;
            c3111Lnn.A07 = false;
            c3111Lnn.A06 = false;
            c3111Lnn.A04 = nmi;
            iA0B = AbstractC1600L6t.A0B(c3111Lnn, arrayListA0z3, i);
        }
        arrayListA0z.add(new 2IP(r19, r20, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
