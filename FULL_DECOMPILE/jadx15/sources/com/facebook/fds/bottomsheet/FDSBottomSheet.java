package com.facebook.fds.bottomsheet;

import X.001;
import X.0S4;
import X.0Up;
import X.18m;
import X.1Jx;
import X.1PS;
import X.1js;
import X.1xk;
import X.1xt;
import X.2LP;
import X.39B;
import X.AbstractC1600L6t;
import X.AbstractC1817LGj;
import X.AbstractC1824LGq;
import X.C1841LHt;
import X.C2435Lbw;
import X.C4345MLq;
import X.C5072MgU;
import X.C5078Mgb;
import X.C5125MhP;
import X.C5170Mi9;
import X.C5584MsG;
import X.Dhh;
import X.EnumC4123MCs;
import X.EnumC4250MHz;
import X.Fv2;
import X.Fv5;
import X.LGF;
import X.LGG;
import X.LGN;
import X.LH1;
import X.LHe;
import X.MCB;
import X.MWI;
import X.MWJ;
import X.MXP;
import X.MY4;
import X.MYM;
import X.PVI;
import X.UXH;
import X.ViewOnClickListenerC5443Mpy;
import X.WgL;
import X.csz;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSBottomSheet {
    public final C5125MhP A00;

    /* JADX WARN: Code duplicated, block: B:39:0x00d2 A[PHI: r1
      0x00d2: PHI (r1v3 int) = (r1v2 int), (r1v5 int) binds: [B:36:0x00ca, B:38:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    public FDSBottomSheet(Activity activity, View view, MY4 my4, 1Jx r19, 1PS r20, Integer num, Iterable iterable, String str, Function1 function1, Function1 function2, int i, boolean z, boolean z2) {
        LGN lgnA00;
        int iIntValue;
        Integer num2;
        Integer num3;
        boolean zA1Q = 18m.A1Q(r20, activity);
        C5170Mi9 c5170Mi9A00 = C5125MhP.A00(r20);
        c5170Mi9A00.A02 = activity;
        c5170Mi9A00.A0H = str;
        c5170Mi9A00.A0C = (my4 == null || iterable != null) ? null : A00(my4, r20);
        c5170Mi9A00.A0G = null;
        c5170Mi9A00.A0F = r19;
        if (iterable == null) {
            lgnA00 = null;
        } else {
            LGN lgn = new LGN(r20);
            ArrayList arrayListA02 = 39B.A02(iterable);
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                MYM mym = (MYM) it.next();
                LH1 lh1 = new LH1(r20);
                C5078Mgb c5078Mgb = mym.A02;
                lh1.A05 = c5078Mgb.A01();
                C1841LHt c1841LHt = new C1841LHt(r20);
                c1841LHt.A0V(mym.A00);
                UXH uxh = new UXH();
                uxh.A00 = c1841LHt;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                lh1.A03 = uxh;
                C5072MgU c5072MgU = mym.A01;
                if (c5072MgU != null) {
                    lh1.A04 = c5072MgU.A01();
                }
                int iIntValue2 = Integer.MAX_VALUE;
                if (c5072MgU == null || (num3 = c5072MgU.A01) == null) {
                    iIntValue = Integer.MAX_VALUE;
                } else {
                    iIntValue = num3.intValue();
                    if (iIntValue > 0) {
                    }
                    num2 = c5078Mgb.A01;
                    if (num2 != null || (iIntValue2 = num2.intValue()) > 0) {
                        lh1.A01 = iIntValue2;
                    }
                    lh1.A02 = new ViewOnClickListenerC5443Mpy(mym, 3);
                    lh1.A07 = zA1Q;
                    arrayListA02.add(new MWI(lh1));
                }
                lh1.A00 = iIntValue;
                num2 = c5078Mgb.A01;
                if (num2 != null) {
                    lh1.A01 = iIntValue2;
                } else {
                    lh1.A01 = iIntValue2;
                }
                lh1.A02 = new ViewOnClickListenerC5443Mpy(mym, 3);
                lh1.A07 = zA1Q;
                arrayListA02.add(new MWI(lh1));
            }
            lgnA00 = lgn.A00(ImmutableList.copyOf(arrayListA02));
            lgnA00.A00 = my4 == null ? null : A00(my4, r20);
        }
        c5170Mi9A00.A0D = lgnA00;
        c5170Mi9A00.A04 = view;
        c5170Mi9A00.A0B = null;
        c5170Mi9A00.A03 = null;
        c5170Mi9A00.A07 = function1 == null ? null : new PVI(function1, 0);
        c5170Mi9A00.A06 = function2 != null ? new C5584MsG(function2, 0) : null;
        c5170Mi9A00.A0I = z;
        c5170Mi9A00.A00 = i;
        c5170Mi9A00.A0K = false;
        c5170Mi9A00.A0M = z2;
        c5170Mi9A00.A0A = num.intValue() != 0 ? EnumC4123MCs.A02 : EnumC4123MCs.A03;
        this.A00 = c5170Mi9A00.A02(CallerContext.A08);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MWJ A00(MY4 my4, 1PS r7) throws 0Up {
        LGF lgf = new LGF(r7);
        lgf.A0W(my4.A01);
        C2435Lbw c2435Lbw = my4.A00;
        if (c2435Lbw != null) {
            LGG lgg = new LGG(r7);
            lgg.A0V(c2435Lbw.A00);
            lgg.A0P(c2435Lbw.A04);
            lgg.A06 = new 2LP((1PS) null, (Function0) null, c2435Lbw.A05);
            MCB mcbA08 = LHe.A08(c2435Lbw.A03);
            synchronized (lgg) {
                lgg.A05 = mcbA08;
            }
            ((AbstractC1824LGq) lgg).A03 = LHe.A05(c2435Lbw.A02);
            EnumC4250MHz enumC4250MHz = c2435Lbw.A01;
            csz.A0n(enumC4250MHz);
            ((AbstractC1824LGq) lgg).A01 = enumC4250MHz;
            lgg.A08 = c2435Lbw.A06;
            ((AbstractC1817LGj) lgf).A00 = MXP.A00(lgg);
        }
        ((AbstractC1817LGj) lgf).A02 = my4.A02;
        return new MWJ(lgf);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A01(FDSBottomSheet fDSBottomSheet, FDSBottomSheet fDSBottomSheet2) throws 0S4 {
        WgL wgL;
        Window window;
        1js r1;
        C5125MhP c5125MhP = fDSBottomSheet.A00;
        C5125MhP c5125MhP2 = fDSBottomSheet2.A00;
        csz.A0n(c5125MhP2);
        WgL wgL2 = c5125MhP.A01;
        if (wgL2 == null) {
            throw 001.A0Q("update can only be applied to a dialog which has previously called FDSBottomSheet#show()");
        }
        boolean zA1T = 001.A1T(c5125MhP.A02);
        C4345MLq c4345MLq = c5125MhP2.A03;
        c5125MhP.A03 = c4345MLq;
        c5125MhP.A02 = c5125MhP2.A02;
        SlidingViewGroup slidingViewGroup = wgL2.A0F;
        if (slidingViewGroup == null) {
            csz.A0x("slidingViewGroup");
            throw 0S4.createAndThrow();
        }
        slidingViewGroup.A0E = true;
        C5125MhP.A01(c5125MhP.A00, wgL2, c4345MLq, AbstractC1600L6t.A14(c5125MhP, 1));
        if ((!zA1T && c5125MhP.A02 == null) || (wgL = c5125MhP.A01) == null || (window = wgL.getWindow()) == null) {
            return;
        }
        C4345MLq c4345MLq2 = c5125MhP.A03;
        EnumC4123MCs enumC4123MCs = c5125MhP.A02;
        if (enumC4123MCs == null || (r1 = enumC4123MCs.usageColor) == null) {
            r1 = c4345MLq2.A0A.usageColor;
        }
        csz.A0n(r1);
        int iA01 = Fv5.A01(r1, c4345MLq2.A0I);
        window.setNavigationBarColor(iA01);
        1xt.A02(window, 1xk.A00(iA01) < 0.5d);
        View viewFindViewWithTag = window.getDecorView().findViewWithTag(Fv2.A00(288));
        if (viewFindViewWithTag != null) {
            Dhh.A14(viewFindViewWithTag, iA01);
        }
    }

    public final void A02() {
        this.A00.A03();
    }

    public final void A03() {
        WgL wgL = this.A00.A01;
        if (wgL != null) {
            wgL.Ai1();
        }
    }

    public final void A04() {
        this.A00.A04();
    }
}
