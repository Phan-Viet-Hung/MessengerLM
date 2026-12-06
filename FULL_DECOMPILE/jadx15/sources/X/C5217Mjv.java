package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mjv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5217Mjv {
    public static final C5217Mjv A00 = new C5217Mjv();

    public static final void A00(FbUserSession fbUserSession, ThreadKey threadKey, Function1 function1) {
        csz.A0o(fbUserSession);
        csz.A0f(threadKey);
        if (!threadKey.A1G()) {
            function1.invoke(4HW.A10(threadKey));
            return;
        }
        4uo r2 = HqD.A0S();
        4uo.A00(2Oy.A00, fbUserSession, CallerContext.A0A("AiTaskBottomSheetLauncher"), r2, threadKey).A03(new HIl(function1, 2));
    }

    @NeverInline
    public final void A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, NT7 nt7, NT8 nt8, MCN mcn, String str, String str2) {
        HqD.A1P(context, fbUserSession, threadKey, str2);
        A00(fbUserSession, threadKey, new NOX(mcn, nt8, fbUserSession, context, threadKey, nt7, str2, str, 5));
    }
}
