package X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.aibot.launcher.activity.AiStudioCreationFragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MQP {
    public String A00;

    public void A00() {
        C3822LzK c3822LzK = (C3822LzK) this;
        AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c3822LzK.A05;
        7HZ r1 = aiBotPickerEntryPointResolver != null ? aiBotPickerEntryPointResolver.A01 : null;
        if (r1 == 7HZ.A0Y || r1 == 7HZ.A0c || ((r1 == 7HZ.A0B || r1 == 7HZ.A0d || r1 == 7HZ.A0Z) && 18k.A1Y(18l.A0M(c3822LzK.A02), 72339696083078848L))) {
            InterfaceC6723NSr interfaceC6723NSr = c3822LzK.A06;
            if (interfaceC6723NSr != null) {
                interfaceC6723NSr.onBackPressed();
                return;
            }
            return;
        }
        5KX r2 = c3822LzK.A03;
        if (r2.E4M()) {
            r2.FUk(c3822LzK.A09);
        }
    }

    public void A01(long j, String str, String str2) {
        C3822LzK c3822LzK = (C3822LzK) this;
        String strA00 = ((2gE) 190.A03(114829)).A00(c3822LzK.A00);
        csz.A0p(strA00);
        ThreadKey threadKeyA0R = ThreadKey.A0R(j, Long.parseLong(strA00));
        6iP r1 = c3822LzK.A07;
        AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c3822LzK.A05;
        r1.A01(aiBotPickerEntryPointResolver != null ? aiBotPickerEntryPointResolver.A01 : null, threadKeyA0R, (Long) null, str, str2);
    }

    public void A02(7HZ r7) {
        5xj r1;
        C3822LzK c3822LzK = (C3822LzK) this;
        Fragment fragmentA0a = c3822LzK.A01.A0a(c3822LzK.A09);
        if (fragmentA0a == null || (r1 = c3822LzK.A08) == null) {
            HoA hoA = c3822LzK.A08;
            if (hoA != null) {
                hoA.E8y(c3822LzK.A00, r7, c3822LzK.A02);
                return;
            }
            return;
        }
        FbUserSession fbUserSession = c3822LzK.A02;
        Context context = c3822LzK.A00;
        csz.A0n(fbUserSession);
        csz.A0o(context);
        5xj.A01(r1);
        if (18k.A1Y(1B2.A06(), 72340035382285127L)) {
            08t r2 = 4HX.A0T();
            Intent intent = new Intent(context, (Class<?>) AiStudioCreationFragmentActivity.class);
            intent.putExtra(4HV.A00(197), (Serializable) r7);
            r2.A06().A0C(intent, fragmentA0a, 35986);
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof MQP) && csz.areEqual(this.A00, ((MQP) obj).A00);
        }
        return true;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
