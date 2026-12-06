package X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lfk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2613Lfk extends 1NX {
    public String A00;

    public 1Jx render(2Gk r22) {
        csz.A0n(r22);
        Integer num = 0Rv.A01;
        String strA0b = 0SF.A0b("Ad ID: ", this.A00);
        Integer num2 = 0Rv.A00;
        C5078Mgb c5078MgbA00 = C5078Mgb.A00(strA0b, null, num2);
        ady adyVar = ady.A06;
        EnumC4108MCc enumC4108MCc = EnumC4108MCc.A02;
        C5592MsO c5592MsO = new C5592MsO();
        c5592MsO.A00 = adyVar;
        c5592MsO.A01 = enumC4108MCc;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, c5592MsO, null, 1js.A2N, null, null, c5078MgbA00, null, null, null, num, num2, num2, num2, num2, null, null, true);
    }
}
