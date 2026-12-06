package com.facebook.messaging.msys.thread.aibot.nullstate.view;

import X.05s;
import X.8C3;
import X.C5026Mfd;
import X.C5993Mz0;
import X.csz;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AiBotNullStateSpaceView extends FrameLayout {
    public int A00;
    public final C5026Mfd A01;
    public final C5993Mz0 A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiBotNullStateSpaceView(Context context) {
        this(context, null, 0);
        csz.A0q(context, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = 05s.A06(-521743833);
        super.onAttachedToWindow();
        8C3.A02(this.A02);
        05s.A0C(1981418460, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(386447223);
        super.onDetachedFromWindow();
        8C3.A03(this.A02);
        05s.A0C(1112866603, iA06);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.A00);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiBotNullStateSpaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        csz.A0q(context, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiBotNullStateSpaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        csz.A0n(context);
        Resources resources = getResources();
        csz.A0a(resources);
        this.A01 = new C5026Mfd(resources);
        this.A02 = new C5993Mz0(this);
    }

    public /* synthetic */ AiBotNullStateSpaceView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
