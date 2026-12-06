package X;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.accountsettings.plugins.settings.mesetting.AccountSettingsSetting;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accounttheme.plugins.settings.mesetting.BrandedChatThemesSetting;
import com.facebook.messaging.apptheme.settingssurface.DarkModeSettingActivity;
import com.facebook.messaging.bugreporter.plugins.settings.mesettings.BugReporterSetting;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItem;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.GroupMembersViewData;
import com.facebook.messaging.dma.plugins.msplitaccountsettings.impl.MsplitAccountSettings;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.integrity.supportinbox.plugins.mesettings.privacysetting.PrivacySettingSupportInbox;
import com.facebook.messaging.integrity.supportinbox.ui.detail.MessengerSupportInboxItemDetailActivity;
import com.facebook.messaging.messengerkids.plugins.core.mesettings.MessengerKidsProfileSetting;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.facebook.messaging.nativepagereply.plugins.toolstab.mesettings.BusinessInboxToolsTabSetting;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.deprecated.bottomsheet.LegacyMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQ6 implements InterfaceC0805Kpv {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public KQ6(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public static KQ6 A00(Object obj, Object obj2, int i) {
        return new KQ6(obj, obj2, i);
    }

    public static void A01(98x r1, Object obj, Object obj2, int i) {
        r1.A05 = new KQ6(obj, obj2, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e0  */
    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) throws 0S4 {
        HvU hvU;
        Function1 function1;
        View.OnClickListener onClickListener;
        19I r0;
        Object obj;
        e3N e3nA00;
        0K2 r3;
        FbUserSession fbUserSession;
        String strDCb;
        InterfaceC0662Knb interfaceC0662Knb;
        View view2 = view;
        switch (this.$t) {
            case 0:
                ItB itB = (ItB) this.A01;
                FbUserSession fbUserSession2 = itB.A00;
                if ("https://www.facebook.com/euregulation20211232/fb/".length() > 0) {
                    Jje jje = itB.A01;
                    csz.A0n(fbUserSession2);
                    Jje.A00(jje, "https://www.facebook.com/euregulation20211232/fb/");
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                AccountSettingsSetting accountSettingsSetting = (AccountSettingsSetting) this.A01;
                Context context = (Context) this.A00;
                if (!18n.A1M(147688) || ((User) 190.A01(134).get()).A2K) {
                    0MK r1 = accountSettingsSetting.A03.A00;
                    if (!((4oh) r1.get()).A01()) {
                        ((4oh) r1.get()).A00(accountSettingsSetting.A00, new KIV(context, accountSettingsSetting));
                        return;
                    } else {
                        AccountSettingsSetting.A00(context, accountSettingsSetting);
                        return;
                    }
                }
                19I.A0H(accountSettingsSetting.A01);
                K8A k8aA00 = K8A.A00(context, 1);
                HvU hvUA05 = Fv7.A0p().A05(context);
                hvUA05.A0L(2132022471);
                hvUA05.A03(2132022470);
                hvUA05.A08(K8A.A00(k8aA00, 0));
                hvUA05.A0F((DialogInterface.OnClickListener) null, 2132022457);
                Fv4.A12(hvUA05);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((RZH) this.A01).A00((MessengerAccountInfo) this.A00);
                return;
            case 3:
                19I.A0H(((K11) this.A01).A03);
                K2T.A00((FbUserSession) this.A00, "AccountSwitchSetting");
                return;
            case 4:
                19I.A0H((19I) this.A00);
                FbUserSession fbUserSession3 = ((BrandedChatThemesSetting) this.A01).A01;
                csz.A0n(fbUserSession3);
                java.util.Map mapA03 = 39C.A03("is_bloks", "0");
                String strA00 = 18j.A00(422);
                Jwi.A00(fbUserSession3, strA00, "click", "button", strA00, mapA03);
                return;
            case 5:
                function1 = ((Ity) this.A01).A03;
                obj = this.A00;
                function1.invoke(obj);
                return;
            case 6:
                ItE itE = (ItE) this.A01;
                if (itE.A00.A02) {
                    itE.A01.A00((IpS) this.A00);
                    return;
                }
                return;
            case 7:
                function1 = ((Iwe) this.A01).A06;
                obj = ((02y) this.A00).second;
                function1.invoke(obj);
                return;
            case 8:
                5KX r4 = (5KX) this.A00;
                if (r4.E4M()) {
                    r4.FtW(new J3N(), 0Rv.A0Y, "APP_ICON_SETTING_FRAGMENT_TAG");
                    return;
                }
                return;
            case 9:
                190.A03(115174);
                K2T.A00((FbUserSession) this.A01, "DarkModeSetting");
                Context context2 = (Context) this.A00;
                Fv7.A16(context2, 18k.A0K(context2, DarkModeSettingActivity.class));
                return;
            case 10:
                ((Uq6) 195.A02(115146)).A00((Context) this.A00, ((BugReporterSetting) this.A01).A00, J0U.A00);
                return;
            case 11:
                Jgq jgq = ((IzF) this.A01).A03;
                CommunityItem communityItem = (CommunityItem) this.A00;
                boolean z = !communityItem.A00;
                I13 i13 = jgq.A00;
                if (!z) {
                    ImmutableList immutableList = i13.A05;
                    if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                        Iterator it = immutableList.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            if (!((CommunityItem) it.next()).A00 && (i = i + 1) < 0) {
                                3Bc.A0K();
                                throw 0S4.createAndThrow();
                            }
                        }
                        if (i >= 10000) {
                            Context contextRequireContext = i13.requireContext();
                            190.A03(82008);
                            String string = contextRequireContext.getString(2132020305);
                            String strA0l = Fv4.A0l(contextRequireContext, contextRequireContext.getString(2132018933), 10000, 2132020303);
                            String string2 = contextRequireContext.getString(2132020304);
                            MigColorScheme migColorScheme = i13.A04;
                            if (migColorScheme == null) {
                                Fv3.A1B();
                                throw 0S4.createAndThrow();
                            }
                            hvU = new HvU(contextRequireContext, migColorScheme);
                            hvU.A0O(string);
                            hvU.A0C(strA0l);
                            hvU.A0J((DialogInterface.OnClickListener) null, string2);
                            hvU.A0E();
                            return;
                        }
                    }
                }
                communityItem.A00 = z;
                I13.A02(i13);
                return;
            case 12:
                ((Iwy) this.A01).A01.ENP((2Vu) this.A00);
                return;
            case 13:
            case 14:
            default:
                JlG jlG = (JlG) this.A00;
                ThreadParticipant threadParticipant = (ThreadParticipant) this.A01;
                I0D i0d = jlG.A01;
                ThreadSummary threadSummary = jlG.A02.A00;
                FbUserSession fbUserSession4 = jlG.A00;
                JSU jsu = i0d.A04;
                csz.A0p(jsu);
                JmU jmU = (JmU) jsu.A01.getValue();
                if (jmU != null) {
                    if (jmU.A03 != 0Rv.A01 || threadParticipant.A05.A0F.equals(jsu.A07.get())) {
                        0YG r8 = 18l.A0E(i0d);
                        UserKey userKey = threadParticipant.A05.A0F;
                        19I r7 = 1DJ.A01(fbUserSession4, 98947);
                        2Sn r5 = 4HX.A0N();
                        2Sp r2 = r5.A00(i0d.requireContext(), fbUserSession4, userKey);
                        Lifecycle lifecycle = i0d.getLifecycle();
                        csz.A0a(lifecycle);
                        r2.A00 = lifecycle;
                        r2.A03(new KKi(1, r5, threadSummary, fbUserSession4, r7, r8, i0d));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                csz.A0n(view2);
                r0 = (19I) this.A01;
                7Bt.A0g(r0).A0A(view2.getContext(), (Intent) this.A00);
                return;
            case 16:
                csz.A0n(view2);
                r0 = (19I) this.A01;
                7Bt.A0g(r0).A0A(view2.getContext(), (Intent) this.A00);
                return;
            case 17:
                Context context3 = ((MsplitAccountSettings) this.A01).A00;
                QML.A00(context3);
                Rli.A01(context3, Srv.A01(context3, (FbUserSession) this.A00), 18j.A00(244), (String) null);
                return;
            case 18:
                function1 = (Function1) this.A00;
                obj = ((IoX) this.A01).A00;
                function1.invoke(obj);
                return;
            case 19:
                ((InterfaceC0732Koj) this.A00).ETT((C0280KYe) this.A01);
                return;
            case 20:
                JhI jhI = (JhI) this.A00;
                IoW ioW = (IoW) this.A01;
                I1K i1k = jhI.A00;
                if (i1k.isAdded()) {
                    ImmutableList immutableList2 = I1K.A0g;
                    GroupMembersViewData groupMembersViewData = i1k.A08;
                    if (groupMembersViewData == null) {
                        csz.A0x("groupMembersViewData");
                        throw 0S4.createAndThrow();
                    }
                    boolean zA0C = HqC.A0b(groupMembersViewData.A09).A0C(groupMembersViewData.A05());
                    JjI jjI = (JjI) 19I.A0F(i1k.A0W);
                    Context contextRequireContext2 = i1k.requireContext();
                    HqZ hqZA01 = HqZ.A01(ioW, i1k, 141);
                    MigColorScheme migColorSchemeA0H = 18m.A0H();
                    19I.A0H(jjI.A00);
                    hvU = 7lj.A03(contextRequireContext2, migColorSchemeA0H);
                    hvU.A0D(true);
                    String str = ioW.A01;
                    HqD.A11(contextRequireContext2, hvU, str, 2132038262);
                    hvU.A0C(4HW.A0x(contextRequireContext2, str, 2132038261));
                    hvU.A0J(K85.A00, contextRequireContext2.getString(R.string.ok));
                    if (zA0C) {
                        K8A.A01(hvU, contextRequireContext2.getString(2132038263), hqZA01, 88);
                    }
                    hvU.A0E();
                    return;
                }
                return;
            case 21:
                function1 = ((Ivt) this.A01).A05;
                obj = this.A00;
                function1.invoke(obj);
                return;
            case 22:
                FRXParams fRXParams = (FRXParams) this.A00;
                ThreadKey threadKey = fRXParams.A05;
                if (threadKey != null) {
                    FeedbackReportFragment feedbackReportFragment = (FeedbackReportFragment) this.A01;
                    K67 k67 = feedbackReportFragment.A07;
                    if (k67 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    FbUserSession fbUserSession5 = feedbackReportFragment.A00;
                    if (fbUserSession5 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    AOx aOx = fRXParams.A01;
                    csz.A0a(aOx);
                    AOv aOv = fRXParams.A0A;
                    csz.A0a(aOv);
                    k67.A08(fbUserSession5, aOx, threadKey, aOv, 0Rv.A01);
                    return;
                }
                return;
            case 23:
                AdditionalAction additionalAction = (AdditionalAction) this.A00;
                Jhk jhk = (Jhk) this.A01;
                if (additionalAction.A09) {
                    jhk.A00.A07(additionalAction);
                    return;
                }
                return;
            case 24:
                K3m k3m = (K3m) this.A00;
                FeedbackReportFragment feedbackReportFragment2 = k3m.A07;
                if (feedbackReportFragment2 == null) {
                    throw 001.A0P();
                }
                k3m.A06.A03("victim_search_started");
                feedbackReportFragment2.A21((String) null, false);
                return;
            case 25:
                interfaceC0662Knb = ((J2c) this.A01).A02;
                if (interfaceC0662Knb != null) {
                    interfaceC0662Knb.Ece((User) this.A00, "search");
                    return;
                }
                return;
            case 26:
                interfaceC0662Knb = ((KO0) this.A01).A02;
                if (interfaceC0662Knb != null) {
                    interfaceC0662Knb.Ece((User) this.A00, "search");
                    return;
                }
                return;
            case 27:
                csz.A0n(view2);
                r0 = ((PrivacySettingSupportInbox) this.A01).A03;
                7Bt.A0g(r0).A0A(view2.getContext(), (Intent) this.A00);
                return;
            case 28:
                J37 j37 = (J37) this.A00;
                L6E l6e = (L6E) this.A01;
                if (l6e.DCb() == null || (strDCb = l6e.DCb()) == null || strDCb.length() == 0 || j37.getContext() == null) {
                    return;
                }
                190.A03(115875);
                FbUserSession fbUserSession6 = j37.A00;
                if (fbUserSession6 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                String strDCb2 = l6e.DCb();
                if (strDCb2 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                0K2 r6 = 1Nf.A00(fbUserSession6).A5Z(18j.A00(2831));
                if (r6.isSampled()) {
                    r6.A9w("item_id", strDCb2);
                    r6.EAs();
                }
                ((JuP) 195.A02(115165)).A03("report_detail_tapped");
                Context context4 = j37.getContext();
                if (context4 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                String strDCb3 = l6e.DCb();
                if (strDCb3 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                String strDCa = l6e.DCa();
                Intent intentA0K = 18k.A0K(context4, MessengerSupportInboxItemDetailActivity.class);
                intentA0K.putExtra("item_id", strDCb3);
                intentA0K.putExtra("screen_title", strDCa);
                18l.A0Q().A0A(j37.getContext(), intentA0K);
                return;
            case 29:
                MessengerKidsProfileSetting messengerKidsProfileSetting = (MessengerKidsProfileSetting) this.A01;
                FbUserSession fbUserSession7 = messengerKidsProfileSetting.A02;
                ((JRp) 1DJ.A06(fbUserSession7, 115925)).A05 = true;
                19I.A0H(messengerKidsProfileSetting.A04);
                0K2 r9 = 1Nf.A00(fbUserSession7).A5Z("mk_messenger_me_tab");
                if (r9.isSampled()) {
                    r9.A9w("action", "mk_see_all_tapped");
                    r9.EAs();
                }
                ((InterfaceC0677Knq) this.A00).G4Y();
                return;
            case 30:
                Ji3 ji3 = (Ji3) this.A00;
                C0280KYe c0280KYe = (C0280KYe) this.A01;
                I1A i1a = ji3.A00;
                InterfaceC0753Kp4 interfaceC0753Kp4 = i1a.A07;
                if (interfaceC0753Kp4 == null) {
                    fbUserSession = i1a.A00;
                    if (fbUserSession == null) {
                        r3 = 1Nf.A00(fbUserSession).A5Z("messenger_armadillo_md_keys_mgmt");
                        if (r3.isSampled()) {
                            r3.A9w("event_name", "armadillo_key_mgmt_users_page_select_user");
                            r3.A9w("flow_id", i1a.A08);
                            r3.EAs();
                            return;
                        }
                        return;
                    }
                    18k.A1I();
                } else {
                    FbUserSessionImpl fbUserSessionImpl = i1a.A00;
                    if (fbUserSessionImpl == null) {
                        18k.A1I();
                    } else {
                        String str2 = fbUserSessionImpl.A00;
                        User user = c0280KYe.A03;
                        interfaceC0753Kp4.FJC(null, user.A0p, null, null, null, str2.equals(user.A18) ? 1 : 2, -1L, false, false);
                        fbUserSession = i1a.A00;
                        if (fbUserSession == null) {
                            r3 = 1Nf.A00(fbUserSession).A5Z("messenger_armadillo_md_keys_mgmt");
                            if (r3.isSampled()) {
                                r3.A9w("event_name", "armadillo_key_mgmt_users_page_select_user");
                                r3.A9w("flow_id", i1a.A08);
                                r3.EAs();
                                return;
                            }
                            return;
                        }
                        18k.A1I();
                    }
                }
                throw 0S4.createAndThrow();
            case 31:
                Ji4 ji4 = (Ji4) this.A00;
                C0280KYe c0280KYe2 = (C0280KYe) this.A01;
                I19 i19 = ji4.A00;
                UuZ uuZ = i19.A04;
                if (uuZ == null) {
                    csz.A0x("keyVerificationLogger");
                } else {
                    UuZ.A00(uuZ).flowMarkPoint(uuZ.A00, "compare_keys_contact_row_click");
                    InterfaceC0753Kp4 interfaceC0753Kp5 = i19.A07;
                    if (interfaceC0753Kp5 == null) {
                        return;
                    }
                    FbUserSessionImpl fbUserSessionImpl2 = i19.A00;
                    if (fbUserSessionImpl2 != null) {
                        String str3 = fbUserSessionImpl2.A00;
                        User user2 = c0280KYe2.A03;
                        interfaceC0753Kp5.FJC(null, user2.A0p, null, null, null, str3.equals(user2.A18) ? 1 : 2, -1L, false, false);
                        return;
                    }
                    18k.A1I();
                }
                throw 0S4.createAndThrow();
            case 32:
                Jov jov = (Jov) this.A01;
                K1v k1v = (K1v) jov.A0M.getValue();
                FbUserSession fbUserSession8 = jov.A01;
                ThreadKey threadKey2 = (ThreadKey) this.A00;
                csz.A0q(fbUserSession8, 0);
                0MK r10 = k1v.A01.A00;
                18l.A1M(18n.A0D(r10), 1FI.A02(threadKey2), !18k.A0b(r10).BA7(1FI.A02(threadKey2), false));
                ((JsO) 18k.A0q(k1v.A08)).A00(threadKey2, -1L);
                jov.A0I.A01.A1q();
                return;
            case 33:
                ((IyR) this.A01).A01.A00(((AutomatedResponseCustomQuestionModel) this.A00).A00);
                return;
            case 34:
                BusinessInboxToolsTabSetting businessInboxToolsTabSetting = (BusinessInboxToolsTabSetting) this.A00;
                Fragment fragmentA0X = businessInboxToolsTabSetting.A01.A0X(2131430133);
                if (fragmentA0X != null) {
                    Fv7.A1B(fragmentA0X);
                }
                FbUserSession fbUserSession9 = businessInboxToolsTabSetting.A02;
                r3 = 18l.A0G(fbUserSession9).A5Z(18j.A00(2575));
                if (r3.isSampled()) {
                    18k.A1M(r3, "biim_tools_tab");
                    Hxw hxw = new Hxw();
                    HqC.A1G(hxw, false);
                    HqE.A15(r3, hxw, fbUserSession9);
                    r3.EAs();
                    return;
                }
                return;
            case 35:
                ((Iyv) this.A01).A0A.invoke(((JVF) this.A00).A00());
                return;
            case 36:
                InterfaceC0801Kpr interfaceC0801Kpr = ((Ix2) this.A01).A03;
                Object obj2 = this.A00;
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = ((KNL) interfaceC0801Kpr).A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                19I.A0H(immersiveProfileBottomSheetFragment.A07);
                FbUserSession fbUserSession10 = ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession;
                8eU r11 = immersiveProfileBottomSheetFragment.A00;
                if (r11 == null) {
                    HqA.A12();
                } else {
                    2bM r12 = 2bM.A0T;
                    2lG r13 = 2lG.A0M;
                    User user3 = immersiveProfileBottomSheetFragment.A06;
                    if (user3 == null) {
                        HqA.A10();
                    } else {
                        long jA07 = 7Bs.A07(user3);
                        ThreadKey threadKey3 = immersiveProfileBottomSheetFragment.A04;
                        if (threadKey3 == null) {
                            csz.A0x("threadKey");
                        } else {
                            HrL.A03(r13, r11, r12, fbUserSession10, threadKey3.A16(), jA07);
                            ImmersiveProfileBottomSheetFragment.A05(immersiveProfileBottomSheetFragment, "block");
                            K5p k5pA00 = K5p.A00(immersiveProfileBottomSheetFragment);
                            immersiveProfileBottomSheetFragment.requireContext();
                            ThreadKey threadKey4 = immersiveProfileBottomSheetFragment.A04;
                            if (threadKey4 != null) {
                                4uo.A00(2Oy.A00, ((BaseMigBottomSheetDialogFragment) immersiveProfileBottomSheetFragment).fbUserSession, CallerContext.A0A("ImmersiveProfileBottomSheetFragment"), HqD.A0S(), threadKey4).A03(new KKK(1, k5pA00, immersiveProfileBottomSheetFragment, obj2));
                                return;
                            }
                            csz.A0x("threadKey");
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 37:
                csz.A0n(view2);
                eyj eyjVar = (eyj) this.A01;
                boolean zA1X = 18n.A1X((Fuk) ((eLo) eyjVar.A0A.getValue()).A02.getValue());
                InterfaceC0805Kpv interfaceC0805Kpv = (InterfaceC0805Kpv) this.A00;
                if (zA1X) {
                    eyj.A01(view2, eyjVar, interfaceC0805Kpv);
                    return;
                }
                if (eyjVar.A07 != null || (e3nA00 = eyj.A00(view2, eyjVar)) == null) {
                    return;
                }
                JNJ jnj = new JNJ();
                jnj.A00 = view2;
                jnj.A01 = interfaceC0805Kpv;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                eyjVar.A07 = jnj;
                try {
                    if (18n.A1W(e3nA00.A01, eyjVar.A0D)) {
                        FbUserSession fbUserSession11 = eyjVar.A00;
                        csz.A0n(fbUserSession11);
                        Biv.A05(fbUserSession11, (Long) null, 15, 11, 4);
                        View viewFindFocus = e3nA00.A00.findFocus();
                        View view3 = viewFindFocus;
                        if (viewFindFocus == null) {
                            view3 = view2;
                        }
                        B2t.A01(view3);
                        if (viewFindFocus != null) {
                            view2 = viewFindFocus;
                        }
                        view2.clearFocus();
                        return;
                    }
                } catch (RuntimeException e) {
                    0sS.A0H(css.A00(124), css.A00(301), e);
                }
                eyjVar.A07 = null;
                return;
            case 38:
                function1 = ((OKr) this.A01).A02;
                obj = this.A00;
                function1.invoke(obj);
                return;
            case 39:
                19I.A0H(Jcz.A00);
                K3R.A01(JHF.A02, JH7.A05, (FbUserSession) this.A01, (Long) null, (java.util.Map) null);
                JcE.A00((Context) this.A00);
                return;
            case 40:
                csz.A0n(view2);
                ((InterfaceC0674Knn) this.A01).EtP(((Jmt) this.A00).A02, view2);
                return;
            case 41:
                csz.A0n(view2);
                LegacyMigBottomSheetDialogFragment legacyMigBottomSheetDialogFragment = ((7l8) this.A00).A00;
                if (legacyMigBottomSheetDialogFragment != null) {
                    legacyMigBottomSheetDialogFragment.A1O();
                }
                onClickListener = (View.OnClickListener) this.A01;
                onClickListener.onClick(view2);
                return;
            case 42:
                csz.A0n(view2);
                LegacyMigBottomSheetDialogFragment legacyMigBottomSheetDialogFragment2 = ((7l8) this.A00).A00;
                if (legacyMigBottomSheetDialogFragment2 != null) {
                    legacyMigBottomSheetDialogFragment2.A1O();
                }
                onClickListener = ((HCN) this.A01).A01;
                onClickListener.onClick(view2);
                return;
            case 43:
                Jzb jzb = (Jzb) this.A01;
                Context context5 = (Context) this.A00;
                if (((7Yk) 19I.A0F(jzb.A07)).A03() != 7Yp.A04) {
                    Jzb.A00(context5, jzb, false);
                    return;
                }
                Jzb.A01(7Yp.A05, jzb, false);
                19I.A0H(jzb.A06);
                JyN.A00(Fv8.A0k(), "", 7L);
                return;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                csz.A0n(view2);
                ((InterfaceC0696Ko9) this.A00).ETO(view2, (User) this.A01);
                return;
            case 45:
                JzZ jzZ = (JzZ) this.A01;
                User user4 = (User) this.A00;
                19I.A0H(jzZ.A08);
                I0G i0g = jzZ.A09;
                if (i0g != null) {
                    ThreadKey threadKeyA0X = ThreadKey.A0X(7Bs.A07(user4), 4HW.A0C(jzZ.A01));
                    K45 k45 = (K45) Fv6.A13(i0g, 115305);
                    FbUserSession fbUserSession12 = i0g.A00;
                    if (fbUserSession12 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    k45.A05(fbUserSession12, threadKeyA0X, "restricted_list_fragment");
                    return;
                }
                return;
            case 46:
                function1 = ((IwE) this.A01).A05;
                obj = this.A00;
                function1.invoke(obj);
                return;
            case 47:
                function1 = ((IwF) this.A01).A04;
                obj = this.A00;
                function1.invoke(obj);
                return;
        }
    }
}
