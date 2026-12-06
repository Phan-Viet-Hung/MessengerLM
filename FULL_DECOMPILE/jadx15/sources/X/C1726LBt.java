package X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: X.LBt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1726LBt extends FrameLayout {
    public int A00;
    public Rect A01;
    public View A02;
    public View A03;
    public EnumC4111MCg A04;
    public Integer A05;
    public Integer A06;
    public Integer A07;

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        csz.A0q(motionEvent, 0);
        return (motionEvent.getActionMasked() == 0 && this.A01.contains((int) motionEvent.getX(), (int) motionEvent.getY())) || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:12:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0074  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) throws 0Up {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.A03;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Point point = new Point(iArr[0], iArr[1]);
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr2);
        Point point2 = new Point(iArr2[0], iArr2[1]);
        int width = point.x - point2.x;
        int i5 = point.y - point2.y;
        this.A01.set(width, i5, view.getWidth() + width, view.getHeight() + i5);
        int i6 = i4 - i2;
        int height = (point.y - point2.y) + view.getHeight();
        View view2 = this.A02;
        int measuredHeight = view2.getMeasuredHeight() + height;
        boolean z2 = (point.y - point2.y) - view2.getMeasuredHeight() >= 0;
        boolean z3 = measuredHeight <= i6;
        int iIntValue = this.A07.intValue();
        if (iIntValue == 2) {
            int height2 = (point.y - point2.y) + (view.getHeight() / 2);
            int measuredHeight2 = view2.getMeasuredHeight();
            Integer num = this.A06;
            if (num == null || height2 != this.A00) {
                height = 1Zw.A04(height2 - (measuredHeight2 / 2), 0, Math.max(0, i6 - measuredHeight2));
                if (measuredHeight2 > 0) {
                    this.A06 = Integer.valueOf(height);
                    this.A00 = height2;
                }
            } else {
                height = 1Zw.A04(num.intValue(), 0, Math.max(0, i6 - measuredHeight2));
            }
        } else if (iIntValue == 0) {
            if (z2) {
                height = ((point.y - point2.y) - view2.getMeasuredHeight()) - 4al.A02(18l.A0A(getContext()), 4MF.A00((4sq) null).A04(this.A04.themeSpacing));
            }
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            if (!z3) {
                if (z2) {
                    height = ((point.y - point2.y) - view2.getMeasuredHeight()) - 4al.A02(18l.A0A(getContext()), 4MF.A00((4sq) null).A04(this.A04.themeSpacing));
                }
            }
        }
        int i7 = i3 - i;
        int iIntValue2 = this.A05.intValue();
        if (iIntValue2 != 0) {
            if (iIntValue2 == 1) {
                width = (width + view.getWidth()) - view2.getMeasuredWidth();
            } else {
                if (iIntValue2 != 2) {
                    throw 18k.A1A();
                }
                int width2 = width + (view.getWidth() / 2);
                int measuredWidth = view2.getMeasuredWidth();
                width = 1Zw.A04(width2 - (measuredWidth / 2), 0, Math.max(0, i7 - measuredWidth));
            }
        }
        AbstractC1604L6x.A0p(view2, Math.max(0, Math.min(width, i7 - view2.getMeasuredWidth())), height);
    }
}
