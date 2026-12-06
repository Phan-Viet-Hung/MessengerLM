package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1753LDh extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public NTZ A02;
    public ImagineCanvasParams A03;
    public Function1 A04;
    public fum A05;
    public boolean A06;

    /* JADX WARN: Code duplicated, block: B:15:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:19:0x012a A[PHI: r15
      0x012a: PHI (r15v1 boolean) = (r15v0 boolean), (r15v3 boolean), (r15v3 boolean) binds: [B:3:0x0046, B:5:0x0058, B:7:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0147  */
    /* JADX WARN: Code duplicated, block: B:30:0x0168  */
    /* JADX WARN: Code duplicated, block: B:50:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:52:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:55:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:63:0x021c  */
    /* JADX WARN: Code duplicated, block: B:66:? A[LOOP:1: B:60:0x0215->B:66:?, LOOP_END, SYNTHETIC] */
    public ViewModel create(Class cls) throws Exception {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        1Eu r3;
        ImagineCanvasDataRepository imagineCanvasDataRepository;
        NRW nrw;
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        ImagineCanvasParams imagineCanvasParams = this.A03;
        NTZ ntz = this.A02;
        fum fumVar = this.A05;
        Function1 function1 = this.A04;
        boolean z5 = this.A06;
        3CK r0 = 1GE.A00;
        csz.A0q(application, 0);
        7Bs.A17(1, interfaceC6707NSb, imagineCanvasParams, ntz);
        csz.A0h(fumVar);
        csz.A0i(function1);
        CanvasIcebreakersViewModel canvasIcebreakersViewModel = new CanvasIcebreakersViewModel(application);
        canvasIcebreakersViewModel.A00 = application;
        canvasIcebreakersViewModel.A01 = interfaceC6707NSb;
        canvasIcebreakersViewModel.A04 = imagineCanvasParams;
        canvasIcebreakersViewModel.A02 = ntz;
        canvasIcebreakersViewModel.A0A = fumVar;
        canvasIcebreakersViewModel.A09 = function1;
        canvasIcebreakersViewModel.A0B = r0;
        canvasIcebreakersViewModel.A0D = new 3CN((5Jf) null);
        MB3 mb3A02 = C5291Mlk.A00.A02(interfaceC6707NSb, z5);
        canvasIcebreakersViewModel.A06 = mb3A02;
        boolean z6 = true;
        if (mb3A02 != MB3.CANONICAL_CHAT) {
            z6 = false;
            if (18k.A1Y(AbstractC1600L6t.A0V(canvasIcebreakersViewModel.A01), 72342947370120075L)) {
                int iA09 = 18k.A09(18l.A0M(canvasIcebreakersViewModel.A01), 72624422347606137L);
                C5085Mgj c5085Mgj = C5085Mgj.A00;
                if (c5085Mgj.A01(canvasIcebreakersViewModel.A00, iA09)) {
                    csz.A0n(canvasIcebreakersViewModel.A01);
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
        C5340Mmk c5340Mmk = C5340Mmk.A00;
        C3916M4g c3916M4g = C3916M4g.A00;
        ImageAspectRatio imageAspectRatio = imagineCanvasParams.A03;
        5zU viewModelScope = ViewModelKt.getViewModelScope(canvasIcebreakersViewModel);
        ImagineCanvasNetworkService imagineCanvasNetworkService = new ImagineCanvasNetworkService(application, interfaceC6707NSb, imagineCanvasParams.A06, imagineCanvasParams.A0M, imagineCanvasParams.A0N, imagineCanvasParams.A0T, imagineCanvasParams.A0h);
        EnumC4081MBb enumC4081MBb = EnumC4081MBb.UNKNOWN;
        canvasIcebreakersViewModel.A03 = new ImagineCanvasDataRepository(interfaceC6707NSb, imageAspectRatio, imagineCanvasNetworkService, enumC4081MBb, null, null, null, null, viewModelScope);
        N4O n4o = N4O.A00;
        String string = canvasIcebreakersViewModel.A04.A0F;
        if (string == null) {
            string = application.getString(2132029418);
        }
        if (!z6) {
            z2 = z;
        }
        C4809Mc1 c4809Mc1A00 = C4809Mc1.A00(imageAspectRatio, n4o, string, "", true);
        c4809Mc1A00.A05 = z2;
        3Bf r1 = Dhh.A0y(c4809Mc1A00);
        canvasIcebreakersViewModel.A0G = r1;
        canvasIcebreakersViewModel.A0J = Dhg.A10((5Jf) null, r1);
        3Bf r2 = 3Bd.A00(M51.A00);
        canvasIcebreakersViewModel.A0E = r2;
        canvasIcebreakersViewModel.A0H = Dhg.A10((5Jf) null, r2);
        canvasIcebreakersViewModel.A0N = C5340Mmk.A07(interfaceC6707NSb);
        canvasIcebreakersViewModel.A05 = enumC4081MBb;
        canvasIcebreakersViewModel.A0K = 18k.A1Y(1B2.A09(), 36318887702247508L);
        String[] stringArray = application.getResources().getStringArray(2130903092);
        csz.A0a(stringArray);
        canvasIcebreakersViewModel.A0R = stringArray;
        int length = stringArray.length;
        ArrayList arrayListA10 = 001.A10(length);
        for (int i = 0; i < length; i++) {
            AbstractC1604L6x.A1Y(arrayListA10, stringArray, i);
        }
        canvasIcebreakersViewModel.A08 = arrayListA10;
        if (canvasIcebreakersViewModel.A04.A0a) {
            z3 = 18k.A1Y(18k.A0Z(canvasIcebreakersViewModel.A01), 36318887702050898L);
        }
        canvasIcebreakersViewModel.A0P = z3;
        boolean zA0B = c5340Mmk.A0B(canvasIcebreakersViewModel.A01);
        canvasIcebreakersViewModel.A0M = zA0B;
        if (z3 || zA0B) {
            z4 = 18k.A1Y(18l.A0N(canvasIcebreakersViewModel.A01, 0), 36318887701854287L);
        }
        canvasIcebreakersViewModel.A0L = z4;
        canvasIcebreakersViewModel.A0O = z4 ? 18k.A1Y(18k.A0Z(canvasIcebreakersViewModel.A01), 36318887702116435L) : true;
        canvasIcebreakersViewModel.A0Q = canvasIcebreakersViewModel.A04.A0f;
        csz.A0n(canvasIcebreakersViewModel.A01);
        3Bf r4 = Dhg.A11(0);
        canvasIcebreakersViewModel.A0F = r4;
        canvasIcebreakersViewModel.A0I = Dhg.A10((5Jf) null, r4);
        MMH mmh = canvasIcebreakersViewModel.A03.A02;
        NRW nrw2 = mmh.A04;
        if (nrw2 == null || !(nrw2 instanceof N4M) || mmh.A02 == null || !canvasIcebreakersViewModel.A04.A0e) {
            r3 = NIE.A03(canvasIcebreakersViewModel, ViewModelKt.getViewModelScope(canvasIcebreakersViewModel), 27);
            if (canvasIcebreakersViewModel.A0N) {
                1G9.A06(r3, new NIA(canvasIcebreakersViewModel, null, 40), ViewModelKt.getViewModelScope(canvasIcebreakersViewModel));
            }
            imagineCanvasDataRepository = canvasIcebreakersViewModel.A03;
            if (imagineCanvasDataRepository.A02.A00(imagineCanvasDataRepository.A03, imagineCanvasDataRepository.A04.A04)) {
                MMH mmh2 = imagineCanvasDataRepository.A02;
                String str = imagineCanvasDataRepository.A04.A04;
                ImageAspectRatio imageAspectRatio2 = imagineCanvasDataRepository.A03;
                csz.A0q(str, 0);
                nrw = mmh2.A05;
                if (nrw != null && mmh2.A00(imageAspectRatio2, str)) {
                    while (!AbstractC1601L6u.A1b(nrw, imagineCanvasDataRepository.A06)) {
                    }
                }
            } else {
                CanvasIcebreakersViewModel.A01(canvasIcebreakersViewModel);
            }
        } else {
            String str2 = mmh.A07;
            csz.A0f(mmh.A06);
            if (str2 != null) {
                ImagineCanvasDataRepository imagineCanvasDataRepository2 = canvasIcebreakersViewModel.A03;
                EnumC4081MBb enumC4081MBb2 = imagineCanvasDataRepository2.A00;
                MMH mmh3 = imagineCanvasDataRepository2.A02;
                EnumC4081MBb enumC4081MBb3 = mmh3.A06;
                String str3 = mmh3.A08;
                csz.A0f(enumC4081MBb3);
                if (str3 == null) {
                    str3 = "create_image";
                }
                CanvasIcebreakersViewModel.A02(canvasIcebreakersViewModel, enumC4081MBb2, str2, str3);
            } else {
                r3 = NIE.A03(canvasIcebreakersViewModel, ViewModelKt.getViewModelScope(canvasIcebreakersViewModel), 27);
                if (canvasIcebreakersViewModel.A0N) {
                    1G9.A06(r3, new NIA(canvasIcebreakersViewModel, null, 40), ViewModelKt.getViewModelScope(canvasIcebreakersViewModel));
                }
                imagineCanvasDataRepository = canvasIcebreakersViewModel.A03;
                if (imagineCanvasDataRepository.A02.A00(imagineCanvasDataRepository.A03, imagineCanvasDataRepository.A04.A04)) {
                    MMH mmh4 = imagineCanvasDataRepository.A02;
                    String str4 = imagineCanvasDataRepository.A04.A04;
                    ImageAspectRatio imageAspectRatio3 = imagineCanvasDataRepository.A03;
                    csz.A0q(str4, 0);
                    nrw = mmh4.A05;
                    if (nrw != null) {
                        while (!AbstractC1601L6u.A1b(nrw, imagineCanvasDataRepository.A06)) {
                        }
                    }
                } else {
                    CanvasIcebreakersViewModel.A01(canvasIcebreakersViewModel);
                }
            }
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return canvasIcebreakersViewModel;
    }
}
