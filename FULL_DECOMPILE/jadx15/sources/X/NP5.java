package X;

import com.meta.metaai.imagine.service.model.SpotlightItem;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NP5 extends Vuw implements fum {
    public final /* synthetic */ 2Vu $focusedItem;
    public final /* synthetic */ int $index;
    public final /* synthetic */ int $itemHorizontalPadding;
    public final /* synthetic */ int $itemWidth;
    public final /* synthetic */ long $roundedCornerRadius;
    public final /* synthetic */ SpotlightItem $spotlightItem;
    public final /* synthetic */ C3021LmL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NP5(2Vu r2, C3021LmL c3021LmL, SpotlightItem spotlightItem, int i, int i2, int i3, long j) {
        super(2);
        this.this$0 = c3021LmL;
        this.$spotlightItem = spotlightItem;
        this.$itemWidth = i;
        this.$itemHorizontalPadding = i2;
        this.$index = i3;
        this.$focusedItem = r2;
        this.$roundedCornerRadius = j;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        csz.A0q(obj, 0);
        C3021LmL c3021LmL = this.this$0;
        SpotlightItem spotlightItem = this.$spotlightItem;
        int i = this.$itemWidth;
        int i2 = this.$itemHorizontalPadding;
        int i3 = this.$index;
        2Vu r3 = this.$focusedItem;
        long j = this.$roundedCornerRadius;
        2JS r21 = 2JS.A04;
        2JR r22 = 2JR.A03;
        20X r2 = 1Rt.A02;
        1Rt r16 = 2H1.A0U(Fv3.A0W(r2, i), Fv4.A0d(i2));
        ArrayList arrayListA0z = 001.A0z();
        List list = spotlightItem.A02;
        boolean z = spotlightItem.A04;
        boolean zA0q = 002.A0q(Fv7.A04(r3), i3);
        String str = spotlightItem.A01;
        String strA0i = str != null ? Dhg.A0i(str) : null;
        String str2 = spotlightItem.A00;
        1Rt r4 = 2QR.A01(Fv5.A0T(r2, 100.0f), new NNC(i3, 6, spotlightItem, c3021LmL));
        NMI nmi = new NMI(i3, 21, spotlightItem, c3021LmL);
        C3091LnT c3091LnT = new C3091LnT();
        c3091LnT.A04 = list;
        c3091LnT.A07 = z;
        c3091LnT.A06 = zA0q;
        c3091LnT.A05 = nmi;
        c3091LnT.A00 = j;
        c3091LnT.A01 = r4;
        c3091LnT.A03 = strA0i;
        c3091LnT.A02 = str2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3091LnT);
        return new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r21, r22, (5tT) null, (String) null, arrayListA0z, false);
    }
}
