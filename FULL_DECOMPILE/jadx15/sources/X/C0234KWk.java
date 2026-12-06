package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: renamed from: X.KWk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0234KWk implements 2r7 {
    public Context A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public MigColorScheme A03;

    public /* bridge */ /* synthetic */ 1Jx FVy(1PS r6, Object obj, Object obj2) {
        AF4 af4A00;
        IsO isO = (IsO) obj;
        csz.A0n(r6);
        csz.A0o(isO);
        InterfaceC0688Ko1 interfaceC0688Ko1 = isO.A00;
        if (interfaceC0688Ko1 instanceof KP9) {
            af4A00 = JbU.A00(this.A00, this.A01, this.A02, (KP9) interfaceC0688Ko1, this.A03);
        } else {
            if (!(interfaceC0688Ko1 instanceof KP8)) {
                throw 001.A0Q(002.A0N(7Bq.A00(184), interfaceC0688Ko1));
            }
            af4A00 = ((KP8) interfaceC0688Ko1).A00;
        }
        return HqA.A0O(1Rt.A02, af4A00);
    }
}
