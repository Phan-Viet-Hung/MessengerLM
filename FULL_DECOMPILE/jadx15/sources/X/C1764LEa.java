package X;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.common.staggeredgrid.HorizontalStaggeredLayoutManager;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LEa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1764LEa extends RecyclerView {
    public LE4 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1764LEa(Context context, 6C7 r9, int i) {
        super(context, (AttributeSet) null);
        6C7 r1 = r9;
        A1H(r9 == null ? new HorizontalStaggeredLayoutManager(context, new C2462LcW(QJa.A00, 16, 16), i, false, false) : r1);
        A0x(0);
    }

    public void A1A(3DA r2) {
        super.A1A(r2);
        this.A00 = r2 instanceof LE4 ? (LE4) r2 : null;
    }

    public final void A1S(List list) {
        csz.A0n(list);
        LE4 le4 = this.A00;
        if (le4 != null) {
            List list2 = le4.A03;
            C1762LDu c1762LDu = new C1762LDu();
            c1762LDu.A01 = list2;
            c1762LDu.A00 = list;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            2l6 r0 = 2l3.A00(c1762LDu, true);
            list2.clear();
            list2.addAll(list);
            r0.A02(le4);
        }
    }

    public void onAttachedToWindow() {
        int iA06 = 05s.A06(520042186);
        super.onAttachedToWindow();
        A0x(0);
        05s.A0C(1887707690, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(-1797847783);
        super.onDetachedFromWindow();
        setOnTouchListener(null);
        05s.A0C(18711366, iA06);
    }
}
