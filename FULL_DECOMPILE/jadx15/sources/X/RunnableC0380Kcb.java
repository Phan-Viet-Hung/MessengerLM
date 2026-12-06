package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.Kcb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0380Kcb implements Runnable {
    public static final String __redex_internal_original_name = "ThreadPresenceManager$reportCoPresenceForCommunityChannel$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ FbUserSession A03;

    @NeverInline
    public RunnableC0380Kcb(FbUserSession fbUserSession, int i, long j, long j2) {
        this.A03 = fbUserSession;
        this.A01 = j;
        this.A00 = i;
        this.A02 = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MailboxFeature mailboxFeature = (MailboxFeature) 1DJ.A06(this.A03, 100381);
        PrivacyContextCoding.newPrivacyContextWithTransportKeyNative((SqliteHolder) null, "FBLegacyBroker");
        long j = this.A01;
        int i = this.A00;
        long j2 = this.A02;
        5He r0 = mailboxFeature.mMailboxApiHandleMetaProvider.Amp(0);
        MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r0);
        if (r0.Faj(new KUQ(mailboxFeature, mailboxFutureImplA03, i, 3, j2, j))) {
            return;
        }
        mailboxFutureImplA03.cancel(false);
    }
}
