package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.MaI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4706MaI {
    public final 19I A00 = 19h.A00(99374);

    public final void A00(FbUserSession fbUserSession, String str, String str2) {
        csz.A0n(fbUserSession);
        19I.A0H(this.A00);
        7ip.A04(fbUserSession, (String) null, str, "messenger_android_door_exchange_creation", str2);
    }

    public final void A01(FbUserSession fbUserSession, String str, String str2) {
        csz.A0n(fbUserSession);
        19I.A0H(this.A00);
        String strA00 = 7Bq.A00(854);
        0K2 r1 = 1Nf.A00(fbUserSession).A5Z("marketplace_structured_communication_impression");
        if (r1.isSampled()) {
            r1.A9w("feature_type", strA00);
            r1.A9w(7Bq.A00(1670), "CREATION");
            Long lA0Z = null;
            r1.A8Y("listing_id", (Long) null);
            r1.A9w("surface", "messenger_android_door_exchange_creation");
            r1.A9w("ui_component", str2);
            r1.A9w(7Bq.A00(560), (String) null);
            r1.A9w(7Bq.A00(559), (String) null);
            if (str != null) {
                lA0Z = 18l.A0Z(str);
            }
            r1.A8Y(4HV.A00(30), lA0Z);
            r1.A8Y(4HV.A00(32), (Long) null);
            r1.A9z((0dC) null, "offer");
            r1.A9z((0dC) null, 7Bq.A00(1382));
            r1.A7o((07b) null, 7Bq.A00(611));
            r1.A8Y("ent_id", (Long) null);
            r1.EAs();
        }
    }
}
