package X;

import com.facebook.messengerpsi.mca.MailboxMessengerPSIJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSB implements MailboxCallback {
    public final /* synthetic */ 82X A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ List A05;

    public KSB(82X r1, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, List list) {
        this.A01 = mailboxFutureImpl;
        this.A04 = number;
        this.A03 = number2;
        this.A02 = number3;
        this.A05 = list;
        this.A00 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA0v = 18k.A0v(82X.A00, 23);
        MailboxMessengerPSIJNI.dispatchVOOOOOO(15, mailbox, this.A04, this.A03, this.A02, this.A05, Hrn.A00(this.A01, mailbox.getSessionedNotificationCenterCallbackManager(), this, strA0v, 17));
    }
}
