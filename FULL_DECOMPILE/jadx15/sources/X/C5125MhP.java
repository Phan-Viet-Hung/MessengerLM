package X;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.resources.ui.FbLinearLayout;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MhP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5125MhP {
    public Context A00;
    public WgL A01;
    public EnumC4123MCs A02;
    public C4345MLq A03;

    @Deprecated(message = "This component has been deprecated, please use KComponent version", replaceWith = @ReplaceWith(expression = "FDSBottomSheet", imports = {"com.facebook.fds.bottomsheet.FDSBottomSheet"}))
    public static final C5170Mi9 A00(1PS r2) {
        csz.A0n(r2);
        return new C5170Mi9(4MF.A01(r2), r2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A01(Context context, WgL wgL, C4345MLq c4345MLq, Function0 function0) throws 0S4 {
        2IP r19;
        2JV r11;
        LifecycleOwner lifecycleOwner;
        MXQ mxq;
        LH3 lh3;
        CallerContext callerContext = c4345MLq.A04;
        if (callerContext == null) {
            callerContext = CallerContext.A08;
        }
        LGN lgn = c4345MLq.A0D;
        if (lgn == null) {
            r19 = c4345MLq.A0G;
        } else {
            lgn.A01 = new N84(wgL);
            csz.A0q(callerContext, 0);
            1PS r6 = lgn.A02;
            csz.A0q(r6, 0);
            LGR lgr = new LGR(r6);
            lgr.A01 = ImmutableList.builder();
            lgr.A00 = C4568MUt.A00;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            DPY dpyA0V = 18l.A0V(lgn.A03.build());
            while (dpyA0V.hasNext()) {
                MWI mwi = (MWI) dpyA0V.next();
                Runnable runnable = lgn.A01;
                LH1 lh1 = mwi.A00;
                lh1.A06 = runnable;
                lgr.A01.add(lh1);
            }
            1Jx r8 = lgr.A0D(callerContext);
            1Ro r7 = r8 != null ? new 1Ro(r8, (1Rt) null, (9B0) null, (fum) null, (Function3) null, 49146, false, true, false, false, false) : null;
            MWJ mwj = lgn.A00;
            1Jx r5 = mwj != null ? mwj.A00.A0D(callerContext) : null;
            1Rt r20 = AbstractC5343Mmn.A0F(1js.A2N, r6, 1Rt.A02);
            ArrayList arrayListA0v = ANS.A0v(r5);
            if (r7 != null) {
                arrayListA0v.add(r7);
            }
            r19 = new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0v, false);
        }
        MWJ mwj2 = c4345MLq.A0C;
        1Jx r10 = c4345MLq.A0H;
        4o0 r9 = null;
        if (r10 == null && (mwj2 == null || (r10 = mwj2.A00.A0D(callerContext)) == null)) {
            r10 = null;
        }
        1PS r12 = c4345MLq.A0I;
        MJW mjw = c4345MLq.A0B;
        if (mjw == null || (lh3 = mjw.A00) == null) {
            r11 = null;
        } else {
            1Rt r21 = Fv6.A0X(1Rt.A02, 2J6.A0U());
            ArrayList arrayListA0z = 001.A0z();
            LH3.A09(callerContext, lh3, arrayListA0z);
            r11 = new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        1js r3 = c4345MLq.A0A.usageColor;
        csz.A0n(r3);
        int iA01 = Fv5.A01(r3, c4345MLq.A0I);
        C6557NMf c6557NMfA02 = C6557NMf.A02(wgL, 70);
        View view = c4345MLq.A03;
        int i = c4345MLq.A01;
        boolean z = c4345MLq.A0N || ((mxq = c4345MLq.A0E) != null && mxq.A01);
        4MF r0 = c4345MLq.A0F;
        csz.A0n(r12);
        csz.A0e(r0);
        Context context2 = r12.A0B;
        FbLinearLayout fbLinearLayout = new FbLinearLayout(context2);
        fbLinearLayout.setOrientation(1);
        fbLinearLayout.setTag("fds_bottom_sheet_content_layout");
        if (!z) {
            2LP r15 = new 2LP((1PS) null, (Function0) null, C6610NOh.A03(c6557NMfA02, 89));
            9A6 r14 = 9A6.A00();
            r14.setShape(0);
            AbstractC5343Mmn.A0H(r14, 1js.A0L, r12);
            r14.setSize(AbstractC4456MQh.A00(context2, 40.0f), AbstractC4456MQh.A00(context2, 4.0f));
            r14.setCornerRadius(4MF.A01(r12).A06(context2, 4MH.A0H));
            LithoView lithoViewA02 = 1uA.A02(new 2Km(r14, ImageView.ScaleType.FIT_CENTER, C6610NOh.A00(Fv7.A0a(2QL.A0Q(2H1.A0S(1Rt.A02, Fv7.A0w(AbstractC4861Mcs.A00(69D.A0B, r12))), (1S9) null, (Float) null, ANR.A0i(), (Float) null), r12.A0M(2132022447)), r15, 86), true), r12);
            lithoViewA02.setTag("fds_bottom_sheet_handle");
            fbLinearLayout.addView(lithoViewA02);
        }
        if (r10 != null) {
            LithoView lithoViewA03 = 1uA.A02(r10, r12);
            lithoViewA03.setTag("fds_bottom_sheet_header");
            fbLinearLayout.addView(lithoViewA03, -1, -2);
        }
        if (view != null) {
            if (view.getParent() != null) {
                ViewParent parent = view.getParent();
                csz.A0t(parent, 7Bq.A00(0));
                ((ViewGroup) parent).removeView(view);
            }
            if (r11 != null) {
                fbLinearLayout.addView(view, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                fbLinearLayout.addView(1uA.A02(r11, r12), -1, -2);
            } else {
                fbLinearLayout.addView(view, -1, -2);
            }
        } else if (r19 != null) {
            LifecycleOwner lifecycleOwnerA00 = 1QE.A00(context2);
            20b r13 = new 20b(r12);
            r13.A04 = r19;
            boolean z2 = lifecycleOwnerA00 instanceof LifecycleOwner;
            if (z2 && (lifecycleOwner = lifecycleOwnerA00) != null) {
                r9 = new 4o0(lifecycleOwner);
            }
            r13.A07 = r9;
            r13.A02 = z2 ? lifecycleOwnerA00 : null;
            r13.A01(04s.A00(r12.A03.A01).A00);
            LithoView lithoViewA04 = 1uA.A03(r12, r13.A00());
            if (r11 != null) {
                fbLinearLayout.addView(lithoViewA04, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                fbLinearLayout.addView(1uA.A02(r11, r12), -1, -2);
            } else {
                fbLinearLayout.addView(lithoViewA04);
            }
        } else if (r11 != null) {
            fbLinearLayout.addView(1uA.A02(r11, r12), -1, -2);
        }
        RoundedCornersFrameLayout roundedCornersFrameLayout = new RoundedCornersFrameLayout(context2);
        float fA06 = r0.A06(context2, 4MH.A03);
        roundedCornersFrameLayout.A0b(fA06, fA06, 0.0f, 0.0f);
        Paint paint = roundedCornersFrameLayout.A01;
        if (paint != null) {
            paint.setColor(iA01);
        }
        roundedCornersFrameLayout.A00 = iA01;
        if (i == 0) {
            i = -1;
        }
        roundedCornersFrameLayout.addView(fbLinearLayout, new ViewGroup.LayoutParams(-1, i));
        wgL.setContentView(roundedCornersFrameLayout, new ViewGroup.LayoutParams(-1, -1));
        boolean z3 = c4345MLq.A0O;
        1js r4 = c4345MLq.A0A.usageColor;
        csz.A0q(r4, 0);
        wgL.A0K(z3, Fv5.A01(r4, c4345MLq.A0I));
        int iA02 = AbstractC4861Mcs.A01(69D.A0E, c4345MLq.A0I);
        wgL.A06 = iA02;
        SlidingViewGroup slidingViewGroup = wgL.A0F;
        if (slidingViewGroup == null) {
            csz.A0x("slidingViewGroup");
            throw 0S4.createAndThrow();
        }
        slidingViewGroup.A05 = Math.max(iA02, wgL.A02);
        if (!wgL.isShowing()) {
            wgL.A0G(c4345MLq.A08);
            wgL.A0F(c4345MLq.A09);
        }
        slidingViewGroup.A0F = true;
        wgL.A09 = c4345MLq.A05;
        Window window = wgL.getWindow();
        if (window != null) {
            int iA00 = 001.A00(function0.invoke());
            window.setNavigationBarColor(iA00);
            1xt.A02(window, 1xk.A00(iA00) < 0.5d);
        }
        wgL.setOnShowListener(new HEX(0, c4345MLq.A02, wgL, function0));
        wgL.A0A = c4345MLq.A06;
        wgL.A0B = c4345MLq.A07;
        wgL.A0E(new C5585MsH(context));
        wgL.A0J = c4345MLq.A0K;
        wgL.A0K = c4345MLq.A0L;
        wgL.A00 = Fv5.A01(1js.A1I, c4345MLq.A0I);
        wgL.A0R = c4345MLq.A0P;
        MXQ mxq2 = c4345MLq.A0E;
        if (mxq2 != null) {
            wgL.A0I(!mxq2.A00);
            wgL.setCanceledOnTouchOutside(true);
        }
        Window window2 = wgL.getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(c4345MLq.A00);
            CharSequence charSequence = c4345MLq.A0J;
            if (charSequence != null) {
                window2.setTitle(charSequence);
            }
        }
        wgL.A0D(0.4f);
        if (wgL.A0S) {
            wgL.A0S = false;
        }
        wgL.A0J(false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final WgL A02() throws 0S4 {
        Window window;
        Context context = this.A00;
        WgL wgL = new WgL(context, 0);
        A01(context, wgL, this.A03, AbstractC1600L6t.A14(this, 0));
        if (this.A03.A0M && (window = wgL.getWindow()) != null) {
            window.setFlags(1024, 1024);
        }
        return wgL;
    }

    public final void A03() {
        WgL wgL = this.A01;
        if (wgL != null) {
            wgL.dismiss();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void A04() throws 0S4 {
        WgL wgL = this.A01;
        if (wgL == null || !wgL.isShowing()) {
            WgL wgLA02 = A02();
            wgLA02.A0L(false, false);
            this.A01 = wgLA02;
        }
    }
}
