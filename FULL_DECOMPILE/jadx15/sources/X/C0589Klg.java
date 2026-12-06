package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0589Klg extends Vuw implements Function1 {
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ 0YG $fragmentManager;
    public final /* synthetic */ 1BH $friendshipStatus;
    public final /* synthetic */ 2Vu $friendshipStatusState;
    public final /* synthetic */ long $loadedProfileUserId;
    public final /* synthetic */ ThreadSummary $threadSummary;
    public final /* synthetic */ User $user;
    public final /* synthetic */ IzT this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0589Klg(0YG r2, FbUserSession fbUserSession, 2Vu r4, ThreadSummary threadSummary, IzT izT, 1BH r7, User user, long j) {
        super(1);
        this.this$0 = izT;
        this.$fbUserSession = fbUserSession;
        this.$friendshipStatus = r7;
        this.$user = user;
        this.$loadedProfileUserId = j;
        this.$fragmentManager = r2;
        this.$threadSummary = threadSummary;
        this.$friendshipStatusState = r4;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x003a  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        1R7 r3 = Fv3.A0L(obj);
        FbUserSession fbUserSession = this.$fbUserSession;
        View viewA00 = r3.A00();
        1BH r4 = this.$friendshipStatus;
        User user = this.$user;
        long j = this.$loadedProfileUserId;
        0YG r0 = this.$fragmentManager;
        ThreadSummary threadSummary = this.$threadSummary;
        2Vu r6 = this.$friendshipStatusState;
        Context contextA08 = 18l.A08(r3.A00());
        ImmutableSet immutableSet = IzT.A0C;
        K4z k4z = (K4z) 190.A03(115218);
        Capabilities capabilities = threadSummary.A0y;
        if (capabilities != null) {
            z = capabilities.A00(21);
        }
        PcG pcG = new PcG(r6, 2);
        19I r22 = 19h.A01(contextA08, 82039);
        Object objA03 = 190.A03(114706);
        if (1BH.A03 == r4 && r0 != null) {
            k4z.A06(contextA08, 2bL.A0D, 2bM.A0R, fbUserSession, pcG, new KNF(1, contextA08, viewA00, r22, objA03), user, gcT.A01.toString(), (Function1) null, z);
        } else if (1BH.A05 == r4 && r0 != null) {
            k4z.A05(contextA08, 2bL.A0D, 2bM.A0R, fbUserSession, pcG, new KNF(2, contextA08, viewA00, r22, objA03), user, gcT.A01.toString(), (Function1) null, z);
        } else if (1BH.A04 == r4 && r0 != null) {
            k4z.A07(r0, gcT.A01, 2bL.A0D, 2bM.A0R, fbUserSession, pcG, new KNF(3, contextA08, viewA00, r22, objA03), user, (JuB) null, z);
        } else if (1BH.A01 == r4 && r0 != null) {
            k4z.A08(r0, 2bL.A0D, 2bM.A0R, fbUserSession, pcG, j, z);
        }
        return Unit.INSTANCE;
    }
}
