package X;

import android.graphics.Typeface;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MzB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6001MzB implements InterfaceC6749NTt {
    public static final C6001MzB A00 = new C6001MzB();

    @Override // X.InterfaceC6749NTt
    public int G5N(2Gk r3, MCS mcs) {
        csz.A0o(mcs);
        r3.A09(1034301431, 0);
        try {
            return AbstractC4939Me9.A00(r3, AbstractC4937Me7.A01(mcs));
        } catch (Throwable th) {
            r3.A07();
            throw th;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6749NTt
    public C4407MOi G5m(2Gk r7, Integer num) throws 0Up {
        float f;
        r7.A09(-1762492410, 0);
        try {
            MGR mgrA00 = AbstractC4937Me7.A00(num);
            NTV ntv = (NTV) AbstractC1601L6u.A0y(r7, AbstractC4597MVw.A01);
            csz.A0f(ntv);
            C4663MYl c4663MYlG1J = ntv.G1J(mgrA00);
            r7.A07();
            Typeface typefaceA00 = C5067MgN.A00.A00(r7.A0D.A0B, c4663MYlG1J);
            float f2 = c4663MYlG1J.A00;
            2RC r1 = c4663MYlG1J.A03;
            if (r1 instanceof 2RC) {
                f = r1.A00;
            } else {
                if (!(r1 instanceof C1662L9d)) {
                    throw 18k.A1A();
                }
                f = ((C1662L9d) r1).A00 * f2;
            }
            Float fValueOf = Float.valueOf(f);
            float f3 = c4663MYlG1J.A01 / f2;
            csz.A0n(typefaceA00);
            C4407MOi c4407MOi = new C4407MOi();
            c4407MOi.A02 = typefaceA00;
            c4407MOi.A01 = f2;
            c4407MOi.A03 = fValueOf;
            c4407MOi.A00 = f3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c4407MOi;
        } catch (Throwable th) {
            r7.A07();
            throw th;
        }
    }
}
