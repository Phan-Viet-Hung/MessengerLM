package X;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: X.L8o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1647L8o extends FrameLayout {
    public static WeakReference A08;
    public View A00;
    public C1651L8s A01;
    public Integer A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final C1654L8v A06;
    public final C1653L8u A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1647L8o(Context context) {
        super(context);
        csz.A0n(context);
        this.A07 = new C1653L8u();
        this.A06 = new C1654L8v();
        this.A03 = true;
        this.A04 = true;
        this.A05 = true;
        this.A02 = 0Rv.A0N;
    }

    public static final boolean A00() {
        return Build.VERSION.SDK_INT > 29;
    }

    public final void A01() {
        2aZ.A02("Window Insets Listeners must be cleared on the main thread");
        View view = this.A00;
        if (view != null) {
            0R4.A01(view, (0Lv) null);
            08T.A00(view, (0Vk) null);
        }
    }

    public final void A02() {
        View rootView;
        2aZ.A02("Reset window inset listeners must be called on the main thread");
        if (this.A05 || !A00()) {
            rootView = getRootView();
            csz.A0a(rootView);
        } else {
            rootView = this;
        }
        View view = this.A00;
        if (view != null) {
            0R4.A01(view, (0Lv) null);
            08T.A00(view, (0Vk) null);
        }
        C1651L8s c1651L8s = new C1651L8s(this, this);
        this.A01 = c1651L8s;
        0R4.A01(rootView, c1651L8s);
        08T.A00(rootView, this.A01);
        A08 = 18k.A10(this.A01);
        this.A00 = rootView;
    }

    public final void A03(Integer num) {
        csz.A0n(num);
        if (num != this.A02) {
            this.A02 = num;
            if (this.A00 != null) {
                A02();
            }
        }
    }

    public final void A04(boolean z) {
        if (z != this.A03) {
            this.A03 = z;
            requestApplyInsets();
        }
    }

    public final void A05(boolean z) {
        if (z != this.A04) {
            this.A04 = z;
            requestApplyInsets();
        }
    }

    public final void A06(boolean z) {
        if (z != this.A05) {
            this.A05 = z;
            if (this.A00 != null) {
                A02();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = 05s.A06(-678223469);
        super.onAttachedToWindow();
        A02();
        05s.A0C(1349575900, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(-2147182801);
        super.onDetachedFromWindow();
        View view = this.A00;
        if (view != null) {
            WeakReference weakReference = A08;
            if ((weakReference != null ? weakReference.get() : null) == this.A01) {
                0R4.A01(view, (0Lv) null);
                08T.A00(view, (0Vk) null);
            }
        }
        this.A07.A00.clear();
        this.A06.A00.clear();
        this.A00 = null;
        05s.A0C(1330504040, iA06);
    }
}
