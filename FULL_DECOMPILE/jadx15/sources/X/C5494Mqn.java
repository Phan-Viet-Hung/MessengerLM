package X;

import android.app.Application;
import android.media.MediaPlayer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import java.util.concurrent.atomic.AtomicReference;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5494Mqn implements ViewModelProvider.Factory {
    public Application A00;
    public InterfaceC6707NSb A01;

    public ViewModel create(Class cls) {
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        MediaPlayer mediaPlayer = new MediaPlayer();
        boolean zA1Q = 18m.A1Q(application, interfaceC6707NSb);
        LDN ldn = new LDN();
        ldn.A00 = application;
        ldn.A03 = interfaceC6707NSb;
        ldn.A01 = mediaPlayer;
        ldn.A06 = "IMPLEMENTATION";
        5zU viewModelScope = ViewModelKt.getViewModelScope(ldn);
        AtomicReference atomicReference = AbstractC4997Mf6.A00;
        39g r4 = (Scg) atomicReference.get();
        if (r4 == null) {
            MMj mMj = (MMj) 1DJ.A06(interfaceC6707NSb, 131300);
            mMj.A01(application, viewModelScope);
            r4 = 1wn.A03(new NIL(22, (5Bx) null), mMj.A08, mMj.A09);
            atomicReference.set(r4);
        }
        5zU viewModelScope2 = ViewModelKt.getViewModelScope(ldn);
        5FY r2 = 1wI.A00;
        C4766MbJ c4766MbJ = new C4766MbJ();
        c4766MbJ.A00 = null;
        c4766MbJ.A01 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ldn.A0C = 1wL.A02(c4766MbJ, viewModelScope2, r4, r2);
        3Bf r0 = Dhh.A0z(zA1Q);
        ldn.A08 = r0;
        ldn.A0A = r0;
        3Bf r1 = Dhg.A11(EnumC4089MBj.STARTED);
        ldn.A09 = r1;
        ldn.A0B = r1;
        ldn.A02 = 001.A07();
        ldn.A05 = new RunnableC6278N9f(ldn);
        ldn.A07 = 4HW.A1B(false);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ldn;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
