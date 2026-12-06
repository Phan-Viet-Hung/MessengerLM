package X;

import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LvM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3579LvM extends 1NX {
    public final int A00;
    public final long A01;
    public final ImageView.ScaleType A02;
    public final Fqo A03;
    public final 1Jx A04;
    public final InterfaceC6691NRl A05;
    public final ewE A06;
    public final Integer A07;
    public final Function0 A08;
    public final Function0 A09;
    public final Function0 A0A;
    public final Function1 A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final 1Rt A0E;
    public final G2i A0F;
    public final CharSequence A0G;
    public final boolean A0H;

    public C3579LvM(ImageView.ScaleType scaleType, Fqo fqo, 1Jx r5, 1Rt r6, InterfaceC6691NRl interfaceC6691NRl, G2i g2i, ewE ewe, CharSequence charSequence, Integer num, Function0 function0, Function0 function1, Function0 function2, Function1 function3, int i, long j, boolean z, boolean z2, boolean z3) {
        this.A03 = fqo;
        this.A01 = j;
        this.A05 = interfaceC6691NRl;
        this.A0E = r6;
        this.A0G = charSequence;
        this.A02 = scaleType;
        this.A07 = num;
        this.A00 = i;
        this.A0H = z;
        this.A0D = z2;
        this.A08 = function0;
        this.A09 = function1;
        this.A0A = function2;
        this.A04 = r5;
        this.A06 = ewe;
        this.A0F = g2i;
        this.A0C = z3;
        this.A0B = function3;
    }

    public 1Jx render(2Gk r13) {
        CharSequence charSequence;
        csz.A0q(r13, 0);
        r13.A09(181822474, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r13, C6563NMl.A03(r13, 138), new Object[]{Unit.INSTANCE});
            boolean z = !(this.A08 == null && this.A09 == null) && (this.A05 instanceof C6206N6k);
            r13.A09(181822475, 0);
            2mN r3 = Fv3.A0X("image_fade_in_transition");
            Fv6.A1G(r3, 2ae.A00);
            Integer num = this.A07;
            Fv3.A1F(new AccelerateDecelerateInterpolator(), r3, num != null ? num.intValue() : 0);
            2mc.A00(r13, r3);
            r13.A07();
            long jA07 = (this.A0D || !(!(this.A05 instanceof C6206N6k) || this.A03 == null || this.A0H)) ? ANS.A07() : this.A01;
            G2i g2i = this.A0F;
            1Rt r4 = 1Rt.A02;
            C3322LrC c3322LrC = new C3322LrC(r4.A00(this.A0E).A00((z || (charSequence = this.A0G) == null) ? r4 : 2Jv.A07(r4, charSequence)), g2i, C6571NMt.A02(r13, drawableA00, this, 137), jA07);
            if (!z) {
                return c3322LrC;
            }
            Y8J y8j = new Y8J(0Rv.A01, 0Rv.A00, 0Rv.A0C);
            C6612NOj c6612NOjA03 = C6612NOj.A03(this, 91);
            C6612NOj c6612NOjA04 = C6612NOj.A03(this, 92);
            CharSequence charSequence2 = this.A0G;
            if (charSequence2 != null) {
                r4 = Fv7.A0a(r4, charSequence2);
            }
            return AbstractC1600L6t.A0c(c3322LrC, r4, y8j, c6612NOjA03, c6612NOjA04);
        } catch (Throwable th) {
            r13.A07();
            throw th;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3579LvM() {
        long jA0J = 2J6.A0J();
        this(ImageView.ScaleType.CENTER_CROP, null, null, null, C6205N6j.A00, null, null, null, null, null, null, null, null, 150, jA0J, true, false, false);
    }
}
