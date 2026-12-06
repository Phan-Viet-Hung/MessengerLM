package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rtc.interfaces.CallSurfaceLoggingParams;
import com.facebook.user.model.UserKey;

/* JADX INFO: renamed from: X.Kcy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0403Kcy implements Runnable {
    public static final String __redex_internal_original_name = "AbstractRtcCtaHandler$startCall$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ Jtx A05;
    public final /* synthetic */ 7o0 A06;

    public RunnableC0403Kcy(View view, FbUserSession fbUserSession, Message message, ThreadKey threadKey, Jtx jtx, 7o0 r6, long j) {
        this.A06 = r6;
        this.A02 = fbUserSession;
        this.A01 = view;
        this.A05 = jtx;
        this.A04 = threadKey;
        this.A00 = j;
        this.A03 = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ParticipantInfo participantInfo;
        UserKey userKey;
        7o0 r3 = this.A06;
        FbUserSession fbUserSession = this.A02;
        Context contextA08 = 18l.A08(this.A01);
        Jtx jtx = this.A05;
        boolean zA02 = jtx.A02();
        ThreadKey threadKey = this.A04;
        long j = this.A00;
        Message message = this.A03;
        r3.A0F(contextA08, fbUserSession, new 5QO(threadKey, (CallSurfaceLoggingParams) null, 18l.A0f(), jtx.A00(String.valueOf(j).equals((message == null || (participantInfo = message.A0U) == null || (userKey = participantInfo.A0F) == null) ? null : userKey.id)), (String) null, "admin_message", (String) null, (String) null, j, zA02, true, false, false));
    }
}
