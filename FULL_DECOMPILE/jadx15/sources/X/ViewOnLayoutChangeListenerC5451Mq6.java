package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mq6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnLayoutChangeListenerC5451Mq6 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ RecyclerView A03;
    public final /* synthetic */ 2np A04;
    public final /* synthetic */ 2np A05;
    public final /* synthetic */ 2np A06;
    public final /* synthetic */ 62i A07;
    public final /* synthetic */ C3461LtR A08;
    public final /* synthetic */ Function1 A09;

    public ViewOnLayoutChangeListenerC5451Mq6(RecyclerView recyclerView, 2np r2, 2np r3, 2np r4, 62i r5, C3461LtR c3461LtR, Function1 function1, int i, int i2, int i3) {
        this.A00 = i;
        this.A03 = recyclerView;
        this.A01 = i2;
        this.A09 = function1;
        this.A07 = r5;
        this.A06 = r2;
        this.A02 = i3;
        this.A05 = r3;
        this.A04 = r4;
        this.A08 = c3461LtR;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Number number;
        Integer num;
        Function1 function1;
        Integer numValueOf;
        view.removeOnLayoutChangeListener(this);
        2np r5 = this.A06;
        int i9 = this.A02;
        2np r6 = this.A05;
        int i10 = this.A00;
        62i r8 = this.A07;
        RecyclerView recyclerView = this.A03;
        2np r7 = this.A04;
        C3461LtR c3461LtR = this.A08;
        if (AbstractC1602L6v.A0C(r5) == i9 && (number = (Number) Fv3.A0u(r6)) != null && number.intValue() == i10 && r8.A00() == recyclerView && csz.areEqual(Fv3.A0u(r7), c3461LtR.A02)) {
            Integer numA00 = AbstractC4920Mdp.A00(recyclerView);
            int i11 = this.A01;
            if (numA00 == null || numA00.intValue() != i10) {
                num = i11 < 2 ? 0Rv.A01 : 0Rv.A0C;
            } else {
                num = 0Rv.A00;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                function1 = this.A09;
                numValueOf = Integer.valueOf(i10);
            } else {
                if (iIntValue == 1) {
                    recyclerView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC5451Mq6(recyclerView, r5, r6, r7, r8, c3461LtR, this.A09, i10, i11 + 1, i9));
                    r8.A02(i10, 0);
                    return;
                }
                function1 = this.A09;
                r6.A00();
                AbstractC1600L6t.A1T(r5, AbstractC1602L6v.A0C(r5) + 1);
                numValueOf = AbstractC4920Mdp.A00(recyclerView);
                if (numValueOf == null) {
                    return;
                }
            }
            function1.invoke(numValueOf);
        }
    }
}
