package X;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: X.Mft, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5042Mft {
    public int A00;
    public int A01;
    public int A02;
    public RecyclerView A03;
    public 62i A04;
    public Runnable A05;
    public boolean A06;
    public boolean A07;

    public static final void A00(C5042Mft c5042Mft) {
        RecyclerView recyclerView;
        c5042Mft.A01++;
        Runnable runnable = c5042Mft.A05;
        if (runnable != null && (recyclerView = c5042Mft.A03) != null) {
            recyclerView.removeCallbacks(runnable);
        }
        c5042Mft.A05 = null;
        c5042Mft.A03 = null;
    }

    public static final void A01(C5042Mft c5042Mft) {
        RecyclerView recyclerViewA00;
        int i = c5042Mft.A00;
        if (!c5042Mft.A06 || !c5042Mft.A07 || i < 0 || (recyclerViewA00 = c5042Mft.A04.A00()) == null) {
            return;
        }
        int i2 = c5042Mft.A01;
        c5042Mft.A00 = -1;
        RunnableC6331NBg runnableC6331NBg = new RunnableC6331NBg(recyclerViewA00, c5042Mft, i2, i);
        c5042Mft.A05 = runnableC6331NBg;
        c5042Mft.A03 = recyclerViewA00;
        recyclerViewA00.post(runnableC6331NBg);
    }
}
