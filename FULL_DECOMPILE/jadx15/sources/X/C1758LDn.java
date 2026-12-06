package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.PromptParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1758LDn extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public C5178MiL A02;
    public C5213Mjp A03;
    public C5310MmB A04;
    public ImagineGenerationImageRepository A05;
    public ImagineCreateParams A06;
    public MMG A07;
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
        ImagineCreateParams imagineCreateParams = this.A06;
        C5178MiL c5178MiL = this.A02;
        C5213Mjp c5213Mjp = this.A03;
        C5310MmB c5310MmB = this.A04;
        MMG mmg = this.A07;
        Function1 function1 = this.A09;
        Function1 function2 = this.A0B;
        Function1 function3 = this.A0A;
        Function1 function4 = this.A0C;
        Function0 function0 = this.A08;
        csz.A0n(application);
        Fv8.A1R(interfaceC6707NSb, imagineGenerationImageRepository, imagineCreateParams, c5178MiL, c5213Mjp);
        csz.A0j(c5310MmB);
        4HX.A1T(function1, function2, function3, function4, function0);
        C1738LCj c1738LCj = new C1738LCj(application);
        c1738LCj.A00 = application;
        c1738LCj.A01 = interfaceC6707NSb;
        c1738LCj.A05 = imagineGenerationImageRepository;
        c1738LCj.A06 = imagineCreateParams;
        c1738LCj.A02 = c5178MiL;
        c1738LCj.A03 = c5213Mjp;
        c1738LCj.A04 = c5310MmB;
        c1738LCj.A07 = mmg;
        c1738LCj.A09 = function1;
        c1738LCj.A0B = function2;
        c1738LCj.A0A = function3;
        c1738LCj.A0C = function4;
        c1738LCj.A08 = function0;
        c1738LCj.A0D = new 3CN((5Jf) null);
        N4U n4u = N4U.A00;
        ImageAspectRatio imageAspectRatio = imagineCreateParams.A04;
        String strA01 = AbstractC5190Mia.A01(application, imagineCreateParams);
        PromptParams promptParams = imagineCreateParams.A0A;
        boolean z = promptParams != null ? promptParams.A02 : false;
        csz.A0f(strA01);
        MP0 mp0 = new MP0();
        mp0.A01 = n4u;
        mp0.A00 = imageAspectRatio;
        mp0.A02 = strA01;
        mp0.A03 = z;
        3Bf r0 = Dhh.A0y(mp0);
        c1738LCj.A0E = r0;
        c1738LCj.A0F = Dhg.A10((5Jf) null, r0);
        C1738LCj.A00(c1738LCj);
        1Eu r2 = NIE.A03(c1738LCj, ViewModelKt.getViewModelScope(c1738LCj), 55);
        if (AbstractC5190Mia.A02(interfaceC6707NSb, imagineCreateParams)) {
            NIE.A06(c1738LCj, null, r2, ViewModelKt.getViewModelScope(c1738LCj), 56);
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1738LCj;
    }
}
