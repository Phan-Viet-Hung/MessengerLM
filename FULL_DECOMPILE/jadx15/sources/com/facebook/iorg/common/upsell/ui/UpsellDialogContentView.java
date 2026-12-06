package com.facebook.iorg.common.upsell.ui;

import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class UpsellDialogContentView extends LinearLayout {
    public TextView A00;
    public TextView A01;
    public TextView A02;
    public TextView A03;

    public UpsellDialogContentView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        AbstractC1601L6u.A0F(this).inflate(2132805258, this);
        this.A03 = AbstractC1600L6t.A0K(this, 2131432475);
        this.A01 = AbstractC1600L6t.A0K(this, 2131432473);
        this.A02 = AbstractC1600L6t.A0K(this, 2131432474);
        this.A00 = AbstractC1600L6t.A0K(this, 2131432472);
        setOrientation(1);
        setVisibility(8);
    }

    public UpsellDialogContentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
