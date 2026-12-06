package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;

/* JADX INFO: renamed from: X.Kan, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0340Kan implements Runnable {
    public static final String __redex_internal_original_name = "MediaMessagePrefetcher$prefetchReplyAttachmentFromPk$preFetchRunnable$1";
    public final /* synthetic */ 2km A00;
    public final /* synthetic */ String A01;

    public RunnableC0340Kan(2km r1, String str) {
        this.A00 = r1;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        2km r1 = this.A00;
        FbUserSession fbUserSession = r1.A00;
        String str = this.A01;
        HqW hqWA02 = HqW.A02(r1, 142);
        MailboxFeature mailboxFeatureA0W = HqA.A0W(fbUserSession, 98969);
        boolean zA1Y = 18k.A1Y(1B2.A09(), 36322250663610104L);
        hao haoVar = new hao(fbUserSession, hqWA02, 1);
        5He r2 = mailboxFeatureA0W.mMailboxApiHandleMetaProvider.Amp(0);
        37V r6 = 390.A06(r2);
        int iA00 = 390.A00(haoVar, r6, "loadOrcaReplyAttachmentLookup");
        18k.A1T(18m.A1L(r6, r2, new KSP(mailboxFeatureA0W, r6, str, zA1Y ? 1 : 0, iA00, 1)), iA00);
    }
}
