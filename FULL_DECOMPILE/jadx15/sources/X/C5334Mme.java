package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Mme, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5334Mme {
    public static final void A00(JGj jGj, 7HZ r3, MH9 mh9, FbUserSession fbUserSession, String str, String str2, String str3, int i, long j) {
        0K2 r1 = 18l.A0G(fbUserSession).A5Z("messenger_ai_home_agent_click");
        if (r1.isSampled()) {
            AbstractC1603L6w.A1C(r1, Long.valueOf(j), str, str2);
            4HW.A1L(r1, "screen_type", i);
            r1.A7o(mh9, "section_name");
            r1.A7o(jGj, "agent_creation_type");
            r1.A9w("extra_section_name", str3);
            AbstractC1601L6u.A1M(r3, r1);
        }
        L8B.A02("agent_clicked", 283782991);
    }

    public static final void A01(JGj jGj, 7HZ r3, MH9 mh9, FbUserSession fbUserSession, String str, String str2, String str3, int i, long j) {
        0K2 r1 = 18l.A0G(fbUserSession).A5Z("messenger_ai_home_agent_impression");
        if (r1.isSampled()) {
            AbstractC1603L6w.A1C(r1, Long.valueOf(j), str, str2);
            4HW.A1L(r1, "screen_type", i);
            r1.A7o(mh9, "section_name");
            r1.A7o(jGj, "agent_creation_type");
            r1.A9w("extra_section_name", str3);
            AbstractC1601L6u.A1M(r3, r1);
        }
    }

    public static final void A02(JGj jGj, 7HZ r3, FbUserSession fbUserSession, String str, String str2) {
        0K2 r1 = 1Nf.A00(fbUserSession).A5Z(18j.A00(2497));
        if (r1.isSampled()) {
            Fv3.A1J(r3, r1);
            r1.A9w("agent_name", str);
            r1.A9w("persona_id", str2);
            r1.A7o(jGj, "agent_creation_type");
            r1.EAs();
        }
    }

    public static final void A03(7HZ r2, FbUserSession fbUserSession) {
        0K2 r1 = 18l.A0G(fbUserSession).A5Z(18j.A00(2498));
        if (r1.isSampled()) {
            AbstractC1601L6u.A1M(r2, r1);
        }
    }

    public static final void A04(7HZ r2, FbUserSession fbUserSession) {
        0K2 r1 = 18l.A0G(fbUserSession).A5Z(18j.A00(2500));
        if (r1.isSampled()) {
            AbstractC1601L6u.A1M(r2, r1);
        }
        L8B.A02("search_result_clicked", 283782991);
    }

    public static final void A05(7HZ r6, FbUserSession fbUserSession, String str, String str2, String str3, String str4, String str5, boolean z) {
        String strA00 = HBD.A01.A00(fbUserSession, str2, str5);
        0K2 r2 = 1Nf.A00(fbUserSession).A5Z(18j.A00(2499));
        if (r2.isSampled()) {
            r2.A9w("event", str);
            r2.A8a("extra_data", 4NS.A0M(new 02y[]{ANS.A10(Fv2.A00(123), z), 02y.A00("nux_type", str2), 02y.A00(Fv2.A00(390), str3), 02y.A00("nux_key", strA00), 02y.A00(Fv2.A00(419), str4)}));
            r2.A7o(r6, "entrypoint");
            r2.EAs();
        }
    }

    public static final void A06(7HZ r3, FbUserSession fbUserSession, boolean z) {
        0K2 r2 = 18l.A0G(fbUserSession).A5Z("messenger_ai_home_screen_shown");
        if (r2.isSampled()) {
            Fv3.A1J(r3, r2);
            r2.A7P("is_bloks", Boolean.valueOf(z));
            r2.EAs();
        }
        String strValueOf = String.valueOf(r3);
        L8B.A00(283782991);
        L8B.A03("entry_point", strValueOf, 283782991);
    }

    public static final void A07(FbUserSession fbUserSession, Integer num, String str, boolean z) {
        MHT mht;
        csz.A0q(fbUserSession, 0);
        0K2 r2 = 1Nf.A00(fbUserSession).A5Z(18j.A00(2496));
        if (r2.isSampled()) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                mht = MHT.SHARE_TO_FACEBOOK;
            } else if (iIntValue != 1) {
                mht = iIntValue != 2 ? MHT.SEND_MESSAGE : MHT.COPY_LINK;
            } else {
                mht = MHT.SHARE_LINK;
            }
            r2.A7o(mht, "share_option");
            r2.A9w("persona_id", str);
            r2.A7o(z ? JGj.A02 : JGj.A01, "agent_creation_type");
            r2.EAs();
        }
    }
}
