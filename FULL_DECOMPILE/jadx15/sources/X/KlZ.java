package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlZ extends Vuw implements Function1 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ 7HZ $entryPoint;
    public final /* synthetic */ String $personaId;
    public final /* synthetic */ Capabilities $threadCapabilities;
    public final /* synthetic */ FbUserSession $userSession;
    public final /* synthetic */ 6f3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlZ(Context context, 7HZ r3, FbUserSession fbUserSession, 6f3 r5, Capabilities capabilities, String str) {
        super(1);
        this.$userSession = fbUserSession;
        this.$context = context;
        this.$entryPoint = r3;
        this.this$0 = r5;
        this.$personaId = str;
        this.$threadCapabilities = capabilities;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (18k.A1Y(18l.A0M(this.$userSession), 72339696082882239L)) {
            5Mb.A00(this.$userSession).A01(this.$context, this.$entryPoint, this.$userSession);
        }
        19I.A0H(this.this$0.A02);
        FbUserSession fbUserSession = this.$userSession;
        HqE.A0z(this.$entryPoint, this.$threadCapabilities.A00(243) ? JGj.A02 : JGj.A01, 18l.A0G(fbUserSession), 18j.A00(2506), this.$personaId);
        return Unit.INSTANCE;
    }
}
