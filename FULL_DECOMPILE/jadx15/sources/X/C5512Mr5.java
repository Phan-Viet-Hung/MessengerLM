package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import java.lang.ref.WeakReference;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mr5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5512Mr5 implements ViewModelProvider.Factory {
    public Application A00;
    public 7HZ A01;
    public InterfaceC6707NSb A02;
    public MCO A03;
    public WeakReference A04;
    public Fuk A05;
    public Fuk A06;
    public boolean A07;

    public ViewModel create(Class cls) {
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A02;
        Fuk fuk = this.A05;
        Fuk fuk2 = this.A06;
        WeakReference weakReference = this.A04;
        7HZ r2 = this.A01;
        boolean z = this.A07;
        MCO mco = this.A03;
        18n.A1B(application, interfaceC6707NSb, fuk, fuk2);
        csz.A0h(weakReference);
        csz.A0l(mco);
        LDM ldm = new LDM();
        ldm.A00 = application;
        ldm.A02 = interfaceC6707NSb;
        ldm.A08 = fuk;
        ldm.A0A = fuk2;
        ldm.A06 = weakReference;
        ldm.A01 = r2;
        ldm.A0B = z;
        3Bf r0 = Dhg.A11(mco);
        ldm.A07 = r0;
        ldm.A09 = r0;
        ldm.A03 = AbstractC4531MTi.A00(interfaceC6707NSb, null);
        5zU viewModelScope = ViewModelKt.getViewModelScope(ldm);
        NHT nht = new NHT(ldm, null, 5);
        1Eu r3 = 1Eu.A00;
        1G9.A06(r3, nht, viewModelScope);
        1G9.A06(r3, new NHT(ldm, null, 6), ViewModelKt.getViewModelScope(ldm));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ldm;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
