package com.facebook.picassolike;

import X.001;
import X.18n;
import X.1DD;
import X.AbstractC1601L6u;
import X.C5545Mrc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class PicassoLikeViewStub extends View {
    public final C5545Mrc A00;

    public PicassoLikeViewStub(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final View A00() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            throw 18n.A0O(parent, "PicassoLikeViewStub must have a non-null ViewGroup viewParent: ");
        }
        LayoutInflater layoutInflaterA0F = AbstractC1601L6u.A0F(this);
        if (this.A00 == null) {
            throw 001.A0P();
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        View viewInflate = layoutInflaterA0F.inflate(2132803969, viewGroup, false);
        viewInflate.setId(getId());
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
            return viewInflate;
        }
        viewGroup.addView(viewInflate, iIndexOfChild);
        return viewInflate;
    }

    public /* synthetic */ PicassoLikeViewStub(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public PicassoLikeViewStub(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = (C5545Mrc) 1DD.A00(426).orNull();
    }
}
