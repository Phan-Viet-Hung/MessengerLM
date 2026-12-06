package com.meta.metaai.shared.litho.ui.coreux.map;

import X.04M;
import X.0fi;
import X.18k;
import X.5Bx;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.MU3;
import X.Vuz;
import X.csz;
import X.fum;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.shared.litho.ui.coreux.map.MapImageMarkerBitmap$createImageMarkerBitmap$2", f = "MapImageMarkerBitmap.kt", l = {}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MapImageMarkerBitmap$createImageMarkerBitmap$2 extends Vuz implements fum {
    public final /* synthetic */ int $borderColor;
    public final /* synthetic */ float $borderScale;
    public final /* synthetic */ Bitmap $imageBitmap;
    public final /* synthetic */ boolean $isSelected;
    public final /* synthetic */ float $scaleFactor;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapImageMarkerBitmap$createImageMarkerBitmap$2(Bitmap bitmap, 5Bx r3, float f, float f2, int i, boolean z) {
        super(2, r3);
        this.$scaleFactor = f;
        this.$isSelected = z;
        this.$imageBitmap = bitmap;
        this.$borderColor = i;
        this.$borderScale = f2;
    }

    public final 5Bx create(Object obj, 5Bx r9) {
        float f = this.$scaleFactor;
        boolean z = this.$isSelected;
        return new MapImageMarkerBitmap$createImageMarkerBitmap$2(this.$imageBitmap, r9, f, this.$borderScale, this.$borderColor, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw 18k.A0i();
        }
        04M.A01(obj);
        float f = this.$scaleFactor * (this.$isSelected ? 1.5f : 1.22f);
        int i = (int) (27.0f * f);
        int i2 = (int) (33.0f * f);
        int iMax = ((int) ((2.0f * f * 2.0f) + (Math.max(0.0f, 1.5f) * f))) + 2;
        int i3 = iMax * 2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i + i3, i3 + i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f2 = iMax;
        Paint paintA0A = AbstractC1601L6u.A0A();
        paintA0A.setColor(Color.argb(100, 0, 0, 0));
        paintA0A.setMaskFilter(new BlurMaskFilter(2.0f * f, BlurMaskFilter.Blur.NORMAL));
        AbstractC1600L6t.A1K(paintA0A);
        canvas.drawPath(MU3.A00(f2 + (0.0f * f), f2 + (1.5f * f), f), paintA0A);
        Path pathA00 = MU3.A00(f2, f2, f);
        canvas.save();
        canvas.clipPath(pathA00);
        RectF rectF = new RectF(f2, f2, i + f2, i2 + f2);
        Bitmap bitmap = this.$imageBitmap;
        int iWidth = (int) rectF.width();
        int iHeight = (int) rectF.height();
        if (iWidth > 0 && iHeight > 0) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float f3 = iWidth;
            float f4 = iHeight;
            float fMax = Math.max(f3 / width, f4 / height);
            int i4 = (int) (f3 / fMax);
            if (i4 > width) {
                i4 = width;
            }
            int i5 = (int) (f4 / fMax);
            if (i5 > height) {
                i5 = height;
            }
            0fi.A00(bitmap);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap, (width - i4) / 2, (height - i5) / 2, i4, i5);
            csz.A0a(bitmapCreateBitmap2);
            0fi.A00(bitmapCreateBitmap2);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap2, iWidth, iHeight, true);
            csz.A0a(bitmapCreateScaledBitmap);
            if (bitmapCreateBitmap2 != bitmap) {
                bitmapCreateBitmap2.recycle();
            }
            canvas.drawBitmap(bitmapCreateScaledBitmap, rectF.left, rectF.top, (Paint) null);
            bitmapCreateScaledBitmap.recycle();
        }
        canvas.restore();
        Paint paintA0A2 = AbstractC1601L6u.A0A();
        int i6 = this.$borderColor;
        float f5 = this.$scaleFactor;
        float f6 = this.$borderScale;
        AbstractC1601L6u.A1A(i6, paintA0A2);
        paintA0A2.setStrokeWidth(f5 * 3.5f * f6);
        canvas.drawPath(pathA00, paintA0A2);
        return bitmapCreateBitmap;
    }
}
