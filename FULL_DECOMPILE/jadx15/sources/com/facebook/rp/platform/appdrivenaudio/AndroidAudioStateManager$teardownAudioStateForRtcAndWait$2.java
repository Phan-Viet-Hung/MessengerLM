package com.facebook.rp.platform.appdrivenaudio;

import X.04M;
import X.18k;
import X.1HI;
import X.1HQ;
import X.4HW;
import X.5Bx;
import X.5zU;
import X.7Bt;
import X.C5302Mlx;
import X.RunnableC6341NBq;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.rp.platform.appdrivenaudio.AndroidAudioStateManager$teardownAudioStateForRtcAndWait$2", f = "AndroidAudioStateManager.kt", l = {592}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class AndroidAudioStateManager$teardownAudioStateForRtcAndWait$2 extends Vuz implements fum {
    public final /* synthetic */ String $localCallId;
    public final /* synthetic */ boolean $playEndEarcon;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ C5302Mlx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidAudioStateManager$teardownAudioStateForRtcAndWait$2(C5302Mlx c5302Mlx, String str, 5Bx r4, boolean z) {
        super(2, r4);
        this.this$0 = c5302Mlx;
        this.$localCallId = str;
        this.$playEndEarcon = z;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        AndroidAudioStateManager$teardownAudioStateForRtcAndWait$2 androidAudioStateManager$teardownAudioStateForRtcAndWait$2 = new AndroidAudioStateManager$teardownAudioStateForRtcAndWait$2(this.this$0, this.$localCallId, r6, this.$playEndEarcon);
        androidAudioStateManager$teardownAudioStateForRtcAndWait$2.L$0 = obj;
        return androidAudioStateManager$teardownAudioStateForRtcAndWait$2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        5zU r7 = (5zU) this.L$0;
        1HI r2 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            C5302Mlx c5302Mlx = this.this$0;
            String str = this.$localCallId;
            boolean z = this.$playEndEarcon;
            this.L$0 = r7;
            this.L$1 = c5302Mlx;
            this.L$2 = str;
            this.Z$0 = z;
            this.label = 1;
            1HQ r6 = 7Bt.A17(this, 1);
            try {
                c5302Mlx.A04.execute(new RunnableC6341NBq(c5302Mlx, str, r6, r7, z));
            } catch (RejectedExecutionException e) {
                r6.resumeWith(4HW.A1C(e));
            }
            if (r6.A0F() == r2) {
                return r2;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }
}
