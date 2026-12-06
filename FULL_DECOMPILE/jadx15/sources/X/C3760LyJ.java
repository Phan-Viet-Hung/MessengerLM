package X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LyJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3760LyJ extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A02;

    public C3760LyJ() {
        super("NTToggleButton2Component");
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

    public static void A05(1PS r3, boolean z, boolean z2) {
        if (r3.A01 != null) {
            r3.A0S(new 2of(new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2)}, 0), C3760LyJ.class, "updateState:NTToggleButton2Component.onUpdateState");
        }
    }

    public 1Jx A0w(1PS r13) {
        Vln vlnA04;
        Vln vlnA05;
        C3793Lyq c3793Lyq = (C3793Lyq) Fv5.A0J(r13);
        Vln vln = this.A01;
        9Ae r5 = this.A02;
        boolean z = c3793Lyq.A00;
        boolean z2 = c3793Lyq.A01;
        Vln vlnCIu = vln.CIu(z2 ? 50 : 61);
        Uut uutA03 = vlnCIu != null ? Ssq.A03(vlnCIu, r5) : null;
        boolean z3 = vln.getBoolean(54, true);
        if (!z3) {
            vlnA04 = A04(vln, 52, z2 ? 65 : 49, 49);
            vlnA05 = A04(vln, 51, z2 ? 63 : 42, 42);
        } else if (z) {
            vlnA04 = A04(vln, 58, z2 ? 65 : 49, 49);
            vlnA05 = A04(vln, 57, z2 ? 63 : 42, 42);
        } else if (z2) {
            vlnA04 = A04(vln, 65, 49);
            vlnA05 = A04(vln, 63, 42);
        } else {
            vlnA04 = A04(vln, 49);
            vlnA05 = A04(vln, 42);
        }
        1Jx r6 = vlnA04 != null ? Ssq.A00(r13, vlnA04, r5).A22() : null;
        VjA vjAA05 = vlnA05 != null ? Ssq.A05(vlnA05, r5) : null;
        if (r6 == null) {
            r6 = AbstractC4916Mdl.A00(r13).A22();
        }
        Lf4 lf4A00 = AbstractC4926Mdw.A00(r6, r13, vjAA05, z3);
        if (z3) {
            lf4A00.A1Q(r13.A0C(C3760LyJ.class, "NTToggleButton2Component", new Object[]{uutA03, Boolean.valueOf(z2)}, -1336101728));
        }
        lf4A00.A1o("android.widget.ToggleButton");
        return lf4A00.A22();
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3793Lyq();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    public Object A11(5nA r10, Object obj) {
        int i = r10.A01;
        if (i != -1336101728) {
            if (i == -1048037474) {
                7Bs.A1G(r10, obj);
            }
            return null;
        }
        1PO r11 = (1PO) obj;
        1PS r8 = r10.A00.A00;
        MotionEvent motionEvent = r11.A00;
        View view = r11.A01;
        Object[] objArr = r10.A03;
        Uut uut = (Uut) objArr[0];
        boolean zA0i = 18o.A0i(objArr, 1);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            A05(r8, true, zA0i);
        } else if (actionMasked == 1) {
            if (AbstractC4926Mdw.A01(view, motionEvent)) {
                A05(r8, false, !zA0i);
                if (uut != null) {
                    uut.A05();
                }
            } else {
                A05(r8, false, zA0i);
            }
        } else if (actionMasked == 3) {
            A05(r8, false, zA0i);
        }
        return true;
    }

    public void A14(1PS r4, 2vS r5) {
        C3793Lyq c3793Lyq = (C3793Lyq) r5;
        Boolean boolValueOf = Boolean.valueOf(this.A01.getBoolean(62, false));
        c3793Lyq.A00 = false;
        c3793Lyq.A01 = boolValueOf.booleanValue();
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
