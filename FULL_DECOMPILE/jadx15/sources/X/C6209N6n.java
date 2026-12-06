package X;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.N6n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6209N6n implements InterfaceC6716NSk {
    public InterfaceC7004NbZ A00;
    public C1654L8v A01;
    public C1653L8u A02;
    public 1Vl A03;
    public Function0 A04;
    public Function0 A05;
    public Function1 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public static final void A00(C6209N6n c6209N6n) {
        View decorView;
        Window windowDYt = c6209N6n.A00.DYt();
        if (windowDYt == null || (decorView = windowDYt.getDecorView()) == null) {
            return;
        }
        if (c6209N6n.A08 || c6209N6n.A09) {
            08T.A00(decorView, (0Vk) null);
            0R4.A01(decorView, (0Lv) null);
        }
    }

    public static final void A01(C6209N6n c6209N6n, Function1 function1) {
        if (c6209N6n.A03.size() <= 1) {
            c6209N6n.A03(C6563NMl.A03(c6209N6n, 143));
        } else {
            c6209N6n.A03(C6568NMq.A01(function1, c6209N6n, 1));
            18l.A1V(false, c6209N6n.A06);
        }
    }

    public final void A02() {
        View decorView;
        Window windowDYt = this.A00.DYt();
        if (windowDYt == null || (decorView = windowDYt.getDecorView()) == null) {
            return;
        }
        Context context = decorView.getContext();
        InputMethodManager inputMethodManager = (InputMethodManager) (context != null ? context.getSystemService("input_method") : null);
        if (inputMethodManager != null) {
            Fv7.A19(decorView, inputMethodManager);
        }
    }

    public final void A03(Function0 function0) {
        if (!this.A08 || !this.A07) {
            function0.invoke();
        } else {
            A02();
            this.A04 = C6568NMq.A01(function0, this, 0);
        }
    }

    @Override // X.InterfaceC6716NSk
    public void ErJ() {
        A03(C6563NMl.A03(this, 143));
    }
}
