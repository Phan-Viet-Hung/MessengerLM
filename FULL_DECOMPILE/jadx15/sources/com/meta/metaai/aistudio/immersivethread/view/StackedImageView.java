package com.meta.metaai.aistudio.immersivethread.view;

import X.1iF;
import X.AbstractC1601L6u;
import X.C1728LBw;
import X.MZa;
import X.csz;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.facebook.common.callercontext.CallerContext;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StackedImageView extends FrameLayout {
    public CallerContext A00;
    public final C1728LBw A01;
    public final NetworkImageView A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedImageView(Context context) {
        this(context, null, 0, null);
        csz.A0q(context, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null);
        csz.A0q(context, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.view.NetworkImageView] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.view.NetworkImageView] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.view.NetworkImageView] */
    public StackedImageView(Context context, AttributeSet attributeSet, int i, CallerContext callerContext) {
        super(context, attributeSet, i);
        csz.A0q(context, 0);
        this.A00 = callerContext;
        int[] iArr = 1iF.A1u;
        if (callerContext == null) {
            callerContext = CallerContext.A0A("StackedImageView");
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                String string = typedArrayObtainStyledAttributes.getString(0);
                callerContext = string != null ? CallerContext.A0A(string) : callerContext;
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.A00 = callerContext;
        C1728LBw c1728LBw = new C1728LBw(context, null, 0);
        c1728LBw.A00 = callerContext;
        c1728LBw.A01 = new MZa();
        ?? networkImageView = new NetworkImageView(context, null, 0, callerContext);
        ?? networkImageView2 = new NetworkImageView(context, null, 0, c1728LBw.A00);
        networkImageView.setAlpha(0.0f);
        networkImageView2.setAlpha(0.0f);
        AbstractC1601L6u.A1K(c1728LBw, networkImageView, -1);
        AbstractC1601L6u.A1K(c1728LBw, networkImageView2, -1);
        c1728LBw.A02 = Arrays.asList(networkImageView, networkImageView2);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c1728LBw;
        ?? networkImageView3 = new NetworkImageView(context, null, 0, this.A00);
        networkImageView3.setVisibility(8);
        this.A02 = networkImageView3;
        AbstractC1601L6u.A1K(this, c1728LBw, -1);
        AbstractC1601L6u.A1K(this, networkImageView3, -1);
    }

    public /* synthetic */ StackedImageView(Context context, AttributeSet attributeSet, int i, CallerContext callerContext, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : callerContext);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedImageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null);
        csz.A0n(context);
    }
}
