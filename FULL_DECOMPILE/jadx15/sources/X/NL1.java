package X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NL1 extends Vuw implements Function0 {
    public final /* synthetic */ float $baselineEccentricity;
    public final /* synthetic */ Canvas $canvas;
    public final /* synthetic */ float $centerX;
    public final /* synthetic */ float $centerY;
    public final /* synthetic */ AbstractC1711LBd this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NL1(Canvas canvas, AbstractC1711LBd abstractC1711LBd, float f, float f2, float f3) {
        super(0);
        this.$canvas = canvas;
        this.$centerX = f;
        this.$centerY = f2;
        this.this$0 = abstractC1711LBd;
        this.$baselineEccentricity = f3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        this.$canvas.translate(this.$centerX, this.$centerY);
        Canvas canvas = this.$canvas;
        AbstractC1711LBd abstractC1711LBd = this.this$0;
        int[] iArr = AbstractC1711LBd.A0d;
        float f = abstractC1711LBd.A00;
        canvas.scale(f, f, 0.0f, 0.0f);
        this.$canvas.clipOutPath(this.this$0.A0L);
        this.this$0.A0H.setScale(2.3f, 2.3f, 0.0f, 0.0f);
        this.this$0.A0H.preTranslate(-50.0f, -50.0f);
        AbstractC1711LBd abstractC1711LBd2 = this.this$0;
        LinearGradient linearGradient = abstractC1711LBd2.A0G;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(abstractC1711LBd2.A0H);
        }
        AbstractC1711LBd abstractC1711LBd3 = this.this$0;
        abstractC1711LBd3.A0J.setShader(abstractC1711LBd3.A0G);
        Canvas canvas2 = this.$canvas;
        AbstractC1711LBd.A01(canvas2, new NMG(canvas2, this.this$0, this.$baselineEccentricity, 9));
        Canvas canvas3 = this.$canvas;
        AbstractC1711LBd.A01(canvas3, new NMG(canvas3, this.this$0, this.$baselineEccentricity, 10));
        Canvas canvas4 = this.$canvas;
        AbstractC1711LBd.A01(canvas4, new NMG(canvas4, this.this$0, this.$baselineEccentricity, 11));
        Canvas canvas5 = this.$canvas;
        AbstractC1711LBd.A01(canvas5, new C6570NMs(canvas5, this.this$0, 1));
        Canvas canvas6 = this.$canvas;
        AbstractC1711LBd.A01(canvas6, new C6570NMs(canvas6, this.this$0, 2));
        return Unit.INSTANCE;
    }
}
