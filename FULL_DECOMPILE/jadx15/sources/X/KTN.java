package X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.payments.mca.MailboxPaymentsJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTN implements MailboxCallback {
    public final /* synthetic */ MailboxFutureImpl A00;
    public final /* synthetic */ J6K A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public KTN(MailboxFutureImpl mailboxFutureImpl, J6K j6k, Number number, Number number2, Number number3, String str, String str2, String str3, String str4) {
        this.A00 = mailboxFutureImpl;
        this.A04 = number;
        this.A03 = number2;
        this.A05 = str;
        this.A02 = number3;
        this.A07 = str2;
        this.A06 = str3;
        this.A08 = str4;
        this.A01 = j6k;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA0v = 18k.A0v(J6K.A00, 32);
        MailboxPaymentsJNI.dispatchVOOOOOOOOOOOO(2, accountSession, this.A04, (Object) null, this.A03, this.A05, this.A02, this.A07, (Object) null, this.A06, this.A08, (Object) null, Hqh.A00(this.A00, accountSession.getSessionedNotificationCenterCallbackManager(), this, strA0v, 29));
    }
}
