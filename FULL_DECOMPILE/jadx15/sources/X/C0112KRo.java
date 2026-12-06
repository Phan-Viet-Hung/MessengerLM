package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KRo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0112KRo implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    public C0112KRo(int i, long j, Object obj, Object obj2) {
        this.$t = i;
        this.A02 = obj2;
        this.A00 = j;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
        switch (i) {
            case 0:
                MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                bih bihVar = new bih(this, 0, this.A00);
                Nc9 nc9 = 82X.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0l, 0, 0, (NotificationScope) null, "MessengerPSIProfilePicUrlForSenderID", bihVar);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                MailboxNullable mailboxNullableA0l2 = Fv3.A0l((Object) null);
                bih bihVar2 = new bih(this, 1, this.A00);
                Nc9 nc10 = 82X.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0l2, 0, 0, (NotificationScope) null, "MessengerPSIProfilePicUrlsForThreadID", bihVar2);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, new JnS(), 0, 0, (NotificationScope) null, "RetrieveSafetyCheckReviewData", new HqX(this, this.A00, 75));
                break;
            case 3:
                MailboxNullable mailboxNullableA0l3 = Fv3.A0l((Object) null);
                bih bihVar3 = new bih(this, 4, this.A00);
                Nc9 nc11 = J6K.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0l3, 0, 0, (NotificationScope) null, "PaymentsP2mPaymentDetectionData", bihVar3);
                break;
            case 4:
                bih bihVar4 = new bih(this, 5, this.A00);
                Nc9 nc12 = J6K.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "E2eeFetchTransaction", bihVar4);
                break;
            case 5:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, new b32(), 0, 0, (NotificationScope) null, "GetSocialCueThreadResolutionForContact", new bih(this, 6, this.A00));
                break;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "GetSocialCueThreadExistsForKey", new bih(this, 7, this.A00));
                break;
        }
    }
}
