package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMa {
    public FbUserSession A00;
    public ThreadKey A01;
    public String A02;
    public String A03;

    public final void A00(String str) {
        0K2 r2 = 1Nf.A00(this.A00).A5Z("messenger_ai_summary_click");
        if (r2.isSampled()) {
            4HW.A1L(r2, "action_type", 0);
            4HW.A1L(r2, "view_name", 113);
            r2.A9w("selected_item", "ai_summary_suggested_reply_single_pill");
            r2.A9w("thread_session_id", this.A03);
            ThreadKey threadKey = this.A01;
            Fv6.A1A(r2, threadKey.A1G());
            Fv3.A1J(7HZ.A0E, r2);
            HqD.A1A(r2, threadKey);
            r2.A7o(7tL.A00(threadKey), "thread_type");
            ANR.A1B(r2, this.A02);
            r2.A9w("prompt_pill_text", str);
            r2.EAs();
        }
    }

    public final void A01(String str) {
        0K2 r2 = 1Nf.A00(this.A00).A5Z("messenger_ai_summary_impression");
        if (r2.isSampled()) {
            String str2 = str != null ? "ai_summary_suggested_reply_single_pill" : "ai_summary_suggested_reply";
            4HW.A1L(r2, "action_type", 1);
            4HW.A1L(r2, "view_name", 113);
            r2.A9w("selected_item", str2);
            r2.A9w("thread_session_id", this.A03);
            ThreadKey threadKey = this.A01;
            Fv6.A1A(r2, threadKey.A1G());
            Fv3.A1J(7HZ.A0E, r2);
            HqD.A1A(r2, threadKey);
            r2.A7o(7tL.A00(threadKey), "thread_type");
            ANR.A1B(r2, this.A02);
            r2.A9w("prompt_pill_text", str);
            r2.EAs();
        }
    }
}
