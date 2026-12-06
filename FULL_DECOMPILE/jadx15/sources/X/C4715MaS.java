package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Deprecated;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MaS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4715MaS {
    public final 0Jy A04 = 19h.A00(148555);
    public final PTK A02 = (PTK) 190.A03(148556);
    public final PTH A00 = (PTH) 190.A03(148557);
    public final 0Jy A01 = 19h.A00(148552);
    public final Oro A03 = (Oro) 190.A03(148335);

    @Deprecated(message = "Use plugins instead with [ContextItemFetcherInterfaceSpec]")
    public final ListenableFuture A00(FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        if (user.A0D()) {
            PTK ptk = this.A02;
            String str = user.A18;
            csz.A0a(str);
            return PTK.A00(fbUserSession, (5tF) null, ptk, threadSummary, str);
        }
        if (user.A0E()) {
            this.A04.get();
            csz.A0a(user.A18);
            return 24G.A01;
        }
        PTH pth = this.A00;
        String str2 = user.A18;
        csz.A0a(str2);
        return pth.A00(fbUserSession, str2);
    }

    public final ListenableFuture A01(MarketplaceThreadUserData marketplaceThreadUserData, boolean z) {
        String str = marketplaceThreadUserData.A07;
        long j = marketplaceThreadUserData.A04;
        float f = marketplaceThreadUserData.A00;
        int i = marketplaceThreadUserData.A02;
        C5761Mv7 c5761Mv7 = new C5761Mv7();
        c5761Mv7.A06 = z;
        c5761Mv7.A05 = str;
        c5761Mv7.A02 = j;
        c5761Mv7.A00 = f;
        c5761Mv7.A01 = i;
        c5761Mv7.A03 = 19H.A00(131080);
        c5761Mv7.A04 = 19H.A00(16562);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return 1JE.A0B(c5761Mv7);
    }
}
