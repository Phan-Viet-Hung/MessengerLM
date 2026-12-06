package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController", f = "MessengerMetaAiRealTimeSessionController.kt", l = {285}, m = "startSession", v = TonePalette.NEUTRAL_VARIANT)
public final class NGK extends 5zr {
    public int I$0;
    public int I$1;
    public long J$0;
    public long J$1;
    public long J$2;
    public long J$3;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MessengerMetaAiRealTimeSessionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGK(MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController, 5Bx r2) {
        super(r2);
        this.this$0 = messengerMetaAiRealTimeSessionController;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Fwi(null, this);
    }
}
