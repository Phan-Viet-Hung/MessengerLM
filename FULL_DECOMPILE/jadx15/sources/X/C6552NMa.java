package X;

import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NMa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6552NMa extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6552NMa(2tQ r2) {
        super(0);
        this.$t = 20;
        this.A01 = r2;
        this.A00 = 8.0f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:47:0x0234  */
    public /* bridge */ /* synthetic */ Object invoke() {
        GradientDrawable gradientDrawableA09;
        GradientDrawable.Orientation orientation;
        switch (this.$t) {
            case 0:
                float f = this.A00;
                String str = ((Ti8) this.A01).A0A;
                2Qr r1 = new 2Qr(2Qp.A0i);
                r1.A0W = true;
                r1.A0I = 5ff.A02;
                Fv3.A1M(r1, f);
                return AbstractC1601L6u.A0L("cover".equals(str) ? 2Qt.A01 : 2Qt.A05, r1);
            case TonePalette.NEUTRAL /* 1 */:
                2Qr r2 = AbstractC1602L6v.A0T();
                Fv3.A1M(r2, this.A00);
                int iA02 = ((WsZ) this.A01).A02();
                r2.A03(iA02);
                r2.A0a = true;
                r2.A01(iA02);
                r2.A0Y = true;
                return Fv3.A0I(r2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return Float.valueOf(this.A00 - (AbstractC4861Mcs.A00(69D.A0f, ((2Gk) this.A01).A0D) * 2.0f));
            case 3:
                C1826LGs c1826LGs = (C1826LGs) this.A01;
                return Integer.valueOf(c1826LGs.A0A ? Math.round(TypedValue.applyDimension(2, this.A00, Fv5.A0A(((LH3) c1826LGs).A02))) : ((LH3) c1826LGs).A03.A04(this.A00));
            case 4:
                C3556Luz c3556Luz = (C3556Luz) this.A01;
                C2480Lco c2480Lco = c3556Luz.A01;
                int iBEe = c3556Luz.A04.BEe();
                float f2 = this.A00;
                Integer numA03 = C3556Luz.A03(c2480Lco.A00);
                Integer numA04 = C3556Luz.A03(c2480Lco.A01);
                if (numA03 == null || numA04 == null) {
                    gradientDrawableA09 = Fv3.A09();
                    gradientDrawableA09.setColor(numA03 != null ? numA03.intValue() : 4HW.A04(numA04, iBEe));
                } else {
                    String str2 = c2480Lco.A02;
                    if (str2 != null) {
                        switch (str2) {
                            case "BOTTOM_TOP":
                                orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                                break;
                            case "RIGHT_LEFT":
                                orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                                break;
                            case "LEFT_RIGHT":
                                orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                                break;
                            case "BL_TR":
                                orientation = GradientDrawable.Orientation.BL_TR;
                                break;
                            case "BR_TL":
                                orientation = GradientDrawable.Orientation.BR_TL;
                                break;
                            case "TL_BR":
                                orientation = GradientDrawable.Orientation.TL_BR;
                                break;
                            case "TR_BL":
                                orientation = GradientDrawable.Orientation.TR_BL;
                                break;
                            default:
                                orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                break;
                        }
                    } else {
                        orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    }
                    gradientDrawableA09 = Fv6.A08(orientation, numA03.intValue(), numA04.intValue());
                }
                gradientDrawableA09.setCornerRadius(f2);
                return gradientDrawableA09;
            case 5:
                String str3 = ((C2854Lje) this.A01).A02;
                float f3 = this.A00;
                csz.A0q(str3, 0);
                SpannableString spannableStringA0I = AbstractC1600L6t.A0I(str3);
                LB7 lb7 = new LB7();
                lb7.A00 = f3;
                AbstractC1603L6w.A13(spannableStringA0I, lb7);
                return spannableStringA0I;
            case 6:
                int[] iArr = new int[2];
                ((View) this.A01).getLocationOnScreen(iArr);
                return Float.valueOf(iArr[0] + this.A00);
            case 7:
                9A6 r6 = 9A6.A00();
                C3605Lvm c3605Lvm = (C3605Lvm) this.A01;
                float f4 = this.A00;
                r6.setColor(c3605Lvm.A02.DCs());
                float[] fArr = new float[8];
                Fv8.A1S(fArr, 0.0f);
                Fv8.A1T(fArr, f4);
                r6.setCornerRadii(fArr);
                return r6;
            case 8:
                2Qr r5 = new 2Qr(2Qp.A0i);
                float f5 = this.A00;
                Fv3.A1M(r5, 6.5f * f5);
                C3360Lro c3360Lro = (C3360Lro) this.A01;
                r5.A0K = new 4u6(1.5f * f5, 0.0f, c3360Lro.A02.DCs(), false);
                r5.A0O = 8ve.A01((int) (32.0f * f5), (int) (f5 * 44.0f));
                r5.A02(c3360Lro.A02.C41());
                r5.A0a = true;
                r5.A00(c3360Lro.A02.C41());
                r5.A0Y = true;
                r5.A01 = 0;
                return Fv3.A0I(r5);
            case 9:
                GradientDrawable gradientDrawableA010 = Fv3.A09();
                float f6 = this.A00;
                C3360Lro c3360Lro2 = (C3360Lro) this.A01;
                gradientDrawableA010.setShape(0);
                gradientDrawableA010.setCornerRadius(8.0f * f6);
                gradientDrawableA010.setStroke((int) (f6 * 1.5f), c3360Lro2.A01.A00(c3360Lro2.A02));
                return gradientDrawableA010;
            case 10:
                ShapeDrawable shapeDrawableA0O = AbstractC1602L6v.A0O();
                shapeDrawableA0O.setShaderFactory(new C1688LAe((C3398LsQ) this.A01, this.A00));
                return shapeDrawableA0O;
            case 11:
                9A6 r7 = Fv6.A0j();
                C3006Lm6 c3006Lm6 = (C3006Lm6) this.A01;
                float f7 = this.A00;
                r7.setColor(c3006Lm6.A01);
                r7.setCornerRadius(f7);
                return r7;
            case 12:
                9A6 r8 = Fv6.A0j();
                C3007Lm7 c3007Lm7 = (C3007Lm7) this.A01;
                float f8 = this.A00;
                r8.setColor(c3007Lm7.A00);
                r8.setCornerRadius(f8);
                return r8;
            case 13:
                return MVQ.A00;
            case 14:
                return Float.valueOf(this.A00 - Fv3.A00((2Gk) this.A01, 2J6.A09()));
            case 15:
                return new C3579LvM(ImageView.ScaleType.CENTER_CROP, 8f3.A04(((C2886LkA) this.A01).A01.A01, (java.util.Map) null), null, Fv7.A0W(1Rt.A02), C6206N6k.A00, null, null, null, null, null, null, null, null, 150, Fv3.A03(this.A00), true, false, false);
            case 16:
                float f9 = this.A00;
                C3476Ltg c3476Ltg = (C3476Ltg) this.A01;
                return ANT.A0U((int) (f9 / Math.min(c3476Ltg.A01, c3476Ltg.A0B.size())));
            case 17:
                1Rt r4 = 2QL.A05(1Rt.A02);
                long jA03 = Fv3.A03(this.A00);
                1Rt r3 = 2H1.A0A(2H1.A0B(r4, jA03), jA03);
                C2722LhW c2722LhW = (C2722LhW) this.A01;
                1Rt r22 = r3.A00(c2722LhW.A01);
                ArrayList arrayListA0z = 001.A0z();
                Fqo fqo = c2722LhW.A00;
                arrayListA0z.add(new C3579LvM(ImageView.ScaleType.CENTER_CROP, fqo, null, null, fqo != null ? C6206N6k.A00 : C6205N6j.A00, null, null, null, null, null, null, null, C6607NOe.A02(31), 150, 2J6.A0J(), true, false, false));
                return new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case 18:
                return new G2f((2Gk) this.A01, this.A00);
            case 19:
                return new G2g(0Rv.A00, AbstractC1602L6v.A03((2Gk) this.A01, this.A00));
            default:
                return new C1719LBl(AbstractC1602L6v.A03((2Gk) this.A01, this.A00), 6);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6552NMa(2Gk r2, float f, int i) {
        super(0);
        this.$t = i;
        switch (i) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 14:
                this.A00 = f;
                this.A01 = r2;
                break;
            default:
                this.A01 = r2;
                this.A00 = f;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6552NMa(Object obj, float f, int i) {
        super(0);
        this.$t = i;
        this.A01 = obj;
        this.A00 = f;
    }
}
