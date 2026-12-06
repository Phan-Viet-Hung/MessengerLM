package X;

import androidx.lifecycle.MutableLiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlX extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlX(int i, int i2, Object obj, Object obj2, Object obj3) {
        super(1);
        this.$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A03 = obj3;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                Throwable th = (Throwable) obj;
                csz.A0n(th);
                ((7Yi) this.A02).A05(this.A00, th);
                Fv6.A0E(((Jph) this.A03).A00).A00((MutableLiveData) this.A01, JDi.A02);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ((7Yi) this.A02).A05(this.A00, (Throwable) null);
                Fv6.A0E(((Jph) this.A03).A00).A00((MutableLiveData) this.A01, JDi.A02);
                break;
            default:
                csz.A0n(obj);
                Pfq pfq = (Pfq) this.A03;
                ContactShareModel contactShareModel = (ContactShareModel) this.A01;
                Object obj2 = this.A02;
                int i = this.A00;
                Jis jis = (Jis) 19I.A0F(pfq.A02);
                FbUserSession fbUserSession = pfq.A01;
                long jA04 = HqB.A04(contactShareModel.A06);
                Q3b q3b = new Q3b(i, 3, obj, pfq, contactShareModel, obj2);
                csz.A0n(fbUserSession);
                ((J6E) 1DJ.A06(fbUserSession, 99771)).A00(ThreadKey.A00(2Mq.A05), jA04).A9h(new Hqd(q3b, 108), (Executor) jis.A00.DRE());
                break;
        }
        return Unit.INSTANCE;
    }
}
