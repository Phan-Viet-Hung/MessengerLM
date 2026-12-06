package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEM extends 9S6 {
    public C4628MXc A00;
    public Function0 A01;
    public Function1 A02;
    public Function1 A03;
    public Function1 A04;
    public Function1 A05;

    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
    private final void A00(int i) {
        boolean z;
        Function1 function1 = this.A04;
        Integer numValueOf = Integer.valueOf(i);
        function1.invoke(numValueOf);
        C4628MXc c4628MXc = this.A00;
        Integer num = c4628MXc.A00;
        if (num != null) {
            z = num.intValue() != i;
        }
        c4628MXc.A00 = numValueOf;
        if (c4628MXc.A01 && z) {
            this.A03.invoke(numValueOf);
        }
    }

    public void A05(RecyclerView recyclerView, int i) {
        csz.A0q(recyclerView, 0);
        if (i != 0) {
            if (i == 1) {
                this.A01.invoke();
                C4628MXc c4628MXc = this.A00;
                Integer num = (Integer) this.A05.invoke(recyclerView);
                c4628MXc.A01 = true;
                c4628MXc.A00 = num;
                return;
            }
            return;
        }
        Number number = (Number) this.A05.invoke(recyclerView);
        if (number == null) {
            this.A00.A01 = false;
            return;
        }
        A00(number.intValue());
        this.A00.A01 = false;
        this.A02.invoke(number);
    }

    public void A06(RecyclerView recyclerView, int i, int i2) {
        csz.A0n(recyclerView);
        Number number = (Number) this.A05.invoke(recyclerView);
        if (number != null) {
            A00(number.intValue());
        }
    }
}
