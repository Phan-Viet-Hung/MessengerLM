package X;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class LEP extends 9S6 {
    public RecyclerView A00;
    public final C5521MrE A01 = new C5521MrE(this, 1);

    public static final void A00(View view) {
        view.setRotationY(0.0f);
        view.setTranslationX(0.0f);
        AbstractC1603L6w.A15(view);
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setLayerType(0, null);
    }

    public void A05(RecyclerView recyclerView, int i) {
        csz.A0n(recyclerView);
        if (i == 0) {
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt != null) {
                    A00(childAt);
                }
            }
        }
    }

    public void A06(RecyclerView recyclerView, int i, int i2) {
        float fA02;
        csz.A0n(recyclerView);
        RecyclerView recyclerView2 = this.A00;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                C5521MrE c5521MrE = this.A01;
                List list = recyclerView2.A0Q;
                if (list != null) {
                    list.remove(c5521MrE);
                }
            }
            recyclerView.A1I(this.A01);
            this.A00 = recyclerView;
        }
        int width = recyclerView.getWidth();
        if (width != 0) {
            float f = width;
            float f2 = f / 2.0f;
            int childCount = recyclerView.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = recyclerView.getChildAt(i3);
                if (childAt != null) {
                    float fA03 = 1Zw.A03((((childAt.getLeft() + childAt.getRight()) / 2.0f) - f2) / f, -1.0f, 1.0f);
                    if (this instanceof C3832LzW) {
                        float fAbs = Math.abs(fA03);
                        float f3 = 1.0f - (0.08f * fAbs);
                        childAt.setScaleX(f3);
                        childAt.setScaleY(f3);
                        childAt.setAlpha(1Zw.A03(1.0f - fAbs, 0.0f, 1.0f));
                        childAt.setRotationY(0.0f);
                    } else {
                        C3833LzX c3833LzX = (C3833LzX) this;
                        double d = 1.0d - (-1.0d);
                        float f4 = (float) ((-90.0d) + ((d != 0.0d ? (((double) fA03) - (-1.0d)) / d : 0.0d) * (90.0d - (-90.0d))));
                        Resources resources = childAt.getResources();
                        csz.A0a(resources);
                        childAt.setCameraDistance(c3833LzX.A00 * resources.getDisplayMetrics().density);
                        childAt.setPivotY(AbstractC1600L6t.A03(childAt) / 2.0f);
                        float f5 = 0.0f;
                        if (fA03 > 0.0f) {
                            childAt.setRotationY(f4);
                            childAt.setPivotX(0.0f);
                        } else {
                            if (fA03 < 0.0f) {
                                childAt.setRotationY(f4);
                                fA02 = AbstractC1600L6t.A02(childAt);
                            } else {
                                childAt.setRotationY(0.0f);
                                fA02 = AbstractC1600L6t.A02(childAt) / 2.0f;
                            }
                            childAt.setPivotX(fA02);
                        }
                        if (fA03 > -1.0f && fA03 < 1.0f) {
                            f5 = 1.0f;
                        }
                        childAt.setAlpha(f5);
                    }
                    if (childAt.getLayerType() != 2) {
                        childAt.setLayerType(2, null);
                    }
                }
            }
        }
    }
}
