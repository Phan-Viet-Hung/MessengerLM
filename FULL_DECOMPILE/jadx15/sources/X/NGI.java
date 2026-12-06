package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.shared.litho.ui.coreux.map.MetaAIImageMarkerRenderer;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.shared.litho.ui.coreux.map.MetaAIImageMarkerRenderer", f = "MetaAIImageMarkerRenderer.kt", l = {71, 73}, m = "render", v = TonePalette.NEUTRAL_VARIANT)
public final class NGI extends 5zr {
    public float F$0;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MetaAIImageMarkerRenderer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGI(MetaAIImageMarkerRenderer metaAIImageMarkerRenderer, 5Bx r2) {
        super(r2);
        this.this$0 = metaAIImageMarkerRenderer;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A01(null, null, this, 0.0f, 0, false);
    }
}
