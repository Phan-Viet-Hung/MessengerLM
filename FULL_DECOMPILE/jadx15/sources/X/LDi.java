package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDi extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public C5310MmB A02;
    public ImagineEditParams A03;
    public InterfaceC6751NTv A04;
    public Function1 A05;
    public Function1 A06;
    public Scg A07;

    /* JADX WARN: Code duplicated, block: B:12:0x0069  */
    public ViewModel create(Class cls) {
        boolean z;
        String str;
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        ImagineEditParams imagineEditParams = this.A03;
        C5310MmB c5310MmB = this.A02;
        Scg scg = this.A07;
        Function1 function1 = this.A06;
        Function1 function2 = this.A05;
        InterfaceC6751NTv interfaceC6751NTv = this.A04;
        csz.A0q(application, 0);
        7Bs.A17(1, interfaceC6707NSb, imagineEditParams, c5310MmB);
        4HX.A1R(scg, function1, function2, interfaceC6751NTv);
        C1745LCx c1745LCx = new C1745LCx(application);
        c1745LCx.A00 = interfaceC6707NSb;
        c1745LCx.A05 = imagineEditParams;
        c1745LCx.A02 = c5310MmB;
        c1745LCx.A0D = scg;
        c1745LCx.A0B = function1;
        c1745LCx.A0A = function2;
        c1745LCx.A08 = interfaceC6751NTv;
        c1745LCx.A07 = imagineEditParams.A06;
        3Bf r0 = Dhg.A11(new C5150Mhp(null, null, false, false, false, false, true, false));
        c1745LCx.A0G = r0;
        c1745LCx.A0J = r0;
        MediaEditParams mediaEditParams = imagineEditParams.A05;
        c1745LCx.A06 = mediaEditParams;
        ImagineFeature imagineFeature = imagineEditParams.A03;
        ImagineFeature imagineFeature2 = ImagineFeature.EDIT_BACKDROP;
        if (imagineFeature == imagineFeature2) {
            if ((mediaEditParams != null ? mediaEditParams.A03 : null) != 0Rv.A01) {
                z = (mediaEditParams != null ? mediaEditParams.A03 : null) != 0Rv.A00;
            }
        }
        c1745LCx.A0L = z;
        float fA00 = C1745LCx.A00(c1745LCx);
        AbstractC4271MIu abstractC4271MIu = C3937M5c.A00;
        3Bf r11 = Dhg.A11(new C3944M5j(N2F.A00, abstractC4271MIu, null, null, null, null, fA00, false, false, true, true));
        c1745LCx.A0F = r11;
        c1745LCx.A0I = r11;
        if (z) {
            abstractC4271MIu = C3938M5d.A00;
        }
        3Bf r10 = 3Bd.A00(abstractC4271MIu);
        c1745LCx.A0E = r10;
        c1745LCx.A0H = r10;
        c1745LCx.A09 = 18k.A13();
        C4693Ma0 c4693Ma0 = new C4693Ma0(ViewModelKt.getViewModelScope(c1745LCx));
        c1745LCx.A04 = c4693Ma0;
        c1745LCx.A0C = c4693Ma0.A03;
        c1745LCx.A0O = true;
        ImagineEditRepository imagineEditRepository = new ImagineEditRepository(application, interfaceC6707NSb, c5310MmB, imagineEditParams.A01, new ImagineNetworkService(application, interfaceC6707NSb, imagineEditParams.A04, imagineEditParams.A0C, imagineEditParams.A0D), new MetaAIFeedbackNetworkService(interfaceC6707NSb), C6556NMe.A02(c1745LCx, 143), ViewModelKt.getViewModelScope(c1745LCx), imagineEditParams.A0J, imagineEditParams.A0K);
        c1745LCx.A03 = imagineEditRepository;
        c1745LCx.A0K = 001.A1W(imagineFeature, ImagineFeature.EDIT_BACKGROUND);
        MediaEditParams mediaEditParams2 = c1745LCx.A06;
        if (mediaEditParams2 != null) {
            if (c1745LCx.A01 == null) {
                c1745LCx.A01 = AbstractC5255Mkh.A02(C1745LCx.A01(c1745LCx), interfaceC6707NSb, imagineEditParams);
            }
            if (imagineFeature == imagineFeature2) {
                NIE.A06(c1745LCx, null, 1GE.A00, ViewModelKt.getViewModelScope(c1745LCx), 54);
            }
            List list = mediaEditParams2.A0C;
            if (list.isEmpty()) {
                1G9.A06(1GE.A00, new NI3(application, c1745LCx, mediaEditParams2.A07, null, 5), ViewModelKt.getViewModelScope(c1745LCx));
            } else if (!C1745LCx.A06(c1745LCx)) {
                int size = list.size();
                MediaEditParams mediaEditParams3 = c1745LCx.A06;
                if (mediaEditParams3 == null || (str = mediaEditParams3.A08) == null) {
                    str = "";
                }
                if (size > 0) {
                    1G9.A06(1GE.A00, new NH9(application, c1745LCx, list, str, null, size, 0), ViewModelKt.getViewModelScope(c1745LCx));
                }
            }
        }
        C1745LCx.A05(c1745LCx, L81.A0K(mediaEditParams2, c1745LCx, 56), imagineEditRepository.A0B);
        C1745LCx.A05(c1745LCx, L7H.A02(c1745LCx, 98), imagineEditRepository.A09);
        NIE.A07(c1745LCx, ViewModelKt.getViewModelScope(c1745LCx), 53);
        C1745LCx.A05(c1745LCx, L7H.A02(c1745LCx, 99), scg);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1745LCx;
    }
}
