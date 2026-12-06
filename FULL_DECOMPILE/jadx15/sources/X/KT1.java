package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.shim.mca.MailboxShimJNI;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KT1 implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ 95k A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ boolean A06;

    public KT1(MailboxFutureImpl mailboxFutureImpl, 95k r2, String str, List list, long j, long j2, boolean z) {
        this.A02 = mailboxFutureImpl;
        this.A01 = j;
        this.A00 = j2;
        this.A05 = list;
        this.A04 = str;
        this.A06 = z;
        this.A03 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA0v = 18k.A0v(95k.A00, 0);
        MailboxShimJNI.dispatchVJJOOOOZ(0, this.A01, this.A00, mailbox, this.A05, this.A04, Hrn.A00(this.A02, mailbox.getSessionedNotificationCenterCallbackManager(), this, strA0v, 20), this.A06);
    }
}
