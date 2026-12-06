package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* JADX INFO: renamed from: X.N4m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6159N4m implements NT6 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ Long A01;

    public C6159N4m(FbUserSession fbUserSession, Long l) {
        this.A01 = l;
        this.A00 = fbUserSession;
    }

    @Override // X.NT6
    public List BC2() {
        return C5271Mkx.A01(this.A01.longValue());
    }

    @Override // X.NT6
    public 2Cy BMw() {
        return 2Cx.A00(new L8J(this.A00, null, this.A01.longValue()));
    }
}
