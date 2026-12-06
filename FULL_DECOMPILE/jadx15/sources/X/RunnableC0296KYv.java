package X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* JADX INFO: renamed from: X.KYv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0296KYv implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMentionsQueryManager$storedProcedureChangedListener$1$1";
    public final /* synthetic */ K1C A00;

    public RunnableC0296KYv(K1C k1c) {
        this.A00 = k1c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1C k1c = this.A00;
        19I.A06(k1c.A02).A01();
        30y r6 = k1c.A01;
        String str = k1c.A09;
        if (str == null) {
            throw 001.A0P();
        }
        long j = Long.parseLong(str);
        int i = K1C.A0G.value;
        Hqd hqdA00 = Hqd.A00(k1c, 16);
        5He r0 = ((MailboxFeature) r6).mMailboxApiHandleMetaProvider.Amp(0);
        MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r0, hqdA00);
        if (r0.Faj(new KSG(i, 0, j, r6, mailboxFutureImplA05, false))) {
            return;
        }
        mailboxFutureImplA05.cancel(false);
    }
}
