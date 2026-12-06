package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KRr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0115KRr implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ 7Ft A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C0115KRr(7Ft r1, MailboxFutureImpl mailboxFutureImpl, String str, String str2, long j) {
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A02, false, 0, 1, (NotificationScope) null, "SetE2eeVoiceMessageTranscription", new KVS(this, this.A03, this.A04, 3, this.A00));
    }
}
