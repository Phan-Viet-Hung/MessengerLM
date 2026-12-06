package X;

/* JADX INFO: renamed from: X.Maj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4731Maj {
    public 0Iz A00;

    public static final 7HZ A00(String str) {
        for (Enum r1 : 7HZ.values()) {
            if (str != null && AbstractC1601L6u.A1a(r1, str)) {
                return r1;
            }
        }
        return 7HZ.A11;
    }

    public void A01(String str) {
        0K2 r2 = this.A00.A5Z("messenger_ai_home_screen_shown");
        if (r2.isSampled()) {
            r2.A7P("is_bloks", 001.A0L());
            AbstractC1601L6u.A1M(A00(str), r2);
        }
    }

    public void A02(String str, String str2, String str3, Integer num, String str4) {
        csz.A0q(str2, 2);
        0K2 r2 = this.A00.A5Z("messenger_ai_home_agent_click");
        if (r2.isSampled()) {
            AbstractC1603L6w.A1C(r2, num != null ? 18m.A0d(num) : null, str2, str);
            4HW.A1L(r2, "screen_type", 2);
            r2.A7o(MH9.JTBD, "section_name");
            r2.A9w("extra_section_name", str3);
            Fv3.A1J(A00(str4), r2);
            r2.A7o(JGj.A02, "agent_creation_type");
            r2.A7P("is_bloks", false);
            r2.EAs();
        }
    }

    public void A03(String str, String str2, String str3, Integer num, String str4) {
        csz.A0q(str2, 2);
        0K2 r2 = this.A00.A5Z("messenger_ai_home_agent_impression");
        if (r2.isSampled()) {
            AbstractC1603L6w.A1C(r2, num != null ? 18m.A0d(num) : null, str2, str);
            4HW.A1L(r2, "screen_type", 2);
            r2.A7o(MH9.JTBD, "section_name");
            r2.A9w("extra_section_name", str3);
            Fv3.A1J(A00(str4), r2);
            r2.A7o(JGj.A02, "agent_creation_type");
            r2.A7P("is_bloks", false);
            r2.EAs();
        }
    }
}
