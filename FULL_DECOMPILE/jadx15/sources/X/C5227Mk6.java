package X;

/* JADX INFO: renamed from: X.Mk6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5227Mk6 {
    public final 0Iz A00;
    public final 7HZ A01;
    public final String A02;
    public final boolean A03;
    public final InterfaceC6707NSb A04;

    public C5227Mk6(7HZ r2, InterfaceC6707NSb interfaceC6707NSb, String str, boolean z) {
        csz.A0n(interfaceC6707NSb);
        csz.A0g(r2);
        this.A04 = interfaceC6707NSb;
        this.A03 = z;
        this.A01 = r2;
        this.A02 = str != null ? QJX.A0o(str, str, ':') : null;
        this.A00 = 4ac.A00(interfaceC6707NSb);
    }

    public static final void A00(C5227Mk6 c5227Mk6, Boolean bool, Integer num, Integer num2, String str, String str2, int i, int i2) {
        0K2 r2 = c5227Mk6.A00.A5Z("messenger_topic_subscriptions");
        if (r2.isSampled()) {
            4HW.A1L(r2, "action_type", i2);
            4HW.A1L(r2, "view_name", i);
            Fv3.A1J(c5227Mk6.A01, r2);
            Fv6.A1A(r2, c5227Mk6.A03);
            r2.A9w("thread_session_id", (String) null);
            String str3 = c5227Mk6.A02;
            if (str3 != null) {
                r2.A9w("thread_id", str3);
            }
            if (str != null) {
                r2.A9w("subscription_id", str);
            }
            if (bool != null) {
                r2.A7P("has_sources", bool);
            }
            if (num != null) {
                r2.A8Y("source_count", 18m.A0d(num));
            }
            if (num2 != null) {
                r2.A8Y("source_index", 18m.A0d(num2));
            }
            if (str2 != null) {
                r2.A9w("feedback_action", str2);
            }
            r2.EAs();
        }
    }

    public static final void A01(C5227Mk6 c5227Mk6, Integer num, String str, String str2, String str3, int i, int i2) {
        0K2 r2 = c5227Mk6.A00.A5Z("messenger_topic_subscriptions");
        if (r2.isSampled()) {
            4HW.A1L(r2, "action_type", i2);
            4HW.A1L(r2, "view_name", i);
            Fv3.A1J(c5227Mk6.A01, r2);
            Fv6.A1A(r2, c5227Mk6.A03);
            r2.A9w("thread_session_id", (String) null);
            String str4 = c5227Mk6.A02;
            if (str4 != null) {
                r2.A9w("thread_id", str4);
            }
            if (str != null) {
                r2.A9w("subscription_id", str);
            }
            if (num != null) {
                r2.A8Y("topic_count", 18m.A0d(num));
            }
            if (str2 != null) {
                r2.A9w("cadence", str2);
            }
            if (str3 != null) {
                r2.A9w("selected_item", str3);
            }
            r2.EAs();
        }
    }

    public final void A02(String str, Integer num, int i, String str2) {
        A01(this, null, str, str2, MUR.A00(num), i, 12);
    }
}
