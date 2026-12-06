package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class M4E extends AbstractC5425Mpg {
    public M4E(DisplayMetrics displayMetrics, int i) {
        this.A01 = -16777216;
        this.A00 = TypedValue.applyDimension(2, 20.0f, displayMetrics);
        this.A00 = i == 0 ? 0.0f : TypedValue.applyDimension(2, 22.0f, displayMetrics) + (i * TypedValue.applyDimension(2, 19.0f, displayMetrics));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) throws 0Up {
        Paint paint2;
        StringBuilder sbA0u;
        String strA0j;
        float f;
        float f2;
        float f3;
        float f4;
        Paint.Align align;
        Paint paint3;
        Paint paint4;
        float f5;
        float f6;
        float f7;
        float f8;
        Paint.Style style;
        if (!(this instanceof M48)) {
            M4C m4c = (M4C) this;
            if (m4c instanceof M4A) {
                M4A m4a = (M4A) m4c;
                AbstractC1602L6v.A1S(canvas, paint, charSequence);
                if (((Spanned) charSequence).getSpanStart(m4a) != i6) {
                    return;
                }
                m4a.A00(paint);
                paint2 = ((AbstractC5425Mpg) m4a).A02;
                if (paint2 == null) {
                    return;
                }
                strA0j = m4a.A01;
                f = i;
                f2 = i2;
                f3 = ((AbstractC5425Mpg) m4a).A00;
                f4 = m4a.A00;
            } else {
                AbstractC1602L6v.A1S(canvas, paint, charSequence);
                if (((Spanned) charSequence).getSpanStart(m4c) != i6) {
                    return;
                }
                m4c.A00(paint);
                paint2 = ((AbstractC5425Mpg) m4c).A02;
                if (paint2 == null) {
                    return;
                }
                int i8 = m4c.A01;
                if (m4c.A02 == 4) {
                    sbA0u = AbstractC1601L6u.A13(i8);
                } else {
                    int i9 = i8;
                    StringBuilder sbA0q = 001.A0q();
                    while (i9 > 0) {
                        int i10 = i9 - 1;
                        sbA0q.append((char) ((i10 % 26) + 97));
                        i9 = i10 / 26;
                    }
                    sbA0q.reverse();
                    sbA0u = 001.A0u(sbA0q.toString());
                }
                strA0j = 001.A0j(".", sbA0u);
                if (i8 < 10) {
                    strA0j = 0SF.A0b(" ", strA0j);
                }
                f = i;
                f2 = i2;
                f3 = ((AbstractC5425Mpg) m4c).A00;
                f4 = m4c.A00;
            }
            float f9 = f + (f2 * (f3 - f4));
            float f10 = i4;
            csz.A0q(strA0j, 1);
            if (i2 != -1) {
                canvas.drawText(strA0j, f9, f10, paint2);
                return;
            }
            Paint.Align textAlign = paint2.getTextAlign();
            if (textAlign != null) {
                try {
                    int i11 = MVU.A00[textAlign.ordinal()];
                    if (i11 == 1) {
                        align = Paint.Align.RIGHT;
                    } else if (i11 == 2) {
                        align = Paint.Align.LEFT;
                    } else if (i11 == 3) {
                        align = Paint.Align.CENTER;
                    }
                    paint2.setTextAlign(align);
                    canvas.drawText(0SF.A0b("\u200f", strA0j), f9, f10, paint2);
                    paint2.setTextAlign(textAlign);
                    return;
                } catch (Throwable th) {
                    paint2.setTextAlign(textAlign);
                    throw th;
                }
            }
            throw 18k.A1A();
        }
        M48 m48 = (M48) this;
        AbstractC1602L6v.A1S(canvas, paint, charSequence);
        C4700Ma9 c4700Ma9 = m48.A05;
        boolean z2 = charSequence instanceof Spanned;
        if (c4700Ma9 != null) {
            if (z2 && ((Spanned) charSequence).getSpanStart(m48) == i6) {
                int i12 = m48.A03;
                if (i12 == 0) {
                    style = paint.getStyle();
                    AbstractC1600L6t.A1K(paint);
                    float fA01 = AbstractC1600L6t.A01(i3 + i4) + 6.0f;
                    int i13 = c4700Ma9.A03;
                    canvas.drawCircle(i + (i2 * (c4700Ma9.A00(m48.A04) + i13)), fA01, i13, paint);
                } else {
                    if (i12 == 1) {
                        Paint.Style style2 = paint.getStyle();
                        float strokeWidth = paint.getStrokeWidth();
                        AbstractC1600L6t.A1J(paint);
                        paint.setStrokeWidth(c4700Ma9.A05);
                        float fA02 = AbstractC1600L6t.A01(i3 + i4) + 6.0f;
                        int i14 = c4700Ma9.A04;
                        canvas.drawCircle(i + (i2 * (c4700Ma9.A00(m48.A04) + i14)), fA02, i14, paint);
                        paint.setStyle(style2);
                        paint.setStrokeWidth(strokeWidth);
                        return;
                    }
                    if (i12 != 2) {
                        return;
                    }
                    int i15 = c4700Ma9.A06 / 2;
                    style = paint.getStyle();
                    AbstractC1600L6t.A1K(paint);
                    float fA03 = AbstractC1600L6t.A01(i3 + i4) + 6.0f;
                    float fA00 = i + (i2 * (c4700Ma9.A00(m48.A04) + i15));
                    float f11 = i15;
                    canvas.drawRect(fA00 - f11, fA03 - f11, fA00 + f11, fA03 + f11, paint);
                }
                paint.setStyle(style);
                return;
            }
            return;
        }
        if (z2 && ((Spanned) charSequence).getSpanStart(m48) == i6) {
            m48.A00(paint);
            if (m48.A00 == null) {
                Paint paint5 = new Paint(paint);
                m48.A00 = paint5;
                paint5.setColor(((AbstractC5425Mpg) m48).A01);
                Paint paint6 = m48.A00;
                if (paint6 != null) {
                    AbstractC1600L6t.A1J(paint6);
                }
            }
            float f12 = m48.A01;
            float f13 = i + (i2 * (((AbstractC5425Mpg) m48).A00 - m48.A02));
            if (f12 >= f13) {
                f13 = f12;
            }
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            float f14 = (((fontMetricsInt.top + i4) + (fontMetricsInt.bottom + i4)) + f12) / 2.0f;
            int iIntValue = m48.A06.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    paint4 = ((AbstractC5425Mpg) m48).A02;
                    if (paint4 == null) {
                        return;
                    }
                    f5 = f13 - f12;
                    float f15 = f12 / 3.0f;
                    f6 = f14 - f15;
                    f7 = f13 + f12;
                    f8 = f14 + f15;
                } else if (iIntValue == 2) {
                    paint3 = m48.A00;
                } else {
                    if (iIntValue != 3) {
                        throw 18k.A1A();
                    }
                    paint4 = ((AbstractC5425Mpg) m48).A02;
                    if (paint4 == null) {
                        return;
                    }
                    f5 = f13 - f12;
                    f6 = f14 - f12;
                    f7 = f13 + f12;
                    f8 = f14 + f12;
                }
                canvas.drawRect(f5, f6, f7, f8, paint4);
                return;
            }
            paint3 = ((AbstractC5425Mpg) m48).A02;
            if (paint3 != null) {
                canvas.drawCircle(f13, f14, f12, paint3);
            }
        }
    }
}
