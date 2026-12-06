package X;

import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NKn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6513NKn extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final int A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6513NKn(float f, int i, int i2) {
        super(0);
        this.$t = i2;
        this.A00 = f;
        this.A01 = i;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                return C5329MmZ.A00(null, this.A00, this.A01, 0);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                float f = this.A00;
                int i = this.A01;
                gradientDrawableA09.setShape(0);
                gradientDrawableA09.setCornerRadius(16.0f * f);
                gradientDrawableA09.setColor(i);
                return gradientDrawableA09;
            case 3:
                float f2 = this.A00;
                int i2 = this.A01;
                2Qr r1 = new 2Qr(UUF.A00);
                Fv3.A1M(r1, f2);
                r1.A02(i2);
                r1.A0a = true;
                r1.A00(i2);
                r1.A0Y = true;
                return Fv3.A0I(r1);
            case 4:
                int i3 = this.A01;
                float f3 = this.A00;
                2Qp r0 = Tjk.A0M;
                GradientDrawable gradientDrawableA07 = Fv4.A07(i3);
                gradientDrawableA07.setCornerRadius(f3);
                return gradientDrawableA07;
            case 5:
                GradientDrawable gradientDrawableA010 = Fv3.A09();
                int i4 = this.A01;
                float f4 = this.A00;
                gradientDrawableA010.setShape(0);
                gradientDrawableA010.setColor(i4);
                gradientDrawableA010.setCornerRadius(f4 * 2.0f);
                return gradientDrawableA010;
            case 6:
                float f5 = this.A00 * 16.0f;
                GradientDrawable gradientDrawableA011 = Fv3.A09();
                gradientDrawableA011.setColor(this.A01);
                float[] fArr = new float[8];
                Fv8.A1S(fArr, f5);
                Fv8.A1T(fArr, 0.0f);
                gradientDrawableA011.setCornerRadii(fArr);
                return gradientDrawableA011;
            case 7:
            case 8:
            default:
                return MSA.A00(12.0f, 12.0f, this.A00, this.A01, false);
            case 9:
                return MSA.A00(1.5f, 1.5f, this.A00, this.A01, false);
            case 10:
                int i5 = this.A01;
                float f6 = this.A00;
                LA1 la1 = new LA1();
                Paint paintA0E = AbstractC1600L6t.A0E();
                AbstractC1601L6u.A1A(i5, paintA0E);
                paintA0E.setStrokeWidth(3.0f * f6);
                float[] fArrA1b = AbstractC1600L6t.A1b(0.1f * f6, 2);
                fArrA1b[1] = f6 * 11.9f;
                paintA0E.setPathEffect(new DashPathEffect(fArrA1b, 0.0f));
                paintA0E.setStrokeCap(Paint.Cap.ROUND);
                paintA0E.setAntiAlias(true);
                la1.A00 = paintA0E;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return la1;
            case 11:
                return iOS.A00(Integer.valueOf(this.A01), this.A00);
            case 12:
                GradientDrawable gradientDrawableA012 = Fv3.A09();
                int i6 = this.A01;
                float f7 = this.A00;
                gradientDrawableA012.setShape(0);
                gradientDrawableA012.setColor(i6);
                gradientDrawableA012.setCornerRadius(f7);
                return gradientDrawableA012;
            case 13:
                GradientDrawable gradientDrawableA013 = Fv3.A09();
                int i7 = this.A01;
                float f8 = this.A00;
                gradientDrawableA013.setColor(i7);
                gradientDrawableA013.setCornerRadius(f8);
                return gradientDrawableA013;
        }
    }
}
