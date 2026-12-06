package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCanvasImage;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1757LDm extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public NTZ A02;
    public ImagineCanvasParams A03;
    public C5081Mge A04;
    public InterfaceC6751NTv A05;
    public Function0 A06;
    public Function0 A07;
    public Function1 A08;
    public Function1 A09;
    public fum A0A;
    public Scg A0B;

    /* JADX WARN: Code duplicated, block: B:34:0x01c9  */
    public ViewModel create(Class cls) {
        String string;
        Object value;
        C4836McS c4836McS;
        CharSequence charSequence;
        boolean z;
        String str;
        ImagineCanvasDataRepository imagineCanvasDataRepository;
        MMH mmh;
        NRW nrw;
        C4778MbV c4778MbV;
        int i;
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        ImagineCanvasParams imagineCanvasParams = this.A03;
        NTZ ntz = this.A02;
        Scg scg = this.A0B;
        Function1 function1 = this.A09;
        fum fumVar = this.A0A;
        C5081Mge c5081Mge = this.A04;
        Function0 function0 = this.A06;
        Function1 function2 = this.A08;
        InterfaceC6751NTv interfaceC6751NTv = this.A05;
        Function0 function3 = this.A07;
        boolean zA1U = 18m.A1U(application, interfaceC6707NSb);
        csz.A0q(imagineCanvasParams, 2);
        csz.A0q(scg, 3);
        4HX.A1R(ntz, function1, fumVar, c5081Mge);
        csz.A0l(function0);
        csz.A0m(function2);
        csz.A0q(interfaceC6751NTv, 10);
        csz.A0e(function3);
        CanvasCreationViewModel canvasCreationViewModel = new CanvasCreationViewModel(application);
        canvasCreationViewModel.A00 = application;
        canvasCreationViewModel.A01 = interfaceC6707NSb;
        canvasCreationViewModel.A05 = imagineCanvasParams;
        canvasCreationViewModel.A02 = ntz;
        canvasCreationViewModel.A0E = function1;
        canvasCreationViewModel.A0F = fumVar;
        canvasCreationViewModel.A07 = c5081Mge;
        canvasCreationViewModel.A0B = function0;
        canvasCreationViewModel.A0D = function2;
        canvasCreationViewModel.A08 = interfaceC6751NTv;
        canvasCreationViewModel.A0C = function3;
        5zU viewModelScope = ViewModelKt.getViewModelScope(canvasCreationViewModel);
        ImageAspectRatio imageAspectRatio = imagineCanvasParams.A04;
        ImagineCanvasNetworkService imagineCanvasNetworkService = new ImagineCanvasNetworkService(application, interfaceC6707NSb, imagineCanvasParams.A06, imagineCanvasParams.A0M, imagineCanvasParams.A0N, imagineCanvasParams.A0T, imagineCanvasParams.A0h);
        ArrayList arrayList = null;
        MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = new MetaAIFeedbackNetworkService(interfaceC6707NSb);
        String str2 = imagineCanvasParams.A0H;
        String str3 = imagineCanvasParams.A0P;
        List<ImagineCanvasImage> list = imagineCanvasParams.A0Q;
        if (list != null) {
            ArrayList arrayListA0T = Dhq.A0T(list);
            for (ImagineCanvasImage imagineCanvasImage : list) {
                csz.A0n(imagineCanvasImage);
                String str4 = imagineCanvasImage.A04;
                String str5 = imagineCanvasImage.A05;
                arrayListA0T.add(new C4840McX(null, null, imagineCanvasImage.A02, imagineCanvasImage.A03, str4, str5, "", imagineCanvasImage.A0A, imagineCanvasImage.A09, imagineCanvasImage.A08, imagineCanvasImage.A07, str5, null, null, 4HX.A0v(Integer.valueOf(imagineCanvasImage.A01), imagineCanvasImage.A00), true));
            }
            arrayList = arrayListA0T;
        }
        canvasCreationViewModel.A04 = new ImagineCanvasDataRepository(interfaceC6707NSb, imageAspectRatio, imagineCanvasNetworkService, canvasCreationViewModel.A05.A07, metaAIFeedbackNetworkService, str2, str3, arrayList, viewModelScope);
        ImagineCanvasParams imagineCanvasParams2 = canvasCreationViewModel.A05;
        String str6 = imagineCanvasParams2.A0H;
        if (str6 == null) {
            str6 = "";
        }
        ImageAspectRatio imageAspectRatio2 = imagineCanvasParams2.A04;
        Application application2 = canvasCreationViewModel.A00;
        EnumC4100MBu enumC4100MBu = imagineCanvasParams2.A05;
        if (enumC4100MBu == null) {
            string = null;
        } else {
            int iOrdinal = enumC4100MBu.ordinal();
            if (iOrdinal == zA1U) {
                i = 2132029363;
            } else if (iOrdinal == 2) {
                i = 2132029386;
            } else if (iOrdinal == 1) {
                i = 2132029374;
            } else if (iOrdinal == 3) {
                i = 2132029380;
            } else {
                string = null;
            }
            string = application2.getString(i);
        }
        Application application3 = canvasCreationViewModel.A00;
        String string2 = canvasCreationViewModel.A05.A0F;
        if (string2 == null) {
            string2 = application3.getString(2132029418);
        }
        QJa qJa = QJa.A00;
        C4836McS c4836McS2 = new C4836McS();
        c4836McS2.A03 = str6;
        c4836McS2.A08 = zA1U;
        c4836McS2.A09 = zA1U;
        c4836McS2.A00 = null;
        c4836McS2.A01 = null;
        c4836McS2.A06 = qJa;
        c4836McS2.A02 = imageAspectRatio2;
        c4836McS2.A04 = string;
        c4836McS2.A07 = zA1U;
        c4836McS2.A0B = zA1U;
        c4836McS2.A0A = zA1U;
        c4836McS2.A05 = string2;
        3Bf r1 = Dhh.A0y(c4836McS2);
        canvasCreationViewModel.A0K = r1;
        canvasCreationViewModel.A0M = Dhg.A10((5Jf) null, r1);
        3Bf r2 = 3Bd.A00(M54.A00);
        canvasCreationViewModel.A0J = r2;
        canvasCreationViewModel.A0L = Dhg.A10((5Jf) null, r2);
        canvasCreationViewModel.A0I = new 3CN((5Jf) null);
        canvasCreationViewModel.A0H = new 3CN((5Jf) null);
        canvasCreationViewModel.A09 = 001.A0z();
        canvasCreationViewModel.A0G = 8Ub.A00();
        C5340Mmk c5340Mmk = C5340Mmk.A00;
        canvasCreationViewModel.A0P = C5340Mmk.A07(canvasCreationViewModel.A01);
        EnumC4081MBb enumC4081MBb = canvasCreationViewModel.A05.A07;
        if (enumC4081MBb == null) {
            enumC4081MBb = EnumC4081MBb.UNKNOWN;
        }
        canvasCreationViewModel.A06 = enumC4081MBb;
        String[] stringArray = canvasCreationViewModel.A00.getResources().getStringArray(2130903092);
        csz.A0a(stringArray);
        canvasCreationViewModel.A0Q = stringArray;
        int length = stringArray.length;
        ArrayList arrayListA10 = 001.A10(length);
        for (int i2 = 0; i2 < length; i2++) {
            AbstractC1604L6x.A1Y(arrayListA10, stringArray, i2);
        }
        canvasCreationViewModel.A0A = arrayListA10;
        canvasCreationViewModel.A0O = c5340Mmk.A0B(canvasCreationViewModel.A01);
        canvasCreationViewModel.A0N = 18k.A1Y(AbstractC1600L6t.A0W(canvasCreationViewModel.A01), 36318887701395529L);
        csz.A0n(canvasCreationViewModel.A01);
        csz.A0q(canvasCreationViewModel.A01, zA1U ? 1 : 0);
        5zU viewModelScope2 = ViewModelKt.getViewModelScope(canvasCreationViewModel);
        NIE nieA04 = NIE.A04(canvasCreationViewModel, null, 25);
        1Eu r5 = 1Eu.A00;
        Integer num = 0Rv.A00;
        1G9.A03(num, r5, NIE.A04(canvasCreationViewModel, null, 26), Dhj.A0p(canvasCreationViewModel, num, r5, NIA.A01(scg, canvasCreationViewModel, null, 36), Dhj.A0p(canvasCreationViewModel, num, r5, nieA04, viewModelScope2)));
        if (canvasCreationViewModel.A0P) {
            1G9.A03(num, r5, new NIA(canvasCreationViewModel, null, 37), ViewModelKt.getViewModelScope(canvasCreationViewModel));
        }
        ImagineCanvasParams imagineCanvasParams3 = canvasCreationViewModel.A05;
        if (!imagineCanvasParams3.A0e || (nrw = (mmh = (imagineCanvasDataRepository = canvasCreationViewModel.A04).A02).A04) == null || !(nrw instanceof N4M) || (c4778MbV = mmh.A02) == null) {
            String str7 = imagineCanvasParams3.A0H;
            if (str7 == null || str7.length() == 0) {
                Yoq yoq = canvasCreationViewModel.A0K;
                do {
                    value = yoq.getValue();
                    c4836McS = (C4836McS) value;
                    charSequence = c4836McS.A03;
                    z = c4836McS.A08;
                } while (!yoq.AYl(value, C4836McS.A00(c4836McS.A00, c4836McS.A01, c4836McS.A02, charSequence, c4836McS.A04, c4836McS.A05, c4836McS.A06, z, true, c4836McS.A07, true, c4836McS.A0A)));
            } else if (imagineCanvasParams3.A0Q != null) {
                CanvasCreationViewModel.A03(canvasCreationViewModel, str7);
            } else if (imagineCanvasParams3.A09 != num || (str = imagineCanvasParams3.A0D) == null) {
                CanvasCreationViewModel.A04(canvasCreationViewModel, str7);
            } else {
                String strA12 = 4HW.A12(str7);
                if (((C4836McS) canvasCreationViewModel.A0M.getValue()).A06.isEmpty()) {
                    CanvasCreationViewModel.A03(canvasCreationViewModel, strA12);
                }
                1G9.A03(num, 1GE.A00, new NH4(((C4836McS) canvasCreationViewModel.A0K.getValue()).A00, canvasCreationViewModel, str, str7, strA12, null, zA1U ? 1 : 0), ViewModelKt.getViewModelScope(canvasCreationViewModel));
            }
        } else {
            EnumC4081MBb enumC4081MBb2 = mmh.A06;
            csz.A0f(enumC4081MBb2);
            imagineCanvasDataRepository.A00 = enumC4081MBb2;
            while (!AbstractC1601L6u.A1b(c4778MbV, imagineCanvasDataRepository.A07)) {
            }
            while (!AbstractC1601L6u.A1b(nrw, imagineCanvasDataRepository.A06)) {
            }
            mmh.A02 = null;
            mmh.A04 = null;
            mmh.A07 = null;
            mmh.A06 = EnumC4081MBb.UNKNOWN;
            mmh.A08 = null;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return canvasCreationViewModel;
    }
}
