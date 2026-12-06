package com.meta.metaai.aistudio.immersivethread.videoplayer;

import X.0sS;
import X.4sK;
import X.5dA;
import X.7Ce;
import X.C4292MJp;
import java.io.IOException;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImmersiveVideoPlayerView$setMediaFromFileDescriptor$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ C4292MJp $mediaFileDescriptor$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImmersiveVideoPlayerView$setMediaFromFileDescriptor$$inlined$CoroutineExceptionHandler$1(7Ce r1, C4292MJp c4292MJp) {
        super(r1);
        this.$mediaFileDescriptor$inlined = c4292MJp;
    }

    public void handleException(4sK r3, Throwable th) throws IOException {
        0sS.A0H("ImmersiveVideoPlayerView", th.getMessage(), th);
        C4292MJp c4292MJp = this.$mediaFileDescriptor$inlined;
        if (c4292MJp != null) {
            c4292MJp.A00.close();
        }
    }
}
