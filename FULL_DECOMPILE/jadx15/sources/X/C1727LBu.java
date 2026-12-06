package X;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LBu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1727LBu extends FrameLayout {
    public View A00;
    public MWP A01;
    public Function0 A02;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        MWP mwp;
        if (!super.dispatchKeyEvent(keyEvent) && keyEvent != null) {
            if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (mwp = this.A01) == null) {
                return false;
            }
            mwp.A00.A01();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(-828305327);
        super.onDetachedFromWindow();
        Function0 function0 = this.A02;
        if (function0 != null) {
            function0.invoke();
        }
        05s.A0C(-1881080549, iA06);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        int i;
        int iA05 = 05s.A05(1882521317);
        MWP mwp = this.A01;
        if (mwp == null || motionEvent == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            i = -881148256;
        } else {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int[] iArr = {0, 0};
                View view = this.A00;
                view.getLocationInWindow(iArr);
                int paddingLeft = iArr[0] + view.getPaddingLeft();
                int paddingTop = iArr[1] + view.getPaddingTop();
                int width = (view.getWidth() + paddingLeft) - view.getPaddingRight();
                int height = (view.getHeight() + paddingTop) - view.getPaddingBottom();
                if (x < paddingLeft || x > width || y < paddingTop || y > height) {
                    mwp.A00.A01();
                    zOnTouchEvent = true;
                } else {
                    zOnTouchEvent = super.onTouchEvent(motionEvent);
                }
            } else if (actionMasked != 4) {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } else {
                mwp.A00.A01();
                zOnTouchEvent = true;
            }
            i = -1106885371;
        }
        05s.A0B(i, iA05);
        return zOnTouchEvent;
    }
}
