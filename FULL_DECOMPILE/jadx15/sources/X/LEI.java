package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEI extends 9S6 {
    public final /* synthetic */ LHU A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ 2Vu A02;
    public final /* synthetic */ 2Vu A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public LEI(LHU lhu, 2Vu r2, 2Vu r3, 2Vu r4, boolean z, boolean z2) {
        this.A04 = z;
        this.A01 = r2;
        this.A05 = z2;
        this.A02 = r3;
        this.A00 = lhu;
        this.A03 = r4;
    }

    public void A06(RecyclerView recyclerView, int i, int i2) {
        csz.A0n(recyclerView);
        int i3 = recyclerView.getLayoutDirection() == 1 ? -1 : 1;
        if (this.A04) {
            Fv4.A1H(this.A01, !recyclerView.canScrollHorizontally(i3));
        }
        if (this.A05) {
            Fv4.A1H(this.A02, !recyclerView.canScrollHorizontally(-i3));
        }
        AtomicInteger atomicInteger = LHU.A09;
    }
}
