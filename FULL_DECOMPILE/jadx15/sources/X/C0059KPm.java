package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.mesetting.pendingchatssetting.PendingChatsSetting;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.List;

/* JADX INFO: renamed from: X.KPm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0059KPm implements InterfaceC0805Kpv {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public C0059KPm(int i, int i2, Object obj, Object obj2) {
        this.$t = i2;
        this.A02 = obj;
        this.A01 = obj2;
        this.A00 = i;
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        Jjg jjg;
        switch (this.$t) {
            case 0:
                ((Kn7) this.A02).EkD((IpI) this.A01, this.A00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                GOv gOv = (GOv) this.A02;
                gOv.A01.A0K((02y) this.A01, this.A00, gOv.A05);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ImmutableMap immutableMap = RegularImmutableMap.A03;
                G4u g4u = (G4u) this.A02;
                ContextualProfileLoggingData contextualProfileLoggingData = new ContextualProfileLoggingData(g4u.A1k().A0e, immutableMap, "", "user_list_item", false);
                Htp htp = (Htp) 190.A03(115005);
                FbUserSession fbUserSessionA1j = g4u.A1j();
                Htp.A00(g4u.requireContext(), g4u.getParentFragmentManager(), fbUserSessionA1j, (5KX) null, g4u.A1k().A0e, htp, ((C0280KYe) ((List) this.A01).get(this.A00)).A03, g4u.A1k().A10, (ParcelableSecondaryData) null, contextualProfileLoggingData, true);
                break;
            default:
                190.A03(115174);
                PendingChatsSetting pendingChatsSetting = (PendingChatsSetting) this.A02;
                FbUserSession fbUserSession = pendingChatsSetting.A03;
                K2T.A00(fbUserSession, "PendingChatsSetting");
                if (this.A00 > 0 && (jjg = pendingChatsSetting.A01) != null) {
                    ((Hqi) 19I.A0F(jjg.A01)).A01((2Hs) null, 2Hk.A07, fbUserSession, (1vG) this.A01);
                }
                Oqq oqqA5c = ((6C5) Hwa.A00((1gY) 19I.A0F(((3me) 190.A03(100336)).A00))).A00.A5c(18j.A00(2472));
                if (oqqA5c.A0B()) {
                    oqqA5c.A08("entry_point", "settings");
                    oqqA5c.A02();
                }
                19I.A0H(pendingChatsSetting.A05);
                pendingChatsSetting.A04.FtV(new MessageRequestsHomeFragment(), "message_requests_home_fragment");
                break;
        }
    }
}
