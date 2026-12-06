package com.facebook.presence.status.common.bubble;

import X.18k;
import X.5Bx;
import X.C3563Lv6;
import X.C5292Mlm;
import X.Vuz;
import X.fum;
import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.presence.status.common.bubble.StatusBubbleAudioPlaybackComponent$render$3", f = "StatusBubbleAudioPlaybackComponent.kt", l = {77, 79}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class StatusBubbleAudioPlaybackComponent$render$3 extends Vuz implements fum {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C5292Mlm $viewModel;
    public int I$0;
    public int I$1;
    public long J$0;
    public long J$1;
    public Object L$0;
    public int label;
    public final /* synthetic */ C3563Lv6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBubbleAudioPlaybackComponent$render$3(Context context, C3563Lv6 c3563Lv6, C5292Mlm c5292Mlm, 5Bx r5) {
        super(2, r5);
        this.this$0 = c3563Lv6;
        this.$viewModel = c5292Mlm;
        this.$context = context;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        return new StatusBubbleAudioPlaybackComponent$render$3(this.$context, this.this$0, this.$viewModel, r6);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r3 < r5) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008a, code lost:
    
        if (r10.A0C != null) goto L37;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00a9 -> B:7:0x001c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) throws X.0Up {
        /*
            r15 = this;
            r2 = r16
            X.1HI r8 = X.1HI.A02
            r12 = r15
            int r0 = r15.label
            r7 = 2
            r6 = 1
            if (r0 == 0) goto L6c
            if (r0 == r6) goto L3e
            if (r0 != r7) goto Lac
            int r5 = r15.I$1
            int r3 = r15.I$0
            long r13 = r15.J$0
            java.lang.Object r4 = r15.L$0
            long[] r4 = (long[]) r4
            X.04M.A01(r2)
        L1c:
            com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel r2 = (com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel) r2
            if (r2 == 0) goto L25
            X.Mlm r0 = r15.$viewModel
            r0.A07(r2)
        L25:
            int r3 = r3 + 1
            if (r3 >= r5) goto L8c
        L29:
            r0 = r4[r3]
            r15.L$0 = r4
            r15.J$0 = r13
            r15.I$0 = r3
            r15.I$1 = r5
            r15.J$1 = r0
            r15.label = r6
            java.lang.Object r2 = X.1yl.A01(r15, r0)
            if (r2 != r8) goto L4d
            return r8
        L3e:
            long r0 = r15.J$1
            int r5 = r15.I$1
            int r3 = r15.I$0
            long r13 = r15.J$0
            java.lang.Object r4 = r15.L$0
            long[] r4 = (long[]) r4
            X.04M.A01(r2)
        L4d:
            X.Mlm r10 = r15.$viewModel
            com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel r11 = r10.A05
            if (r11 != 0) goto L55
            com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel r11 = r10.A04
        L55:
            com.facebook.presence.status.data.model.StatusAudioAssetStatus r9 = r11.A00
            X.MS1 r2 = X.MS1.$redex_init_class
            int r9 = r9.ordinal()
            if (r9 == r6) goto L8f
            r2 = 0
            if (r9 == r2) goto L88
            if (r9 == r7) goto L84
            r0 = 3
            if (r9 == r0) goto L8c
            X.0Up r0 = X.18k.A1A()
            throw r0
        L6c:
            X.04M.A01(r2)
            X.Lv6 r0 = r15.this$0
            java.lang.Long r0 = r0.A04
            if (r0 == 0) goto L8c
            long r13 = r0.longValue()
            r1 = 0
            int r0 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r0 <= 0) goto L8c
            long[] r4 = X.C3563Lv6.A0A
            r5 = 5
            r3 = 0
            goto L29
        L84:
            java.lang.String r2 = r11.A04
            if (r2 != 0) goto L8c
        L88:
            X.02y r2 = r10.A0C
            if (r2 == 0) goto L8f
        L8c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L8f:
            com.facebook.presence.status.common.bubble.StatusAudioRefetcher r9 = com.facebook.presence.status.common.bubble.StatusAudioRefetcher.A00
            X.Lv6 r2 = r15.this$0
            com.facebook.auth.usersession.FbUserSession r10 = r2.A00
            com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel r2 = r2.A02
            java.lang.String r11 = r2.A02
            r15.L$0 = r4
            r15.J$0 = r13
            r15.I$0 = r3
            r15.I$1 = r5
            r15.J$1 = r0
            r15.label = r7
            java.lang.Object r2 = r9.A00(r10, r11, r12, r13)
            if (r2 != r8) goto L1c
            return r8
        Lac:
            java.lang.IllegalStateException r0 = X.18k.A0i()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.presence.status.common.bubble.StatusBubbleAudioPlaybackComponent$render$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
