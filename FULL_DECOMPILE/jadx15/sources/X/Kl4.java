package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.intent.AcceptFriendInSmallGroupRequestIntentHandler;
import com.facebook.messaging.friending.intent.AcceptFriendRequestIntentHandler;
import com.facebook.messaging.friending.intent.DeleteFriendRequestIntentHandler;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kl4 extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kl4(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(0);
        this.$t = i;
        this.A00 = obj3;
        this.A04 = obj5;
        this.A03 = obj2;
        this.A01 = obj4;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        1Cz r5;
        Runnable kcJ;
        switch (this.$t) {
            case 0:
                r5 = (1Cz) ANS.A0j(this.A00);
                AcceptFriendInSmallGroupRequestIntentHandler acceptFriendInSmallGroupRequestIntentHandler = (AcceptFriendInSmallGroupRequestIntentHandler) this.A04;
                kcJ = new KcJ((Context) this.A02, (FbUserSession) this.A03, (1PS) this.A01, acceptFriendInSmallGroupRequestIntentHandler);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                r5 = (1Cz) ANS.A0j(this.A00);
                AcceptFriendInSmallGroupRequestIntentHandler acceptFriendInSmallGroupRequestIntentHandler2 = (AcceptFriendInSmallGroupRequestIntentHandler) this.A04;
                kcJ = new KcK((Context) this.A02, (FbUserSession) this.A03, (1PS) this.A01, acceptFriendInSmallGroupRequestIntentHandler2);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r5 = (1Cz) ANS.A0j(this.A00);
                AcceptFriendRequestIntentHandler acceptFriendRequestIntentHandler = (AcceptFriendRequestIntentHandler) this.A04;
                kcJ = new KcL((Context) this.A02, (FbUserSession) this.A03, (1PS) this.A01, acceptFriendRequestIntentHandler);
                break;
            case 3:
                r5 = (1Cz) ANS.A0j(this.A00);
                AcceptFriendRequestIntentHandler acceptFriendRequestIntentHandler2 = (AcceptFriendRequestIntentHandler) this.A04;
                kcJ = new KcM((Context) this.A02, (FbUserSession) this.A03, (1PS) this.A01, acceptFriendRequestIntentHandler2);
                break;
            case 4:
                r5 = (1Cz) ANS.A0j(this.A00);
                DeleteFriendRequestIntentHandler deleteFriendRequestIntentHandler = (DeleteFriendRequestIntentHandler) this.A04;
                kcJ = new KcN((Context) this.A02, (FbUserSession) this.A03, (1PS) this.A01, deleteFriendRequestIntentHandler);
                break;
            case 5:
                r5 = (1Cz) ANS.A0j(this.A00);
                DeleteFriendRequestIntentHandler deleteFriendRequestIntentHandler2 = (DeleteFriendRequestIntentHandler) this.A04;
                kcJ = new KcO((Context) this.A02, (FbUserSession) this.A03, (1PS) this.A01, deleteFriendRequestIntentHandler2);
                break;
            default:
                1xf r1 = (1xf) this.A02;
                if (((1xf) this.A01).element) {
                    throw 001.A0Q("You may not unsubscribe from a store listener while the reducer\nis executing. See \nhttps://www.reduxkotlin.org/api/store#subscribelistener-storesubscriber\nfor more details.");
                }
                r1.element = false;
                1G5 r2 = (1G5) this.A04;
                1G5 r0 = (1G5) this.A00;
                Object objA1F = r2.element;
                Object obj = r0.element;
                if (objA1F == obj) {
                    objA1F = QJb.A1F((Collection) obj);
                    r2.element = objA1F;
                }
                ((List) r2.element).remove(((List) objA1F).indexOf(this.A03));
                return Unit.INSTANCE;
        }
        r5.A05(kcJ);
        return Unit.INSTANCE;
    }
}
