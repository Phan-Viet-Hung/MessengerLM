package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1754LDj extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public NTZ A02;
    public ImagineCanvasParams A03;
    public InterfaceC6751NTv A04;
    public C6232N7k A05;
    public Function1 A06;
    public fum A07;
    public boolean A08;

    /* JADX WARN: Code duplicated, block: B:15:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:19:0x0141 A[PHI: r9
      0x0141: PHI (r9v3 boolean) = (r9v2 boolean), (r9v5 boolean), (r9v5 boolean) binds: [B:3:0x0076, B:5:0x0088, B:7:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x015e  */
    public ViewModel create(Class cls) {
        boolean z;
        boolean z2;
        boolean z3;
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        ImagineCanvasParams imagineCanvasParams = this.A03;
        NTZ ntz = this.A02;
        C6232N7k c6232N7k = this.A05;
        fum fumVar = this.A07;
        Function1 function1 = this.A06;
        InterfaceC6751NTv interfaceC6751NTv = this.A04;
        boolean z4 = this.A08;
        csz.A0q(application, 0);
        Fv8.A1R(interfaceC6707NSb, imagineCanvasParams, c6232N7k, ntz, fumVar);
        csz.A0j(function1);
        csz.A0k(interfaceC6751NTv);
        InspirationViewModel inspirationViewModel = new InspirationViewModel(application);
        inspirationViewModel.A01 = application;
        inspirationViewModel.A02 = interfaceC6707NSb;
        inspirationViewModel.A05 = imagineCanvasParams;
        inspirationViewModel.A09 = c6232N7k;
        inspirationViewModel.A03 = ntz;
        inspirationViewModel.A0C = fumVar;
        inspirationViewModel.A0B = function1;
        inspirationViewModel.A08 = interfaceC6751NTv;
        5zU viewModelScope = ViewModelKt.getViewModelScope(inspirationViewModel);
        ImagineCanvasNetworkService imagineCanvasNetworkService = new ImagineCanvasNetworkService(application, interfaceC6707NSb, imagineCanvasParams.A06, imagineCanvasParams.A0M, imagineCanvasParams.A0N, imagineCanvasParams.A0T, imagineCanvasParams.A0h);
        ImageAspectRatio imageAspectRatio = ImageAspectRatio.SQUARE;
        EnumC4081MBb enumC4081MBb = EnumC4081MBb.UNKNOWN;
        inspirationViewModel.A04 = new ImagineCanvasDataRepository(interfaceC6707NSb, imageAspectRatio, imagineCanvasNetworkService, enumC4081MBb, null, null, null, null, viewModelScope);
        MB3 mb3A02 = C5291Mlk.A00.A02(interfaceC6707NSb, z4);
        inspirationViewModel.A07 = mb3A02;
        boolean z5 = false;
        boolean z6 = true;
        if (mb3A02 != MB3.CANONICAL_CHAT) {
            z6 = false;
            if (18k.A1Y(AbstractC1600L6t.A0V(inspirationViewModel.A02), 72342947370120075L)) {
                int iA09 = 18k.A09(18l.A0M(inspirationViewModel.A02), 72624422347606137L);
                C5085Mgj c5085Mgj = C5085Mgj.A00;
                if (c5085Mgj.A01(inspirationViewModel.A01, iA09)) {
                    csz.A0n(inspirationViewModel.A02);
                    z = true;
                    c5085Mgj.A00(application);
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        M5C m5c = M5C.A00;
        String string = inspirationViewModel.A05.A0F;
        if (string == null) {
            string = application.getString(2132029418);
        }
        if (!z6) {
            z2 = z;
        }
        C5134MhY c5134MhY = new C5134MhY();
        c5134MhY.A04 = false;
        c5134MhY.A00 = m5c;
        c5134MhY.A02 = false;
        c5134MhY.A01 = string;
        c5134MhY.A03 = z2;
        3Bf r0 = Dhh.A0y(c5134MhY);
        inspirationViewModel.A0F = r0;
        inspirationViewModel.A0H = Dhg.A10((5Jf) null, r0);
        3Bf r1 = 3Bd.A00(M5H.A00);
        inspirationViewModel.A0E = r1;
        inspirationViewModel.A0G = Dhg.A10((5Jf) null, r1);
        C5340Mmk c5340Mmk = C5340Mmk.A00;
        inspirationViewModel.A0N = C5340Mmk.A07(interfaceC6707NSb);
        inspirationViewModel.A06 = enumC4081MBb;
        C3916M4g c3916M4g = C3916M4g.A00;
        inspirationViewModel.A0I = 18k.A1Y(1B2.A09(), 36318887701461066L);
        inspirationViewModel.A00 = 18k.A09(1B2.A09(), 36600362678228283L);
        inspirationViewModel.A0K = 18k.A1Y(1B2.A09(), 36318887701723213L);
        String[] stringArray = application.getResources().getStringArray(2130903092);
        csz.A0a(stringArray);
        inspirationViewModel.A0Q = stringArray;
        int length = stringArray.length;
        ArrayList arrayListA10 = 001.A10(length);
        for (int i = 0; i < length; i++) {
            AbstractC1604L6x.A1Y(arrayListA10, stringArray, i);
        }
        inspirationViewModel.A0A = arrayListA10;
        if (inspirationViewModel.A05.A0a) {
            z3 = 18k.A1Y(18k.A0Z(inspirationViewModel.A02), 36318887702050898L);
        }
        inspirationViewModel.A0P = z3;
        boolean zA0B = c5340Mmk.A0B(inspirationViewModel.A02);
        inspirationViewModel.A0M = zA0B;
        if ((z3 || zA0B) && 18k.A1Y(18l.A0N(inspirationViewModel.A02, 0), 36318887701854287L)) {
            z5 = true;
        }
        inspirationViewModel.A0J = z5;
        boolean zA1Y = 18k.A1Y(18k.A0Z(inspirationViewModel.A02), 36318887702116435L);
        if (!z5) {
            zA1Y = true;
        }
        inspirationViewModel.A0O = zA1Y;
        1Eg r2 = new 1Eg((5Jf) null);
        3CK r3 = 1GE.A00;
        inspirationViewModel.A0D = Dhh.A10(r2, 1vc.A00);
        1Eu r4 = NIE.A03(inspirationViewModel, ViewModelKt.getViewModelScope(inspirationViewModel), 29);
        NIE.A06(inspirationViewModel, null, r4, ViewModelKt.getViewModelScope(inspirationViewModel), 30);
        if (inspirationViewModel.A0N) {
            1G9.A06(r4, new NIA(inspirationViewModel, null, 41), ViewModelKt.getViewModelScope(inspirationViewModel));
        }
        inspirationViewModel.A04.A06(InspirationViewModel.A00(inspirationViewModel));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return inspirationViewModel;
    }
}
