package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Mcq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4859Mcq {
    public static final void A00(FbUserSession fbUserSession, String str, String str2) {
        0K2 r2 = 1Nf.A00(fbUserSession).A5Z(18j.A00(1652));
        if (r2.isSampled()) {
            C1772LEk c1772LEk = new C1772LEk();
            c1772LEk.A07("event", "registration_flow_state");
            c1772LEk.A07("event_flow", "ntf");
            c1772LEk.A07("event_step", "password_saving");
            c1772LEk.A07(4HV.A00(277), "registration_funnel");
            c1772LEk.A06(4HV.A00(84), (Long) null);
            c1772LEk.A07(000.A00(137), str2);
            c1772LEk.A07("logged_in_identifier", (String) null);
            c1772LEk.A07("logged_out_identifier", (String) null);
            c1772LEk.A09("extra_client_data", (java.util.Map) null);
            c1772LEk.A07("waterfall_id", L74.A00.A02());
            c1772LEk.A07("event_request_id", (String) null);
            r2.A9z(c1772LEk, "core");
            C1771LEj c1771LEj = new C1771LEj();
            c1771LEj.A07("reg_instance", "");
            c1771LEj.A07("state", str);
            r2.A9z(c1771LEj, "acquisition_client_params");
            r2.EAs();
        }
    }
}
