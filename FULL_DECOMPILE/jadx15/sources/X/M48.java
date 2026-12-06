package X;

import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class M48 extends M4E {
    public Paint A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final int A04;
    public final C4700Ma9 A05;
    public final Integer A06;
    public final int A07;

    public M48(DisplayMetrics displayMetrics, C4700Ma9 c4700Ma9, Integer num, int i, int i2, int i3) {
        super(displayMetrics, i);
        this.A06 = num;
        this.A04 = i;
        this.A05 = c4700Ma9;
        this.A03 = i3;
        this.A07 = 20T.A01(TypedValue.applyDimension(1, 1.0f, displayMetrics));
        super.A01 = i2;
        super.A01 = i2;
        float fApplyDimension = TypedValue.applyDimension(2, 2.0f, displayMetrics);
        this.A01 = fApplyDimension;
        float fApplyDimension2 = TypedValue.applyDimension(2, 8.0f, displayMetrics);
        this.A02 = fApplyDimension2;
        float f = super.A00;
        float f2 = fApplyDimension + fApplyDimension2;
        super.A00 = f >= f2 ? f : f2;
    }

    @Override // X.AbstractC5425Mpg, android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        int i;
        float f;
        C4700Ma9 c4700Ma9 = this.A05;
        if (c4700Ma9 == null) {
            return super.getLeadingMargin(z);
        }
        int i2 = this.A04;
        int iA00 = c4700Ma9.A00(i2) + c4700Ma9.A03;
        if (i2 != 0) {
            if (i2 == 1) {
                f = 0.7f;
            } else if (i2 != 2) {
                i = 0;
            } else {
                f = 0.715f;
            }
            i = (int) (c4700Ma9.A00 * f);
        } else {
            i = c4700Ma9.A01;
        }
        return iA00 + i + this.A07;
    }
}
