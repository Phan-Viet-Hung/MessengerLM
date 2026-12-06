package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseCitationInlineEntitySpanHandler;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.coreux.richresponse.inlineentity.RichResponseCitationInlineEntitySpanHandler", f = "RichResponseCitationInlineEntitySpanHandler.kt", l = {106}, m = "handle", v = TonePalette.NEUTRAL_VARIANT)
public final class NGH extends 5zr {
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RichResponseCitationInlineEntitySpanHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGH(RichResponseCitationInlineEntitySpanHandler richResponseCitationInlineEntitySpanHandler, 5Bx r2) {
        super(r2);
        this.this$0 = richResponseCitationInlineEntitySpanHandler;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A06(null, null, this, 0, 0, 0, 0, 0);
    }
}
