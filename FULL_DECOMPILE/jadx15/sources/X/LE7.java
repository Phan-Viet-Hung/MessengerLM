package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LE7 extends 6CF {
    public final /* synthetic */ float A00;

    public LE7(float f) {
        this.A00 = f;
    }

    public void A03(Rect rect, View view, 1kx r11, RecyclerView recyclerView) {
        18m.A1A(rect, view, recyclerView);
        int iA04 = (RecyclerView.A04(view) - 1) % 3;
        float f = this.A00;
        float f2 = f / 3.0f;
        rect.left = (int) (((double) (iA04 * f2)) + 0.5d);
        rect.right = (int) (((double) ((2 - iA04) * f2)) + 0.5d);
        rect.bottom = (int) (((double) f) + 0.5d);
    }
}
