package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.rtc.interfaces.CallSurfaceLoggingParams;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlB extends Vuw implements Function0 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isVideoCall;
    public final /* synthetic */ Function0 $onCallConfirmed;
    public final /* synthetic */ String $pageId;
    public final /* synthetic */ String $rtcTrigger;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ String $userId;
    public final /* synthetic */ K5D this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlB(Context context, FbUserSession fbUserSession, K5D k5d, ThreadKey threadKey, String str, String str2, String str3, Function0 function0, boolean z) {
        super(0);
        this.$onCallConfirmed = function0;
        this.this$0 = k5d;
        this.$fbUserSession = fbUserSession;
        this.$pageId = str;
        this.$userId = str2;
        this.$isVideoCall = z;
        this.$context = context;
        this.$threadKey = threadKey;
        this.$rtcTrigger = str3;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0083  */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        Function0 function0 = this.$onCallConfirmed;
        if (function0 != null) {
            function0.invoke();
        }
        FbUserSession fbUserSession = this.$fbUserSession;
        String str = this.$pageId;
        String str2 = this.$userId;
        String strValueOf = String.valueOf(this.$isVideoCall);
        0K2 r3 = 1Nf.A00(fbUserSession).A5Z(18j.A00(1653));
        if (r3.isSampled()) {
            try {
                HashMap mapA12 = 001.A12();
                mapA12.put("is_video_call", strValueOf);
                18n.A0z(r3, str);
                r3.A8Y("user_id", 18l.A0Z(str2));
                r3.A8a("extra_info", mapA12);
                r3.EAs();
            } catch (NumberFormatException e) {
                0sS.A0K("BizRtcCallCTAUtil", 000.A00(303), new Object[]{str, str2, e.getMessage()});
            }
        }
        boolean z2 = this.$isVideoCall;
        K5D k5d = this.this$0;
        FbUserSession fbUserSession2 = this.$fbUserSession;
        Context context = this.$context;
        ThreadKey threadKey = this.$threadKey;
        if (z2) {
            CallSurfaceLoggingParams callSurfaceLoggingParams = new CallSurfaceLoggingParams("Thread", "titlebar_video_call", (String) null);
            if (!1WZ.A00(context)) {
                z = 1yw.A00(context);
            }
            String strA03 = ((Hro) 19I.A0F(k5d.A02)).A03(fbUserSession2, threadKey, z, false);
            7o0 r5 = (7o0) 1DJ.A06(fbUserSession2, 98909);
            long j = threadKey.A02;
            r5.A0F(context, fbUserSession2, new 5QO(threadKey, callSurfaceLoggingParams, 18l.A0f(), strA03, (String) null, 4HV.A00(59), (String) null, (String) null, j, true, true, false, false));
            ((1ZV) 195.A02(16619)).A08();
            19I.A0H(k5d.A01);
            BHO.A00(fbUserSession2, (NavigationTrigger) null, j, false, true);
        } else {
            K5D.A01(context, fbUserSession2, threadKey, this.$rtcTrigger);
        }
        return Unit.INSTANCE;
    }
}
