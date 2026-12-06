package X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEO extends 9S6 {
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ int A05;
    public final /* synthetic */ 2Vu A06;
    public final /* synthetic */ 2Vu A07;
    public final /* synthetic */ 62i A08;
    public final /* synthetic */ C2833LjJ A09;
    public final /* synthetic */ List A0A;
    public final /* synthetic */ List A0B;

    public LEO(2Vu r1, 2Vu r2, 62i r3, C2833LjJ c2833LjJ, List list, List list2, float f, int i, int i2, int i3, int i4, int i5) {
        this.A09 = c2833LjJ;
        this.A08 = r3;
        this.A06 = r1;
        this.A07 = r2;
        this.A00 = f;
        this.A05 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A04 = i4;
        this.A03 = i5;
        this.A0B = list;
        this.A0A = list2;
    }

    public void A05(RecyclerView recyclerView, int i) {
        Vxs vxs;
        View viewA07;
        int iA04;
        csz.A0n(recyclerView);
        C2833LjJ c2833LjJ = this.A09;
        Fv3.A1Z(c2833LjJ.A02, i);
        3Cz r0 = this.A08.A00;
        if (r0 == null || (vxs = r0.A00) == null || (viewA07 = vxs.A07(recyclerView.A0J)) == null || recyclerView.A0J == null || (iA04 = 6C7.A04(viewA07)) < 0) {
            return;
        }
        List list = c2833LjJ.A00;
        if (iA04 < list.size()) {
            c2833LjJ.A01.invoke(list.get(iA04));
            Fv3.A1R(this.A06, iA04);
        }
    }

    public void A06(RecyclerView recyclerView, int i, int i2) {
        csz.A0n(recyclerView);
        LinearLayoutManager linearLayoutManager = recyclerView.A0J;
        csz.A0t(linearLayoutManager, 7Bq.A00(21));
        LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
        int iA24 = linearLayoutManager2.A24();
        int iA26 = linearLayoutManager2.A26();
        2Vu r0 = this.A06;
        int iA04 = Fv7.A04(r0);
        1L5 r1 = 3Bc.A0J(this.A09.A00);
        float f = this.A00;
        int i3 = this.A05;
        int i4 = this.A02;
        int i5 = this.A01;
        int i6 = this.A04;
        int i7 = this.A03;
        List list = this.A0B;
        List list2 = this.A0A;
        Iterator it = r1.iterator();
        int i8 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            int iA06 = 18k.A06(it);
            if (iA24 > iA06 || iA06 > iA26) {
                Fv4.A1G(AbstractC1600L6t.A0O(list, iA06), 1.0f);
                Fv4.A1G(AbstractC1600L6t.A0O(list2, iA06), 0.0f);
            } else {
                View childAt = recyclerView.getChildAt(iA06 - iA24);
                if (childAt != null) {
                    int iAbs = Math.abs((recyclerView.getWidth() / 2) - (childAt.getLeft() + (childAt.getWidth() / 2)));
                    float f2 = f - 1.0f;
                    float f3 = f - ((iAbs / (((((i3 / 2) + (i4 / 2)) + i5) + i6) + i7)) * f2);
                    if (f3 < 1.0f) {
                        f3 = 1.0f;
                    }
                    Fv4.A1G(AbstractC1600L6t.A0O(list, iA06), f3);
                    Fv4.A1G(AbstractC1600L6t.A0O(list2, iA06), (f3 - 1.0f) / f2);
                    if (iAbs < i8) {
                        i8 = iAbs;
                        iA04 = iA06;
                    }
                }
            }
        }
        if (iA04 != Fv7.A04(r0)) {
            Fv3.A1R(r0, iA04);
        }
        C6607NOe.A03(this.A07, 61);
    }
}
