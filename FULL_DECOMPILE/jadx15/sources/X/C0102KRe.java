package X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;

/* JADX INFO: renamed from: X.KRe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0102KRe implements 60H {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ K1X A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public C0102KRe(FbUserSession fbUserSession, K1X k1x, int i, boolean z, boolean z2) {
        this.A02 = k1x;
        this.A01 = fbUserSession;
        this.A00 = i;
        this.A04 = z;
        this.A03 = z2;
    }

    public final void F8S(Set set) {
        if (set.contains("trending_community_channels")) {
            K1X k1x = this.A02;
            SettableFuture settableFutureA00 = K1X.A00(this.A01, this.A00, this.A04, this.A03);
            19I.A0I(k1x.A02, k1x.A03, settableFutureA00);
        }
    }

    public /* synthetic */ void F8T(Set set, java.util.Map map) {
    }
}
