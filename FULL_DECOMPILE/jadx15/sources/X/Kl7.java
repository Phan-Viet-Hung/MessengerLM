package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.homebase.nux.gate.HomebaseNonCoordinatorNuxGate;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kl7 extends Vuw implements Function0 {
    public final /* synthetic */ 19I $aiBotNuxUtils$delegate;
    public final /* synthetic */ String $canonicalThreadFbid;
    public final /* synthetic */ boolean $didShowWelcome;
    public final /* synthetic */ 0YG $fragmentManager;
    public final /* synthetic */ 19I $nuxGate$delegate;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ BCm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kl7(0YG r2, 19I r3, 19I r4, BCm bCm, ThreadKey threadKey, String str, boolean z) {
        super(0);
        this.this$0 = bCm;
        this.$threadKey = threadKey;
        this.$didShowWelcome = z;
        this.$canonicalThreadFbid = str;
        this.$nuxGate$delegate = r3;
        this.$fragmentManager = r2;
        this.$aiBotNuxUtils$delegate = r4;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        if (BCm.A01(this.this$0, this.$threadKey) && !this.$didShowWelcome) {
            HomebaseNonCoordinatorNuxGate homebaseNonCoordinatorNuxGate = (HomebaseNonCoordinatorNuxGate) 19I.A0F(this.$nuxGate$delegate);
            BCm bCm = this.this$0;
            FbUserSession fbUserSession = bCm.A02;
            ThreadKey threadKey = this.$threadKey;
            String str = this.$canonicalThreadFbid;
            homebaseNonCoordinatorNuxGate.A01(fbUserSession, threadKey, str, new C0601Kls(this.$fragmentManager, this.$aiBotNuxUtils$delegate, bCm, threadKey, str, 4));
        }
        return Unit.INSTANCE;
    }
}
