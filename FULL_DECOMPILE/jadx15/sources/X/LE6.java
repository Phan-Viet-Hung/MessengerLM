package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LE6 extends 6CF {
    public final int $t;

    public LE6(int i) {
        this.$t = i;
    }

    public void A03(Rect rect, View view, 1kx r8, RecyclerView recyclerView) {
        switch (this.$t) {
            case 0:
                csz.A0q(rect, 0);
                7Bs.A17(1, view, recyclerView, r8);
                rect.set(0, 0, RecyclerView.A04(view) == r8.A00() - 1 ? 0 : 0AL.A00(18l.A08(view), 4.0f), 0);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Fv6.A1X(rect, view, recyclerView);
                3DA r0 = recyclerView.A0G;
                if (r0 != null) {
                    int itemCount = r0.getItemCount();
                    int height = recyclerView.getHeight() / 2;
                    int iA04 = RecyclerView.A04(view);
                    if (iA04 == 0) {
                        rect.set(0, height, 0, 0);
                    } else if (iA04 == itemCount - 1) {
                        rect.set(0, 0, 0, height);
                    }
                }
                break;
            default:
                view.getLayoutParams();
                rect.set(0, 0, 0, 0);
                break;
        }
    }
}
