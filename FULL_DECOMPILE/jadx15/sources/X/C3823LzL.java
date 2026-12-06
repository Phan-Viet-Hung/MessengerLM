package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;

/* JADX INFO: renamed from: X.LzL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3823LzL extends 4xl implements 5Vz, 1oT {
    public static final String __redex_internal_original_name = "UgcAiBotPickerLeftNavFragment";
    public boolean A00;
    public FbUserSession A01;
    public final Hsu A02 = new Hsu((5fN) null);

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A1W(Bundle bundle) throws 0S4 {
        if (this.A01 == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        if (!18k.A1Y(1B2.A06(), 72339696082489019L)) {
            ((C1740LCl) ((4xl) this).A07.getValue()).A01();
        }
        ((4xl) this).A01 = new C5753Muz(this);
        02k.A00(1148587928);
    }

    public void A1e(Bundle bundle) {
        this.A01 = Fv8.A0E(this);
    }

    public 7HZ A1j() {
        AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver;
        7HZ r1 = super.A1j();
        if (r1 != null) {
            aiBotPickerEntryPointResolver = new AiBotPickerEntryPointResolver(r1, null);
        } else {
            Bundle bundle = ((Fragment) this).mArguments;
            if (bundle == null || (aiBotPickerEntryPointResolver = (AiBotPickerEntryPointResolver) bundle.getParcelable(4HV.A00(612))) == null) {
                return null;
            }
        }
        return aiBotPickerEntryPointResolver.A01;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public C3822LzK A1k(5KX r12, String str) throws 0S4 {
        AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver;
        String strA00 = 4HV.A00(1093);
        csz.A0f(str);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        0YG r3 = ((Fragment) this).mFragmentManager;
        csz.A0a(r3);
        7HZ r0 = super.A1j();
        if (r0 != null) {
            aiBotPickerEntryPointResolver = new AiBotPickerEntryPointResolver(r0, null);
        } else {
            Bundle bundle = ((Fragment) this).mArguments;
            aiBotPickerEntryPointResolver = bundle != null ? (AiBotPickerEntryPointResolver) bundle.getParcelable(4HV.A00(612)) : null;
        }
        return new C3822LzK(contextRequireContext, r3, fbUserSession, r12, aiBotPickerEntryPointResolver, ((4xl) this).A01, (C5334Mme) null, strA00, str);
    }

    public boolean A1l() {
        return this.A02.D2r();
    }

    public String AaE() {
        return __redex_internal_original_name;
    }

    public DrawerFolderKey BYQ() {
        return new AiHomeDrawerFolderKey(1CW.A08);
    }

    public void Fhm(5fN r2) {
        csz.A0n(r2);
        this.A02.A00 = r2;
    }
}
