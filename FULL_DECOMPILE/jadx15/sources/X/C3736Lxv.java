package X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lxv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3736Lxv extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A02;

    public C3736Lxv() {
        super("NTButton2Component");
    }

    public static Vln A04(Vln vln, int... iArr) {
        for (int i : iArr) {
            Vln vlnCIu = vln.CIu(i);
            if (vlnCIu != null) {
                return vlnCIu;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    public 1Jx A0w(1PS r12) {
        Vln vlnA04;
        Vln vlnA05;
        boolean z;
        boolean z2;
        C3792Lyp c3792Lyp = (C3792Lyp) Fv5.A0J(r12);
        Vln vln = this.A01;
        9Ae r6 = this.A02;
        boolean z3 = c3792Lyp.A01;
        boolean z4 = c3792Lyp.A00;
        Vln vlnCIu = vln.CIu(55);
        Uut uutA03 = vlnCIu != null ? Ssq.A03(vlnCIu, r6) : null;
        boolean z5 = vln.getBoolean(61, true);
        if (!z5) {
            vlnA04 = A04(vln, 59, 57);
            vlnA05 = A04(vln, 58, 56);
        } else if (z4 && z3) {
            vlnA04 = A04(vln, 63, 57);
            vlnA05 = A04(vln, 62, 56);
        } else {
            vlnA04 = A04(vln, 57);
            vlnA05 = A04(vln, 56);
        }
        1Jx r8 = vlnA04 != null ? Ssq.A00(r12, vlnA04, r6).A22() : null;
        VjA vjAA05 = vlnA05 != null ? Ssq.A05(vlnA05, r6) : null;
        if (r8 == null) {
            r8 = AbstractC4916Mdl.A00(r12).A22();
        }
        Lf4 lf4A00 = AbstractC4926Mdw.A00(r8, r12, vjAA05, z5);
        C4284MJh c4284MJh = (C4284MJh) r12.A0L(C4284MJh.class);
        if (!z3) {
            z = c4284MJh != null;
        }
        if (z5 && z4 && !z3 && c4284MJh != null) {
            lf4A00.A0N(c4284MJh.A00);
        }
        C4283MJg c4283MJg = (C4283MJg) r12.A0L(C4283MJg.class);
        if (z5) {
            if (!z3) {
                z2 = z;
            }
            lf4A00.A1Q(r12.A0C(C3736Lxv.class, "NTButton2Component", new Object[]{uutA03, Boolean.valueOf(z2), Boolean.valueOf(c4283MJg != null)}, -1336101728));
        }
        Fv3.A1N(lf4A00);
        1Jx r7 = lf4A00.A22();
        if (c4283MJg == null) {
            return r7;
        }
        C3704LxO c3704LxO = new C3704LxO();
        Lf6 lf6 = new Lf6(c3704LxO, r12, 0);
        lf6.A03 = new String[]{"content", "minSize"};
        BitSet bitSetA0y = Fv3.A0y(2);
        lf6.A02 = bitSetA0y;
        lf6.A01 = c3704LxO;
        lf6.A00 = r12;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3704LxO.A01 = Fv7.A0O(r7);
        lf6.A02.set(0);
        lf6.A01.A00 = ((3DF) lf6).A03.A03(c4283MJg.A00);
        BitSet bitSet = lf6.A02;
        bitSet.set(1);
        3DF.A05(bitSet, lf6.A03, 2);
        lf6.A0B();
        return lf6.A01;
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3792Lyp();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    public Object A11(5nA r12, Object obj) {
        int i = r12.A01;
        if (i != -1336101728) {
            if (i == -1048037474) {
                7Bs.A1G(r12, obj);
            }
            return null;
        }
        1PO r13 = (1PO) obj;
        1PS r3 = r12.A00.A00;
        MotionEvent motionEvent = r13.A00;
        View view = r13.A01;
        Object[] objArr = r12.A03;
        Uut uut = (Uut) objArr[0];
        boolean zA0i = 18o.A0i(objArr, 1);
        boolean zA0i2 = 18o.A0i(objArr, 2);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (zA0i && r3.A01 != null) {
                r3.A0S(new 2of(new Object[0], 0), C3736Lxv.class, "updateState:NTButton2Component.onPressDown");
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            if (zA0i && r3.A01 != null) {
                r3.A0S(new 2of(new Object[0], 1), C3736Lxv.class, "updateState:NTButton2Component.onPressUp");
            }
            if (actionMasked == 1 && uut != null) {
                if (zA0i2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (0.0f <= x && x <= AbstractC1600L6t.A02(view) && 0.0f <= y && y <= AbstractC1600L6t.A03(view)) {
                        uut.A05();
                    }
                } else if (AbstractC4926Mdw.A01(view, motionEvent)) {
                    uut.A05();
                }
            }
        }
        return true;
    }

    public void A14(1PS r5, 2vS r6) {
        C3792Lyp c3792Lyp = (C3792Lyp) r6;
        Boolean boolValueOf = Boolean.valueOf(A04(this.A01, 63, 62) != null);
        c3792Lyp.A00 = false;
        c3792Lyp.A01 = boolValueOf.booleanValue();
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
