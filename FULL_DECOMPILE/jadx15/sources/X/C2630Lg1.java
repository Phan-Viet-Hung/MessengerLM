package X;

/* JADX INFO: renamed from: X.Lg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2630Lg1 extends 1NX {
    public NT0 A00;

    public 1Jx render(2Gk r12) {
        csz.A0q(r12, 0);
        String strA0I = 2ZT.A0I(r12, 2132039062);
        String strA0I2 = 2ZT.A0I(r12, 2132039061);
        r12.A09(-1075228336, 0);
        try {
            2Vu r4 = 2Vk.A01(r12, C6567NMp.A08(15), 1OA.A00);
            adx adxVar = Fv8.A1W(r12, r4) ? adx.A0I : adx.A0H;
            EnumC4249MHy enumC4249MHy = EnumC4249MHy.OUTLINE;
            EnumC4247MHw enumC4247MHw = EnumC4247MHw.SIZE_24;
            3IL r9 = 3IL.A0h;
            if (!4HX.A1X(r4)) {
                strA0I = strA0I2;
            }
            1Rt r1 = new 1Rt((1Rt) null, (1Rx) null);
            20X r3 = 1Rt.A02;
            return new C3375Ls3(adxVar, null, enumC4247MHw, enumC4249MHy, r9, r1.A00(2Jv.A07(r3, strA0I)).A00(20Y.A0X(r3, C6615NOm.A04(r4, this, 29), true)));
        } catch (Throwable th) {
            r12.A07();
            throw th;
        }
    }
}
