package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.shared.socialentity.data.SocialEntityProfileRemoteDataSource;
import com.meta.metaai.shared.socialentity.data.SocialEntityProfileRepository;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5501Mqu implements ViewModelProvider.Factory {
    public InterfaceC6707NSb A00;
    public MGZ A01;
    public String A02;

    public ViewModel create(Class cls) {
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        csz.A0n(interfaceC6707NSb);
        5tF r0 = AbstractC1601L6u.A0N(interfaceC6707NSb);
        SocialEntityProfileRemoteDataSource socialEntityProfileRemoteDataSource = new SocialEntityProfileRemoteDataSource();
        socialEntityProfileRemoteDataSource.A01 = interfaceC6707NSb;
        socialEntityProfileRemoteDataSource.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        SocialEntityProfileRepository socialEntityProfileRepository = new SocialEntityProfileRepository();
        socialEntityProfileRepository.A00 = socialEntityProfileRemoteDataSource;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str = this.A02;
        MGZ mgz = this.A01;
        boolean zA1Z = ANS.A1Z(str, mgz);
        LD9 ld9 = new LD9();
        ld9.A00 = socialEntityProfileRepository;
        ld9.A02 = str;
        ld9.A01 = mgz;
        QJa qJa = QJa.A00;
        C4835McR c4835McR = new C4835McR();
        c4835McR.A03 = null;
        c4835McR.A04 = null;
        c4835McR.A06 = null;
        c4835McR.A01 = null;
        c4835McR.A02 = null;
        c4835McR.A07 = qJa;
        c4835McR.A05 = null;
        c4835McR.A00 = null;
        c4835McR.A09 = qJa;
        c4835McR.A08 = qJa;
        c4835McR.A0A = zA1Z;
        3Bf r1 = Dhh.A0y(c4835McR);
        ld9.A03 = r1;
        ld9.A04 = r1;
        NIF.A07(ld9, ViewModelKt.getViewModelScope(ld9), 65);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ld9;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
