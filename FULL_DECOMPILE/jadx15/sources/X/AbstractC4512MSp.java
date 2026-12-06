package X;

import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MSp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4512MSp {
    public static final C4357MMh A00(SbK sbK, InterfaceC6707NSb interfaceC6707NSb, Function1 function1) {
        csz.A0n(interfaceC6707NSb);
        QJO qjo = new QJO(37);
        C4357MMh c4357MMh = new C4357MMh();
        c4357MMh.A04 = sbK;
        c4357MMh.A06 = qjo;
        c4357MMh.A05 = function1;
        c4357MMh.A00 = 1dJ.A00(interfaceC6707NSb);
        c4357MMh.A03 = 001.A0V();
        S0H s0h = new S0H();
        c4357MMh.A02 = s0h;
        KHP khp = new KHP();
        khp.A00 = s0h;
        khp.A01 = null;
        c4357MMh.A07 = Dhh.A0y(khp);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4357MMh;
    }
}
