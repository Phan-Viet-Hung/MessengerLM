package X;

import androidx.compose.runtime.MutableState;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6600NNx extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6600NNx(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        super(1);
        this.$t = i;
        this.A03 = obj9;
        this.A05 = obj10;
        this.A02 = obj;
        this.A01 = obj8;
        this.A08 = obj2;
        this.A00 = obj3;
        this.A04 = obj4;
        this.A07 = obj5;
        this.A06 = obj6;
        this.A09 = obj7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Integer numA01;
        if (this.$t != 0) {
            EzY ezY = (EzY) this.A03;
            EIC eic = EIC.A03;
            EzY.A07(EIc.A25, ezY, EIa.A0b, EIZ.A0L, eic, 0Rv.A01, 39C.A03(EIb.A0b.value, Eoo.A01(((E84) this.A05).A03)));
            MutableState mutableState = (MutableState) this.A08;
            5Jf r0 = (5Jf) mutableState.getValue();
            if (r0 != null) {
                r0.AUe((CancellationException) null);
            }
            mutableState.Fpa((Object) null);
            MutableState mutableState2 = (MutableState) this.A00;
            Boolean boolA0L = 001.A0L();
            mutableState2.Fpa(boolA0L);
            ((MutableState) this.A04).Fpa(obj);
            ((MutableState) this.A07).Fpa(boolA0L);
            ((MutableState) (((FtR) this.A02).BAM((Yj8) this.A01) > 0 ? this.A06 : this.A09)).Fpa(001.A0M());
        } else {
            RecyclerView recyclerView = (RecyclerView) obj;
            1G5 r5 = (1G5) this.A08;
            Object obj2 = r5.element;
            if (obj2 != recyclerView) {
                LEM lem = (LEM) this.A06;
                C4628MXc c4628MXc = lem.A00;
                c4628MXc.A01 = false;
                c4628MXc.A00 = null;
                RecyclerView recyclerView2 = (RecyclerView) obj2;
                if (recyclerView2 != null) {
                    PB6 pb6 = (PB6) this.A01;
                    recyclerView2.A1L(lem);
                    pb6.A01(recyclerView2);
                }
                r5.element = recyclerView;
                if (recyclerView == null) {
                    2np r4 = (2np) this.A03;
                    C3461LtR c3461LtR = (C3461LtR) this.A09;
                    Number numberA0m = 18k.A0m(c3461LtR.A00, (java.util.Map) c3461LtR.A01.A01.getValue());
                    if (numberA0m != null) {
                        numA01 = AbstractC4920Mdp.A01((List) Fv3.A0u((2np) this.A02), numberA0m.intValue());
                    } else {
                        numA01 = null;
                    }
                    r4.A03(numA01);
                    AbstractC1600L6t.A1X(this.A07, null);
                    2np r1 = (2np) this.A05;
                    AbstractC1600L6t.A1T(r1, AbstractC1602L6v.A0C(r1) + 1);
                } else {
                    recyclerView.A1K(lem);
                    2np r2 = (2np) this.A00;
                    if (csz.areEqual(Fv3.A0u(r2), Fv4.A0k(this.A02))) {
                        Object objA0k = Fv4.A0k(this.A03);
                        if (objA0k != null) {
                            ANR.A1M(this.A04, objA0k);
                        }
                    } else {
                        r2.A03((Object) null);
                    }
                    ((PB6) this.A01).A00(recyclerView);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
