package X;

import android.R;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEB extends 6CF {
    public static final int[] A03 = {R.attr.listDivider};
    public int A00;
    public Rect A01;
    public Drawable A02;

    public void A02(Canvas canvas, 1kx r9, RecyclerView recyclerView) {
        int height;
        int paddingTop;
        int width;
        int paddingLeft;
        if (recyclerView.A0J == null || this.A02 == null) {
            return;
        }
        int i = this.A00;
        canvas.save();
        boolean z = recyclerView.A0T;
        int i2 = 0;
        if (i == 1) {
            if (z) {
                paddingLeft = recyclerView.getPaddingLeft();
                width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
            } else {
                width = recyclerView.getWidth();
                paddingLeft = 0;
            }
            int childCount = recyclerView.getChildCount();
            while (i2 < childCount) {
                View childAt = recyclerView.getChildAt(i2);
                Rect rect = this.A01;
                RecyclerView.A0L(childAt, rect);
                int iRound = rect.bottom + Math.round(childAt.getTranslationY());
                Drawable drawable = this.A02;
                drawable.setBounds(paddingLeft, iRound - drawable.getIntrinsicHeight(), width, iRound);
                drawable.draw(canvas);
                i2++;
            }
        } else {
            if (z) {
                paddingTop = recyclerView.getPaddingTop();
                height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
                canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
            } else {
                height = recyclerView.getHeight();
                paddingTop = 0;
            }
            int childCount2 = recyclerView.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = recyclerView.getChildAt(i2);
                Rect rect2 = this.A01;
                RecyclerView.A0L(childAt2, rect2);
                int iRound2 = rect2.right + Math.round(childAt2.getTranslationX());
                Drawable drawable2 = this.A02;
                drawable2.setBounds(iRound2 - drawable2.getIntrinsicWidth(), paddingTop, iRound2, height);
                drawable2.draw(canvas);
                i2++;
            }
        }
        canvas.restore();
    }

    public void A03(Rect rect, View view, 1kx r7, RecyclerView recyclerView) {
        Drawable drawable = this.A02;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.A00 == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }
}
