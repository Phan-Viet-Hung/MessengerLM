package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: X.NBg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6331NBg implements Runnable {
    public static final String __redex_internal_original_name = "AudienceHScrollReveal$revealSelection$task$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ RecyclerView A02;
    public final /* synthetic */ C5042Mft A03;

    public RunnableC6331NBg(RecyclerView recyclerView, C5042Mft c5042Mft, int i, int i2) {
        this.A03 = c5042Mft;
        this.A00 = i;
        this.A02 = recyclerView;
        this.A01 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayoutManager linearLayoutManager;
        int i;
        C5042Mft c5042Mft = this.A03;
        if (c5042Mft.A06 && this.A00 == c5042Mft.A01) {
            c5042Mft.A05 = null;
            c5042Mft.A03 = null;
            62i r4 = c5042Mft.A04;
            RecyclerView recyclerViewA00 = r4.A00();
            RecyclerView recyclerView = this.A02;
            if (recyclerViewA00 != recyclerView) {
                c5042Mft.A00 = c5042Mft.A02;
                return;
            }
            LinearLayoutManager linearLayoutManager2 = recyclerView.A0J;
            if ((linearLayoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = linearLayoutManager2) != null) {
                int iA23 = linearLayoutManager.A23();
                int iA25 = linearLayoutManager.A25();
                if (linearLayoutManager.A0e() > 0 && iA23 >= 0 && iA25 >= 0 && (i = this.A01) >= Math.min(iA23, iA25) && i <= Math.max(iA23, iA25)) {
                    return;
                }
            }
            r4.A02(this.A01, 0);
        }
    }
}
