package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.shared.consentnux.data.MAINuxPrivacyConfig;
import com.meta.metaai.shared.consentnux.data.MetaAIConsentRepositoryImpl;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5505Mqy implements ViewModelProvider.Factory {
    public InterfaceC6707NSb A00;
    public MetaAILoggingParams A01;
    public EnumC4132MDb A02;
    public String A03;

    public ViewModel create(Class cls) {
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        MetaAIConsentRepositoryImpl metaAIConsentRepositoryImpl = new MetaAIConsentRepositoryImpl(interfaceC6707NSb);
        MAINuxPrivacyConfig mAINuxPrivacyConfigBRe = metaAIConsentRepositoryImpl.BRe();
        MetaAILoggingParams metaAILoggingParams = this.A01;
        N50 n50A00 = AbstractC4531MTi.A00(interfaceC6707NSb, metaAILoggingParams);
        EnumC4132MDb enumC4132MDb = this.A02;
        String str = this.A03;
        csz.A0o(enumC4132MDb);
        csz.A0f(str);
        C5029Mfg c5029Mfg = new C5029Mfg();
        c5029Mfg.A00 = n50A00;
        c5029Mfg.A01 = enumC4132MDb;
        c5029Mfg.A02 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        csz.A0o(metaAILoggingParams);
        csz.A0k(mAINuxPrivacyConfigBRe);
        N50 n50A01 = AbstractC4531MTi.A00(interfaceC6707NSb, metaAILoggingParams);
        C5029Mfg c5029Mfg2 = new C5029Mfg();
        c5029Mfg2.A00 = n50A01;
        c5029Mfg2.A01 = enumC4132MDb;
        c5029Mfg2.A02 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        NMQ nmq = new NMQ(c5029Mfg2, 1EX.A08(), metaAIConsentRepositoryImpl, mAINuxPrivacyConfigBRe, str, 7);
        ML0 ml0 = new ML0();
        ml0.A00 = mAINuxPrivacyConfigBRe;
        ml0.A01 = nmq;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        LDE lde = new LDE();
        lde.A01 = ml0;
        lde.A00 = c5029Mfg;
        M7O m7o = M7O.A00;
        C4757Mb9 c4757Mb9 = new C4757Mb9();
        c4757Mb9.A00 = m7o;
        c4757Mb9.A01 = false;
        3Bf r0 = Dhh.A0y(c4757Mb9);
        lde.A02 = r0;
        lde.A03 = Dhg.A10((5Jf) null, r0);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lde;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
