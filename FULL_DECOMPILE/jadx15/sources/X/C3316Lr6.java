package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lr6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3316Lr6 extends 1NX {
    public final 5nA A00;
    public final FbUserSession A01;
    public final ady A02;
    public final String A03;

    public C3316Lr6(FbUserSession fbUserSession, ady adyVar, 5nA r3, String str) {
        csz.A0n(fbUserSession);
        this.A01 = fbUserSession;
        this.A00 = r3;
        this.A03 = str;
        this.A02 = adyVar;
    }

    public 1Jx render(2Gk r24) {
        2JS r8 = Fv3.A0r(r24, 0);
        2JR r9 = 2JR.A03;
        1Rt r3 = Fv4.A0S(2QL.A0R(1Rt.A02, r8), 2J6.A0R());
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new LHe(this.A02, EnumC4250MHz.FILLED, EnumC4148MDr.A06, EnumC4125MCu.A03, null, C6611NOi.A00(this, this.A03, 127), 0Rv.A00, false));
        return new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r8, r9, (5tT) null, (String) null, arrayListA0z, false);
    }
}
