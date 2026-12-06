package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MfS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5019MfS {
    public final 19I A00 = 19h.A00(98665);

    public static final void A00(Context context, FbUserSession fbUserSession, U6d u6d, C5019MfS c5019MfS, String str, List list, int i) {
        C2437Lby c2437Lby = (C2437Lby) QJb.A13(list, i);
        if (c2437Lby != null) {
            FdZ fdZ = new FdZ(context, fbUserSession, u6d, c5019MfS, list, str, i, 0);
            boolean zA1a = ANT.A1a(fbUserSession, context, u6d);
            csz.A0h(str);
            190.A03(98665);
            String str2 = c2437Lby.A00;
            String str3 = c2437Lby.A02;
            C1765LEb c1765LEbA00 = AbstractC5533MrQ.A00(str, str2, c2437Lby.A01, c2437Lby.A03, str3, AbstractC5186MiW.A00(u6d), null);
            ((AbstractC4711MaN) c1765LEbA00).A00 = 18k.A0J(1B2.A06(), 72622652820882815L);
            c1765LEbA00.A01();
            java.util.Map map = c1765LEbA00.A02;
            LinkedHashMap linkedHashMapA13 = 18k.A13();
            Iterator itA17 = 001.A17(map);
            while (itA17.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA17);
                4HX.A1U(entryA1A.getKey(), linkedHashMapA13, entryA1A, AbstractC5533MrQ.A00);
            }
            V2k v2k = new V2k(c1765LEbA00.A01, (Integer) null, "com.bloks.www.avatar_bridges_viewer_unlockables.quest_description", (String) null, (String) null, 4NS.A0I(map), linkedHashMapA13, 719983200, ((AbstractC4711MaN) c1765LEbA00).A00, zA1a);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            SsJ ssJA0c = AbstractC1603L6w.A0c(context);
            UvK uvK = new UvK();
            uvK.A02 = U9o.A05;
            uvK.A03 = T1m.A03;
            v2k.FMT(ssJA0c, new VMf(fdZ, zA1a ? 1 : 0), (ViM[]) Arrays.copyOf(new ViM[]{uvK.A04()}, zA1a ? 1 : 0), zA1a, false);
        }
    }
}
