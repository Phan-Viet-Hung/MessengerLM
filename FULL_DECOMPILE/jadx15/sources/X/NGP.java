package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.imagine.service.ImagineNetworkService", f = "ImagineNetworkService.kt", l = {523}, m = "editImage", v = TonePalette.NEUTRAL_VARIANT)
public final class NGP extends 5zr {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImagineNetworkService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGP(ImagineNetworkService imagineNetworkService, 5Bx r2) {
        super(r2);
        this.this$0 = imagineNetworkService;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A0D(null, null, null, this, false, false);
    }
}
