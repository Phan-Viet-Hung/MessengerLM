package com.meta.metaai.aistudio.immersivethread.view;

import X.002;
import X.02y;
import X.05s;
import X.1iF;
import X.2Qp;
import X.2Qr;
import X.8f3;
import X.8fL;
import X.8fR;
import X.8fX;
import X.8vy;
import X.8vz;
import X.AHY;
import X.ANQ;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.Fqo;
import X.Fv3;
import X.L8A;
import X.MZa;
import X.ViZ;
import X.Vkt;
import X.csz;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NetworkImageView extends AppCompatImageView {
    public CallerContext A00;
    public 02y A01;
    public Function1 A02;
    public Function3 A03;
    public boolean A04;
    public final MZa A05;
    public final L8A A06;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkImageView(Context context) {
        this(context, null, 0, null);
        csz.A0q(context, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A00(Fqo fqo) {
        setVisibility(0);
        AHY ahyAcV = 8fL.A01().AcV();
        2Qp r3 = Fv3.A0I(new 2Qr(2Qp.A0i));
        8fX r2 = 8fL.A03();
        Resources resources = getResources();
        csz.A0a(resources);
        8fR r10 = r2.A04(resources, r3, fqo, this.A00);
        Vkt vktA01 = 8fL.A01();
        csz.A0t(ahyAcV, ANQ.A00(1));
        vktA01.Aoh((Rect) null, (ContextChain) null, (ViZ) null, ahyAcV, r10, this.A06, this.A00);
        super.setImageDrawable(ahyAcV);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A01(NetworkImageView networkImageView, int i, int i2) {
        Matrix matrix = new Matrix();
        float measuredWidth = networkImageView.getMeasuredWidth();
        float f = i;
        float fMax = (float) Math.max(measuredWidth / f, networkImageView.getMeasuredHeight() / i2);
        matrix.postScale(fMax, fMax, 0.5f, 0.5f);
        matrix.postTranslate(AbstractC1600L6t.A00(measuredWidth, f * fMax), 0.0f);
        networkImageView.setImageMatrix(matrix);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A02(String str) {
        MZa mZa = this.A05;
        if (mZa.A00(str)) {
            Function1 function1 = this.A02;
            if (function1 != null) {
                function1.invoke(str);
                return;
            }
            return;
        }
        mZa.A00 = 02y.A00(Long.valueOf(002.A08()), str);
        if (str != null) {
            A00(8f3.A04(str, (Map) null));
        } else {
            super.setImageBitmap((Bitmap) null);
            setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = 05s.A06(-395912470);
        super/*android.view.View*/.onSizeChanged(i, i2, i3, i4);
        if (this.A04) {
            A01(this, AbstractC1602L6v.A0E(this.A01), AbstractC1602L6v.A0D(this.A01));
        }
        05s.A0C(1787718906, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            A00(new 8vy(bitmap));
        } else {
            super.setImageBitmap((Bitmap) null);
            setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageDrawable(Drawable drawable) {
        if (drawable != null) {
            A00(new 8vz(drawable));
        } else {
            super.setImageBitmap((Bitmap) null);
            setVisibility(8);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null);
        csz.A0q(context, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NetworkImageView(Context context, AttributeSet attributeSet, int i, CallerContext callerContext) {
        super(context, attributeSet, i);
        csz.A0q(context, 0);
        this.A00 = callerContext;
        this.A01 = new 02y(0, 0);
        this.A05 = new MZa();
        this.A06 = new L8A(this, 13);
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        CallerContext callerContextA0A = this.A00;
        int[] iArr = 1iF.A1T;
        if (callerContextA0A == null) {
            callerContextA0A = CallerContext.A0A("NetworkImageView");
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                String string = typedArrayObtainStyledAttributes.getString(0);
                callerContextA0A = string != null ? CallerContext.A0A(string) : callerContextA0A;
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.A00 = callerContextA0A;
    }

    public /* synthetic */ NetworkImageView(Context context, AttributeSet attributeSet, int i, CallerContext callerContext, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : callerContext);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkImageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null);
        csz.A0n(context);
    }
}
