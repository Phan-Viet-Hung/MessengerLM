package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.aibot.plugins.core.threadsettings.metaonepremium.ThreadSettingsMetaOnePremiumRow;
import com.facebook.messaging.customthreads.plugins.core.chatfont.threadsettingsrow.ThreadSettingsChatFontRow;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.messageexpiration.ThreadSettingsMessageExpirationRow;
import com.facebook.prefs.shared.FbSharedPreferences;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQB implements DYq {
    public final int $t;
    public final Object A00;

    public KQB(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void Ejq() {
    }

    public void FGh() {
        C5305Mm2 c5305Mm2;
        String strA00;
        Function0 function0;
        EPj ePj;
        switch (this.$t) {
            case 0:
                K1K.A00(86s.A03, EIw.A04, 86t.A02, 8KE.A01, new K1K(((ThreadSettingsMetaOnePremiumRow) this.A00).A01), (java.util.Map) null);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                Jky jky = ((ThreadSettingsChatFontRow) this.A00).A02;
                if (18m.A1b(jky.A00) || (ePj = (EPj) jky.A01.invoke()) == null) {
                    return;
                }
                ePj.A03(Jky.A03);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ThreadSettingsMessageExpirationRow threadSettingsMessageExpirationRow = (ThreadSettingsMessageExpirationRow) this.A00;
                if (ThreadSettingsMessageExpirationRow.A00(threadSettingsMessageExpirationRow)) {
                    8Hl r4 = (8Hl) 19I.A0F(threadSettingsMessageExpirationRow.A03);
                    FbUserSessionImpl fbUserSessionImpl = threadSettingsMessageExpirationRow.A01;
                    csz.A0q(fbUserSessionImpl, 0);
                    0MK r7 = r4.A01.A00;
                    FbSharedPreferences fbSharedPreferencesA0b = 18k.A0b(r7);
                    String str = fbUserSessionImpl.A00;
                    1Dn r5 = AOy.A08;
                    long jA06 = 18m.A06(fbSharedPreferencesA0b, 1Dn.A02(r5, str));
                    long jC7l = 1B2.A09().C7l(1Dr.A0A, 36594787813755108L);
                    long jA00 = 19I.A00(r4.A00);
                    if (jA00 - jA06 > jC7l * 1000) {
                        FbSharedPreferences fbSharedPreferencesA0b2 = 18k.A0b(r7);
                        1Dn r1 = AOy.A07;
                        int iBzP = fbSharedPreferencesA0b2.BzP(1Dn.A02(r1, str), 0);
                        5jn r6 = 18n.A0D(r7);
                        r6.FOt(1Dn.A02(r1, str), iBzP + 1);
                        r6.FOv(1Dn.A02(r5, str), jA00);
                        r6.commit();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                c5305Mm2 = (C5305Mm2) this.A00;
                strA00 = AbstractC1599L6s.A00(227);
                break;
            case 4:
                c5305Mm2 = (C5305Mm2) this.A00;
                strA00 = "upcoming_moments";
                break;
            case 5:
                function0 = (Function0) this.A00;
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            case 6:
                FbUserSession fbUserSession = ((Pde) this.A00).A06;
                P6U p6u = (P6U) 18l.A0a(516);
                if (p6u != null) {
                    p6u.A01.invoke(fbUserSession);
                    return;
                }
                return;
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return;
        }
        c5305Mm2.A04(strA00, 4NS.A0N());
    }
}
