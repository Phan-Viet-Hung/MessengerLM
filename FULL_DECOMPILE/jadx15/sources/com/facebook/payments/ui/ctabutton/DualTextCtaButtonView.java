package com.facebook.payments.ui.ctabutton;

import X.AjO;
import X.InterfaceC6663NQi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.widget.text.BetterTextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class DualTextCtaButtonView extends ConstraintLayout implements InterfaceC6663NQi {
    public AjO A00;
    public BetterTextView A01;
    public BetterTextView A02;
    public boolean A03;
    public GlyphView A04;

    public DualTextCtaButtonView(Context context) {
        super(context);
        this.A03 = true;
        A00(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A00(Context context) {
        this.A00 = new AjO();
        View.inflate(context, 2132803971, this);
        this.A01 = findViewById(2131428121);
        this.A02 = findViewById(2131428122);
        this.A04 = findViewById(2131428119);
        Drawable drawable = getContext().getDrawable(2132542671);
        if (drawable != null) {
            setBackground(drawable);
        }
    }

    public DualTextCtaButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A03 = true;
        A00(context);
    }

    public DualTextCtaButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A03 = true;
        A00(context);
    }
}
