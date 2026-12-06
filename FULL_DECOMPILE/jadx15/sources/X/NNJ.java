package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNJ extends Vuw implements Function1 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNJ(int i, long j, Object obj, Object obj2, boolean z) {
        super(1);
        this.$t = i;
        this.A03 = z;
        this.A02 = obj2;
        this.A00 = j;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.$t != 0) {
            ThreadKey threadKey = (ThreadKey) obj;
            csz.A0n(threadKey);
            if (!this.A03 || threadKey.A19()) {
                ((PJt) this.A02).A04((Context) this.A01, threadKey, this.A00);
            } else {
                0sS.A0E(Nc0.A00(130), "Refusing to launch E2EE missed-call follow-up with an OPEN thread key");
            }
        } else {
            csz.A0q(obj, 0);
            19H.A02(98868);
            FbUserSessionImpl fbUserSessionImpl = (FbUserSession) this.A02;
            Long lA1S = Skh.A1S(1y8.A06(fbUserSessionImpl));
            if (lA1S != null) {
                List listAsList = Arrays.asList(lA1S, 18l.A0Z(fbUserSessionImpl.A00));
                long j = this.A00;
                ((Gjf) 1DJ.A06(fbUserSessionImpl, 99754)).A00(listAsList, j).A9g(new C5798Mvi(new C0583Kla(0, j, this.A01, fbUserSessionImpl, obj, this.A03), 3));
            }
        }
        return Unit.INSTANCE;
    }
}
