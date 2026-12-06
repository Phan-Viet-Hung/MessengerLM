package X;

import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MrQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5533MrQ implements InterfaceC6734NTc {
    public static final Set A00 = 18r.A0O(new String[]{"avatar_session_id", "collection_id", "collection_page_key", "design_variant", "item_key", "previous_surface", "quest_id", "referral_source", "reward_sticker_metadata"});

    public static final C1765LEb A00(String str, String str2, String str3, String str4, String str5, String str6, java.util.Map map) {
        csz.A0q(str2, 1);
        csz.A0q(str5, 6);
        java.util.Map mapA0M = 4NS.A0M(new 02y[]{02y.A00("avatar_session_id", str), 02y.A00("collection_id", str2), 02y.A00("collection_page_key", str3), 02y.A00("design_variant", (Object) null), 02y.A00("item_key", str4), 02y.A00("previous_surface", (Object) null), 02y.A00("quest_id", str5), 02y.A00("referral_source", str6), 02y.A00("reward_sticker_metadata", map)});
        C1765LEb c1765LEb = new C1765LEb();
        c1765LEb.A02.putAll(mapA0M);
        c1765LEb.A00 = Fv3.A0y(0);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1765LEb;
    }
}
