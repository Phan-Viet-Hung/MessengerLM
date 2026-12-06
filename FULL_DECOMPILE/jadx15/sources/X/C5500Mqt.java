package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5500Mqt implements ViewModelProvider.Factory {
    public InterfaceC6707NSb A00;
    public C4843Mca A01;
    public String A02;

    public ViewModel create(Class cls) {
        Object value;
        C4400MOb c4400MOb;
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        C4843Mca c4843Mca = this.A01;
        String str = this.A02;
        csz.A0n(interfaceC6707NSb);
        csz.A0o(c4843Mca);
        LD8 ld8 = new LD8();
        ld8.A00 = interfaceC6707NSb;
        ld8.A01 = c4843Mca;
        ld8.A02 = str;
        C4400MOb c4400MOb2 = new C4400MOb();
        c4400MOb2.A00 = c4843Mca;
        c4400MOb2.A01 = null;
        c4400MOb2.A02 = true;
        3Bf r5 = Dhh.A0y(c4400MOb2);
        ld8.A03 = r5;
        ld8.A04 = r5;
        String str2 = ld8.A01.A0B;
        if (str2 != null) {
            NHX.A00(ld8, str2, ViewModelKt.getViewModelScope(ld8), 30);
        } else {
            do {
                value = r5.getValue();
                C4400MOb c4400MOb3 = (C4400MOb) value;
                C4843Mca c4843Mca2 = c4400MOb3.A00;
                C4849Mcg c4849Mcg = c4400MOb3.A01;
                csz.A0q(c4843Mca2, 0);
                c4400MOb = new C4400MOb();
                c4400MOb.A00 = c4843Mca2;
                c4400MOb.A01 = c4849Mcg;
                c4400MOb.A02 = false;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } while (!r5.AYl(value, c4400MOb));
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ld8;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
