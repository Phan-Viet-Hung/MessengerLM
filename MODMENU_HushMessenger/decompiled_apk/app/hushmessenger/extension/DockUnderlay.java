package app.hushmessenger.extension;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes17.dex */
final class DockUnderlay {
    static final int MAIN_PAGE = 2131429617;
    static final int SECONDARY_PAGE = 2131429618;
    private int appliedHeight;
    private int appliedMargin;
    private int originalMargin;
    private int originalPadding;
    private float originalWeight;
    private View paddedPage;
    private View weightedPage;

    DockUnderlay() {
    }

    View navigationSurface(View view, View view2) {
        View view3;
        if (!(view instanceof LinearLayout)) {
            return view2;
        }
        LinearLayout linearLayout = (LinearLayout) view;
        View view4 = view2;
        while (true) {
            Object parent = view4.getParent();
            if (!(parent instanceof View) || (view3 = (View) parent) == linearLayout) {
                break;
            }
            view4 = view3;
        }
        if (view4.getParent() != linearLayout || linearLayout.indexOfChild(view4) != linearLayout.getChildCount() - 1) {
            return view2;
        }
        return view4;
    }

    void update(View view, View view2, View view3, int i) {
        int iIndexOfChild;
        if (view instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) view;
            if (linearLayout.getOrientation() == 1 && view2.getParent() == linearLayout && (iIndexOfChild = linearLayout.indexOfChild(view2)) >= 1 && iIndexOfChild == linearLayout.getChildCount() - 1) {
                View childAt = linearLayout.getChildAt(iIndexOfChild - 1);
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    if (viewGroup.findViewById(MAIN_PAGE) != null && viewGroup.findViewById(SECONDARY_PAGE) != null) {
                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                        if (layoutParams instanceof LinearLayout.LayoutParams) {
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            if (((layoutParams2.height == 0 && layoutParams2.weight > 0.0f) || childAt == this.weightedPage) && view2.getHeight() > 0 && view2.getHeight() <= i && overlap(childAt, layoutParams2, (linearLayout.getHeight() - linearLayout.getPaddingBottom()) - childAt.getTop(), view2.getHeight())) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        restoreColumn();
        if (view3 != this.paddedPage) {
            restorePadding();
        }
        if (view3 != null) {
            int paddingBottom = view3.getPaddingBottom();
            int iMin = Math.min(view2.getHeight(), i);
            if (iMin > 0 && paddingBottom > 0 && paddingBottom <= iMin) {
                this.paddedPage = view3;
                this.originalPadding = paddingBottom;
                setBottomPadding(view3, 0);
            }
        }
    }

    private boolean overlap(View view, LinearLayout.LayoutParams layoutParams, int i, int i2) {
        if (this.weightedPage != view) {
            restoreColumn();
            this.weightedPage = view;
            this.originalMargin = layoutParams.bottomMargin;
            this.originalWeight = layoutParams.weight;
        }
        int i3 = i - this.originalMargin;
        if (i3 <= i2) {
            return false;
        }
        int i4 = this.originalMargin - i2;
        if (layoutParams.height != i3 || layoutParams.weight != 0.0f || layoutParams.bottomMargin != i4) {
            this.appliedHeight = i3;
            this.appliedMargin = i4;
            layoutParams.height = i3;
            layoutParams.weight = 0.0f;
            layoutParams.bottomMargin = i4;
            view.setLayoutParams(layoutParams);
            return true;
        }
        return true;
    }

    void restore() {
        restoreColumn();
        restorePadding();
    }

    private void restoreColumn() {
        if (this.weightedPage != null) {
            ViewGroup.LayoutParams layoutParams = this.weightedPage.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                if (layoutParams2.height == this.appliedHeight && layoutParams2.weight == 0.0f && layoutParams2.bottomMargin == this.appliedMargin) {
                    layoutParams2.height = 0;
                    layoutParams2.weight = this.originalWeight;
                    layoutParams2.bottomMargin = this.originalMargin;
                    this.weightedPage.setLayoutParams(layoutParams2);
                }
            }
        }
        this.weightedPage = null;
    }

    private void restorePadding() {
        if (this.paddedPage != null && this.paddedPage.getPaddingBottom() == 0) {
            setBottomPadding(this.paddedPage, this.originalPadding);
        }
        this.paddedPage = null;
    }

    private static void setBottomPadding(View view, int i) {
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), i);
    }
}
