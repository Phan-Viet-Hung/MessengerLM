package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LgY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2662LgY extends 1NX {
    public FbUserSession A00;
    public String A01;

    public 1Jx render(2Gk r37) {
        csz.A0q(r37, 0);
        CharSequence charSequenceA00 = AbstractC4860Mcr.A00(r37, this.A01);
        20X r26 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        Integer num = 0Rv.A00;
        C5078Mgb c5078MgbA00 = C5078Mgb.A00("Instructions", null, num);
        C5072MgU c5072MgU = new C5072MgU(charSequenceA00, null);
        arrayListA0z.add(new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, null, null, 1js.A2N, null, c5072MgU, c5078MgbA00, null, null, null, num, num, num, num, num, null, null, true));
        return new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
