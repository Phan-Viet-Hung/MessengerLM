package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KTb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0151KTb implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ J6E A04;
    public final /* synthetic */ MailboxFutureImpl A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ boolean A0D;

    public C0151KTb(J6E j6e, MailboxFutureImpl mailboxFutureImpl, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, long j, long j2, long j3, boolean z) {
        this.A05 = mailboxFutureImpl;
        this.A00 = i;
        this.A02 = j;
        this.A03 = j2;
        this.A01 = j3;
        this.A08 = str;
        this.A06 = str2;
        this.A09 = str3;
        this.A0C = str4;
        this.A0B = str5;
        this.A0A = str6;
        this.A07 = str7;
        this.A0D = z;
        this.A04 = j6e;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A05, false, 0, 1, (NotificationScope) null, "UpdateSideBySideSurveyResponseAndIssueTask", new KVK(this, this.A08, this.A06, this.A09, this.A0C, this.A0B, this.A0A, this.A07, this.A00, this.A02, this.A03, this.A01, this.A0D));
    }
}
