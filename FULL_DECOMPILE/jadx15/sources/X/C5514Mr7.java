package X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.components.voice.viewmodel.LinkAwareSupportToastScheduler;
import com.meta.metaai.customization.repository.MetaAiCustomizationRepository;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mr7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5514Mr7 implements ViewModelProvider.Factory {
    public Context A00;
    public NTG A01;
    public InterfaceC6707NSb A02;
    public C5338Mmi A03;
    public MetaAILoggingParams A04;
    public C4679MZf A05;
    public 4sK A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function3 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    public ViewModel create(Class cls) {
        csz.A0q(cls, 0);
        if (!cls.isAssignableFrom(LDY.class)) {
            throw 18n.A0L(cls, "Unknown ViewModel class: ");
        }
        Context context = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A02;
        NTG ntg = this.A01;
        4sK r0 = this.A06;
        Function0 function0 = this.A08;
        Function0 function1 = this.A07;
        Function0 function2 = this.A0A;
        Function0 function3 = this.A0C;
        Function0 function4 = this.A0B;
        Function0 function5 = this.A09;
        Function0 function6 = this.A0D;
        Function3 function7 = this.A0E;
        C4679MZf c4679MZf = this.A05;
        boolean z = this.A0K;
        boolean z2 = this.A0H;
        boolean z3 = this.A0J;
        boolean z4 = this.A0L;
        boolean z5 = this.A0G;
        MetaAILoggingParams metaAILoggingParams = this.A04;
        boolean z6 = this.A0M;
        boolean z7 = this.A0I;
        boolean z8 = this.A0F;
        C5338Mmi c5338Mmi = this.A03;
        long j = LDY.A0w;
        csz.A0q(context, 0);
        csz.A0o(interfaceC6707NSb);
        MKW mkw = new MKW();
        mkw.A00 = context;
        mkw.A01 = interfaceC6707NSb;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MYL mylA00 = MYL.A00(interfaceC6707NSb);
        JNl jNl = (JNl) 1DJ.A06(interfaceC6707NSb, 115823);
        MetaAiCustomizationRepository metaAiCustomizationRepository = (MetaAiCustomizationRepository) 1DJ.A06(interfaceC6707NSb, 246412);
        NKM nkm = new NKM(C5200Mjc.A00, 10);
        csz.A0f(ntg);
        csz.A0g(r0);
        4HX.A1R(function0, function1, function2, function3);
        csz.A0l(function4);
        AbstractC1602L6v.A1R(function5, function6, function7);
        csz.A0q(c5338Mmi, 23);
        csz.A0q(jNl, 26);
        csz.A0q(metaAiCustomizationRepository, 27);
        LDY ldy = new LDY();
        ldy.A00 = context;
        ldy.A07 = interfaceC6707NSb;
        ldy.A03 = ntg;
        ldy.A0M = r0;
        ldy.A0O = function0;
        ldy.A0N = function1;
        ldy.A0Q = function2;
        ldy.A0S = function3;
        ldy.A0R = function4;
        ldy.A0P = function5;
        ldy.A0T = function6;
        ldy.A0V = function7;
        ldy.A0H = c4679MZf;
        ldy.A0m = z;
        ldy.A0j = z2;
        ldy.A0l = z3;
        ldy.A0o = z4;
        ldy.A0i = z5;
        ldy.A0E = metaAILoggingParams;
        ldy.A0k = z7;
        ldy.A0g = z8;
        ldy.A08 = mkw;
        ldy.A0G = mylA00;
        ldy.A0F = jNl;
        ldy.A0C = metaAiCustomizationRepository;
        ldy.A0U = nkm;
        ldy.A0D = AbstractC4531MTi.A00(interfaceC6707NSb, null);
        3Bf r1 = Dhg.A11(c5338Mmi);
        ldy.A0c = r1;
        ldy.A0e = r1;
        1tR r2 = 1wP.A00(0);
        ldy.A0a = r2;
        ldy.A0Z = r2;
        N1D n1d = new N1D();
        n1d.A00 = 0.0f;
        n1d.A01 = 0.0f;
        3Bf r3 = Dhh.A0y(n1d);
        ldy.A0b = r3;
        ldy.A0d = r3;
        ldy.A0n = true;
        ldy.A01 = 19h.A00(164712);
        ldy.A0B = new C4708MaK(ldy);
        ldy.A0L = new AtomicReference(null);
        0qH r4 = 0qH.A00;
        LinkAwareSupportToastScheduler linkAwareSupportToastScheduler = new LinkAwareSupportToastScheduler();
        linkAwareSupportToastScheduler.A00 = r4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ldy.A0A = linkAwareSupportToastScheduler;
        ldy.A0p = true;
        ldy.A0q = true;
        ldy.A0s = z6;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ldy;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
