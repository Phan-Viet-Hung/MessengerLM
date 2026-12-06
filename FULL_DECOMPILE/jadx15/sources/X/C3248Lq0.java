package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3248Lq0 extends 1NX {
    public final MEJ A00;
    public final Function0 A01;

    public C3248Lq0(MEJ mej, Function0 function0) {
        csz.A0n(mej);
        this.A00 = mej;
        this.A01 = function0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r5) throws 0Up {
        boolean zA00;
        csz.A0q(r5, 0);
        int iOrdinal = this.A00.ordinal();
        if (iOrdinal == 0) {
            zA00 = true;
        } else if (iOrdinal == 1) {
            zA00 = false;
        } else {
            if (iOrdinal != 2) {
                throw 18k.A1A();
            }
            csz.A0n(r5.A0D.A0B);
            zA00 = 1bu.A00();
        }
        r5.A09(1752013436, 0);
        try {
            return AbstractC1601L6u.A0Z((1Jx) this.A01.invoke(), 02y.A01(NS1.class, (C5583MsF) 2Gp.A00(r5, new C6565NMn(r5, 52, zA00), new Object[]{Boolean.valueOf(zA00)})));
        } finally {
            r5.A07();
        }
    }
}
