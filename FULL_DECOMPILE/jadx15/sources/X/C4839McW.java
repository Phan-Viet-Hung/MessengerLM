package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import app.hushmessenger.extension.TonePalette;
import java.lang.ref.WeakReference;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.McW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4839McW {
    public int A00;
    public NS8 A01;
    public NS9 A02;
    public Integer A03;
    public Integer A04;
    public Integer A05;
    public Integer A06;
    public WeakReference A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public final Context A0E;
    public final WindowManager A0F;

    public C4839McW(Context context) {
        csz.A0n(context);
        this.A0E = context;
        Object systemService = context.getSystemService("window");
        csz.A0t(systemService, ANQ.A00(0));
        this.A0F = (WindowManager) systemService;
        Integer num = 0Rv.A00;
        this.A06 = num;
        this.A00 = 5000;
        this.A09 = true;
        this.A05 = num;
    }

    public final void A00() {
        WeakReference weakReference;
        LC1 lc1;
        if (!this.A0D || (weakReference = this.A07) == null || (lc1 = (LC1) weakReference.get()) == null) {
            return;
        }
        lc1.A03(AbstractC4469MQu.A00(lc1.A08));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    public final void A01() throws 0Up {
        LC1 lc1;
        int i;
        float f;
        int i2;
        Context context = this.A0E;
        0KK r3 = (0KK) 19I.A0F(new C5036Mfn(context).A00);
        WeakReference weakReference = this.A07;
        if (weakReference == null || (lc1 = (LC1) weakReference.get()) == null || this.A0D || r3 == null) {
            return;
        }
        WindowManager windowManager = this.A0F;
        this.A0D = true;
        int i3 = this.A0C ? -1 : -2;
        boolean zA00 = 4nZ.A00(context);
        if (this.A0B && zA00) {
            i = 32;
        } else {
            Configuration configurationA09 = 18l.A09(context);
            if (configurationA09.keyboard == 2 && configurationA09.hardKeyboardHidden == 1) {
                i = 32;
            } else {
                i = 131080;
            }
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(this.A08 ? -2 : -1, i3, 99, i, -3);
        layoutParams.gravity = 80;
        try {
            windowManager.addView(lc1, layoutParams);
            0OP r0 = 0OO.A00(lc1);
            int i4 = r0 != null ? r0.A00.A0E(519).A00 : 0;
            Integer num = this.A06;
            if (num != 0Rv.A00) {
                Resources resourcesA0A = 18l.A0A(context);
                switch (num.intValue()) {
                    case 0:
                        f = 0.0f;
                        break;
                    case TonePalette.NEUTRAL /* 1 */:
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 9:
                        f = 80.0f;
                        break;
                    case 3:
                        f = 68.0f;
                        break;
                    case 4:
                        f = 82.0f;
                        break;
                    case 5:
                        f = 48.0f;
                        break;
                    case 6:
                        f = 40.0f;
                        break;
                    case 7:
                        f = 104.0f;
                        break;
                    case 8:
                        f = 96.0f;
                        break;
                    default:
                        throw 18k.A1A();
                }
                int iA02 = 4al.A02(resourcesA0A, f);
                if (iA02 > 0) {
                    if (0 > i4) {
                        i4 = -i4;
                    } else {
                        if (iA02 >= i4) {
                            i2 = iA02;
                        }
                        layoutParams.y = i2;
                        windowManager.updateViewLayout(lc1, layoutParams);
                    }
                    i2 = i4 + iA02;
                    layoutParams.y = i2;
                    windowManager.updateViewLayout(lc1, layoutParams);
                }
            }
            int i5 = this.A00;
            if (i5 != 0) {
                lc1.A00 = i5;
            }
            Context context2 = lc1.getContext();
            if (context2 != null) {
                int iIntValue = lc1.A09.intValue();
                if (iIntValue == 1) {
                    lc1.setTranslationY(0.0f);
                    lc1.setAlpha(0.0f);
                    csz.A0p(lc1.animate().setDuration(AbstractC4469MQu.A00(lc1.A07)).setInterpolator(7YF.A06.value).alpha(1.0f).setListener(lc1.A02));
                } else {
                    if (iIntValue != 0) {
                        throw 18k.A1A();
                    }
                    lc1.setTranslationY(lc1.getHeight() + LC1.A00(context2));
                    lc1.setAlpha(0.0f);
                    lc1.A04(lc1.A02, AbstractC4469MQu.A00(lc1.A07));
                }
                LC1.A01(lc1);
            }
        } catch (WindowManager.BadTokenException e) {
            r3.softReport("FDSInternalPopoverWindow", "You are attempting to call .show() on a popover window after your activity has stopped. This is generally unsafe & undefined behavior.", e);
        }
    }

    public final void A02(View view) {
        Context context = this.A0E;
        LC1 lc1 = new LC1(context, null);
        lc1.A07 = 0Rv.A01;
        lc1.A08 = 0Rv.A0C;
        LBO lbo = new LBO();
        lbo.A00 = lc1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lc1.A04 = new GestureDetector(context, lbo);
        lc1.A0D = true;
        lc1.A09 = 0Rv.A00;
        lc1.A01 = new L8Z(lc1, 1);
        lc1.A02 = new L8Z(lc1, 2);
        lc1.A0A = new N88(lc1);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (this.A0C) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 80);
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
            lc1.addView(view, layoutParams);
        } else {
            lc1.addView(view);
        }
        if (this.A0C && this.A0A) {
            lc1.setOnTouchListener(new ViewOnTouchListenerC5454Mq9(view, this, 0));
        }
        lc1.A0D = this.A09;
        lc1.A09 = this.A05;
        lc1.A0B = this.A0B;
        Integer num = this.A03;
        if (num != null) {
            lc1.A07 = num;
        }
        Integer num2 = this.A04;
        if (num2 != null) {
            lc1.A08 = num2;
        }
        lc1.A05 = new C5624Msu(this, 3);
        lc1.A06 = new C5628Msy(this, 1);
        this.A07 = 18k.A10(lc1);
    }
}
