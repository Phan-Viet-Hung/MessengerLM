package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aiagent.plugins.core.threadsettings.clickhandler.HatchManageSubscriptionClickHandler;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aiinitiatedmessaging.businessassistant.clickhandler.ThreadSettingsBusinessAssistantProactiveMessagingClickHandler;
import com.facebook.messaging.aibot.plugins.core.threadsettings.airemix.clickhandler.ThreadSettingsAiCharacterRemixClickHandler;
import com.facebook.messaging.aibot.plugins.core.threadsettings.datausagerow.clickhandler.ThreadSettingsAiBotDataUsageClickHandler;
import com.facebook.messaging.aibot.plugins.core.threadsettings.disclaimerrow.clickhandler.ThreadSettingsAiBotDisclaimerClickHandler;
import com.facebook.messaging.aibot.plugins.core.threadsettings.metaaiapprow.clickhandler.ThreadSettingsMetaAiAppClickHandler;
import com.facebook.messaging.aibot.plugins.core.threadsettings.metaaiglassesrow.clickhandler.ThreadSettingsMetaAiGlassesClickHandler;
import com.facebook.messaging.aibot.plugins.core.threadsettings.topicsubscriptions.clickhandler.ThreadSettingsTopicSubscriptionsClickHandler;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.messaging.homebase.plugins.threadsettings.row.clickhandler.HomebaseThreadSettingsRowClickHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsclickhandler.groupkeys.ThreadSettingsGroupKeysClickHandler;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.threadsettingsclickhandler.ThreadSettingsFeedbackAndReportingClickHandler;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsclickhandler.blockgroupmember.ThreadSettingsBlockGroupMemberClickHandler;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* JADX INFO: renamed from: X.KWr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0241KWr implements InterfaceC0714KoR {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C0241KWr(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // X.InterfaceC0714KoR
    public final void onClick(View view) {
        LiveData liveDataApj;
        KBh kBi;
        String str;
        String str2;
        boolean z;
        String str3;
        boolean z2;
        Uri uriA05;
        switch (this.$t) {
            case 0:
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                String strA0k = 18m.A0k(1B2.A06(), 72906412720521832L);
                if (strA0k.length() <= 0 || !XgT.A00.A0C(((HatchManageSubscriptionClickHandler) this.A01).A00, fbUserSession, 6WG.A0r, (Integer) null, strA0k, (String) null, (String) null, (String) null)) {
                    String strA0k2 = 18m.A0k(1B2.A06(), 72906412720587369L);
                    if (strA0k2.length() == 0) {
                        strA0k2 = 18j.A00(1482);
                    }
                    if (strA0k2.length() == 0 || (uriA05 = 09E.A05(0SF.A0b("https://", strA0k2))) == null) {
                        return;
                    }
                    HatchManageSubscriptionClickHandler hatchManageSubscriptionClickHandler = (HatchManageSubscriptionClickHandler) this.A01;
                    ((MessengerBrowserLauncher) 19I.A0F(hatchManageSubscriptionClickHandler.A01)).A0J(hatchManageSubscriptionClickHandler.A00, uriA05, fbUserSession, 4uX.A11, Hso.A00);
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(view);
                5zE r2 = (5zE) 190.A03(131078);
                ThreadSettingsBusinessAssistantProactiveMessagingClickHandler threadSettingsBusinessAssistantProactiveMessagingClickHandler = (ThreadSettingsBusinessAssistantProactiveMessagingClickHandler) this.A01;
                FbUserSession fbUserSession2 = threadSettingsBusinessAssistantProactiveMessagingClickHandler.A00;
                ThreadKey threadKey = threadSettingsBusinessAssistantProactiveMessagingClickHandler.A01;
                r2.A0q(fbUserSession2, threadKey, "business_assistant_proactive_thread_settings_row");
                Iq4 iq4 = (Iq4) ((HeterogeneousMap) this.A00).A06(Iq4.A02);
                if (iq4 != null) {
                    str3 = iq4.A00;
                    z2 = iq4.A01;
                } else {
                    str3 = null;
                    z2 = true;
                }
                J3o.A01(2C2.A00(view), threadKey, str3, z2, true);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0q(view, 0);
                Iq4 iq5 = (Iq4) ((HeterogeneousMap) this.A00).A06(Iq4.A02);
                if (iq5 != null) {
                    str2 = iq5.A00;
                    z = iq5.A01;
                } else {
                    str2 = null;
                    z = true;
                }
                J3o.A01(2C2.A00(view), (ThreadKey) this.A01, str2, z, false);
                return;
            case 3:
                csz.A0n(view);
                IqD iqD = (IqD) ((HeterogeneousMap) this.A00).A06(IqD.A03);
                Long l = null;
                if (iqD != null) {
                    str = iqD.A01;
                    l = iqD.A00;
                } else {
                    str = null;
                }
                190.A03(100298);
                FbUserSession fbUserSession3 = ((ThreadSettingsAiCharacterRemixClickHandler) this.A01).A00;
                long jA05 = 18n.A05(l);
                2Or r1 = Fv7.A0G(fbUserSession3);
                if (0K2.A00(r1)) {
                    Fv8.A1G(r1, "thread_details_remix_button_clicked", jA05);
                    r1.EAs();
                }
                G5W.A02(7HZ.A09, 2C2.A00(view), str, String.valueOf(l));
                return;
            case 4:
                ThreadSettingsAiBotDataUsageClickHandler threadSettingsAiBotDataUsageClickHandler = (ThreadSettingsAiBotDataUsageClickHandler) this.A01;
                threadSettingsAiBotDataUsageClickHandler.A01.A05(threadSettingsAiBotDataUsageClickHandler.A00, 4HW.A0G(18j.A00(4)), (FbUserSession) this.A00, MessengerInAppBrowserLaunchParam.A0I.A04);
                return;
            case 5:
                ThreadSettingsAiBotDisclaimerClickHandler threadSettingsAiBotDisclaimerClickHandler = (ThreadSettingsAiBotDisclaimerClickHandler) this.A01;
                6jQ r4 = (6jQ) 19I.A0F(threadSettingsAiBotDisclaimerClickHandler.A02);
                FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                Context context = threadSettingsAiBotDisclaimerClickHandler.A00;
                19I.A0H(threadSettingsAiBotDisclaimerClickHandler.A01);
                r4.A05(context, 4HW.A0G(18j.A00(4)), fbUserSession4, MessengerInAppBrowserLaunchParam.A0I.A04);
                return;
            case 6:
                Context context2 = ((ThreadSettingsMetaAiAppClickHandler) this.A01).A00;
                Object obj = this.A00;
                Integer num = 0Rv.A00;
                String strA00 = 4HV.A00(94);
                csz.A0n(context2);
                new KAX(context2, num, obj, strA00, 0).onClick((View) null);
                return;
            case 7:
                ThreadSettingsMetaAiGlassesClickHandler threadSettingsMetaAiGlassesClickHandler = (ThreadSettingsMetaAiGlassesClickHandler) this.A01;
                FbUserSession fbUserSession5 = (FbUserSession) this.A00;
                2Or r3 = 7Br.A0J(4ac.A00(fbUserSession5).A5Z("wearable_growth_events"), 301);
                if (0K2.A00(r3)) {
                    r3.A0F("event_name", "messenger_meta_ai_info_page_click");
                    r3.A0H("interaction");
                    r3.EAs();
                }
                Fv7.A0n().A0H(threadSettingsMetaAiGlassesClickHandler.A00, 09E.A04(18m.A0k(1B2.A09(), 36883495511393739L)), fbUserSession5, 4uX.A11);
                return;
            case 8:
                csz.A0q(view, 0);
                FbUserSession fbUserSession6 = (FbUserSession) this.A00;
                if (fbUserSession6 instanceof InterfaceC6707NSb) {
                    ThreadSettingsTopicSubscriptionsClickHandler threadSettingsTopicSubscriptionsClickHandler = (ThreadSettingsTopicSubscriptionsClickHandler) this.A01;
                    ThreadKey threadKey2 = threadSettingsTopicSubscriptionsClickHandler.A03;
                    C5227Mk6.A01(new C5227Mk6(7HZ.A0y, fbUserSession6, 18m.A0j(threadKey2), threadKey2.A1G()), null, null, null, null, 2, 0);
                    ((5LF) 19I.A0F(threadSettingsTopicSubscriptionsClickHandler.A02)).A0P(threadSettingsTopicSubscriptionsClickHandler.A00, threadSettingsTopicSubscriptionsClickHandler.A01, 7HZ.A0w, fbUserSession6, threadKey2, B5K.A0N, (Integer) null, HqK.A06(11), HqK.A06(12), new L89(27, fbUserSession6, threadSettingsTopicSubscriptionsClickHandler, view), 18k.A1Y(1B2.A06(), 72343149233648993L));
                    return;
                }
                return;
            case 9:
                XeK xeK = XeK.A04;
                FbUserSession fbUserSession7 = (FbUserSession) this.A00;
                HomebaseThreadSettingsRowClickHandler homebaseThreadSettingsRowClickHandler = (HomebaseThreadSettingsRowClickHandler) this.A01;
                long jA12 = homebaseThreadSettingsRowClickHandler.A00.A12();
                Long lValueOf = Long.valueOf(jA12);
                if (jA12 <= 0) {
                    lValueOf = null;
                }
                xeK.A03(fbUserSession7, JYv.A00(lValueOf, "click"));
                homebaseThreadSettingsRowClickHandler.A01.FJB(29);
                return;
            case 10:
                ThreadSettingsGroupKeysClickHandler threadSettingsGroupKeysClickHandler = (ThreadSettingsGroupKeysClickHandler) this.A01;
                ThreadKey threadKey3 = threadSettingsGroupKeysClickHandler.A00;
                FbUserSession fbUserSession8 = (FbUserSession) this.A00;
                liveDataApj = ((Q6D) 1DJ.A04(fbUserSession8, 65627)).Apj(fbUserSession8, threadKey3);
                kBi = KBh.A00(liveDataApj, threadSettingsGroupKeysClickHandler, 40);
                break;
            case 11:
                FbUserSession fbUserSession9 = (FbUserSession) this.A00;
                Q6D q6d = (Q6D) 1DJ.A04(fbUserSession9, 65627);
                ThreadSettingsFeedbackAndReportingClickHandler threadSettingsFeedbackAndReportingClickHandler = (ThreadSettingsFeedbackAndReportingClickHandler) this.A01;
                liveDataApj = q6d.Apj(fbUserSession9, threadSettingsFeedbackAndReportingClickHandler.A02);
                kBi = new KBi(20, liveDataApj, fbUserSession9, threadSettingsFeedbackAndReportingClickHandler);
                break;
            case 12:
                ThreadSettingsBlockGroupMemberClickHandler threadSettingsBlockGroupMemberClickHandler = (ThreadSettingsBlockGroupMemberClickHandler) this.A01;
                FbUserSession fbUserSession10 = (FbUserSession) this.A00;
                liveDataApj = ((Q6D) 1DJ.A06(fbUserSession10, 65627)).Apj(fbUserSession10, threadSettingsBlockGroupMemberClickHandler.A02);
                kBi = new KBi(22, liveDataApj, fbUserSession10, threadSettingsBlockGroupMemberClickHandler);
                break;
            default:
                return;
        }
        liveDataApj.observeForever(kBi);
    }
}
