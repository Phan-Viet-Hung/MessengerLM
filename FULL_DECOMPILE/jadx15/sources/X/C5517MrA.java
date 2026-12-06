package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import com.meta.metaai.writewithai.service.WriteWithAINetworkService;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MrA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5517MrA implements ViewModelProvider.Factory {
    public final Application A00;
    public final InterfaceC6707NSb A01;
    public final C4846Mcd A02;

    public C5517MrA(Application application, InterfaceC6707NSb interfaceC6707NSb, C4846Mcd c4846Mcd) {
        this.A00 = application;
        this.A01 = interfaceC6707NSb;
        this.A02 = c4846Mcd;
    }

    public ViewModel create(Class cls) {
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        C4846Mcd c4846Mcd = this.A02;
        C5324MmT c5324MmT = new C5324MmT(c4846Mcd);
        5tF r2 = AbstractC1601L6u.A0N(interfaceC6707NSb);
        Yp5 yp5 = (Yp5) 1DJ.A06(interfaceC6707NSb, 65536);
        csz.A0a(yp5);
        WriteWithAINetworkService writeWithAINetworkService = new WriteWithAINetworkService();
        writeWithAINetworkService.A00 = application;
        writeWithAINetworkService.A03 = interfaceC6707NSb;
        writeWithAINetworkService.A02 = r2;
        writeWithAINetworkService.A01 = yp5;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        WriteSuggestionsRepository writeSuggestionsRepository = new WriteSuggestionsRepository();
        writeSuggestionsRepository.A00 = application;
        writeSuggestionsRepository.A02 = interfaceC6707NSb;
        writeSuggestionsRepository.A03 = c5324MmT;
        writeSuggestionsRepository.A04 = writeWithAINetworkService;
        writeSuggestionsRepository.A01 = new 0iv(TimeUnit.MINUTES, 100, 30L);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5231MkA c5231MkA = new C5231MkA(interfaceC6707NSb, c4846Mcd);
        WriteWithAICreationViewModel writeWithAICreationViewModel = new WriteWithAICreationViewModel();
        writeWithAICreationViewModel.A00 = application;
        writeWithAICreationViewModel.A01 = interfaceC6707NSb;
        writeWithAICreationViewModel.A06 = c4846Mcd;
        writeWithAICreationViewModel.A03 = c5324MmT;
        writeWithAICreationViewModel.A04 = writeSuggestionsRepository;
        writeWithAICreationViewModel.A02 = c5231MkA;
        C4437MPm c4437MPm = c4846Mcd.A02;
        String str = c4437MPm.A02;
        InterfaceC6719NSn interfaceC6719NSnA01 = AbstractC4963MeX.A01(c4437MPm);
        int i = c4846Mcd.A00;
        boolean z = c4846Mcd.A0J;
        ArrayList arrayListA10 = 001.A10(i);
        int iA05 = 0;
        while (iA05 < i) {
            C6224N7c c6224N7c = new C6224N7c();
            c6224N7c.A00 = iA05;
            iA05 = 7Bs.A05(c6224N7c, arrayListA10, iA05);
        }
        MAE mae = new MAE(null, null, null, arrayListA10, z);
        C4788Mbf c4788Mbf = c4846Mcd.A04;
        C5133MhX c5133MhX = new C5133MhX(QJa.A00, c4788Mbf.A02, true, true);
        C5113MhD c5113MhD = new C5113MhD(c4788Mbf.A01, true);
        C5114MhE c5114MhE = new C5114MhE(null, true);
        C5163Mi2 c5163Mi2 = new C5163Mi2();
        c5163Mi2.A04 = interfaceC6719NSnA01;
        c5163Mi2.A06 = str;
        c5163Mi2.A07 = null;
        c5163Mi2.A05 = null;
        c5163Mi2.A01 = mae;
        c5163Mi2.A02 = c5133MhX;
        c5163Mi2.A00 = c5113MhD;
        c5163Mi2.A08 = true;
        c5163Mi2.A03 = c5114MhE;
        c5163Mi2.A09 = false;
        3Bf r0 = Dhh.A0y(c5163Mi2);
        writeWithAICreationViewModel.A0A = r0;
        writeWithAICreationViewModel.A0D = r0;
        writeWithAICreationViewModel.A0E = c4846Mcd.A0D;
        writeWithAICreationViewModel.A0F = c4846Mcd.A0E;
        writeWithAICreationViewModel.A0I = 001.A1W(c4846Mcd.A05, 0Rv.A0u);
        3Bf r1 = 3Bd.A00(writeWithAICreationViewModel.A08());
        writeWithAICreationViewModel.A09 = r1;
        writeWithAICreationViewModel.A0C = r1;
        3Bf r3 = 3Bd.A00(C6228N7g.A00);
        writeWithAICreationViewModel.A08 = r3;
        writeWithAICreationViewModel.A0B = r3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return writeWithAICreationViewModel;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
