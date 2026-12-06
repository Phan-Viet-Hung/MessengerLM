package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* JADX INFO: renamed from: X.N4l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6158N4l implements NT6 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;

    public C6158N4l(FbUserSession fbUserSession, long j) {
        this.A00 = j;
        this.A01 = fbUserSession;
    }

    @Override // X.NT6
    public List BC2() {
        return C5271Mkx.A01(this.A00);
    }

    @Override // X.NT6
    public 2Cy BMw() {
        return 2Cx.A00(new L8J(this.A01, null, this.A00));
    }
}
