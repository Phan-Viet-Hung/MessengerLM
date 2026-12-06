package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MzZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6025MzZ implements InterfaceC7004NbZ, NT3, NTB, NSZ {
    public C6024MzY A00;

    @Override // X.NTB
    public void AAK(NTR ntr) {
        this.A00.AAK(ntr);
    }

    @Override // X.InterfaceC7004NbZ
    public void AQT(Fragment fragment) {
        this.A00.A01 = fragment;
    }

    @Override // X.InterfaceC7004NbZ
    public void AXj(Function0 function0) {
        this.A00.AXj(null);
    }

    @Override // X.InterfaceC7004NbZ
    public void Ah4() {
        this.A00.A01 = null;
    }

    @Override // X.InterfaceC7004NbZ
    public Fragment B1j() {
        return this.A00.B1j();
    }

    @Override // X.InterfaceC7004NbZ
    public ViewModelStoreOwner DTT() {
        return this.A00.DTT();
    }

    @Override // X.InterfaceC7004NbZ
    public Window DYt() {
        return this.A00.A02.DYt();
    }

    @Override // X.InterfaceC6706NSa
    public boolean DwR() {
        return this.A00.A05;
    }

    @Override // X.NT3
    public void Ekl() {
        this.A00.Ekl();
    }

    @Override // X.NT3
    public void Eko() {
        this.A00.Eko();
    }

    @Override // X.InterfaceC7004NbZ
    public void FLY() {
        this.A00.A01(null);
    }

    @Override // X.InterfaceC7004NbZ
    public void FOa(NR7 nr7, Function0 function0) {
        this.A00.FOa(nr7, function0);
    }

    @Override // X.NTB
    public void FVu(NTR ntr) {
        this.A00.FVu(ntr);
    }

    @Override // X.NSZ
    public void Fga(Drawable drawable) {
        this.A00.Fga(drawable);
    }

    @Override // X.InterfaceC7004NbZ
    public View getView() {
        return this.A00.getView();
    }
}
