package X;

import android.os.Bundle;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESemanticSearchBackendImpl;
import com.facebook.rp.platform.ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kf3 extends Vuz implements fum {
    public final int $t = 3;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public Kf3(56H r2, 5Bx r3) {
        super(2, r3);
        this.A05 = r2;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        switch (this.$t) {
            case 0:
                Kf3 kf3 = new Kf3((MobiClawE2EESemanticSearchBackendImpl) this.A05, (List) this.A02, r12);
                kf3.A03 = obj;
                return kf3;
            case TonePalette.NEUTRAL /* 1 */:
                return new Kf3((Bundle) this.A02, (I0k) this.A05, r12, this.A01);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new Kf3((IoM) this.A02, (SurfaceViewVideoViewController) this.A05, r12, (1xf) this.A03, (1xf) this.A04, this.A01);
            default:
                Kf3 kf4 = new Kf3((56H) this.A05, r12);
                kf4.A02 = obj;
                return kf4;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0042  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fd  */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02b0, code lost:
    
        if (r6 == r3) goto L115;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws X.0S4 {
        /*
            Method dump skipped, instruction units count: 812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.Kf3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf3(IoM ioM, SurfaceViewVideoViewController surfaceViewVideoViewController, 5Bx r4, 1xf r5, 1xf r6, long j) {
        super(2, r4);
        this.A05 = surfaceViewVideoViewController;
        this.A03 = r5;
        this.A01 = j;
        this.A02 = ioM;
        this.A04 = r6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf3(Bundle bundle, I0k i0k, 5Bx r4, long j) {
        super(2, r4);
        this.A05 = i0k;
        this.A01 = j;
        this.A02 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf3(MobiClawE2EESemanticSearchBackendImpl mobiClawE2EESemanticSearchBackendImpl, List list, 5Bx r4) {
        super(2, r4);
        this.A05 = mobiClawE2EESemanticSearchBackendImpl;
        this.A02 = list;
    }
}
