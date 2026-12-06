package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6590NNn extends Vuw implements Function1 {
    public final /* synthetic */ Drawable $borderBackground;
    public final /* synthetic */ boolean $diagonal;
    public final /* synthetic */ int $icon;
    public final /* synthetic */ int $insetDp;
    public final /* synthetic */ 2Qp $options;
    public final /* synthetic */ Drawable $overlayBackground;
    public final /* synthetic */ int $photoDp;
    public final /* synthetic */ List $photos;
    public final /* synthetic */ int $stepDp;
    public final /* synthetic */ C3457LtN this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6590NNn(Drawable drawable, Drawable drawable2, 2Qp r4, C3457LtN c3457LtN, List list, int i, int i2, int i3, int i4, boolean z) {
        super(1);
        this.$diagonal = z;
        this.$photos = list;
        this.this$0 = c3457LtN;
        this.$photoDp = i;
        this.$insetDp = i2;
        this.$stepDp = i3;
        this.$borderBackground = drawable;
        this.$options = r4;
        this.$overlayBackground = drawable2;
        this.$icon = i4;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        2J3 r9 = (2J3) obj;
        csz.A0q(r9, 0);
        boolean z2 = this.$diagonal;
        5lX r0 = 3Bc.A0J(this.$photos);
        if (!z2) {
            r0 = 1Zw.A0E(r0);
        }
        int i = r0.A00;
        int i2 = r0.A01;
        int i3 = r0.A02;
        if (i3 <= 0 ? i2 <= i : i <= i2) {
            while (true) {
                if (this.this$0.A0A && i == 3Bc.A09(this.$photos)) {
                    z = this.this$0.A01 > this.$photos.size();
                }
                20X r11 = 1Rt.A02;
                1Rt r3 = 2QL.A06(Fv6.A0K(Fv5.A0P(r11, this.$photoDp + 4), this.$photoDp + 4));
                int i4 = this.$insetDp;
                int i5 = this.$stepDp;
                1Rt r16 = 2H1.A0W(20Y.A02(this.$borderBackground, 2QL.A0J(r3, Fv7.A0x(((i5 * i) + i4) - 2), Fv7.A0x((i4 + (this.$diagonal ? i5 * i : 0)) - 2))), Fv6.A0u(2));
                int i6 = this.$photoDp;
                List list = this.$photos;
                2Qp r15 = this.$options;
                C3457LtN c3457LtN = this.this$0;
                Drawable drawable = this.$overlayBackground;
                int i7 = this.$icon;
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(new 2IM(Fv3.A0V(Fv6.A0K(Fv5.A0P(r11, i6), i6)), (2JS) null, (2JR) null, new C6582NNf(drawable, r15, c3457LtN, list, i, i6, i7, z)));
                Fv4.A1E(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r9, (String) null, r9.A01);
                if (i == i2) {
                    break;
                }
                i += i3;
            }
        }
        return Unit.INSTANCE;
    }
}
