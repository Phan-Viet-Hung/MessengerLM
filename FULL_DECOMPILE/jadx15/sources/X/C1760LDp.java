package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1760LDp extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public NRF A02;
    public C5310MmB A03;
    public ImagineEditRepository A04;
    public ImagineEditParams A05;
    public C5081Mge A06;
    public InterfaceC6751NTv A07;
    public Function0 A08;
    public Function0 A09;
    public Function1 A0A;
    public fum A0B;
    public Scg A0C;

    /* JADX WARN: Code duplicated, block: B:27:0x015d  */
    /* JADX WARN: Code duplicated, block: B:53:0x021b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0221  */
    /* JADX WARN: Code duplicated, block: B:56:0x0225  */
    /* JADX WARN: Code duplicated, block: B:6:0x0059  */
    public ViewModel create(Class cls) {
        boolean z;
        String str;
        02y r37;
        Object value;
        C5169Mi8 c5169Mi8;
        float f;
        Integer num;
        csz.A0q(cls, 0);
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        ImagineEditRepository imagineEditRepository = this.A04;
        ImagineEditParams imagineEditParams = this.A05;
        NRF nrf = this.A02;
        C5310MmB c5310MmB = this.A03;
        C5081Mge c5081Mge = this.A06;
        Scg scg = this.A0C;
        Function1 function1 = this.A0A;
        Function0 function0 = this.A08;
        fum fumVar = this.A0B;
        InterfaceC6751NTv interfaceC6751NTv = this.A07;
        Function0 function2 = this.A09;
        csz.A0q(application, 0);
        7Bs.A17(1, interfaceC6707NSb, imagineEditRepository, imagineEditParams);
        4HX.A1R(nrf, c5310MmB, c5081Mge, scg);
        4HX.A1T(function1, function0, fumVar, interfaceC6751NTv, function2);
        LCo lCo = new LCo(application);
        lCo.A00 = application;
        lCo.A01 = interfaceC6707NSb;
        lCo.A04 = imagineEditRepository;
        lCo.A05 = imagineEditParams;
        lCo.A02 = nrf;
        lCo.A03 = c5310MmB;
        lCo.A06 = c5081Mge;
        lCo.A0D = scg;
        lCo.A0B = function1;
        lCo.A09 = function0;
        lCo.A0C = fumVar;
        lCo.A07 = interfaceC6751NTv;
        lCo.A0A = function2;
        if (imagineEditParams.A0E) {
            z = C5340Mmk.A05(interfaceC6707NSb) ? false : true;
        }
        ImagineFeature imagineFeature = imagineEditParams.A03;
        ImagineFeature imagineFeature2 = ImagineFeature.EDIT_BACKDROP;
        boolean zA1W = 001.A1W(imagineFeature, imagineFeature2);
        boolean z2 = imagineEditParams.A0G;
        ImageAspectRatio imageAspectRatio = imagineEditParams.A01;
        C3916M4g c3916M4g = C3916M4g.A00;
        boolean zA1Y = 18k.A1Y(1B2.A09(), 36318887700412476L);
        String string = application.getString(2132029379);
        N2F n2f = N2F.A00;
        C5169Mi8 c5169Mi9 = new C5169Mi8();
        c5169Mi9.A04 = null;
        c5169Mi9.A01 = n2f;
        c5169Mi9.A05 = null;
        c5169Mi9.A08 = null;
        c5169Mi9.A00 = 1.0f;
        c5169Mi9.A0I = false;
        c5169Mi9.A0G = false;
        c5169Mi9.A09 = true;
        c5169Mi9.A0J = true;
        c5169Mi9.A06 = string;
        c5169Mi9.A02 = null;
        c5169Mi9.A0B = z;
        c5169Mi9.A0H = true;
        c5169Mi9.A0D = zA1W;
        c5169Mi9.A0E = z2;
        c5169Mi9.A03 = imageAspectRatio;
        c5169Mi9.A0A = zA1Y;
        c5169Mi9.A0K = true;
        c5169Mi9.A0C = true;
        c5169Mi9.A0F = true;
        c5169Mi9.A07 = null;
        3Bf r2 = Dhh.A0y(c5169Mi9);
        lCo.A0E = r2;
        lCo.A0F = Dhg.A10((5Jf) null, r2);
        lCo.A08 = 18k.A13();
        MediaEditParams mediaEditParams = imagineEditParams.A05;
        C6086N1k c6086N1k = (C6086N1k) lCo.A02;
        C6086N1k.A00(c6086N1k, "edit_modal_impression");
        if (AbstractC5295Mlp.A00(c6086N1k.A02.A04) == EnumC4245MHu.A14) {
            C6086N1k.A00(c6086N1k, "unknown_imagine_source");
        }
        if (mediaEditParams == null) {
            Yoq yoq = lCo.A0E;
            do {
                value = yoq.getValue();
                c5169Mi8 = (C5169Mi8) value;
                ImagineEditParams imagineEditParams2 = lCo.A05;
                MediaEditParams mediaEditParams2 = imagineEditParams2.A05;
                if (mediaEditParams2 == null || (num = mediaEditParams2.A05) == null) {
                    f = imagineEditParams2.A01.value;
                } else {
                    float fIntValue = num.intValue();
                    Integer num2 = mediaEditParams2.A04;
                    if (num2 != null) {
                        float fIntValue2 = num2.intValue();
                        if (fIntValue == 0.0f || fIntValue2 == 0.0f) {
                            f = imagineEditParams2.A01.value;
                        } else {
                            f = fIntValue / fIntValue2;
                        }
                    } else {
                        f = imagineEditParams2.A01.value;
                    }
                }
            } while (!yoq.AYl(value, C5169Mi8.A01(null, null, c5169Mi8, null, null, null, null, f, 2097135, false, false, false, false, false, false)));
        } else {
            ImagineEditRepository imagineEditRepository2 = lCo.A04;
            if (((C5104Mh4) imagineEditRepository2.A0B.getValue()).A01.isEmpty()) {
                String str2 = mediaEditParams.A07;
                String str3 = mediaEditParams.A06;
                String str4 = mediaEditParams.A08;
                if (str4 == null) {
                    str4 = "";
                }
                MCF mcf = MCF.IMAGE;
                ImagineEditParams imagineEditParams3 = lCo.A05;
                MediaEditParams mediaEditParams3 = imagineEditParams3.A05;
                if (mediaEditParams3 != null) {
                    Integer num3 = mediaEditParams3.A05;
                    Integer num4 = mediaEditParams3.A04;
                    if (num3 != null && num4 != null) {
                        r37 = 02y.A00(num3, num4);
                    } else if (imagineEditParams3.A01 == ImageAspectRatio.SQUARE) {
                        r37 = ImagineNetworkService.A0E;
                    } else {
                        r37 = ImagineNetworkService.A0D;
                    }
                } else if (imagineEditParams3.A01 == ImageAspectRatio.SQUARE) {
                    r37 = ImagineNetworkService.A0E;
                } else {
                    r37 = ImagineNetworkService.A0D;
                }
                imagineEditRepository2.A0C(new C5139Mhe(null, new ImagineGeneratedMedia(mcf, MGL.IMAGINE, null, null, null, null, str2, str3, str4, null, null, null, null, null, null, null, null, mediaEditParams.A09, null, 001.A0z(), r37, false, false), null, null, false, false), null);
            }
            if (imagineFeature == imagineFeature2) {
                NIE.A06(lCo, null, 1GE.A00, ViewModelKt.getViewModelScope(lCo), 72);
            }
            List list = mediaEditParams.A0C;
            if (list.isEmpty()) {
                1G9.A06(1GE.A00, new NI3(application, lCo, mediaEditParams.A07, null, 7), ViewModelKt.getViewModelScope(lCo));
            } else if (!LCo.A00(lCo)) {
                int size = list.size();
                MediaEditParams mediaEditParams4 = lCo.A05.A05;
                if (mediaEditParams4 == null || (str = mediaEditParams4.A08) == null) {
                    str = "";
                }
                if (size > 0) {
                    1G9.A06(1GE.A00, new NH9(application, lCo, list, str, null, size, 1), ViewModelKt.getViewModelScope(lCo));
                }
            }
        }
        Fuk fuk = imagineEditRepository.A0B;
        L81 l81A0K = L81.A0K(mediaEditParams, lCo, 60);
        5zU viewModelScope = ViewModelKt.getViewModelScope(lCo);
        NIC nic = new NIC(l81A0K, fuk, lCo, null, 59);
        1Eu r4 = 1Eu.A00;
        1G9.A06(r4, nic, viewModelScope);
        NIE.A06(lCo, null, r4, ViewModelKt.getViewModelScope(lCo), 71);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lCo;
    }
}
