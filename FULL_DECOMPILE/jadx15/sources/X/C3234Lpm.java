package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lpm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3234Lpm extends 1NX {
    public final C4440MPp A00;
    public final /* synthetic */ C6002MzC A01;

    public C3234Lpm(C6002MzC c6002MzC, C4440MPp c4440MPp) {
        this.A01 = c6002MzC;
        this.A00 = c4440MPp;
    }

    public 1Jx render(2Gk r28) {
        csz.A0q(r28, 0);
        r28.A09(-2140988425, 0);
        try {
            1Pz r13 = (1Pz) L75.A02(r28, new Object[0], 57);
            r28.A07();
            r28.A09(-2140988424, 0);
            2np r9 = L75.A00(r28, 58);
            r28.A09(-2140988423, 0);
            C4440MPp c4440MPp = this.A00;
            List listA13 = Fv7.A13(r28, C1629L7w.A03(this, 156), new Object[]{Integer.valueOf(c4440MPp.A00)});
            C6002MzC c6002MzC = this.A01;
            FbUserSession fbUserSession = c6002MzC.A00;
            MigColorScheme migColorScheme = c6002MzC.A01;
            String str = c4440MPp.A02;
            String str2 = c4440MPp.A03;
            boolean z = c4440MPp.A06;
            return new Tje(fbUserSession, new 2LP((1PS) null, (Function0) null, L8W.A03(this, 2)), new 2LP((1PS) null, (Function0) null, L8W.A03(this, 3)), r13, 2QR.A04(1Rt.A02, L8U.A00(r13, r9, this, r28, 22)), 20V.A02, U6w.A04, migColorScheme, str, str2, listA13, (List) null, 3, 147457, false, z, true);
        } catch (Throwable th) {
            r28.A07();
            throw th;
        }
    }
}
