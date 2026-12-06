package X;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.meta.hatch.model.ImageOptionsWidgetData;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import java.util.AbstractMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMO extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMO(2Gk r2, C4773MbQ c4773MbQ, C3474Lte c3474Lte, int i, int i2) {
        super(0);
        this.$t = i2;
        this.A03 = c3474Lte;
        switch (i2) {
            case 7:
            case 8:
            case 9:
                this.A02 = r2;
                this.A00 = i;
                this.A01 = c4773MbQ;
                break;
            default:
                this.A01 = r2;
                this.A00 = i;
                this.A02 = c4773MbQ;
                break;
        }
    }

    public final Object invoke() {
        C2366Lap c2366Lap;
        Object obj;
        int size;
        String str;
        switch (this.$t) {
            case 0:
                2pS r1 = 2pQ.A00((1PS) this.A01, 0);
                ((2Ik) r1).A04 = 2JR.A03;
                ((2Ik) r1).A03 = 2JS.A04;
                r1.A26((3DF) this.A02);
                r1.A1D((Drawable) this.A03);
                float f = this.A00;
                r1.A0f(f);
                r1.A0S(f);
                return r1;
            case TonePalette.NEUTRAL /* 1 */:
                0V3 r9 = AbstractC5202Mje.A00;
                synchronized (r9.getValue()) {
                    java.util.Map map = (java.util.Map) r9.getValue();
                    c2366Lap = (C2366Lap) this.A01;
                    obj = map.get(c2366Lap);
                    size = ((java.util.Map) r9.getValue()).size();
                }
                1kA r4 = (1kA) this.A02;
                if (obj != null) {
                    r4.A01("cache_result", "hit");
                    r4.A01("cache_size", String.valueOf(size));
                }
                String str2 = "miss";
                r4.A01("cache_result", "miss");
                r4.A01("cache_size", String.valueOf(size));
                int i = this.A00;
                r4.A01("text_size_px", String.valueOf(i));
                Typeface typeface = (Typeface) this.A03;
                AbstractC1603L6w.A0z(typeface, r4);
                0V3 r8 = AbstractC5202Mje.A01;
                MY7 my7 = (MY7) ((0Kp) r8.getValue()).A5R();
                if (my7 == null) {
                    my7 = new MY7();
                    str = "pool_result";
                } else {
                    str = "pool_result";
                    str2 = "hit";
                }
                r4.A01(str, str2);
                Paint paint = my7.A01;
                Rect rect = my7.A02;
                Paint.FontMetricsInt fontMetricsInt = my7.A00;
                paint.setTextSize(i);
                paint.setTypeface(typeface);
                paint.getFontMetricsInt(fontMetricsInt);
                paint.getTextBounds("T", 0, "T".length(), rect);
                int iHeight = rect.height();
                int[] iArr = {iHeight, (-fontMetricsInt.ascent) - iHeight, fontMetricsInt.descent};
                ((0Kp) r8.getValue()).FSf(my7);
                synchronized (r9.getValue()) {
                    ((java.util.Map) r9.getValue()).put(c2366Lap, iArr);
                }
                return iArr;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Typeface typeface2 = (Typeface) this.A02;
                if (typeface2 != null) {
                    int i2 = this.A00;
                    C1826LGs c1826LGs = (C1826LGs) this.A03;
                    int i3 = c1826LGs.A01;
                    int i4 = c1826LGs.A00;
                    3DF r0 = (3DF) this.A01;
                    csz.A0p(r0);
                    AbstractC5202Mje.A00(typeface2, r0, i2, i3, i4);
                }
                return Unit.INSTANCE;
            case 3:
                C1826LGs c1826LGs2 = (C1826LGs) this.A03;
                if (c1826LGs2.A04.A0F) {
                    return c1826LGs2.A06;
                }
                return ((4O7) this.A01).EHG(this.A00, (CharSequence) this.A02);
            case 4:
                return ((Function3) this.A02).invoke(this.A01, Integer.valueOf(this.A00), this.A03);
            case 5:
                View view = (View) this.A01;
                int iA0B = AbstractC1602L6v.A0B(((2Gk) this.A03).A0D, ((1S9) this.A02).A00);
                int i5 = this.A00;
                view.setScaleX(i5 > 0 ? iA0B / i5 : 1.0f);
                return Unit.INSTANCE;
            case 6:
                obj = this.A03;
                if (obj == null) {
                    return null;
                }
                Object obj2 = ((AbstractMap) Fv3.A0u((2np) this.A01)).get(((List) this.A02).get(this.A00));
                return obj2 != null ? obj2 : obj;
            case 7:
            case 9:
            default:
                2Gk r5 = (2Gk) this.A02;
                int i6 = this.A00;
                C4773MbQ c4773MbQ = (C4773MbQ) this.A01;
                int i7 = c4773MbQ.A00;
                int i8 = c4773MbQ.A02;
                int i9 = c4773MbQ.A01;
                int iA02 = Fv4.A02(r5, i8);
                GradientDrawable gradientDrawableA07 = Fv4.A07(i6);
                gradientDrawableA07.setStroke(iA02, i7);
                gradientDrawableA07.setCornerRadius(Fv4.A02(r5, i9));
                return gradientDrawableA07;
            case 8:
                return 0Uz.A01(new NMO((2Gk) this.A02, (C4773MbQ) this.A01, (C3474Lte) this.A03, this.A00, 7));
            case 10:
                2Gk r6 = (2Gk) this.A01;
                int i10 = this.A00;
                C4773MbQ c4773MbQ2 = (C4773MbQ) this.A02;
                int i11 = c4773MbQ2.A00;
                int i12 = c4773MbQ2.A02;
                int i13 = c4773MbQ2.A01;
                int iA03 = Fv4.A02(r6, i12);
                GradientDrawable gradientDrawableA08 = Fv4.A07(i10);
                gradientDrawableA08.setStroke(iA03, i11);
                gradientDrawableA08.setCornerRadius(Fv4.A02(r6, i13));
                return gradientDrawableA08;
            case 11:
                ImageOptionsWidgetData imageOptionsWidgetData = (ImageOptionsWidgetData) this.A01;
                List list = imageOptionsWidgetData.A01;
                int i14 = this.A00;
                Object obj3 = list.get(i14);
                ANR.A1M(this.A03, obj3);
                ((Function3) this.A02).invoke(0SF.A0V("Option ", i14 + 1), obj3, QJb.A13(imageOptionsWidgetData.A00, i14));
                return Unit.INSTANCE;
            case 12:
                CanvasCreationViewModel canvasCreationViewModel = ((C3283LqZ) this.A03).A01;
                C4447MPw c4447MPw = (C4447MPw) this.A01;
                String str3 = c4447MPw.A02.serverName;
                int i15 = this.A00;
                csz.A0n(str3);
                C6085N1j c6085N1j = (C6085N1j) canvasCreationViewModel.A02;
                java.util.Map mapA00 = C6085N1j.A00(c6085N1j);
                AbstractC1601L6u.A1W("suggestion_type", "pill", str3, mapA00);
                AbstractC1603L6w.A1R(null, mapA00, i15);
                C6085N1j.A04(c6085N1j, "suggestion_tile_tap", false);
                C6613NOk.A05((2Vu) this.A02, c4447MPw, 4);
                return Unit.INSTANCE;
            case 13:
                ((2Vu) this.A03).A02((Object) null);
                InterfaceC7028Nbx interfaceC7028Nbx = (InterfaceC7028Nbx) this.A02;
                if (interfaceC7028Nbx != null) {
                    Object obj4 = this.A01;
                    int i16 = this.A00;
                    csz.A0q(obj4, 0);
                    int i17 = i16 - 1;
                    if (i17 < 0) {
                        i17 = 0;
                    }
                    interfaceC7028Nbx.Eyk(Integer.valueOf(i17));
                }
                return Unit.INSTANCE;
            case 14:
                C3613Lvu c3613Lvu = (C3613Lvu) this.A03;
                AoM aoMA00 = AoL.A00(c3613Lvu.A02);
                aoMA00.A05(c3613Lvu.A00);
                AbstractC5256Mki.A02(aoMA00, this.A02);
                AbstractC4953MeN.A00(aoMA00, this.A00);
                String str4 = ((C4825McH) this.A01).A07;
                aoMA00.A09("url", str4);
                aoMA00.A03();
                c3613Lvu.A05.invoke(str4);
                return Unit.INSTANCE;
            case 15:
                C3613Lvu c3613Lvu2 = (C3613Lvu) this.A03;
                AoM aoMA0u = AbstractC1601L6u.A0u(c3613Lvu2.A02);
                aoMA0u.A05(c3613Lvu2.A00);
                AbstractC5256Mki.A02(aoMA0u, this.A02);
                AbstractC4953MeN.A00(aoMA0u, this.A00);
                aoMA0u.A09("url", ((C4825McH) this.A01).A07);
                aoMA0u.A03();
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMO(int i, int i2, Object obj, Object obj2, Object obj3) {
        super(0);
        this.$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A03 = obj;
        this.A01 = obj3;
    }
}
