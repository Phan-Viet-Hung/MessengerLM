package X;

import android.animation.TimeInterpolator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLZ extends Vuw implements Function0 {
    public final /* synthetic */ long $cornerRadius;
    public final /* synthetic */ int $glimmerColor;
    public final /* synthetic */ L96 $glimmerShape;
    public final /* synthetic */ 02y $opacityPair;
    public final /* synthetic */ InterfaceC7005Nba $theme;
    public final /* synthetic */ NS1 $themeConfig;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3432Lsy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLZ(NS1 ns1, 2Gk r3, L96 l96, InterfaceC7005Nba interfaceC7005Nba, C3432Lsy c3432Lsy, 02y r7, int i, long j) {
        super(0);
        this.$themeConfig = ns1;
        this.$glimmerShape = l96;
        this.this$0 = c3432Lsy;
        this.$glimmerColor = i;
        this.$this_render = r3;
        this.$cornerRadius = j;
        this.$theme = interfaceC7005Nba;
        this.$opacityPair = r7;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        float[] fArr;
        boolean zDwR = this.$themeConfig.DwR();
        L96 l96 = this.$glimmerShape;
        int i = this.this$0.A00;
        int i2 = this.$glimmerColor;
        float fA00 = Fv3.A00(this.$this_render, this.$cornerRadius);
        InterfaceC7005Nba interfaceC7005Nba = this.$theme;
        02y r2 = this.$opacityPair;
        float fFHp = interfaceC7005Nba.FHp((MCQ) r2.first, false);
        float fFHp2 = interfaceC7005Nba.FHp((MCQ) r2.second, false);
        MKS mks = new MKS();
        mks.A01 = fFHp;
        mks.A00 = fFHp2;
        InterfaceC7005Nba interfaceC7005Nba2 = this.$theme;
        02y r3 = this.$opacityPair;
        float fFHp3 = interfaceC7005Nba2.FHp((MCQ) r3.first, true);
        float fFHp4 = interfaceC7005Nba2.FHp((MCQ) r3.second, true);
        MKS mks2 = new MKS();
        mks2.A01 = fFHp3;
        mks2.A00 = fFHp4;
        C3432Lsy c3432Lsy = this.this$0;
        C4796Mbn c4796Mbn = c3432Lsy.A01;
        if (c4796Mbn != null) {
            2Gk r4 = this.$this_render;
            C4796Mbn c4796Mbn2 = c3432Lsy.A01;
            long j = c4796Mbn2.A03;
            long j2 = c4796Mbn2.A01;
            long j3 = c4796Mbn2.A00;
            fArr = new float[]{Fv3.A00(r4, c4796Mbn.A02), Fv3.A00(r4, c4796Mbn2.A02), Fv3.A00(r4, j), Fv3.A00(r4, j), Fv3.A00(r4, j2), Fv3.A00(r4, j2), Fv3.A00(r4, j3), Fv3.A00(r4, j3)};
        } else {
            fArr = null;
        }
        TimeInterpolator timeInterpolator = C1656L8x.A09;
        return new C1656L8x(L98.A02, mks, mks2, l96, fArr, fA00, i, i2, zDwR);
    }
}
