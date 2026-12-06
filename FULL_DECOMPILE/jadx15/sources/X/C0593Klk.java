package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0593Klk extends Vuw implements Function1 {
    public final /* synthetic */ 19I $androidThreadUtil$delegate;
    public final /* synthetic */ 4tn $bizRtcThreadUtil;
    public final /* synthetic */ Message $message;
    public final /* synthetic */ long $otherUserId;
    public final /* synthetic */ String $pageId;
    public final /* synthetic */ 19I $rtcLauncher$delegate;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ String $userId;
    public final /* synthetic */ View $view;
    public final /* synthetic */ Jtx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0593Klk(View view, 19I r3, 19I r4, 4tn r5, Message message, ThreadKey threadKey, Jtx jtx, String str, String str2, long j) {
        super(1);
        this.this$0 = jtx;
        this.$pageId = str;
        this.$userId = str2;
        this.$view = view;
        this.$bizRtcThreadUtil = r5;
        this.$threadKey = threadKey;
        this.$otherUserId = j;
        this.$message = message;
        this.$androidThreadUtil$delegate = r3;
        this.$rtcLauncher$delegate = r4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Jtx jtx = this.this$0;
        String str = this.$pageId;
        String str2 = this.$userId;
        String strValueOf = String.valueOf(jtx.A02());
        0K2 r3 = 1Nf.A00(jtx.A00).A5Z(18j.A00(1655));
        if (r3.isSampled()) {
            try {
                HashMap mapA12 = 001.A12();
                mapA12.put("is_video_call", strValueOf);
                18n.A0z(r3, str);
                r3.A8Y("user_id", 18l.A0Z(str2));
                r3.A8a("extra_info", mapA12);
                r3.EAs();
            } catch (NumberFormatException e) {
                0sS.A0K("AbstractRtcCtaHandler", 000.A00(303), new Object[]{str, str2, e.getMessage()});
            }
        }
        Jtx jtx2 = this.this$0;
        FbUserSession fbUserSession = jtx2.A00;
        1Cz r1 = 19I.A06(this.$androidThreadUtil$delegate);
        7o0 r8 = (7o0) 19I.A0F(this.$rtcLauncher$delegate);
        View view = this.$view;
        ThreadKey threadKey = this.$threadKey;
        long j = this.$otherUserId;
        Message message = this.$message;
        if (threadKey != null) {
            r1.A05(new RunnableC0403Kcy(view, fbUserSession, message, threadKey, jtx2, r8, j));
        }
        return Unit.INSTANCE;
    }
}
