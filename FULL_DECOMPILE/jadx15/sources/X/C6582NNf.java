package X;

import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NNf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6582NNf extends Vuw implements Function1 {
    public final /* synthetic */ int $icon;
    public final /* synthetic */ int $index;
    public final /* synthetic */ boolean $isOverflowSlot;
    public final /* synthetic */ 2Qp $options;
    public final /* synthetic */ Drawable $overlayBackground;
    public final /* synthetic */ int $photoDp;
    public final /* synthetic */ List $photos;
    public final /* synthetic */ C3457LtN this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6582NNf(Drawable drawable, 2Qp r3, C3457LtN c3457LtN, List list, int i, int i2, int i3, boolean z) {
        super(1);
        this.$photos = list;
        this.$index = i;
        this.$options = r3;
        this.this$0 = c3457LtN;
        this.$isOverflowSlot = z;
        this.$photoDp = i2;
        this.$overlayBackground = drawable;
        this.$icon = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        CharSequence charSequence;
        2J3 r3 = (2J3) obj;
        csz.A0q(r3, 0);
        Fqo fqo = (Fqo) this.$photos.get(this.$index);
        2Qp r1 = this.$options;
        CallerContext callerContext = this.this$0.A02;
        8f2 r2 = Fv9.A0J(r1, fqo, r3.A00);
        r2.A28(callerContext);
        r2.A23(1.0f);
        8f0 r0 = Fv5.A0C(r2);
        List list = r3.A01;
        Fv4.A1E(r0, r3, (String) null, list);
        if (!this.$isOverflowSlot && ((charSequence = (CharSequence) this.this$0.A09.get(this.$index)) == null || QJX.A19(charSequence))) {
            String str = (String) QJb.A13(this.this$0.A08, this.$index);
            if (str == null) {
                str = "";
            }
            Integer num = this.this$0.A07;
            csz.A0o(num);
            C2689Lgz c2689Lgz = new C2689Lgz();
            c2689Lgz.A01 = str;
            c2689Lgz.A00 = num;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Fv4.A1E(c2689Lgz, r3, (String) null, list);
        }
        if (this.$isOverflowSlot) {
            2JS r10 = 2JS.A04;
            2JR r11 = 2JR.A03;
            20X r4 = 1Rt.A02;
            1Rt r6 = 20Y.A02(this.$overlayBackground, Fv6.A0K(Fv5.A0P(r4, this.$photoDp), this.$photoDp));
            C3457LtN c3457LtN = this.this$0;
            int i2 = this.$icon;
            ArrayList arrayListA0z = 001.A0z();
            C4744Maw c4744Maw = MWB.A04;
            Integer num2 = 0Rv.A01;
            switch (c3457LtN.A07.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    i = 12;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    i = 16;
                    break;
                default:
                    i = 8;
                    break;
            }
            arrayListA0z.add(new C3534Lud(r4, null, c4744Maw, Integer.valueOf(i2), num2, i));
            Fv4.A1E(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, r10, r11, (5tT) null, (String) null, arrayListA0z, false), r3, (String) null, list);
        }
        return Unit.INSTANCE;
    }
}
