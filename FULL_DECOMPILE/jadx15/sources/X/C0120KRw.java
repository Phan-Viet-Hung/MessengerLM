package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KRw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0120KRw implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    public C0120KRw(Object obj, Object obj2, String str, int i, boolean z) {
        this.$t = i;
        this.A01 = obj2;
        this.A02 = str;
        this.A03 = z;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A01;
        switch (i) {
            case 0:
                MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                KUY kuy = new KUY(this, this.A02, 0, this.A03);
                Nc9 nc9 = 82X.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0l, 0, 0, (NotificationScope) null, "MessengerPSIThreadIDsForThreadName", kuy);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "ReportUserPresenceSetting", new KUY(this, this.A02, 2, this.A03));
                break;
            default:
                Jlt jlt = new Jlt();
                KUY kuy2 = new KUY(this, this.A02, 3, this.A03);
                Nc9 nc10 = 7pQ.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, jlt, 0, 1, (NotificationScope) null, "IsThreadEligible", kuy2);
                break;
        }
    }
}
