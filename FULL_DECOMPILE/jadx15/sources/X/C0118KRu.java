package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KRu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0118KRu implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public C0118KRu(int i, long j, long j2, Object obj, Object obj2) {
        this.$t = i;
        this.A03 = obj2;
        this.A00 = j;
        this.A01 = j2;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
        switch (i) {
            case 0:
                MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                KVU kvu = new KVU(this, 9, this.A00, this.A01);
                Nc9 nc9 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0l, 0, 1, (NotificationScope) null, "LeaveCommunity", kvu);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                KVU kvu2 = new KVU(this, 14, this.A00, this.A01);
                Nc9 nc10 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "RemoveCommunityMembersAndRange", kvu2);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, new b1P(), 0, 0, (NotificationScope) null, "GetSocialCueLastRealMessageTimestamp", new bia(this.A01, 2, this.A00, this));
                break;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "InboxReactionTargetMessage", new KVU(this, 22, this.A01, this.A00));
                break;
        }
    }
}
