package X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEN extends 9S6 {
    public final /* synthetic */ float A00;
    public final /* synthetic */ 2np A01;
    public final /* synthetic */ 2Vu A02;
    public final /* synthetic */ 2Vu A03;
    public final /* synthetic */ 2Vu A04;
    public final /* synthetic */ C3184Loy A05;

    public LEN(2np r1, 2Vu r2, 2Vu r3, 2Vu r4, C3184Loy c3184Loy, float f) {
        this.A05 = c3184Loy;
        this.A01 = r1;
        this.A00 = f;
        this.A03 = r2;
        this.A04 = r3;
        this.A02 = r4;
    }

    public void A05(RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Object objA13;
        csz.A0q(recyclerView, 0);
        if (4HX.A1X(this.A03) && i == 0) {
            2Vu r7 = this.A04;
            L82.A02(r7, 98);
            LinearLayoutManager linearLayoutManager2 = recyclerView.A0J;
            if (!(linearLayoutManager2 instanceof LinearLayoutManager) || (linearLayoutManager = linearLayoutManager2) == null) {
                return;
            }
            int iA24 = linearLayoutManager.A24();
            C3184Loy c3184Loy = this.A05;
            MYH myh = (MYH) QJb.A13(c3184Loy.A0H, iA24);
            View childAt = recyclerView.getChildAt(0);
            if (myh != null) {
                String str = myh.A01;
                Yod yod = c3184Loy.A0I;
                Iterator it = yod.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    if (((M4Q) it.next()).A03.equals(str)) {
                        if (i2 < 0 || i2 >= yod.size()) {
                            break;
                            break;
                        }
                        2Vu r1 = this.A02;
                        if (Fv7.A04(r1) != i2) {
                            L88.A00(r1, i2, 20);
                        }
                        if (!4HX.A1X(r7) && (objA13 = QJb.A13(yod, i2)) != null) {
                            c3184Loy.A0G.invoke(Integer.valueOf(i2), objA13);
                            break;
                        } else {
                            break;
                            break;
                        }
                    }
                    i2++;
                }
                Dhg.A1N(myh.A00, c3184Loy.A0F, childAt != null ? childAt.getTop() : 0);
            }
        }
    }

    public void A06(RecyclerView recyclerView, int i, int i2) {
        1PX r3;
        Float fValueOf;
        View viewA1j;
        csz.A0n(recyclerView);
        LinearLayoutManager linearLayoutManager = recyclerView.A0J;
        LinearLayoutManager linearLayoutManager2 = linearLayoutManager instanceof LinearLayoutManager ? linearLayoutManager : null;
        int top = 0;
        int iA24 = linearLayoutManager2 != null ? linearLayoutManager2.A24() : 0;
        if (iA24 >= 1) {
            r3 = this.A05.A05;
            fValueOf = Float.valueOf(0.0f);
        } else {
            if (linearLayoutManager2 != null && (viewA1j = linearLayoutManager2.A1j(iA24)) != null) {
                top = viewA1j.getTop();
            }
            2np r1 = this.A01;
            r1.A03(Float.valueOf(top));
            float f = this.A00;
            float f2 = f * (-0.6f);
            float fA06 = AbstractC1602L6v.A06(r1) <= f2 ? 1.0f - ((f2 - AbstractC1602L6v.A06(r1)) / (f + f2)) : 1.0f;
            C3184Loy c3184Loy = this.A05;
            r3 = c3184Loy.A05;
            fValueOf = Float.valueOf(1Zw.A03(((-fA06) * f) + c3184Loy.A00, -f, 0.0f));
        }
        r3.A00(fValueOf);
    }
}
