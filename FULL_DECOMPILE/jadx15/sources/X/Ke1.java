package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.rp.platform.ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.rp.platform.ui.participant.video.surfaceview.SurfaceViewVideoViewController", f = "SurfaceViewVideoViewController.kt", l = {373, 383, 391, 399}, m = "cleanUpFailedAsyncStart", v = TonePalette.NEUTRAL_VARIANT)
public final class Ke1 extends 5zr {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public boolean Z$1;
    public boolean Z$2;
    public boolean Z$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SurfaceViewVideoViewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ke1(SurfaceViewVideoViewController surfaceViewVideoViewController, 5Bx r2) {
        super(r2);
        this.this$0 = surfaceViewVideoViewController;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SurfaceViewVideoViewController.A01((IoM) null, this.this$0, (String) null, (Throwable) null, this, false, false, false, false);
    }
}
