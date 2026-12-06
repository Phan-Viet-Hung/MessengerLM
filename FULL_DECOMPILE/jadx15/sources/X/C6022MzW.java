package X;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStoreOwner;
import com.meta.foa.hostapp.bottomsheet.FoaNativeMigBottomSheetFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MzW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6022MzW implements InterfaceC7004NbZ {
    public Context A00;
    public FoaNativeMigBottomSheetFragment A01;
    public InterfaceC6707NSb A02;

    @Override // X.InterfaceC7004NbZ
    public void AQT(Fragment fragment) {
        if (fragment instanceof FoaNativeMigBottomSheetFragment) {
            this.A01 = (FoaNativeMigBottomSheetFragment) fragment;
        }
    }

    @Override // X.InterfaceC7004NbZ
    public void AXj(Function0 function0) {
        FoaNativeMigBottomSheetFragment foaNativeMigBottomSheetFragment = this.A01;
        if (foaNativeMigBottomSheetFragment == null) {
            throw 001.A0Q("Must be attached to a fragment to dismiss!");
        }
        foaNativeMigBottomSheetFragment.A1O();
    }

    @Override // X.InterfaceC7004NbZ
    public void Ah4() {
        this.A01 = null;
    }

    @Override // X.InterfaceC7004NbZ
    public Fragment B1j() {
        FoaNativeMigBottomSheetFragment foaNativeMigBottomSheetFragment = this.A01;
        if (foaNativeMigBottomSheetFragment != null) {
            return foaNativeMigBottomSheetFragment;
        }
        throw 001.A0P();
    }

    @Override // X.InterfaceC7004NbZ
    public ViewModelStoreOwner DTT() {
        FoaNativeMigBottomSheetFragment foaNativeMigBottomSheetFragment = this.A01;
        if (foaNativeMigBottomSheetFragment != null) {
            return foaNativeMigBottomSheetFragment;
        }
        throw 001.A0P();
    }

    @Override // X.InterfaceC7004NbZ
    public Window DYt() {
        FoaNativeMigBottomSheetFragment foaNativeMigBottomSheetFragment = this.A01;
        if (foaNativeMigBottomSheetFragment != null) {
            return foaNativeMigBottomSheetFragment.requireActivity().getWindow();
        }
        throw 001.A0P();
    }

    @Override // X.InterfaceC6706NSa
    public boolean DwR() {
        return false;
    }

    @Override // X.InterfaceC7004NbZ
    public void FLY() {
    }

    @Override // X.InterfaceC7004NbZ
    public void FOa(NR7 nr7, Function0 function0) {
        csz.A0n(nr7);
        csz.A0o(function0);
        FoaNativeMigBottomSheetFragment foaNativeMigBottomSheetFragment = this.A01;
        if (foaNativeMigBottomSheetFragment == null) {
            throw 001.A0Q("Must be attached to a fragment to push!");
        }
        AbstractC1735LCe abstractC1735LCe = (AbstractC1735LCe) function0.invoke();
        abstractC1735LCe.setArguments(AbstractC1735LCe.A0A(nr7, this, this.A02));
        String strA0G = abstractC1735LCe.A0G();
        csz.A0n(strA0G);
        08j r4 = HqC.A0E(foaNativeMigBottomSheetFragment);
        r4.A0F(2132279389, 2132279388, 2132279387, 2132279390);
        r4.A0O(abstractC1735LCe, 2131429306);
        r4.A0X(strA0G);
        r4.A06();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC7004NbZ
    public View getView() throws 0S4 {
        FoaNativeMigBottomSheetFragment foaNativeMigBottomSheetFragment = this.A01;
        if (foaNativeMigBottomSheetFragment == null) {
            throw 001.A0P();
        }
        View view = foaNativeMigBottomSheetFragment.A00;
        if (view != null) {
            return view;
        }
        csz.A0x("rootView");
        throw 0S4.createAndThrow();
    }
}
