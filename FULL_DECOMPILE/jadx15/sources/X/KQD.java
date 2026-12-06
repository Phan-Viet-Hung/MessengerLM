package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.homebase.data.HomebaseHousehold;
import com.facebook.messaging.homebase.plugins.threadsettings.row.HomebaseThreadSettingsRow;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQD implements DYq {
    public final /* synthetic */ JzF A00;
    public final /* synthetic */ HomebaseThreadSettingsRow A01;
    public final /* synthetic */ boolean A02;

    public KQD(JzF jzF, HomebaseThreadSettingsRow homebaseThreadSettingsRow, boolean z) {
        this.A02 = z;
        this.A00 = jzF;
        this.A01 = homebaseThreadSettingsRow;
    }

    public void Ejq() {
    }

    public void FGh() {
        List listSingletonList;
        String strValueOf;
        if (this.A02) {
            JzF jzF = this.A00;
            HomebaseThreadSettingsRow homebaseThreadSettingsRow = this.A01;
            FbUserSessionImpl fbUserSessionImpl = homebaseThreadSettingsRow.A01;
            csz.A0q(fbUserSessionImpl, 0);
            if (!jzF.A00) {
                jzF.A00 = true;
                0MK r7 = jzF.A02.A00;
                FbSharedPreferences fbSharedPreferencesA0b = 18k.A0b(r7);
                1Dn r6 = JzF.A03;
                String str = fbUserSessionImpl.A00;
                int iBzP = fbSharedPreferencesA0b.BzP(1Dn.A02(r6, str), 0);
                if (iBzP < Integer.MAX_VALUE) {
                    18l.A1L(18n.A0D(r7), 1Dn.A02(r6, str), iBzP);
                }
                XeK xeK = XeK.A04;
                long jA12 = homebaseThreadSettingsRow.A02.A12();
                Long lValueOf = Long.valueOf(jA12);
                if (jA12 > 0) {
                    long jLongValue = lValueOf.longValue();
                    strValueOf = String.valueOf(jLongValue);
                    listSingletonList = Collections.singletonList(Long.valueOf(jLongValue));
                } else {
                    listSingletonList = null;
                    strValueOf = null;
                }
                xeK.A03(fbUserSessionImpl, new XKp((HomebaseHousehold) null, "impression", "create_homebase_new_badge", "badge", "thread_settings", "thread", (String) null, (String) null, strValueOf, "THREAD", "system", "user", listSingletonList, 4NS.A0N()));
            }
        }
        JzF jzF2 = this.A00;
        if (jzF2.A01) {
            return;
        }
        jzF2.A01 = true;
        XeK xeK2 = XeK.A04;
        HomebaseThreadSettingsRow homebaseThreadSettingsRow2 = this.A01;
        FbUserSession fbUserSession = homebaseThreadSettingsRow2.A01;
        long jA13 = homebaseThreadSettingsRow2.A02.A12();
        xeK2.A03(fbUserSession, JYv.A00(jA13 > 0 ? Long.valueOf(jA13) : null, "impression"));
    }
}
