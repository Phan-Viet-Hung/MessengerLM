package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1749LDd extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public 7HZ A01;
    public FbUserSession A02;

    public ViewModel create(Class cls) {
        csz.A0q(cls, 0);
        if (!cls.isAssignableFrom(AiBotImmersivePreviewTabViewModel.class)) {
            throw 18n.A0L(cls, "Unknown ViewModel class: ");
        }
        Application application = this.A00;
        FbUserSession fbUserSession = this.A02;
        7HZ r0 = this.A01;
        boolean zA1a = ANT.A1a(application, fbUserSession, r0);
        AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = new AiBotImmersivePreviewTabViewModel(application);
        aiBotImmersivePreviewTabViewModel.A00 = application;
        aiBotImmersivePreviewTabViewModel.A02 = fbUserSession;
        aiBotImmersivePreviewTabViewModel.A01 = r0;
        aiBotImmersivePreviewTabViewModel.A03 = Fv4.A0G();
        aiBotImmersivePreviewTabViewModel.A04 = 1DJ.A01(fbUserSession, 100313);
        aiBotImmersivePreviewTabViewModel.A07 = (AiBotImmersiveRepository) 1DJ.A06(fbUserSession, 131296);
        aiBotImmersivePreviewTabViewModel.A09 = C1629L7w.A02(0Rv.A0C, aiBotImmersivePreviewTabViewModel, 0);
        3Bf r1 = Dhg.A11(new C2511LdM(C5755Mv1.A00, null, huj.A01, 0, 18k.A09(19I.A09(aiBotImmersivePreviewTabViewModel.A03), 72621171063325281L), C5244MkU.A02((C5244MkU) aiBotImmersivePreviewTabViewModel.A09.getValue()), false));
        aiBotImmersivePreviewTabViewModel.A0C = r1;
        aiBotImmersivePreviewTabViewModel.A0D = Dhg.A10((5Jf) null, r1);
        aiBotImmersivePreviewTabViewModel.A06 = 1DJ.A01(fbUserSession, 131298);
        aiBotImmersivePreviewTabViewModel.A05 = 1DJ.A01(fbUserSession, 131297);
        Integer num = 0Rv.A00;
        1hc r2 = 1wV.A00();
        aiBotImmersivePreviewTabViewModel.A0A = r2;
        aiBotImmersivePreviewTabViewModel.A0B = 1wd.A02(r2);
        aiBotImmersivePreviewTabViewModel.A08 = 4HW.A18();
        if (!((H8R) 19I.A0F(aiBotImmersivePreviewTabViewModel.A04)).A01()) {
            ((C5244MkU) aiBotImmersivePreviewTabViewModel.A09.getValue()).A05(false);
        }
        5zU viewModelScope = ViewModelKt.getViewModelScope(aiBotImmersivePreviewTabViewModel);
        NIB nibA02 = NIB.A02(aiBotImmersivePreviewTabViewModel, null, 18);
        1Eu r3 = 1Eu.A00;
        1G9.A03(num, r3, new NHq(aiBotImmersivePreviewTabViewModel, (5Bx) null, 0, zA1a), Dhj.A0p(aiBotImmersivePreviewTabViewModel, num, r3, nibA02, viewModelScope));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aiBotImmersivePreviewTabViewModel;
    }
}
