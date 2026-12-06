package X;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MrC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5519MrC implements ViewModelProvider.Factory {
    public Application A00;
    public Bundle A01;
    public InterfaceC6707NSb A02;
    public 7HQ A03;
    public MetaAILoggingParams A04;
    public EnumC4132MDb A05;
    public Integer A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public /* synthetic */ C5519MrC(Application application, InterfaceC6707NSb interfaceC6707NSb, 7HQ r8, MetaAILoggingParams metaAILoggingParams, EnumC4132MDb enumC4132MDb, Integer num, String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3) {
        boolean z4 = z3;
        num = (i & 512) != 0 ? 0Rv.A00 : num;
        boolean zA1P = Dhg.A1P(i & 2048, z2);
        Bundle bundle = new Bundle(0);
        z4 = (i & 8192) != 0 ? true : z4;
        str3 = (i & 16384) != 0 ? null : str3;
        csz.A0g(str);
        csz.A0i(metaAILoggingParams);
        csz.A0j(r8);
        csz.A0m(num);
        this.A00 = application;
        this.A02 = interfaceC6707NSb;
        this.A05 = enumC4132MDb;
        this.A08 = str;
        this.A09 = str2;
        this.A04 = metaAILoggingParams;
        this.A03 = r8;
        this.A0C = true;
        this.A0B = z;
        this.A06 = num;
        this.A0A = zA1P;
        this.A01 = bundle;
        this.A0D = z4;
        this.A07 = str3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public ViewModel create(Class cls) {
        csz.A0n(cls);
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A02;
        EnumC4132MDb enumC4132MDb = this.A05;
        String str = this.A08;
        String str2 = this.A09;
        MetaAILoggingParams metaAILoggingParams = this.A04;
        7HQ r13 = this.A03;
        boolean z = this.A0C;
        boolean z2 = this.A0B;
        Integer num = this.A06;
        boolean z3 = this.A0A;
        Bundle bundle = this.A01;
        boolean z4 = this.A0D;
        String str3 = this.A07;
        N50 n50A00 = AbstractC4531MTi.A00(interfaceC6707NSb, metaAILoggingParams);
        MetaAINuxRepository metaAINuxRepository = new MetaAINuxRepository(application, interfaceC6707NSb);
        csz.A0f(enumC4132MDb);
        csz.A0g(str);
        csz.A0i(metaAILoggingParams);
        csz.A0j(r13);
        csz.A0d(num);
        csz.A0q(bundle, 12);
        LDZ ldz = new LDZ();
        ldz.A00 = application;
        ldz.A02 = interfaceC6707NSb;
        ldz.A07 = enumC4132MDb;
        ldz.A0A = str;
        ldz.A0B = str2;
        ldz.A05 = metaAILoggingParams;
        ldz.A03 = r13;
        ldz.A0I = z;
        ldz.A0H = z2;
        ldz.A08 = num;
        ldz.A0F = z3;
        ldz.A01 = bundle;
        ldz.A0J = z4;
        ldz.A09 = str3;
        ldz.A04 = n50A00;
        ldz.A06 = metaAINuxRepository;
        3Bf r0 = Dhg.A11(new C5111MhB(M9M.A00, null));
        ldz.A0C = r0;
        ldz.A0D = r0;
        ldz.A0G = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ldz;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
