package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.settings.mesettings.surface.MessengerMePreferenceActivity;
import com.facebook.messaging.storagemanagement.threadmanager.fragment.ThreadManagerSeeAllFragment;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.CustomLinearLayout;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRQ implements 53F {
    public final int $t;
    public final Object A00;

    public KRQ(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void F3M() throws 0S4 {
        switch (this.$t) {
            case 0:
                I1J i1j = (I1J) this.A00;
                i1j.A0G = 18m.A0H();
                I1J.A0D(i1j, true);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                DeletionFlowFragment deletionFlowFragment = (DeletionFlowFragment) this.A00;
                MigColorScheme migColorSchemeA0H = 18m.A0H();
                MigColorScheme migColorScheme = deletionFlowFragment.A07;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorSchemeA0H)) {
                        return;
                    }
                    deletionFlowFragment.A07 = migColorSchemeA0H;
                    DeletionFlowFragment.A02(deletionFlowFragment);
                    return;
                }
                Fv3.A1B();
                break;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MessengerMePreferenceActivity messengerMePreferenceActivity = (MessengerMePreferenceActivity) this.A00;
                MigColorScheme migColorSchemeA0H2 = 18m.A0H();
                0Jy r0 = messengerMePreferenceActivity.A04;
                if (r0 == null) {
                    throw 001.A0P();
                }
                r0.get();
                if (messengerMePreferenceActivity.A01 == null) {
                    18k.A1I();
                } else {
                    I18 i18 = messengerMePreferenceActivity.A03;
                    if (i18 == null) {
                        csz.A0x("messengerMeLithoPreferenceFragment");
                    } else {
                        I18.A02(i18);
                        MessengerMePreferenceActivity.A1H(messengerMePreferenceActivity, migColorSchemeA0H2);
                        CustomLinearLayout customLinearLayout = messengerMePreferenceActivity.A05;
                        if (customLinearLayout != null) {
                            18n.A0s(customLinearLayout, migColorSchemeA0H2);
                            return;
                        }
                        csz.A0x("containerLayout");
                    }
                }
                break;
                break;
            case 3:
                18n.A0s(((FbFragmentActivity) this.A00).A2k(2131430136), 18m.A0H());
                return;
            case 4:
                ThreadManagerSeeAllFragment threadManagerSeeAllFragment = (ThreadManagerSeeAllFragment) this.A00;
                MigColorScheme migColorSchemeA0H3 = 18m.A0H();
                MigColorScheme migColorScheme2 = threadManagerSeeAllFragment.A04;
                if (migColorScheme2 != null) {
                    if (migColorScheme2.equals(migColorSchemeA0H3)) {
                        return;
                    }
                    threadManagerSeeAllFragment.A04 = migColorSchemeA0H3;
                    ThreadManagerSeeAllFragment.A01(threadManagerSeeAllFragment);
                    return;
                }
                Fv3.A1B();
                break;
                break;
            default:
                MessageRequestsHomeFragment messageRequestsHomeFragment = (MessageRequestsHomeFragment) this.A00;
                MigColorScheme migColorSchemeA0H4 = 18m.A0H();
                MigColorScheme migColorScheme3 = messageRequestsHomeFragment.A08;
                if (migColorScheme3 != null) {
                    if (migColorScheme3.equals(migColorSchemeA0H4)) {
                        return;
                    }
                    messageRequestsHomeFragment.A08 = migColorSchemeA0H4;
                    MessageRequestsHomeFragment.A06(messageRequestsHomeFragment);
                    MessageRequestsHomeFragment.A05(messageRequestsHomeFragment);
                    return;
                }
                Fv3.A1B();
                break;
                break;
        }
        throw 0S4.createAndThrow();
    }
}
