package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L8h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1640L8h extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Drawable A02;

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A03;

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A04;

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A05;

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A06;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2qz A07;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2qy A08;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2lj A09;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public NSK A0A;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4640MXo A0B;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A0C;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0G;
    public static final 04O A0I = new 04O(2);
    public static final Drawable A0H = 2QY.A01(0.0f, -1, 520093696, 520093696);

    public C1640L8h() {
        super("SwipeableListItemComponent");
        this.A02 = A0H;
        this.A0D = false;
        this.A0E = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A0G = false;
    }

    public static final 1Jx A04(Drawable drawable, 5Pd r4, 1PS r5, boolean z) {
        r4.A1I(r5.A0A(C1640L8h.class, "SwipeableListItemComponent"));
        r4.A1O(r5.A0B(C1640L8h.class, "SwipeableListItemComponent", 71235917));
        r4.A1D(drawable);
        if (z) {
            r4.A11(2);
        }
        1Jx r0 = r4.A22();
        csz.A0a(r0);
        return r0;
    }

    public boolean A0V() {
        return true;
    }

    public /* bridge */ /* synthetic */ 1Oh A0i() {
        return new C5723MuV();
    }

    public void A0l(1PS r41, 1OT r42, 1Oh r43) {
        if (r41.A04 == null) {
            r41.A0F();
        }
        54R r17 = AbstractC1600L6t.A0R();
        54R r16 = AbstractC1600L6t.A0R();
        54R r6 = AbstractC1600L6t.A0R();
        54R r4 = AbstractC1600L6t.A0R();
        54R r3 = AbstractC1600L6t.A0R();
        54R r2 = AbstractC1600L6t.A0R();
        54R r1 = AbstractC1600L6t.A0R();
        1Jx r0 = this.A03;
        1Jx r5 = this.A05;
        1Jx r7 = this.A06;
        1Jx r8 = this.A04;
        Drawable drawable = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        boolean z = this.A0E;
        boolean z2 = this.A0D;
        C5723MuV c5723MuV = (C5723MuV) r43;
        ComponentTree componentTree = c5723MuV.A02;
        ComponentTree componentTree2 = c5723MuV.A03;
        C1644L8l c1644L8l = c5723MuV.A05;
        Integer num = c5723MuV.A0A;
        Integer num2 = c5723MuV.A09;
        Integer num3 = c5723MuV.A0B;
        Integer num4 = c5723MuV.A0C;
        Integer num5 = c5723MuV.A0D;
        csz.A0o(r42);
        csz.A0f(r0);
        if (componentTree == null || ((componentTree2 == null && c1644L8l == null) || num == null || num2 == null || num3 == null || num4 == null)) {
            AbstractC1641L8i.A00(drawable, r0, r5, r7, r8, r41, r17, r16, r6, r4, r3, r2, r1, null, num5 != null ? num5.intValue() : View.MeasureSpec.makeMeasureSpec(((2aI) r42).A01.A0B(), 1073741824), i, i2, z, z2);
        } else {
            componentTree.A0a((1Nv) null, View.MeasureSpec.makeMeasureSpec(num.intValue(), 1073741824), View.MeasureSpec.makeMeasureSpec(num2.intValue(), 1073741824));
            r17.A00 = componentTree;
            r16.A00 = componentTree2;
            r6.A00 = c1644L8l;
            r4.A00 = num;
            r3.A00 = num2;
            r2.A00 = num3;
            r1.A00 = num4;
        }
        c5723MuV.A00 = (ComponentTree) r17.A00;
        c5723MuV.A01 = (ComponentTree) r16.A00;
        c5723MuV.A04 = (C1644L8l) r6.A00;
        c5723MuV.A07 = (Integer) r4.A00;
        c5723MuV.A06 = (Integer) r3.A00;
        c5723MuV.A08 = (Integer) r2.A00;
        c5723MuV.A0E = (Integer) r1.A00;
    }

    public void A0m(1Oh r2, 1Oh r3) {
        C5723MuV c5723MuV = (C5723MuV) r2;
        C5723MuV c5723MuV2 = (C5723MuV) r3;
        c5723MuV.A06 = c5723MuV2.A06;
        c5723MuV.A00 = c5723MuV2.A00;
        c5723MuV.A01 = c5723MuV2.A01;
        c5723MuV.A07 = c5723MuV2.A07;
        c5723MuV.A04 = c5723MuV2.A04;
        c5723MuV.A08 = c5723MuV2.A08;
        c5723MuV.A09 = c5723MuV2.A09;
        c5723MuV.A02 = c5723MuV2.A02;
        c5723MuV.A03 = c5723MuV2.A03;
        c5723MuV.A0A = c5723MuV2.A0A;
        c5723MuV.A05 = c5723MuV2.A05;
        c5723MuV.A0B = c5723MuV2.A0B;
        c5723MuV.A0C = c5723MuV2.A0C;
        c5723MuV.A0D = c5723MuV2.A0D;
        c5723MuV.A0E = c5723MuV2.A0E;
    }

    public boolean A0o() {
        return true;
    }

    public void A0q(1PS r35, 1OT r36, 1Oh r37, 1Nv r38, int i, int i2) {
        if (r35.A04 == null) {
            r35.A0F();
        }
        54R r12 = AbstractC1600L6t.A0R();
        54R r11 = AbstractC1600L6t.A0R();
        54R r10 = AbstractC1600L6t.A0R();
        54R r9 = AbstractC1600L6t.A0R();
        54R r8 = AbstractC1600L6t.A0R();
        54R r7 = AbstractC1600L6t.A0R();
        54R r6 = AbstractC1600L6t.A0R();
        54R r5 = AbstractC1600L6t.A0R();
        1Jx r0 = this.A03;
        1Jx r1 = this.A05;
        1Jx r2 = this.A06;
        1Jx r15 = this.A04;
        Drawable drawable = this.A02;
        int i3 = this.A00;
        int i4 = this.A01;
        boolean z = this.A0E;
        boolean z2 = this.A0D;
        csz.A0o(r36);
        csz.A0h(r38);
        csz.A0i(r0);
        r5.A00 = Integer.valueOf(i);
        AbstractC1641L8i.A00(drawable, r0, r1, r2, r15, r35, r12, r11, r10, r9, r8, r7, r6, r38, i, i3, i4, z, z2);
        C5723MuV c5723MuV = (C5723MuV) r37;
        c5723MuV.A02 = (ComponentTree) r12.A00;
        c5723MuV.A03 = (ComponentTree) r11.A00;
        c5723MuV.A05 = (C1644L8l) r10.A00;
        c5723MuV.A0A = (Integer) r9.A00;
        c5723MuV.A09 = (Integer) r8.A00;
        c5723MuV.A0B = (Integer) r7.A00;
        c5723MuV.A0C = (Integer) r6.A00;
        c5723MuV.A0D = (Integer) r5.A00;
    }

    public void A0r(1PS r3, 1Oh r4, Object obj) {
        C1615L7i c1615L7i = (C1615L7i) obj;
        csz.A0o(c1615L7i);
        Integer num = c1615L7i.A0K;
        if (num != null) {
            c1615L7i.A0K = null;
            if (c1615L7i.A0M == num) {
                C1615L7i.A07(c1615L7i, num);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e9  */
    public void A0s(1PS r19, 1Oh r20, Object obj) {
        Integer num;
        ObjectAnimator objectAnimator;
        boolean z;
        C1615L7i c1615L7i = (C1615L7i) obj;
        2lj r11 = this.A09;
        2qz r0 = this.A07;
        NSK nsk = this.A0A;
        String str = this.A0C;
        boolean z2 = this.A0G;
        2qy r1 = this.A08;
        boolean z3 = this.A0F;
        C5723MuV c5723MuV = (C5723MuV) r20;
        ComponentTree componentTree = c5723MuV.A00;
        ComponentTree componentTree2 = c5723MuV.A01;
        C1644L8l c1644L8l = c5723MuV.A04;
        int iIntValue = c5723MuV.A07.intValue();
        int iIntValue2 = c5723MuV.A06.intValue();
        int iIntValue3 = c5723MuV.A08.intValue();
        int iIntValue4 = c5723MuV.A0E.intValue();
        csz.A0q(r19, 0);
        csz.A0q(c1615L7i, 1);
        csz.A0e(componentTree);
        c1615L7i.A0G = r1;
        c1615L7i.A0J = c1644L8l;
        if (!z2 || str == null) {
            num = null;
        } else {
            if (c1615L7i.A0V && str.equals(c1615L7i.A0P)) {
                Integer num2 = c1615L7i.A0M;
                if (num2 != null) {
                    int iIntValue5 = num2.intValue();
                    if (iIntValue5 == 0) {
                        num = 0Rv.A00;
                        z = c1615L7i.A0T;
                        if (z != z3) {
                        }
                    } else {
                        if (iIntValue5 != 2) {
                            if (iIntValue5 == 1) {
                                num = 0Rv.A00;
                                z = c1615L7i.A0T;
                                if (z != z3) {
                                }
                            } else if (iIntValue5 != 3) {
                            }
                        }
                        num = 0Rv.A0C;
                        z = c1615L7i.A0T;
                        if (z != z3) {
                        }
                    }
                }
            } else if (str.equals(c1615L7i.A0O) && (num = c1615L7i.A0L) != null) {
                z = c1615L7i.A0U;
                if (z != z3) {
                }
            }
            num = null;
        }
        c1615L7i.A0T = z3;
        c1615L7i.A0L = null;
        c1615L7i.A0O = null;
        c1615L7i.A0U = false;
        c1615L7i.A0C = componentTree;
        c1615L7i.A0D = componentTree2;
        c1615L7i.A03 = iIntValue;
        c1615L7i.A02 = iIntValue2;
        c1615L7i.A05 = iIntValue;
        c1615L7i.A04 = iIntValue2;
        c1615L7i.A07 = iIntValue3;
        c1615L7i.A09 = iIntValue4;
        c1615L7i.A0H = r11;
        c1615L7i.A0F = r0;
        c1615L7i.A0I = nsk;
        c1615L7i.A0P = str;
        c1615L7i.A0Q = true;
        c1615L7i.A0R = true;
        c1615L7i.A0V = z2;
        if (r11 != null) {
            r11.A01.add(c1615L7i);
        }
        if (num != null) {
            ComponentTree componentTree3 = c1615L7i.A0D;
            if (componentTree3 == null) {
                C1644L8l c1644L8l2 = c1615L7i.A0J;
                if (c1644L8l2 != null && (componentTree3 = (ComponentTree) c1644L8l2.A00.getValue()) != null) {
                    c1615L7i.A0D = componentTree3;
                }
            }
            ObjectAnimator objectAnimator2 = c1615L7i.A0B;
            if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = c1615L7i.A0B) != null) {
                objectAnimator.cancel();
            }
            c1615L7i.A0B = null;
            C1615L7i.A04(componentTree3, c1615L7i);
            C1615L7i.A07(c1615L7i, num);
            c1615L7i.A0M = num;
            c1615L7i.A0K = z3 ? num : null;
            return;
        }
        c1615L7i.A0E.A13(componentTree);
        C1615L7i.A06(c1615L7i);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0022  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    public void A0u(1PS r5, 1Oh r6, Object obj) {
        Integer num;
        C1615L7i c1615L7i = (C1615L7i) obj;
        csz.A0q(c1615L7i, 1);
        if (!c1615L7i.A0V || c1615L7i.A0P == null) {
            num = null;
        } else {
            Integer num2 = c1615L7i.A0M;
            if (num2 == null) {
                num = null;
            } else {
                int iIntValue = num2.intValue();
                if (iIntValue == 0) {
                    num = 0Rv.A00;
                } else {
                    if (iIntValue != 2) {
                        if (iIntValue == 1) {
                            num = 0Rv.A00;
                        } else if (iIntValue != 3) {
                            num = null;
                        }
                    }
                    num = 0Rv.A0C;
                }
            }
        }
        c1615L7i.A0L = num;
        c1615L7i.A0O = num != null ? c1615L7i.A0P : null;
        c1615L7i.A0U = c1615L7i.A0T;
        2lj r0 = c1615L7i.A0H;
        if (r0 != null) {
            r0.A01.remove(c1615L7i);
        }
        c1615L7i.A0C = null;
        c1615L7i.A0D = null;
        c1615L7i.A0J = null;
        c1615L7i.A03 = 0;
        c1615L7i.A02 = 0;
        c1615L7i.A05 = 0;
        c1615L7i.A04 = 0;
        c1615L7i.A07 = 0;
        c1615L7i.A09 = 0;
        c1615L7i.A0H = null;
        c1615L7i.A0F = null;
        c1615L7i.A0I = null;
        c1615L7i.A0Q = true;
        c1615L7i.A0R = true;
        c1615L7i.A0V = false;
        c1615L7i.A0T = false;
        c1615L7i.A0K = null;
        LithoView lithoView = c1615L7i.A0E;
        lithoView.A0n();
        lithoView.A13((ComponentTree) null);
        C1615L7i.A06(c1615L7i);
        c1615L7i.A0G = null;
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3779Lyc();
    }

    public Object A11(5nA r6, Object obj) {
        InterfaceC0805Kpv interfaceC0805Kpv;
        2lj r0;
        int i = r6.A01;
        if (i == -1351902487) {
            C1640L8h c1640L8h = r6.A00.A01;
            View view = ((1R7) obj).A00;
            C4640MXo c4640MXo = c1640L8h.A0B;
            csz.A0o(view);
            if (c4640MXo != null && (interfaceC0805Kpv = c4640MXo.A00.A01) != null) {
                interfaceC0805Kpv.onClick(view);
            }
        } else {
            if (i == -1048037474) {
                7Bs.A1G(r6, obj);
                return null;
            }
            if (i == 71235917) {
                C1640L8h c1640L8h2 = r6.A00.A01;
                View view2 = ((MZN) obj).A00;
                C4640MXo c4640MXo2 = c1640L8h2.A0B;
                boolean z = true;
                csz.A0q(view2, 1);
                if (c4640MXo2 != null) {
                    91q r2 = c4640MXo2.A00;
                    if (r2.A06 == 0Rv.A01 && (r0 = r2.A02) != null) {
                        String str = c4640MXo2.A01;
                        for (C1615L7i c1615L7i : r0.A01) {
                            if (csz.areEqual(c1615L7i.A0P, str)) {
                                c1615L7i.A0D();
                                break;
                            }
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    public void A14(1PS r2, 2vS r3) {
        ((C3779Lyc) r3).A00 = null;
    }

    public boolean A15() {
        return true;
    }

    public boolean canMeasure() {
        return true;
    }

    public 2Gc getMountType() {
        return 2Gc.A04;
    }

    public boolean isEquivalentProps(1Jx r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C1640L8h c1640L8h = (C1640L8h) r5;
                Drawable drawable = this.A02;
                Drawable drawable2 = c1640L8h.A02;
                if (drawable != null) {
                    if (drawable.equals(drawable2)) {
                    }
                } else if (drawable2 != null) {
                    return false;
                }
                1Jx r1 = this.A03;
                1Jx r0 = c1640L8h.A03;
                if (r1 != null) {
                    if (!1QF.A05(r1, r0)) {
                        return false;
                    }
                } else if (r0 != null) {
                    return false;
                }
                1Jx r2 = this.A04;
                1Jx r3 = c1640L8h.A04;
                if (r2 != null) {
                    if (!1QF.A05(r2, r3)) {
                        return false;
                    }
                } else if (r3 != null) {
                    return false;
                }
                NSK nsk = this.A0A;
                NSK nsk2 = c1640L8h.A0A;
                if (nsk != null) {
                    if (!nsk.equals(nsk2)) {
                        return false;
                    }
                } else if (nsk2 != null) {
                    return false;
                }
                if (this.A0D == c1640L8h.A0D && this.A0E == c1640L8h.A0E) {
                    1Jx r4 = this.A05;
                    1Jx r6 = c1640L8h.A05;
                    if (r4 != null) {
                        if (!1QF.A05(r4, r6)) {
                            return false;
                        }
                    } else if (r6 != null) {
                        return false;
                    }
                    if (this.A00 == c1640L8h.A00) {
                        C4640MXo c4640MXo = this.A0B;
                        C4640MXo c4640MXo2 = c1640L8h.A0B;
                        if (c4640MXo != null) {
                            if (!c4640MXo.equals(c4640MXo2)) {
                                return false;
                            }
                        } else if (c4640MXo2 != null) {
                            return false;
                        }
                        if (this.A0F == c1640L8h.A0F) {
                            2qy r7 = this.A08;
                            2qy r8 = c1640L8h.A08;
                            if (r7 != null) {
                                if (!r7.equals(r8)) {
                                    return false;
                                }
                            } else if (r8 != null) {
                                return false;
                            }
                            1Jx r9 = this.A06;
                            1Jx r10 = c1640L8h.A06;
                            if (r9 != null) {
                                if (!1QF.A05(r9, r10)) {
                                    return false;
                                }
                            } else if (r10 != null) {
                                return false;
                            }
                            if (this.A01 == c1640L8h.A01) {
                                String str = this.A0C;
                                String str2 = c1640L8h.A0C;
                                if (str != null) {
                                    if (!str.equals(str2)) {
                                        return false;
                                    }
                                } else if (str2 != null) {
                                    return false;
                                }
                                2qz r11 = this.A07;
                                2qz r12 = c1640L8h.A07;
                                if (r11 != null) {
                                    if (!r11.equals(r12)) {
                                        return false;
                                    }
                                } else if (r12 != null) {
                                    return false;
                                }
                                2lj r13 = this.A09;
                                2lj r14 = c1640L8h.A09;
                                if (r13 != null) {
                                    if (!r13.equals(r14)) {
                                        return false;
                                    }
                                } else if (r14 != null) {
                                    return false;
                                }
                                if (this.A0G != c1640L8h.A0G) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        C1640L8h c1640L8hMakeShallowCopy = super/*X.1Jx*/.makeShallowCopy();
        1Jx r0 = c1640L8hMakeShallowCopy.A03;
        c1640L8hMakeShallowCopy.A03 = r0 != null ? r0.makeShallowCopy() : null;
        1Jx r1 = c1640L8hMakeShallowCopy.A04;
        c1640L8hMakeShallowCopy.A04 = r1 != null ? r1.makeShallowCopy() : null;
        1Jx r2 = c1640L8hMakeShallowCopy.A05;
        c1640L8hMakeShallowCopy.A05 = r2 != null ? r2.makeShallowCopy() : null;
        1Jx r3 = c1640L8hMakeShallowCopy.A06;
        c1640L8hMakeShallowCopy.A06 = r3 != null ? r3.makeShallowCopy() : null;
        return c1640L8hMakeShallowCopy;
    }

    public Object onCreateMountContent(Context context) {
        csz.A0n(context);
        C1615L7i c1615L7i = new C1615L7i(context);
        LithoView lithoViewA0G = Fv5.A0G(context);
        c1615L7i.A0E = lithoViewA0G;
        c1615L7i.A0N = 0Rv.A0C;
        c1615L7i.addView(lithoViewA0G);
        c1615L7i.A01 = AbstractC1601L6u.A01(context);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1615L7i;
    }
}
