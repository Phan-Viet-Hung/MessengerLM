package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.memberrequests.mca.MailboxMemberRequestsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSQ implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final boolean A04;

    public KSQ(Object obj, Object obj2, String str, int i, long j, boolean z) {
        this.$t = i;
        this.A02 = obj2;
        this.A00 = j;
        this.A03 = str;
        this.A04 = z;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        switch (this.$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                C0187KUl c0187KUl = new C0187KUl(this, this.A03, 0, this.A00, this.A04);
                Nc9 nc9 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "JoinCommunityChannel", c0187KUl);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, false, 0, 1, (NotificationScope) null, "CutoverCascadeOpenMessageDeletionToArmadillo", new C0187KUl(this, this.A03, 1, this.A00, this.A04));
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String strA0v = 18k.A0v(B57.A00, 0);
                MailboxMemberRequestsJNI.dispatchVJOOOZ(0, this.A00, mailbox, this.A03, Hqh.A00((MailboxFutureImpl) this.A02, mailbox.getSessionedNotificationCenterCallbackManager(), this, strA0v, 26), this.A04);
                break;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "StickerSearchResultsQuery", new C0187KUl(this, this.A03, 2, this.A00, this.A04));
                break;
        }
    }
}
