package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.aibot.nullstate.network.AISuggestedPromptsFetcher;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.msys.thread.aibot.nullstate.network.AISuggestedPromptsFetcher", f = "AiSuggestedPromptsFetcher.kt", l = {49}, m = "fetchSuggestedPrompts", v = TonePalette.NEUTRAL_VARIANT)
public final class Ke3 extends 5zr {
    public int I$0;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AISuggestedPromptsFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ke3(AISuggestedPromptsFetcher aISuggestedPromptsFetcher, 5Bx r2) {
        super(r2);
        this.this$0 = aISuggestedPromptsFetcher;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A00((FbUserSession) null, (Integer) null, this, 0);
    }
}
