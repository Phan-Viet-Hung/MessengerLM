package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KOx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0044KOx implements InterfaceC0684Knx {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C0044KOx(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0684Knx
    public ImmutableList CCh() throws 0S4 {
        if (this.$t != 0) {
            return ImmutableList.of(new Jo6((1vG) null, new KP2(this.A01, 5), 1, 0, ((1zx) this.A00).A04(1i4.A5Q), 2132029152, true, false));
        }
        I0n i0n = (I0n) this.A01;
        FbUserSession fbUserSession = i0n.A02;
        if (fbUserSession == null) {
            18k.A1I();
        } else {
            Context contextRequireContext = i0n.requireContext();
            Capabilities capabilities = (Capabilities) this.A00;
            ThreadKey threadKey = i0n.A0B;
            if (threadKey != null) {
                JfQ jfQ = (JfQ) 1c4.A00(18j.A00(743), "All", new Object[]{fbUserSession, contextRequireContext, capabilities, threadKey, i0n.getParentFragmentManager(), i0n.A0C});
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                ArrayList arrayListA00 = JYl.A00(jfQ);
                return !arrayListA00.isEmpty() ? ImmutableList.copyOf(arrayListA00) : ImmutableList.of();
            }
            HqA.A11();
        }
        throw 0S4.createAndThrow();
    }
}
