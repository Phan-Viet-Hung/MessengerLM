package X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lxw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3737Lxw extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A02;

    public C3737Lxw() {
        super("NTToggleButtonComponent");
    }

    public static void A04(1PS r3, boolean z, boolean z2) {
        if (r3.A01 != null) {
            r3.A0S(new 2of(new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2)}, 0), C3737Lxw.class, "updateState:NTToggleButtonComponent.onUpdateState");
        }
    }

    public 1Jx A0w(1PS r20) {
        String str;
        VjA vjAA05;
        C3794Lyr c3794Lyr = (C3794Lyr) Fv5.A0J(r20);
        Vln vln = this.A01;
        9Ae r10 = this.A02;
        boolean z = c3794Lyr.A00;
        boolean z2 = c3794Lyr.A01;
        Vln vlnCIu = vln.CIu(z2 ? 56 : 72);
        Uut uutA03 = vlnCIu != null ? Ssq.A03(vlnCIu, r10) : null;
        float fBlD = vln.BlD(65, 13.0f);
        boolean z3 = vln.getBoolean(62, true);
        String string = vln.getString(70);
        String string2 = vln.getString(76);
        String string3 = vln.getString(78);
        String string4 = vln.getString(59);
        int iBI7 = vln.BI7(r10, 79, 107, r10.A05 ? -1 : -16777216);
        int iBI8 = vln.BI7(r10, 77, 106, iBI7);
        int i = iBI7;
        if (z2) {
            i = iBI8;
        }
        int iBI9 = vln.BI7(r10, 71, 105, i);
        int i2 = iBI7;
        if (z2) {
            i2 = iBI8;
        }
        int iBI10 = vln.BI7(r10, 61, 104, i2);
        if (!z3) {
            if (!z2) {
                string2 = string3;
            }
            String[] strArr = {string4, string2, string3};
            int i3 = 0;
            while (true) {
                str = strArr[i3];
                if (str != null) {
                    break;
                }
                i3++;
                if (i3 >= 3) {
                    str = "";
                    break;
                }
            }
            int[] iArr = {57, z2 ? 74 : 55, 55};
            int i4 = 0;
            while (true) {
                Vln vlnCIu2 = vln.CIu(iArr[i4]);
                if (vlnCIu2 != null) {
                    vjAA05 = Ssq.A05(vlnCIu2, r10);
                    break;
                }
                i4++;
                if (i4 >= 3) {
                    vjAA05 = null;
                    break;
                }
            }
        } else if (z) {
            if (!z2) {
                string2 = string3;
            }
            String[] strArr2 = {string, string2, string3};
            int i5 = 0;
            while (true) {
                str = strArr2[i5];
                if (str != null) {
                    break;
                }
                i5++;
                if (i5 >= 3) {
                    str = "";
                    break;
                }
            }
            int[] iArr2 = {68, z2 ? 74 : 55, 55};
            int i6 = 0;
            while (true) {
                Vln vlnCIu3 = vln.CIu(iArr2[i6]);
                if (vlnCIu3 != null) {
                    vjAA05 = Ssq.A05(vlnCIu3, r10);
                    break;
                }
                i6++;
                if (i6 >= 3) {
                    vjAA05 = null;
                    break;
                }
            }
            iBI10 = iBI9;
        } else if (z2) {
            String[] strArr3 = {string2, string3};
            int i7 = 0;
            while (true) {
                str = strArr3[i7];
                if (str != null) {
                    break;
                }
                i7++;
                if (i7 >= 2) {
                    str = "";
                    break;
                }
            }
            int[] iArr3 = {74, 55};
            int i8 = 0;
            while (true) {
                Vln vlnCIu4 = vln.CIu(iArr3[i8]);
                if (vlnCIu4 != null) {
                    vjAA05 = Ssq.A05(vlnCIu4, r10);
                    break;
                }
                i8++;
                if (i8 >= 2) {
                    vjAA05 = null;
                    break;
                }
            }
            iBI10 = iBI8;
        } else {
            str = new String[]{string3}[0];
            if (str == null) {
                str = "";
            }
            Vln vlnCIu5 = vln.CIu(new int[]{55}[0]);
            vjAA05 = vlnCIu5 != null ? Ssq.A05(vlnCIu5, r10) : null;
            iBI10 = iBI7;
        }
        C3696LxG c3696LxG = new C3696LxG();
        Lf5 lf5 = new Lf5(c3696LxG, r20, 0);
        lf5.A03 = new String[]{"buttonText", "buttonTextColor", "buttonTextSize"};
        BitSet bitSetA0y = Fv3.A0y(3);
        lf5.A02 = bitSetA0y;
        lf5.A01 = c3696LxG;
        lf5.A00 = r20;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3696LxG.A02 = str;
        bitSetA0y.set(0);
        c3696LxG.A01 = ((3DF) lf5).A03.A04(fBlD);
        BitSet bitSet = lf5.A02;
        bitSet.set(2);
        lf5.A01.A00 = iBI10;
        bitSet.set(1);
        3DF.A05(bitSet, lf5.A03, 3);
        lf5.A0B();
        Lf4 lf4A00 = AbstractC4926Mdw.A00(lf5.A01, r20, vjAA05, z3);
        if (z3) {
            lf4A00.A1Q(r20.A0C(C3737Lxw.class, "NTToggleButtonComponent", new Object[]{uutA03, Boolean.valueOf(z2)}, -1336101728));
        }
        lf4A00.A1o("android.widget.ToggleButton");
        return lf4A00.A22();
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3794Lyr();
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
            A04(r8, true, zA0i);
        } else if (actionMasked == 1) {
            if (AbstractC4926Mdw.A01(view, motionEvent)) {
                A04(r8, false, !zA0i);
                if (uut != null) {
                    uut.A05();
                }
            } else {
                A04(r8, false, zA0i);
            }
        } else if (actionMasked == 3) {
            A04(r8, false, zA0i);
        }
        return true;
    }

    public void A14(1PS r4, 2vS r5) {
        C3794Lyr c3794Lyr = (C3794Lyr) r5;
        Boolean boolValueOf = Boolean.valueOf(this.A01.getBoolean(73, false));
        c3794Lyr.A00 = false;
        c3794Lyr.A01 = boolValueOf.booleanValue();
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
