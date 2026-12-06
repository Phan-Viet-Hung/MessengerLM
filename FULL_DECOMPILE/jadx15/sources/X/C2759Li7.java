package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Li7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2759Li7 extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;

    public 1Jx render(2Gk r26) {
        csz.A0q(r26, 0);
        2JR r20 = 2JR.A03;
        20X r15 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        FbUserSession fbUserSession = this.A00;
        String strA0I = 2ZT.A0I(r26, 2132028199);
        arrayListA0z.add(new GZB(fbUserSession, (1i4) null, new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 146)), (1Rt) null, 9A8.A03, 8fq.A02, this.A01, strA0I, (CharSequence) null, true));
        return new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r20, (5tT) null, (String) null, arrayListA0z, false);
    }
}
