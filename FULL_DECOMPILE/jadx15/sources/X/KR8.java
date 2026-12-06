package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KR8 implements Q9h {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ Blj A05;
    public final /* synthetic */ Function0 A06;

    public KR8(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadKey threadKey2, Blj blj, Function0 function0, long j) {
        this.A06 = function0;
        this.A05 = blj;
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A04 = threadKey;
        this.A00 = j;
        this.A03 = threadKey2;
    }

    public final void onClick(View view) {
        csz.A0n(view);
        this.A06.invoke();
        FbUserSession fbUserSession = this.A02;
        ThreadKey threadKey = this.A04;
        long j = this.A00;
        ThreadKey threadKey2 = this.A03;
        String strA0f = 18l.A0f();
        K3q k3qA0k = Fv7.A0k();
        190.A03(115227);
        B2t.A01(view);
        5KX r13 = 2C2.A00(view);
        String strValueOf = String.valueOf(j);
        HqJ.A03(fbUserSession, r13, JF3.A0E, threadKey, strValueOf, strA0f);
        k3qA0k.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, 18m.A0j(threadKey2), strValueOf, 18m.A0j(threadKey), (String) null, "invite_button", "thread_view", "render_direct_invite_sheet", (String) null, (String) null, 39C.A03("search_session_id", strA0f)));
    }
}
