package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MzT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6019MzT implements Vlk, ViJ {
    public static final AtomicInteger A0B = new AtomicInteger();
    public Context A00;
    public FrameLayout A01;
    public 0YG A02;
    public FrameLayout A03;
    public AbstractC1735LCe A04;
    public final int A05;
    public final U63 A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final Function0 A0A;

    public C6019MzT(Context context, Bundle bundle, 0YG r7, Function0 function0) {
        csz.A0n(context);
        csz.A0g(function0);
        this.A00 = context;
        this.A02 = r7;
        this.A0A = function0;
        this.A01 = new FrameLayout(context);
        String strValueOf = String.valueOf(A0B.incrementAndGet());
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = View.generateViewId();
        this.A09 = 0SF.A0b("contentFragmentTag", strValueOf);
        this.A04 = (AbstractC1735LCe) function0.invoke();
        bundle.putString("screen_id", strValueOf);
        this.A04.setArguments(bundle);
        Vla.A00.A05(L9G.ANALYTICS_TAG, this.A04.A0G());
        this.A08 = strValueOf;
        this.A07 = this.A04.A0G();
        this.A06 = U63.A03;
    }

    public boolean AAk() {
        return true;
    }

    public void Ah0() {
        0YG r2 = this.A02;
        if (!r2.A0B && !r2.A1W()) {
            08j r1 = new 08j(r2);
            r1.A0K(this.A04);
            r1.A08();
        }
        FrameLayout frameLayout = this.A03;
        if (frameLayout == null) {
            throw 001.A0P();
        }
        frameLayout.removeAllViews();
    }

    public String AzP() {
        return this.A07;
    }

    public String B9a() {
        return this.A08;
    }

    public View BMf(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(this.A05);
        this.A03 = frameLayout;
        0YG r1 = this.A02;
        if (!r1.A0B && !r1.A1W()) {
            String str = this.A09;
            if (r1.A0a(str) != null) {
                08j r2 = new 08j(this.A02);
                r2.A0K(this.A04);
                r2.A08();
            }
            08j r3 = new 08j(this.A02);
            r3.A0G(frameLayout, this.A04, str);
            r3.A08();
        }
        return frameLayout;
    }

    public /* bridge */ /* synthetic */ View Brn() {
        return this.A01;
    }

    public U63 Cd4() {
        return this.A06;
    }

    public View DTV(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(this.A05);
        this.A03 = frameLayout;
        return frameLayout;
    }

    public boolean EPL() {
        return this.A04.A0I();
    }

    public void EST() {
        FrameLayout frameLayout = this.A03;
        if (frameLayout == null) {
            throw 001.A0P();
        }
        frameLayout.removeAllViews();
    }

    public /* bridge */ void Ebi() {
    }

    public /* bridge */ void Ecq(boolean z) {
    }

    public void FGI(C1647L8o c1647L8o) {
    }

    public boolean FRF(Context context, int i) {
        List listA02;
        Object next;
        Activity activityA00 = Ssn.A00(context);
        if (!(activityA00 instanceof FragmentActivity) || (listA02 = Ssn.A02(activityA00)) == null) {
            return false;
        }
        Iterator it = listA02.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Vjg vjg = (Fragment) next;
            if ((vjg instanceof Vjg) && vjg.BtJ() == i) {
                break;
            }
        }
        Fragment fragment = (Fragment) next;
        if (fragment == null) {
            return false;
        }
        this.A00 = context;
        this.A02 = 18l.A0E(fragment);
        AbstractC1735LCe abstractC1735LCe = this.A04;
        Bundle bundleA06 = 001.A06();
        abstractC1735LCe.A0H(bundleA06);
        Fragment fragmentA0a = this.A02.A0a(this.A09);
        if (fragmentA0a != null) {
            0YG r1 = this.A02;
            if (r1.A0B || r1.A1W()) {
                return false;
            }
            08j r0 = new 08j(r1);
            r0.A0K(fragmentA0a);
            r0.A08();
        }
        AbstractC1735LCe abstractC1735LCe2 = (AbstractC1735LCe) this.A0A.invoke();
        this.A04 = abstractC1735LCe2;
        abstractC1735LCe2.setArguments(bundleA06);
        this.A01 = new FrameLayout(context);
        return true;
    }

    public void FRP() {
    }

    public void G32(int i) {
        AbstractC1735LCe abstractC1735LCe = this.A04;
        NR8 nr8A0E = abstractC1735LCe.A0E();
        NR8 nr8 = (NR8) T3R.A01(i);
        if (nr8 == null || nr8.equals(nr8A0E)) {
            return;
        }
        abstractC1735LCe.A01 = nr8;
    }

    public void destroy() {
    }

    public Context getContext() {
        return this.A00;
    }

    public void stop() {
    }
}
