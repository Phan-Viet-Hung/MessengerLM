package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEH extends 9S6 {
    public final Function0 A04;
    public final int A03 = 5;
    public int A00 = -1;
    public boolean A01 = true;
    public final Runnable A02 = new N9G(this);

    public LEH(Function0 function0) {
        this.A04 = function0;
    }

    public void A06(RecyclerView recyclerView, int i, int i2) {
        int iA26;
        csz.A0q(recyclerView, 0);
        LinearLayoutManager linearLayoutManager = recyclerView.A0J;
        if (!(linearLayoutManager instanceof LinearLayoutManager)) {
            throw 001.A0O("This page listener requires a linear layout manager.");
        }
        LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
        int iA0f = linearLayoutManager2.A0f();
        if (iA0f <= 0 || (iA26 = linearLayoutManager2.A26()) < 0 || (iA0f - iA26) - 1 > this.A03) {
            return;
        }
        if (this.A00 != iA0f || this.A01) {
            this.A00 = iA0f;
            this.A04.invoke();
            this.A01 = false;
            Runnable runnable = this.A02;
            recyclerView.removeCallbacks(runnable);
            recyclerView.postDelayed(runnable, 500L);
        }
    }
}
