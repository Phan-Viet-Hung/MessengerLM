package com.meta.metaai.aistudio.immersivethread.view;

import X.0Rv;
import X.1iF;
import X.AbstractC1601L6u;
import X.C1729LBx;
import X.C1730LBy;
import X.MZa;
import X.bPK;
import X.csz;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.facebook.common.callercontext.CallerContext;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StackedMediaView extends FrameLayout {
    public CallerContext A00;
    public final C1729LBx A01;
    public final NetworkImageView A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedMediaView(Context context) {
        this(context, null, 0, null);
        csz.A0q(context, 0);
    }

    public final void A00() {
        for (C1730LBy c1730LBy : this.A01.A04) {
            c1730LBy.A05.A04 = true;
            ImmersiveVideoPlayerView immersiveVideoPlayerView = c1730LBy.A00;
            if (immersiveVideoPlayerView != null) {
                ((bPK) immersiveVideoPlayerView.A0I.getValue()).A05 = 0Rv.A01;
            }
            ImmersiveVideoPlayerView immersiveVideoPlayerView2 = c1730LBy.A00;
            if (immersiveVideoPlayerView2 != null) {
                Integer num = 0Rv.A01;
                immersiveVideoPlayerView2.A08 = num;
                ((bPK) immersiveVideoPlayerView2.A0I.getValue()).A06 = num;
            }
        }
        this.A02.A04 = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedMediaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null);
        csz.A0q(context, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.view.NetworkImageView] */
    public StackedMediaView(Context context, AttributeSet attributeSet, int i, CallerContext callerContext) {
        super(context, attributeSet, i);
        csz.A0q(context, 0);
        this.A00 = callerContext;
        int[] iArr = 1iF.A1v;
        if (callerContext == null) {
            callerContext = CallerContext.A0A("StackedMediaView");
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                String string = typedArrayObtainStyledAttributes.getString(0);
                callerContext = string != null ? CallerContext.A0A(string) : callerContext;
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.A00 = callerContext;
        C1729LBx c1729LBx = new C1729LBx(context, null, 0);
        c1729LBx.A01 = callerContext;
        c1729LBx.A02 = new MZa();
        callerContext = callerContext == null ? CallerContext.A0A("EmbodimentFadeMediaView") : callerContext;
        c1729LBx.A01 = callerContext;
        C1730LBy c1730LBy = new C1730LBy(context, callerContext);
        C1730LBy c1730LBy2 = new C1730LBy(context, c1729LBx.A01);
        c1730LBy.setAlpha(0.0f);
        c1730LBy2.setAlpha(0.0f);
        AbstractC1601L6u.A1K(c1729LBx, c1730LBy, -1);
        AbstractC1601L6u.A1K(c1729LBx, c1730LBy2, -1);
        c1729LBx.A04 = Arrays.asList(c1730LBy, c1730LBy2);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c1729LBx;
        ?? networkImageView = new NetworkImageView(context, null, 0, this.A00);
        networkImageView.setVisibility(8);
        this.A02 = networkImageView;
        AbstractC1601L6u.A1K(this, c1729LBx, -1);
        AbstractC1601L6u.A1K(this, networkImageView, -1);
    }

    public /* synthetic */ StackedMediaView(Context context, AttributeSet attributeSet, int i, CallerContext callerContext, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : callerContext);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedMediaView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null);
        csz.A0n(context);
    }
}
