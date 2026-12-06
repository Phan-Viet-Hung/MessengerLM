package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedalbum.nux.SharedAlbumNuxFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.KQr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0089KQr implements Hlz {
    public final FbUserSession A00;
    public final /* synthetic */ SharedAlbumNuxFragment A01;

    public C0089KQr(FbUserSession fbUserSession, SharedAlbumNuxFragment sharedAlbumNuxFragment) {
        csz.A0o(fbUserSession);
        this.A01 = sharedAlbumNuxFragment;
        this.A00 = fbUserSession;
    }

    public 1Jx Ac0(1PS r26, MigColorScheme migColorScheme) {
        boolean zA1Q = 18m.A1Q(r26, migColorScheme);
        2JR r12 = 2JR.A05;
        20X r3 = 1Rt.A02;
        1Rt r4 = 2QL.A02(r3);
        SharedAlbumNuxFragment sharedAlbumNuxFragment = this.A01;
        1Rt r6 = 2QR.A04(r4, C0597Klo.A00(sharedAlbumNuxFragment, this, 13));
        ArrayList arrayListA0z = 001.A0z();
        String strA0M = r26.A0M(2132037850);
        arrayListA0z.add(new FzO(new 2LP((1PS) null, (Function0) null, Hqz.A02(sharedAlbumNuxFragment, 30)), 2H1.A0M(r3, Fv8.A0n()), B4p.A03, migColorScheme, strA0M, zA1Q, false));
        return new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r12, (5tT) null, (String) null, arrayListA0z, false);
    }
}
