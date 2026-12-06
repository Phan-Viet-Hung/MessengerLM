package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: renamed from: X.Mdp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4920Mdp {
    public static final Integer A00(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager;
        Integer numValueOf = null;
        6C7 r1 = recyclerView != null ? recyclerView.A0J : null;
        if ((r1 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) r1) != null) {
            int iA23 = linearLayoutManager.A23();
            int iA25 = linearLayoutManager.A25();
            numValueOf = Integer.valueOf(iA23);
            if (iA23 == -1 || iA23 != iA25) {
                return null;
            }
        }
        return numValueOf;
    }

    public static final Integer A01(List list, int i) {
        csz.A0n(list);
        int iIndexOf = list.indexOf(Integer.valueOf(i));
        Integer numValueOf = Integer.valueOf(iIndexOf);
        if (iIndexOf < 0) {
            return null;
        }
        return numValueOf;
    }
}
