package X;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStoreOwner;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MzX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6023MzX implements InterfaceC7004NbZ {
    public static final AtomicInteger A04 = new AtomicInteger(0);
    public LFT A00;
    public InterfaceC6707NSb A01;
    public AtomicInteger A02;
    public boolean A03;

    @Override // X.InterfaceC7004NbZ
    public void AQT(Fragment fragment) {
        if (!(fragment instanceof LFT)) {
            throw 001.A0O("Fragment must be of type FoaNativeFullScreenFragment");
        }
        this.A00 = (LFT) fragment;
    }

    @Override // X.InterfaceC7004NbZ
    public void AXj(Function0 function0) {
        LFT lft = this.A00;
        if (lft == null) {
            throw 001.A0Q("Must be attached to a fragment to close!");
        }
        lft.requireActivity().finish();
    }

    @Override // X.InterfaceC7004NbZ
    public void Ah4() {
        this.A00 = null;
    }

    @Override // X.InterfaceC7004NbZ
    public Fragment B1j() {
        LFT lft = this.A00;
        if (lft != null) {
            return lft;
        }
        throw 001.A0Q("No fragment attached!");
    }

    @Override // X.InterfaceC7004NbZ
    public ViewModelStoreOwner DTT() {
        LFT lft = this.A00;
        if (lft != null) {
            return lft;
        }
        throw 001.A0Q("Must be attached to a fragment!");
    }

    @Override // X.InterfaceC7004NbZ
    public Window DYt() {
        FragmentActivity activity;
        LFT lft = this.A00;
        if (lft == null || (activity = lft.getActivity()) == null) {
            return null;
        }
        return activity.getWindow();
    }

    @Override // X.InterfaceC6706NSa
    public boolean DwR() {
        return this.A03;
    }

    @Override // X.InterfaceC7004NbZ
    public void FLY() {
        LFT lft = this.A00;
        if (lft == null) {
            throw 001.A0Q("Must be attached to a fragment to pop!");
        }
        if (lft.getChildFragmentManager().A0T() > 1) {
            lft.getChildFragmentManager().A0v();
        } else {
            AXj(null);
        }
    }

    @Override // X.InterfaceC7004NbZ
    public void FOa(NR7 nr7, Function0 function0) {
        csz.A0n(nr7);
        csz.A0o(function0);
        LFT lft = this.A00;
        if (lft == null) {
            throw 001.A0Q("Must be attached to a fragment to push!");
        }
        AbstractC1735LCe abstractC1735LCe = (AbstractC1735LCe) function0.invoke();
        Bundle bundleA0A = AbstractC1735LCe.A0A(nr7, this, this.A01);
        bundleA0A.putString("screen_id", 0SF.A0A(A04.incrementAndGet(), this.A02.incrementAndGet(), "host_app_container_", "_"));
        abstractC1735LCe.setArguments(bundleA0A);
        String strA0G = abstractC1735LCe.A0G();
        csz.A0n(strA0G);
        08j r1 = HqC.A0E(lft);
        r1.A0O(abstractC1735LCe, 2131429307);
        r1.A0X(strA0G);
        r1.A06();
    }

    @Override // X.InterfaceC7004NbZ
    public View getView() {
        LFT lft = this.A00;
        if (lft != null) {
            return ((Fragment) lft).mView;
        }
        return null;
    }
}
