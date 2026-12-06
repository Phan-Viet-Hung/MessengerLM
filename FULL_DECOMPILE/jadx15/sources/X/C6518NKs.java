package X;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6518NKs extends Vuw implements Function0 {
    public final /* synthetic */ float $cornerRadiusPx;
    public final /* synthetic */ 2Vu $decodedPreview;
    public final /* synthetic */ String $previewPayload;
    public final /* synthetic */ C3591LvY this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6518NKs(2Vu r2, C3591LvY c3591LvY, String str, float f) {
        super(0);
        this.$previewPayload = str;
        this.this$0 = c3591LvY;
        this.$decodedPreview = r2;
        this.$cornerRadiusPx = f;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        1xf r8 = new 1xf();
        String str = this.$previewPayload;
        2OD r2 = null;
        if (str != null) {
            C3591LvY c3591LvY = this.this$0;
            2Vu r5 = this.$decodedPreview;
            float f = this.$cornerRadiusPx;
            try {
                Bvb bvb = (Bvb) 195.A02(65867);
                r2 = Bvb.A00(c3591LvY.A03, bvb, str, bvb.A02, 1.0f);
                1JE.A0G(new Mz6(r5, c3591LvY, str, r8, f), r2, (Executor) 195.A02(16434));
            } catch (Exception e) {
                C3591LvY.A03(e);
            }
        }
        return Fv3.A0K(new Fy1(r2, r8, 149));
    }
}
