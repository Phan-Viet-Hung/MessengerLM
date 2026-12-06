package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.photobucket.upload.PhotoBucketMediaSendService;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.photobucket.upload.PhotoBucketMediaSendService", f = "PhotoBucketMediaSendService.kt", l = {112, 125}, m = "uploadPhotosToMoment", v = TonePalette.NEUTRAL_VARIANT)
public final class Ke8 extends 5zr {
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public int I$5;
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PhotoBucketMediaSendService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ke8(PhotoBucketMediaSendService photoBucketMediaSendService, 5Bx r2) {
        super(r2);
        this.this$0 = photoBucketMediaSendService;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A00((Context) null, (String) null, (List) null, this, 0L, 0L);
    }
}
