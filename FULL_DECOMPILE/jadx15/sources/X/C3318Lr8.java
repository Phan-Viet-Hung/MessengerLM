package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lr8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3318Lr8 extends 1NX {
    public C4413MOo A00;
    public Integer A01;
    public Function0 A02;
    public Function0 A03;

    public C3318Lr8(C4413MOo c4413MOo, Integer num, Function0 function0, Function0 function1) {
        18m.A1C(num, function0, function1);
        this.A00 = c4413MOo;
        this.A01 = num;
        this.A02 = function0;
        this.A03 = function1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r16) {
        csz.A0n(r16);
        C4413MOo c4413MOo = this.A00;
        String str = c4413MOo.A00;
        return new C3548Lur(null, null, new N01(adx.A0B, null, EnumC4247MHw.SIZE_16, EnumC4249MHy.FILLED, 3IL.A0h), new C6027Mzb(09E.A04(c4413MOo.A01), 0Rv.A00, this.A01), str, null, null, C1664L9f.A03(r16, this, 130));
    }
}
