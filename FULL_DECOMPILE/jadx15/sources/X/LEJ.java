package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEJ extends 9S6 {
    public View A00;
    public Hnn A01;
    public boolean A02;
    public final Rect A03 = new Rect();
    public final /* synthetic */ int A04;
    public final /* synthetic */ 1PX A05;

    public LEJ(1PX r2, int i) {
        this.A04 = i;
        this.A05 = r2;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public void A06(RecyclerView recyclerView, int i, int i2) {
        ?? CanScrollVertically;
        csz.A0q(recyclerView, 0);
        View view = this.A00;
        if (view == null) {
            CanScrollVertically = recyclerView.canScrollVertically(-1);
            break;
        }
        ViewParent parent = view.getParent();
        while (true) {
            if (parent == null) {
                CanScrollVertically = recyclerView.canScrollVertically(-1);
                break;
            }
            if (parent == recyclerView) {
                Rect rect = this.A03;
                CanScrollVertically = 0;
                rect.set(0, 0, view.getWidth(), view.getHeight());
                recyclerView.offsetDescendantRectToMyCoords(view, rect);
                if (rect.bottom > this.A04) {
                    break;
                }
                CanScrollVertically = 1;
                break;
            }
            parent = parent.getParent();
        }
        if (CanScrollVertically != this.A02) {
            this.A02 = CanScrollVertically;
            Hnn hnn = this.A01;
            if (hnn != null) {
                hnn.cancel();
            }
            B3Z b3zA01 = B3Y.A01(new AccelerateDecelerateInterpolator(), this.A05, Dhh.A01((int) CanScrollVertically), 180L);
            b3zA01.start();
            this.A01 = b3zA01;
        }
    }
}
