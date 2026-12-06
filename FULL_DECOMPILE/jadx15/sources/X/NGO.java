package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.dropin.repository.DropInRepository;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.dropin.repository.DropInRepository", f = "DropInRepository.kt", l = {284, 299, 347}, m = "generateDropIn", v = TonePalette.NEUTRAL_VARIANT)
public final class NGO extends 5zr {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DropInRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGO(DropInRepository dropInRepository, 5Bx r2) {
        super(r2);
        this.this$0 = dropInRepository;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A02(null, null, null, this);
    }
}
