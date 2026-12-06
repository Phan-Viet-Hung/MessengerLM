package X;

import android.view.View;

/* JADX INFO: renamed from: X.Mxv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5934Mxv implements 52v {
    public final /* synthetic */ 2np A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ MPK A02;
    public final /* synthetic */ boolean A03;

    public C5934Mxv(2np r1, 2Vu r2, MPK mpk, boolean z) {
        this.A01 = r2;
        this.A02 = mpk;
        this.A03 = z;
        this.A00 = r1;
    }

    public static final void A00(View view, 2np r4, 2Vu r5, MPK mpk, 1G5 r7, boolean z) {
        Object objA0u;
        if (z || (objA0u = Fv3.A0u(r4)) == null) {
            return;
        }
        fu1 fu1Var = AbstractC5272Mky.A01;
        int top = 0;
        while (view != objA0u) {
            top += view.getTop();
            Object parent = view.getParent();
            if (!(parent instanceof View) || (view = (View) parent) == null) {
                return;
            }
        }
        Integer numValueOf = Integer.valueOf(top);
        int iIntValue = numValueOf.intValue();
        Number number = (Number) r7.element;
        if (number == null || number.intValue() != iIntValue) {
            r7.element = numValueOf;
            r5.A04(new NOK(mpk, iIntValue, 11));
        }
    }

    public /* synthetic */ 2bA ARi(1RF r16, Object obj, Object obj2) {
        View viewA07 = 18o.A07(r16, obj);
        1G5 r6 = 7Br.A1D();
        2Vu r4 = this.A01;
        java.util.Map map = (java.util.Map) r4.getValue();
        MPK mpk = this.A02;
        r6.element = map.get(mpk.A01);
        boolean z = this.A03;
        2np r3 = this.A00;
        NC4 nc4 = new NC4(viewA07, r3, r4, mpk, r6, z);
        ViewOnLayoutChangeListenerC5450Mq5 viewOnLayoutChangeListenerC5450Mq5 = new ViewOnLayoutChangeListenerC5450Mq5(viewA07, r3, r4, mpk, r6, z);
        viewA07.addOnLayoutChangeListener(viewOnLayoutChangeListenerC5450Mq5);
        viewA07.post(nc4);
        return AbstractC1600L6t.A0a(C6571NMt.A02(nc4, viewOnLayoutChangeListenerC5450Mq5, viewA07, 87));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
