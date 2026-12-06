package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LE9 extends 6CF {
    public final /* synthetic */ 65P A00;
    public final /* synthetic */ boolean A01;

    public LE9(65P r1, boolean z) {
        this.A01 = z;
        this.A00 = r1;
    }

    public void A03(Rect rect, View view, 1kx r11, RecyclerView recyclerView) {
        int iA00 = HqD.A00(rect, view, recyclerView);
        int iA04 = RecyclerView.A04(view);
        if (iA04 != -1) {
            3DA r0 = recyclerView.A0G;
            int itemCount = r0 != null ? r0.getItemCount() : 0;
            boolean z = this.A01;
            rect.left = (z && iA04 == 0) ? 0 : this.A00.Fzs(Double.doubleToRawLongBits(iA00));
            rect.right = (z && iA04 == itemCount + (-1)) ? 0 : this.A00.Fzs(Double.doubleToRawLongBits(iA00));
        }
    }
}
