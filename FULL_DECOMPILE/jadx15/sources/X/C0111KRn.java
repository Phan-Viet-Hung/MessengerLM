package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KRn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0111KRn implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    public C0111KRn(int i, long j, Object obj, Object obj2) {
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
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "AIBot3PCustomCommands", new HqX(this, 11, this.A00));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "HatchClearAiAgentApprovalErrors", new HqX(this, 62, this.A00));
                break;
            default:
                MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                HqX hqX = new HqX(this, 99, this.A00);
                Nc9 nc9 = 2jp.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0l, 0, 0, (NotificationScope) null, "StoryByStoryId", hqX);
                break;
        }
    }
}
