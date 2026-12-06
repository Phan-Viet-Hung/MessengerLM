package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NC0 implements Runnable {
    public static final String __redex_internal_original_name = "InboxTrayStoryPreviewPog$logInboxTrayPogEvent$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C3600Lvh A01;
    public final /* synthetic */ 7J0 A02;
    public final /* synthetic */ 2lF A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ Long A05;

    public NC0(FbUserSession fbUserSession, C3600Lvh c3600Lvh, 7J0 r3, 2lF r4, Integer num, Long l) {
        this.A01 = c3600Lvh;
        this.A03 = r4;
        this.A00 = fbUserSession;
        this.A04 = num;
        this.A05 = l;
        this.A02 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Set set;
        RankingLoggingItem rankingLoggingItem;
        boolean zA0A;
        boolean z;
        InboxTrackableItem inboxTrackableItemC7E;
        C3600Lvh c3600Lvh = this.A01;
        7Gy r3 = c3600Lvh.A03;
        if (r3 == null || (inboxTrackableItemC7E = r3.C7E()) == null) {
            i = 0;
            set = null;
            if (r3 == null) {
                rankingLoggingItem = null;
                zA0A = false;
                z = false;
            }
            2lF.A07(this.A00, rankingLoggingItem, c3600Lvh.A06, (7Nj) null, (GAf) null, this.A02, this.A03, this.A04, Integer.valueOf(i), (Integer) null, this.A05, (String) null, (String) null, set, false, true, zA0A, z);
        }
        i = inboxTrackableItemC7E.A02;
        rankingLoggingItem = r3.A04;
        zA0A = r3.A0A();
        z = r3.A0F;
        set = r3.A00;
        2lF.A07(this.A00, rankingLoggingItem, c3600Lvh.A06, (7Nj) null, (GAf) null, this.A02, this.A03, this.A04, Integer.valueOf(i), (Integer) null, this.A05, (String) null, (String) null, set, false, true, zA0A, z);
    }
}
