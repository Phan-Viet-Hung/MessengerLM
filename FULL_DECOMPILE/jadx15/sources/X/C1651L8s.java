package X;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.L8s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1651L8s extends 0Lv implements 0Vk {
    public Integer A00;
    public boolean A01;
    public final View A02;
    public final /* synthetic */ C1647L8o A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1651L8s(View view, C1647L8o c1647L8o) {
        super(1);
        this.A03 = c1647L8o;
        this.A02 = view;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    private final void A00(0OP r12, List list) {
        boolean z;
        boolean z2;
        Integer num = this.A00;
        int iIntValue = num != null ? num.intValue() : r12.A00.A0E(8).A00;
        C1647L8o c1647L8o = this.A03;
        int iIntValue2 = c1647L8o.A02.intValue();
        if (iIntValue2 != 0) {
            z = iIntValue2 == 1;
        }
        if (!z || iIntValue < 0) {
            iIntValue = 0;
        }
        0WY r1 = r12.A00;
        0DO r8 = r1.A0E(519);
        csz.A0a(r8);
        int i = r8.A00;
        csz.A0a(r1.A0E(144));
        int i2 = (!c1647L8o.A04 || c1647L8o.A05) ? 0 : r8.A03;
        boolean z3 = c1647L8o.A03;
        if (z3 || (z2 = c1647L8o.A05)) {
            z2 = c1647L8o.A05;
            if (z2) {
                iIntValue -= i;
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
            } else {
                iIntValue = Math.max(iIntValue, i);
            }
        }
        if (C1647L8o.A00()) {
            View view = this.A02;
            if (view.getPaddingBottom() != iIntValue || view.getPaddingTop() != i2 || view.getPaddingLeft() != 0 || view.getPaddingRight() != 0) {
                view.setPadding(0, i2, 0, iIntValue);
            }
        } else {
            View view2 = c1647L8o.A00;
            if (view2 != null) {
                if (!z3 || z2) {
                    i = 0;
                }
                if (view2.getPaddingTop() != i2 || view2.getPaddingBottom() != i || view2.getPaddingLeft() != 0 || view2.getPaddingRight() != 0) {
                    view2.setPadding(0, i2, 0, i);
                }
                int i3 = c1647L8o.A05 ? r8.A03 : 0;
                int i4 = iIntValue - i;
                View view3 = this.A02;
                if (view3.getPaddingBottom() != i4 || view3.getPaddingTop() != i3 || view3.getPaddingLeft() != 0 || view3.getPaddingRight() != 0) {
                    view3.setPadding(0, i3, 0, i4);
                }
            }
        }
        Iterator itA00 = C1653L8u.A00(c1647L8o.A07);
        while (itA00.hasNext()) {
            ((NTR) itA00.next()).Exy(r12, list);
        }
    }

    public 0Rr A0B(0Rr r5, 0R4 r6) {
        boolean zA1S = 18m.A1S(r6, r5);
        C1647L8o c1647L8o = this.A03;
        if (c1647L8o.A02 == 0Rv.A01 && (r6.A00.A07() & 8) != 0) {
            0OP r0 = 0OO.A00(this.A02);
            this.A00 = Integer.valueOf(((r0 == null || r0.A00.A0V(8) != zA1S) ? r5.A00 : r5.A01).A00);
        }
        Iterator itA00 = C1653L8u.A00(c1647L8o.A07);
        while (itA00.hasNext()) {
            ((NTR) itA00.next()).F75(r5, r6);
        }
        return r5;
    }

    public 0OP A0C(0OP r1, List list) {
        csz.A0n(r1);
        csz.A0o(list);
        A00(r1, list);
        return r1;
    }

    public void A0D(0R4 r5) {
        csz.A0q(r5, 0);
        C1653L8u c1653L8u = this.A03.A07;
        2aZ.A02((String) null);
        Iterator it = c1653L8u.A00.iterator();
        while (it.hasNext()) {
            ((NTR) it.next()).EbV(r5);
        }
        this.A01 = false;
        this.A00 = null;
    }

    public void A0E(0R4 r3) {
        csz.A0n(r3);
        this.A01 = true;
        this.A00 = null;
        C1653L8u c1653L8u = this.A03.A07;
        2aZ.A02((String) null);
        Iterator it = c1653L8u.A00.iterator();
        while (it.hasNext()) {
            ((NTR) it.next()).Ewo(r3);
        }
    }

    public 0OP EO7(View view, 0OP r4) {
        csz.A0n(view);
        csz.A0o(r4);
        C1647L8o c1647L8o = this.A03;
        c1647L8o.A06.EO7(view, r4);
        if (!this.A01) {
            if (!C1647L8o.A00()) {
                064.A06(view, r4);
            }
            A00(r4, null);
        }
        if (c1647L8o.A05 && C1647L8o.A00()) {
            return 064.A06(view, r4);
        }
        0OP r0 = 0OP.A01;
        csz.A0b(r0);
        return r0;
    }
}
