package X;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.hatchkit.setup.container.MuseSignupSheetDismissal;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NPk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6639NPk extends Vuw implements 1X4 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6639NPk(int i) {
        super(5);
        this.$t = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        switch (this.$t) {
            case 0:
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                Function0 function0 = (Function0) obj5;
                18n.A1B(fragmentActivity, obj2, obj3, obj4);
                csz.A0h(function0);
                0YG r2 = 18k.A0N(fragmentActivity);
                Fragment fragmentA0a = r2.A0a("fx_muse_signup_root");
                if (fragmentA0a != null) {
                    08j r0 = new 08j(r2);
                    r0.A0K(fragmentA0a);
                    r0.A09();
                }
                MuseSignupSheetDismissal museSignupSheetDismissal = new MuseSignupSheetDismissal();
                museSignupSheetDismissal.A05 = "fx_muse_signup_root";
                museSignupSheetDismissal.A06 = function0;
                Application application = fragmentActivity.getApplication();
                museSignupSheetDismissal.A01 = application;
                museSignupSheetDismissal.A04 = fragmentActivity.getClass();
                museSignupSheetDismissal.A00 = fragmentActivity.getTaskId();
                museSignupSheetDismissal.A03 = new Hsr(museSignupSheetDismissal, 2);
                0YG r3 = fragmentActivity.DCY();
                r3.A1J(museSignupSheetDismissal.A03, false);
                museSignupSheetDismissal.A02 = r3;
                application.registerActivityLifecycleCallbacks(museSignupSheetDismissal);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                try {
                    Y0H.A00.invoke(fragmentActivity, obj2, obj3, obj4);
                    return museSignupSheetDismissal;
                } catch (RuntimeException e) {
                    museSignupSheetDismissal.close();
                    throw e;
                }
            case TonePalette.NEUTRAL /* 1 */:
                HqD.A1O(obj, obj2);
                HqD.A1O(obj3, obj4);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj5 = obj2;
                break;
            default:
                return null;
        }
        Dhg.A1I(obj5);
        return Unit.INSTANCE;
    }
}
