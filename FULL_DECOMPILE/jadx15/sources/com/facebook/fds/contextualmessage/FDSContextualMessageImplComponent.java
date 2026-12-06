package com.facebook.fds.contextualmessage;

import X.0Rv;
import X.1Jx;
import X.1Nm;
import X.1PS;
import X.1QY;
import X.1R7;
import X.1Rt;
import X.1Rz;
import X.1S9;
import X.1js;
import X.20Y;
import X.2IP;
import X.2Ik;
import X.2J8;
import X.2JR;
import X.2JS;
import X.2LP;
import X.2pS;
import X.2vS;
import X.3DF;
import X.4MF;
import X.4MH;
import X.4nZ;
import X.5T1;
import X.5nA;
import X.5tT;
import X.69D;
import X.7Bs;
import X.9A6;
import X.AbstractC4461MQm;
import X.AbstractC4861Mcs;
import X.AbstractC5347Mmr;
import X.C1818LGk;
import X.C1823LGp;
import X.C1829LGv;
import X.C3772LyV;
import X.C4300MJx;
import X.C4439MPo;
import X.C5077MgZ;
import X.C5174MiE;
import X.C6608NOf;
import X.EnumC4090MBk;
import X.EnumC4151MDu;
import X.Fv3;
import X.Fv5;
import X.Fv6;
import X.InterfaceC6740NTi;
import X.LI4;
import X.LI5;
import X.LI7;
import X.LI8;
import X.MD5;
import X.ME3;
import X.MEA;
import X.MI0;
import X.MYP;
import X.MZr;
import X.ady;
import X.csz;
import X.iHq;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSContextualMessageImplComponent extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MEA A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4300MJx A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4439MPo A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public LI7 A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public LI8 A04;

    @Comparable(type = 12)
    @Prop(resType = iHq.A09)
    public 5nA A05;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A07;

    public FDSContextualMessageImplComponent() {
        super("FDSContextualMessageImplComponent");
        this.A06 = true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x018d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x018e  */
    /* JADX WARN: Code duplicated, block: B:46:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:48:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:57:0x0217  */
    public 1Jx A0w(1PS r19) {
        3DF r12;
        3DF r11;
        3DF r9;
        Context context;
        InterfaceC6740NTi interfaceC6740NTi;
        C3772LyV c3772LyV = (C3772LyV) Fv5.A0J(r19);
        C4439MPo c4439MPo = this.A02;
        MEA mea = this.A00;
        LI8 li8 = this.A04;
        LI7 li7 = this.A03;
        boolean z = this.A07;
        C4300MJx c4300MJx = this.A01;
        5nA r10 = this.A05;
        boolean z2 = c3772LyV.A00;
        7Bs.A17(1, c4439MPo, mea, li8);
        csz.A0h(li7);
        float fA00 = AbstractC4861Mcs.A00(69D.A0f, r19);
        1Jx r4 = null;
        if (z2) {
            r11 = null;
        } else {
            C1829LGv c1829LGv = new C1829LGv(r19);
            EnumC4090MBk enumC4090MBk = c4439MPo.A02;
            if (enumC4090MBk == null) {
                enumC4090MBk = EnumC4090MBk.LEVEL_3;
            }
            c1829LGv.A00 = enumC4090MBk;
            LI5 li5 = new LI5();
            li5.A02 = li8.A02;
            Resources resourcesA04 = r19.A04();
            Configuration configuration = resourcesA04.getConfiguration();
            csz.A0a(configuration);
            ((MYP) li5).A00 = AbstractC4461MQm.A00(configuration, ((MZr) li8).A00);
            li5.A01 = li8.A01;
            li5.A03 = li8.A03;
            c1829LGv.A0X(new LI8(li5));
            c1829LGv.A0A = li8.A00;
            c1829LGv.A0B = true;
            c1829LGv.A0D = false;
            LI4 li4 = new LI4();
            li4.A02 = li7.A02;
            Configuration configuration2 = resourcesA04.getConfiguration();
            csz.A0a(configuration2);
            li4.A00 = AbstractC4461MQm.A00(configuration2, li7.A00);
            li4.A01 = li7.A01;
            li4.A03 = li7.A03;
            c1829LGv.A0W(new LI7(li4));
            C5174MiE c5174MiEA00 = C5174MiE.A00();
            MEA mea2 = MEA.A04;
            c5174MiEA00.A02(mea == mea2 ? 1js.A1j : 1js.A1h);
            c1829LGv.A0Z(c5174MiEA00);
            C5174MiE c5174MiEA01 = C5174MiE.A00();
            c5174MiEA01.A02(mea == mea2 ? 1js.A1j : 1js.A1h);
            c1829LGv.A0a(c5174MiEA01);
            ((2Ik) c1829LGv.A0G).A04 = 2JR.A03;
            c1829LGv.AAd(2JS.A0C);
            c1829LGv.A0F();
            if (z) {
                MI0 mi0 = mea == mea2 ? MI0.A04 : MI0.A02;
                C1823LGp c1823LGp = new C1823LGp(r19);
                C5077MgZ c5077MgZA0A = c1823LGp.A0A(ady.A76);
                if (c5077MgZA0A == null) {
                    ((AbstractC5347Mmr) c1823LGp).A00 = true;
                    c5077MgZA0A = null;
                }
                c1823LGp.A00 = c5077MgZA0A;
                c1823LGp.A03 = EnumC4151MDu.A05;
                c1823LGp.A02 = mi0;
                c1823LGp.A04 = r19.A0C(FDSContextualMessageImplComponent.class, "FDSContextualMessageImplComponent", new Object[]{r10}, -360530675);
                c1823LGp.A0I(2132022447);
                c1823LGp.A0S("fds_contextual_message_close_button");
                r12 = c1823LGp.ASx(c4439MPo);
                if (r12 != null) {
                    69D r7 = 69D.A0L;
                    r12.A0h(AbstractC4861Mcs.A00(r7, r19));
                    r12.A0m(AbstractC4861Mcs.A00(r7, r19) - fA00);
                    r12.A0i(AbstractC4861Mcs.A00(r7, r19) - fA00);
                    3DF r0 = c1829LGv.ASx(c4439MPo);
                    if (r0 != null) {
                        r0.A0E();
                    } else {
                        r0 = null;
                    }
                    r11 = new 5T1(r19, (String) null);
                    r11.A26(r0);
                    r12.A0D();
                    r11.A26(r12);
                }
                if (c4300MJx != null || (interfaceC6740NTi = c4300MJx.A00) == null) {
                    r9 = null;
                } else {
                    interfaceC6740NTi.AAd(c4300MJx.A01);
                    interfaceC6740NTi.EFa(2J8.A09, AbstractC4861Mcs.A00(69D.A0L, r19));
                    interfaceC6740NTi.G6J("fds_bottom_add_on");
                    r9 = interfaceC6740NTi.ASx(c4439MPo);
                }
                if (r11 == null) {
                    return null;
                }
                if (r9 == null) {
                    r11.A1s("FDSContextualMessageTransitionKey");
                    4MF r14 = c4439MPo.A04;
                    9A6 r1 = Fv3.A0Z();
                    r1.setShape(0);
                    4MH r2 = 4MH.A09;
                    context = r19.A0B;
                    r1.setCornerRadius(r14.A06(context, r2));
                    r1.setColor(c4439MPo.A01(c4439MPo.A01));
                    r11.A1D(r1);
                } else {
                    3DF r3 = new 2pS(r19, (String) null, 0);
                    r3.A1s("FDSContextualMessageTransitionKey");
                    r3.A26(r11);
                    r3.A26(r9);
                    4MF r15 = c4439MPo.A04;
                    9A6 r13 = Fv3.A0Z();
                    r13.setShape(0);
                    4MH r5 = 4MH.A09;
                    context = r19.A0B;
                    r13.setCornerRadius(r15.A06(context, r5));
                    r13.setColor(c4439MPo.A01(c4439MPo.A01));
                    r3.A1D(r13);
                    r11 = r3;
                }
                if (4nZ.A01(context, true) && r12 != null && r9 != null) {
                    r9.A1n("fds_bottom_add_on");
                    r12.A1P(new 2LP((1PS) null, (Function0) null, C6608NOf.A01(11)));
                }
                if (mea != MEA.A06) {
                    C1818LGk c1818LGk = new C1818LGk(r19);
                    c1818LGk.A01 = ME3.A02;
                    c1818LGk.A00 = MD5.A03;
                    c1818LGk.A03 = 0Rv.A00;
                    C1818LGk c1818LGkA0V = c1818LGk.A0V(r11);
                    ME3 me3 = mea.style;
                    csz.A0q(me3, 0);
                    c1818LGkA0V.A01 = me3;
                    c1818LGkA0V.A02 = null;
                    C1818LGk c1818LGkA0P = c1818LGkA0V.A0P(null);
                    c1818LGkA0P.A00 = MD5.A02;
                    r11 = c1818LGkA0P.ASx(c4439MPo);
                }
            } else {
                r12 = null;
            }
            r11 = c1829LGv.ASx(c4439MPo);
            if (c4300MJx != null) {
                r9 = null;
            } else {
                r9 = null;
            }
            if (r11 == null) {
                return null;
            }
            if (r9 == null) {
                r11.A1s("FDSContextualMessageTransitionKey");
                4MF r16 = c4439MPo.A04;
                9A6 r6 = Fv3.A0Z();
                r6.setShape(0);
                4MH r8 = 4MH.A09;
                context = r19.A0B;
                r6.setCornerRadius(r16.A06(context, r8));
                r6.setColor(c4439MPo.A01(c4439MPo.A01));
                r11.A1D(r6);
            } else {
                3DF r17 = new 2pS(r19, (String) null, 0);
                r17.A1s("FDSContextualMessageTransitionKey");
                r17.A26(r11);
                r17.A26(r9);
                4MF r18 = c4439MPo.A04;
                9A6 r110 = Fv3.A0Z();
                r110.setShape(0);
                4MH r20 = 4MH.A09;
                context = r19.A0B;
                r110.setCornerRadius(r18.A06(context, r20));
                r110.setColor(c4439MPo.A01(c4439MPo.A01));
                r17.A1D(r110);
                r11 = r17;
            }
            if (4nZ.A01(context, true)) {
                r9.A1n("fds_bottom_add_on");
                r12.A1P(new 2LP((1PS) null, (Function0) null, C6608NOf.A01(11)));
            }
            if (mea != MEA.A06) {
                C1818LGk c1818LGk2 = new C1818LGk(r19);
                c1818LGk2.A01 = ME3.A02;
                c1818LGk2.A00 = MD5.A03;
                c1818LGk2.A03 = 0Rv.A00;
                C1818LGk c1818LGkA0V2 = c1818LGk2.A0V(r11);
                ME3 me4 = mea.style;
                csz.A0q(me4, 0);
                c1818LGkA0V2.A01 = me4;
                c1818LGkA0V2.A02 = null;
                C1818LGk c1818LGkA0P2 = c1818LGkA0V2.A0P(null);
                c1818LGkA0P2.A00 = MD5.A02;
                r11 = c1818LGkA0P2.ASx(c4439MPo);
            }
        }
        1Rt r21 = 20Y.A0S(1Rt.A02, "fds_contextual_message_impl_component");
        1Rz r22 = Fv3.A0a();
        if (r11 != null) {
            69D r23 = 69D.A0N;
            r11.A0q(AbstractC4861Mcs.A00(r23, r19));
            r11.A0p(AbstractC4861Mcs.A00(r23, r19));
            r4 = r11.A22();
        }
        return new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(r4, r22), false);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3772LyV();
    }

    public 1QY A0z(1PS r4) {
        C3772LyV c3772LyV = (C3772LyV) Fv5.A0J(r4);
        MEA mea = this.A00;
        boolean z = this.A06;
        boolean z2 = c3772LyV.A00;
        csz.A0o(mea);
        if (z2) {
            return mea.closedTransition;
        }
        return z ? mea.openTransition : mea.openTransitionWithoutEnter;
    }

    public Object A11(5nA r8, Object obj) {
        int i = r8.A01;
        if (i == -1048037474) {
            7Bs.A1G(r8, obj);
            return null;
        }
        if (i == -360530675) {
            1PS r5 = r8.A00.A00;
            5nA r4 = (5nA) r8.A03[0];
            View view = ((1R7) obj).A00;
            csz.A0q(r5, 0);
            csz.A0f(view);
            if (r5.A01 != null) {
                r5.A0R(Fv6.A0I(true, 0), FDSContextualMessageImplComponent.class, "updateState:FDSContextualMessageImplComponent.updateClosed");
            }
            if (r4 != null) {
                1R7 r0 = new 1R7();
                r0.A00 = view;
                r4.A00(r0);
            }
        }
        return null;
    }

    public void A14(1PS r2, 2vS r3) {
        ((C3772LyV) r3).A00 = false;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A06), this.A03, this.A01, this.A05, this.A00, this.A02, this.A04, null, null, null, null, Boolean.valueOf(this.A07), null};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
