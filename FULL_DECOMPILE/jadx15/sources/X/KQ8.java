package X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.TwoStatePreference;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.about.MessengerAboutLicenseActivity;
import com.facebook.messaging.about.deactivate.DeactivateMessengerActivity;
import com.facebook.messaging.accessibility.settingsurface.ColorFilterSettingActivity;
import com.facebook.messaging.accessibility.settingsurface.motionreduction.MotionReductionSettingActivity;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.endtoendchats.PrivacySettingsEndToEndChats;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.readreceiptcontrol.PrivacySettingsReadReceiptControlRow;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.securityalerts.PrivacySettingsSecurityAlertsRow;
import com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment;
import com.facebook.messaging.aibot.threading.chats.ChatActionMenuDialogFragment;
import com.facebook.messaging.aibot.threading.chats.MetaAiThreadingChatsViewModel;
import com.facebook.messaging.aibot.threading.chats.data.MetaAiThreadsDataRepository;
import com.facebook.messaging.aibot.threading.inbox.menu.MetaAiFolderActionMenuDialogFragment;
import com.facebook.messaging.aibot.threading.model.MetaAiThreadingChat;
import com.facebook.messaging.appicon.deeplink.ChangeAppIconDeeplinkActivity;
import com.facebook.messaging.apptheme.settingssurface.AppThemeSettingActivity;
import com.facebook.messaging.archivedchats.plugins.archivedchats.archivedchatsitem.ArchivedChatsSetting;
import com.facebook.messaging.avatar.avatarprofile.ui.ChangeProfilePictureBottomMenuFragment;
import com.facebook.messaging.business.agent.plugins.biim.settings.BizAISubscriptionSettings;
import com.facebook.messaging.business.bizrtc.pagertcsettings.PageRTCDisableCallingWarningBottomSheet;
import com.facebook.messaging.business.plugins.automations.mesettings.BusinessAutomationSettings;
import com.facebook.messaging.business.plugins.leadoutcomes.leadformsettings.LeadFormSettings;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.communitylistmanagement.dialogs.UnmuteAndUnhideCommunityDialogFragment;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.fragment.MuteCommunityNotificationDialogFragment;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.communityprofile.fragment.ChangeCommunityProfilePictureBottomMenuFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.addtostorybutton.AddToStoryButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.qrcodebutton.QrCodeButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.sharelinkbutton.ShareLinkButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.sharetofacebookbutton.ShareToFacebookButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.sharetoinstagrambutton.ShareToInstagramButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.sharetolinebutton.ShareToLineButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.sharetotelegrambutton.ShareToTelegramButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.sharetowhatsappbutton.ShareToWhatsappButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.chathostinviteentrypoint.ChatHostInviteEntryPointImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitynavigation.threadsettingsrow.CommunityNavigationThreadSettingsRow;
import com.facebook.messaging.earlyaccess.plugins.settings.mesettings.EarlyAccessSetting;
import com.facebook.messaging.earlyaccess.settingsui.EarlyAccessSettingActivity;
import com.facebook.messaging.encryptedbackups.minos.plugins.verifykeysinchat.privacysetting.VerifyKeysInChatPrivacySettingRow;
import com.facebook.messaging.familycenter.plugins.settings.impl.FamilyCenterSetting;
import com.facebook.messaging.graph.plugins.usercontrols.hidecontact.privacycontrols.HideContactPrivacyControlSettingsRow;
import com.facebook.messaging.internalsetting.plugins.mesettings.internalsetting.InternalSettingImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.globalblock.redesign.BlockPeopleActivityV2;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQ8 implements InterfaceC0805Kpv {
    public final int $t;
    public final Object A00;

    public KQ8(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static KQ8 A00(Object obj, int i) {
        return new KQ8(obj, i);
    }

    public static void A01(1i4 r8, ImmutableList.Builder builder, CharSequence charSequence, Object obj, int i) {
        builder.add(new GCG(r8, (Kn5) null, new KQ8(obj, i), charSequence, (CharSequence) null, 0Rv.A01, false));
    }

    public static void A02(98x r1, Object obj, int i) {
        r1.A05 = new KQ8(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:149:0x040e  */
    /* JADX WARN: Code duplicated, block: B:152:0x042c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0442  */
    /* JADX WARN: Code duplicated, block: B:170:0x0486  */
    /* JADX WARN: Code duplicated, block: B:173:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:187:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:190:0x0504  */
    /* JADX WARN: Code duplicated, block: B:192:0x050e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0554  */
    /* JADX WARN: Code duplicated, block: B:210:0x0574  */
    /* JADX WARN: Code duplicated, block: B:226:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:230:0x05de  */
    /* JADX WARN: Code duplicated, block: B:246:0x0624  */
    /* JADX WARN: Code duplicated, block: B:249:0x0648  */
    /* JADX WARN: Code duplicated, block: B:612:0x130b A[PHI: r0 r1
      0x130b: PHI (r0v289 com.facebook.messaging.aibot.threading.chats.ChatActionMenuDialogFragment) = 
      (r0v288 com.facebook.messaging.aibot.threading.chats.ChatActionMenuDialogFragment)
      (r0v290 com.facebook.messaging.aibot.threading.chats.ChatActionMenuDialogFragment)
     binds: [B:609:0x12f4, B:611:0x1309] A[DONT_GENERATE, DONT_INLINE]
      0x130b: PHI (r1v126 X.Kpv) = (r1v125 X.Kpv), (r1v127 X.Kpv) binds: [B:609:0x12f4, B:611:0x1309] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:634:0x13a4  */
    /* JADX WARN: Code duplicated, block: B:637:0x13d0  */
    /* JADX WARN: Code duplicated, block: B:639:0x13ed  */
    /* JADX WARN: Code duplicated, block: B:644:0x13fb  */
    /* JADX WARN: Code duplicated, block: B:655:0x142f  */
    /* JADX WARN: Code duplicated, block: B:658:0x146e  */
    /* JADX WARN: Code duplicated, block: B:660:0x1472  */
    /* JADX WARN: Code duplicated, block: B:665:0x147d  */
    /* JADX WARN: Code duplicated, block: B:802:0x1973  */
    /* JADX WARN: Code duplicated, block: B:804:0x1984  */
    /* JADX WARN: Code duplicated, block: B:806:0x1998  */
    /* JADX WARN: Code duplicated, block: B:927:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:929:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) throws 0S4 {
        J3F j3f;
        boolean zA1B;
        long j;
        1rW r3;
        1Dh r2;
        boolean z;
        Preference preferenceA0X;
        MailboxFeature mailboxFeatureA0W;
        5He r4;
        MailboxFutureImpl mailboxFutureImplA05;
        int i;
        Preference preference;
        Preference.OnPreferenceClickListener onPreferenceClickListener;
        5KX r5;
        J3J j3j;
        String strA00;
        String str;
        ThreadKey threadKey;
        String str2;
        Context context;
        HashMap mapA12;
        HashMap mapA13;
        HashMap mapA14;
        String str3;
        ThreadKey threadKey2;
        String str4;
        String str5;
        FbUserSession fbUserSession;
        Context context2;
        String str6;
        GroupThreadData groupThreadDataA03;
        ChatActionMenuDialogFragment chatActionMenuDialogFragment;
        InterfaceC0805Kpv interfaceC0805Kpv;
        int i2;
        QuickPerformanceLogger quickPerformanceLoggerA0D;
        String str7;
        String strA01;
        Function0 function0;
        Jje jje;
        String strA02;
        String strAv0;
        InterfaceC1129KvA interfaceC1129KvACTW;
        InterfaceC1536L4d interfaceC1536L4dCLB;
        Bundle bundle;
        String string;
        L5R l5rCFM;
        String string2;
        InterfaceC1127Kv8 interfaceC1127Kv8B8z;
        User userA0f;
        Object value;
        ThreadKey threadKey3;
        String str8;
        String strA03;
        ThreadKey threadKey4;
        String str9;
        Context context3;
        String str10;
        ThreadKey threadKey5;
        String str11;
        ThreadKey threadKey6;
        String str12;
        String strA04;
        ThreadKey threadKey7;
        String str13;
        ThreadKey threadKey8;
        String str14;
        String str15;
        switch (this.$t) {
            case 0:
                ItB itB = (ItB) this.A00;
                jje = itB.A01;
                csz.A0n(itB.A00);
                strA02 = QJC.A00(448);
                Jje.A00(jje, strA02);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                ItB itB2 = (ItB) this.A00;
                jje = itB2.A01;
                csz.A0n(itB2.A00);
                strA02 = "https://m.facebook.com/privacy/policy?entry_point=messenger_android_settings";
                Jje.A00(jje, strA02);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ItB itB3 = (ItB) this.A00;
                jje = itB3.A01;
                csz.A0n(itB3.A00);
                strA02 = "https://m.facebook.com/about/privacy/";
                Jje.A00(jje, strA02);
                return;
            case 3:
                ItB itB4 = (ItB) this.A00;
                jje = itB4.A01;
                csz.A0n(itB4.A00);
                strA02 = "https://m.facebook.com/policies/cookies/";
                Jje.A00(jje, strA02);
                return;
            case 4:
                Jje jje2 = ((ItB) this.A00).A01;
                Context context4 = jje2.A00;
                HqE.A0t(context4, 18k.A0K(context4, MessengerAboutLicenseActivity.class), jje2.A01);
                return;
            case 5:
                Jje jje3 = ((ItB) this.A00).A01;
                Context context5 = jje3.A00;
                HqE.A0t(context5, 18k.A0K(context5, DeactivateMessengerActivity.class), jje3.A01);
                return;
            case 6:
                Context context6 = ((1PS) this.A00).A0B;
                0e7.A09(context6, 18k.A0K(context6, ColorFilterSettingActivity.class));
                return;
            case 7:
                Context context7 = ((1PS) this.A00).A0B;
                0e7.A09(context7, 18k.A0K(context7, MotionReductionSettingActivity.class));
                return;
            case 8:
                csz.A0n(view);
                r5 = 2C2.A00(view);
                if (r5.E4M()) {
                    String str16 = ((PrivacySettingsEndToEndChats) this.A00).A02;
                    csz.A0n(str16);
                    j3j = new J3J();
                    HqE.A0y(j3j, str16);
                    strA00 = "end_to_end_chats_fragment";
                    HqA.A16(j3j, r5, strA00);
                    return;
                }
                return;
            case 9:
                csz.A0n(view);
                r5 = 2C2.A00(view);
                if (r5.E4M()) {
                    String str17 = ((PrivacySettingsReadReceiptControlRow) this.A00).A04;
                    csz.A0n(str17);
                    j3j = new GfE();
                    HqE.A0y(j3j, str17);
                    strA00 = Fv2.A00(388);
                    HqA.A16(j3j, r5, strA00);
                    return;
                }
                return;
            case 10:
                0MK r1 = ((PrivacySettingsSecurityAlertsRow) this.A00).A01.A00;
                18l.A0P(r1).markerStart(736560455);
                18l.A0P(r1).markerPoint(736560455, "key_changes_setting_clicked");
                return;
            case 11:
                function0 = (Function0) this.A00;
                function0.invoke();
                return;
            case 12:
                function0 = ((Iwe) this.A00).A04;
                function0.invoke();
                return;
            case 13:
                function0 = ((Iwe) this.A00).A05;
                function0.invoke();
                return;
            case 14:
                MemuSettingFragment memuSettingFragment = (MemuSettingFragment) this.A00;
                boolean z2 = memuSettingFragment.A03;
                0V3 r7 = memuSettingFragment.A08;
                C5277Ml4 c5277Ml4 = (C5277Ml4) r7.getValue();
                0V3 r6 = memuSettingFragment.A07;
                FbUserSession fbUserSessionA0E = Fv3.A0E(r6);
                0V3 r8 = memuSettingFragment.A09;
                String str18 = ((Hvb) r8.getValue()).A04;
                String str19 = memuSettingFragment.A02;
                csz.A0n(fbUserSessionA0E);
                if (!z2) {
                    csz.A0o(str18);
                    C5277Ml4.A00(EnumC4244MHt.A0F, fbUserSessionA0E, c5277Ml4, str18, str19);
                    MemuSettingFragment.A01(memuSettingFragment, false);
                    return;
                }
                csz.A0o(str18);
                C5277Ml4.A00(EnumC4244MHt.A0E, fbUserSessionA0E, c5277Ml4, str18, str19);
                C5277Ml4 c5277Ml5 = (C5277Ml4) r7.getValue();
                FbUserSession fbUserSessionA0E2 = Fv3.A0E(r6);
                String str20 = ((Hvb) r8.getValue()).A04;
                csz.A0n(fbUserSessionA0E2);
                csz.A0o(str20);
                C5277Ml4.A00(EnumC4244MHt.A0C, fbUserSessionA0E2, c5277Ml5, str20, null);
                ((Hvb) r8.getValue()).A02();
                return;
            case 15:
                MemuSettingFragment memuSettingFragment2 = (MemuSettingFragment) this.A00;
                if (memuSettingFragment2.A04) {
                    HvU hvU = new HvU(HqD.A0B(memuSettingFragment2), Fv4.A0b(memuSettingFragment2));
                    hvU.A0F(K76.A00, 2132018554);
                    K8A.A03(hvU, memuSettingFragment2, 6, 2132028391);
                    hvU.A0L(2132028393);
                    hvU.A03(2132028392);
                    Fv4.A12(hvU);
                    return;
                }
                memuSettingFragment2.A08.getValue();
                FbUserSession fbUserSessionA0E3 = Fv3.A0E(memuSettingFragment2.A07);
                String str21 = memuSettingFragment2.A01;
                0K2 r9 = 18l.A0G(fbUserSessionA0E3).A5Z("gen_ai_ify_fb_events");
                if (r9.isSampled()) {
                    r9.A7o(JGk.A02, "event");
                    18l.A14(r9, 39C.A03("ify_media_id", str21));
                }
                Hvb hvbA0Q = HqC.A0Q(memuSettingFragment2);
                1G9.A06(1EX.A00(), new C0424Kes(hvbA0Q, null, true), ViewModelKt.getViewModelScope(hvbA0Q));
                return;
            case 16:
                MemuSettingFragment memuSettingFragment3 = (MemuSettingFragment) this.A00;
                C5277Ml4 c5277Ml6 = (C5277Ml4) memuSettingFragment3.A08.getValue();
                FbUserSession fbUserSessionA0E4 = Fv3.A0E(memuSettingFragment3.A07);
                String str22 = HqC.A0Q(memuSettingFragment3).A04;
                boolean zA1S = 18m.A1S(fbUserSessionA0E4, str22);
                C5277Ml4.A00(EnumC4244MHt.A0s, fbUserSessionA0E4, c5277Ml6, str22, null);
                MemuSettingFragment.A01(memuSettingFragment3, zA1S);
                return;
            case 17:
                5KX r10 = ((MemuSettingFragment) this.A00).A00;
                if (r10 == null || !r10.E4M()) {
                    return;
                }
                r10.FtW(new J3a(), 0Rv.A0Y, "memu_settings_uploaded_photos_content_tag");
                return;
            case 18:
                MemuSettingFragment memuSettingFragment4 = (MemuSettingFragment) this.A00;
                C5277Ml4 c5277Ml7 = (C5277Ml4) memuSettingFragment4.A08.getValue();
                FbUserSession fbUserSessionA0E5 = Fv3.A0E(memuSettingFragment4.A07);
                String str23 = HqC.A0Q(memuSettingFragment4).A04;
                boolean zA1S2 = 18m.A1S(fbUserSessionA0E5, str23);
                C5277Ml4.A00(EnumC4244MHt.A0m, fbUserSessionA0E5, c5277Ml7, str23, null);
                Context context8 = memuSettingFragment4.getContext();
                if (context8 != null) {
                    LinkedHashMap linkedHashMapA13 = 18k.A13();
                    Boolean boolValueOf = Boolean.valueOf(zA1S2);
                    if (Fv3.A0y(0).nextClearBit(0) < 0) {
                        throw 4HW.A0h();
                    }
                    LinkedHashMap linkedHashMapA14 = 18k.A13();
                    Iterator itA15 = 001.A15(linkedHashMapA13);
                    while (itA15.hasNext()) {
                        java.util.Map.Entry entryA1A = 001.A1A(itA15);
                        4HX.A1U(entryA1A.getKey(), linkedHashMapA14, entryA1A, KC3.A00);
                    }
                    V2k v2k = new V2k(boolValueOf, (Integer) null, "com.bloks.www.fb.genai.memu.likeness.settings", (String) null, (String) null, 4NS.A0I(linkedHashMapA13), linkedHashMapA14, 719983200, 0L, zA1S2);
                    SsJ ssJA00 = X7p.A00(context8);
                    F3S f3s = new F3S();
                    f3s.A00 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    4HX.A12(context8, v2k, f3s, ssJA00, zA1S2 ? 1 : 0);
                    return;
                }
                return;
            case 19:
                J3e j3e = (J3e) this.A00;
                ((7HC) 19I.A0F(j3e.A04)).A0N(String.valueOf(j3e.A00), !j3e.A03);
                j3e.A03 = !j3e.A03;
                j3e.A1q();
                eSv esv = (eSv) 19I.A0F(j3e.A05);
                FbUserSession fbUserSession2 = j3e.A01;
                if (fbUserSession2 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                esv.A01(fbUserSession2, j3e.A03, String.valueOf(j3e.A00));
                return;
            case 20:
                IwG iwG = (IwG) this.A00;
                18l.A1V(!iwG.A04, iwG.A03);
                return;
            case 21:
                chatActionMenuDialogFragment = (ChatActionMenuDialogFragment) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                MetaAiThreadingChat.MetaAiThreadingChatItem metaAiThreadingChatItem = chatActionMenuDialogFragment.A00;
                if (metaAiThreadingChatItem == null) {
                    throw 18l.A0W();
                }
                19I.A0H(chatActionMenuDialogFragment.A03);
                FbUserSession fbUserSession3 = ((BaseMigBottomSheetDialogFragment) chatActionMenuDialogFragment).fbUserSession;
                String str24 = metaAiThreadingChatItem.A03;
                0MK r11 = chatActionMenuDialogFragment.A02.A00;
                String strA0j = HqE.A0j(r11);
                String strA0p = HqD.A0p(r11);
                Boolean boolA0t = Fv3.A0t(metaAiThreadingChatItem.A07);
                Boolean boolValueOf2 = Boolean.valueOf(metaAiThreadingChatItem.A06);
                csz.A0q(fbUserSession3, 0);
                K4w.A01(7HZ.A0m, (HyE) null, K4w.A00(boolA0t, boolValueOf2, (String) null), fbUserSession3, "rename", str24, strA0j, strA0p, 121, 0);
                ViewModel viewModelA06 = HqA.A06(chatActionMenuDialogFragment.A04);
                HqR.A02(metaAiThreadingChatItem, viewModelA06, ViewModelKt.getViewModelScope(viewModelA06), 16);
                chatActionMenuDialogFragment.A1O();
                return;
            case 22:
                chatActionMenuDialogFragment = (ChatActionMenuDialogFragment) this.A00;
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                MetaAiThreadingChat.MetaAiThreadingChatItem metaAiThreadingChatItem2 = chatActionMenuDialogFragment.A00;
                if (metaAiThreadingChatItem2 == null) {
                    throw 18l.A0W();
                }
                19I.A0H(chatActionMenuDialogFragment.A03);
                FbUserSession fbUserSession4 = ((BaseMigBottomSheetDialogFragment) chatActionMenuDialogFragment).fbUserSession;
                String str25 = metaAiThreadingChatItem2.A03;
                0MK r12 = chatActionMenuDialogFragment.A02.A00;
                String strA0j2 = HqE.A0j(r12);
                String strA0p2 = HqD.A0p(r12);
                Boolean boolA0t2 = Fv3.A0t(metaAiThreadingChatItem2.A07);
                boolean z3 = metaAiThreadingChatItem2.A06;
                Boolean boolValueOf3 = Boolean.valueOf(z3);
                csz.A0q(fbUserSession4, 0);
                K4w.A01(7HZ.A0m, (HyE) null, K4w.A00(boolA0t2, boolValueOf3, (String) null), fbUserSession4, "pin_unpin", str25, strA0j2, strA0p2, 121, 0);
                MetaAiThreadsDataRepository metaAiThreadsDataRepository = HqA.A0P(chatActionMenuDialogFragment.A04).A01;
                ThreadKey threadKey9 = metaAiThreadingChatItem2.A01;
                csz.A0n(threadKey9);
                metaAiThreadsDataRepository.A03.FL0(threadKey9, !z3);
                chatActionMenuDialogFragment.A1O();
                return;
            case 23:
                chatActionMenuDialogFragment = (ChatActionMenuDialogFragment) this.A00;
                Gq9 gq11 = MigBottomSheetDialogFragment.A00;
                MetaAiThreadingChat.MetaAiThreadingChatItem metaAiThreadingChatItem3 = chatActionMenuDialogFragment.A00;
                if (metaAiThreadingChatItem3 == null) {
                    throw 18l.A0W();
                }
                ViewModel viewModelA07 = HqA.A06(chatActionMenuDialogFragment.A04);
                HqR.A02(metaAiThreadingChatItem3, viewModelA07, ViewModelKt.getViewModelScope(viewModelA07), 15);
                chatActionMenuDialogFragment.A1O();
                return;
            case 24:
                chatActionMenuDialogFragment = (ChatActionMenuDialogFragment) this.A00;
                Gq9 gq12 = MigBottomSheetDialogFragment.A00;
                MetaAiThreadingChat.MetaAiThreadingChatItem metaAiThreadingChatItem4 = chatActionMenuDialogFragment.A00;
                if (metaAiThreadingChatItem4 == null) {
                    throw 18l.A0W();
                }
                19I.A0H(chatActionMenuDialogFragment.A03);
                FbUserSession fbUserSession5 = ((BaseMigBottomSheetDialogFragment) chatActionMenuDialogFragment).fbUserSession;
                String str26 = metaAiThreadingChatItem4.A03;
                0MK r13 = chatActionMenuDialogFragment.A02.A00;
                String strA0j3 = HqE.A0j(r13);
                String strA0p3 = HqD.A0p(r13);
                Boolean boolA0t3 = Fv3.A0t(metaAiThreadingChatItem4.A07);
                Boolean boolValueOf4 = Boolean.valueOf(metaAiThreadingChatItem4.A06);
                csz.A0q(fbUserSession5, 0);
                K4w.A01(7HZ.A0m, (HyE) null, K4w.A00(boolA0t3, boolValueOf4, (String) null), fbUserSession5, "delete", str26, strA0j3, strA0p3, 121, 0);
                MetaAiThreadingChatsViewModel metaAiThreadingChatsViewModelA0P = HqA.A0P(chatActionMenuDialogFragment.A04);
                ThreadKey threadKey10 = metaAiThreadingChatItem4.A01;
                csz.A0q(threadKey10, 0);
                metaAiThreadingChatsViewModelA0P.A01.A03(threadKey10, HqZ.A01(threadKey10, metaAiThreadingChatsViewModelA0P, 36));
                chatActionMenuDialogFragment.A1O();
                return;
            case 25:
                chatActionMenuDialogFragment = (MetaAiFolderActionMenuDialogFragment) this.A00;
                Gq9 gq13 = MigBottomSheetDialogFragment.A00;
                ThreadSummary threadSummary = ((MetaAiFolderActionMenuDialogFragment) chatActionMenuDialogFragment).A00;
                if (threadSummary != null) {
                    boolean z4 = threadSummary.A2R;
                    JRS jrs = (JRS) 19I.A0F(((MetaAiFolderActionMenuDialogFragment) chatActionMenuDialogFragment).A01);
                    Context contextRequireContext = chatActionMenuDialogFragment.requireContext();
                    Object objA0F = 19I.A0F(jrs.A04);
                    if (z4) {
                        K3E.A02(ThreadKey.A0B(-31L), (K3E) objA0F, 22K.A0H, (Long) null, false);
                    } else {
                        K3E.A01(contextRequireContext, (DialogInterface.OnClickListener) null, ThreadKey.A0B(-31L), (K3E) objA0F, 22K.A0H, (Long) null, false);
                    }
                }
                chatActionMenuDialogFragment.A1O();
                return;
            case 26:
                function0 = ((IxG) this.A00).A06;
                function0.invoke();
                return;
            case 27:
                function0 = ((IxG) this.A00).A03;
                function0.invoke();
                return;
            case 28:
                function0 = ((IxG) this.A00).A04;
                function0.invoke();
                return;
            case 29:
                Context context9 = ((IwI) this.A00).A01.A00.getContext();
                if (context9 != null) {
                    String strA0f = 18l.A0f();
                    09v r14 = 18l.A0Q();
                    Intent intentPutExtra = 18k.A0K(context9, AppThemeSettingActivity.class).putExtra(4HV.A00(281), strA0f);
                    csz.A0a(intentPutExtra);
                    r14.A0A(context9, intentPutExtra);
                    return;
                }
                return;
            case 30:
                Context context10 = ((IwI) this.A00).A01.A00.getContext();
                if (context10 != null) {
                    18l.A0Q().A0A(context10, 18k.A0K(context10, ChangeAppIconDeeplinkActivity.class));
                    return;
                }
                return;
            case 31:
                csz.A0n(view);
                190.A03(115174);
                ArchivedChatsSetting archivedChatsSetting = (ArchivedChatsSetting) this.A00;
                K2T.A00(archivedChatsSetting.A01, "ArchiveChats");
                19I.A0H(archivedChatsSetting.A03);
                Context context11 = archivedChatsSetting.A00;
                5KX r15 = 2C2.A00(view);
                csz.A0q(context11, 1);
                3kB r16 = new 3kB();
                r16.A06 = context11.getString(2132019074);
                r16.A00(1CW.A09);
                r16.A08 = true;
                1oU.A08(r15, new 3kh(r16));
                return;
            case 32:
                csz.A0n(view);
                chatActionMenuDialogFragment = (ChangeProfilePictureBottomMenuFragment) this.A00;
                Gq9 gq14 = MigBottomSheetDialogFragment.A00;
                InterfaceC0805Kpv interfaceC0805Kpv2 = ((ChangeProfilePictureBottomMenuFragment) chatActionMenuDialogFragment).A01;
                if (interfaceC0805Kpv2 != null) {
                    interfaceC0805Kpv2.onClick(view);
                }
                Jyg jyg = (Jyg) ((ChangeProfilePictureBottomMenuFragment) chatActionMenuDialogFragment).A03.getValue();
                i2 = 744822533;
                19I.A0D(jyg.A00).endAllInstancesOfMarker(744822533, (short) 105);
                19I.A0D(jyg.A00).markerStart(744822533);
                quickPerformanceLoggerA0D = 19I.A0D(jyg.A00);
                str7 = "source";
                strA01 = 18j.A00(314);
                quickPerformanceLoggerA0D.markerAnnotate(i2, str7, strA01);
                chatActionMenuDialogFragment.A1O();
                return;
            case 33:
                csz.A0n(view);
                chatActionMenuDialogFragment = (ChangeProfilePictureBottomMenuFragment) this.A00;
                Gq9 gq15 = MigBottomSheetDialogFragment.A00;
                InterfaceC0805Kpv interfaceC0805Kpv3 = ((ChangeProfilePictureBottomMenuFragment) chatActionMenuDialogFragment).A00;
                if (interfaceC0805Kpv3 != null) {
                    interfaceC0805Kpv3.onClick(view);
                }
                Jyg jyg2 = (Jyg) ((ChangeProfilePictureBottomMenuFragment) chatActionMenuDialogFragment).A03.getValue();
                i2 = 744822533;
                19I.A0D(jyg2.A00).endAllInstancesOfMarker(744822533, (short) 105);
                19I.A0D(jyg2.A00).markerStart(744822533);
                quickPerformanceLoggerA0D = 19I.A0D(jyg2.A00);
                str7 = "source";
                strA01 = 4HV.A00(650);
                quickPerformanceLoggerA0D.markerAnnotate(i2, str7, strA01);
                chatActionMenuDialogFragment.A1O();
                return;
            case 34:
                BizAISubscriptionSettings bizAISubscriptionSettings = (BizAISubscriptionSettings) this.A00;
                String str27 = bizAISubscriptionSettings.A01.A00;
                Utr utr = Utr.A00;
                Context context12 = bizAISubscriptionSettings.A00;
                SsJ ssJA01 = utr.A01(context12, (5KX) null, true);
                java.util.Map mapA15 = 7Bt.A15(4HV.A00(14), "messenger", 02y.A00("page_id", str27), 02y.A00("receiver_id", (Object) null), 02y.A00(4HV.A00(380), "messenger_biim_home"));
                LinkedHashMap linkedHashMapA15 = 18k.A13();
                if (4HX.A07(linkedHashMapA15, mapA15) < 0) {
                    throw 4HW.A0h();
                }
                LinkedHashMap linkedHashMapA16 = 18k.A13();
                Iterator itA16 = 001.A15(linkedHashMapA15);
                while (itA16.hasNext()) {
                    java.util.Map.Entry entryA1A2 = 001.A1A(itA16);
                    4HX.A1U(entryA1A2.getKey(), linkedHashMapA16, entryA1A2, KC4.A00);
                }
                4HX.A12(context12, new V2k(true, (Integer) null, css.A00(390), (String) null, (String) null, 4NS.A0I(linkedHashMapA15), linkedHashMapA16, 719983200, 0L, true), new T2p((T2u) null, (MigColorScheme) null, (Boolean) null, (Boolean) null, (Integer) null, false, false, false), ssJA01, 1);
                return;
            case 35:
                19I r17 = 19h.A00(66204);
                J3Y j3y = (J3Y) this.A00;
                Uri uriA04 = null;
                try {
                    uriA04 = 09E.A04("https://www.facebook.com/business/help/3500340920185088");
                    break;
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null || j3y.A00 == null) {
                    return;
                }
                6jQ r18 = (6jQ) 19I.A0F(r17);
                FbUserSession fbUserSession6 = j3y.A00;
                csz.A0p(fbUserSession6);
                Context context13 = j3y.getContext();
                if (context13 == null) {
                    throw 001.A0P();
                }
                6jQ.A01(context13, uriA04, fbUserSession6, r18, 4uX.A1I);
                return;
            case 36:
                csz.A0q(view, 0);
                Context context14 = view.getContext();
                TimeZone timeZone = Calendar.getInstance().getTimeZone();
                J3Y j3y2 = (J3Y) this.A00;
                19I.A0H(j3y2.A0D);
                if (j3y2.A00 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                if (18k.A1Y(1B2.A09(), 36312406599013631L)) {
                    java.util.Map mapA0q = ANT.A0q(ANQ.A00(861), (Object) null, 02y.A00("client_provided_page_id", (Object) null), 02y.A00("client_time_zone", timeZone.getID()));
                    LinkedHashMap linkedHashMapA17 = 18k.A13();
                    if (4HX.A07(linkedHashMapA17, mapA0q) < 0) {
                        throw 4HW.A0h();
                    }
                    LinkedHashMap linkedHashMapA18 = 18k.A13();
                    Iterator itA17 = 001.A15(linkedHashMapA17);
                    while (itA17.hasNext()) {
                        java.util.Map.Entry entryA1A3 = 001.A1A(itA17);
                        4HX.A1U(entryA1A3.getKey(), linkedHashMapA18, entryA1A3, D7Q.A00);
                    }
                    V2k v2k2 = new V2k(true, (Integer) null, ANQ.A00(736), (String) null, (String) null, 4NS.A0I(linkedHashMapA17), linkedHashMapA18, 719983200, 0L, true);
                    csz.A0p(context14);
                    QML.A00(context14);
                    4HX.A12(context14, v2k2, new T2p((T2u) null, (MigColorScheme) null, (Boolean) null, (Boolean) null, (Integer) null, false, false, false), Fv3.A0s(context14, true), 1);
                    return;
                }
                QJk qJkA0H = 4HX.A0H();
                FbUserSession fbUserSession7 = j3y2.A00;
                if (fbUserSession7 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                if (!18k.A1Y(1B2.A06(), 72344828585199040L)) {
                    csz.A0p(context14);
                    String id = timeZone.getID();
                    csz.A0a(id);
                    HqD.A12(context14, qJkA0H, new 6gi(4HV.A00(534)), "client_time_zone", id);
                    return;
                }
                csz.A0p(context14);
                6gi r19 = new 6gi(4HV.A00(534));
                r19.A02("client_time_zone", timeZone.getID());
                r19.A0A = true;
                qJkA0H.A0A(context14, fbUserSession7, r19.A00());
                return;
            case 37:
                csz.A0q(view, 0);
                J3Y j3y3 = (J3Y) this.A00;
                Context contextA08 = 18l.A08(view);
                Resources resources = view.getResources();
                csz.A0a(resources);
                j3y3.A08 = !j3y3.A08;
                j3y3.A1q();
                J3Y.A04(j3y3, j3y3.A05, j3y3.A09, j3y3.A06, j3y3.A08);
                String strA0y = j3y3.A08 ? 4HW.A0y(resources, j3y3.A02, 2132035128) : resources.getString(2132035127);
                csz.A0p(strA0y);
                HqA.A14(contextA08, strA0y, 0);
                return;
            case 38:
                J3Y j3y4 = (J3Y) this.A00;
                FbUserSessionImpl fbUserSessionImpl = j3y4.A00;
                if (fbUserSessionImpl == null) {
                    throw 001.A0P();
                }
                String str28 = fbUserSessionImpl.A00;
                j3y4.A06 = !j3y4.A06;
                j3y4.A1q();
                J3Y.A04(j3y4, j3y4.A05, j3y4.A09, j3y4.A06, j3y4.A08);
                19I.A0H(j3y4.A0I);
                FbUserSession fbUserSession8 = j3y4.A00;
                if (fbUserSession8 == null) {
                    throw 001.A0P();
                }
                boolean z5 = j3y4.A06;
                Set set = D1L.A02;
                csz.A0o(str28);
                HashMap mapA16 = 001.A12();
                mapA16.put("toggle_state", z5 ? "on" : "off");
                0K2 r20 = 1Nf.A00(fbUserSession8).A5Z("rtc_summary_feature_toggle_click");
                if (r20.isSampled()) {
                    r20.A9w("page_id", str28);
                    r20.A8a("extra_info", mapA16);
                    r20.EAs();
                    return;
                }
                return;
            case 39:
                csz.A0q(view, 0);
                1Dn r21 = 1FI.A7M;
                1Dn r22 = 1FI.A7N;
                1Dn r23 = 1FI.A7O;
                if (HqC.A19(19h.A03(134)) != null) {
                    String strA19 = HqC.A19(19h.A03(134));
                    csz.A0a(strA19);
                    r22 = r22.A0I(strA19);
                    String strA110 = HqC.A19(19h.A03(134));
                    csz.A0a(strA110);
                    r21 = r21.A0I(strA110);
                    String strA111 = HqC.A19(19h.A03(134));
                    csz.A0a(strA111);
                    r23 = r23.A0I(strA111);
                }
                0MK r0 = ((J3Y) this.A00).A0E.A00;
                HqE.A1A(r0, r22, false);
                HqE.A1A(r0, r21, false);
                HqE.A1A(r0, r23, false);
                HqA.A14(view.getContext(), "BizRTC Nux counter has been reset", 0);
                return;
            case 40:
                19I r24 = 19h.A00(66204);
                J3Y j3y5 = (J3Y) this.A00;
                Uri uriA05 = null;
                try {
                    uriA05 = 09E.A04("https://www.facebook.com/business/help/3500340920185088");
                    break;
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                if (uriA05 == null || j3y5.A00 == null) {
                    return;
                }
                6jQ r25 = (6jQ) 19I.A0F(r24);
                FbUserSession fbUserSession9 = j3y5.A00;
                csz.A0p(fbUserSession9);
                Context context15 = j3y5.getContext();
                if (context15 == null) {
                    throw 001.A0P();
                }
                6jQ.A01(context15, uriA05, fbUserSession9, r25, 4uX.A1I);
                return;
            case 41:
                csz.A0q(view, 0);
                Context context16 = view.getContext();
                csz.A0p(context16);
                QML.A00(context16);
                J3Y j3y6 = (J3Y) this.A00;
                FbUserSessionImpl fbUserSessionImpl2 = j3y6.A00;
                if (fbUserSessionImpl2 == null) {
                    throw 001.A0P();
                }
                String str29 = fbUserSessionImpl2.A00;
                Function0 function1 = j3y6.A0U;
                java.util.Map mapA17 = 7Bt.A15("thread_user_id", (Object) null, 02y.A00("client_provided_page_id", str29), 02y.A00("entry_point", "settings"), 02y.A00("on_toggle_save_complete", function1 != null ? new T06(new fRi(function1, 9)) : null));
                LinkedHashMap linkedHashMapA19 = 18k.A13();
                if (4HX.A07(linkedHashMapA19, mapA17) < 0) {
                    throw 4HW.A0h();
                }
                LinkedHashMap linkedHashMapA110 = 18k.A13();
                Iterator itA18 = 001.A15(linkedHashMapA19);
                while (itA18.hasNext()) {
                    java.util.Map.Entry entryA1A4 = 001.A1A(itA18);
                    4HX.A1U(entryA1A4.getKey(), linkedHashMapA110, entryA1A4, KC8.A00);
                }
                4HX.A12(context16, new V2k(true, (Integer) null, "com.bloks.www.screen_query.MissedCallAutoResponseScreenQuery", (String) null, (String) null, 4NS.A0I(linkedHashMapA19), linkedHashMapA110, 719983200, 0L, true), new T2p((T2u) null, (MigColorScheme) null, (Boolean) null, (Boolean) null, (Integer) null, false, false, false), Fv3.A0s(context16, true), 1);
                return;
            case 42:
                J3Y j3y7 = (J3Y) this.A00;
                D1L d1l = (D1L) 19I.A0F(j3y7.A0I);
                FbUserSessionImpl fbUserSessionImpl3 = j3y7.A00;
                if (fbUserSessionImpl3 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                String str30 = fbUserSessionImpl3.A00;
                if (ANT.A1X(d1l)) {
                    ANT.A0w(1Nf.A00(fbUserSessionImpl3), 18j.A00(2983), str30);
                }
                if (!j3y7.A05) {
                    j3y7.A1r();
                    return;
                }
                if (j3y7.A04) {
                    try {
                        new PageRTCDisableCallingWarningBottomSheet().A1H(((Fragment) j3y7).mFragmentManager, "page_rtc_disable_calling_warning_bottom_sheet_tag");
                        return;
                    } catch (NullPointerException unused3) {
                        return;
                    }
                }
                if (j3y7.getContext() == null || j3y7.A07) {
                    return;
                }
                19I.A0H(j3y7.A0D);
                FbUserSession fbUserSession10 = j3y7.A00;
                if (fbUserSession10 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                int i3 = 2132035122;
                int i4 = 2132035121;
                int i5 = 2132035123;
                if (HqE.A0Z(fbUserSession10).BA3(54324687685615697L)) {
                    i3 = 2132035125;
                    i4 = 2132035124;
                    i5 = 2132035126;
                }
                7lj r26 = (7lj) 19I.A0F(j3y7.A0C);
                Context context17 = j3y7.getContext();
                if (context17 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                HvU hvUA05 = r26.A05(context17);
                hvUA05.A0L(i3);
                hvUA05.A0C(4HW.A0y(7Bs.A0A(j3y7), ((User) HqB.A0K().get()).A0b.displayName, i4));
                K8A.A03(hvUA05, j3y7, 10, i5);
                hvUA05.A0F(K8A.A00(j3y7, 11), 2132035120);
                hvUA05.A04(new K6R(j3y7, 1));
                Fv4.A12(hvUA05);
                j3y7.A07 = true;
                return;
            case 43:
                BusinessAutomationSettings businessAutomationSettings = (BusinessAutomationSettings) this.A00;
                Context context18 = businessAutomationSettings.A00;
                QJk qJkA0H2 = 4HX.A0H();
                String str31 = businessAutomationSettings.A01.A00;
                6gi r27 = new 6gi(4HV.A00(1211));
                r27.A02("page_id", str31);
                HqD.A12(context18, qJkA0H2, r27, ANQ.A00(10), "messenger_automations_settings");
                return;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                LeadFormSettings leadFormSettings = (LeadFormSettings) this.A00;
                Context context19 = leadFormSettings.A00;
                QJk qJkA0H3 = 4HX.A0H();
                String str32 = leadFormSettings.A01.A00;
                6gi r28 = new 6gi(ANQ.A00(732));
                r28.A02("page_id", str32);
                HqD.A12(context19, qJkA0H3, r28, ANQ.A00(10), "settings_menu_entrypoint");
                return;
            case 45:
                csz.A0n(view);
                j3f = (J3F) this.A00;
                0MK r29 = j3f.A06.A00;
                j3f.A04 = !((K1o) r29.get()).A02();
                K1o k1o = (K1o) r29.get();
                FbUserSession fbUserSession11 = j3f.A00;
                if (fbUserSession11 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                csz.A0a(view.getContext());
                k1o.A00(fbUserSession11, j3f.A04);
                JuF juF = j3f.A01;
                if (juF == null) {
                    throw 001.A0Q("Required value was null.");
                }
                FbUserSession fbUserSession12 = j3f.A00;
                if (fbUserSession12 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                boolean z6 = j3f.A04;
                0K2 r30 = 1Nf.A00(fbUserSession12).A5Z(18j.A00(1619));
                if (r30.isSampled()) {
                    18k.A1M(r30, "biim");
                    Hwc hwc = new Hwc();
                    hwc.A03("opt_in", Boolean.valueOf(z6));
                    HqE.A15(r30, hwc, fbUserSession12);
                    JuF.A00(r30, juF);
                }
                j3f.A1q();
                return;
            case 46:
                HqP.A02((2Vu) this.A00, 29);
                return;
            case 47:
                HqP.A02((2Vu) this.A00, 30);
                return;
            case 48:
                HqP.A02((2Vu) this.A00, 34);
                return;
            case 49:
                HqP.A02((2Vu) this.A00, 35);
                return;
            case 50:
                Iyy iyy = (Iyy) this.A00;
                Jgf jgf = iyy.A02;
                boolean z7 = !iyy.A0K;
                K3y k3y = (K3y) 195.A02(115102);
                I0j i0j = jgf.A00;
                if (I0j.A07(i0j)) {
                    ChannelCreationViewState channelCreationViewStateA00 = K44.A00(i0j);
                    FbUserSession fbUserSession13 = i0j.A00;
                    if (fbUserSession13 != null) {
                        Long l = channelCreationViewStateA00.A04;
                        k3y.A04(fbUserSession13, l != null ? 18l.A0p(l) : null, channelCreationViewStateA00.A09, channelCreationViewStateA00.A0C, "chat_creation_sheet", z7);
                        I0j.A01(i0j).A06(z7);
                        return;
                    }
                    csz.A0x("fbUserSession");
                } else {
                    FbUserSession fbUserSession14 = i0j.A00;
                    if (fbUserSession14 == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        Hvs hvs = i0j.A03;
                        if (hvs == null) {
                            csz.A0x("channelCreationViewModel");
                        } else {
                            Long l2 = hvs.A08;
                            k3y.A04(fbUserSession14, l2 != null ? 18l.A0p(l2) : null, hvs.A0A, hvs.A0C, "chat_creation_sheet", z7);
                            Hvs hvs2 = i0j.A03;
                            if (hvs2 != null) {
                                Fv6.A0E(hvs2.A06).A00(hvs2.A04, z7 ? MessengerApprovalMode.A03 : MessengerApprovalMode.A04);
                                return;
                            }
                            csz.A0x("channelCreationViewModel");
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 51:
                I0k i0k = ((KmX) this.A00).A00;
                int i6 = I0k.A0k;
                ThreadSummary threadSummary2 = i0k.A05;
                Context contextRequireContext2 = i0k.requireContext();
                if (threadSummary2 != null) {
                    190.A03(247375);
                    CallerContext callerContextA0A = CallerContext.A0A("ChannelEditingFragment");
                    0YG childFragmentManager = i0k.getChildFragmentManager();
                    FbUserSession fbUserSession15 = i0k.A00;
                    if (fbUserSession15 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    new Jsf(contextRequireContext2, childFragmentManager, fbUserSession15, callerContextA0A).A00(threadSummary2, new KMK(i0k, 4), (22K) null);
                    return;
                }
                return;
            case 52:
                I0f i0f = ((Jgs) this.A00).A00;
                if (!i0f.A04.A01) {
                    ThreadKey threadKey11 = i0f.A05;
                    if (threadKey11 == null || i0f.A07 == null) {
                        return;
                    }
                    MuteCommunityNotificationDialogFragment.A03(18l.A0E(i0f), new KJa(i0f), threadKey11, I0f.A01(i0f));
                    return;
                }
                if (i0f.A09) {
                    0YG r31 = 18l.A0E(i0f);
                    long jA01 = I0f.A01(i0f);
                    csz.A0n(r31);
                    Bundle bundleA06 = 001.A06();
                    bundleA06.putLong("COMMUNITY_ID", jA01);
                    UnmuteAndUnhideCommunityDialogFragment unmuteAndUnhideCommunityDialogFragment = new UnmuteAndUnhideCommunityDialogFragment();
                    unmuteAndUnhideCommunityDialogFragment.setArguments(bundleA06);
                    unmuteAndUnhideCommunityDialogFragment.A1L(r31, "UnmuteAndUnhideCommunityDialogFragment");
                    return;
                }
                Jpn jpn = (Jpn) 19I.A0F(i0f.A0E);
                FbUserSession fbUserSession16 = i0f.A00;
                if (fbUserSession16 == null) {
                    csz.A0x("fbUserSession");
                } else {
                    ThreadKey threadKey12 = i0f.A05;
                    HqC.A0W(jpn.A00).A03(fbUserSession16, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, threadKey12 != null ? 18m.A0j(threadKey12) : null, i0f.A07, (String) null, (String) null, "community_notif_setting", "messenger", "community_level_unmute_all_notif", (String) null, (String) null, (java.util.Map) null));
                    JtG jtG = (JtG) 19I.A0F(i0f.A0F);
                    FbUserSession fbUserSession17 = i0f.A00;
                    if (fbUserSession17 != null) {
                        i0f.requireContext();
                        jtG.A01(fbUserSession17, new Ipy((Date) null, false), HqS.A03(i0f, 31), I0f.A01(i0f));
                        return;
                    }
                    csz.A0x("fbUserSession");
                }
                throw 0S4.createAndThrow();
            case 53:
                CommunityEditingProfileFragment communityEditingProfileFragment = (CommunityEditingProfileFragment) this.A00;
                K0O k0o = communityEditingProfileFragment.A02;
                if (k0o == null) {
                    csz.A0x("communityProfileLogger");
                } else {
                    Community community = communityEditingProfileFragment.A03;
                    if (community == null) {
                        csz.A0x("community");
                    } else {
                        long jA09 = HqC.A09(community);
                        Community community2 = communityEditingProfileFragment.A03;
                        if (community2 == null) {
                            csz.A0x("community");
                        } else {
                            k0o.A02("reset_picture", jA09, HqC.A0A(community2), HqE.A03(communityEditingProfileFragment.A0C), false);
                            if (communityEditingProfileFragment.A06 == null) {
                                csz.A0x("alertDialogBuilderFactory");
                            } else {
                                Context contextRequireContext3 = communityEditingProfileFragment.requireContext();
                                MigColorScheme migColorScheme = communityEditingProfileFragment.A07;
                                if (migColorScheme != null) {
                                    HvU hvU2 = new HvU(contextRequireContext3, migColorScheme);
                                    hvU2.A0L(2132021328);
                                    hvU2.A03(2132021327);
                                    hvU2.A07(K8A.A00(communityEditingProfileFragment, 31));
                                    hvU2.A06(K8A.A00(communityEditingProfileFragment, 32));
                                    hvU2.A0E();
                                    return;
                                }
                                Fv3.A1B();
                            }
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 54:
                csz.A0n(view);
                chatActionMenuDialogFragment = (ChangeCommunityProfilePictureBottomMenuFragment) this.A00;
                interfaceC0805Kpv = ((ChangeCommunityProfilePictureBottomMenuFragment) chatActionMenuDialogFragment).A01;
                if (interfaceC0805Kpv != null) {
                    interfaceC0805Kpv.onClick(view);
                }
                chatActionMenuDialogFragment.A1O();
                return;
            case 55:
                csz.A0n(view);
                chatActionMenuDialogFragment = (ChangeCommunityProfilePictureBottomMenuFragment) this.A00;
                String[] strArr = ChangeCommunityProfilePictureBottomMenuFragment.A09;
                interfaceC0805Kpv = ((ChangeCommunityProfilePictureBottomMenuFragment) chatActionMenuDialogFragment).A08;
                interfaceC0805Kpv.onClick(view);
                chatActionMenuDialogFragment.A1O();
                return;
            case 56:
                csz.A0n(view);
                chatActionMenuDialogFragment = (ChangeCommunityProfilePictureBottomMenuFragment) this.A00;
                interfaceC0805Kpv = ((ChangeCommunityProfilePictureBottomMenuFragment) chatActionMenuDialogFragment).A00;
                if (interfaceC0805Kpv != null) {
                    interfaceC0805Kpv.onClick(view);
                }
                chatActionMenuDialogFragment.A1O();
                return;
            case 57:
                ArrayList arrayListA0z = 001.A0z();
                ChangeCommunityProfilePictureBottomMenuFragment changeCommunityProfilePictureBottomMenuFragment = (ChangeCommunityProfilePictureBottomMenuFragment) this.A00;
                String string3 = changeCommunityProfilePictureBottomMenuFragment.getString(2132028937);
                String string4 = changeCommunityProfilePictureBottomMenuFragment.getString(2132028936);
                if (string4 != null) {
                    arrayListA0z.add(string4);
                }
                RequestPermissionsConfig requestPermissionsConfig = new RequestPermissionsConfig(2, (String) null, string3, arrayListA0z, true, true, false);
                4yC r32 = (4yC) 190.A03(32860);
                String[] strArr2 = ChangeCommunityProfilePictureBottomMenuFragment.A09;
                changeCommunityProfilePictureBottomMenuFragment.A03 = r32;
                if (r32 == null) {
                    csz.A0x("permissionsManagerProvider");
                    throw 0S4.createAndThrow();
                }
                5w3 r33 = r32.A00(changeCommunityProfilePictureBottomMenuFragment.requireContext());
                changeCommunityProfilePictureBottomMenuFragment.A02 = r33;
                r33.AZU(requestPermissionsConfig, new JBW(changeCommunityProfilePictureBottomMenuFragment, 0), ChangeCommunityProfilePictureBottomMenuFragment.A09);
                return;
            case 58:
                Ivp ivp = (Ivp) this.A00;
                18l.A1V(!ivp.A05, ivp.A03);
                return;
            case 59:
                AddToStoryButtonImplementation addToStoryButtonImplementation = (AddToStoryButtonImplementation) this.A00;
                ThreadSummary threadSummary3 = addToStoryButtonImplementation.A05;
                ThreadKey threadKey13 = threadSummary3.A0e;
                boolean zA1Z = threadKey13.A1Z();
                K3q k3qA0k = Fv7.A0k();
                FbUserSession fbUserSession18 = addToStoryButtonImplementation.A01;
                String strA0j4 = null;
                String strA0q = !zA1Z ? HqD.A0q(addToStoryButtonImplementation.A05) : null;
                ThreadSummary threadSummary4 = addToStoryButtonImplementation.A05;
                if (!zA1Z) {
                    threadKey2 = threadSummary4.A0c;
                    if (threadKey2 != null) {
                    }
                    String strA0l = HqA.A0l(threadSummary4);
                    String str33 = addToStoryButtonImplementation.A04.parentSurface;
                    if (zA1Z) {
                        str4 = "community_direct_invite_sheet";
                        str5 = "share_community_to_story";
                    } else {
                        str4 = "direct_invite_sheet";
                        str5 = "share_community_chat_to_story";
                    }
                    k3qA0k.A03(fbUserSession18, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j4, strA0l, strA0q, (String) null, "share_to_story_row", str4, str5, str33, (String) null, (java.util.Map) null));
                    19I.A0H(addToStoryButtonImplementation.A02);
                    fbUserSession = addToStoryButtonImplementation.A01;
                    context2 = addToStoryButtonImplementation.A00;
                    str6 = threadSummary3.A1n;
                    groupThreadDataA03 = threadSummary3.A03();
                    if (groupThreadDataA03 != null) {
                        throw 001.A0P();
                    }
                    JxV.A00(context2, (abG) null, fbUserSession, 0Rv.A00, str6, groupThreadDataA03.A0A, 7Bt.A0v(threadSummary3.A0R), 18m.A0j(threadKey13), (String) null, (String) null, (String) null, (String) null, (String) null, (int) threadSummary3.A0E);
                    return;
                }
                threadKey2 = threadSummary4.A0e;
                strA0j4 = 18m.A0j(threadKey2);
                String strA0l2 = HqA.A0l(threadSummary4);
                String str34 = addToStoryButtonImplementation.A04.parentSurface;
                if (zA1Z) {
                    str4 = "community_direct_invite_sheet";
                    str5 = "share_community_to_story";
                } else {
                    str4 = "direct_invite_sheet";
                    str5 = "share_community_chat_to_story";
                }
                k3qA0k.A03(fbUserSession18, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j4, strA0l2, strA0q, (String) null, "share_to_story_row", str4, str5, str34, (String) null, (java.util.Map) null));
                19I.A0H(addToStoryButtonImplementation.A02);
                fbUserSession = addToStoryButtonImplementation.A01;
                context2 = addToStoryButtonImplementation.A00;
                str6 = threadSummary3.A1n;
                groupThreadDataA03 = threadSummary3.A03();
                if (groupThreadDataA03 != null) {
                    throw 001.A0P();
                }
                JxV.A00(context2, (abG) null, fbUserSession, 0Rv.A00, str6, groupThreadDataA03.A0A, 7Bt.A0v(threadSummary3.A0R), 18m.A0j(threadKey13), (String) null, (String) null, (String) null, (String) null, (String) null, (int) threadSummary3.A0E);
                return;
            case 60:
                QrCodeButtonImplementation qrCodeButtonImplementation = (QrCodeButtonImplementation) this.A00;
                ThreadSummary threadSummary5 = qrCodeButtonImplementation.A04;
                boolean zA1Z2 = threadSummary5.A0e.A1Z();
                K3q k3qA0k2 = Fv7.A0k();
                FbUserSession fbUserSession19 = qrCodeButtonImplementation.A01;
                String strA0j5 = null;
                String strA0q2 = !zA1Z2 ? HqD.A0q(qrCodeButtonImplementation.A04) : null;
                ThreadSummary threadSummary6 = qrCodeButtonImplementation.A04;
                if (!zA1Z2) {
                    threadKey8 = threadSummary6.A0c;
                    if (threadKey8 != null) {
                    }
                    String strA0l3 = HqA.A0l(threadSummary6);
                    String str35 = qrCodeButtonImplementation.A03.parentSurface;
                    if (zA1Z2) {
                        str14 = "community_direct_invite_sheet";
                    } else {
                        str14 = "direct_invite_sheet";
                    }
                    k3qA0k2.A03(fbUserSession19, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j5, strA0l3, strA0q2, (String) null, "view_qr_code_row", str14, "view_qr_code", str35, (String) null, (java.util.Map) null));
                    str15 = qrCodeButtonImplementation.A07;
                    if (str15 != null) {
                        JYY.A00(qrCodeButtonImplementation.A00, threadSummary5, str15, qrCodeButtonImplementation.A06, "direct_invite_sheet", K5S.A03(qrCodeButtonImplementation.A02.A0B, qrCodeButtonImplementation.A01, threadSummary5));
                        return;
                    }
                    return;
                }
                threadKey8 = threadSummary6.A0e;
                strA0j5 = 18m.A0j(threadKey8);
                String strA0l4 = HqA.A0l(threadSummary6);
                String str36 = qrCodeButtonImplementation.A03.parentSurface;
                if (zA1Z2) {
                    str14 = "community_direct_invite_sheet";
                } else {
                    str14 = "direct_invite_sheet";
                }
                k3qA0k2.A03(fbUserSession19, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j5, strA0l4, strA0q2, (String) null, "view_qr_code_row", str14, "view_qr_code", str36, (String) null, (java.util.Map) null));
                str15 = qrCodeButtonImplementation.A07;
                if (str15 != null) {
                    JYY.A00(qrCodeButtonImplementation.A00, threadSummary5, str15, qrCodeButtonImplementation.A06, "direct_invite_sheet", K5S.A03(qrCodeButtonImplementation.A02.A0B, qrCodeButtonImplementation.A01, threadSummary5));
                    return;
                }
                return;
            case 61:
                ShareLinkButtonImplementation shareLinkButtonImplementation = (ShareLinkButtonImplementation) this.A00;
                String strA05 = K5W.A00(2zL.A0B, shareLinkButtonImplementation.A05);
                if (strA05 != null) {
                    boolean zA1Z3 = shareLinkButtonImplementation.A03.A0e.A1Z();
                    K3q k3qA0k3 = Fv7.A0k();
                    FbUserSession fbUserSession20 = shareLinkButtonImplementation.A00;
                    String strA0j6 = null;
                    String strA0q3 = !zA1Z3 ? HqD.A0q(shareLinkButtonImplementation.A03) : null;
                    ThreadSummary threadSummary7 = shareLinkButtonImplementation.A03;
                    if (!zA1Z3) {
                        threadKey7 = threadSummary7.A0c;
                        if (threadKey7 != null) {
                        }
                        String strA0l5 = HqA.A0l(threadSummary7);
                        String str37 = shareLinkButtonImplementation.A02.parentSurface;
                        if (zA1Z3) {
                            str13 = "community_direct_invite_sheet";
                        } else {
                            str13 = "direct_invite_sheet";
                        }
                        k3qA0k3.A03(fbUserSession20, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j6, strA0l5, strA0q3, (String) null, "open_os_share_sheet_row", str13, "open_os_share_sheet", str37, (String) null, (java.util.Map) null));
                        K5W.A03(shareLinkButtonImplementation.A01.A0B, strA05);
                        return;
                    }
                    threadKey7 = threadSummary7.A0e;
                    strA0j6 = 18m.A0j(threadKey7);
                    String strA0l6 = HqA.A0l(threadSummary7);
                    String str38 = shareLinkButtonImplementation.A02.parentSurface;
                    if (zA1Z3) {
                        str13 = "community_direct_invite_sheet";
                    } else {
                        str13 = "direct_invite_sheet";
                    }
                    k3qA0k3.A03(fbUserSession20, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j6, strA0l6, strA0q3, (String) null, "open_os_share_sheet_row", str13, "open_os_share_sheet", str38, (String) null, (java.util.Map) null));
                    K5W.A03(shareLinkButtonImplementation.A01.A0B, strA05);
                    return;
                }
                return;
            case 62:
                ShareToFacebookButtonImplementation shareToFacebookButtonImplementation = (ShareToFacebookButtonImplementation) this.A00;
                ThreadKey threadKey14 = shareToFacebookButtonImplementation.A04.A0e;
                boolean zA1Z4 = threadKey14.A1Z();
                K3q k3qA0k4 = Fv7.A0k();
                FbUserSession fbUserSession21 = shareToFacebookButtonImplementation.A01;
                String strA0j7 = null;
                String strA0q4 = !zA1Z4 ? HqD.A0q(shareToFacebookButtonImplementation.A04) : null;
                ThreadSummary threadSummary8 = shareToFacebookButtonImplementation.A04;
                if (!zA1Z4) {
                    threadKey = threadSummary8.A0c;
                    if (threadKey != null) {
                    }
                    String strA0l7 = HqA.A0l(threadSummary8);
                    String str39 = shareToFacebookButtonImplementation.A03.parentSurface;
                    if (zA1Z4) {
                        str2 = "community_direct_invite_sheet";
                    } else {
                        str2 = "direct_invite_sheet";
                    }
                    k3qA0k4.A03(fbUserSession21, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j7, strA0l7, strA0q4, (String) null, "share_to_facebook_row", str2, "share_to_facebook", str39, (String) null, (java.util.Map) null));
                    context = shareToFacebookButtonImplementation.A00;
                    QML.A00(context);
                    mapA12 = 001.A12();
                    mapA13 = 001.A12();
                    mapA14 = 001.A12();
                    new BitSet(0);
                    mapA12.put("thread_id", 18m.A0j(threadKey14));
                    str3 = shareToFacebookButtonImplementation.A06;
                    if (str3 != null) {
                        throw 001.A0P();
                    }
                    HqE.A0u(context, str3, mapA12, mapA14, mapA13);
                    return;
                }
                threadKey = threadSummary8.A0e;
                strA0j7 = 18m.A0j(threadKey);
                String strA0l8 = HqA.A0l(threadSummary8);
                String str310 = shareToFacebookButtonImplementation.A03.parentSurface;
                if (zA1Z4) {
                    str2 = "community_direct_invite_sheet";
                } else {
                    str2 = "direct_invite_sheet";
                }
                k3qA0k4.A03(fbUserSession21, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j7, strA0l8, strA0q4, (String) null, "share_to_facebook_row", str2, "share_to_facebook", str310, (String) null, (java.util.Map) null));
                context = shareToFacebookButtonImplementation.A00;
                QML.A00(context);
                mapA12 = 001.A12();
                mapA13 = 001.A12();
                mapA14 = 001.A12();
                new BitSet(0);
                mapA12.put("thread_id", 18m.A0j(threadKey14));
                str3 = shareToFacebookButtonImplementation.A06;
                if (str3 != null) {
                    throw 001.A0P();
                }
                HqE.A0u(context, str3, mapA12, mapA14, mapA13);
                return;
            case 63:
                ShareToInstagramButtonImplementation shareToInstagramButtonImplementation = (ShareToInstagramButtonImplementation) this.A00;
                boolean zA1Z5 = shareToInstagramButtonImplementation.A04.A0e.A1Z();
                K3q k3qA0k5 = Fv7.A0k();
                FbUserSession fbUserSession22 = shareToInstagramButtonImplementation.A01;
                String strA0j8 = null;
                String strA0q5 = !zA1Z5 ? HqD.A0q(shareToInstagramButtonImplementation.A04) : null;
                ThreadSummary threadSummary9 = shareToInstagramButtonImplementation.A04;
                if (!zA1Z5) {
                    threadKey6 = threadSummary9.A0c;
                    if (threadKey6 != null) {
                    }
                    String strA0l9 = HqA.A0l(threadSummary9);
                    String str40 = shareToInstagramButtonImplementation.A03.parentSurface;
                    if (zA1Z5) {
                        str12 = "community_direct_invite_sheet";
                    } else {
                        str12 = "direct_invite_sheet";
                    }
                    k3qA0k5.A03(fbUserSession22, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j8, strA0l9, strA0q5, (String) null, "redirect_to_instagram_row", str12, "redirect_to_instagram", str40, (String) null, (java.util.Map) null));
                    strA04 = K5W.A00(2zL.A09, shareToInstagramButtonImplementation.A06);
                    if (strA04 != null) {
                        K5S.A00(shareToInstagramButtonImplementation.A00, strA04, "com.instagram.android", true);
                        return;
                    }
                    return;
                }
                threadKey6 = threadSummary9.A0e;
                strA0j8 = 18m.A0j(threadKey6);
                String strA0l10 = HqA.A0l(threadSummary9);
                String str41 = shareToInstagramButtonImplementation.A03.parentSurface;
                if (zA1Z5) {
                    str12 = "community_direct_invite_sheet";
                } else {
                    str12 = "direct_invite_sheet";
                }
                k3qA0k5.A03(fbUserSession22, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j8, strA0l10, strA0q5, (String) null, "redirect_to_instagram_row", str12, "redirect_to_instagram", str41, (String) null, (java.util.Map) null));
                strA04 = K5W.A00(2zL.A09, shareToInstagramButtonImplementation.A06);
                if (strA04 != null) {
                    K5S.A00(shareToInstagramButtonImplementation.A00, strA04, "com.instagram.android", true);
                    return;
                }
                return;
            case 64:
                ShareToLineButtonImplementation shareToLineButtonImplementation = (ShareToLineButtonImplementation) this.A00;
                1PS r34 = shareToLineButtonImplementation.A01;
                strA03 = K5W.A00(2zL.A0A, shareToLineButtonImplementation.A05);
                if (strA03 != null) {
                    boolean zA1Z6 = shareToLineButtonImplementation.A03.A0e.A1Z();
                    K3q k3qA0k6 = Fv7.A0k();
                    FbUserSession fbUserSession23 = shareToLineButtonImplementation.A00;
                    String strA0j9 = null;
                    String strA0q6 = !zA1Z6 ? HqD.A0q(shareToLineButtonImplementation.A03) : null;
                    ThreadSummary threadSummary10 = shareToLineButtonImplementation.A03;
                    if (!zA1Z6) {
                        threadKey5 = threadSummary10.A0c;
                        if (threadKey5 != null) {
                        }
                        String strA0l11 = HqA.A0l(threadSummary10);
                        String str42 = shareToLineButtonImplementation.A02.parentSurface;
                        if (zA1Z6) {
                            str11 = "community_direct_invite_sheet";
                        } else {
                            str11 = "direct_invite_sheet";
                        }
                        k3qA0k6.A03(fbUserSession23, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j9, strA0l11, strA0q6, (String) null, "redirect_to_line_row", str11, "redirect_to_line", str42, (String) null, (java.util.Map) null));
                        context3 = r34.A0B;
                        str10 = "jp.naver.line.android";
                        K5S.A00(context3, strA03, str10, false);
                        return;
                    }
                    threadKey5 = threadSummary10.A0e;
                    strA0j9 = 18m.A0j(threadKey5);
                    String strA0l12 = HqA.A0l(threadSummary10);
                    String str43 = shareToLineButtonImplementation.A02.parentSurface;
                    if (zA1Z6) {
                        str11 = "community_direct_invite_sheet";
                    } else {
                        str11 = "direct_invite_sheet";
                    }
                    k3qA0k6.A03(fbUserSession23, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j9, strA0l12, strA0q6, (String) null, "redirect_to_line_row", str11, "redirect_to_line", str43, (String) null, (java.util.Map) null));
                    context3 = r34.A0B;
                    str10 = "jp.naver.line.android";
                    K5S.A00(context3, strA03, str10, false);
                    return;
                }
                return;
            case 65:
                ShareToTelegramButtonImplementation shareToTelegramButtonImplementation = (ShareToTelegramButtonImplementation) this.A00;
                1PS r35 = shareToTelegramButtonImplementation.A01;
                strA03 = K5W.A00(2zL.A0E, shareToTelegramButtonImplementation.A05);
                if (strA03 != null) {
                    boolean zA1Z7 = shareToTelegramButtonImplementation.A03.A0e.A1Z();
                    K3q k3qA0k7 = Fv7.A0k();
                    FbUserSession fbUserSession24 = shareToTelegramButtonImplementation.A00;
                    String strA0j10 = null;
                    String strA0q7 = !zA1Z7 ? HqD.A0q(shareToTelegramButtonImplementation.A03) : null;
                    ThreadSummary threadSummary11 = shareToTelegramButtonImplementation.A03;
                    if (!zA1Z7) {
                        threadKey4 = threadSummary11.A0c;
                        if (threadKey4 != null) {
                        }
                        String strA0l13 = HqA.A0l(threadSummary11);
                        String str44 = shareToTelegramButtonImplementation.A02.parentSurface;
                        if (zA1Z7) {
                            str9 = "community_direct_invite_sheet";
                        } else {
                            str9 = "direct_invite_sheet";
                        }
                        k3qA0k7.A03(fbUserSession24, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j10, strA0l13, strA0q7, (String) null, "redirect_to_telegram_row", str9, "redirect_to_telegram", str44, (String) null, (java.util.Map) null));
                        context3 = r35.A0B;
                        str10 = "org.telegram.messenger";
                        K5S.A00(context3, strA03, str10, false);
                        return;
                    }
                    threadKey4 = threadSummary11.A0e;
                    strA0j10 = 18m.A0j(threadKey4);
                    String strA0l14 = HqA.A0l(threadSummary11);
                    String str45 = shareToTelegramButtonImplementation.A02.parentSurface;
                    if (zA1Z7) {
                        str9 = "community_direct_invite_sheet";
                    } else {
                        str9 = "direct_invite_sheet";
                    }
                    k3qA0k7.A03(fbUserSession24, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j10, strA0l14, strA0q7, (String) null, "redirect_to_telegram_row", str9, "redirect_to_telegram", str45, (String) null, (java.util.Map) null));
                    context3 = r35.A0B;
                    str10 = "org.telegram.messenger";
                    K5S.A00(context3, strA03, str10, false);
                    return;
                }
                return;
            case 66:
                ShareToWhatsappButtonImplementation shareToWhatsappButtonImplementation = (ShareToWhatsappButtonImplementation) this.A00;
                1PS r36 = shareToWhatsappButtonImplementation.A01;
                String strA06 = K5W.A00(2zL.A0F, shareToWhatsappButtonImplementation.A05);
                if (strA06 != null) {
                    boolean zA1Z8 = shareToWhatsappButtonImplementation.A03.A0e.A1Z();
                    K3q k3qA0k8 = Fv7.A0k();
                    FbUserSession fbUserSession25 = shareToWhatsappButtonImplementation.A00;
                    String strA0j11 = null;
                    String strA0q8 = !zA1Z8 ? HqD.A0q(shareToWhatsappButtonImplementation.A03) : null;
                    ThreadSummary threadSummary12 = shareToWhatsappButtonImplementation.A03;
                    if (!zA1Z8) {
                        threadKey3 = threadSummary12.A0c;
                        if (threadKey3 != null) {
                        }
                        String strA0l15 = HqA.A0l(threadSummary12);
                        String str46 = shareToWhatsappButtonImplementation.A02.parentSurface;
                        if (zA1Z8) {
                            str8 = "community_direct_invite_sheet";
                        } else {
                            str8 = "direct_invite_sheet";
                        }
                        k3qA0k8.A03(fbUserSession25, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j11, strA0l15, strA0q8, (String) null, "redirect_to_whatsapp_row", str8, "redirect_to_whatsapp", str46, (String) null, (java.util.Map) null));
                        K5S.A00(r36.A0B, strA06, "com.whatsapp", true);
                        return;
                    }
                    threadKey3 = threadSummary12.A0e;
                    strA0j11 = 18m.A0j(threadKey3);
                    String strA0l16 = HqA.A0l(threadSummary12);
                    String str47 = shareToWhatsappButtonImplementation.A02.parentSurface;
                    if (zA1Z8) {
                        str8 = "community_direct_invite_sheet";
                    } else {
                        str8 = "direct_invite_sheet";
                    }
                    k3qA0k8.A03(fbUserSession25, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j11, strA0l16, strA0q8, (String) null, "redirect_to_whatsapp_row", str8, "redirect_to_whatsapp", str47, (String) null, (java.util.Map) null));
                    K5S.A00(r36.A0B, strA06, "com.whatsapp", true);
                    return;
                }
                return;
            case 67:
                csz.A0n(view);
                ChatHostInviteEntryPointImplementation chatHostInviteEntryPointImplementation = (ChatHostInviteEntryPointImplementation) this.A00;
                ParcelableSecondaryData parcelableSecondaryData = chatHostInviteEntryPointImplementation.A06;
                Long l3 = null;
                CommunityExtraData communityExtraDataA0Z = parcelableSecondaryData != null ? HqC.A0Z(parcelableSecondaryData) : null;
                4HX.A0H();
                Context context20 = chatHostInviteEntryPointImplementation.A00;
                0YG r37 = chatHostInviteEntryPointImplementation.A01;
                if (r37 == null) {
                    throw 001.A0P();
                }
                6gi r38 = new 6gi("com.bloks.www.messenger.cm.chat_hosts.invitation.host_picker");
                r38.A02("group_id", communityExtraDataA0Z != null ? communityExtraDataA0Z.A07 : null);
                r38.A02("community_id", String.valueOf(communityExtraDataA0Z != null ? Long.valueOf(communityExtraDataA0Z.A00) : null));
                r38.A02("thread_id", String.valueOf(communityExtraDataA0Z != null ? communityExtraDataA0Z.A05 : null));
                r38.A02("entrypoint", "messenger_community_messaging:chat_host_list");
                r38.A02(ANQ.A00(123), 18j.A00(695));
                QJk.A06(context20, r37, r38.A00(), 85, 85);
                K3q k3qA0W = HqC.A0W(chatHostInviteEntryPointImplementation.A03);
                FbUserSession fbUserSession26 = chatHostInviteEntryPointImplementation.A02;
                String strValueOf = String.valueOf(communityExtraDataA0Z != null ? Long.valueOf(communityExtraDataA0Z.A00) : null);
                if (communityExtraDataA0Z != null) {
                    str = communityExtraDataA0Z.A07;
                    l3 = communityExtraDataA0Z.A05;
                } else {
                    str = null;
                }
                k3qA0W.A03(fbUserSession26, new CommunityMessagingLoggerModel((JHL) null, 2zL.A0f, strValueOf, str, String.valueOf(l3), (String) null, "invite_host_button", "chat_host_list", "render_chat_members_to_be_invited_as_host", (String) null, (String) null, (java.util.Map) null));
                return;
            case 68:
                CommunityNavigationThreadSettingsRow communityNavigationThreadSettingsRow = (CommunityNavigationThreadSettingsRow) this.A00;
                CommunityNavigationThreadSettingsRow.A00(communityNavigationThreadSettingsRow.A01, communityNavigationThreadSettingsRow);
                return;
            case 69:
                j3f = (J35) this.A00;
                0MK r39 = ((J35) j3f).A01.A00;
                Jh1 jh1 = (Jh1) r39.get();
                FbUserSession fbUserSession27 = ((J35) j3f).A00;
                if (fbUserSession27 == null) {
                    csz.A0x("fbUserSession");
                } else {
                    19I.A0H(jh1.A00);
                    boolean z8 = !18n.A1S(((2ur) 1DJ.A06(fbUserSession27, 164043)).A01("keyboard_smartcompose_enabled"), true);
                    Jh1 jh2 = (Jh1) r39.get();
                    FbUserSession fbUserSession28 = ((J35) j3f).A00;
                    if (fbUserSession28 != null) {
                        19I.A0H(jh2.A00);
                        ((2ur) 1DJ.A06(fbUserSession28, 164043)).A04("keyboard_smartcompose_enabled", z8);
                        j3f.A1q();
                        return;
                    }
                    csz.A0x("fbUserSession");
                }
                throw 0S4.createAndThrow();
            case 70:
                JVM jvm = (JVM) ANS.A0j(this.A00);
                if (jvm.A01 != null) {
                    jvm.A00();
                }
                jvm.A01 = 18l.A0f();
                0K2 r40 = 1Nf.A00(jvm.A00).A5Z(18j.A00(2189));
                if (r40.isSampled()) {
                    HqA.A1D(r40, String.valueOf(jvm.A01));
                    r40.EAs();
                    return;
                }
                return;
            case 71:
                preference = (Preference) this.A00;
                onPreferenceClickListener = preference.getOnPreferenceClickListener();
                if (onPreferenceClickListener == null) {
                    throw 001.A0P();
                }
                onPreferenceClickListener.onPreferenceClick(preference);
                return;
            case 72:
                Context contextA06 = Fv3.A06(this.A00);
                Serializable serializable = JDt.A03;
                Intent intentA0K = 18k.A0K(contextA06, BlockPeopleActivityV2.class);
                intentA0K.putExtra("block_people_type", serializable);
                0e7.A09(contextA06, intentA0K);
                return;
            case 73:
                09v r41 = 18l.A0Q();
                Context context21 = ((EarlyAccessSetting) this.A00).A00;
                csz.A0n(context21);
                r41.A0A(context21, 18k.A0K(context21, EarlyAccessSettingActivity.class));
                return;
            case 74:
                csz.A0n(view);
                r5 = 2C2.A00(view);
                if (r5.E4M()) {
                    String str48 = ((VerifyKeysInChatPrivacySettingRow) this.A00).A02;
                    csz.A0n(str48);
                    j3j = new J3G();
                    HqE.A0y(j3j, str48);
                    strA00 = "VerifyKeysInChatSettingFragment";
                    HqA.A16(j3j, r5, strA00);
                    return;
                }
                return;
            case 75:
                HvX hvX = ((J3G) this.A00).A00;
                if (hvX == null) {
                    csz.A0x("viewModel");
                    throw 0S4.createAndThrow();
                }
                Yoq yoq = hvX.A00;
                do {
                    value = yoq.getValue();
                } while (!yoq.AYl(value, Fv3.A0t(001.A1V(value))));
                return;
            case 76:
                190.A03(115174);
                FamilyCenterSetting familyCenterSetting = (FamilyCenterSetting) this.A00;
                FbUserSession fbUserSession29 = familyCenterSetting.A01;
                K2T.A00(fbUserSession29, "FamilyCenter");
                Jcq.A00(familyCenterSetting.A00, fbUserSession29, JG4.A04, (String) null, HqK.A06(66), HqP.A01(74));
                return;
            case 77:
            case 78:
                IzP izP = (IzP) this.A00;
                izP.A02.EkE(izP.A03);
                return;
            case 79:
                csz.A0n(view);
                r5 = 2C2.A00(view);
                j3j = new J3d();
                strA00 = "ContactCardPreferenceFragment";
                HqA.A16(j3j, r5, strA00);
                return;
            case 80:
                csz.A0n(view);
                HideContactPrivacyControlSettingsRow hideContactPrivacyControlSettingsRow = (HideContactPrivacyControlSettingsRow) this.A00;
                Jqc jqc = (Jqc) 19I.A0F(hideContactPrivacyControlSettingsRow.A04);
                FbUserSession fbUserSession30 = hideContactPrivacyControlSettingsRow.A02;
                csz.A0n(fbUserSession30);
                String str49 = jqc.A01;
                if (str49 != null) {
                    0K2 r42 = 1Nf.A00(fbUserSession30).A5Z("msg_setting_privacy_event");
                    if (r42.isSampled()) {
                        r42.A9w("msg_setting_privacy_session_id", str49);
                        r42.A9w("event", "item_click");
                        r42.A8Y("position", 2L);
                        r42.A7o(JGg.A01, "item");
                        r42.EAs();
                    }
                }
                r5 = 2C2.A00(view);
                j3j = new J3j();
                strA00 = "HiddenContactListFragment";
                HqA.A16(j3j, r5, strA00);
                return;
            case 81:
                IyO iyO = (IyO) this.A00;
                JhC jhC = iyO.A01;
                boolean z9 = !iyO.A06;
                J3d j3d = jhC.A00;
                if (j3d.A01 == null) {
                    csz.A0x("shareContactPrivacyControlLogger");
                } else {
                    FbUserSession fbUserSession31 = j3d.A00;
                    if (fbUserSession31 == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        JSA jsa = j3d.A02;
                        if (jsa != null) {
                            if (!jsa.A06) {
                                2Cp.A00(jsa.A04, HqC.A0s(jsa.A01));
                                jsa.A06 = true;
                            }
                            19I.A0H(jsa.A02);
                            31m r43 = new 31m(7Bs.A0S(fbUserSession31));
                            5He r44 = ((MailboxFeature) r43).mMailboxApiHandleMetaProvider.Amp(0);
                            MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r44);
                            MailboxFutureImpl mailboxFutureImplA04 = 390.A03(r44);
                            if (r44.Faj(new HLn(1, r43, mailboxFutureImplA04, mailboxFutureImplA03, z9))) {
                                return;
                            }
                            mailboxFutureImplA03.cancel(false);
                            mailboxFutureImplA04.cancel(false);
                            return;
                        }
                        csz.A0x("contactCardPreferenceManager");
                    }
                }
                throw 0S4.createAndThrow();
            case 82:
                IzJ izJ = (IzJ) this.A00;
                izJ.A00.FCL(izJ.A06);
                return;
            case 83:
            case 84:
            default:
                ((InterfaceC0732Koj) this.A00).ETT(null);
                return;
            case 85:
                I1B i1b = ((ItN) this.A00).A00.A00;
                boolean z10 = !i1b.A06;
                FbUserSession fbUserSession32 = i1b.A01;
                if (fbUserSession32 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                JMb jMb = (JMb) 1DJ.A06(fbUserSession32, 115725);
                String strValueOf2 = String.valueOf(i1b.A00);
                JhM jhM = new JhM(i1b);
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                graphQlQueryParamSetA0Q.A04("enable_proactive_meta_ai_in_chat", Boolean.valueOf(z10));
                graphQlQueryParamSetA0Q.A06("thread_id", strValueOf2);
                HqA.A08(jMb.A00, 65620).Ank(new KGe(jhM, 13), new KGh(jMb, jhM, 4), 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(Ia5.class, "ProactiveMetaAiThreadMutation", (String) null, (String) null, "fbandroid", KiX.A00, -884437770, 0, 446239983L, 446239983L, false)), 19I.A0G(jMb.A01));
                return;
            case 86:
                preference = (Preference) this.A00;
                onPreferenceClickListener = preference.getOnPreferenceClickListener();
                if (onPreferenceClickListener == null) {
                    throw 001.A0P();
                }
                onPreferenceClickListener.onPreferenceClick(preference);
                return;
            case 87:
                IyP iyP = (IyP) this.A00;
                L6P l6pAMk = iyP.A00.AHD().AMk();
                J3R j3r = iyP.A01;
                if (l6pAMk.Av0() == null || (strAv0 = l6pAMk.Av0()) == null) {
                    return;
                }
                switch (strAv0.hashCode()) {
                    case -1717948993:
                        if (!strAv0.equals("OPEN_MESSENGER_COMMUNITY_STANDARDS") || (interfaceC1129KvACTW = l6pAMk.CTW()) == null) {
                            return;
                        }
                        JzU jzU = (JzU) 18k.A0q(j3r.A07);
                        FbUserSession fbUserSession33 = j3r.A01;
                        if (fbUserSession33 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        if (interfaceC1129KvACTW.CqL() != null && HqB.A1b(jzU.A03) && HqB.A1b(jzU.A07)) {
                            String strCqL = interfaceC1129KvACTW.CqL();
                            csz.A0p(strCqL);
                            Uri uriA06 = null;
                            try {
                                uriA06 = 09E.A04(strCqL);
                                break;
                            } catch (SecurityException | UnsupportedOperationException unused4) {
                            }
                            if (uriA06 != null) {
                                JzU.A00(jzU).A1r(uriA06);
                                19I.A0H(jzU.A01);
                                K2F.A01(fbUserSession33, "OPEN_MESSENGER_COMMUNITY_STANDARDS", (String) 18k.A0o(Optional.fromNullable(jzU.A07)), (String) null);
                                return;
                            }
                            return;
                        }
                        return;
                    case -1104620311:
                        if (!strAv0.equals("MUTE_CONVERSATION") || (interfaceC1536L4dCLB = l6pAMk.CLB()) == null) {
                            return;
                        }
                        JzU jzU2 = (JzU) 18k.A0q(j3r.A07);
                        FbUserSession fbUserSession34 = j3r.A01;
                        if (fbUserSession34 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        ThreadKey threadKeyA01 = JzU.A01(interfaceC1536L4dCLB, jzU2);
                        if (threadKeyA01 != null && HqB.A1b(jzU2.A03) && HqB.A1b(jzU2.A07)) {
                            J3R j3rA00 = JzU.A00(jzU2);
                            InterfaceC0667Kng interfaceC0667Kng = jzU2.A04;
                            csz.A0o(interfaceC0667Kng);
                            190.A03(115910);
                            j3rA00.requireContext();
                            FbUserSession fbUserSession35 = j3rA00.A01;
                            if (fbUserSession35 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            K3a.A01(Fv3.A0C(j3rA00), fbUserSession35, threadKeyA01, JEJ.A03, interfaceC0667Kng, "sinbox_mute_convo");
                            19I.A0H(jzU2.A01);
                            K2F.A01(fbUserSession34, "MUTE_CONVERSATION", (String) 18k.A0o(Optional.fromNullable(jzU2.A07)), interfaceC1536L4dCLB.CuT());
                            return;
                        }
                        return;
                    case 892055203:
                        if (strAv0.equals("MESSENGER_APPEAL_REPORT_DECISION")) {
                            JzU jzU3 = (JzU) 18k.A0q(j3r.A07);
                            FbUserSession fbUserSession36 = j3r.A01;
                            if (fbUserSession36 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            if (HqB.A1b(jzU3.A03)) {
                                J3R j3rA01 = JzU.A00(jzU3);
                                if (l6pAMk.CFM() != null && (bundle = ((Fragment) j3rA01).mArguments) != null && (string = bundle.getString("item_id")) != null && string.length() != 0 && (l5rCFM = l6pAMk.CFM()) != null) {
                                    Jhp jhp = new Jhp(j3rA01);
                                    Bundle bundle2 = ((Fragment) j3rA01).mArguments;
                                    if (bundle2 == null || (string2 = bundle2.getString("item_id")) == null) {
                                        throw 001.A0Q("Required value was null.");
                                    }
                                    Bundle bundleA07 = 001.A06();
                                    bundleA07.putString("item_id", string2);
                                    bundleA07.putString("key_reason_screen_title", l5rCFM.DJW());
                                    bundleA07.putStringArray("key_reason_screen_reasons_desc", (String[]) 1R6.A02(l5rCFM.Cpi()).toArray(new String[0]));
                                    bundleA07.putStringArray("key_reason_screen_reasons_value", (String[]) 1R6.A02(l5rCFM.Cpj()).toArray(new String[0]));
                                    bundleA07.putString("key_reason_screen_button_label", l5rCFM.BBZ());
                                    J3O j3o = new J3O();
                                    j3o.setArguments(bundleA07);
                                    j3o.A01 = jhp;
                                    08j r45 = Fv3.A0B(((Fragment) j3rA01).mFragmentManager);
                                    r45.A0S(j3o, "MessengerSupportInboxItemDetailReasonFragment", 2131429349);
                                    r45.A0X("MessengerSupportInboxItemDetailReasonFragment");
                                    r45.A06();
                                }
                            }
                            19I.A0H(jzU3.A01);
                            K2F.A01(fbUserSession36, "MESSENGER_APPEAL_REPORT_DECISION", (String) 18k.A0o(Optional.fromNullable(jzU3.A07)), (String) null);
                            return;
                        }
                        return;
                    case 1801227357:
                        if (!strAv0.equals("BLOCK_USER") || (interfaceC1127Kv8B8z = l6pAMk.B8z()) == null) {
                            return;
                        }
                        JzU jzU4 = (JzU) 18k.A0q(j3r.A07);
                        FbUserSession fbUserSession37 = j3r.A01;
                        if (fbUserSession37 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        if (!HqB.A1b(jzU4.A03) || !HqB.A1b(jzU4.A07) || interfaceC1127Kv8B8z.CuT() == null || (userA0f = HqD.A0f(HqC.A0v(fbUserSession37), interfaceC1127Kv8B8z.CuT())) == null) {
                            return;
                        }
                        J3R j3rA02 = JzU.A00(jzU4);
                        InterfaceC0792Kph interfaceC0792Kph = jzU4.A06;
                        InterfaceC0697KoA interfaceC0697KoA = jzU4.A05;
                        csz.A0o(interfaceC0792Kph);
                        csz.A0f(interfaceC0697KoA);
                        if (j3rA02.getActivity() != null) {
                            K5p k5pA00 = K5p.A00(j3rA02);
                            FbUserSession fbUserSession38 = j3rA02.A01;
                            if (fbUserSession38 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            k5pA00.A0A(Fv3.A0C(j3rA02), fbUserSession38, JGJ.A0U, JG8.A0H, (InterfaceC0761KpC) null, interfaceC0697KoA, interfaceC0792Kph, userA0f);
                        }
                        19I.A0H(jzU4.A01);
                        K2F.A01(fbUserSession37, "BLOCK_USER", (String) 18k.A0o(Optional.fromNullable(jzU4.A07)), userA0f.A18);
                        return;
                    default:
                        return;
                }
            case 88:
                csz.A0n(view);
                InternalSettingImplementation internalSettingImplementation = (InternalSettingImplementation) this.A00;
                Context contextA09 = 18l.A08(view);
                Rgy rgy = (Rgy) 19I.A0F(internalSettingImplementation.A01);
                Intent className = 4HW.A0D().setClassName(rgy.A00, QJC.A00(152));
                csz.A0a(className);
                Fv7.A16(contextA09, Rgy.A00(className, rgy));
                return;
            case 89:
                J3h j3h = (J3h) this.A00;
                RequestPermissionsConfig requestPermissionsConfig2 = new RequestPermissionsConfig(2, (String) null, j3h.requireContext().getString(2132039369), 001.A0z(), true, true, false);
                Ser ser = j3h.A03;
                if (ser == null) {
                    csz.A0x("runtimePermissionsManager");
                    throw 0S4.createAndThrow();
                }
                ser.AZU(requestPermissionsConfig2, new JBW(j3h, 1), 7lh.A00);
                return;
            case 90:
                1rW r46 = ((J3Z) this.A00).A01;
                if (r46 == null) {
                    throw 001.A0P();
                }
                Preference preferenceA0N = r46.A0N();
                preferenceA0N.getOnPreferenceClickListener().onPreferenceClick(preferenceA0N);
                return;
            case 91:
                j3f = (J3Z) this.A00;
                1rW r47 = ((J3Z) j3f).A01;
                if (r47 == null) {
                    throw 001.A0P();
                }
                1Dh r48 = 1FI.A2u;
                1rW.A0B(r47.A0O(), r47, r48, !HqB.A1a(r47, r48, false));
                zA1B = HqB.A1a(r47, r48, false);
                j = 25;
                J3Z.A09(j3f, j, zA1B);
                j3f.A1q();
                return;
            case 92:
                1rW r49 = ((J3Z) this.A00).A01;
                if (r49 == null) {
                    throw 001.A0P();
                }
                Preference preferenceA0P = r49.A0P();
                preferenceA0P.getOnPreferenceClickListener().onPreferenceClick(preferenceA0P);
                return;
            case 93:
                j3f = (J3Z) this.A00;
                1rW r110 = ((J3Z) j3f).A01;
                if (r110 == null) {
                    throw 001.A0P();
                }
                boolean z11 = !7Z8.A01((7Z8) 1DJ.A06(r110.A09, 114976));
                FbUserSession fbUserSession39 = r110.A09;
                7Z8 r50 = (7Z8) 1DJ.A06(fbUserSession39, 114976);
                7Z8.A00(r50, z11);
                19I.A0H(r50.A02);
                FbUserSession fbUserSession40 = r50.A00;
                if (1rb.A01(fbUserSession40)) {
                    ((K3z) 19I.A0F(r50.A04)).A04(fbUserSession40, z11, JfB.A00);
                } else {
                    8JM r51 = (8JM) 19I.A0F(r50.A03);
                    C0170KTu c0170KTu = C0170KTu.A00;
                    5He r52 = ((MailboxFeature) r51).mMailboxApiHandleMetaProvider.Amp(0);
                    MailboxFutureImpl mailboxFutureImplA06 = 390.A05(r52, c0170KTu);
                    if (!r52.Faj(new HrZ(3, r51, mailboxFutureImplA06, z11))) {
                        mailboxFutureImplA06.cancel(false);
                    }
                }
                1rW.A0C(r110.A0Q(), z11);
                zA1B = 7Z8.A01((7Z8) 1DJ.A06(fbUserSession39, 114976));
                j = 21;
                J3Z.A09(j3f, j, zA1B);
                j3f.A1q();
                return;
            case 94:
                j3f = (J3Z) this.A00;
                1rW r53 = ((J3Z) j3f).A01;
                if (r53 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                boolean z12 = !r53.A13();
                JtZ jtZ = (JtZ) 19I.A0F(r53.A0C);
                FbUserSession fbUserSession41 = r53.A09;
                18l.A1M(19I.A0B(jtZ.A01), 1FI.A2v, z12);
                19I.A0H(jtZ.A02);
                if (1rb.A01(fbUserSession41)) {
                    ((K3z) 19I.A0F(jtZ.A03)).A04(fbUserSession41, z12, JfB.A01);
                } else {
                    MailboxFeature mailboxFeatureA0W2 = HqA.A0W(fbUserSession41, 99023);
                    C0171KTv c0171KTv = C0171KTv.A00;
                    5He r54 = 18k.A0a(mailboxFeatureA0W2, 0);
                    MailboxFutureImpl mailboxFutureImplA07 = 390.A05(r54, c0171KTv);
                    18m.A15(mailboxFutureImplA07, r54, new PhW(1, mailboxFutureImplA07, mailboxFeatureA0W2, z12), false);
                }
                1rW.A0C(r53.A0R(), z12);
                FbUserSession fbUserSession42 = ((J3Z) j3f).A00;
                if (fbUserSession42 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                Bx2.A06(C9C.A0Y, fbUserSession42, (Long) null, 39C.A03("is_on", String.valueOf(r53.A13())), 350, 66, 3);
                zA1B = r53.A13();
                j = 12;
                J3Z.A09(j3f, j, zA1B);
                j3f.A1q();
                return;
            case 95:
                j3f = (J3Z) this.A00;
                1rW r55 = ((J3Z) j3f).A01;
                if (r55 == null) {
                    throw 001.A0P();
                }
                boolean z13 = !r55.A14();
                JOk jOk = (JOk) 1DJ.A06(r55.A09, 116118);
                18l.A1M(19I.A0B(jOk.A01), 1FI.A2w, z13);
                ((K3z) 19I.A0F(jOk.A02)).A04(jOk.A00, !z13, JfB.A02);
                1rW.A0C(r55.A0S(), z13);
                zA1B = r55.A14();
                j = 38;
                J3Z.A09(j3f, j, zA1B);
                j3f.A1q();
                return;
            case 96:
                j3f = (J3Z) this.A00;
                1rW r56 = ((J3Z) j3f).A01;
                if (r56 == null) {
                    throw 001.A0P();
                }
                boolean z14 = !r56.A15();
                JtZ jtZ2 = (JtZ) 19I.A0F(r56.A0C);
                FbUserSession fbUserSession43 = r56.A09;
                18l.A1M(19I.A0B(jtZ2.A01), 1FI.A31, z14);
                if (18k.A1Y(1B2.A09(), 36317234137804576L)) {
                    19I.A0H(jtZ2.A02);
                    if (1rb.A01(fbUserSession43)) {
                        ((K3z) 19I.A0F(jtZ2.A03)).A04(fbUserSession43, z14, JfB.A05);
                    } else {
                        mailboxFeatureA0W = HqA.A0W(fbUserSession43, 99023);
                        if (18k.A1Y(1B2.A09(), 36317234137804576L)) {
                            C0172KTw c0172KTw = C0172KTw.A00;
                            r4 = 18k.A0a(mailboxFeatureA0W, 0);
                            mailboxFutureImplA05 = 390.A05(r4, c0172KTw);
                            i = 5;
                        } else {
                            C0173KTx c0173KTx = C0173KTx.A00;
                            r4 = 18k.A0a(mailboxFeatureA0W, 0);
                            mailboxFutureImplA05 = 390.A05(r4, c0173KTx);
                            i = 3;
                        }
                        18m.A15(mailboxFutureImplA05, r4, new PhW(i, mailboxFutureImplA05, mailboxFeatureA0W, z14), false);
                    }
                } else {
                    mailboxFeatureA0W = HqA.A0W(fbUserSession43, 99023);
                    if (18k.A1Y(1B2.A09(), 36317234137804576L)) {
                        C0172KTw c0172KTw2 = C0172KTw.A00;
                        r4 = 18k.A0a(mailboxFeatureA0W, 0);
                        mailboxFutureImplA05 = 390.A05(r4, c0172KTw2);
                        i = 5;
                    } else {
                        C0173KTx c0173KTx2 = C0173KTx.A00;
                        r4 = 18k.A0a(mailboxFeatureA0W, 0);
                        mailboxFutureImplA05 = 390.A05(r4, c0173KTx2);
                        i = 3;
                    }
                    18m.A15(mailboxFutureImplA05, r4, new PhW(i, mailboxFutureImplA05, mailboxFeatureA0W, z14), false);
                }
                1rW.A0C(r56.A0T(), z14);
                zA1B = r56.A15();
                j = 11;
                J3Z.A09(j3f, j, zA1B);
                j3f.A1q();
                return;
            case 97:
                j3f = (J3Z) this.A00;
                1rW r57 = ((J3Z) j3f).A01;
                if (r57 == null) {
                    throw 001.A0P();
                }
                Preference preferenceA0U = r57.A0U();
                csz.A0t(preferenceA0U, "null cannot be cast to non-null type com.facebook.widget.prefs.CheckBoxOrSwitchPreference");
                TwoStatePreference twoStatePreference = (TwoStatePreference) preferenceA0U;
                twoStatePreference.setChecked(!r57.A16());
                twoStatePreference.getOnPreferenceClickListener().onPreferenceClick(twoStatePreference);
                j3f.A1q();
                return;
            case 98:
                j3f = (J3Z) this.A00;
                1rW r58 = ((J3Z) j3f).A01;
                if (r58 == null) {
                    throw 001.A0P();
                }
                boolean z15 = !r58.A17();
                ((JtZ) 19I.A0F(r58.A0C)).A00(r58.A09, z15);
                1rW.A0C(r58.A0V(), z15);
                zA1B = r58.A17();
                j = 9;
                J3Z.A09(j3f, j, zA1B);
                j3f.A1q();
                return;
            case 99:
                j3f = (J3Z) this.A00;
                r3 = ((J3Z) j3f).A01;
                if (r3 == null) {
                    throw 001.A0P();
                }
                r2 = 1FI.A34;
                z = !HqB.A1a(r3, r2, false);
                preferenceA0X = r3.A0W();
                1rW.A0B(preferenceA0X, r3, r2, z);
                j3f.A1q();
                return;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                j3f = (J3Z) this.A00;
                1rW r59 = ((J3Z) j3f).A01;
                if (r59 == null) {
                    throw 001.A0P();
                }
                if (!1rW.A0K(r59)) {
                    1rW.A0I(r59, false);
                } else {
                    ((7Z7) 190.A03(114961)).A01(r59.A09, (String) null, 0L);
                }
                j3f.A1q();
                return;
            case 101:
                j3f = (J3Z) this.A00;
                1rW r60 = ((J3Z) j3f).A01;
                if (r60 == null) {
                    throw 001.A0P();
                }
                boolean z16 = !((7ZA) 19I.A0F(r60.A0S)).A00();
                19I r61 = r60.A0S;
                7ZA r62 = (7ZA) 19I.A0F(r61);
                FbUserSession fbUserSession44 = r60.A09;
                18l.A1M(19I.A0B(r62.A00), 1FI.A39, z16);
                19I.A0H(r62.A01);
                if (1rb.A01(fbUserSession44)) {
                    ((K3z) 19I.A0F(r62.A02)).A03(fbUserSession44, Collections.singletonList(new JlS(HqE.A0E(z16), JfB.A0A, HqK.A06(83))));
                }
                1rW.A0C(r60.A0X(), z16);
                zA1B = ((7ZA) 19I.A0F(r61)).A00();
                j = 6;
                J3Z.A09(j3f, j, zA1B);
                j3f.A1q();
                return;
            case 102:
                j3f = (J3Z) this.A00;
                1rW r63 = ((J3Z) j3f).A01;
                if (r63 == null) {
                    throw 001.A0P();
                }
                boolean z17 = !r63.A19();
                7pV r64 = (7pV) 1DJ.A06(r63.A09, 114948);
                18l.A1M(ANT.A0S(r64.A01), 1FI.A3A, z17);
                ((K3z) 18k.A0n(r64.A02)).A04(r64.A00, !z17, JfB.A0B);
                1rW.A0C(r63.A0Y(), z17);
                zA1B = r63.A19();
                j = 40;
                J3Z.A09(j3f, j, zA1B);
                j3f.A1q();
                return;
            case 103:
                j3f = (J3Z) this.A00;
                r3 = ((J3Z) j3f).A01;
                if (r3 == null) {
                    throw 001.A0P();
                }
                r2 = 1FI.A3B;
                z = !HqD.A1U(r3, r2);
                preferenceA0X = r3.A0Z();
                1rW.A0B(preferenceA0X, r3, r2, z);
                j3f.A1q();
                return;
            case 104:
                1rW r65 = ((J3Z) this.A00).A01;
                if (r65 == null) {
                    throw 001.A0P();
                }
                r65.A0y(!r65.A10());
                return;
            case 105:
                j3f = (J3Z) this.A00;
                r3 = ((J3Z) j3f).A01;
                if (r3 == null) {
                    throw 001.A0P();
                }
                r2 = 1FI.A3C;
                z = !HqD.A1U(r3, r2);
                preferenceA0X = r3.A0X();
                1rW.A0B(preferenceA0X, r3, r2, z);
                j3f.A1q();
                return;
            case 106:
                j3f = (J3Z) this.A00;
                1rW r66 = ((J3Z) j3f).A01;
                if (r66 == null) {
                    throw 001.A0P();
                }
                r66.A0x(!1rd.A00(r66.A09));
                j3f.A1q();
                return;
            case 107:
                j3f = (J3Z) this.A00;
                1rW r67 = ((J3Z) j3f).A01;
                if (r67 == null) {
                    throw 001.A0P();
                }
                boolean z18 = !r67.A1A();
                JtZ jtZ3 = (JtZ) 19I.A0F(r67.A0C);
                FbUserSession fbUserSession45 = r67.A09;
                18l.A1M(19I.A0B(jtZ3.A01), 1FI.A3G, z18);
                19I.A0H(jtZ3.A02);
                if (1rb.A01(fbUserSession45)) {
                    ((K3z) 19I.A0F(jtZ3.A03)).A04(fbUserSession45, z18, JfB.A03);
                } else {
                    MailboxFeature mailboxFeatureA0W3 = HqA.A0W(fbUserSession45, 99023);
                    C0175KTz c0175KTz = C0175KTz.A00;
                    5He r68 = 18k.A0a(mailboxFeatureA0W3, 0);
                    MailboxFutureImpl mailboxFutureImplA08 = 390.A05(r68, c0175KTz);
                    18m.A15(mailboxFutureImplA08, r68, new PhW(4, mailboxFutureImplA08, mailboxFeatureA0W3, z18), false);
                }
                1rW.A0C(r67.A0d(), z18);
                zA1B = r67.A1A();
                j = 10;
                J3Z.A09(j3f, j, zA1B);
                j3f.A1q();
                return;
            case 108:
                j3f = (J3Z) this.A00;
                1rW r69 = ((J3Z) j3f).A01;
                if (r69 == null) {
                    throw 001.A0P();
                }
                boolean z19 = !r69.A12();
                JlR jlR = (JlR) 19I.A0F(r69.A0N);
                FbUserSession fbUserSession46 = r69.A09;
                18l.A1M(19I.A0B(jlR.A00), 1FI.A3I, z19);
                19I.A0H(jlR.A01);
                if (1rb.A01(fbUserSession46)) {
                    ((K3z) 19I.A0F(jlR.A02)).A04(fbUserSession46, z19, JfB.A07);
                } else {
                    MailboxFeature mailboxFeatureA0W4 = HqA.A0W(fbUserSession46, 99023);
                    KU1 ku1 = KU1.A00;
                    5He r70 = 18k.A0a(mailboxFeatureA0W4, 0);
                    MailboxFutureImpl mailboxFutureImplA09 = 390.A05(r70, ku1);
                    18m.A15(mailboxFutureImplA09, r70, new PhW(7, mailboxFutureImplA09, mailboxFeatureA0W4, z19), false);
                }
                1rW.A0C(r69.A0i(), z19);
                zA1B = r69.A12();
                j = 16;
                J3Z.A09(j3f, j, zA1B);
                j3f.A1q();
                return;
            case 109:
                j3f = (J3Z) this.A00;
                1rW r71 = ((J3Z) j3f).A01;
                if (r71 == null) {
                    throw 001.A0P();
                }
                boolean z20 = !r71.A1B();
                ((JUr) 1DJ.A06(r71.A09, 116116)).A00(z20);
                1rW.A0C(r71.A0e(), z20);
                zA1B = r71.A1B();
                j = 19;
                J3Z.A09(j3f, j, zA1B);
                j3f.A1q();
                return;
        }
    }
}
