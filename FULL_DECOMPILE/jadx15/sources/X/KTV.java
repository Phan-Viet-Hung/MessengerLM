package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTV implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ 30y A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ List A0A;

    public KTV(30y r1, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, String str, String str2, String str3, String str4, List list, long j) {
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A09 = str;
        this.A06 = str2;
        this.A07 = str3;
        this.A0A = list;
        this.A03 = number;
        this.A05 = number2;
        this.A08 = str4;
        this.A04 = number3;
        this.A01 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A02;
        long j = this.A00;
        String str = this.A09;
        String str2 = this.A06;
        String str3 = this.A07;
        List list = this.A0A;
        KVF kvf = new KVF(this, this.A03, this.A05, this.A04, str, str2, str3, this.A08, list, j);
        Nc9 nc9 = 30y.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "CreateCommunityChatSuggestion", kvf);
    }
}
