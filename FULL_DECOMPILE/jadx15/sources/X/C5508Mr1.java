package X;

import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import java.util.LinkedHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5508Mr1 implements ViewModelProvider.Factory {
    public 7HZ A00;
    public FbUserSession A01;
    public AiThreadIdentifier A02;
    public 1y8 A03;
    public 7HF A04;
    public LDY A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* synthetic */ ViewModel create(Class cls) throws 0S4 {
        ViewModelProvider.Factory.-CC.$default$create(this, cls);
        throw 0S4.createAndThrow();
    }

    public ViewModel create(Class cls, 3CR r20) {
        String strValueOf;
        String str;
        boolean zA1S = 18m.A1S(cls, r20);
        if (cls.isAssignableFrom(LDK.class)) {
            LDY ldy = this.A05;
            FbUserSession fbUserSession = this.A01;
            AiThreadIdentifier aiThreadIdentifier = this.A02;
            1y8 r7 = this.A03;
            7HZ r6 = this.A00;
            7HF r3 = this.A04;
            SavedStateHandle savedStateHandleCreateSavedStateHandle = SavedStateHandleSupport.createSavedStateHandle(r20);
            csz.A0q(ldy, 0);
            csz.A0q(fbUserSession, zA1S ? 1 : 0);
            4HW.A1H(2, aiThreadIdentifier, r7, r6);
            csz.A0i(r3);
            LDK ldk = new LDK();
            ldk.A0A = ldy;
            ldk.A03 = fbUserSession;
            ldk.A07 = aiThreadIdentifier;
            ldk.A08 = r7;
            ldk.A02 = r6;
            ldk.A09 = r3;
            ldk.A01 = savedStateHandleCreateSavedStateHandle;
            ldk.A05 = 1DJ.A01(fbUserSession, 131296);
            ldk.A06 = 1DJ.A01(fbUserSession, 131298);
            ldk.A04 = 1DJ.A01(fbUserSession, 100313);
            AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) 19I.A0F(ldk.A05);
            if (aiThreadIdentifier.A00()) {
                strValueOf = String.valueOf(aiThreadIdentifier.A01);
            } else {
                strValueOf = String.valueOf(aiThreadIdentifier.A00.A02);
            }
            C2495Ld6 c2495Ld6A00 = aiBotImmersiveRepository.A03.A00(strValueOf);
            if (c2495Ld6A00 != null) {
                QJa qJa = QJa.A00;
                C3910M4a c3910M4a = C3910M4a.A00;
                Integer num = 0Rv.A01;
                6VF r8 = 6VF.A04;
                LinkedHashMap linkedHashMapA13 = 18k.A13();
                LinkedHashMap linkedHashMapA14 = 18k.A13();
                C5112MhC c5112MhC = new C5112MhC(C4038M9j.A00, qJa);
                C5338Mmi c5338Mmi = new C5338Mmi();
                C5338Mmi.A08(c3910M4a, c5338Mmi, qJa);
                c5338Mmi.A0a = zA1S;
                c5338Mmi.A01 = null;
                c5338Mmi.A0F = num;
                c5338Mmi.A0A = null;
                c5338Mmi.A0X = false;
                c5338Mmi.A0L = null;
                C5338Mmi.A09(c5338Mmi, r8, linkedHashMapA13, linkedHashMapA14);
                c5338Mmi.A07 = null;
                c5338Mmi.A0D = c5112MhC;
                c5338Mmi.A05 = null;
                c5338Mmi.A06 = null;
                c5338Mmi.A09 = null;
                c5338Mmi.A0c = false;
                c5338Mmi.A0C = null;
                c5338Mmi.A03 = null;
                c5338Mmi.A04 = null;
                c5338Mmi.A0T = false;
                c5338Mmi.A0e = false;
                c5338Mmi.A0W = false;
                c5338Mmi.A02 = null;
                c5338Mmi.A0N = qJa;
                c5338Mmi.A0Q = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C5148Mhn c5148Mhn = new C5148Mhn(null, null, 1023, false, false, false);
                Lc4 lc4 = new Lc4();
                lc4.A01 = c2495Ld6A00;
                lc4.A05 = c5338Mmi;
                lc4.A02 = c5148Mhn;
                lc4.A03 = null;
                lc4.A07 = false;
                lc4.A04 = null;
                lc4.A09 = false;
                lc4.A00 = null;
                lc4.A08 = false;
                lc4.A06 = false;
                3Bf r0 = Dhh.A0y(lc4);
                ldk.A0D = r0;
                ldk.A0F = Dhg.A10((5Jf) null, r0);
                Integer num2 = 0Rv.A00;
                1hc r1 = 1wV.A00();
                ldk.A0B = r1;
                ldk.A0C = 1wG.A03(new Scg[]{1wd.A02(r1), new fvC(ldy.A0Z, 5)});
                abZ abz = abZ.A02;
                C2478Lcm c2478Lcm = new C2478Lcm();
                c2478Lcm.A01 = abz;
                c2478Lcm.A00 = null;
                c2478Lcm.A03 = null;
                c2478Lcm.A02 = null;
                c2478Lcm.A04 = null;
                ldk.A0E = Dhh.A0y(c2478Lcm);
                ldk.A00 = ProcessLifecycleOwner.newInstance;
                if (18k.A1Y(1B2.A09(), 36319785349299422L) && (str = LDK.A00(ldk).A0I) != null && str.length() != 0) {
                    1G9.A03(num2, 1Eu.A00, new NHX(ldk, str, null, 0), ViewModelKt.getViewModelScope(ldk));
                }
                1G9.A03(num2, 1Eu.A00, L8I.A0R(ldk, null, 7), ViewModelKt.getViewModelScope(ldk));
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ldk;
            }
            throw 001.A0P();
        }
        throw 18n.A0L(cls, "Unknown ViewModel class: ");
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }
}
