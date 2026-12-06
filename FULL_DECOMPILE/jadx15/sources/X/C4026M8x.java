package X;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* JADX INFO: renamed from: X.M8x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4026M8x extends C3817LzE {
    public void A02(Canvas canvas, 1kx r9, RecyclerView recyclerView) {
        Fv6.A1X(canvas, recyclerView, r9);
        float fA02 = AbstractC1600L6t.A02(recyclerView) / 2.0f;
        Iterator it = 1Zw.A0H(0, recyclerView.getChildCount()).iterator();
        while (it.hasNext()) {
            View childAt = recyclerView.getChildAt(18k.A06(it));
            csz.A0p(childAt);
            float fAbs = 1.0f - Math.abs(((childAt.getLeft() + (AbstractC1600L6t.A02(childAt) / 2.0f)) - fA02) / fA02);
            if (fAbs < 0.4f) {
                fAbs = 0.4f;
            }
            childAt.setAlpha(fAbs);
        }
    }
}
