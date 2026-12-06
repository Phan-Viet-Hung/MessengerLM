package X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: X.LBf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1713LBf extends ViewGroup {
    public float A00;
    public int A01;
    public java.util.Map A02;

    public final void A00(View view, String str) {
        csz.A0q(str, 1);
        java.util.Map map = this.A02;
        map.put(str, Integer.valueOf(map.size()));
        super.addView(view);
        view.setOutlineProvider(new C1718LBk(this, 2));
        view.setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getChildCount() != 0) {
            int childCount = getChildCount();
            if (childCount == 1) {
                View childAt = getChildAt(0);
                childAt.layout(getPaddingLeft(), getPaddingTop(), getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingTop() + childAt.getMeasuredHeight());
                return;
            }
            if (childCount == 2) {
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int paddingTop = getPaddingTop();
                int childCount2 = getChildCount();
                for (int i5 = 0; i5 < childCount2; i5++) {
                    View childAt2 = getChildAt(i5);
                    AbstractC1604L6x.A0p(childAt2, getPaddingLeft() + ((width - childAt2.getMeasuredWidth()) / 2), paddingTop);
                    paddingTop += childAt2.getMeasuredHeight() + this.A01;
                }
                return;
            }
            if (childCount != 3) {
                int iMin = Math.min(getChildCount(), 4);
                for (int i6 = 0; i6 < iMin; i6++) {
                    View childAt3 = getChildAt(i6);
                    int paddingLeft = getPaddingLeft();
                    int measuredWidth = childAt3.getMeasuredWidth();
                    int i7 = this.A01;
                    AbstractC1604L6x.A0p(childAt3, paddingLeft + ((i6 % 2) * (measuredWidth + i7)), getPaddingTop() + ((i6 / 2) * (childAt3.getMeasuredHeight() + i7)));
                }
                return;
            }
            View childAt4 = getChildAt(0);
            childAt4.layout(getPaddingLeft(), getPaddingTop(), getPaddingLeft() + childAt4.getMeasuredWidth(), getPaddingTop() + childAt4.getMeasuredHeight());
            int paddingTop2 = getPaddingTop() + childAt4.getMeasuredHeight();
            int i8 = this.A01;
            int i9 = paddingTop2 + i8;
            int childCount3 = getChildCount();
            for (int i10 = 1; i10 < childCount3; i10++) {
                View childAt5 = getChildAt(i10);
                AbstractC1604L6x.A0p(childAt5, getPaddingLeft() + ((i10 - 1) * (childAt5.getMeasuredWidth() + i8)), i9);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iResolveSize;
        int paddingTop;
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom();
        if (getChildCount() == 0) {
            iResolveSize = View.resolveSize(getPaddingLeft() + getPaddingRight(), i);
            paddingTop = getPaddingTop();
        } else {
            int childCount = getChildCount();
            if (childCount == 1) {
                getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childCount == 2) {
                int iMin = Math.min(size, (size2 - this.A01) / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                int childCount2 = getChildCount();
                for (int i3 = 0; i3 < childCount2; i3++) {
                    getChildAt(i3).measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
            } else if (childCount != 3) {
                int i4 = this.A01;
                int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec((size - i4) / 2, 1073741824);
                int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec((size2 - i4) / 2, 1073741824);
                int iMin2 = Math.min(getChildCount(), 4);
                for (int i5 = 0; i5 < iMin2; i5++) {
                    getChildAt(i5).measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                }
            } else {
                float f = size2;
                int i6 = this.A01;
                int i7 = i6 / 2;
                getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(((int) (0.6f * f)) - i7, 1073741824));
                int iMakeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec((size - i6) / 2, 1073741824);
                int iMakeMeasureSpec6 = View.MeasureSpec.makeMeasureSpec(((int) (f * 0.4f)) - i7, 1073741824);
                int childCount3 = getChildCount();
                for (int i8 = 1; i8 < childCount3; i8++) {
                    getChildAt(i8).measure(iMakeMeasureSpec5, iMakeMeasureSpec6);
                }
            }
            iResolveSize = View.resolveSize(size + getPaddingLeft() + getPaddingRight(), i);
            paddingTop = size2 + getPaddingTop();
        }
        setMeasuredDimension(iResolveSize, View.resolveSize(paddingTop + getPaddingBottom(), i2));
    }
}
