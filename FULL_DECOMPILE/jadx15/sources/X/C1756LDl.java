package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.MEmuClientInteractionParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1756LDl extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public C4357MMh A01;
    public InterfaceC6707NSb A02;
    public C5178MiL A03;
    public C5213Mjp A04;
    public C5310MmB A05;
    public ImagineCreateParams A06;
    public InterfaceC6751NTv A07;
    public Function0 A08;
    public Scg A09;
    public boolean A0A;

    /* JADX WARN: Code duplicated, block: B:33:0x029e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0084  */
    public ViewModel create(Class cls) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        csz.A0q(cls, 0);
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A02;
        ImagineCreateParams imagineCreateParams = this.A06;
        C5178MiL c5178MiL = this.A03;
        C5310MmB c5310MmB = this.A05;
        C5213Mjp c5213Mjp = this.A04;
        Scg scg = this.A09;
        C4357MMh c4357MMh = this.A01;
        InterfaceC6751NTv interfaceC6751NTv = this.A07;
        boolean z5 = this.A0A;
        Function0 function0 = this.A08;
        csz.A0q(application, 0);
        7Bs.A17(1, interfaceC6707NSb, imagineCreateParams, c5178MiL);
        4HX.A1N(c5310MmB, c5213Mjp, scg);
        csz.A0l(interfaceC6751NTv);
        csz.A0d(function0);
        C1746LCy c1746LCy = new C1746LCy(application);
        c1746LCy.A01 = application;
        c1746LCy.A03 = interfaceC6707NSb;
        c1746LCy.A0D = imagineCreateParams;
        c1746LCy.A05 = c5178MiL;
        c1746LCy.A07 = c5310MmB;
        c1746LCy.A06 = c5213Mjp;
        c1746LCy.A0V = scg;
        c1746LCy.A02 = c4357MMh;
        c1746LCy.A0K = interfaceC6751NTv;
        c1746LCy.A0Q = function0;
        String[] stringArray = application.getResources().getStringArray(2130903091);
        csz.A0a(stringArray);
        c1746LCy.A0r = stringArray;
        c1746LCy.A0L = application.getString(2132029430);
        int length = stringArray.length;
        ArrayList arrayListA10 = 001.A10(length);
        for (int i = 0; i < length; i++) {
            AbstractC1604L6x.A1Y(arrayListA10, stringArray, i);
        }
        c1746LCy.A0N = arrayListA10;
        ImagineCreateParams imagineCreateParams2 = c1746LCy.A0D;
        ImageAspectRatio imageAspectRatio = imagineCreateParams2.A04;
        if (imagineCreateParams2.A0X) {
            z = C5340Mmk.A07(c1746LCy.A03);
        }
        c1746LCy.A0m = z;
        c1746LCy.A0o = 18k.A1Y(AbstractC1600L6t.A0W(c1746LCy.A03), 36318887700609087L);
        c1746LCy.A0k = 18k.A1Y(18k.A0Z(c1746LCy.A03), 36318887700674624L);
        c1746LCy.A0l = 18k.A1Y(18k.A0Z(c1746LCy.A03), 36318887701657676L);
        c1746LCy.A0F = c1746LCy.A0D.A09;
        c1746LCy.A0g = 18k.A1Y(18k.A0Z(c1746LCy.A03), 36318887700346939L);
        ImagineCreateParams imagineCreateParams3 = c1746LCy.A0D;
        boolean z6 = imagineCreateParams3.A0Y;
        c1746LCy.A0n = z6;
        c1746LCy.A00 = imagineCreateParams3.A00;
        MB3 mb3A02 = C5291Mlk.A00.A02(c1746LCy.A03, z5);
        c1746LCy.A0H = mb3A02;
        boolean zA1W = 001.A1W(mb3A02, MB3.CANONICAL_CHAT);
        c1746LCy.A0i = zA1W;
        if (zA1W || !18k.A1Y(18l.A0M(c1746LCy.A03), 72342947370120075L)) {
            z2 = false;
        } else if (C5085Mgj.A00.A01(c1746LCy.A01, 18k.A09(18l.A0M(c1746LCy.A03), 72624422347606137L))) {
            csz.A0n(c1746LCy.A03);
            z2 = true;
        } else {
            z2 = false;
        }
        c1746LCy.A0h = z2;
        if (z2) {
            C5085Mgj.A00.A00(c1746LCy.A01);
        }
        ImagineCreateParams imagineCreateParams4 = c1746LCy.A0D;
        ImagineFeature imagineFeature = imagineCreateParams4.A06;
        c1746LCy.A0E = imagineFeature;
        ImagineNetworkService imagineNetworkService = new ImagineNetworkService(c1746LCy.A01, c1746LCy.A03, imagineCreateParams4.A07, imagineCreateParams4.A0L, imagineCreateParams4.A0M);
        c1746LCy.A0G = imagineNetworkService;
        MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = new MetaAIFeedbackNetworkService(c1746LCy.A03);
        c1746LCy.A0I = metaAIFeedbackNetworkService;
        5zU viewModelScope = ViewModelKt.getViewModelScope(c1746LCy);
        InterfaceC6707NSb interfaceC6707NSb2 = c1746LCy.A03;
        Application application2 = c1746LCy.A01;
        C5310MmB c5310MmB2 = c1746LCy.A07;
        ImagineCreateParams imagineCreateParams5 = c1746LCy.A0D;
        boolean z7 = imagineCreateParams5.A0c;
        boolean z8 = imagineCreateParams5.A0d;
        PromptParams promptParams = imagineCreateParams5.A0A;
        String str = promptParams != null ? promptParams.A01 : null;
        boolean z9 = imagineCreateParams5.A0W;
        boolean zA1W2 = 001.A1W(imagineFeature, ImagineFeature.STICKER_CREATION);
        MEmuClientInteractionParams mEmuClientInteractionParams = imagineCreateParams5.A03;
        adW adw = mEmuClientInteractionParams != null ? mEmuClientInteractionParams.A01 : null;
        csz.A0q(interfaceC6707NSb2, 0);
        c1746LCy.A08 = new ImagineGenerationImageRepository(application2, adw, interfaceC6707NSb2, c5310MmB2, null, imageAspectRatio, imagineNetworkService, metaAIFeedbackNetworkService, str, viewModelScope, z7, z8, z, z6, zA1W2, z9);
        c1746LCy.A0J = new MetaAINuxRepository(c1746LCy.A01, c1746LCy.A03);
        C4693Ma0 c4693Ma0 = new C4693Ma0(ViewModelKt.getViewModelScope(c1746LCy));
        c1746LCy.A0A = c4693Ma0;
        c1746LCy.A0U = c4693Ma0.A03;
        c1746LCy.A09 = new C4717MaU(c1746LCy.A01, c1746LCy.A07, imageAspectRatio, imagineNetworkService, ViewModelKt.getViewModelScope(c1746LCy));
        c1746LCy.A0a = 3Bd.A00((Object) null);
        PromptParams promptParams2 = c1746LCy.A0D.A0A;
        if (promptParams2 != null) {
            z3 = promptParams2.A04;
            z4 = promptParams2.A05;
        } else {
            z3 = true;
            z4 = true;
        }
        3Bf r0 = Dhg.A11(new C5150Mhp(null, null, false, false, false, false, z3, z4));
        c1746LCy.A0Z = r0;
        c1746LCy.A0f = r0;
        c1746LCy.A0P = new 1Vl();
        c1746LCy.A0O = 0Uz.A00(0Rv.A0C, C6556NMe.A02(c1746LCy, 139));
        C3953M5s c3953M5s = C3953M5s.A00;
        3Bf r1 = 3Bd.A00(c3953M5s);
        c1746LCy.A0Y = r1;
        c1746LCy.A0e = r1;
        C3943M5i c3943M5i = C3943M5i.A00;
        3Bf r2 = 3Bd.A00(c3943M5i);
        c1746LCy.A0X = r2;
        c1746LCy.A0d = r2;
        3Bf r3 = 3Bd.A00(C5095Mgv.A00);
        c1746LCy.A0W = r3;
        c1746LCy.A0c = r3;
        c1746LCy.A0b = Dhh.A0z(false);
        c1746LCy.A0p = true;
        c1746LCy.A0M = "suggested";
        c1746LCy.A04 = MBX.PRE_GEN;
        c1746LCy.A0B = c3943M5i;
        c1746LCy.A0C = c3953M5s;
        c1746LCy.A0S = new 3CN((5Jf) null);
        c1746LCy.A0R = new 3CN((5Jf) null);
        c1746LCy.A0T = new 3CN((5Jf) null);
        1Eu r4 = NIE.A03(c1746LCy, ViewModelKt.getViewModelScope(c1746LCy), 44);
        NIE.A06(c1746LCy, null, r4, ViewModelKt.getViewModelScope(c1746LCy), 45);
        NIE.A06(c1746LCy, null, r4, ViewModelKt.getViewModelScope(c1746LCy), 46);
        NIE.A06(c1746LCy, null, r4, ViewModelKt.getViewModelScope(c1746LCy), 47);
        NIE.A06(c1746LCy, null, r4, ViewModelKt.getViewModelScope(c1746LCy), 48);
        NIE.A06(c1746LCy, null, r4, ViewModelKt.getViewModelScope(c1746LCy), 49);
        NIE.A06(c1746LCy, null, r4, ViewModelKt.getViewModelScope(c1746LCy), 50);
        NIE.A06(c1746LCy, null, r4, ViewModelKt.getViewModelScope(c1746LCy), 51);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1746LCy;
    }
}
