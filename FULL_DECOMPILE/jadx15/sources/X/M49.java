package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M49 extends AbstractC5425Mpg {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public Path A06;
    public RectF A07;
    public float[] A08;
    public int[] A09;
    public int A0A;
    public int A0B;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    /* JADX WARN: Code duplicated, block: B:6:0x0024 A[PHI: r11
      0x0024: PHI (r11v2 java.lang.Integer) = (r11v0 java.lang.Integer), (r11v3 java.lang.Integer) binds: [B:70:0x0122, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0031  */
    /* JADX WARN: Type inference failed for: r4v0, types: [boolean] */
    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) throws 0S4 {
        Integer numValueOf;
        int i8;
        int i9;
        int i10;
        int i11;
        int spanEnd;
        Integer numValueOf2;
        ?? A1Q = 18m.A1Q(canvas, paint);
        csz.A0k(charSequence);
        csz.A0e(layout);
        A00(paint);
        boolean z2 = charSequence instanceof Spanned;
        Integer num = null;
        if (z2) {
            int spanStart = ((Spanned) charSequence).getSpanStart(this);
            numValueOf = Integer.valueOf(spanStart);
            if (spanStart >= 0) {
                spanEnd = ((Spanned) charSequence).getSpanEnd(this);
                numValueOf2 = Integer.valueOf(spanEnd);
                if (spanEnd > 0) {
                    num = numValueOf2;
                }
            } else {
                numValueOf = null;
                if (z2) {
                    spanEnd = ((Spanned) charSequence).getSpanEnd(this);
                    numValueOf2 = Integer.valueOf(spanEnd);
                    if (spanEnd > 0) {
                        num = numValueOf2;
                    }
                }
            }
        } else {
            numValueOf = null;
            if (z2) {
                spanEnd = ((Spanned) charSequence).getSpanEnd(this);
                numValueOf2 = Integer.valueOf(spanEnd);
                if (spanEnd > 0) {
                    num = numValueOf2;
                }
            }
        }
        int lineForOffset = layout.getLineForOffset(i6);
        if (numValueOf != null) {
            int i12 = this.A05;
            int iIntValue = numValueOf.intValue();
            if (iIntValue != i12 || i6 <= (i10 = this.A04)) {
                this.A0B = 0;
                this.A04 = iIntValue;
                i10 = iIntValue;
                this.A05 = iIntValue;
            }
            int i13 = this.A0B;
            1L5 r1 = 1Zw.A0H(i10, i6);
            if ((r1 instanceof Collection) && 18k.A1X(r1)) {
                i11 = 0;
            } else {
                Iterator it = r1.iterator();
                i11 = 0;
                while (it.hasNext()) {
                    if (charSequence.charAt(18k.A06(it)) == '\n' && (i11 = i11 + 1) < 0) {
                        3Bc.A0K();
                        throw 0S4.createAndThrow();
                    }
                }
            }
            i8 = i13 + i11;
            this.A0B = i8;
            this.A04 = i6;
        } else {
            i8 = this.A0A;
            this.A0B = i8;
        }
        int[] iArr = this.A09;
        if (iArr == null || i8 < 0 || i8 >= iArr.length || (i9 = iArr[i8]) < A1Q) {
            i9 = 1;
        }
        boolean zA0q = numValueOf != null ? 002.A0q(lineForOffset, layout.getLineForOffset(numValueOf.intValue())) : 002.A0o(this.A0A);
        boolean zA0q2 = num != null ? 002.A0q(lineForOffset, layout.getLineForOffset(num.intValue() - (A1Q == true ? 1 : 0))) : 002.A0q(this.A0A, this.A03 - (A1Q == true ? 1 : 0));
        int i14 = 0;
        do {
            float f = i14 * this.A00;
            float f2 = i;
            float f3 = i2 == -1 ? (f2 - f) - this.A01 : f2 + f;
            RectF rectF = this.A07;
            rectF.set(f3, i3, this.A01 + f3, i5);
            float[] fArr = this.A08;
            int length = fArr.length;
            int i15 = 0;
            while (i15 < length) {
                fArr[i15] = (i15 >= 4 ? !zA0q2 : !zA0q) ? 0.0f : this.A02;
                i15++;
            }
            Path path = this.A06;
            path.reset();
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            Paint paint2 = super.A02;
            if (paint2 != null) {
                canvas.drawPath(path, paint2);
            }
            i14++;
        } while (i14 < i9);
        int i16 = this.A0A + 1;
        this.A0A = i16;
        if (i16 >= this.A03) {
            this.A0A = 0;
        }
    }
}
