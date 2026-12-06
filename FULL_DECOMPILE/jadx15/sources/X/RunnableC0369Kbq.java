package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Kbq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0369Kbq implements Runnable {
    public static final String __redex_internal_original_name = "MediaMessagePrefetcher$prefetchAttachmentFromPk$preFetchRunnable$1";
    public final /* synthetic */ 2km A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public RunnableC0369Kbq(2km r1, String str, String str2) {
        this.A00 = r1;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        2km r1 = this.A00;
        FbUserSession fbUserSession = r1.A00;
        String str = this.A02;
        String str2 = this.A01;
        HqW hqWA02 = HqW.A02(r1, 141);
        269 r5 = (269) 1DJ.A06(fbUserSession, 98969);
        boolean zA1Y = 18k.A1Y(1B2.A09(), 36322250663544567L);
        hao haoVar = new hao(fbUserSession, hqWA02, 0);
        5He r2 = 18k.A0a(r5, 0);
        37V r4 = 390.A06(r2);
        int iA00 = 390.A00(haoVar, r4, "loadOrcaAttachmentLookup");
        18k.A1T(18m.A1L(r4, r2, new KSD(r4, r5, str, str2, iA00, zA1Y ? 1 : 0)), iA00);
    }
}
