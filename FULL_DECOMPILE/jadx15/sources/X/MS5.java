package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MS5 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final InterfaceC6995NbO A00(InterfaceC6667NQm interfaceC6667NQm) throws 0Up {
        String str;
        boolean z;
        csz.A0q(interfaceC6667NQm, 0);
        if (interfaceC6667NQm.equals(C5828MwC.A00) || interfaceC6667NQm.equals(C5829MwD.A00)) {
            return C5824Mw8.A00;
        }
        if (interfaceC6667NQm instanceof C2542LeQ) {
            z = ((C2542LeQ) interfaceC6667NQm).A00;
            str = null;
        } else {
            if (!(interfaceC6667NQm instanceof C2543LeR)) {
                throw 18k.A1A();
            }
            C2543LeR c2543LeR = (C2543LeR) interfaceC6667NQm;
            str = c2543LeR.A01;
            z = c2543LeR.A02;
        }
        C5823Mw7 c5823Mw7 = new C5823Mw7();
        c5823Mw7.A02 = false;
        c5823Mw7.A00 = str;
        c5823Mw7.A01 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5823Mw7;
    }
}
