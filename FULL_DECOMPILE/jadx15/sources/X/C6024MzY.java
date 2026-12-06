package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MzY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6024MzY implements InterfaceC7004NbZ, InterfaceC6706NSa, NT3, NTB, NSZ {
    public Context A00;
    public Fragment A01;
    public Vud A02;
    public NR8 A03;
    public InterfaceC6707NSb A04;
    public boolean A05;

    public final void A00(C4412MOn c4412MOn) {
        NR7 nr7 = c4412MOn.A00;
        Function0 function0 = c4412MOn.A03;
        Integer num = c4412MOn.A02;
        C6019MzT c6019MzT = new C6019MzT(this.A00, AbstractC1735LCe.A0A(nr7, this.A03, this.A04), 18l.A0E(B1j()), function0);
        this.A02.FI0(c6019MzT, new Syn(AbstractC1648L8p.A01(null, c6019MzT, num), new Syl((T1k) null)));
    }

    public final void A01(Function1 function1) {
        MX6 mx6;
        if (function1 != null) {
            mx6 = new MX6();
            mx6.A00 = null;
            function1.invoke(mx6);
        } else {
            mx6 = null;
        }
        this.A02.FLZ(new U5O(mx6 != null ? mx6.A00 : null));
    }

    @Override // X.NTB
    public void AAK(NTR ntr) {
        csz.A0n(ntr);
        this.A02.AAK(ntr);
    }

    @Override // X.InterfaceC7004NbZ
    public void AQT(Fragment fragment) {
        this.A01 = fragment;
    }

    @Override // X.InterfaceC7004NbZ
    public void AXj(final Function0 function0) {
        if (this.A01 == null) {
            1Kr.A02(Fv2.A00(13), "Fragment is null when trying to close bottom sheet");
        } else {
            this.A02.AiA(new U5N((T1k) null), function0 != null ? new Runnable() { // from class: X.N9J
                public static final String __redex_internal_original_name = "FoaGenericContainerKt$sam$java_lang_Runnable$0";

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    function0.invoke();
                }
            } : null);
        }
    }

    @Override // X.InterfaceC7004NbZ
    public void Ah4() {
        this.A01 = null;
    }

    @Override // X.InterfaceC7004NbZ
    public Fragment B1j() {
        Fragment fragment = this.A01;
        if (fragment != null) {
            return fragment;
        }
        throw 001.A0Q("Not attached to a fragment!");
    }

    @Override // X.InterfaceC7004NbZ
    public ViewModelStoreOwner DTT() {
        Fragment fragment = this.A01;
        if (fragment != null) {
            return fragment;
        }
        throw 001.A0Q("Not attached to a fragment!");
    }

    @Override // X.InterfaceC7004NbZ
    public Window DYt() {
        return this.A02.DYt();
    }

    @Override // X.InterfaceC6706NSa
    public boolean DwR() {
        return this.A05;
    }

    @Override // X.NT3
    public void Ekl() {
        this.A02.FjQ(false);
    }

    @Override // X.NT3
    public void Eko() {
        this.A02.FjQ(true);
    }

    @Override // X.InterfaceC7004NbZ
    public void FLY() {
        A01(null);
    }

    @Override // X.InterfaceC7004NbZ
    public void FOa(NR7 nr7, Function0 function0) {
        C6019MzT c6019MzTA00 = L7G.A00(this, nr7, function0);
        this.A02.FOZ(c6019MzTA00, new Syn(new SyG(new T0H((ViG) null, c6019MzTA00), (C4723Mab) null, (Urq) null, (L9X) null, (C4724Mac) null, (C4725Mad) null, (UlC) null, (Sym) null), new Syl((T1k) null)));
    }

    @Override // X.NTB
    public void FVu(NTR ntr) {
        csz.A0n(ntr);
        this.A02.FVu(ntr);
    }

    @Override // X.NSZ
    public void Fga(Drawable drawable) {
        Thread thread = Looper.getMainLooper().getThread();
        Thread threadCurrentThread = Thread.currentThread();
        if (thread != threadCurrentThread) {
            throw 18m.A0X("This function operates on Views and must run on the main thread, but it is running on ", threadCurrentThread.getName());
        }
        this.A02.Fga(drawable);
    }

    @Override // X.InterfaceC7004NbZ
    public View getView() {
        Fragment fragment = this.A01;
        if (fragment != null) {
            return fragment.mView;
        }
        return null;
    }
}
