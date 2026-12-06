package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEA extends 6CF {
    public final int $t;
    public final int A00;
    public final Object A01;

    public LEA(Object obj, int i, int i2) {
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    public void A03(Rect rect, View view, 1kx r6, RecyclerView recyclerView) {
        if (this.$t != 0) {
            int i = this.A00;
            rect.set(i, i, i, i);
            return;
        }
        18n.A1B(rect, view, recyclerView, r6);
        ((6CF) this.A01).A03(rect, view, r6, recyclerView);
        int iA04 = RecyclerView.A04(view);
        3DA r0 = recyclerView.A0G;
        Integer numValueOf = r0 != null ? Integer.valueOf(r0.getItemCount() - 1) : null;
        if (iA04 == -1 || numValueOf == null || iA04 != numValueOf.intValue()) {
            return;
        }
        rect.bottom += this.A00;
    }
}
