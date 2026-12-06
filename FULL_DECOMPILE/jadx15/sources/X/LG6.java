package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;
import com.facebook.widget.RoundedCornersFrameLayout;
import java.lang.ref.WeakReference;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LG6 extends WgL {
    public static final int A08 = (int) (44.0f * AbstractC1601L6u.A0E().density);
    public DialogInterface.OnDismissListener A00;
    public View A01;
    public View A02;
    public final int A03;
    public final RoundedCornersFrameLayout A04;
    public final Vln A05;
    public final 9Ae A06;
    public final String A07;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:36:0x012b A[PHI: r17
      0x012b: PHI (r17v1 boolean) = (r17v0 boolean), (r17v3 boolean) binds: [B:30:0x00fe, B:32:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    public LG6(Context context, 7eS r20, Vln vln, 9Ae r22, String str) throws 0S4 {
        iVF c5588MsK;
        Integer numValueOf;
        super(context, 0);
        csz.A0g(r20);
        WeakReference weakReferenceA10 = null;
        this.A06 = r22;
        this.A05 = vln;
        this.A07 = str;
        int i = vln.getBoolean(53, false) ? 0 : A08;
        this.A03 = i;
        Uut uutA04 = Ssq.A04(vln, r22, 35);
        boolean z = vln.getBoolean(58, false);
        int iBI7 = vln.BI7(r22, 41, 55, 0);
        iBI7 = iBI7 == 0 ? 1k7.A02.A02(context) : iBI7;
        A0K(false, iBI7);
        int i2 = A08;
        ((WgL) this).A06 = i2;
        SlidingViewGroup slidingViewGroup = ((WgL) this).A0F;
        if (slidingViewGroup == null) {
            csz.A0x("slidingViewGroup");
            throw 0S4.createAndThrow();
        }
        slidingViewGroup.A05 = Math.max(i2, ((WgL) this).A02);
        Context context2 = r22.A00;
        RoundedCornersFrameLayout m2w = new M2W(context2, this);
        this.A04 = m2w;
        float fA00 = AbstractC4456MQh.A00(context, 16.0f);
        m2w.A0b(fA00, fA00, 0.0f, 0.0f);
        Paint paint = m2w.A01;
        if (paint != null) {
            paint.setColor(iBI7);
        }
        m2w.A00 = iBI7;
        if (vln.getBoolean(66, false)) {
            A0D(0.0f);
        } else {
            A0D(0.4f);
            if (((WgL) this).A0S) {
                ((WgL) this).A0S = false;
            }
            A0J(true);
            ((WgL) this).A00 = Fv3.A01(context, 1js.A1I);
        }
        ((WgL) this).A0J = vln.getBoolean(65, false);
        int iA00 = AbstractC4978Mem.A00(vln.BlD(44, 0.0f));
        int i3 = vln.getInt(45, 0);
        int iA07 = r20.A07() - i;
        int iMin = iA00 > 0 ? Math.min(iA00, iA07) : i3 > 0 ? (int) ((Math.min(100.0f, i3) / 100.0f) * iA07) : 0;
        int iA01 = AbstractC4978Mem.A00(vln.BlD(49, 0.0f));
        int i4 = vln.getInt(50, 0);
        if (iA01 > 0) {
            C5590MsM c5590MsM = new C5590MsM();
            c5590MsM.A00 = iA01;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c5588MsK = new C5589MsL();
            c5588MsK.A00 = i;
            c5588MsK.A01 = c5590MsM;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            if (i4 > 0) {
                C5591MsN c5591MsN = new C5591MsN(Math.min(100.0f, i4) / 100.0f);
                c5588MsK = new C5589MsL();
                c5588MsK.A00 = i;
                c5588MsK.A01 = c5591MsN;
            } else {
                c5588MsK = new C5588MsK();
                c5588MsK.A00 = i;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (iMin != 0) {
            if (!z) {
                m2w.setMinimumHeight(iMin);
            }
            iVF ivf = new iVF();
            ivf.A00 = iMin;
            ivf.A01 = c5588MsK;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c5588MsK = ivf;
        }
        A0G(c5588MsK);
        A0I(!vln.getBoolean(42, false));
        boolean z2 = false;
        if (vln.getBoolean(54, false)) {
            numValueOf = null;
        } else {
            z2 = true;
            csz.A0a(context2);
            Activity activityA00 = 09Y.A00(context2);
            if (activityA00 != null) {
                weakReferenceA10 = 18k.A10(activityA00);
                numValueOf = Integer.valueOf(activityA00.getRequestedOrientation());
                activityA00.setRequestedOrientation(1);
            } else {
                numValueOf = null;
            }
        }
        super/*X.Vyk*/.setOnDismissListener(new DialogInterfaceOnDismissListenerC5392Mnc(uutA04, this, numValueOf, weakReferenceA10, z2));
        A0E(new C5585MsH(context));
    }

    public void onBackPressed() {
        Uut uutA04 = Ssq.A04(this.A05, this.A06, 57);
        if (uutA04 == null) {
            super.onBackPressed();
        } else {
            uutA04.A05();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        int i;
        csz.A0q(view, 0);
        this.A01 = view;
        RoundedCornersFrameLayout roundedCornersFrameLayout = this.A04;
        roundedCornersFrameLayout.removeAllViews();
        int iA00 = 0;
        if (this.A05.getBoolean(42, false)) {
            i = 0;
        } else {
            View view2 = this.A02;
            if (view2 == null) {
                Context context = getContext();
                csz.A0a(context);
                int iA01 = AbstractC4456MQh.A00(context, 40.0f);
                int iA02 = AbstractC4456MQh.A00(context, 4.0f);
                9A6 r1 = 9A6.A00();
                r1.setShape(0);
                r1.setColor(Fv3.A01(context, 1js.A0L));
                r1.setSize(iA01, iA02);
                r1.setCornerRadius(AbstractC4456MQh.A00(context, 2.0f));
                view2 = new View(context);
                view2.setBackground(r1);
                AbstractC1603L6w.A16(view2, iA01, iA02);
                this.A02 = view2;
            }
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if (layoutParams2 != null) {
                i = layoutParams2.height;
                iA00 = layoutParams2.width;
            } else {
                i = 0;
            }
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iA00, i);
            layoutParams3.gravity = 1;
            Context context2 = getContext();
            csz.A0a(context2);
            iA00 = AbstractC4456MQh.A00(context2, 8.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = iA00;
            roundedCornersFrameLayout.addView(this.A02, layoutParams3);
            064.A0F(roundedCornersFrameLayout, new T7s(this, 2));
            ViewOnClickListenerC5443Mpy.A00(roundedCornersFrameLayout, this, 21);
            roundedCornersFrameLayout.setFocusable(true);
        }
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = iA00 + i;
        roundedCornersFrameLayout.addView(view, layoutParams4);
        super.setContentView(roundedCornersFrameLayout, new ViewGroup.LayoutParams(-1, -2));
    }

    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.A00 = onDismissListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void show() {
        if (getWindow() != null) {
            Window window = getWindow();
            csz.A0p(window);
            window.setSoftInputMode(16);
            String string = this.A05.getString(63);
            if (string != null) {
                Window window2 = getWindow();
                csz.A0p(window2);
                window2.setTitle(string);
            }
            UNq.A00(this.A06);
            if (18k.A1Y(1B2.A09(), 36310607014200513L)) {
                Window window3 = getWindow();
                csz.A0p(window3);
                window3.setFlags(1024, 1024);
            }
        }
        Vln vln = this.A05;
        AbstractC5262Mko.A03(this, this.A07, vln.BH7());
        A0L(false, false);
        Uut uutA04 = Ssq.A04(vln, this.A06, 36);
        if (uutA04 != null) {
            uutA04.A05();
        }
    }
}
