package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Km8 extends Vuw implements fum {
    public final /* synthetic */ String $entryPoint;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $serializeEntryPoint = true;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ String $visitId;
    public final /* synthetic */ K5Z this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Km8(FbUserSession fbUserSession, ThreadKey threadKey, K5Z k5z, String str, String str2) {
        super(2);
        this.this$0 = k5z;
        this.$fbUserSession = fbUserSession;
        this.$threadKey = threadKey;
        this.$entryPoint = str;
        this.$visitId = str2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean zA1V = 001.A1V(obj2);
        K5Z k5z = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        ThreadKey threadKey = this.$threadKey;
        String str = this.$entryPoint;
        boolean z = this.$serializeEntryPoint;
        K5Z.A05(fbUserSession, threadKey, k5z, str, this.$visitId, (String) obj, z, zA1V);
        return Unit.INSTANCE;
    }
}
