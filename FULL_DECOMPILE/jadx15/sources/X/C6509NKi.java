package X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6509NKi extends Vuw implements Function0 {
    public final /* synthetic */ boolean $enableE2eeMpsThreadCachePrewarm;
    public final /* synthetic */ boolean $enableOpenThreadCachePrewarm;
    public final /* synthetic */ FbUserSession $fbUserSession;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6509NKi(FbUserSession fbUserSession, boolean z, boolean z2) {
        super(0);
        this.$fbUserSession = fbUserSession;
        this.$enableOpenThreadCachePrewarm = z;
        this.$enableE2eeMpsThreadCachePrewarm = z2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        FbUserSession fbUserSession = this.$fbUserSession;
        boolean z = this.$enableOpenThreadCachePrewarm;
        boolean z2 = this.$enableE2eeMpsThreadCachePrewarm;
        1G9.A06(1EX.A03(1EW.A05), new NHs(fbUserSession, (5Bx) null, z, z2), 1EX.A08());
        return Unit.INSTANCE;
    }
}
