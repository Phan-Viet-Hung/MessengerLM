package com.facebook.resources.ui;

import X.05s;
import X.0AL;
import X.4tg;
import X.7Bs;
import X.C5965MyQ;
import X.C5966MyR;
import X.NSO;
import android.content.Context;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class FbAutoFitTextView extends 4tg {
    public int A00;
    public NSO A01;
    public int A02;
    public Rect A03;
    public TextPaint A04;
    public final NSO A05;

    public FbAutoFitTextView(Context context) {
        super(context);
        this.A05 = new C5965MyQ(this);
        this.A01 = new C5966MyR(this);
        A02();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A00() {
        Rect rect = this.A03;
        if (rect != null) {
            TextPaint textPaint = this.A04;
            int i = this.A02;
            int i2 = this.A00;
            NSO nso = this.A05;
            rect.right = (getMeasuredWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
            int measuredHeight = (getMeasuredHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom();
            rect.bottom = measuredHeight;
            if (rect.right <= 0 || measuredHeight == 0) {
                return;
            }
            int i3 = i2 + 1;
            while (i3 <= i) {
                int i4 = (i3 + i) / 2;
                textPaint.reset();
                textPaint.set(getPaint());
                textPaint.setTextSize(i4);
                CharSequence text = getText();
                if (text == null || text.length() == 0) {
                    if (getHint() != null) {
                        text = getHint();
                    }
                    if (text == null) {
                        text = "";
                    }
                }
                StaticLayout staticLayout = new StaticLayout(text, textPaint, rect.width(), Layout.Alignment.ALIGN_CENTER, getLineSpacingMultiplier(), getLineSpacingExtra(), true);
                int maxLines = getMaxLines();
                if ((maxLines == -1 || staticLayout.getLineCount() <= maxLines) && staticLayout.getHeight() <= rect.bottom) {
                    i3 = i4 + 1;
                    i2 = i4;
                } else {
                    i = i4 - 1;
                }
            }
            nso.F5Q(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A02() {
        this.A03 = new Rect();
        this.A04 = new TextPaint();
        this.A00 = 0AL.A02(getContext(), 8.0f);
        this.A02 = (int) getTextSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = 05s.A06(-388708414);
        super/*android.view.View*/.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            A00();
        }
        05s.A0C(364400852, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super/*android.widget.TextView*/.onTextChanged(charSequence, i, i2, i3);
        A00();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super/*android.widget.TextView*/.setText(charSequence, bufferType);
        A00();
    }

    public void setTextSize(float f) {
        this.A02 = (int) f;
        A00();
    }

    public FbAutoFitTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        4tg.A01(context, attributeSet, this);
        this.A05 = new C5965MyQ(this);
        this.A01 = new C5966MyR(this);
        A02();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextSize(int i, float f) {
        this.A02 = (int) TypedValue.applyDimension(i, f, 7Bs.A0D(getContext()));
        A00();
    }

    public FbAutoFitTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        4tg.A01(context, attributeSet, this);
        this.A05 = new C5965MyQ(this);
        this.A01 = new C5966MyR(this);
        A02();
    }

    public FbAutoFitTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        4tg.A01(context, attributeSet, this);
        this.A05 = new C5965MyQ(this);
        this.A01 = new C5966MyR(this);
        A02();
    }
}
