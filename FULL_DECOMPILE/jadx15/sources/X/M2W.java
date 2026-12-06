package X;

import android.content.Context;
import android.view.View;
import com.facebook.widget.RoundedCornersFrameLayout;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M2W extends RoundedCornersFrameLayout {
    public final /* synthetic */ LG6 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M2W(Context context, LG6 lg6) {
        super(context);
        this.A00 = lg6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void offsetTopAndBottom(int i) {
        super/*android.view.View*/.offsetTopAndBottom(i);
        LG6 lg6 = this.A00;
        int i2 = LG6.A08;
        View view = lg6.A01;
        if (view instanceof InterfaceC6658NQd) {
            csz.A0p(view);
            if (view.isInLayout()) {
                return;
            }
            Object obj = lg6.A01;
            csz.A0t(obj, "null cannot be cast to non-null type com.facebook.nativetemplates.fb.action.custombottomsheet2.OffsettableObserver");
            ((View) ((InterfaceC6658NQd) obj)).requestLayout();
        }
    }

    public void onMeasure(int i, int i2) {
        LG6 lg6 = this.A00;
        int i3 = LG6.A08;
        int size = View.MeasureSpec.getSize(i2);
        int i4 = size - lg6.A03;
        if (i4 >= 0) {
            size = i4;
        }
        super/*com.facebook.widget.CustomFrameLayout*/.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
    }
}
