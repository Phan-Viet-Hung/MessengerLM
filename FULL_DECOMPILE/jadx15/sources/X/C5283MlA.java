package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.LinkedHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MlA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5283MlA {
    public C5283MlA() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final LinkedHashMap A00() {
        return 4NS.A0D(4HW.A1b("is_from_switcher", "0", 02y.A00("is_from_logged_out", "0")));
    }

    public static void A01(C5283MlA c5283MlA, String str) {
        c5283MlA.A03(str, "", 4NS.A0N());
    }

    public static final void A02(String str) {
        LinkedHashMap linkedHashMapA00 = A00();
        String strA00 = 4HV.A00(1746);
        FbUserSession fbUserSessionA00 = 19p.A00((5Xr) 195.A02(147685));
        19I.A0H(MVT.A00);
        0K2 r2 = 1Nf.A00(fbUserSessionA00).A5Z(18j.A00(684));
        if (r2.isSampled()) {
            C1774LEm c1774LEm = new C1774LEm();
            c1774LEm.A07("event", str);
            c1774LEm.A07("event_flow", "aymh");
            c1774LEm.A07("event_step", "home_page");
            c1774LEm.A07(4HV.A00(277), "aymh_home_page_interaction");
            c1774LEm.A07("waterfall_id", L74.A00.A02());
            c1774LEm.A07(4HV.A00(486), strA00);
            c1774LEm.A09("extra_client_data", linkedHashMapA00);
            c1774LEm.A06(4HV.A00(84), 0L);
            c1774LEm.A07(000.A00(137), "");
            c1774LEm.A07("event_request_id", 18l.A0f());
            r2.A9z(c1774LEm, "core");
            r2.A9z(new C1773LEl(), "aymh_params");
            r2.EAs();
        }
    }

    public final void A03(String str, String str2, java.util.Map map) {
        csz.A0f(map);
        LinkedHashMap linkedHashMapA00 = A00();
        linkedHashMapA00.put("fblite_client_id", "");
        1Y8.A0Z(str, "login_manual", "login_home_page_interaction", 4NS.A0B(linkedHashMapA00, map), str2, 0L);
    }
}
