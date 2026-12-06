package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.intent.AddFriendInSmallGroupRequestIntentHandler;
import com.facebook.messaging.friending.intent.SendFriendRequestIntentHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLD extends Vuw implements Function0 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLD(int i, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.$t = i;
        this.A01 = obj3;
        this.A04 = obj4;
        this.A03 = obj2;
        this.A02 = obj;
        this.A00 = j;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        Runnable nbw;
        int i = this.$t;
        1Cz r0 = (1Cz) ANS.A0j(this.A01);
        Object obj = this.A04;
        switch (i) {
            case 0:
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                nbw = new NBW((Context) this.A02, fbUserSession, (AddFriendInSmallGroupRequestIntentHandler) obj, this.A00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                nbw = new NBX((Context) this.A02, fbUserSession2, (AddFriendInSmallGroupRequestIntentHandler) obj, this.A00);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                nbw = new NBY((FbUserSession) this.A03, (1PS) this.A02, (SendFriendRequestIntentHandler) obj, this.A00);
                break;
            default:
                nbw = new NBZ((FbUserSession) this.A03, (1PS) this.A02, (SendFriendRequestIntentHandler) obj, this.A00);
                break;
        }
        r0.A05(nbw);
        return Unit.INSTANCE;
    }
}
