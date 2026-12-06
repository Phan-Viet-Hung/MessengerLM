package com.facebook.payments.p2m.attachreceipt.ui;

import X.08k;
import X.csz;
import android.content.Context;
import android.util.AttributeSet;
import com.facebook.litho.LithoView;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class PhotoPickerEmptyView extends CustomFrameLayout {
    public final LithoView A00;
    public final BetterTextView A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoPickerEmptyView(Context context) {
        this(context, null, 0);
        csz.A0q(context, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoPickerEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        csz.A0q(context, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PhotoPickerEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        csz.A0n(context);
        A0a(2132804892);
        this.A00 = 08k.A01(this, 2131429042);
        this.A01 = 08k.A01(this, 2131429043);
    }

    public /* synthetic */ PhotoPickerEmptyView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
