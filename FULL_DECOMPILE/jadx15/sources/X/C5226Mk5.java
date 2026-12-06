package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: X.Mk5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5226Mk5 {
    public final 1PK A00 = ANS.A0I();
    public final 5ly A01 = (5ly) 195.A02(98579);
    public final Set A02 = 4HW.A18();

    private final void A00(EnumC4236MHl enumC4236MHl, EnumC4232MHh enumC4232MHh, EnumC4233MHi enumC4233MHi, FbUserSession fbUserSession, ThreadKey threadKey, Long l, Long l2) {
        2Or r2 = new 2Or(1Nf.A00(fbUserSession).A5Z(4HV.A00(152)), 175);
        5iX r4 = 5ga.A00(threadKey);
        if (r4 == null || !((0dB) r2).A00.isSampled()) {
            return;
        }
        r2.A0B(enumC4232MHh, "event");
        r2.A0B(EnumC4224MGz.TASKS, "task_name");
        r2.A0E(18j.A00(221), Long.valueOf(threadKey.A13()));
        r2.A0B(r4, "thread_type");
        r2.A0B(enumC4236MHl, "entrypoint_type");
        r2.A0B(enumC4233MHi, "surface_type");
        r2.A0B((07b) null, "target_area");
        r2.A0G(ANQ.A00(802), (List) null);
        r2.A0B((07b) null, "entity_type");
        r2.A0E("creation_session_id", (Long) null);
        r2.A0E("task_id", l);
        r2.A0E("admin_text_cta_id", l2);
        r2.A0E("session_id", Long.valueOf(18o.A04(this.A00.A01)));
        r2.A0B((07b) null, "action_label");
        r2.EAs();
    }

    public static final void A01(EnumC4236MHl enumC4236MHl, EnumC4233MHi enumC4233MHi, FbUserSession fbUserSession, ThreadKey threadKey, C5226Mk5 c5226Mk5, Long l, Long l2) {
        csz.A0n(fbUserSession);
        csz.A0o(threadKey);
        c5226Mk5.A00(enumC4236MHl, EnumC4232MHh.AI_TASK_CLICK, enumC4233MHi, fbUserSession, threadKey, l, l2);
    }

    public final void A02(EnumC4236MHl enumC4236MHl, EnumC4233MHi enumC4233MHi, FbUserSession fbUserSession, ThreadKey threadKey, Long l, Long l2, String str) {
        csz.A0o(threadKey);
        5ly r3 = this.A01;
        String strA0W = 18n.A0W(":", str, 18m.A0m(r3.A04));
        Set set = this.A02;
        if (set.contains(strA0W)) {
            return;
        }
        A00(enumC4236MHl, EnumC4232MHh.AI_TASK_IMPRESSION, enumC4233MHi, fbUserSession, threadKey, l, l2);
        set.add(18n.A0W(":", str, 18m.A0m(r3.A04)));
    }
}
