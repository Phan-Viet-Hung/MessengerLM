package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.preference.TwoStatePreference;
import android.view.View;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.bloks.common.session.actingaccount.BiiMPageAuthFetchGating;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.accountpassword.AccountPasswordSetupActivity;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.upsell.activity.StorageSettingsEbUpsellActivity;
import com.facebook.messaging.encryptedbackups.nux.activity.EncryptedBackupsNuxActivity;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.messaging.integrity.frx.ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.messengerprefs.notif.quiethours.QuietHoursPreferenceActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.audience.picker.MontageAudiencePickerActivity;
import com.facebook.messaging.montage.blocking.MontageHiddenUsersActivity;
import com.facebook.messaging.nativepagereply.plugins.datapermissions.mesettings.BusinessInboxDataPermissionsSetting;
import com.facebook.messaging.notify.plugins.settings.mesetting.NotificationsAndSoundsSetting;
import com.facebook.messaging.peopletab.actionsheet.FriendRequestPromoActionMenuDialogFragment;
import com.facebook.messaging.presence.settings.activestatus.pausedialog.ActiveStatusPauseBottomSheetDialog;
import com.facebook.messaging.privacy.plugins.core.mesetting.PrivacyShortcutsSetting;
import com.facebook.messaging.privacycheckup.plugins.privacysection.impl.PrivacyCheckupSettingRow;
import com.facebook.messaging.privacycheckup.plugins.privacysection.permanent.PrivacyCheckupPermanentEntrypointRow;
import com.facebook.messaging.professionalmode.businesstools.plugins.enablementexperience.mesettings.ProModeBusinessToolsSetting;
import com.facebook.messaging.professionalmode.businesstools.settings.ProModeBusinessToolsSettingsActivity;
import com.facebook.messaging.professionalmode.businesstools.upsell.ProModeBusinessToolsUpsellBottomSheet;
import com.facebook.messaging.protectipaddress.plugins.core.privacysettings.PrivacySettingsIpAddressProtectionRow;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.qrcode.plugins.mesettings.QrCodeSetting;
import com.facebook.messaging.questhub.plugins.entrypoint.questsetting.nonowner.QuestHubNonOwnerSetting;
import com.facebook.messaging.reels.unreadsettings.UnreadReelsSettingsActivity;
import com.facebook.messaging.reels.unreadviewer.UnreadReelsViewerActionMenuDialogFragment;
import com.facebook.messaging.smartreply.plugins.mesettings.SmartReplyMeSettings;
import com.facebook.messaging.wellbeing.harmfulcontent.safewebsitebrowsing.plugins.privacysettings.safewebsitebrowsingprivacysettings.SafeWebsiteBrowsingPrivacySettings;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.privacysettings.RestrictedListPrivacySettings;
import com.facebook.messaging.wellbeing.spectra.contacts.view.SpectraContactsActivity;
import com.facebook.messaging.wellbeing.spectra.plugins.settings.mesettings.contact.impl.ContactSetting;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.payments.p2p.messenger.plugins.settings.mesettings.PaymentsMeSetting;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQ5 implements InterfaceC0805Kpv {
    public final int $t;
    public final Object A00;

    public KQ5(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static KQ5 A00(Object obj, int i) {
        return new KQ5(obj, i);
    }

    public static void A01(HBu hBu, Object obj, int i) {
        hBu.A04 = new KQ5(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:341:0x0b5a  */
    /* JADX WARN: Code duplicated, block: B:347:0x0b78  */
    /* JADX WARN: Code duplicated, block: B:349:0x0b7c  */
    /* JADX WARN: Code duplicated, block: B:350:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:352:0x0b83  */
    @Override // X.InterfaceC0805Kpv
    public void onClick(View view) throws 0S4 {
        FriendRequestPromoActionMenuDialogFragment friendRequestPromoActionMenuDialogFragment;
        0YG parentFragmentManager;
        int i;
        ThreadKey threadKey;
        FbUserSession fbUserSession;
        KKK kkh;
        KLP klp;
        KCO kco;
        int i2;
        Function0 function0;
        boolean z;
        boolean z2;
        QJk qJkA0H;
        FbUserSessionImpl fbUserSessionImpl;
        String str;
        Qm7 qm7A00;
        Intent intentA0K;
        Context context;
        J3Z j3z;
        boolean zA1a;
        long j;
        String string;
        Intent intentA0K2;
        PointEditor pointEditorAddPointData;
        UserFlowLogger userFlowLoggerA0W;
        long j2;
        String str2;
        FbUserSession fbUserSession2;
        switch (this.$t) {
            case 0:
                1rW r3 = ((J3Z) this.A00).A01;
                if (r3 == null) {
                    throw 001.A0P();
                }
                1Dh r2 = 1FI.A35;
                if (!HqB.A1a(r3, r2, true)) {
                    1rW.A0B(r3.A0f(), r3, r2, true);
                    1rW.A0F(r3);
                    return;
                }
                JkE jkE = (JkE) 19I.A0F(r3.A0Q);
                FbUserSession fbUserSession3 = r3.A09;
                Context context2 = r3.A07;
                Jhv jhv = new Jhv(r3);
                User userA0c = HqE.A0c();
                HvU hvUA0V = HqE.A0V(context2, jkE.A00);
                hvUA0V.A0O(4HW.A0y(context2.getResources(), HqA.A0v(userA0c), 2132034143));
                HqB.A0p(context2.getResources(), hvUA0V, 2132034142);
                hvUA0V.A0G(new K6p(2, jhv, fbUserSession3, userA0c, jkE), 2132022448);
                hvUA0V.A05(K7g.A00);
                Fv4.A12(hvUA0V);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                j3z = (J3Z) this.A00;
                1rW r7 = j3z.A01;
                if (r7 == null) {
                    throw 001.A0P();
                }
                boolean z3 = !r7.A18();
                JRq jRq = (JRq) 1DJ.A06(r7.A09, 116114);
                18l.A1M(19I.A0B(jRq.A02), 1FI.A38, z3);
                19I.A0H(jRq.A01);
                FbUserSession fbUserSession4 = jRq.A00;
                0K2 r4 = HqB.A06(fbUserSession4).A5Z(18j.A00(2589));
                if (r4.isSampled()) {
                    r4.A7P("toggle_value", Boolean.valueOf(z3));
                    r4.EAs();
                }
                19I.A0H(jRq.A03);
                if (1rb.A01(fbUserSession4)) {
                    ((K3z) 19I.A0F(jRq.A05)).A04(fbUserSession4, z3, JfB.A06);
                } else {
                    MailboxFeature mailboxFeatureA0r = HqC.A0r(jRq.A04);
                    KU0 ku0 = KU0.A00;
                    5He r5 = 18k.A0a(mailboxFeatureA0r, 0);
                    MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r5, ku0);
                    18m.A15(mailboxFutureImplA05, r5, new PhW(6, mailboxFutureImplA05, mailboxFeatureA0r, z3), false);
                }
                1rW.A0C(r7.A0g(), z3);
                zA1a = r7.A18();
                j = 18;
                J3Z.A09(j3z, j, zA1a);
                j3z.A1q();
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                j3z = (J3Z) this.A00;
                JmD jmD = (JmD) 19I.A0F(j3z.A0I);
                FbUserSession fbUserSession5 = j3z.A00;
                if (fbUserSession5 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                1rW r6 = j3z.A01;
                if (r6 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                1Dh r8 = 1FI.A3H;
                boolean zA1a2 = HqB.A1a(r6, r8, true);
                boolean z4 = !HqB.A1a(r6, r8, true);
                1rW.A0B(r6.A0h(), r6, r8, z4);
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                graphQlQueryParamSetA0Q.A04("input", Boolean.valueOf(z4));
                19I.A0I(jmD.A03, new KYC(1, r6, fbUserSession5, jmD, zA1a2), HqD.A0k(graphQlQueryParamSetA0Q, new 1cl(Ib2.class, 4HV.A00(461), (String) null, (String) null, "fbandroid", C0519Kio.A00, 1214431447, 0, 2904971089L, 2904971089L, false), 4HX.A0J(fbUserSession5)));
                1rW r9 = j3z.A01;
                if (r9 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                zA1a = HqB.A1a(r9, r8, true);
                j = 17;
                J3Z.A09(j3z, j, zA1a);
                j3z.A1q();
                return;
            case 3:
                j3z = (J3Z) this.A00;
                1rW r10 = j3z.A01;
                if (r10 == null) {
                    throw 001.A0P();
                }
                boolean z5 = !((7Z9) 19I.A0F(r10.A0U)).A00();
                19I r11 = r10.A0U;
                7Z9 r12 = (7Z9) 19I.A0F(r11);
                FbUserSession fbUserSession6 = r10.A09;
                18l.A1M(19I.A0B(r12.A00), 1FI.A3R, z5);
                0MK r13 = HqA.A09(r12.A01);
                if (1rb.A01(fbUserSession6)) {
                    ((K3z) 19I.A0F(r12.A02)).A03(fbUserSession6, Collections.singletonList(new JlS(HqE.A0E(z5), JfB.A0K, HqK.A06(84))));
                } else if (((1rb) r13.get()).A06(fbUserSession6) || 18k.A1Y(18l.A0L(r13), 72343956687633232L)) {
                    MailboxFeature mailboxFeatureA0W = HqA.A0W(fbUserSession6, 99023);
                    KU2 ku2 = KU2.A00;
                    5He r14 = 18k.A0a(mailboxFeatureA0W, 0);
                    MailboxFutureImpl mailboxFutureImplA06 = 390.A05(r14, ku2);
                    18m.A15(mailboxFutureImplA06, r14, new PhW(11, mailboxFutureImplA06, mailboxFeatureA0W, z5), false);
                }
                1rW.A0C(r10.A0j(), z5);
                zA1a = ((7Z9) 19I.A0F(r11)).A00();
                j = 5;
                J3Z.A09(j3z, j, zA1a);
                j3z.A1q();
                return;
            case 4:
                j3z = (J3Z) this.A00;
                Jmk jmk = (Jmk) 19I.A0F(j3z.A0F);
                FbUserSession fbUserSession7 = j3z.A00;
                if (fbUserSession7 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                1rW r15 = j3z.A01;
                if (r15 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                1Dh r16 = 1FI.A3E;
                boolean zA1a3 = HqB.A1a(r15, r16, true);
                1rW.A0B(r15.A0b(), r15, r16, !zA1a3);
                GraphQlQueryParamSet graphQlQueryParamSetA0Q2 = 7Br.A0Q();
                graphQlQueryParamSetA0Q2.A04("input", Boolean.valueOf(zA1a3));
                19I.A0I(jmk.A04, new HsB(11, r15, fbUserSession7, jmk), HqD.A0k(graphQlQueryParamSetA0Q2, new 1cl(Iaz.class, "MessageReminderNotificationSettingMutation", (String) null, (String) null, "fbandroid", C0517Kim.A00, 1075055062, 0, 545653170L, 545653170L, false), 4HX.A0J(fbUserSession7)));
                1rW r1 = j3z.A01;
                if (r1 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                zA1a = HqB.A1a(r1, r16, true);
                j = 14;
                J3Z.A09(j3z, j, zA1a);
                j3z.A1q();
                return;
            case 5:
                1rW r0 = ((J3Z) this.A00).A01;
                if (r0 == null) {
                    throw 001.A0P();
                }
                r0.A0s().onClick();
                return;
            case 6:
                j3z = (J3Z) this.A00;
                1rW r17 = j3z.A01;
                if (r17 == null) {
                    throw 001.A0P();
                }
                1Dh r18 = 1FI.A3Z;
                1rW.A0B(r17.A0p(), r17, r18, !HqB.A1a(r17, r18, true));
                zA1a = HqB.A1a(r17, r18, true);
                j = 15;
                J3Z.A09(j3z, j, zA1a);
                j3z.A1q();
                return;
            case 7:
                1rW r19 = ((J3Z) this.A00).A01;
                if (r19 == null) {
                    throw 001.A0P();
                }
                1rW.A01(r19).A01(r19.A09, HqW.A02(r19, 54));
                return;
            case 8:
                1rW r20 = ((J3Z) this.A00).A01;
                if (r20 == null) {
                    throw 001.A0P();
                }
                r20.A0z(!r20.A1C());
                19I.A0H(r20.A0T);
                3lE.A00(r20.A09, (ThreadKey) null, "do_not_disturb_call_toggle");
                return;
            case 9:
                1rW r21 = ((J3Z) this.A00).A01;
                if (r21 == null) {
                    throw 001.A0P();
                }
                r21.A0y(!r21.A10());
                19I.A0H(r21.A0T);
                3lE.A00(r21.A09, (ThreadKey) null, "do_not_disturb_message_toggle");
                return;
            case 10:
                j3z = (J3Z) this.A00;
                1rW r22 = j3z.A01;
                if (r22 == null) {
                    throw 001.A0P();
                }
                boolean z6 = !r22.A1D();
                JRr jRr = (JRr) 1DJ.A06(r22.A09, 116112);
                18l.A1M(19I.A0B(jRr.A01), 1FI.A3T, z6);
                19I.A0H(jRr.A02);
                FbUserSession fbUserSession8 = jRr.A00;
                if (1rb.A01(fbUserSession8)) {
                    ((K3z) 19I.A0F(jRr.A05)).A04(fbUserSession8, z6, JfB.A08);
                } else {
                    MailboxFeature mailboxFeatureA0r2 = HqC.A0r(jRr.A03);
                    KU4 ku4 = KU4.A00;
                    5He r23 = mailboxFeatureA0r2.mMailboxApiHandleMetaProvider.Amp(0);
                    MailboxFutureImpl mailboxFutureImplA07 = 390.A05(r23, ku4);
                    18m.A15(mailboxFutureImplA07, r23, new PhW(8, mailboxFutureImplA07, mailboxFeatureA0r2, z6), false);
                }
                1rW.A0C(r22.A0n(), z6);
                zA1a = r22.A1D();
                j = 20;
                J3Z.A09(j3z, j, zA1a);
                j3z.A1q();
                return;
            case 11:
                J3Z j3z2 = (J3Z) this.A00;
                7Bt.A0g(j3z2.A0J).A0C(18k.A0K(j3z2.requireContext(), QuietHoursPreferenceActivity.class), j3z2, 7843);
                return;
            case 12:
                J3Z j3z3 = (J3Z) this.A00;
                1rW r24 = j3z3.A01;
                if (r24 == null) {
                    throw 001.A0P();
                }
                TwoStatePreference twoStatePreference = (TwoStatePreference) r24.A0o();
                twoStatePreference.setChecked(!HqD.A1U(r24, 1rW.A03(r24)));
                twoStatePreference.getOnPreferenceClickListener().onPreferenceClick(twoStatePreference);
                j3z3.A1q();
                return;
            case 13:
                J3Z j3z4 = (J3Z) this.A00;
                1rW r25 = j3z4.A01;
                if (r25 == null) {
                    throw 001.A0P();
                }
                TwoStatePreference twoStatePreference2 = (TwoStatePreference) r25.A0q();
                twoStatePreference2.setChecked(!HqD.A1U(r25, 1rW.A04(r25)));
                twoStatePreference2.getOnPreferenceClickListener().onPreferenceClick(twoStatePreference2);
                j3z4.A1q();
                return;
            case 14:
                1rW r26 = ((J3Z) this.A00).A01;
                if (r26 == null) {
                    throw 001.A0P();
                }
                r26.A0t().onClick();
                return;
            case 15:
                j3z = (J3Z) this.A00;
                1rW r27 = j3z.A01;
                if (r27 == null) {
                    throw 001.A0P();
                }
                1Dh r28 = 847.A0G;
                1rW.A0B(r27.A0r(), r27, r28, !HqB.A1a(r27, r28, true));
                zA1a = HqB.A1a(r27, r28, true);
                j = 24;
                J3Z.A09(j3z, j, zA1a);
                j3z.A1q();
                return;
            case 16:
                csz.A0n(view);
                ((InterfaceC0805Kpv) this.A00).onClick(view);
                return;
            case 17:
                csz.A0n(view);
                ((InterfaceC0805Kpv) this.A00).onClick(view);
                return;
            case 18:
                csz.A0n(view);
                ((InterfaceC0805Kpv) this.A00).onClick(view);
                return;
            case 19:
                csz.A0n(view);
                ((InterfaceC0805Kpv) this.A00).onClick(view);
                return;
            case 20:
                csz.A0n(view);
                ((InterfaceC0805Kpv) this.A00).onClick(view);
                return;
            case 21:
                J3W j3w = ((JlT) this.A00).A02;
                Context context3 = j3w.getContext();
                if (context3 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                aXs axs = aXs.A03;
                intentA0K = 18k.A0K(context3, MontageAudiencePickerActivity.class);
                intentA0K.putExtra("mode", (Serializable) axs);
                context = j3w.getContext();
                if (context == null) {
                    throw 001.A0Q("Required value was null.");
                }
                0e7.A09(context, intentA0K);
                return;
            case 22:
                J3W j3w2 = ((JlT) this.A00).A02;
                intentA0K = 18k.A0K(j3w2.getContext(), MontageHiddenUsersActivity.class);
                context = j3w2.getContext();
                if (context == null) {
                    throw 001.A0P();
                }
                0e7.A09(context, intentA0K);
                return;
            case 23:
                csz.A0q(view, 0);
                Jov jov = (Jov) this.A00;
                jov.A0K.A00(jov.A01, 0, 6);
                return;
            case 24:
                HvN hvN = ((JiA) this.A00).A00;
                if (hvN == null) {
                    csz.A0x("ringtonePreference");
                    throw 0S4.createAndThrow();
                }
                hvN.onClick();
                return;
            case 25:
                BusinessInboxDataPermissionsSetting businessInboxDataPermissionsSetting = (BusinessInboxDataPermissionsSetting) this.A00;
                19I.A0H(businessInboxDataPermissionsSetting.A02);
                FbUserSessionImpl fbUserSessionImpl2 = businessInboxDataPermissionsSetting.A01;
                Context context4 = businessInboxDataPermissionsSetting.A00;
                if (BiiMPageAuthFetchGating.A00(fbUserSessionImpl2) != null && 18k.A1Y(1B2.A09(), 36315176849777769L)) {
                    z = true;
                    z2 = true;
                    if (BiiMPageAuthFetchGating.A01(fbUserSessionImpl2) == null) {
                    }
                    qJkA0H = 4HX.A0H();
                    fbUserSessionImpl = fbUserSessionImpl2;
                    if (z) {
                        str = fbUserSessionImpl.A02;
                    } else {
                        str = fbUserSessionImpl.A00;
                    }
                    6gi r29 = new 6gi("com.bloks.www.biim.aeo.settings");
                    r29.A08 = z2;
                    r29.A09 = (z || z2) ? false : true;
                    r29.A02("page_id", str);
                    qm7A00 = r29.A00();
                    if (z) {
                        qJkA0H.A0A(context4, fbUserSessionImpl2, qm7A00);
                        return;
                    } else {
                        qJkA0H.A0B(context4, qm7A00);
                        return;
                    }
                }
                z = false;
                z2 = false;
                qJkA0H = 4HX.A0H();
                fbUserSessionImpl = fbUserSessionImpl2;
                if (z) {
                    str = fbUserSessionImpl.A02;
                } else {
                    str = fbUserSessionImpl.A00;
                }
                6gi r210 = new 6gi("com.bloks.www.biim.aeo.settings");
                r210.A08 = z2;
                r210.A09 = (z || z2) ? false : true;
                r210.A02("page_id", str);
                qm7A00 = r210.A00();
                if (z) {
                    qJkA0H.A0A(context4, fbUserSessionImpl2, qm7A00);
                    return;
                } else {
                    qJkA0H.A0B(context4, qm7A00);
                    return;
                }
            case 26:
                csz.A0n(view);
                Htd htd = (Htd) this.A00;
                Htj htj = htd.A02;
                Htd.A04(htd, htj);
                htj.A08.invoke(view);
                return;
            case 27:
                csz.A0n(view);
                Htd htd2 = (Htd) this.A00;
                6Pe r30 = htd2.A02;
                Htd.A04(htd2, r30);
                r30.A02.A08.invoke(view);
                return;
            case 28:
                ((HvN) this.A00).onClick();
                return;
            case 29:
                190.A03(115174);
                K2T.A00(((NotificationsAndSoundsSetting) this.A00).A01, "NotificationsAndSoundsSetting");
                return;
            case 30:
                Nsq nsq = (Nsq) this.A00;
                Ofk ofk = Nsq.A1G;
                Context context5 = nsq.getContext();
                if (context5 == null || (fbUserSession2 = nsq.A07) == null) {
                    return;
                }
                19I.A0H(nsq.A1A);
                K3R.A01(JHF.A02, JH7.A06, fbUserSession2, (Long) null, (java.util.Map) null);
                Intent intentPutExtra = 18k.A0K(context5, SpectraContactsActivity.class).putExtra("extra_add_contacts", true);
                intentPutExtra.putExtra("extra_prior_module", "SPECTRA_KID_START_NEW_CHAT");
                Fv7.A16(context5, intentPutExtra);
                return;
            case 31:
                Nsq nsq2 = (Nsq) this.A00;
                Ofk ofk2 = Nsq.A1G;
                Object objA03 = 190.A03(116041);
                FbUserSession fbUserSession9 = nsq2.A07;
                if (fbUserSession9 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                Context contextRequireContext = nsq2.requireContext();
                JF2 jf2 = JF2.A0B;
                ((2K0) 1DJ.A06(fbUserSession9, 98827)).A02(new C0605Klw(2, contextRequireContext, fbUserSession9, jf2, JDh.A02, objA03));
                190.A03(116040);
                FbUserSession fbUserSession10 = nsq2.A07;
                if (fbUserSession10 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                0K2 r31 = 18l.A0G(fbUserSession10).A5Z(18j.A00(892));
                if (r31.isSampled()) {
                    HqA.A1B(r31);
                    Jzm.A00(r31, new Hxe(), jf2);
                    return;
                }
                return;
            case 32:
                Nsq nsq3 = (Nsq) this.A00;
                Ofk ofk3 = Nsq.A1G;
                PGc pGc = nsq3.A0D;
                csz.A0p(pGc);
                TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = pGc.A0N;
                if (tokenizedAutoCompleteTextView != null) {
                    tokenizedAutoCompleteTextView.clearFocus();
                }
                View viewRequireView = nsq3.requireView();
                nsq3.A04 = 2Jt.A00(viewRequireView);
                2Jt.A04(viewRequireView, 4);
                Context contextRequireContext2 = nsq3.requireContext();
                5KX r32 = Fv5.A0B(nsq3);
                FbUserSession fbUserSession11 = nsq3.A07;
                csz.A0p(fbUserSession11);
                Jpp jppA00 = Jpp.A00(contextRequireContext2, fbUserSession11, r32, (5eF) null);
                K3q k3qA0k = Fv7.A0k();
                FbUserSession fbUserSession12 = nsq3.A07;
                if (fbUserSession12 == null) {
                    throw 001.A0P();
                }
                k3qA0k.A03(fbUserSession12, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, (String) null, (String) null, (String) null, (String) null, "community_create_button", "omnipicker", 18j.A00(1010), "messenger", (String) null, (java.util.Map) null));
                jppA00.A01("community_creation_new_message_sheet", HqO.A0G(nsq3, 100));
                2Sh r33 = nsq3.A09;
                if (r33 != null) {
                    r33.A0F(0Rv.A01);
                }
                2Sh r34 = nsq3.A09;
                if (r34 != null) {
                    r34.A0G(nsq3.A0c);
                    return;
                }
                return;
            case 33:
                Fragment fragment = (Fragment) this.A00;
                Ofk ofk4 = Nsq.A1G;
                UserFlowLogger userFlowLogger = (UserFlowLogger) 195.A02(163949);
                long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(209520455);
                7Bs.A1I(userFlowLogger, "create_new_message_3p_1_to_1_chat_click", jGenerateNewFlowId, false);
                G52.A02(Fv5.A0B(fragment), (ThreadSummary) null, jGenerateNewFlowId, false);
                return;
            case 34:
                Fragment fragment2 = (Fragment) this.A00;
                Ofk ofk5 = Nsq.A1G;
                UserFlowLogger userFlowLogger2 = (UserFlowLogger) 195.A02(163949);
                long jGenerateNewFlowId2 = userFlowLogger2.generateNewFlowId(586033211);
                7Bs.A1I(userFlowLogger2, "interop_combined_group_thread_creation", jGenerateNewFlowId2, false);
                userFlowLogger2.flowMarkPoint(jGenerateNewFlowId2, "group_thread_creation_button_click");
                G52.A02(Fv5.A0B(fragment2), (ThreadSummary) null, jGenerateNewFlowId2, true);
                return;
            case 35:
                IuW iuW = (IuW) this.A00;
                18l.A1V(!iuW.A03, iuW.A02);
                return;
            case 36:
                Context context6 = (Context) this.A00;
                Intent intentA0K3 = 18k.A0K(context6, AccountPasswordSetupActivity.class);
                intentA0K3.putExtra(Nc0.A00(36), "started_feature_from_settings");
                Fv7.A16(context6, intentA0K3);
                return;
            case 37:
                friendRequestPromoActionMenuDialogFragment = (FriendRequestPromoActionMenuDialogFragment) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                Function0 function1 = friendRequestPromoActionMenuDialogFragment.A00;
                if (function1 != null) {
                    function1.invoke();
                }
                friendRequestPromoActionMenuDialogFragment.A1O();
                return;
            case 38:
                Iyt iyt = (Iyt) this.A00;
                18l.A1V(!iyt.A0C, iyt.A0A);
                return;
            case 39:
                function0 = ((Iwm) this.A00).A05;
                function0.invoke();
                return;
            case 40:
                J3T j3t = (J3T) this.A00;
                if (j3t.A02 == null) {
                    0MK r35 = j3t.A09.A00;
                    boolean zA0G = ((1WW) r35.get()).A0G();
                    JzA jzA = (JzA) 19I.A0F(j3t.A06);
                    FbUserSession fbUserSession13 = j3t.A00;
                    if (fbUserSession13 == null) {
                        18k.A1I();
                    } else {
                        boolean z7 = !zA0G;
                        JN8 jn8 = (JN8) 1DJ.A06(fbUserSession13, 115770);
                        Jyr jyr = (Jyr) 19I.A0F(jzA.A00);
                        if (z7) {
                            Jyr.A00(jyr, "android_availability_preference_switch_on");
                            0MK r36 = jzA.A02.A00;
                            2fE r110 = (2fE) r36.get();
                            Long lA02 = 0NM.A00().A02(true);
                            csz.A0a(lA02);
                            long jLongValue = lA02.longValue();
                            Integer num = 0Rv.A0Y;
                            2fE.A00(fbUserSession13, r110, (Boolean) null, true, (Boolean) null, num, (Integer) null, (Integer) null, (Long) null, String.valueOf(jLongValue), false);
                            7Bs.A0W(jn8.A01).markPointWithEditor(jn8.A00, "toggle_on").addPointData("shown_active_entity_count", 0).markerEditingCompleted();
                            boolean zA00 = ((Btm) 19I.A0F(jzA.A01)).A00(fbUserSession13);
                            JN8 jn9 = (JN8) 1DJ.A06(fbUserSession13, 115770);
                            2fE r111 = (2fE) r36.get();
                            synchronized (0NM.A00()) {
                                if (zA00) {
                                    2fE.A00(fbUserSession13, r111, (Boolean) null, true, true, num, (Integer) null, (Integer) null, (Long) null, String.valueOf(0Fe.A00()), false);
                                    userFlowLoggerA0W = 7Bs.A0W(jn9.A01);
                                    j2 = jn9.A00;
                                    str2 = "copresence_toggle_on";
                                } else {
                                    2fE.A00(fbUserSession13, r111, (Boolean) null, true, false, num, (Integer) null, (Integer) null, (Long) null, String.valueOf(0Fe.A00()), false);
                                    userFlowLoggerA0W = 7Bs.A0W(jn9.A01);
                                    j2 = jn9.A00;
                                    str2 = "copresence_toggle_off";
                                }
                            }
                            pointEditorAddPointData = userFlowLoggerA0W.markPointWithEditor(j2, str2);
                        } else {
                            Jyr.A00(jyr, "android_availability_preference_switch_off");
                            pointEditorAddPointData = 7Bs.A0W(jn8.A01).markPointWithEditor(jn8.A00, "toggle_off_attempt").addPointData("shown_active_entity_count", 0);
                        }
                        pointEditorAddPointData.markerEditingCompleted();
                        if (zA0G) {
                            0YG parentFragmentManager2 = j3t.getParentFragmentManager();
                            if (parentFragmentManager2.A1W() || parentFragmentManager2.A0a("PauseActiveStatus") != null) {
                                return;
                            }
                            new ActiveStatusPauseBottomSheetDialog().A1H(parentFragmentManager2, "PauseActiveStatus");
                            return;
                        }
                        7LJ r37 = (7LJ) 19I.A0F(j3t.A07);
                        FbUserSession fbUserSession14 = j3t.A00;
                        if (fbUserSession14 == null) {
                            csz.A0x("fbUserSession");
                        } else if (r37.A05(fbUserSession14)) {
                            j3t.A02 = true;
                            j3t.A1q();
                            K4y k4y = (K4y) 19I.A0F(j3t.A0A);
                            FbUserSession fbUserSession15 = j3t.A00;
                            if (fbUserSession15 != null) {
                                Long lA03 = k4y.A03(fbUserSession15, 0L, HqN.A05(j3t, 4), HqW.A02(j3t, 144), true);
                                if (j3t.A02 != null) {
                                    if (lA03 != null) {
                                        j3t.A03 = lA03;
                                        return;
                                    } else {
                                        j3t.A02 = null;
                                        j3t.A1q();
                                        return;
                                    }
                                }
                                return;
                            }
                            csz.A0x("fbUserSession");
                        } else {
                            ((1WW) r35.get()).A0F(true);
                            K4y k4y2 = (K4y) 19I.A0F(j3t.A0A);
                            FbUserSession fbUserSession16 = j3t.A00;
                            if (fbUserSession16 == null) {
                                csz.A0x("fbUserSession");
                            } else {
                                k4y2.A05(fbUserSession16, (Function1) null, true);
                                1WW r38 = (1WW) r35.get();
                                FbUserSession fbUserSession17 = j3t.A00;
                                if (fbUserSession17 != null) {
                                    r38.A07(fbUserSession17);
                                    ((7Nd) 19I.A0F(j3t.A0C)).A03();
                                    j3t.A1q();
                                    return;
                                }
                                csz.A0x("fbUserSession");
                            }
                        }
                    }
                    throw 0S4.createAndThrow();
                }
                return;
            case 41:
                PrivacyShortcutsSetting privacyShortcutsSetting = (PrivacyShortcutsSetting) this.A00;
                5KX r39 = privacyShortcutsSetting.A03;
                if (r39 != null && r39.E4M()) {
                    HqA.A16(new HtE(), r39, "PrivacyShortcutsPreferenceFragment");
                }
                if (18k.A1Y(1B2.A09(), 36319059499694521L)) {
                    K1i k1i = privacyShortcutsSetting.A06;
                    K1N k1n = (K1N) 19I.A0F(k1i.A02);
                    String str3 = k1i.A00.A00;
                    long jA00 = 19I.A00(((JrW) 19I.A0F(k1i.A05)).A00);
                    1Dn r40 = 1Dn.A02(K1N.A04, str3);
                    5jn r41 = 19I.A0B(k1n.A00);
                    r41.FOv(r40, jA00);
                    r41.commit();
                    return;
                }
                return;
            case 42:
                csz.A0q(view, 0);
                PrivacyCheckupSettingRow privacyCheckupSettingRow = (PrivacyCheckupSettingRow) this.A00;
                FbUserSessionImpl fbUserSessionImpl3 = privacyCheckupSettingRow.A02;
                if (HqE.A1L()) {
                    K1i k1i2 = privacyCheckupSettingRow.A05;
                    HqE.A1A(((K1N) 19I.A0F(k1i2.A02)).A00.A00, 1Dn.A02(K1N.A01, k1i2.A00.A00), false);
                    ((3ET) k1i2.A08.getValue()).A0C("security_checkup_status_query");
                    K1i.A00(k1i2);
                    Context contextA08 = 18l.A08(view);
                    Rli.A02(contextA08, Srv.A01(contextA08, fbUserSessionImpl3), "MSGR_PRIVACY_CHECKUP_DYNAMIC", 000.A00(167), 4NS.A0D(7Bs.A1b("is_deeplink", "true", 02y.A00("platform", "0"), 02y.A00("should_skip_transition", "true"))));
                } else {
                    5KX r42 = 2C2.A00(view);
                    if (!r42.E4M()) {
                        return;
                    } else {
                        HqA.A16(GfQ.A01(privacyCheckupSettingRow.A07, "me_setting"), r42, Fv2.A00(63));
                    }
                }
                ((K1N) 19I.A0F(privacyCheckupSettingRow.A03)).A00(fbUserSessionImpl3.A00);
                return;
            case 43:
                csz.A0q(view, 0);
                PrivacyCheckupPermanentEntrypointRow privacyCheckupPermanentEntrypointRow = (PrivacyCheckupPermanentEntrypointRow) this.A00;
                FbUserSession fbUserSession18 = privacyCheckupPermanentEntrypointRow.A01;
                if (HqE.A1L()) {
                    Context contextA09 = 18l.A08(view);
                    Rli.A02(contextA09, Srv.A01(contextA09, fbUserSession18), "MSGR_PRIVACY_CHECKUP_PERMANENT", 000.A00(167), 4NS.A0D(7Bs.A1b("is_deeplink", "true", 02y.A00("platform", "0"), 02y.A00("should_skip_transition", "true"))));
                    return;
                } else {
                    5KX r43 = 2C2.A00(view);
                    if (r43.E4M()) {
                        r43.FtW(GfQ.A01(privacyCheckupPermanentEntrypointRow.A02, "me_setting_permanent"), 0Rv.A01, Fv2.A00(63));
                        return;
                    }
                    return;
                }
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                Context context7 = ((ProModeBusinessToolsSetting) this.A00).A00;
                0e7.A09(context7, 18k.A0K(context7, ProModeBusinessToolsSettingsActivity.class));
                return;
            case 45:
                IuY iuY = (IuY) this.A00;
                JkK jkK = iuY.A01;
                boolean z8 = !iuY.A03;
                190.A03(115517);
                J3H j3h = jkK.A00;
                FbUserSession fbUserSession19 = j3h.A00;
                if (z8) {
                    if (fbUserSession19 != null) {
                        0K2 r44 = 1Nf.A00(fbUserSession19).A5Z(18j.A00(2563));
                        if (r44.isSampled()) {
                            HqA.A1B(r44);
                            HqE.A16(r44, new Hxr(), "settings");
                        }
                        new ProModeBusinessToolsUpsellBottomSheet().A1L(((Fragment) j3h).mFragmentManager, 1X1.A01(ProModeBusinessToolsUpsellBottomSheet.class));
                        return;
                    }
                    csz.A0x("fbUserSession");
                } else if (fbUserSession19 == null) {
                    csz.A0x("fbUserSession");
                } else {
                    0K2 r45 = 1Nf.A00(fbUserSession19).A5Z(18j.A00(2562));
                    if (r45.isSampled()) {
                        HqA.A1B(r45);
                        HqE.A16(r45, new Hxq(), "settings");
                    }
                    MigColorScheme migColorScheme = jkK.A01;
                    Context context8 = j3h.getContext();
                    if (context8 == null) {
                        return;
                    }
                    Object objA04 = 190.A03(115517);
                    FbUserSession fbUserSession20 = j3h.A00;
                    if (fbUserSession20 != null) {
                        0K2 r46 = 1Nf.A00(fbUserSession20).A5Z(18j.A00(2565));
                        if (r46.isSampled()) {
                            HqA.A1B(r46);
                            HqE.A16(r46, new Hxt(), "settings");
                        }
                        190.A03(82008);
                        HvU hvUA03 = 7lj.A03(context8, migColorScheme);
                        hvUA03.A0L(2132028905);
                        hvUA03.A03(2132028902);
                        hvUA03.A09(new K88(objA04, j3h, 38), 2132028904);
                        hvUA03.A0F(new K89(10, context8, objA04, j3h), 2132028903);
                        Fv4.A12(hvUA03);
                        return;
                    }
                    csz.A0x("fbUserSession");
                }
                throw 0S4.createAndThrow();
            case 46:
            case 63:
                function0 = (Function0) this.A00;
                function0.invoke();
                return;
            case 47:
                ((Iyj) this.A00).A03.EOp();
                return;
            case 48:
                InterfaceC0801Kpr interfaceC0801Kpr = ((Iyj) this.A00).A03;
                klp = new KLP(0);
                KNL knl = (KNL) interfaceC0801Kpr;
                friendRequestPromoActionMenuDialogFragment = knl.A00;
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                19I.A0H(((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A07);
                FbUserSession fbUserSession21 = ((BaseMigBottomSheetDialogFragment) friendRequestPromoActionMenuDialogFragment).fbUserSession;
                8eU r47 = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A00;
                if (r47 == null) {
                    HqA.A12();
                } else {
                    2bM r48 = 2bM.A0P;
                    2lG r49 = 2lG.A1G;
                    User user = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A06;
                    if (user == null) {
                        HqA.A10();
                    } else {
                        long jA07 = 7Bs.A07(user);
                        ThreadKey threadKey2 = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A04;
                        if (threadKey2 == null) {
                            csz.A0x("threadKey");
                        } else {
                            HrL.A03(r49, r47, r48, fbUserSession21, threadKey2.A16(), jA07);
                            ImmersiveProfileBottomSheetFragment.A05(friendRequestPromoActionMenuDialogFragment, "make_admin");
                            threadKey = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A04;
                            if (threadKey != null) {
                                friendRequestPromoActionMenuDialogFragment.requireContext();
                                fbUserSession = ((BaseMigBottomSheetDialogFragment) friendRequestPromoActionMenuDialogFragment).fbUserSession;
                                kco = knl.A01;
                                i2 = 2;
                                kkh = new KKK(i2, klp, friendRequestPromoActionMenuDialogFragment, kco);
                                4uo.A00(2Oy.A00, fbUserSession, CallerContext.A0A("ImmersiveProfileBottomSheetFragment"), HqD.A0S(), threadKey).A03(kkh);
                                friendRequestPromoActionMenuDialogFragment.A1O();
                                return;
                            }
                            csz.A0x("threadKey");
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 49:
                InterfaceC0801Kpr interfaceC0801Kpr2 = ((Iyj) this.A00).A03;
                klp = new KLP(1);
                KNL knl2 = (KNL) interfaceC0801Kpr2;
                friendRequestPromoActionMenuDialogFragment = knl2.A00;
                ImmersiveProfileBottomSheetFragment.A05(friendRequestPromoActionMenuDialogFragment, "remove_admin");
                threadKey = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A04;
                if (threadKey == null) {
                    HqA.A11();
                    throw 0S4.createAndThrow();
                }
                friendRequestPromoActionMenuDialogFragment.requireContext();
                fbUserSession = ((BaseMigBottomSheetDialogFragment) friendRequestPromoActionMenuDialogFragment).fbUserSession;
                kco = knl2.A01;
                i2 = 3;
                kkh = new KKK(i2, klp, friendRequestPromoActionMenuDialogFragment, kco);
                4uo.A00(2Oy.A00, fbUserSession, CallerContext.A0A("ImmersiveProfileBottomSheetFragment"), HqD.A0S(), threadKey).A03(kkh);
                friendRequestPromoActionMenuDialogFragment.A1O();
                return;
            case 50:
                friendRequestPromoActionMenuDialogFragment = ((KNL) ((Iyj) this.A00).A03).A00;
                Gq9 gq11 = MigBottomSheetDialogFragment.A00;
                19I.A0H(((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A07);
                FbUserSession fbUserSession22 = ((BaseMigBottomSheetDialogFragment) friendRequestPromoActionMenuDialogFragment).fbUserSession;
                8eU r50 = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A00;
                if (r50 == null) {
                    HqA.A12();
                } else {
                    2bM r51 = 2bM.A0P;
                    2lG r52 = 2lG.A1c;
                    User user2 = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A06;
                    if (user2 == null) {
                        HqA.A10();
                    } else {
                        long jA08 = 7Bs.A07(user2);
                        ThreadKey threadKey3 = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A04;
                        if (threadKey3 == null) {
                            csz.A0x("threadKey");
                        } else {
                            HrL.A03(r52, r50, r51, fbUserSession22, threadKey3.A16(), jA08);
                            ImmersiveProfileBottomSheetFragment.A05(friendRequestPromoActionMenuDialogFragment, "remove_group_member");
                            threadKey = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A04;
                            if (threadKey != null) {
                                friendRequestPromoActionMenuDialogFragment.requireContext();
                                fbUserSession = ((BaseMigBottomSheetDialogFragment) friendRequestPromoActionMenuDialogFragment).fbUserSession;
                                kkh = new KKH(friendRequestPromoActionMenuDialogFragment, 0);
                                4uo.A00(2Oy.A00, fbUserSession, CallerContext.A0A("ImmersiveProfileBottomSheetFragment"), HqD.A0S(), threadKey).A03(kkh);
                                friendRequestPromoActionMenuDialogFragment.A1O();
                                return;
                            }
                            csz.A0x("threadKey");
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 51:
                ((Iyj) this.A00).A03.FFe();
                return;
            case 52:
                ((Iya) this.A00).A04.EdF();
                return;
            case 53:
                friendRequestPromoActionMenuDialogFragment = ((KNL) ((Ix2) this.A00).A03).A00;
                Gq9 gq12 = MigBottomSheetDialogFragment.A00;
                19I.A0H(((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A07);
                FbUserSession fbUserSession23 = ((BaseMigBottomSheetDialogFragment) friendRequestPromoActionMenuDialogFragment).fbUserSession;
                8eU r53 = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A00;
                if (r53 == null) {
                    HqA.A12();
                } else {
                    2bM r54 = 2bM.A0T;
                    2lG r55 = 2lG.A0k;
                    User user3 = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A06;
                    if (user3 == null) {
                        csz.A0x("user");
                    } else {
                        long jA09 = 7Bs.A07(user3);
                        ThreadKey threadKey4 = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A04;
                        if (threadKey4 == null) {
                            HqA.A11();
                        } else {
                            HrL.A03(r55, r53, r54, fbUserSession23, threadKey4.A16(), jA09);
                            ImmersiveProfileBottomSheetFragment.A05(friendRequestPromoActionMenuDialogFragment, "hide_suggestion");
                            2SG r56 = (2SG) Fv3.A0v(friendRequestPromoActionMenuDialogFragment, 147624);
                            8eX r57 = 8eV.A00(HqA.A02(friendRequestPromoActionMenuDialogFragment, 148768), friendRequestPromoActionMenuDialogFragment.getParentFragmentManager(), r56);
                            User user4 = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A06;
                            if (user4 == null) {
                                csz.A0x("user");
                            } else {
                                8d2 r58 = r56.A02(HqA.A0u(user4));
                                if (r58 != null) {
                                    r56.FUr(r58, true);
                                }
                                FbUserSession fbUserSession24 = ((BaseMigBottomSheetDialogFragment) friendRequestPromoActionMenuDialogFragment).fbUserSession;
                                User user5 = ((ImmersiveProfileBottomSheetFragment) friendRequestPromoActionMenuDialogFragment).A06;
                                if (user5 != null) {
                                    r57.A06(fbUserSession24, HqA.A0u(user5), 18j.A00(1368), (Function0) null, (Function0) null);
                                    friendRequestPromoActionMenuDialogFragment.A1O();
                                    return;
                                }
                                csz.A0x("user");
                            }
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 54:
                ((5nA) this.A00).A00(new 1R7());
                return;
            case 55:
                csz.A0n(view);
                5KX r59 = 2C2.A00(view);
                if (r59.E4M()) {
                    String str4 = ((PrivacySettingsIpAddressProtectionRow) this.A00).A04;
                    csz.A0n(str4);
                    GfD gfD = new GfD();
                    HqE.A0y(gfD, str4);
                    HqA.A16(gfD, r59, Fv2.A00(141));
                    return;
                }
                return;
            case 56:
                function0 = ((Iva) this.A00).A02;
                function0.invoke();
                return;
            case 57:
                I0Q i0q = ((Ix3) this.A00).A01.A00;
                if (i0q.A05) {
                    FbUserSession fbUserSession25 = i0q.A00;
                    if (fbUserSession25 == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        J6M j6m = (J6M) 1DJ.A06(fbUserSession25, 99798);
                        ThreadSummary threadSummary = i0q.A03;
                        if (threadSummary != null) {
                            j6m.A05("BIIM_THREAD_SETTING", threadSummary.A0e.A13());
                            i0q.A05 = !i0q.A05;
                            I0Q.A01(i0q);
                            return;
                        }
                        csz.A0x("threadSummary");
                    }
                    throw 0S4.createAndThrow();
                }
                H8V h8v = (H8V) 19I.A0F(i0q.A0A);
                FbUserSession fbUserSession26 = i0q.A00;
                if (fbUserSession26 == null) {
                    csz.A0x("fbUserSession");
                } else {
                    ThreadSummary threadSummary2 = i0q.A03;
                    if (threadSummary2 == null) {
                        csz.A0x("threadSummary");
                    } else {
                        long jA13 = threadSummary2.A0e.A13();
                        boolean z9 = i0q.A0C;
                        Integer num2 = z9 ? 0Rv.A00 : 0Rv.A01;
                        h8v.A00(fbUserSession26, (MailboxCallback) null, num2.intValue() != 0 ? "THREAD_SETTING_MESSAGE_AS_PAGE_TOGGLE" : "BIIM_THREAD_SETTING", jA13);
                        if (!z9) {
                            2C2.A00(i0q.A02).FUk("thread_settings_fragment");
                        }
                        B6W b6w = (B6W) 19I.A0F(i0q.A08);
                        FbUserSession fbUserSession27 = i0q.A00;
                        if (fbUserSession27 == null) {
                            csz.A0x("fbUserSession");
                        } else {
                            ThreadSummary threadSummary3 = i0q.A03;
                            if (threadSummary3 != null) {
                                b6w.A0K(fbUserSession27, num2, threadSummary3.A0e.A04, !z9);
                                i0q.A05 = !i0q.A05;
                                I0Q.A01(i0q);
                                return;
                            }
                            csz.A0x("threadSummary");
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 58:
                Iyz iyz = (Iyz) this.A00;
                18l.A1V(!iyz.A0L, iyz.A0H);
                return;
            case 59:
                QrCodeFragment.A0D.A00(((QrCodeSetting) this.A00).A02, "settings_2nd_section");
                return;
            case 60:
                csz.A0n(view);
                QuestHubNonOwnerSetting questHubNonOwnerSetting = (QuestHubNonOwnerSetting) this.A00;
                MessengerBrowserLauncher.A0C(18l.A08(view), 18l.A0B(HqE.A07(Dhi.A0S().authority("oculus.com").path("/referrals/"))), questHubNonOwnerSetting.A01, (MessengerBrowserLauncher) 19I.A0F(questHubNonOwnerSetting.A02), Hso.A00);
                return;
            case 61:
                csz.A0n(view);
                QuestHubNonOwnerSetting questHubNonOwnerSetting2 = (QuestHubNonOwnerSetting) this.A00;
                MessengerBrowserLauncher.A0C(18l.A08(view), 18l.A0B(HqE.A07(Dhi.A0S().authority(7Bq.A00(523)).path("/quest/quest-3/")).appendQueryParameter(4HV.A00(827), "stinson").appendQueryParameter("utm_term", "P4").appendQueryParameter(7Bq.A00(149), "C2").appendQueryParameter("utm_funnel", "ENGM")), questHubNonOwnerSetting2.A01, (MessengerBrowserLauncher) 19I.A0F(questHubNonOwnerSetting2.A02), Hso.A00);
                return;
            case 62:
                csz.A0n(view);
                QuestHubNonOwnerSetting questHubNonOwnerSetting3 = (QuestHubNonOwnerSetting) this.A00;
                MessengerBrowserLauncher.A0C(18l.A08(view), 18l.A0B(HqE.A07(Dhi.A0S().authority("oculus.com"))), questHubNonOwnerSetting3.A01, (MessengerBrowserLauncher) 19I.A0F(questHubNonOwnerSetting3.A02), Hso.A00);
                return;
            case 64:
                5KX r60 = (5KX) this.A00;
                if (r60.E4M()) {
                    r60.FtV(new J3L(), "MsgrQuicksnapControlsFragment");
                    return;
                }
                return;
            case 65:
                Iw7 iw7 = (Iw7) this.A00;
                18l.A1V(!iw7.A04, iw7.A03);
                return;
            case 66:
                ((Iw7) this.A00).A00.FtV(new J3C(), "MsgrQuicksnapMutedParticipantsFragment");
                return;
            case 67:
                J3l j3l = (J3l) this.A00;
                j3l.A08 = !j3l.A08;
                001.A07().post(new RunnableC0302KZb(j3l));
                boolean z10 = j3l.A08;
                FbUserSession fbUserSession28 = j3l.A00;
                if (fbUserSession28 == null) {
                    18k.A1I();
                } else {
                    InterfaceC0712KoP interfaceC0712KoP = (InterfaceC0712KoP) 1DJ.A06(fbUserSession28, 229531);
                    ThreadKey threadKey5 = j3l.A02;
                    if (threadKey5 != null) {
                        interfaceC0712KoP.G09(threadKey5, z10);
                        return;
                    }
                    HqA.A11();
                }
                throw 0S4.createAndThrow();
            case 68:
                function0 = ((Iuc) this.A00).A02;
                function0.invoke();
                return;
            case 69:
                friendRequestPromoActionMenuDialogFragment = (UnreadReelsViewerActionMenuDialogFragment) this.A00;
                Gq9 gq13 = MigBottomSheetDialogFragment.A00;
                JiV jiV = ((UnreadReelsViewerActionMenuDialogFragment) friendRequestPromoActionMenuDialogFragment).A00;
                if (jiV == null) {
                    csz.A0x("listener");
                } else {
                    I0E i0e = jiV.A00;
                    JL9 jl9 = i0e.A05;
                    if (jl9 == null) {
                        csz.A0x("unreadReelsLogger");
                    } else {
                        0K2 r61 = 1Nf.A00(jl9.A00).A5Z("messenger_reels_recap_click_event");
                        if (r61.isSampled()) {
                            r61.A7o(2bI.A05, "event_type");
                            HyM hyM = new HyM();
                            18n.A0w(2bL.A0T, hyM);
                            r61.A9z(hyM, "surface");
                            HyO hyO = new HyO();
                            hyO.A01(2bQ.A07, "type");
                            HyN hyN = new HyN();
                            hyN.A01(2lG.A1p, "type");
                            hyO.A02(hyN, "button");
                            HqB.A0u(r61, hyO);
                        }
                        18l.A0Q().A0A(i0e.getContext(), 18k.A0K(i0e.getContext(), UnreadReelsSettingsActivity.class));
                        5KX r62 = i0e.A01;
                        if (r62 != null) {
                            if (r62.E4M()) {
                                5KX r63 = i0e.A01;
                                if (r63 == null) {
                                    csz.A0x("contentViewManager");
                                } else {
                                    r63.FUk("UnreadReelsViewerFragment");
                                }
                            }
                            friendRequestPromoActionMenuDialogFragment.A1O();
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                }
                throw 0S4.createAndThrow();
            case 70:
                Pdf pdf = (Pdf) this.A00;
                Set set = Pdf.A0M;
                19I.A0H(pdf.A05);
                K3R.A01(JHF.A02, JH7.A05, pdf.A01, (Long) null, (java.util.Map) null);
                JcE.A00(pdf.A00);
                return;
            case 71:
                Context context9 = ((SmartReplyMeSettings) this.A00).A00;
                LinkedHashMap linkedHashMapA13 = 18k.A13();
                new BitSet(0);
                new V2k(true, (Integer) null, "com.bloks.www.screen_query.smart_reply.settings", (String) null, (String) null, linkedHashMapA13, 4NS.A0N(), 719983200, 0L, true).FIM(context9, Fv3.A0s(context9, true), new ViM[]{new T2p((T2u) null, (MigColorScheme) null, (Boolean) null, (Boolean) null, (Integer) null, false, false, false)});
                return;
            case 72:
                J3P j3p = ((Iuk) this.A00).A01.A00;
                JVE jve = j3p.A03;
                if (jve == null) {
                    Fv3.A17();
                    throw 0S4.createAndThrow();
                }
                Context contextRequireContext3 = j3p.requireContext();
                ((Ju3) 19I.A0F(jve.A0E)).A00("STORAGE_SETTINGS_TURN_ON_SECURE_STORAGE_CLICK");
                int iA0L = Dhi.A0L((2E1) ((5xA) ((2EM) 19I.A0F(jve.A06)).A07().getValue()).EAS());
                if (iA0L == 0) {
                    ((Ju3) 19I.A0F(jve.A0E)).A02("EB_FLOW_TYPE", "EB_SETUP");
                    intentA0K2 = 18k.A0K(contextRequireContext3, StorageSettingsEbUpsellActivity.class);
                } else {
                    if (iA0L != 2) {
                        return;
                    }
                    ((Ju3) 19I.A0F(jve.A0E)).A02("EB_FLOW_TYPE", "EB_RESTORE");
                    intentA0K2 = EncryptedBackupsNuxActivity.A1H(contextRequireContext3, 4Hk.A06, U7C.A06, false, false);
                }
                HqE.A0t(contextRequireContext3, intentA0K2, jve.A0B);
                return;
            case 73:
                csz.A0n(view);
                ((JpK) 19I.A0F(((SafeWebsiteBrowsingPrivacySettings) this.A00).A02)).A00(view);
                return;
            case 74:
                KOW kow = (KOW) this.A00;
                BFC bfc = kow.A0B;
                ThreadSummary threadSummary4 = kow.A08;
                FbUserSession fbUserSession29 = kow.A02;
                csz.A0n(threadSummary4);
                csz.A0o(fbUserSession29);
                BGP bgp = (BGP) 19I.A0F(bfc.A07);
                try {
                    string = 4HW.A10(threadSummary4.A0e);
                    break;
                } catch (IllegalStateException unused) {
                    string = threadSummary4.A0e.toString();
                }
                ArrayList arrayListA00 = BFC.A00(fbUserSession29, threadSummary4);
                csz.A0n(string);
                HashSet hashSetA13 = 001.A13();
                Iterator it = arrayListA00.iterator();
                while (it.hasNext()) {
                    hashSetA13.add(HqA.A0a(it).A18);
                }
                BGP.A00(bgp, string, hashSetA13);
                KOW kow2 = bfc.A03;
                if (kow2 != null) {
                    kow2.A09.A01();
                }
                KOW kow3 = bfc.A03;
                if (kow3 != null) {
                    kow3.dismiss();
                }
                JuJ juJ = bfc.A02;
                if (juJ != null) {
                    juJ.A03(fbUserSession29);
                }
                if (bfc.A02 != null) {
                    if (bfc.A00 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    JuJ.A00(fbUserSession29, threadSummary4);
                    return;
                }
                return;
            case 75:
                KOW kow4 = (KOW) this.A00;
                BFC bfc2 = kow4.A0B;
                FbUserSession fbUserSession30 = kow4.A02;
                csz.A0n(fbUserSession30);
                KOW kow5 = bfc2.A03;
                if (kow5 != null) {
                    KCO kco2 = (KCO) 190.A03(115640);
                    FbUserSession fbUserSession31 = kow5.A02;
                    0YG r64 = kow5.A01;
                    ThreadSummary threadSummary5 = kow5.A08;
                    18m.A1A(fbUserSession31, r64, threadSummary5);
                    kco2.A02(r64, fbUserSession31, (InterfaceC0777KpS) null, threadSummary5, (InterfaceC0755Kp6) null);
                }
                KOW kow6 = bfc2.A03;
                if (kow6 != null) {
                    kow6.dismiss();
                }
                JuJ juJ2 = bfc2.A02;
                if (juJ2 != null) {
                    juJ2.A04(fbUserSession30);
                    return;
                }
                return;
            case 76:
                KOW kow7 = (KOW) this.A00;
                1rU r65 = (1rU) kow7.A0E.getValue();
                FbUserSession fbUserSession32 = kow7.A02;
                ThreadSummary threadSummary6 = kow7.A08;
                r65.A06(fbUserSession32, 18k.A0S(threadSummary6), JEY.A0A, JEZ.A02, JEJ.A03, threadSummary6.A10);
                kow7.dismiss();
                return;
            case 77:
                ((KOW) this.A00).dismiss();
                return;
            case 78:
                ((Jtt) this.A00).A00();
                return;
            case 79:
            case 81:
            default:
                ((Jtt) this.A00).A01();
                return;
            case 80:
                FeedbackReportFragment feedbackReportFragment = ((Jtt) this.A00).A04;
                if (feedbackReportFragment == null) {
                    throw 001.A0P();
                }
                K0N k0n = (K0N) 190.A03(115604);
                User user6 = feedbackReportFragment.A0R;
                1mO r66 = (1mO) 19I.A0F(feedbackReportFragment.A0m);
                FbUserSession fbUserSession33 = feedbackReportFragment.A00;
                if (fbUserSession33 == null) {
                    throw 001.A0P();
                }
                boolean zA01 = r66.A00(fbUserSession33);
                if (user6 != null) {
                    zA01 = zA01 || user6.A05;
                }
                FbUserSession fbUserSession34 = feedbackReportFragment.A00;
                if (zA01) {
                    if (fbUserSession34 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    ((9F4) 19I.A0F(k0n.A00)).A0I(feedbackReportFragment.requireContext(), K0N.A00(k0n, "/help/messenger-app/863157058843539/ref=learn_more"), fbUserSession34, "BlockUtils.openLearnMoreLinkForBlockInMSplitThread");
                    return;
                } else {
                    if (fbUserSession34 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    k0n.A01(fbUserSession34, feedbackReportFragment.requireContext());
                    return;
                }
            case 82:
                csz.A0n(view);
                ((View.OnClickListener) this.A00).onClick(view);
                return;
            case 83:
                csz.A0n(view);
                19I.A0H(((RestrictedListPrivacySettings) this.A00).A01);
                HqA.A16(new I0G(), 2C2.A00(view), "restricted_list_fragment");
                return;
            case 84:
                function0 = ((IwE) this.A00).A04;
                function0.invoke();
                return;
            case 85:
                function0 = ((Itt) this.A00).A02;
                function0.invoke();
                return;
            case 86:
                function0 = ((IwF) this.A00).A02;
                function0.invoke();
                return;
            case 87:
                function0 = ((IwF) this.A00).A03;
                function0.invoke();
                return;
            case 88:
                Context context10 = ((ContactSetting) this.A00).A00;
                Fv7.A16(context10, 18k.A0K(context10, SpectraContactsActivity.class));
                return;
            case 89:
                InterfaceC0762KpD interfaceC0762KpD = ((JqT) this.A00).A00;
                if (interfaceC0762KpD != null) {
                    interfaceC0762KpD.EHR();
                    return;
                }
                return;
            case 90:
                InterfaceC0762KpD interfaceC0762KpD2 = ((JqT) this.A00).A00;
                if (interfaceC0762KpD2 != null) {
                    interfaceC0762KpD2.EHS();
                    return;
                }
                return;
            case 91:
                190.A03(115174);
                K2T.A00(((PaymentsMeSetting) this.A00).A00, "Payments");
                return;
            case 92:
                ((Iyw) this.A00).A09.A00(NotesAudienceControlType.CLOSE_FRIENDS);
                return;
            case 93:
                Iyw iyw = (Iyw) this.A00;
                NotesAudienceControlType notesAudienceControlType = iyw.A08;
                iyw.A07.A07(notesAudienceControlType == NotesAudienceControlType.CUSTOM ? 4 : 14);
                5KX r67 = iyw.A05;
                if (r67.E4M()) {
                    C1789LFg c1789LFg = new C1789LFg();
                    c1789LFg.A0D = new L8W(iyw, 127);
                    c1789LFg.A0C = new L8W(iyw, 128);
                    csz.A0n(notesAudienceControlType);
                    c1789LFg.A09 = notesAudienceControlType;
                    Bundle bundleA06 = ((Fragment) c1789LFg).mArguments;
                    if (bundleA06 == null) {
                        bundleA06 = 001.A06();
                    }
                    bundleA06.putInt(AbstractC1599L6s.A00(549), notesAudienceControlType.value);
                    c1789LFg.setArguments(bundleA06);
                    r67.FtW(c1789LFg, 0Rv.A0j, AbstractC1599L6s.A00(375));
                    return;
                }
                return;
            case 94:
                friendRequestPromoActionMenuDialogFragment = ((Iwt) this.A00).A04.A00;
                parentFragmentManager = friendRequestPromoActionMenuDialogFragment.getParentFragmentManager();
                i = 738;
                parentFragmentManager.A1T(4HV.A00(i), Bundle.EMPTY);
                friendRequestPromoActionMenuDialogFragment.A1O();
                return;
            case 95:
                friendRequestPromoActionMenuDialogFragment = ((Iwt) this.A00).A04.A00;
                parentFragmentManager = friendRequestPromoActionMenuDialogFragment.getParentFragmentManager();
                i = 739;
                parentFragmentManager.A1T(4HV.A00(i), Bundle.EMPTY);
                friendRequestPromoActionMenuDialogFragment.A1O();
                return;
        }
    }
}
