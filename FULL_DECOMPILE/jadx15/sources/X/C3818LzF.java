package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LzF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3818LzF extends 2r6 {
    public int A00 = 0;

    public C3818LzF() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A05(Rect rect, View view, 1kx r6, RecyclerView recyclerView, Function1 function1) {
        int iA04 = RecyclerView.A04(view);
        int measuredWidth = recyclerView.getMeasuredWidth();
        if (iA04 == 0) {
            rect.left = ((measuredWidth - this.A00) / 2) - recyclerView.getPaddingLeft();
        } else if (iA04 == r6.A00() - 1) {
            rect.right = ((measuredWidth - this.A00) / 2) - recyclerView.getPaddingRight();
        }
    }
}
