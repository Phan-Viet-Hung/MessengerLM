package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LE8 extends 6CF {
    public final Context A00;
    public final InterfaceC6742NTk A01;

    public LE8(Context context, InterfaceC6742NTk interfaceC6742NTk) {
        this.A00 = context;
        this.A01 = interfaceC6742NTk;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007a  */
    public void A04(Canvas canvas, 1kx r12, RecyclerView recyclerView) {
        int i;
        boolean z;
        boolean zA1S = 18m.A1S(canvas, recyclerView);
        csz.A0q(r12, 2);
        DisplayMetrics displayMetricsA0D = 7Bs.A0D(this.A00);
        csz.A0a(displayMetricsA0D);
        int i2 = displayMetricsA0D.heightPixels;
        Rect rect = new Rect();
        recyclerView.getWindowVisibleDisplayFrame(rect);
        int i3 = 0;
        if (002.A0p(((i2 - rect.bottom) > (((double) i2) * 0.15d) ? 1 : ((i2 - rect.bottom) == (((double) i2) * 0.15d) ? 0 : -1)))) {
            int childCount = recyclerView.getChildCount();
            while (i3 < childCount) {
                recyclerView.getChildAt(i3).setAlpha(1.0f);
                i3++;
            }
            return;
        }
        LinearLayoutManager linearLayoutManager = recyclerView.A0J;
        csz.A0t(linearLayoutManager, 7Bq.A00(21));
        int iA24 = linearLayoutManager.A24();
        int height = recyclerView.getHeight();
        if (iA24 != 0) {
            z = true;
            if (iA24 == zA1S) {
                i = height / 2;
            } else if (iA24 != 2) {
                i = height / 6;
            } else {
                i = height / 3;
            }
            z = false;
        } else {
            i = height / 2;
            z = false;
        }
        int childCount2 = recyclerView.getChildCount();
        while (i3 < childCount2) {
            View childAt = recyclerView.getChildAt(i3);
            int bottom = childAt.getBottom();
            float fA03 = bottom > i ? 1Zw.A03((bottom - i) / (height - i), 0.0f, 1.0f) : 0.0f;
            if (z) {
                childAt.setAlpha(1.0f);
            } else {
                childAt.setAlpha(fA03);
            }
            i3++;
        }
    }
}
