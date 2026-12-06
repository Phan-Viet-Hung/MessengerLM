package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedcontent.plugins.core.threadsettingsrow.ThreadSettingsSharedContentRow;

/* JADX INFO: renamed from: X.KOj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0030KOj implements InterfaceC0682Knv {
    public final /* synthetic */ ThreadSettingsSharedContentRow A00;

    public C0030KOj(ThreadSettingsSharedContentRow threadSettingsSharedContentRow) {
        this.A00 = threadSettingsSharedContentRow;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC0682Knv
    public final void EdE(String str, Integer num, int i) throws 0Up {
        String str2;
        4uX r6;
        boolean zA1S = 18m.A1S(str, num);
        Uri uriA04 = null;
        try {
            uriA04 = 09E.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        ThreadSettingsSharedContentRow threadSettingsSharedContentRow = this.A00;
        if (uriA04 == null) {
            0sS.A0F("ThreadSettingsSharedContentRow", "Dropped Facebook preview tap: unparseable URL");
            return;
        }
        K5N k5n = threadSettingsSharedContentRow.A0A;
        FbUserSession fbUserSession = threadSettingsSharedContentRow.A02;
        k5n.A09(fbUserSession);
        K5Z k5z = threadSettingsSharedContentRow.A0C;
        JGK jgk = JGK.A2L;
        Integer numValueOf = Integer.valueOf(i);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            str2 = "fb_post";
        } else {
            if (iIntValue != zA1S) {
                throw 18k.A1A();
            }
            str2 = "fb_reel";
        }
        k5z.A07(fbUserSession, jgk, numValueOf, "thread_settings_row", str2);
        ThreadKey threadKey = threadSettingsSharedContentRow.A08;
        if (threadKey.A1G()) {
            r6 = 4uX.A0j;
        } else {
            r6 = (threadKey.A1t() || threadKey.A1J()) ? 4uX.A11 : 4uX.A1K;
        }
        CyU cyU = (CyU) 19I.A0F(threadSettingsSharedContentRow.A03);
        Context context = threadSettingsSharedContentRow.A00;
        FbUserSession fbUserSession2 = threadSettingsSharedContentRow.A02;
        if (cyU.A01(context, uriA04, fbUserSession2, 6ad.A00(r6))) {
            return;
        }
        ((9F4) 19I.A0F(threadSettingsSharedContentRow.A04)).A0H(context, uriA04, fbUserSession2, r6);
    }
}
