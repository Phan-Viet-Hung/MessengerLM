package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTU implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ 30y A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ List A0A;

    public KTU(30y r1, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, Number number4, String str, String str2, String str3, List list, long j) {
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A07 = str;
        this.A04 = number;
        this.A05 = number2;
        this.A08 = str2;
        this.A0A = list;
        this.A06 = number3;
        this.A09 = str3;
        this.A03 = number4;
        this.A01 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A02;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        long j = this.A00;
        String str = this.A07;
        Number number = this.A04;
        Number number2 = this.A05;
        String str2 = this.A08;
        List list = this.A0A;
        KVE kve = new KVE(this, number, number2, this.A06, this.A03, str, str2, this.A09, list, j);
        Nc9 nc9 = 30y.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0l, 0, 1, (NotificationScope) null, "CreateCommunityChannelWithStatusV2", kve);
    }
}
