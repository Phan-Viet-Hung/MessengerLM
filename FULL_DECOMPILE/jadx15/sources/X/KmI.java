package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmI extends Vuw implements Function3 {
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ 0YG $fragmentManager;
    public final /* synthetic */ gcT $friendingChannelEnum;
    public final /* synthetic */ JDn $groupType;
    public final /* synthetic */ boolean $isMessageRequestThread;
    public final /* synthetic */ 2bL $majorSurface;
    public final /* synthetic */ 2bM $minorSurface;
    public final /* synthetic */ User $user;
    public final /* synthetic */ K6H this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmI(0YG r2, gcT gct, 2bL r4, 2bM r5, FbUserSession fbUserSession, K6H k6h, JDn jDn, User user, boolean z) {
        super(3);
        this.this$0 = k6h;
        this.$fbUserSession = fbUserSession;
        this.$fragmentManager = r2;
        this.$user = user;
        this.$groupType = jDn;
        this.$majorSurface = r4;
        this.$minorSurface = r5;
        this.$friendingChannelEnum = gct;
        this.$isMessageRequestThread = z;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        1BH r8 = (1BH) obj2;
        csz.A0n(view);
        csz.A0o(r8);
        K6H k6h = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        0YG r1 = this.$fragmentManager;
        User user = this.$user;
        JDn jDn = this.$groupType;
        2bL r3 = this.$majorSurface;
        2bM r4 = this.$minorSurface;
        K6H.A06(view, r1, this.$friendingChannelEnum, r3, r4, fbUserSession, k6h, jDn, r8, user, (Function1) obj3, this.$isMessageRequestThread);
        return Unit.INSTANCE;
    }
}
