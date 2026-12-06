package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.resources.ui.FbTextView;
import com.facebook.widget.CustomFrameLayout;

/* JADX INFO: renamed from: X.Ly1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3742Ly1 extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 1PX A00;
    public 1PX[] A01;

    public C3742Ly1() {
        super("QplOverlayDuration");
    }

    public static final FrameLayout A04(Context context) {
        CustomFrameLayout customFrameLayout = new CustomFrameLayout(context);
        18l.A11(customFrameLayout, -1);
        FbTextView fbTextView = new FbTextView(context);
        fbTextView.setTextColor(Fv3.A01(context, 1js.A09));
        fbTextView.setGravity(17);
        fbTextView.setTextSize(2, 12.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 16;
        fbTextView.setLayoutParams(layoutParams);
        customFrameLayout.addView(fbTextView);
        return customFrameLayout;
    }

    public void A0Z(int i, Object obj) {
        if (i == 0) {
            ViewGroup viewGroup = (ViewGroup) obj;
            1PX r0 = this.A00;
            long jA04 = 001.A04(r0 != null ? r0.A00 : null);
            View childAt = viewGroup.getChildAt(0);
            csz.A0t(childAt, "null cannot be cast to non-null type com.facebook.resources.ui.FbTextView");
            ((TextView) childAt).setText(iNY.A00(jA04));
        }
    }

    public 1PX[] A0h() {
        return this.A01;
    }

    public void A0q(1PS r7, 1OT r8, 1Oh r9, 1Nv r10, int i, int i2) {
        csz.A0q(r7, 0);
        csz.A0q(r10, 4);
        FrameLayout frameLayoutA04 = A04(r7.A0B);
        View childAt = frameLayoutA04.getChildAt(0);
        csz.A0t(childAt, "null cannot be cast to non-null type com.facebook.resources.ui.FbTextView");
        ((TextView) childAt).setText(iNY.A00(9999L));
        frameLayoutA04.measure(i, i2);
        r10.A01 = frameLayoutA04.getMeasuredWidth() + AbstractC1602L6v.A0B(r7, 2J6.A0d(4));
        r10.A00 = frameLayoutA04.getMeasuredHeight();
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
                1PX r1 = this.A00;
                1PX r0 = ((C3742Ly1) r5).A00;
                if (r1 != null) {
                    if (!r1.equals(r0)) {
                    }
                } else if (r0 != null) {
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
        csz.A0n(context);
        return A04(context);
    }
}
