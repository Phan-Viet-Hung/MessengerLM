package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.publicchats.plugins.threadlist.invites.threaditemcta.BroadcastChannelInviteThreadItemCTA;
import com.facebook.msys.mca.MailboxCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0598Klp extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0598Klp(JSj jSj, int i) {
        super(1);
        this.$t = 0;
        this.A02 = jSj;
        this.A00 = i;
        this.A01 = null;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                Throwable th = (Throwable) obj;
                csz.A0q(th, 0);
                ((7Yi) 19I.A0F(((JSj) this.A02).A06)).A05(this.A00, th);
                MailboxCallback mailboxCallback = (MailboxCallback) this.A01;
                if (mailboxCallback != null) {
                    mailboxCallback.onCompletion(false);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Throwable th2 = (Throwable) obj;
                csz.A0n(th2);
                K4q.A01((K4q) this.A02, (CommunityMessagingInviteLinkData) this.A01, th2, this.A00);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Dhg.A1N(((IpQ) this.A01).A02, ((Iwl) this.A02).A05, this.A00);
                break;
            default:
                VXx vXx = (Throwable) obj;
                csz.A0n(vXx);
                ((7Yi) this.A01).A05(this.A00, vXx);
                if (vXx instanceof VXx) {
                    VXx vXx2 = vXx;
                    ((30r) 1DJ.A06(((BroadcastChannelInviteThreadItemCTA) this.A02).A02, 114739)).A01(vXx2.title, vXx2.message);
                }
                Bx2 bx2 = Bx2.A00;
                BroadcastChannelInviteThreadItemCTA broadcastChannelInviteThreadItemCTA = (BroadcastChannelInviteThreadItemCTA) this.A02;
                bx2.A0H(broadcastChannelInviteThreadItemCTA.A02, broadcastChannelInviteThreadItemCTA.A06.A03.A0e.A04);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0598Klp(int i, int i2, Object obj, Object obj2) {
        super(1);
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
        this.A02 = obj2;
    }
}
