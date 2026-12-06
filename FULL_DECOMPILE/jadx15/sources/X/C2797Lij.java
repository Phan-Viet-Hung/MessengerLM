package X;

import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lij, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2797Lij extends 1NX {
    public 1Rt A00;
    public C3940M5f A01;
    public Function1 A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r6) throws 0Up {
        boolean z;
        C3940M5f c3940M5f = this.A01;
        NRL nrl = c3940M5f.A00;
        if (csz.areEqual(nrl, C6125N2z.A00)) {
            z = false;
        } else {
            if (!csz.areEqual(nrl, N30.A00)) {
                if (!(nrl instanceof C6124N2y)) {
                    throw 18k.A1A();
                }
                return new iDJ(this.A00, ((C6124N2y) nrl).A00, c3940M5f.A01, this.A02);
            }
            z = true;
        }
        1Rt r0 = this.A00;
        csz.A0o(r0);
        C2708LhI c2708LhI = new C2708LhI();
        c2708LhI.A01 = z;
        c2708LhI.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2708LhI;
    }
}
