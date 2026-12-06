package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.photobucket.share.ShareMomentViewModel;
import com.google.common.collect.ImmutableList;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.photobucket.share.ShareMomentViewModel", f = "ShareMomentViewModel.kt", l = {786}, m = "processNullStateResults", v = TonePalette.NEUTRAL_VARIANT)
public final class Ke4 extends 5zr {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareMomentViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ke4(ShareMomentViewModel shareMomentViewModel, 5Bx r2) {
        super(r2);
        this.this$0 = shareMomentViewModel;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ShareMomentViewModel.A05(this.this$0, (ImmutableList) null, this);
    }
}
