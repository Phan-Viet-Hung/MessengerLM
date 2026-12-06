package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LE5 extends 6CF {
    public int A00;

    public void A03(Rect rect, View view, 1kx r6, RecyclerView recyclerView) {
        boolean zA1S = 18m.A1S(rect, view);
        csz.A0f(recyclerView);
        int i = RecyclerView.A04(view) > 0 ? this.A00 : 0;
        if (view.getLayoutDirection() == zA1S) {
            rect.right = i;
        } else {
            rect.left = i;
        }
    }
}
