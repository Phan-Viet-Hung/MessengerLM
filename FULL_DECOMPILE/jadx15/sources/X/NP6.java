package X;

import android.view.View;
import android.widget.PopupWindow;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NP6 extends Vuw implements fum {
    public final int $t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NP6(Object obj, Object obj2, int i, int i2, int i3, int i4, boolean z) {
        super(2);
        this.$t = i4;
        this.A03 = obj2;
        this.A05 = z;
        this.A04 = obj;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (this.$t != 0) {
            View view = (View) obj;
            csz.A0n(view);
            View viewFindViewWithTag = view.findViewWithTag(((C5110MhA) this.A03).A01);
            if (viewFindViewWithTag != null) {
                view = viewFindViewWithTag;
            }
            boolean z = this.A05;
            PopupWindow popupWindow = (PopupWindow) this.A04;
            if (z) {
                popupWindow.showAtLocation(view, this.A00, this.A01, this.A02);
            } else {
                popupWindow.showAsDropDown(view, this.A01, this.A02, this.A00);
            }
        } else {
            Dhg.A1I(obj2);
            int i = this.A02;
            boolean z2 = this.A05;
            EyE.A05((0T5) obj, (YhE) this.A03, (Function0) this.A04, i, EoJ.A01(this.A00 | 1), this.A01, z2);
        }
        return Unit.INSTANCE;
    }
}
