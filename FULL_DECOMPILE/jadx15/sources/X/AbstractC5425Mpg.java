package X;

import android.graphics.Paint;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: renamed from: X.Mpg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5425Mpg implements LeadingMarginSpan {
    public float A00;
    public int A01;
    public Paint A02;

    public void A00(Paint paint) {
        Paint paint2;
        boolean z = this instanceof M4A;
        Paint paint3 = this.A02;
        if (z) {
            if (paint3 != null) {
                return;
            }
            paint2 = new Paint(paint);
            paint2.setColor(paint2.getColor());
            AbstractC1600L6t.A1K(paint2);
            paint2.setTextAlign(Paint.Align.RIGHT);
        } else {
            if (paint3 != null) {
                return;
            }
            paint2 = new Paint(paint);
            paint2.setColor(this.A01);
            AbstractC1600L6t.A1K(paint2);
        }
        this.A02 = paint2;
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return (int) this.A00;
    }
}
