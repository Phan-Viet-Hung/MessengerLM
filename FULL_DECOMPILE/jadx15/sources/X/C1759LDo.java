package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.PromptParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1759LDo extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public C5178MiL A02;
    public C5213Mjp A03;
    public C5310MmB A04;
    public ImagineGenerationImageRepository A05;
    public C4693Ma0 A06;
    public ImagineCreateParams A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;

    public ViewModel create(Class cls) {
        csz.A0n(cls);
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        ImagineGenerationImageRepository imagineGenerationImageRepository = this.A05;
        ImagineCreateParams imagineCreateParams = this.A07;
        C5178MiL c5178MiL = this.A02;
        C5213Mjp c5213Mjp = this.A03;
        C5310MmB c5310MmB = this.A04;
        C4693Ma0 c4693Ma0 = this.A06;
        Function1 function1 = this.A0C;
        Function0 function0 = this.A08;
        Function1 function2 = this.A0A;
        Function1 function3 = this.A0B;
        Function1 function4 = this.A09;
        csz.A0n(application);
        Fv8.A1R(interfaceC6707NSb, imagineGenerationImageRepository, imagineCreateParams, c5178MiL, c5213Mjp);
        csz.A0j(c5310MmB);
        csz.A0k(c4693Ma0);
        4HX.A1T(function1, function0, function2, function3, function4);
        LD1 ld1 = new LD1(application);
        ld1.A00 = application;
        ld1.A01 = interfaceC6707NSb;
        ld1.A05 = imagineGenerationImageRepository;
        ld1.A07 = imagineCreateParams;
        ld1.A02 = c5178MiL;
        ld1.A03 = c5213Mjp;
        ld1.A04 = c5310MmB;
        ld1.A06 = c4693Ma0;
        ld1.A0C = function1;
        ld1.A08 = function0;
        ld1.A0A = function2;
        ld1.A0B = function3;
        ld1.A09 = function4;
        ld1.A0D = new 3CN((5Jf) null);
        QJa qJa = QJa.A00;
        int i = imagineCreateParams.A00;
        ImageAspectRatio imageAspectRatio = imagineCreateParams.A04;
        boolean z = !C5340Mmk.A09(interfaceC6707NSb);
        ImagineFeature imagineFeature = imagineCreateParams.A06;
        ImagineFeature imagineFeature2 = ImagineFeature.STICKER_CREATION;
        boolean zA1O = 18m.A1O(imagineFeature, imagineFeature2);
        PromptParams promptParams = imagineCreateParams.A0A;
        3Bf r0 = Dhg.A11(new C4833McP(imageAspectRatio, "", AbstractC5190Mia.A01(application, imagineCreateParams), qJa, i, z, zA1O, !(promptParams != null ? promptParams.A03 : false), promptParams != null ? promptParams.A02 : false, imagineFeature != imagineFeature2));
        ld1.A0E = r0;
        ld1.A0F = Dhg.A10((5Jf) null, r0);
        NIE.A07(ld1, ViewModelKt.getViewModelScope(ld1), 58);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ld1;
    }
}
