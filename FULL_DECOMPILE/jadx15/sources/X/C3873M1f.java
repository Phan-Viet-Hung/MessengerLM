package X;

import android.widget.LinearLayout;
import com.facebook.resources.ui.FbLinearLayout;
import java.util.Iterator;
import java.util.SortedMap;

/* JADX INFO: renamed from: X.M1f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3873M1f extends FbLinearLayout {
    public SortedMap A00;

    /* JADX WARN: Multi-variable type inference failed */
    private final void A00() {
        int childCount = getChildCount();
        SortedMap sortedMap = this.A00;
        if (childCount != sortedMap.size()) {
            throw 001.A0Q("Check failed.");
        }
        Iterator it = sortedMap.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            String strA0n = 001.A0n(it);
            iEE childAt = getChildAt(i);
            csz.A0t(childAt, "null cannot be cast to non-null type com.facebook.debug.perfoverlay.PerfMetricRow");
            iEE iee = childAt;
            String strA0b = 0SF.A0b(strA0n, ":");
            String strA0h = 001.A0h(strA0n, sortedMap);
            if (strA0h == null) {
                strA0h = "";
            }
            iee.A00.setText(strA0b);
            iee.A01.setText(strA0h);
            iee.setTag(strA0n);
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A01(C3873M1f c3873M1f) {
        c3873M1f.removeAllViews();
        Iterator it = c3873M1f.A00.keySet().iterator();
        while (it.hasNext()) {
            it.next();
            iEE iee = new iEE(18l.A08(c3873M1f));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 8388613;
            c3873M1f.addView(iee, layoutParams);
        }
        c3873M1f.A00();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A02(C3873M1f c3873M1f, String str, String str2) {
        c3873M1f.A00.put(str, str2);
        iEE iee = new iEE(18l.A08(c3873M1f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 8388613;
        c3873M1f.addView(iee, layoutParams);
        c3873M1f.A00();
    }
}
