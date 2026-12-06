package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCE implements Runnable {
    public static final String __redex_internal_original_name = "InboxTrayTiledStoryPreviewPog$logInboxTrayPogEvent$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ RankingLoggingItem A02;
    public final /* synthetic */ C3599Lvg A03;
    public final /* synthetic */ 7J0 A04;
    public final /* synthetic */ 2lF A05;
    public final /* synthetic */ Integer A06;
    public final /* synthetic */ Long A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;

    public NCE(FbUserSession fbUserSession, RankingLoggingItem rankingLoggingItem, C3599Lvg c3599Lvg, 7J0 r4, 2lF r5, Integer num, Long l, int i, boolean z, boolean z2) {
        this.A05 = r5;
        this.A01 = fbUserSession;
        this.A06 = num;
        this.A00 = i;
        this.A07 = l;
        this.A04 = r4;
        this.A02 = rankingLoggingItem;
        this.A08 = z;
        this.A09 = z2;
        this.A03 = c3599Lvg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        2lF r10 = this.A05;
        FbUserSession fbUserSession = this.A01;
        Integer num = this.A06;
        Integer numValueOf = Integer.valueOf(this.A00);
        Long l = this.A07;
        7J0 r9 = this.A04;
        2lF.A07(fbUserSession, this.A02, this.A03.A06, (7Nj) null, (GAf) null, r9, r10, num, numValueOf, (Integer) null, l, (String) null, (String) null, (Set) null, false, true, this.A08, this.A09);
    }
}
