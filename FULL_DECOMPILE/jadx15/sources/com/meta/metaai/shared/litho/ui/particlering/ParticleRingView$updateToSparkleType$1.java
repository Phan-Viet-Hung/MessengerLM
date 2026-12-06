package com.meta.metaai.shared.litho.ui.particlering;

import X.18k;
import X.5Bx;
import X.C1710LBa;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.shared.litho.ui.particlering.ParticleRingView$updateToSparkleType$1", f = "ParticleRingView.kt", l = {217}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class ParticleRingView$updateToSparkleType$1 extends Vuz implements fum {
    public final /* synthetic */ int $activeEndPosition;
    public final /* synthetic */ int $activeStartPosition;
    public final /* synthetic */ long $duration;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public int I$5;
    public int I$6;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ C1710LBa this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticleRingView$updateToSparkleType$1(C1710LBa c1710LBa, 5Bx r3, int i, int i2, long j) {
        super(2, r3);
        this.this$0 = c1710LBa;
        this.$activeStartPosition = i;
        this.$activeEndPosition = i2;
        this.$duration = j;
    }

    public final 5Bx create(Object obj, 5Bx r9) {
        return new ParticleRingView$updateToSparkleType$1(this.this$0, r9, this.$activeStartPosition, this.$activeEndPosition, this.$duration);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x005d -> B:6:0x0022). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            X.1HI r12 = X.1HI.A02
            r13 = r18
            int r0 = r13.label
            r11 = 1
            if (r0 == 0) goto L60
            if (r0 != r11) goto L74
            int r2 = r13.I$4
            int r7 = r13.I$3
            int r10 = r13.I$2
            long r3 = r13.J$0
            int r5 = r13.I$1
            int r6 = r13.I$0
            java.lang.Object r9 = r13.L$1
            X.LBa r9 = (X.C1710LBa) r9
            java.lang.Object r8 = r13.L$0
            android.graphics.PointF[] r8 = (android.graphics.PointF[]) r8
            X.04M.A01(r19)
        L22:
            int r7 = r7 + 1
            r15 = r10
        L25:
            if (r7 >= r2) goto L71
            r1 = r8[r7]
            int r10 = r15 + 1
            android.graphics.PointF[] r0 = r9.A0G
            int r0 = r0.length
            int r0 = r0 - r11
            boolean r14 = X.002.A0q(r15, r0)
            X.C1710LBa.A01(r1, r9, r6, r5, r14)
            android.graphics.PointF[] r0 = r9.A0G
            int r0 = r0.length
            long r0 = (long) r0
            long r16 = r3 / r0
            r13.L$0 = r8
            r13.L$1 = r9
            r0 = 0
            r13.L$2 = r0
            r13.L$3 = r0
            r13.I$0 = r6
            r13.I$1 = r5
            r13.J$0 = r3
            r13.I$2 = r10
            r13.I$3 = r7
            r13.I$4 = r2
            r13.I$5 = r15
            r13.I$6 = r14
            r13.label = r11
            r0 = r16
            java.lang.Object r0 = X.1yl.A01(r13, r0)
            if (r0 != r12) goto L22
            return r12
        L60:
            X.04M.A01(r19)
            X.LBa r9 = r13.this$0
            android.graphics.PointF[] r8 = r9.A0G
            int r6 = r13.$activeStartPosition
            int r5 = r13.$activeEndPosition
            long r3 = r13.$duration
            int r2 = r8.length
            r7 = 0
            r15 = 0
            goto L25
        L71:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L74:
            java.lang.IllegalStateException r0 = X.18k.A0i()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.meta.metaai.shared.litho.ui.particlering.ParticleRingView$updateToSparkleType$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
