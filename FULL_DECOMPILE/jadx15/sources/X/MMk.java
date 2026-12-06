package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMk {
    public C4839McW A00;
    public NS8 A01;
    public NS9 A02;
    public 1Jx A03;
    public 1PS A04;
    public Integer A05;
    public Integer A06;
    public Runnable A07;
    public 0V3 A08;
    public Function0 A09;
    public boolean A0A;

    public final void A00() {
        C4839McW c4839McW = this.A00;
        if (c4839McW.A0D) {
            c4839McW.A00();
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0133  */
    public final void A01() {
        C4839McW c4839McW;
        Activity activity;
        Window window;
        View decorView;
        1PS r4 = this.A04;
        1Jx r3 = this.A03;
        Context context = r4.A0B;
        C1724LBr c1724LBr = new C1724LBr(context, null);
        LithoView lithoView = new LithoView(r4, (AttributeSet) null);
        c1724LBr.A00 = lithoView;
        20b r0 = ComponentTree.A04(r3, r4);
        r0.A02(false);
        AbstractC1600L6t.A1S(r0, lithoView);
        c1724LBr.addView(lithoView);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (4nZ.A00(c1724LBr.getContext())) {
            c4839McW = this.A00;
            c4839McW.A00 = 0;
            c4839McW.A0B = true;
            2Jt.A05(c1724LBr, 500L);
        } else {
            Integer num = this.A06;
            int iIntValue = num != null ? num.intValue() : 5000;
            MKL mkl = (MKL) 1DJ.A06(4HX.A0F(), 131358);
            String strDA3 = 19I.A0C(mkl.A01).DA3(1Dn.A02(1Dn.A03(1Dg.A0C, "usf/").A0I(4HW.A15("NOTIFICATION_TIMING")), mkl.A00.A00));
            if (strDA3 != null) {
                iIntValue = Math.max(iIntValue, Integer.parseInt(strDA3));
            }
            if (!this.A0A || (activity = (Activity) 02u.A00(context, Activity.class)) == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                c4839McW = this.A00;
                c4839McW.A00 = iIntValue;
            } else {
                Configuration configurationA09 = 18l.A09(context);
                if (configurationA09.keyboard == 2 && configurationA09.hardKeyboardHidden == 1 && !decorView.isInTouchMode()) {
                    c4839McW = this.A00;
                    c4839McW.A00 = 0;
                    long j = iIntValue;
                    ((Handler) this.A08.getValue()).postDelayed(this.A07, j);
                    if (!c1724LBr.isLaidOut() || c1724LBr.isLayoutRequested()) {
                        c1724LBr.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC5449Mq4(c1724LBr, this, j));
                    } else {
                        View viewFindViewWithTag = c1724LBr.findViewWithTag("fds_instant_feedback_right_addon_action");
                        if (viewFindViewWithTag != null && viewFindViewWithTag.requestFocus()) {
                            ViewTreeObserverOnTouchModeChangeListenerC5464MqJ viewTreeObserverOnTouchModeChangeListenerC5464MqJ = new ViewTreeObserverOnTouchModeChangeListenerC5464MqJ(c1724LBr, this, j);
                            ViewTreeObserver viewTreeObserver = c1724LBr.getViewTreeObserver();
                            viewTreeObserver.addOnWindowFocusChangeListener(viewTreeObserverOnTouchModeChangeListenerC5464MqJ);
                            viewTreeObserver.addOnTouchModeChangeListener(viewTreeObserverOnTouchModeChangeListenerC5464MqJ);
                            this.A09 = C6569NMr.A03(viewTreeObserver, viewTreeObserverOnTouchModeChangeListenerC5464MqJ, 22);
                            viewTreeObserverOnTouchModeChangeListenerC5464MqJ.A00();
                        }
                    }
                } else {
                    c4839McW = this.A00;
                    c4839McW.A00 = iIntValue;
                }
            }
        }
        c4839McW.A02(c1724LBr);
        c4839McW.A01 = new C5624Msu(this, 2);
        c4839McW.A02 = this.A02;
        Integer num2 = this.A05;
        if (num2 == null) {
            num2 = 0Rv.A00;
        }
        c4839McW.A06 = num2;
        c4839McW.A01();
        if (18k.A1Y(AbstractC1603L6w.A0S(), 72340658154314399L)) {
            AbstractC5180MiP.A02(c1724LBr, MDZ.SUCCESS);
        }
    }
}
