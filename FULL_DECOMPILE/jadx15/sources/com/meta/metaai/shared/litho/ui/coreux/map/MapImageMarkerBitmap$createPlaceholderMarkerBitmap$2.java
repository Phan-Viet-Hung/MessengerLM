package com.meta.metaai.shared.litho.ui.coreux.map;

import X.04M;
import X.18k;
import X.1X3;
import X.5Bx;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.MU3;
import X.Vuz;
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
@DebugMetadata(c = "com.meta.metaai.shared.litho.ui.coreux.map.MapImageMarkerBitmap$createPlaceholderMarkerBitmap$2", f = "MapImageMarkerBitmap.kt", l = {}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MapImageMarkerBitmap$createPlaceholderMarkerBitmap$2 extends Vuz implements fum {
    public final /* synthetic */ int $borderColor;
    public final /* synthetic */ float $borderScale;
    public final /* synthetic */ 1X3 $customIconDrawer;
    public final /* synthetic */ int $fillColor;
    public final /* synthetic */ int $iconColor;
    public final /* synthetic */ boolean $isSelected;
    public final /* synthetic */ float $scaleFactor;
    public final /* synthetic */ int $shadowAlpha;
    public final /* synthetic */ float $shadowBlurRadius;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapImageMarkerBitmap$createPlaceholderMarkerBitmap$2(5Bx r2, 1X3 r3, float f, float f2, float f3, int i, int i2, int i3, int i4, boolean z) {
        super(2, r2);
        this.$scaleFactor = f;
        this.$isSelected = z;
        this.$shadowBlurRadius = f2;
        this.$shadowAlpha = i;
        this.$customIconDrawer = r3;
        this.$iconColor = i2;
        this.$fillColor = i3;
        this.$borderColor = i4;
        this.$borderScale = f3;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        float f = this.$scaleFactor;
        boolean z = this.$isSelected;
        float f2 = this.$shadowBlurRadius;
        int i = this.$shadowAlpha;
        return new MapImageMarkerBitmap$createPlaceholderMarkerBitmap$2(r13, this.$customIconDrawer, f, f2, this.$borderScale, i, this.$iconColor, this.$fillColor, this.$borderColor, z);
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
        int iMax = ((int) ((this.$shadowBlurRadius * f * 2.0f) + (Math.max(0.0f, 1.5f) * f))) + 2;
        int i = iMax * 2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) (27.0f * f)) + i, ((int) (33.0f * f)) + i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f2 = iMax;
        int i2 = this.$shadowAlpha;
        if (i2 > 0) {
            float f3 = this.$shadowBlurRadius;
            if (f3 > 0.0f) {
                Paint paintA0A = AbstractC1601L6u.A0A();
                paintA0A.setColor(Color.argb(i2, 0, 0, 0));
                paintA0A.setMaskFilter(new BlurMaskFilter(f3 * f, BlurMaskFilter.Blur.NORMAL));
                AbstractC1600L6t.A1K(paintA0A);
                canvas.drawPath(MU3.A00(f2 + (0.0f * f), (1.5f * f) + f2, f), paintA0A);
            }
        }
        Paint paintA0F = AbstractC1600L6t.A0F(1);
        paintA0F.setColor(this.$fillColor);
        Paint.Style style = Paint.Style.FILL;
        paintA0F.setStyle(style);
        Path pathA00 = MU3.A00(f2, f2, f);
        canvas.drawPath(pathA00, paintA0F);
        1X3 r3 = this.$customIconDrawer;
        if (r3 != null) {
            r3.invoke(canvas, new Float(f2), new Float(f2), new Float(f));
        } else {
            int i3 = this.$iconColor;
            Paint paintA0F2 = AbstractC1600L6t.A0F(1);
            AbstractC1601L6u.A1A(i3, paintA0F2);
            paintA0F2.setStrokeWidth(1.2f * f);
            paintA0F2.setStrokeCap(Paint.Cap.ROUND);
            paintA0F2.setStrokeJoin(Paint.Join.ROUND);
            float f4 = f2 + (13.5f * f);
            float f5 = f2 + (14.0f * f);
            float f6 = (((27.0f * f) * 0.38f) * 0.85f) / 2.0f;
            float f7 = f * 1.5f;
            canvas.drawRoundRect(new RectF(f4 - f6, f5 - f6, f4 + f6, f5 + f6), f7, f7, paintA0F2);
            Paint paintA0F3 = AbstractC1600L6t.A0F(1);
            paintA0F3.setColor(i3);
            paintA0F3.setStyle(style);
            Path pathA0G = AbstractC1600L6t.A0G();
            float f8 = 0.6f * f6;
            float f9 = (0.55f * f6) + f5;
            pathA0G.moveTo(f4 - f8, f9);
            pathA0G.lineTo(f4 - (0.05f * f6), f5 - (0.1f * f6));
            pathA0G.lineTo(f8 + f4, f9);
            pathA0G.close();
            canvas.drawPath(pathA0G, paintA0F3);
            canvas.drawCircle(f4 + (0.35f * f6), f5 - (0.3f * f6), f6 * 0.15f, paintA0F3);
        }
        Paint paintA0F4 = AbstractC1600L6t.A0F(1);
        int i4 = this.$borderColor;
        float f10 = this.$scaleFactor;
        float f11 = this.$borderScale;
        AbstractC1601L6u.A1A(i4, paintA0F4);
        paintA0F4.setStrokeWidth(f10 * 3.5f * f11);
        canvas.drawPath(pathA00, paintA0F4);
        return bitmapCreateBitmap;
    }
}
