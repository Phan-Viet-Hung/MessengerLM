package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.FDSListCell;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lkh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2919Lkh extends 1NX {
    public Context A00;
    public FbUserSession A01;
    public 19I A02;
    public String A03;
    public String A04;

    public 1Jx render(2Gk r36) {
        20X r25 = Fv3.A0S(r36, 0);
        ArrayList arrayListA0z = 001.A0z();
        Integer num = 0Rv.A00;
        C5072MgU c5072MgU = new C5072MgU(this.A03, null);
        C2454LcL c2454LcL = new C2454LcL(this.A04, 0Rv.A01);
        ady adyVar = ady.ACz;
        EnumC4108MCc enumC4108MCc = EnumC4108MCc.A02;
        C5592MsO c5592MsO = new C5592MsO();
        c5592MsO.A00 = adyVar;
        c5592MsO.A01 = enumC4108MCc;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        NcQ ncQ = new NcQ(r36, this, 0);
        arrayListA0z.add(new FDSListCell(AbstractC4557MUi.A00, null, EnumC4107MCb.A02, c5592MsO, new C2528LeC(MDy.A03, MEC.A02, EnumC4139MDi.A03, "Open", ncQ), 1js.A2N, null, c5072MgU, null, c2454LcL, null, null, num, num, num, num, num, null, null, true));
        return new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
