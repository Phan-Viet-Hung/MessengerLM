package X;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.aiagent.plugins.core.threadsettings.clickhandler.disconnect.HatchDisconnectClickHandler;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aistudio.clickhandler.ThreadSettingsAiStudioClickHandler;
import com.facebook.messaging.business.ads.leadgen.plugins.messenger.threadsettingsrow.privacypolicy.clickhandler.MessengerThreadSettingsPagePrivacyPolicyClickHandler;
import com.facebook.messaging.messengerkids.plugins.core.threadsettingsrow.clickhandler.ParentalControlsRowClickHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* JADX INFO: renamed from: X.KWs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0242KWs implements InterfaceC0714KoR {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C0242KWs(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e4 A[PHI: r3
      0x00e4: PHI (r3v4 java.lang.String) = (r3v3 java.lang.String), (r3v6 java.lang.String) binds: [B:35:0x00e1, B:23:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x00c5, please report this as an issue */
    @Override // X.InterfaceC0714KoR
    public final void onClick(View view) {
        Long l;
        User user;
        String str;
        7HZ r8;
        String strA0p;
        JGj jGj;
        HoA hoAA01;
        Long l2;
        String str2;
        switch (this.$t) {
            case 0:
                Ipp ipp = (Ipp) ((HeterogeneousMap) this.A01).A06(Ipp.A01);
                if (ipp == null || (str2 = ipp.A00) == null) {
                    return;
                }
                HatchDisconnectClickHandler hatchDisconnectClickHandler = (HatchDisconnectClickHandler) this.A02;
                Object obj = this.A00;
                if (hatchDisconnectClickHandler.A03.get() || !hatchDisconnectClickHandler.A02.compareAndSet(false, true)) {
                    return;
                }
                String strA0i = HqB.A0i(str2);
                MigColorScheme migColorSchemeA0H = 18m.A0H();
                190.A03(82008);
                Context context = hatchDisconnectClickHandler.A00;
                HvU hvUA03 = 7lj.A03(context, migColorSchemeA0H);
                HqD.A11(context, hvUA03, strA0i, 2132018374);
                hvUA03.A0C(4HW.A0x(context, strA0i, 2132018373));
                hvUA03.A0F((DialogInterface.OnClickListener) null, 2132018371);
                K88.A00(hvUA03, obj, hatchDisconnectClickHandler, 1, 2132018372);
                Vw9 vw9A0K = hvUA03.A0K();
                vw9A0K.setOnShowListener(new K8F(migColorSchemeA0H, vw9A0K, 1));
                vw9A0K.setOnDismissListener(new K8C(hatchDisconnectClickHandler, 0));
                vw9A0K.show();
                return;
            case TonePalette.NEUTRAL /* 1 */:
                IqD iqD = (IqD) ((HeterogeneousMap) this.A01).A06(IqD.A03);
                1y8 r2 = 4HX.A0M();
                190.A03(100295);
                ThreadSettingsAiStudioClickHandler threadSettingsAiStudioClickHandler = (ThreadSettingsAiStudioClickHandler) this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                ThreadKey threadKey = threadSettingsAiStudioClickHandler.A02;
                if (r2.A0s(fbUserSession, threadKey)) {
                    r8 = 7HZ.A0n;
                } else {
                    r8 = r2.A10(fbUserSession, threadKey, true) ? 7HZ.A0X : 7HZ.A0y;
                }
                if (iqD == null || (l2 = iqD.A00) == null) {
                    strA0p = null;
                    if (iqD == null) {
                        jGj = JGj.A01;
                    }
                    HqE.A0z(r8, jGj, 1Nf.A00(fbUserSession), 18j.A00(891), strA0p);
                    hoAA01 = 5Mb.A01(fbUserSession);
                    if (hoAA01 != null) {
                        Context context2 = threadSettingsAiStudioClickHandler.A00;
                        0YG r7 = threadSettingsAiStudioClickHandler.A01;
                        csz.A0q(context2, 0);
                        hoAA01.E8T(context2, r7, r8, fbUserSession, (5KX) null, true, !1WZ.A00(context2) || 1yw.A00(context2));
                        return;
                    }
                    return;
                }
                strA0p = 18l.A0p(l2);
                if (iqD.A02) {
                    jGj = JGj.A02;
                } else {
                    jGj = JGj.A01;
                }
                HqE.A0z(r8, jGj, 1Nf.A00(fbUserSession), 18j.A00(891), strA0p);
                hoAA01 = 5Mb.A01(fbUserSession);
                if (hoAA01 != null) {
                    Context context3 = threadSettingsAiStudioClickHandler.A00;
                    0YG r9 = threadSettingsAiStudioClickHandler.A01;
                    csz.A0q(context3, 0);
                    hoAA01.E8T(context3, r9, r8, fbUserSession, (5KX) null, true, !1WZ.A00(context3) || 1yw.A00(context3));
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(view);
                IqD iqD2 = (IqD) ((HeterogeneousMap) this.A01).A06(IqD.A03);
                String str3 = null;
                if (iqD2 != null) {
                    l = iqD2.A00;
                    str3 = iqD2.A01;
                } else {
                    l = null;
                }
                190.A03(100297);
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                long jA05 = 18n.A05(l);
                2Or r1 = 2Or.A04(1Nf.A00(fbUserSession2));
                if (0K2.A00(r1)) {
                    Fv8.A1G(r1, "thread_details_ai_insights_clicked", jA05);
                    r1.EAs();
                }
                GfY.A01(2C2.A00(view), (ThreadKey) this.A02, String.valueOf(l), str3);
                return;
            case 3:
                Ipq ipq = (Ipq) ((HeterogeneousMap) this.A01).A06(Ipq.A01);
                if (ipq == null || (str = ipq.A00) == null) {
                    return;
                }
                Uri uriA04 = null;
                try {
                    uriA04 = 09E.A04(str);
                    break;
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 != null) {
                    ((9F4) 195.A02(149541)).A0I(((MessengerThreadSettingsPagePrivacyPolicyClickHandler) this.A02).A00, uriA04, (FbUserSession) this.A00, "MessengerThreadSettingsPagePrivacyPolicyClickHandler.getClickHandler");
                    return;
                }
                return;
            case 4:
                Ipr ipr = (Ipr) ((HeterogeneousMap) this.A01).A06(Ipr.A01);
                if (ipr == null || (user = ipr.A00) == null) {
                    return;
                }
                ParentalControlsRowClickHandler parentalControlsRowClickHandler = (ParentalControlsRowClickHandler) this.A02;
                19I.A0H(parentalControlsRowClickHandler.A01);
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                Context context4 = parentalControlsRowClickHandler.A00;
                csz.A0o(context4);
                JxO.A00(context4, 4HW.A0G(StringFormatUtil.formatStrLocaleSafe(7Bq.A00(114), user.A18, "MESSENGER_THREAD_SETTINGS")), fbUserSession3);
                return;
            default:
                return;
        }
    }
}
