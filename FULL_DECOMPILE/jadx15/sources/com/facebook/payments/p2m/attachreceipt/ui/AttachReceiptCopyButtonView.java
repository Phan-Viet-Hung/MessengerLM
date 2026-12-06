package com.facebook.payments.p2m.attachreceipt.ui;

import X.0Rv;
import X.20b;
import X.AbstractC1600L6t;
import X.L8W;
import X.ady;
import X.csz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.fds.FDSButton;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.widget.CustomFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AttachReceiptCopyButtonView extends CustomFrameLayout {
    public View.OnClickListener A00;
    public LinearLayout A01;
    public LithoView A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AttachReceiptCopyButtonView(Context context) {
        this(context, null, 0);
        csz.A0q(context, 0);
    }

    public final void A0b(Context context, boolean z) {
        LithoView lithoView = this.A02;
        20b r0 = ComponentTree.A04(new FDSButton(z ? ady.A5g : ady.A6z, null, 0Rv.A0Y, 0Rv.A01, 0Rv.A00, context.getString(z ? 2132021697 : 2132021791), L8W.A03(this, 120), false, true, false), lithoView.A0B);
        r0.A02(false);
        AbstractC1600L6t.A1S(r0, lithoView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.A00 = onClickListener;
        super/*android.view.View*/.setOnClickListener(onClickListener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AttachReceiptCopyButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        csz.A0q(context, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AttachReceiptCopyButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        csz.A0n(context);
        A0a(2132803891);
        this.A01 = (LinearLayout) requireViewById(2131428622);
        this.A02 = requireViewById(2131428621);
    }

    public /* synthetic */ AttachReceiptCopyButtonView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
