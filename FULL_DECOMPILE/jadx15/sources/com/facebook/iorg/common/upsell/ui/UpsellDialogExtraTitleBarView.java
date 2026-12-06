package com.facebook.iorg.common.upsell.ui;

import X.4HW;
import X.AbstractC1601L6u;
import X.C5545Mrc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.picassolike.PicassoLikeViewStub;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class UpsellDialogExtraTitleBarView extends LinearLayout {
    public View A00;
    public C5545Mrc A01;

    public UpsellDialogExtraTitleBarView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        this.A01 = (C5545Mrc) 4HW.A0s(426);
        AbstractC1601L6u.A0F(this).inflate(2132805259, this);
        this.A00 = ((PicassoLikeViewStub) requireViewById(2131432481)).A00();
    }

    public UpsellDialogExtraTitleBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
