package X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ProgressBar;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LyA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3751LyA extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A06)
    public Drawable A00;

    public C3751LyA() {
        super("ProgressDup");
    }

    public static Drawable A04(1PS r7, int i) {
        TypedArray typedArrayA05 = r7.A05(i, BtR.A01);
        int indexCount = typedArrayA05.getIndexCount();
        Drawable drawable = null;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayA05.getIndex(i2);
            if (index == 0) {
                drawable = r7.A0B.getDrawable(typedArrayA05.getResourceId(index, 0));
            }
        }
        typedArrayA05.recycle();
        return drawable;
    }

    public /* bridge */ /* synthetic */ 51q A0j() {
        return new C5724MuW();
    }

    public void A0k(1PS r3) {
        Drawable drawableA04 = this.A00;
        if (drawableA04 == null) {
            drawableA04 = A04(r3, R.attr.progressBarStyle);
        }
        ((C5724MuW) 1Nm.A02(r3)).A00 = drawableA04;
    }

    public void A0n(51q r2, 51q r3) {
        ((C5724MuW) r2).A00 = ((C5724MuW) r3).A00;
    }

    public void A0p(1PS r2) {
        Drawable drawableA04 = A04(r2, 0);
        if (drawableA04 != null) {
            this.A00 = drawableA04;
        }
    }

    public void A0q(1PS r2, 1OT r3, 1Oh r4, 1Nv r5, int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 0 || View.MeasureSpec.getMode(i2) != 0) {
            34e.A04(r5, i, i2);
        } else {
            r5.A01 = 50;
            r5.A00 = 50;
        }
    }

    public void A0s(1PS r2, 1Oh r3, Object obj) {
        ProgressBar progressBar = (ProgressBar) obj;
        Drawable drawable = ((C5724MuW) 1Nm.A02(r2)).A00;
        if (drawable != null) {
            progressBar.setIndeterminateDrawable(drawable);
        }
    }

    public void A0u(1PS r2, 1Oh r3, Object obj) {
        1Nm.A02(r2);
        ((ProgressBar) obj).setIndeterminateDrawable(null);
    }

    public boolean canMeasure() {
        return true;
    }

    public 2Gc getMountType() {
        return 2Gc.A04;
    }

    public boolean isEquivalentProps(1Jx r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                Drawable drawable = this.A00;
                Drawable drawable2 = ((C3751LyA) r5).A00;
                if (drawable != null) {
                    if (!drawable.equals(drawable2)) {
                    }
                } else if (drawable2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public boolean isPureRender() {
        return true;
    }

    public Object onCreateMountContent(Context context) {
        return new LCJ(context);
    }
}
