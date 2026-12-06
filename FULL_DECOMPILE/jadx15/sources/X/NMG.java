package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.status.data.model.StatusElementType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMG extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMG(Object obj, Object obj2, float f, int i) {
        super(0);
        this.$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = f;
    }

    public final Object invoke() throws Throwable {
        Object obj;
        Drawable drawableMutate;
        ValueAnimator valueAnimatorA0J;
        Canvas canvas;
        AbstractC1711LBd abstractC1711LBd;
        float f;
        float[] fArr;
        char c;
        switch (this.$t) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                AbstractC1831LGx abstractC1831LGx = (AbstractC1831LGx) this.A02;
                1PS r8 = ((LH3) abstractC1831LGx).A02;
                C4439MPo c4439MPo = (C4439MPo) this.A01;
                EnumC4154MDx enumC4154MDx = abstractC1831LGx.A09;
                float f2 = this.A00;
                boolean zA07 = AbstractC1831LGx.A07(abstractC1831LGx);
                boolean z = abstractC1831LGx.A0G;
                Drawable drawable = abstractC1831LGx.A03;
                if (abstractC1831LGx.A07 != null) {
                    return AbstractC1831LGx.A02(drawable, c4439MPo, enumC4154MDx, abstractC1831LGx.A0B, r8, f2, zA07, z);
                }
                throw 001.A0Q("Required value was null.");
            case 3:
                C1826LGs c1826LGs = (C1826LGs) this.A02;
                if (c1826LGs.A09) {
                    2RU r3 = (2RU) this.A01;
                    r3.A01.A01 = ((3DF) r3).A03.A03(0.0f);
                    return r3;
                }
                boolean z2 = c1826LGs.A0A;
                2RU r4 = (2RU) this.A01;
                float f3 = this.A00;
                if (!z2) {
                    r4.A27(f3);
                    return r4;
                }
                r4.A01.A03 = TypedValue.applyDimension(2, f3, Fv5.A0A(((LH3) c1826LGs).A02));
                obj = r4;
                return obj;
            case 4:
                Number number = (Number) this.A02;
                Object obj2 = this.A01;
                obj = obj2;
                if (number != null) {
                    int iA02 = Dhg.A02(number.intValue(), this.A00);
                    csz.A0n(obj2);
                    return new LEA(obj2, iA02, 0);
                }
                return obj;
            case 5:
                RmW rmW = (RmW) this.A02;
                boolean z3 = rmW.A0H;
                View view = rmW.A04;
                float translationX = view.getTranslationX();
                float f4 = this.A00;
                if (z3) {
                    RmW.A00(new DecelerateInterpolator(), view, rmW, "translationX", (Function0) null, translationX, f4, 300L);
                    View view2 = rmW.A04;
                    RmW.A00(new DecelerateInterpolator(), view2, rmW, "rotation", (Function0) null, view2.getRotation(), 3.0f, 300L);
                } else {
                    QkJ qkJ = ((QmV) this.A01).A0J;
                    float f5 = qkJ.A00;
                    float f6 = qkJ.A01;
                    float f7 = qkJ.A02;
                    float f8 = qkJ.A03;
                    RsF rsF = new RsF();
                    rsF.A00 = f5;
                    rsF.A01 = f6;
                    rsF.A02 = f7;
                    rsF.A03 = f8;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    RmW.A00(rsF, view, rmW, "translationX", (Function0) null, translationX, f4, 460L);
                    View view3 = rmW.A04;
                    float rotation = view3.getRotation();
                    float f9 = qkJ.A00;
                    float f10 = qkJ.A01;
                    float f11 = qkJ.A02;
                    float f12 = qkJ.A03;
                    RsF rsF2 = new RsF();
                    rsF2.A00 = f9;
                    rsF2.A01 = f10;
                    rsF2.A02 = f11;
                    rsF2.A03 = f12;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    RmW.A00(rsF2, view3, rmW, "rotation", (Function0) null, rotation, 3.0f, 460L);
                }
                return Unit.INSTANCE;
            case 6:
                StatusElementType statusElementType = (StatusElementType) this.A01;
                if (statusElementType == null) {
                    return null;
                }
                MS2 ms2 = MS2.$redex_init_class;
                int iOrdinal = statusElementType.ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal != 3) {
                        return null;
                    }
                    Context contextA06 = Fv3.A06(this.A02);
                    Resources resourcesA0A = 18l.A0A(contextA06);
                    Resources.Theme theme = contextA06.getTheme();
                    float f13 = this.A00;
                    try {
                        Drawable drawable2 = resourcesA0A.getDrawable(2132607480, theme);
                        if (drawable2 != null && (drawableMutate = drawable2.mutate()) != null) {
                            LAT lat = new LAT();
                            lat.A03 = drawableMutate;
                            lat.A00 = f13;
                            lat.A01 = AbstractC1600L6t.A0G();
                            lat.A02 = AbstractC1600L6t.A0H();
                            drawableMutate.setCallback(lat);
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return lat;
                        }
                    } catch (Resources.NotFoundException unused) {
                    }
                    return null;
                }
                float f14 = this.A00;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
                float f15 = 96.0f / 2.0f;
                SweepGradient sweepGradient = new SweepGradient(f15, f15, LAH.A07, LAH.A06);
                Matrix matrix = new Matrix();
                matrix.setRotate(90.0f, f15, f15);
                sweepGradient.setLocalMatrix(matrix);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                Paint paintA0F = AbstractC1600L6t.A0F(1);
                paintA0F.setShader(sweepGradient);
                canvas2.drawRect(0.0f, 0.0f, 96.0f, 96.0f, paintA0F);
                int i = (int) (96.0f * 0.167f);
                if (i < 1) {
                    i = 1;
                } else if (i > 25) {
                    i = 25;
                }
                apM.A00(bitmapCreateBitmap, 4, i);
                LAH lah = new LAH();
                lah.A01 = bitmapCreateBitmap;
                lah.A00 = f14;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
                lah.A02 = bitmapShader;
                Paint paintA0F2 = AbstractC1600L6t.A0F(1);
                paintA0F2.setFilterBitmap(true);
                paintA0F2.setShader(bitmapShader);
                lah.A04 = paintA0F2;
                lah.A03 = new Matrix();
                lah.A05 = AbstractC1600L6t.A0H();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return lah;
            case 7:
                C5215Mjr c5215Mjr = (C5215Mjr) 195.A02(131418);
                C3421Lsn c3421Lsn = (C3421Lsn) this.A02;
                int i2 = c3421Lsn.A00;
                if (i2 != 0 && i2 == c5215Mjr.A00 && AbstractC1602L6v.A0n(c5215Mjr.A04).isMarkerOn(971379721)) {
                    Uri uriA04 = null;
                    try {
                        uriA04 = 09E.A04(c3421Lsn.A02);
                        break;
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                    if (uriA04 != null) {
                        2Gk r0 = (2Gk) this.A01;
                        float f16 = this.A00;
                        Resources resourcesA08 = Fv7.A08(r0);
                        2Qr r1 = new 2Qr(AbstractC4593MVs.A01);
                        Fv3.A1M(r1, f16);
                        2Qp r2 = Fv3.A0I(r1);
                        C6611NOi c6611NOiA03 = C6611NOi.A03(c3421Lsn, 38);
                        8fX r5 = 8fL.A03();
                        2X9 r6 = (2X9) 195.A02(164668);
                        boolean zA1Q = 18m.A1Q(r5, r6);
                        8fR r7 = r5.A04(resourcesA08, r2, 8f3.A03(uriA04, (java.util.Map) null), (Object) null);
                        5vS r9 = r7.A01;
                        if (r9 == null || r6.A04.contains(r9) != zA1Q) {
                            2WJ r10 = r7.A05;
                            if (r10 != null) {
                                r6.A0F(r10).FyB(new QYc(c6611NOiA03, 8), 7Cp.A00());
                            }
                        } else {
                            c6611NOiA03.invoke(MDJ.MEMORY);
                        }
                    }
                }
                return L7B.A00(56);
            case 8:
                C2787LiZ c2787LiZ = (C2787LiZ) this.A02;
                long j = c2787LiZ.A02;
                1PX r11 = (1PX) this.A01;
                if (j > 0) {
                    float fA05 = AbstractC1602L6v.A05(r11);
                    float f17 = this.A00;
                    if (fA05 < f17) {
                        fA05 = f17;
                    }
                    Fv4.A1G(r11, fA05);
                    valueAnimatorA0J = AbstractC1602L6v.A0J(AbstractC1600L6t.A1b(fA05, 2), 1.0f);
                    valueAnimatorA0J.setDuration(c2787LiZ.A02);
                    AbstractC1601L6u.A1C(valueAnimatorA0J);
                    L7F.A01(valueAnimatorA0J, r11, 44);
                    0Hq.A00(valueAnimatorA0J);
                } else {
                    Fv4.A1G(r11, this.A00);
                    valueAnimatorA0J = null;
                }
                return Fv3.A0K(L7G.A03(valueAnimatorA0J, 91));
            case 9:
                canvas = (Canvas) this.A01;
                abstractC1711LBd = (AbstractC1711LBd) this.A02;
                int[] iArr = AbstractC1711LBd.A0d;
                f = 0.0f;
                canvas.rotate(abstractC1711LBd.A01, 0.0f, 0.0f);
                fArr = abstractC1711LBd.A0U;
                c = 0;
                canvas.scale(fArr[c], this.A00, f, f);
                abstractC1711LBd.A0J.setAlpha((int) (abstractC1711LBd.A0P.A00 * 255.0f));
                canvas.drawCircle(f, f, 50.0f, abstractC1711LBd.A0J);
                return Unit.INSTANCE;
            case 10:
                canvas = (Canvas) this.A01;
                abstractC1711LBd = (AbstractC1711LBd) this.A02;
                int[] iArr2 = AbstractC1711LBd.A0d;
                f = 0.0f;
                canvas.rotate(abstractC1711LBd.A01 + 90.0f, 0.0f, 0.0f);
                fArr = abstractC1711LBd.A0U;
                c = 1;
                canvas.scale(fArr[c], this.A00, f, f);
                abstractC1711LBd.A0J.setAlpha((int) (abstractC1711LBd.A0P.A00 * 255.0f));
                canvas.drawCircle(f, f, 50.0f, abstractC1711LBd.A0J);
                return Unit.INSTANCE;
            case 11:
                canvas = (Canvas) this.A01;
                abstractC1711LBd = (AbstractC1711LBd) this.A02;
                int[] iArr3 = AbstractC1711LBd.A0d;
                f = 0.0f;
                canvas.rotate(-abstractC1711LBd.A01, 0.0f, 0.0f);
                fArr = abstractC1711LBd.A0U;
                c = 2;
                canvas.scale(fArr[c], this.A00, f, f);
                abstractC1711LBd.A0J.setAlpha((int) (abstractC1711LBd.A0P.A00 * 255.0f));
                canvas.drawCircle(f, f, 50.0f, abstractC1711LBd.A0J);
                return Unit.INSTANCE;
            case 12:
                return new C3579LvM(ImageView.ScaleType.CENTER_CROP, 8f3.A04(((C2886LkA) this.A02).A01.A01, (java.util.Map) null), null, (1Rt) this.A01, C6206N6k.A00, null, null, null, null, null, null, null, null, 150, Fv3.A03(this.A00), true, false, false);
            case 13:
                2Gk r12 = (2Gk) this.A02;
                9BM r13 = 1Oi.A01(r12.A0D);
                2J8 r14 = 2J8.A02;
                r13.A06(r14, 1.5f);
                r13.A07(r14, AbstractC5346Mmq.A04(r12, (MEJ) this.A01, MGY.A2P));
                r13.A02(this.A00);
                return r13.A01();
            case 14:
                return null;
            case 15:
                1L5 r15 = 3Bc.A0J(((C2833LjJ) this.A02).A00);
                2Vu r16 = (2Vu) this.A01;
                float f18 = this.A00;
                ArrayList arrayListA02 = 39B.A02(r15);
                Iterator it = r15.iterator();
                while (it.hasNext()) {
                    float f19 = 1.0f;
                    if (18k.A06(it) == Fv7.A04(r16)) {
                        f19 = f18;
                    }
                    arrayListA02.add(Fv6.A0H(f19));
                }
                return arrayListA02;
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMG(C4439MPo c4439MPo, float f, int i) {
        super(0);
        this.$t = i;
        this.A01 = null;
        this.A00 = f;
        this.A02 = c4439MPo;
    }
}
