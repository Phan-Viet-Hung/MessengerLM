package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEE extends 9S6 {
    public 62i A00;
    public List A01;
    public Function0 A02;
    public Function1 A03;

    public void A05(RecyclerView recyclerView, int i) {
        View viewA07;
        int iA04;
        csz.A0n(recyclerView);
        if (i == 1) {
            this.A02.invoke();
            return;
        }
        if (i == 0) {
            3Cz r0 = this.A00.A00;
            Vxs vxs = r0 != null ? r0.A00 : null;
            String str = null;
            if (!(vxs instanceof WEv)) {
                6C7 r1 = recyclerView.A0J;
                if (r1 != null && vxs != null && (viewA07 = vxs.A07(r1)) != null) {
                    iA04 = 6C7.A04(viewA07);
                }
                this.A03.invoke(str);
            }
            WEv wEv = (WEv) vxs;
            iA04 = wEv.A0D(recyclerView);
            if (wEv.A02 != -1) {
                return;
            }
            int iA00 = 4HW.A00(iA04);
            if (iA00 >= 0) {
                List list = this.A01;
                if (iA00 < list.size()) {
                    str = ((C2451LcI) list.get(iA00)).A02;
                }
            }
            this.A03.invoke(str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LEE)) {
            return false;
        }
        LEE lee = (LEE) obj;
        return this.A01 == lee.A01 && this.A00 == lee.A00;
    }

    public int hashCode() {
        return System.identityHashCode(this.A00);
    }
}
