package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.MuteMemberOptionsFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.graph.usercontrols.hidecontact.confirmationview.nux.HideContactNuxFragment;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.integrity.frx.selectmessages.SelectMessagesFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.navigation.home.drawer.analytics.MenuRedesignLogger;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.neue.nux.NeueNuxLearnMoreFragment;
import com.facebook.messaging.neue.nux.NeueNuxLearnMoreViewModel;
import com.facebook.messaging.newfriendbump.bottomsheet.turnonupsell.NewFriendBumpTurnOnUpsellBottomSheetFragment;
import com.facebook.messaging.settings.mesettings.surface.MessengerMePreferenceActivity;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.messaging.watchparty.msys.liveupdates.WatchPartyLiveUpdatesBottomSheet;
import com.facebook.messaging.wellbeing.selfremediation.block.group.blockmember.BlockMemberFragment;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRX implements InterfaceC0806Kpw {
    public final int $t;
    public final Object A00;

    public KRX(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static KRX A00(Object obj, int i) {
        return new KRX(obj, i);
    }

    public static void A01(SxY sxY, Object obj, int i) {
        sxY.A2A(new KRX(obj, i));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:387:0x071b  */
    /* JADX WARN: Code duplicated, block: B:389:0x071f  */
    /* JADX WARN: Code duplicated, block: B:429:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:431:0x0807  */
    /* JADX WARN: Code duplicated, block: B:432:0x080c  */
    /* JADX WARN: Code duplicated, block: B:434:0x0810  */
    /* JADX WARN: Code duplicated, block: B:435:0x0815  */
    /* JADX WARN: Code duplicated, block: B:437:0x081e  */
    /* JADX WARN: Code duplicated, block: B:620:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0170  */
    /* JADX WARN: Code duplicated, block: B:88:0x018d  */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x05aa: INVOKE (r0 I:androidx.fragment.app.FragmentActivity) = (r4 I:androidx.fragment.app.Fragment) VIRTUAL call: androidx.fragment.app.Fragment.getActivity():androidx.fragment.app.FragmentActivity, block:B:320:0x05aa */
    @Override // X.InterfaceC0806Kpw
    public final void FEB() throws 0S4 {
        FragmentActivity activity;
        FragmentActivity activity2;
        InterfaceC0690Ko3 interfaceC0690Ko3;
        Fragment fragment;
        09m r1;
        Function0 function0;
        boolean z;
        JtB jtB;
        DeletionFlowFragment deletionFlowFragment;
        FragmentActivity fragmentActivityRequireActivity;
        5KX r2;
        String str;
        I0p i0p;
        5KX r3;
        String str2;
        I0j i0j;
        ChannelCreationViewState channelCreationViewStateA00;
        Long l;
        ThreadKey threadKeyA0B;
        Context contextRequireContext;
        String strA0f;
        FbUserSession fbUserSession;
        String str3;
        FbUserSession fbUserSession2;
        5KX r4;
        Object value;
        boolean z2;
        boolean z3;
        String str4;
        Yod yod;
        boolean z4;
        EnumC4147MDq enumC4147MDq;
        boolean z5;
        try {
            switch (this.$t) {
                case 0:
                    function0 = ((Ius) this.A00).A04;
                    function0.invoke();
                    return;
                case TonePalette.NEUTRAL /* 1 */:
                    function0 = ((Iut) this.A00).A04;
                    function0.invoke();
                    return;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    J3b j3b = (J3b) this.A00;
                    5KX r0 = j3b.A00;
                    if (r0 == null || !r0.E4M() || (r2 = j3b.A00) == null) {
                        return;
                    }
                    str = "ManageAiDigestFriendsPickerFragment";
                    r2.FUk(str);
                    return;
                case 3:
                    J3c j3c = (J3c) this.A00;
                    5KX r5 = j3c.A00;
                    if (r5 == null || !r5.E4M() || (r2 = j3c.A00) == null) {
                        return;
                    }
                    str = "ManageAiDigestSettingsFragment";
                    r2.FUk(str);
                    return;
                case 4:
                case 91:
                    r1 = (09m) this.A00;
                    r1.A1O();
                    return;
                case 5:
                    function0 = ((IxO) this.A00).A03;
                    function0.invoke();
                    return;
                case 6:
                    r2 = ((J3m) this.A00).A00;
                    if (r2 == null && r2.E4M()) {
                        str = "memu_settings_fragment_content_tag";
                        r2.FUk(str);
                        return;
                    }
                    return;
                case 7:
                    r2 = ((MemuSettingFragment) this.A00).A00;
                    if (r2 == null) {
                        return;
                    } else {
                        return;
                    }
                case 8:
                    J3a j3a = (J3a) this.A00;
                    r2 = j3a.A00;
                    if (r2 == null || !r2.E4M()) {
                        return;
                    }
                    Hvb hvb = (Hvb) j3a.A04.getValue();
                    Yoq yoq = hvb.A08;
                    do {
                        value = yoq.getValue();
                        IqR iqR = (IqR) value;
                        z2 = iqR.A04;
                        z3 = iqR.A05;
                        str4 = iqR.A01;
                        yod = iqR.A02;
                        z4 = iqR.A03;
                        enumC4147MDq = iqR.A00;
                        z5 = iqR.A06;
                        csz.A0g(yod);
                        csz.A0j(enumC4147MDq);
                    } while (!yoq.AYl(value, new IqR(enumC4147MDq, str4, yod, z2, z3, false, z4, z5)));
                    hvb.A01();
                    str = "memu_settings_uploaded_photos_content_tag";
                    r2.FUk(str);
                    return;
                case 9:
                    r2 = ((J3K) this.A00).A00;
                    if (r2 == null || !r2.E4M()) {
                        return;
                    }
                    str = "ai_generated_photos_content_tag";
                    r2.FUk(str);
                    return;
                case 10:
                    J3e j3e = (J3e) this.A00;
                    5KX r6 = j3e.A02;
                    if (r6 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r6.E4M()) {
                            return;
                        }
                        r3 = j3e.A02;
                        if (r3 != null) {
                            str2 = "AiBotEmbodimentPipSettingFragmentContentTag";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 11:
                    function0 = ((IwG) this.A00).A02;
                    function0.invoke();
                    return;
                case 12:
                    function0 = ((Ix7) this.A00).A06;
                    function0.invoke();
                    return;
                case 13:
                    r2 = ((J3N) this.A00).A00;
                    if (r2 == null || !r2.E4M()) {
                        return;
                    }
                    str = "APP_ICON_SETTING_FRAGMENT_TAG";
                    r2.FUk(str);
                    return;
                case 14:
                    r2 = ((J3S) this.A00).A00;
                    if (r2 == null || !r2.E4M()) {
                        return;
                    }
                    str = "ACCENT_COLOR_SETTING_FRAGMENT_TAG";
                    r2.FUk(str);
                    return;
                case 15:
                case 85:
                    fragment = (Fragment) this.A00;
                    activity2 = fragment.requireActivity();
                    activity2.finish();
                    return;
                case 16:
                    J3k j3k = (J3k) this.A00;
                    5KX r7 = j3k.A01;
                    if (r7 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r7.E4M()) {
                            return;
                        }
                        r3 = j3k.A01;
                        if (r3 != null) {
                            str2 = "b2p_call_consent_content_tag";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 17:
                    J3g j3g = (J3g) this.A00;
                    5KX r8 = j3g.A01;
                    if (r8 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r8.E4M()) {
                            return;
                        }
                        r3 = j3g.A01;
                        if (r3 != null) {
                            str2 = "marketing_messaging_opt_in_status_hub_fragment_content_tag";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 18:
                    MuteMemberOptionsFragment muteMemberOptionsFragment = (MuteMemberOptionsFragment) this.A00;
                    if (muteMemberOptionsFragment.A04 == null) {
                        csz.A0x("adminActionsUiHelper");
                        throw 0S4.createAndThrow();
                    }
                    r2 = muteMemberOptionsFragment.A03;
                    0YG parentFragmentManager = muteMemberOptionsFragment.getParentFragmentManager();
                    str = "MuteMemberOptionsFragment";
                    if (r2 == null || !r2.E4M()) {
                        HqD.A17(muteMemberOptionsFragment, parentFragmentManager);
                        return;
                    }
                    r2.FUk(str);
                    return;
                case 19:
                    HqP.A02((2Vu) this.A00, 31);
                    return;
                case 20:
                    Fragment fragment2 = (Fragment) this.A00;
                    Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                    HqD.A17(fragment2, fragment2.getParentFragmentManager());
                    return;
                case 21:
                    i0j = (I0j) this.A00;
                    I0j.A03(i0j);
                    if (!I0j.A08(i0j)) {
                        return;
                    }
                    channelCreationViewStateA00 = K44.A00(i0j);
                    l = channelCreationViewStateA00.A04;
                    if (l != null) {
                        throw 001.A0P();
                    }
                    threadKeyA0B = ThreadKey.A0B(l.longValue());
                    contextRequireContext = i0j.requireContext();
                    190.A03(115227);
                    strA0f = 18l.A0f();
                    fbUserSession = i0j.A00;
                    if (fbUserSession == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        String strValueOf = String.valueOf(l);
                        str3 = channelCreationViewStateA00.A09;
                        HqJ.A01(contextRequireContext, 2zL.A17, fbUserSession, threadKeyA0B, strValueOf, str3, strA0f, "ia_inbox", "community_creation_sheet_guided", "community_create_button", "render_direct_invite_sheet");
                        fbUserSession2 = i0j.A00;
                        if (fbUserSession2 == null) {
                            csz.A0x("fbUserSession");
                        } else {
                            r4 = i0j.A01;
                            if (r4 == null) {
                                HqJ.A03(fbUserSession2, r4, JF3.A05, threadKeyA0B, str3, strA0f);
                                return;
                            }
                            Fv3.A1C();
                        }
                    }
                    throw 0S4.createAndThrow();
                case 22:
                    i0j = (I0j) this.A00;
                    I0j.A03(i0j);
                    if (I0j.A08(i0j)) {
                        I0j.A06(i0j, (String) null, "dismiss", (java.util.Map) null);
                        channelCreationViewStateA00 = K44.A00(i0j);
                        l = channelCreationViewStateA00.A04;
                        if (l != null) {
                            throw 001.A0P();
                        }
                        threadKeyA0B = ThreadKey.A0B(l.longValue());
                        contextRequireContext = i0j.requireContext();
                        190.A03(115227);
                        strA0f = 18l.A0f();
                        fbUserSession = i0j.A00;
                        if (fbUserSession == null) {
                            csz.A0x("fbUserSession");
                        } else {
                            String strValueOf2 = String.valueOf(l);
                            str3 = channelCreationViewStateA00.A09;
                            HqJ.A01(contextRequireContext, 2zL.A17, fbUserSession, threadKeyA0B, strValueOf2, str3, strA0f, "ia_inbox", "community_creation_sheet_guided", "community_create_button", "render_direct_invite_sheet");
                            fbUserSession2 = i0j.A00;
                            if (fbUserSession2 == null) {
                                csz.A0x("fbUserSession");
                            } else {
                                r4 = i0j.A01;
                                if (r4 == null) {
                                    HqJ.A03(fbUserSession2, r4, JF3.A05, threadKeyA0B, str3, strA0f);
                                    return;
                                }
                                Fv3.A1C();
                            }
                        }
                        throw 0S4.createAndThrow();
                    }
                    return;
                case 23:
                    I0k.A07((I0k) this.A00);
                    return;
                case 24:
                    I0T i0t = (I0T) this.A00;
                    5KX r9 = i0t.A00;
                    if (r9 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r9.E4M()) {
                            return;
                        }
                        r3 = i0t.A00;
                        if (r3 != null) {
                            str2 = "CategoryOrganizationFragment";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 25:
                    I17 i17 = (I17) this.A00;
                    5KX r10 = i17.A02;
                    if (r10 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r10.E4M()) {
                            return;
                        }
                        r3 = i17.A02;
                        if (r3 != null) {
                            str2 = "CommunityCreationPreviewFragment";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 26:
                    I0g.A03((I0g) this.A00);
                    return;
                case 27:
                    I12.A02((I12) this.A00);
                    return;
                case 28:
                    I0v i0v = (I0v) this.A00;
                    K3q k3qA0W = HqC.A0W(i0v.A0D);
                    FbUserSession fbUserSession3 = i0v.A00;
                    if (fbUserSession3 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    k3qA0W.A03(fbUserSession3, new CommunityMessagingLoggerModel(JHL.A0C, Jwe.A01(i0v.A06), (String) null, (String) null, (String) null, (String) null, AbstractC1599L6s.A00(123), "community_creation_message_group_chat", fv3.A00(6), (String) null, (String) null, (java.util.Map) null));
                    I0v.A01(i0v);
                    return;
                case 29:
                    I13.A03((I13) this.A00, false);
                    return;
                case 30:
                    I0f i0f = (I0f) this.A00;
                    5KX r11 = i0f.A01;
                    if (r11 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r11.E4M()) {
                            return;
                        }
                        r3 = i0f.A01;
                        if (r3 != null) {
                            str2 = "CommunityNotificationSettingsFragment";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 31:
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
                                K0O.A00(k0o.A00, k0o, (String) null, (String) null, 6, 0, jA09, HqC.A0A(community2), HqE.A03(communityEditingProfileFragment.A0C));
                                if (communityEditingProfileFragment.A06 == null) {
                                    csz.A0x("alertDialogBuilderFactory");
                                } else {
                                    Context contextRequireContext2 = communityEditingProfileFragment.requireContext();
                                    MigColorScheme migColorScheme = communityEditingProfileFragment.A07;
                                    if (migColorScheme != null) {
                                        HvU hvU = new HvU(contextRequireContext2, migColorScheme);
                                        hvU.A0L(2132021317);
                                        hvU.A03(2132021316);
                                        hvU.A07(K8A.A00(communityEditingProfileFragment, 29));
                                        hvU.A06(K8A.A00(communityEditingProfileFragment, 30));
                                        hvU.A0E();
                                        return;
                                    }
                                    Fv3.A1B();
                                }
                            }
                        }
                    }
                    throw 0S4.createAndThrow();
                case 32:
                    I03 i03 = (I03) this.A00;
                    5KX r12 = i03.A00;
                    if (r12 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r12.E4M()) {
                            return;
                        }
                        r3 = i03.A00;
                        if (r3 != null) {
                            str2 = "CommunityProfileFragment";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 33:
                case 37:
                case 38:
                case 42:
                case 58:
                case 59:
                case 72:
                default:
                    fragmentActivityRequireActivity = ((Fragment) this.A00).getActivity();
                    if (fragmentActivityRequireActivity == null) {
                        return;
                    }
                    fragmentActivityRequireActivity.onBackPressed();
                    return;
                case 34:
                    I0V i0v2 = (I0V) this.A00;
                    5KX r13 = i0v2.A01;
                    if (r13 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r13.E4M()) {
                            return;
                        }
                        r3 = i0v2.A01;
                        if (r3 != null) {
                            str2 = "CommunityInviteLinkFragment";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 35:
                    ((Iwi) this.A00).A02.FUk("CommunityCreationFragment");
                    return;
                case 36:
                    I07 i07 = (I07) this.A00;
                    5KX r14 = i07.A00;
                    if (r14 == null || !r14.E4M() || (r2 = i07.A00) == null) {
                        return;
                    }
                    str = "suggested_community_chat_fragment_tag";
                    r2.FUk(str);
                    return;
                case 39:
                    I0D i0d = (I0D) this.A00;
                    5KX r15 = i0d.A01;
                    if (r15 == null || !r15.E4M()) {
                        return;
                    }
                    r2 = i0d.A01;
                    csz.A0p(r2);
                    str = "nicknames_fragment_content_tag";
                    r2.FUk(str);
                    return;
                case 40:
                    r2 = Fv5.A0B((Fragment) this.A00);
                    if (r2.E4M()) {
                        str = "VerifyKeysInChatSettingFragment";
                        r2.FUk(str);
                        return;
                    }
                    return;
                case 41:
                    function0 = ((IuL) this.A00).A00.A04;
                    function0.invoke();
                    return;
                case 43:
                    r1 = (HideContactNuxFragment) this.A00;
                    Jqc jqc = ((HideContactNuxFragment) r1).A02;
                    if (jqc != null) {
                        FbUserSession fbUserSession4 = ((HideContactNuxFragment) r1).A01;
                        if (fbUserSession4 == null) {
                            18k.A1I();
                        } else {
                            String strA0u = HqA.A0u((User) ((HideContactNuxFragment) r1).A09.getValue());
                            Integer num = ((HideContactNuxFragment) r1).A06;
                            if (num == null) {
                                throw 001.A0P();
                            }
                            int iIntValue = num.intValue();
                            3FW r16 = ((HideContactNuxFragment) r1).A00;
                            if (r16 == null) {
                                csz.A0x("msgrPresenceType");
                            } else {
                                String str5 = ((HideContactNuxFragment) r1).A07;
                                if (str5 == null) {
                                    csz.A0x("msgrHidingEntryPoint");
                                } else {
                                    jqc.A01(r16, fbUserSession4, strA0u, str5, "cancel", iIntValue);
                                }
                            }
                        }
                        throw 0S4.createAndThrow();
                    }
                    r1.A1O();
                    return;
                case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                    J3j j3j = (J3j) this.A00;
                    5KX r17 = j3j.A01;
                    if (r17 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r17.E4M()) {
                            return;
                        }
                        r3 = j3j.A01;
                        if (r3 != null) {
                            str2 = "HiddenContactListFragment";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 45:
                    I0b.A01((I0b) this.A00);
                    return;
                case 46:
                    function0 = ((Ivt) this.A00).A04;
                    function0.invoke();
                    return;
                case 47:
                    deletionFlowFragment = (DeletionFlowFragment) this.A00;
                    7Bs.A0W(deletionFlowFragment.A0B).flowMarkPoint(deletionFlowFragment.A01, "thread_list_cancel_click");
                    7Bs.A0W(deletionFlowFragment.A0B).flowEndSuccess(deletionFlowFragment.A01);
                    fragmentActivityRequireActivity = deletionFlowFragment.requireActivity();
                    fragmentActivityRequireActivity.onBackPressed();
                    return;
                case 48:
                    I0Y i0y = (I0Y) this.A00;
                    int i = I0Y.A07;
                    0MK r18 = i0y.A06.A00;
                    7Bs.A0V(r18).flowMarkPoint(i0y.A00, "nux_cancel_click");
                    7Bs.A0V(r18).flowEndSuccess(i0y.A00);
                    I0Y.A01(i0y);
                    return;
                case 49:
                    ((View.OnClickListener) this.A00).onClick(null);
                    return;
                case 50:
                    SelectMessagesFragment selectMessagesFragment = ((Jhc) this.A00).A00;
                    J1Q j1q = selectMessagesFragment.A02;
                    if (j1q == null) {
                        Fv3.A19();
                    } else {
                        FbUserSession fbUserSession5 = selectMessagesFragment.A00;
                        if (fbUserSession5 != null) {
                            j1q.A0l(fbUserSession5);
                            return;
                        }
                        18k.A1I();
                    }
                    throw 0S4.createAndThrow();
                case 51:
                    IwN iwN = (IwN) this.A00;
                    z = iwN.A06;
                    jtB = iwN.A01;
                    if (z) {
                        jtB.A01();
                        return;
                    } else {
                        jtB.A00();
                        return;
                    }
                case 52:
                    KLi kLi = (KLi) this.A00;
                    z = kLi.A0A;
                    jtB = kLi.A06;
                    if (z) {
                        jtB.A01();
                        return;
                    } else {
                        jtB.A00();
                        return;
                    }
                case 53:
                    ((I0p) this.A00).EPP();
                    return;
                case 54:
                    J3h j3h = (J3h) this.A00;
                    5KX r19 = j3h.A02;
                    if (r19 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r19.E4M()) {
                            return;
                        }
                        ((Jq1) 19I.A0F(j3h.A05)).A00(1 - (j3h.A04 ? 0Rv.A01 : 0Rv.A0C).intValue() != 0 ? "toggle_off" : "toggle_on");
                        r3 = j3h.A02;
                        if (r3 != null) {
                            str2 = "save_photos_and_videos_fragment_content_tag";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 55:
                    r2 = Fv5.A0B((Fragment) this.A00);
                    if (r2.E4M()) {
                        str = "end_to_end_chats_fragment";
                        r2.FUk(str);
                        return;
                    }
                    return;
                case 56:
                    HtE htE = (HtE) this.A00;
                    r3 = Fv5.A0B(htE);
                    if (r3.E4M()) {
                        ((Jqc) 19I.A0F(htE.A04)).A01 = null;
                        str2 = "PrivacyShortcutsPreferenceFragment";
                        r3.FUk(str2);
                        return;
                    }
                    return;
                case 57:
                    i0p = (I0p) this.A00;
                    if (i0p.EPP()) {
                        return;
                    }
                    activity2 = i0p.getActivity();
                    if (activity2 == null) {
                        return;
                    }
                    activity2.finish();
                    return;
                case 60:
                    I04 i04 = (I04) this.A00;
                    5KX r20 = i04.A00;
                    if (r20 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r20.E4M()) {
                            return;
                        }
                        r3 = i04.A00;
                        if (r3 != null) {
                            str2 = "placed_orders_list_fragment_tag";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 61:
                    NeueNuxLearnMoreFragment neueNuxLearnMoreFragment = (NeueNuxLearnMoreFragment) this.A00;
                    Rkk rkk = neueNuxLearnMoreFragment.A03;
                    if (rkk == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    FbUserSession fbUserSession6 = neueNuxLearnMoreFragment.A00;
                    if (fbUserSession6 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    rkk.A03(fbUserSession6, 4HV.A00(1827));
                    Bundle bundleA06 = 001.A06();
                    NeueNuxLearnMoreViewModel neueNuxLearnMoreViewModel = neueNuxLearnMoreFragment.A04;
                    if (neueNuxLearnMoreViewModel == null) {
                        csz.A0x("neueNuxLearnMoreViewModel");
                        throw 0S4.createAndThrow();
                    }
                    bundleA06.putParcelable(QJC.A00(121), neueNuxLearnMoreViewModel);
                    neueNuxLearnMoreFragment.A1r(bundleA06, "back_to_learn_more_entrypoint", "nux_learn_more_back_button");
                    return;
                case 62:
                    NewFriendBumpTurnOnUpsellBottomSheetFragment.A03((NewFriendBumpTurnOnUpsellBottomSheetFragment) this.A00);
                    return;
                case 63:
                    I0B i0b = (I0B) this.A00;
                    5KX r21 = i0b.A01;
                    if (r21 == null || !r21.E4M() || (r2 = i0b.A01) == null) {
                        return;
                    }
                    str = "notification_sound_fragment_content_tag";
                    r2.FUk(str);
                    return;
                case 64:
                    ((Iyh) this.A00).A00.ErP();
                    return;
                case 65:
                    J3f j3f = (J3f) this.A00;
                    5KX r22 = j3f.A03;
                    if (r22 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r22.E4M()) {
                            return;
                        }
                        r3 = j3f.A03;
                        if (r3 != null) {
                            str2 = "opalite_fragment_content_tag";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 66:
                    function0 = ((Ixc) this.A00).A07;
                    function0.invoke();
                    return;
                case 67:
                    function0 = ((IwT) this.A00).A02;
                    function0.invoke();
                    return;
                case 68:
                    function0 = ((Iyt) this.A00).A03;
                    function0.invoke();
                    return;
                case 69:
                    function0 = ((Iwm) this.A00).A04;
                    function0.invoke();
                    return;
                case 70:
                    r2 = ((I0J) this.A00).A00;
                    if (r2 == null || !r2.E4M()) {
                        return;
                    }
                    str = "PinnedMessagesListViewFragment";
                    r2.FUk(str);
                    return;
                case 71:
                    I1G i1g = (I1G) this.A00;
                    5KX r23 = i1g.A02;
                    if (r23 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r23.E4M()) {
                            return;
                        }
                        r3 = i1g.A02;
                        if (r3 != null) {
                            str2 = "DiscoverableChatsMembersFragment";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 73:
                    I0Q i0q = (I0Q) this.A00;
                    5KX r24 = i0q.A01;
                    if (r24 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r24.E4M()) {
                            return;
                        }
                        r3 = i0q.A01;
                        if (r3 != null) {
                            str2 = "ShowChannelInPersonalInboxSettingFragment";
                            r3.FUk(str2);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 74:
                    function0 = ((Ivb) this.A00).A02;
                    function0.invoke();
                    return;
                case 75:
                    function0 = ((Iyz) this.A00).A09;
                    function0.invoke();
                    return;
                case 76:
                    ((IyE) this.A00).A02.EUD();
                    return;
                case 77:
                    i0p = (I0q) this.A00;
                    Fragment fragmentA0a = i0p.getParentFragmentManager().A0a("MessengerInterstitialBaseFragment");
                    if (fragmentA0a != null) {
                        HqD.A17(fragmentA0a, i0p.getParentFragmentManager());
                        7cP r25 = ((I0q) i0p).A01;
                        if (r25 == null) {
                            csz.A0x("quickPromotionMsysManager");
                        } else {
                            Long l2 = i0p.A1j().A02;
                            InterstitialTrigger interstitialTrigger = ((I0q) i0p).A00;
                            if (interstitialTrigger != null) {
                                InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger.A01;
                                String strA00 = interstitialTriggerContext != null ? interstitialTriggerContext.A00("contextual_id") : null;
                                Context context = i0p.getContext();
                                if (context == null) {
                                    throw 001.A0P();
                                }
                                InterstitialTrigger interstitialTrigger2 = ((I0q) i0p).A00;
                                if (interstitialTrigger2 != null) {
                                    7cP.A01(context, interstitialTrigger2.A01, r25, l2, strA00, (List) null);
                                } else {
                                    csz.A0x("trigger");
                                }
                            } else {
                                csz.A0x("trigger");
                            }
                        }
                        throw 0S4.createAndThrow();
                    }
                    activity2 = i0p.getActivity();
                    if (activity2 == null) {
                        return;
                    }
                    activity2.finish();
                    return;
                case 78:
                    r2 = Fv5.A0B((Fragment) this.A00);
                    if (r2.E4M()) {
                        str = "MsgrQuicksnapControlsFragment";
                        r2.FUk(str);
                        return;
                    }
                    return;
                case 79:
                    r2 = Fv5.A0B((Fragment) this.A00);
                    if (r2.E4M()) {
                        str = "MsgrQuicksnapMutedParticipantsFragment";
                        r2.FUk(str);
                        return;
                    }
                    return;
                case 80:
                    J3l j3l = (J3l) this.A00;
                    5KX r26 = j3l.A01;
                    if (r26 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r26.E4M()) {
                            return;
                        }
                        r2 = j3l.A01;
                        if (r2 != null) {
                            str = "read_receipt_fragment_content_tag";
                            r2.FUk(str);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                    throw 0S4.createAndThrow();
                case 81:
                    JiW jiW = ((Iwp) this.A00).A03;
                    if (jiW == null) {
                        throw 001.A0P();
                    }
                    jiW.A00.A0Q.onBackPressed();
                    return;
                case 82:
                    ((MessengerMePreferenceActivity) this.A00).onBackPressed();
                    return;
                case 83:
                    ((I0p) this.A00).A1o();
                    return;
                case 84:
                    Jig jig = ((Iug) this.A00).A01;
                    I14 i14 = jig.A00;
                    if (i14.A04 == jig && (r3 = i14.A01) != null && r3.E4M()) {
                        str2 = "SharedAlbumAllAlbumsListFragment";
                        r3.FUk(str2);
                        return;
                    }
                    return;
                case 86:
                    r1 = ((Jiu) this.A00).A00;
                    r1.A1O();
                    return;
                case 87:
                    I0A i0a = ((Iw9) this.A00).A03.A00;
                    K42 k42 = i0a.A02;
                    if (k42 == null) {
                        csz.A0x("viewData");
                    } else {
                        JEU jeu = (JEU) k42.A05.getValue();
                        if (jeu == null || jeu.ordinal() != 4) {
                            Jtl jtl = i0a.A01;
                            if (jtl == null) {
                                csz.A0x("mediaManagerLogger");
                            } else {
                                if (i0a.A00 != null) {
                                    Long l3 = jtl.A04;
                                    if (l3 != null) {
                                        7Bs.A0W(jtl.A05).flowEndSuccess(l3.longValue());
                                    }
                                    jtl.A00 = 0;
                                    jtl.A01 = 0;
                                    jtl.A02 = 0L;
                                    i0a.requireActivity().CSy().A01();
                                    return;
                                }
                                18k.A1I();
                            }
                        } else {
                            K42 k43 = i0a.A02;
                            if (k43 != null) {
                                K42.A00(k43).A00("MEDIA_MANAGER_SELECT_CANCEL");
                                MutableLiveData mutableLiveData = k43.A05;
                                if (mutableLiveData.getValue() == JEU.A06) {
                                    Fv6.A0E(k43.A07).A00(mutableLiveData, JEU.A04);
                                    Fv6.A0E(k43.A07).A00(k43.A04, 001.A0z());
                                    return;
                                }
                                return;
                            }
                            csz.A0x("viewData");
                        }
                    }
                    throw 0S4.createAndThrow();
                case 88:
                    deletionFlowFragment = ((Iuj) this.A00).A01.A00;
                    fragmentActivityRequireActivity = deletionFlowFragment.requireActivity();
                    fragmentActivityRequireActivity.onBackPressed();
                    return;
                case 89:
                    fragment = ((Iul) this.A00).A01.A00;
                    JVp jVp = ((I0C) fragment).A01;
                    if (jVp == null) {
                        Fv3.A17();
                        throw 0S4.createAndThrow();
                    }
                    jVp.A00();
                    activity2 = fragment.requireActivity();
                    activity2.finish();
                    return;
                case 90:
                    deletionFlowFragment = (Fragment) this.A00;
                    fragmentActivityRequireActivity = deletionFlowFragment.requireActivity();
                    fragmentActivityRequireActivity.onBackPressed();
                    return;
                case 92:
                    Joa joa = (Joa) this.A00;
                    List list = Joa.A0C;
                    interfaceC0690Ko3 = joa.A09;
                    interfaceC0690Ko3.FEB();
                    return;
                case 93:
                    I0R i0r = (I0R) this.A00;
                    List listA0B = i0r.getChildFragmentManager().A0U.A0B();
                    ArrayList arrayListA0w = ANS.A0w(listA0B);
                    for (Object obj : listA0B) {
                        if (obj instanceof TF1) {
                            arrayListA0w.add(obj);
                        }
                    }
                    TF1 tf1 = (TF1) QJb.A0y(arrayListA0w);
                    if (tf1 != null && tf1.A0F) {
                        tf1.A1j();
                        return;
                    }
                    int i2 = I0R.A0N;
                    interfaceC0690Ko3 = i0r.A03;
                    if (interfaceC0690Ko3 == null) {
                        csz.A0x("onUpListener");
                        throw 0S4.createAndThrow();
                    }
                    interfaceC0690Ko3.FEB();
                    return;
                case 94:
                    MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet = ((GVM) this.A00).A01.A00;
                    Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                    metaAiThreadSummaryBottomSheet.A24().A12(MetaAiThreadSummaryBottomSheet.A03(metaAiThreadSummaryBottomSheet));
                    return;
                case 95:
                    WatchPartyLiveUpdatesBottomSheet watchPartyLiveUpdatesBottomSheet = (WatchPartyLiveUpdatesBottomSheet) this.A00;
                    WatchPartyLiveUpdatesBottomSheet.A0B(JHN.A0Z, (JHD) null, watchPartyLiveUpdatesBottomSheet, WatchPartyLiveUpdatesBottomSheet.A08(watchPartyLiveUpdatesBottomSheet, (String) null));
                    watchPartyLiveUpdatesBottomSheet.A1O();
                    return;
                case 96:
                    I0F i0f2 = ((Jzb) this.A00).A08;
                    if (i0f2 != null) {
                        5KX r27 = 2C2.A00(((Fragment) i0f2).mView);
                        if (r27.E4M()) {
                            r27.FUk("safe_website_browsing_fragment");
                            return;
                        }
                        return;
                    }
                    return;
                case 97:
                    BlockMemberFragment blockMemberFragment = (BlockMemberFragment) this.A00;
                    JjA jjA = blockMemberFragment.A06;
                    if (jjA != null) {
                        jjA.A00.A09.A00();
                    }
                    blockMemberFragment.A1P();
                    return;
                case 98:
                    KCM kcm = ((I0d) this.A00).A02;
                    if (kcm == null) {
                        Fv3.A19();
                        throw 0S4.createAndThrow();
                    }
                    i0p = kcm.A0A;
                    I0d.A01(i0p);
                    activity2 = i0p.getActivity();
                    if (activity2 == null) {
                        return;
                    }
                    activity2.finish();
                    return;
                case 99:
                    ((JSb) this.A00).A06.finish();
                    return;
                case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                    Jom jom = ((I0N) this.A00).A02;
                    if (jom == null) {
                        Fv3.A19();
                        throw 0S4.createAndThrow();
                    }
                    i0p = jom.A08;
                    activity2 = i0p.getActivity();
                    if (activity2 == null) {
                        return;
                    }
                    activity2.finish();
                    return;
                case 101:
                    I0G i0g = (I0G) this.A00;
                    JzZ jzZ = i0g.A02;
                    if (jzZ == null) {
                        Fv3.A19();
                        throw 0S4.createAndThrow();
                    }
                    I0G i0g2 = jzZ.A09;
                    if (i0g2 != null && ((5KX) i0g2.A05.getValue()).E4M()) {
                        ((5KX) i0g2.A05.getValue()).FUk("restricted_list_fragment");
                    }
                    FragmentActivity activity3 = i0g.getActivity();
                    if (activity3 != null) {
                        activity3.onNavigateUp();
                        return;
                    }
                    return;
                case 102:
                    J3U j3u = (J3U) this.A00;
                    19I.A0H(j3u.A01);
                    JHF jhf = JHF.A03;
                    JH7 jh7 = JH7.A01;
                    FbUserSession fbUserSession7 = j3u.A00;
                    if (fbUserSession7 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    K3R.A01(jhf, jh7, fbUserSession7, (Long) null, (java.util.Map) null);
                    5KX r28 = Fv5.A0B(j3u);
                    if (r28.E4M()) {
                        r28.FUk(J3U.A06);
                        return;
                    }
                    return;
                case 103:
                    J39 j39 = (J39) this.A00;
                    19I.A0H(j39.A02);
                    JHF jhf2 = JHF.A03;
                    JH7 jh8 = JH7.A02;
                    FbUserSession fbUserSession8 = j39.A00;
                    if (fbUserSession8 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    K3R.A01(jhf2, jh8, fbUserSession8, (Long) null, (java.util.Map) null);
                    5KX r29 = Fv5.A0B(j39);
                    if (r29.E4M()) {
                        r29.FUk("spectra_contacts_fragment");
                        return;
                    }
                    return;
                case 104:
                    MessageRequestsHomeFragment messageRequestsHomeFragment = (MessageRequestsHomeFragment) this.A00;
                    Context context2 = messageRequestsHomeFragment.getContext();
                    if (context2 != null) {
                        FbUserSession fbUserSession9 = messageRequestsHomeFragment.A01;
                        if (fbUserSession9 == null) {
                            18k.A1I();
                            throw 0S4.createAndThrow();
                        }
                        3dG.A00(context2, Fv3.A0C(messageRequestsHomeFragment), fbUserSession9);
                        return;
                    }
                    return;
                case 105:
                    MessageRequestsHomeFragment messageRequestsHomeFragment2 = (MessageRequestsHomeFragment) this.A00;
                    Ht6 ht6 = (Ht6) 19I.A0F(messageRequestsHomeFragment2.A0F);
                    ht6.A01 = false;
                    Hss.A00(ht6, new C0571Kko("back_out", ht6, 2));
                    if (messageRequestsHomeFragment2.A04 == JEa.A0E) {
                        MenuRedesignLogger menuRedesignLoggerA0W = HqD.A0W();
                        FbUserSession fbUserSession10 = messageRequestsHomeFragment2.A01;
                        if (fbUserSession10 == null) {
                            18k.A1I();
                            throw 0S4.createAndThrow();
                        }
                        menuRedesignLoggerA0W.A04(fbUserSession10, new FolderNameDrawerFolderKey(1CW.A0X), false);
                    }
                    messageRequestsHomeFragment2.A0J.ErQ();
                    return;
                case 106:
                    MessageRequestsHomeFragment messageRequestsHomeFragment3 = (MessageRequestsHomeFragment) this.A00;
                    if (messageRequestsHomeFragment3.A01 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    22Q.A02(messageRequestsHomeFragment3.requireContext(), false);
                    1oU r30 = messageRequestsHomeFragment3.A05;
                    if (r30 != null) {
                        r30.A1m();
                        return;
                    }
                    return;
                case 107:
                    function0 = ((Itv) this.A00).A02;
                    function0.invoke();
                    return;
            }
        } catch (IllegalStateException unused) {
            activity2 = activity.getActivity();
            if (activity2 == null) {
            }
        }
    }
}
