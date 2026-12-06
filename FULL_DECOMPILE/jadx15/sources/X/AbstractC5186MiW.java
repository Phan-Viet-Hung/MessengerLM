package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MiW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5186MiW {
    public static final String A00(U6d u6d) {
        6WB r0;
        int iOrdinal = u6d.ordinal();
        if (iOrdinal == 0) {
            r0 = 6WB.A05;
        } else if (iOrdinal == 2) {
            r0 = 6WB.A04;
        } else if (iOrdinal == 1) {
            r0 = 6WB.A03;
        } else {
            if (iOrdinal != 3) {
                throw 18k.A1A();
            }
            r0 = 6WB.A02;
        }
        return r0.toString();
    }

    public static final void A01(Context context, FbUserSession fbUserSession, U6d u6d, C2437Lby c2437Lby, String str, String str2, java.util.Map map) {
        RYK ryk;
        String strA00 = str2;
        csz.A0q(fbUserSession, 0);
        7Bs.A17(1, context, u6d, c2437Lby);
        if (u6d == U6d.A02 && (ryk = (RYK) 19h.A03(505).orNull()) != null) {
            ryk.A00(fbUserSession);
        }
        A02(fbUserSession, u6d, "quest_sheet");
        190.A03(98665);
        String str3 = c2437Lby.A00;
        String str4 = c2437Lby.A02;
        String str5 = c2437Lby.A03;
        String str6 = c2437Lby.A01;
        if (str2 == null) {
            strA00 = A00(u6d);
        }
        C1765LEb c1765LEbA00 = AbstractC5533MrQ.A00(str, str3, str6, str5, str4, strA00, map);
        ((AbstractC4711MaN) c1765LEbA00).A00 = 18k.A0J(1B2.A06(), 72622652820882815L);
        c1765LEbA00.A01();
        java.util.Map map2 = c1765LEbA00.A02;
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        Iterator itA17 = 001.A17(map2);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            4HX.A1U(entryA1A.getKey(), linkedHashMapA13, entryA1A, AbstractC5533MrQ.A00);
        }
        V2k v2k = new V2k(c1765LEbA00.A01, (Integer) null, "com.bloks.www.avatar_bridges_viewer_unlockables.quest_description", (String) null, (String) null, 4NS.A0I(map2), linkedHashMapA13, 719983200, ((AbstractC4711MaN) c1765LEbA00).A00, true);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        SsJ ssJA0c = AbstractC1603L6w.A0c(context);
        UvK uvK = new UvK();
        uvK.A02 = U9o.A05;
        uvK.A03 = T1m.A03;
        v2k.FIM(context, ssJA0c, (ViM[]) Arrays.copyOf(new ViM[]{uvK.A04()}, 1));
    }

    public static final void A02(FbUserSession fbUserSession, U6d u6d, String str) {
        if (19h.A03(505).orNull() != null) {
            String strA0y = 0SF.A0y("msgr_", str, "_", Dhi.A0k(u6d));
            RG9 rg9 = (RG9) 1DJ.A02(fbUserSession, 492).orNull();
            if (rg9 != null) {
                rg9.A00(new RTK(strA0y, 0Rv.A00));
            }
        }
    }
}
