package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MYq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4668MYq {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 0YG A01;
    public final /* synthetic */ 7HZ A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ 19I A04;
    public final /* synthetic */ 1x5 A05;
    public final /* synthetic */ FOAMessagingAiVoiceLogger A06;
    public final /* synthetic */ Function1 A07;
    public final /* synthetic */ boolean A08;

    public C4668MYq(Context context, 0YG r2, 7HZ r3, FbUserSession fbUserSession, 19I r5, 1x5 r6, FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger, Function1 function1, boolean z) {
        this.A06 = fOAMessagingAiVoiceLogger;
        this.A03 = fbUserSession;
        this.A02 = r3;
        this.A05 = r6;
        this.A00 = context;
        this.A01 = r2;
        this.A07 = function1;
        this.A04 = r5;
        this.A08 = z;
    }
}
