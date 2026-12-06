package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Ml4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5277Ml4 {
    public EnumC4242MHr A00 = EnumC4242MHr.A07;

    public static final void A00(EnumC4244MHt enumC4244MHt, FbUserSession fbUserSession, C5277Ml4 c5277Ml4, String str, String str2) {
        0K2 r2 = 1Nf.A00(fbUserSession).A5Z("meta_ai_memu_onboarding");
        if (r2.isSampled()) {
            r2.A7o(enumC4244MHt, "event_type");
            Fv3.A1J(c5277Ml4.A00, r2);
            r2.A9w("surface_session_id", str);
            r2.A9w("thread_type", 2Mq.A05.toString());
            r2.A8a("app_context_data", str2 != null ? 39C.A03("memu_in_feed_ify_session_id", str2) : null);
            r2.EAs();
        }
    }

    public static final void A01(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        2Mq r0;
        0K2 r2 = 18l.A0G(fbUserSession).A5Z("meta_ai_memu_onboarding");
        if (r2.isSampled()) {
            r2.A7o(EnumC4244MHt.A0c, "event_type");
            Fv3.A1J(EnumC4242MHr.A08, r2);
            r2.A9w("surface_session_id", str);
            r2.A9w("thread_type", (threadKey == null || (r0 = threadKey.A07) == null) ? null : r0.toString());
            r2.EAs();
        }
    }

    public static final void A02(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        2Mq r0;
        0K2 r2 = 1Nf.A00(fbUserSession).A5Z("meta_ai_memu_onboarding");
        if (r2.isSampled()) {
            r2.A7o(EnumC4244MHt.A0d, "event_type");
            Fv3.A1J(EnumC4242MHr.A08, r2);
            r2.A9w("surface_session_id", str);
            r2.A9w("thread_type", (threadKey == null || (r0 = threadKey.A07) == null) ? null : r0.toString());
            r2.EAs();
        }
    }
}
