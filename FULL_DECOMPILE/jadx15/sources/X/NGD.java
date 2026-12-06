package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession", f = "MetaAiRsysSdkRealTimeSession.kt", l = {1069, 1083}, m = "endCallAndWait", v = TonePalette.NEUTRAL_VARIANT)
public final class NGD extends 5zr {
    public int I$0;
    public Object L$0;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MetaAiRsysSdkRealTimeSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGD(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, 5Bx r2) {
        super(r2);
        this.this$0 = metaAiRsysSdkRealTimeSession;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MetaAiRsysSdkRealTimeSession.A01(this.this$0, null, this, 0, false);
    }
}
