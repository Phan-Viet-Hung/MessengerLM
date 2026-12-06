package X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.adminactions.banmemberfromchat.BanMemberFromChatBottomSheet;
import com.facebook.messaging.communitymessaging.adminactions.blockmemberoptions.BlockMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.MuteMemberOptionsFragment;
import com.facebook.messaging.communitymessaging.adminactions.removememberoptions.RemoveMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationeducationtipsbottomsheet.CommunityCreationEducationTipsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.DirectAddDisclosureBottomSheetFragment;
import com.facebook.messaging.communitymessaging.model.CommunityCreationStatus;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonBottomSheetFragment;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PausedReasonData;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.cancelchatcaptaininvite.CancelChatCaptainInviteImplementation;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.invitechatcaptain.InviteChatCaptainImplementation;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.removechatcaptain.RemoveChatCaptainImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationdescriptioninputaccessory.CommunityCreationDescriptionInputImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationgroupchatupgradesfooteraccessory.CommunityCreationGroupChatUpgradesFooterAccessoryImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationnameinputaccessory.CommunityCreationNameInputImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationrequesttojointoggleaccessory.CommunityCreationRequestToJoinToggleImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationvisibilityaccessory.CommunityCreationVisibilityImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetoline.ShareToLineHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetotelegram.ShareToTelegramHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.addmoderatormenuitem.AddModeratorMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.banmemberfromchat.BanMemberFromChatImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.blockmemberfromgroupmenuitem.BlockMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.canceladmininvitemenuitem.CancelAdminInviteMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.cancelmoderatorinvitemenuitem.CancelModeratorInviteMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.mutememberfromgroupmenuitem.MuteMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.promotemembertoadminmenuitem.PromoteMemberToAdminMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removeadminmenuitem.RemoveAdminMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removememberfromchatmenuitem.RemoveMemberFromChatMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removememberfromgroupmenuitem.RemoveMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removemoderatormenuitem.RemoveModeratorMenuItemImplementation;
import com.facebook.messaging.communitymessaging.threadbans.data.ThreadBansModel;
import com.facebook.messaging.crossappsaves.ui.CrossAppSavesBottomSheet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.bottomsheet.model.ProfileSheet;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.ui.media.attachments.model.MediaResource;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.requesttojoin.PendingJoinRequestsCountMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Km1 extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Km1(Object obj, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
    }

    public static 1Rt A00(1Rt r1, Object obj, int i) {
        return 20Y.A0T(r1, new Km1(obj, i));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:100:0x0337  */
    /* JADX WARN: Code duplicated, block: B:102:0x034e  */
    /* JADX WARN: Code duplicated, block: B:119:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:121:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:138:0x0463  */
    /* JADX WARN: Code duplicated, block: B:140:0x047a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0562  */
    /* JADX WARN: Code duplicated, block: B:200:0x070d  */
    /* JADX WARN: Code duplicated, block: B:204:0x0716 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x0718  */
    /* JADX WARN: Code duplicated, block: B:211:0x0726  */
    /* JADX WARN: Code duplicated, block: B:214:0x073d  */
    /* JADX WARN: Code duplicated, block: B:216:0x077b  */
    /* JADX WARN: Code duplicated, block: B:254:0x0931  */
    /* JADX WARN: Code duplicated, block: B:258:0x093a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:259:0x093c  */
    /* JADX WARN: Code duplicated, block: B:265:0x094a  */
    /* JADX WARN: Code duplicated, block: B:268:0x095b  */
    /* JADX WARN: Code duplicated, block: B:270:0x09a3  */
    /* JADX WARN: Code duplicated, block: B:316:0x0b91  */
    /* JADX WARN: Code duplicated, block: B:320:0x0b9a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:321:0x0b9c  */
    /* JADX WARN: Code duplicated, block: B:327:0x0baa  */
    /* JADX WARN: Code duplicated, block: B:330:0x0bc0  */
    /* JADX WARN: Code duplicated, block: B:333:0x0c10  */
    /* JADX WARN: Code duplicated, block: B:334:0x0c1b  */
    /* JADX WARN: Code duplicated, block: B:336:0x0c20  */
    /* JADX WARN: Code duplicated, block: B:338:0x0c28  */
    /* JADX WARN: Code duplicated, block: B:340:0x0c31  */
    /* JADX WARN: Code duplicated, block: B:341:0x0c42  */
    /* JADX WARN: Code duplicated, block: B:342:0x0c4f  */
    /* JADX WARN: Code duplicated, block: B:356:0x0c7d  */
    /* JADX WARN: Code duplicated, block: B:360:0x0c86 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:361:0x0c88  */
    /* JADX WARN: Code duplicated, block: B:367:0x0c96  */
    /* JADX WARN: Code duplicated, block: B:370:0x0caf  */
    /* JADX WARN: Code duplicated, block: B:372:0x0ced  */
    public static Object A01(int i, Object obj, Object obj2) throws 0Up {
        2Vu r3;
        Function1 function1A01;
        Function0 function0;
        HvU hvUA03;
        int i2;
        K7I k7i;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V2;
        String str;
        String str2;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V3;
        java.util.Map mapA0N;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V4;
        String str3;
        String str4;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V5;
        java.util.Map mapA0N2;
        long jGenerateNewFlowId;
        7hU r10;
        JQu jQu;
        ThreadSummary threadSummary;
        1PS r2;
        Context context;
        User user;
        ThreadKey threadKey;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V6;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V7;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V8;
        String str5;
        String str6;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V9;
        java.util.Map mapA0N3;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V10;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V11;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V12;
        String str7;
        String str8;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V13;
        java.util.Map mapA0N4;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0V14;
        FbUserSession fbUserSession;
        ThreadSummary threadSummary2;
        String str9;
        String str10;
        2zL r0;
        CommunityCreationEducationTipsBottomSheetFragment communityCreationEducationTipsBottomSheetFragment;
        0YG r1;
        String strA0j;
        Long lA0e;
        ThreadSummary threadSummary3;
        String str11;
        ThreadKey threadKey2;
        ThreadKey threadKey3;
        String strA0j2;
        Long lA0e2;
        ThreadSummary threadSummary4;
        String str12;
        ThreadKey threadKey4;
        ThreadKey threadKey5;
        String strA0j3;
        Long lA0e3;
        ThreadSummary threadSummary5;
        String str13;
        ThreadKey threadKey6;
        ThreadKey threadKey7;
        PendingJoinRequestsCountMetadata pendingJoinRequestsCountMetadata;
        I0g i0g;
        KJz kJz;
        switch (i) {
            case 101:
                InterfaceC0730Koh interfaceC0730Koh = (InterfaceC0730Koh) obj2;
                19I.A0H(((I0T) A02(interfaceC0730Koh, (Km1) obj)).A07);
                ImmutableList.Builder builder = ImmutableList.builder();
                ImmutableMap.Builder builder2 = new ImmutableMap.Builder();
                Iterator it = interfaceC0730Koh.BTH().iterator();
                KJz kJz2 = null;
                while (true) {
                    int i3 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            if (kJz2 != null) {
                                builder2.put(kJz2, Integer.valueOf(i3));
                            }
                            ImmutableList immutableListA00 = 393.A00(builder);
                            ImmutableMap immutableMapBuild = builder2.build();
                            csz.A0a(immutableMapBuild);
                            Ipw ipw = new Ipw();
                            ipw.A00 = immutableListA00;
                            ipw.A01 = immutableMapBuild;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return ipw;
                        }
                        kJz = (InterfaceC0611Kmc) it.next();
                        if (!(kJz instanceof Ird)) {
                            if (!(kJz instanceof KJz)) {
                                throw 18k.A1A();
                            }
                            if (kJz2 == null) {
                                builder.add(kJz.A00);
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (kJz2 != null) {
                        builder2.put(kJz2, Integer.valueOf(i3));
                    }
                    kJz2 = kJz;
                }
                break;
            case 102:
                ((Iv8) ((Km1) obj).A00).A04.FEB();
                return Unit.INSTANCE;
            case 103:
                IxH ixH = (IxH) ((Km1) obj).A00;
                String strA00 = ((Uic) obj2).A00();
                i0g = ixH.A03.A00;
                i0g.A09 = strA00;
                I0g.A01(i0g.A00, i0g);
                return Unit.INSTANCE;
            case 104:
                IxH ixH2 = (IxH) ((Km1) obj).A00;
                String strA01 = ((Uic) obj2).A00();
                i0g = ixH2.A03.A00;
                i0g.A0A = strA01;
                I0g.A01(i0g.A00, i0g);
                return Unit.INSTANCE;
            case 105:
                MediaResource mediaResource = (MediaResource) obj2;
                ((InterfaceC0724Kob) A02(mediaResource, (Km1) obj)).Egq(mediaResource);
                return Unit.INSTANCE;
            case 106:
                ((Ivn) ((Km1) obj).A00).A01.A09 = ((Uic) obj2).A00();
                return Unit.INSTANCE;
            case 107:
                JSj jSj = (JSj) A02(obj2, (Km1) obj);
                Fv6.A0E(jSj.A03).A00(jSj.A01, obj2);
                return Unit.INSTANCE;
            case 108:
                Member member = (Member) ((Km1) obj).A00;
                csz.A0p(member);
                J0h j0h = new J0h();
                j0h.A00 = member;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j0h;
            case 109:
                ProfileSheet profileSheet = (ProfileSheet) ((Km1) obj).A00;
                csz.A0p(profileSheet);
                J0j j0j = new J0j();
                j0j.A00 = profileSheet;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j0j;
            case 110:
                DirectAddDisclosureBottomSheetFragment directAddDisclosureBottomSheetFragment = (DirectAddDisclosureBottomSheetFragment) ((Km1) obj).A00;
                directAddDisclosureBottomSheetFragment.A0D = false;
                directAddDisclosureBottomSheetFragment.A02 = (Ip5) obj2;
                directAddDisclosureBottomSheetFragment.A24().A12(directAddDisclosureBottomSheetFragment.A23(directAddDisclosureBottomSheetFragment.A24().A0B));
                return Unit.INSTANCE;
            case 111:
                function0 = ((IyM) ((Km1) obj).A00).A04;
                function0.invoke();
                return Unit.INSTANCE;
            case 112:
                function0 = ((IyM) ((Km1) obj).A00).A06;
                function0.invoke();
                return Unit.INSTANCE;
            case 113:
                function0 = ((IzB) ((Km1) obj).A00).A03.A04;
                function0.invoke();
                return Unit.INSTANCE;
            case 114:
                function0 = ((IzB) ((Km1) obj).A00).A03.A07;
                function0.invoke();
                return Unit.INSTANCE;
            case 115:
                function0 = ((IzC) ((Km1) obj).A00).A02.A07;
                function0.invoke();
                return Unit.INSTANCE;
            case 116:
                2np r4 = (2np) ((Km1) obj).A00;
                if (!Fv7.A1a(r4)) {
                    r4.A01();
                }
                return Unit.INSTANCE;
            case 117:
                K5M k5m = (K5M) ((Km1) obj).A00;
                19I.A06(k5m.A05).A05(new KaG(k5m, (String) obj2));
                return Unit.INSTANCE;
            case 118:
                ThreadSummary threadSummary6 = (ThreadSummary) obj2;
                JTC jtc = (JTC) A02(threadSummary6, (Km1) obj);
                return ((7VS) 19I.A0F(jtc.A0C)).A02(jtc.A00, jtc.A09, (ThreadKey) jtc.A08.getValue(), threadSummary6, (User) null, (1nH) null);
            case 119:
                Km1 km1 = (Km1) obj;
                ThreadSummary threadSummary7 = (ThreadSummary) obj2;
                csz.A0n(threadSummary7);
                ThreadKey threadKey8 = threadSummary7.A0c;
                if (threadKey8 != null) {
                    return ((Ju0) 19I.A0F(((JTC) km1.A00).A0A)).A01(threadKey8.A12());
                }
                return null;
            case 120:
                ThreadKey threadKey9 = (ThreadKey) obj2;
                JTC jtc2 = (JTC) ((Km1) obj).A00;
                Q6D q6d = (Q6D) 19I.A0F(jtc2.A0D);
                if (threadKey9 != null) {
                    return q6d.Apj(jtc2.A09, threadKey9);
                }
                throw 001.A0P();
            case 121:
                InterfaceC0730Koh interfaceC0730Koh2 = (InterfaceC0730Koh) obj2;
                csz.A0n(interfaceC0730Koh2);
                JTk jTk = (JTk) 1DJ.A06(((JV8) ((Km1) obj).A00).A04, 115104);
                List<KJz> listBTH = interfaceC0730Koh2.BTH();
                ArrayList arrayListA0z = 001.A0z();
                for (KJz kJz3 : listBTH) {
                    if (kJz3 instanceof KJz) {
                        ThreadSummary threadSummary8 = kJz3.A00;
                        if (threadSummary8.A03().A05 == 2iU.A02 && (pendingJoinRequestsCountMetadata = (PendingJoinRequestsCountMetadata) threadSummary8.A0B().A06(PendingJoinRequestsCountMetadata.A01)) != null && pendingJoinRequestsCountMetadata.A00 > 0 && jTk.A00(threadSummary8)) {
                            arrayListA0z.add(threadSummary8);
                        }
                    }
                }
                return new MutableLiveData(arrayListA0z);
            case 122:
                csz.A0q(obj2, 0);
                Iv9 iv9 = (Iv9) ((Km1) obj).A00;
                return new Object[]{obj2, iv9.A02, iv9.A01};
            case 123:
                ((Iwy) ((Km1) obj).A00).A01.Eok();
                return Unit.INSTANCE;
            case 124:
                ((IxP) ((Km1) obj).A00).A01.Ehh();
                return Unit.INSTANCE;
            case 125:
                function0 = ((Ivp) ((Km1) obj).A00).A02;
                function0.invoke();
                return Unit.INSTANCE;
            case 126:
                PausedReasonData pausedReasonData = (PausedReasonData) obj2;
                PauseReasonBottomSheetFragment pauseReasonBottomSheetFragment = (PauseReasonBottomSheetFragment) A02(pausedReasonData, (Km1) obj);
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                pauseReasonBottomSheetFragment.A00 = pausedReasonData;
                return Unit.INSTANCE;
            case 127:
                CancelChatCaptainInviteImplementation cancelChatCaptainInviteImplementation = (CancelChatCaptainInviteImplementation) ((Km1) obj).A00;
                FbUserSession fbUserSession2 = cancelChatCaptainInviteImplementation.A03;
                K3q k3qA0W = HqC.A0W(cancelChatCaptainInviteImplementation.A04);
                FbUserSession fbUserSession3 = cancelChatCaptainInviteImplementation.A03;
                JQu jQu2 = cancelChatCaptainInviteImplementation.A06;
                ThreadSummary threadSummary9 = jQu2.A02;
                String strA0j4 = null;
                if (threadSummary9 == null || (threadKey7 = threadSummary9.A0c) == null) {
                    strA0j3 = null;
                    if (threadSummary9 == null) {
                        lA0e3 = null;
                    }
                    String strValueOf = String.valueOf(lA0e3);
                    if (threadSummary9 != null && (threadKey6 = threadSummary9.A0e) != null) {
                        strA0j4 = 18m.A0j(threadKey6);
                    }
                    k3qA0W.A02(fbUserSession3, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j3, strValueOf, strA0j4, cancelChatCaptainInviteImplementation.A09.A18, (String) null, "cancel_chat_host_invite_popup", "cancel_chat_host_invite_popup_rendered", "profile_bottom_sheet", (String) null, JWo.A00(jQu2.A04)));
                    190.A03(82008);
                    Context context2 = cancelChatCaptainInviteImplementation.A00;
                    hvUA03 = 7lj.A03(context2, cancelChatCaptainInviteImplementation.A08);
                    User user2 = cancelChatCaptainInviteImplementation.A09;
                    HqD.A11(context2, hvUA03, user2.A0b.firstName, 2132020265);
                    String str14 = user2.A0b.firstName;
                    threadSummary5 = cancelChatCaptainInviteImplementation.A06.A02;
                    if (threadSummary5 != null) {
                        str13 = threadSummary5.A1n;
                    } else {
                        str13 = null;
                    }
                    hvUA03.A0C(Fv4.A0l(context2, str14, str13, 2132020263));
                    K88.A00(hvUA03, fbUserSession2, cancelChatCaptainInviteImplementation, 5, 2132020262);
                    i2 = 2132020264;
                    k7i = K7I.A00;
                    hvUA03.A0F(k7i, i2);
                    Fv4.A12(hvUA03);
                    return Unit.INSTANCE;
                }
                strA0j3 = 18m.A0j(threadKey7);
                lA0e3 = HqA.A0e(threadSummary9);
                String strValueOf2 = String.valueOf(lA0e3);
                if (threadSummary9 != null) {
                    strA0j4 = 18m.A0j(threadKey6);
                }
                k3qA0W.A02(fbUserSession3, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j3, strValueOf2, strA0j4, cancelChatCaptainInviteImplementation.A09.A18, (String) null, "cancel_chat_host_invite_popup", "cancel_chat_host_invite_popup_rendered", "profile_bottom_sheet", (String) null, JWo.A00(jQu2.A04)));
                190.A03(82008);
                Context context3 = cancelChatCaptainInviteImplementation.A00;
                hvUA03 = 7lj.A03(context3, cancelChatCaptainInviteImplementation.A08);
                User user3 = cancelChatCaptainInviteImplementation.A09;
                HqD.A11(context3, hvUA03, user3.A0b.firstName, 2132020265);
                String str15 = user3.A0b.firstName;
                threadSummary5 = cancelChatCaptainInviteImplementation.A06.A02;
                if (threadSummary5 != null) {
                    str13 = threadSummary5.A1n;
                } else {
                    str13 = null;
                }
                hvUA03.A0C(Fv4.A0l(context3, str15, str13, 2132020263));
                K88.A00(hvUA03, fbUserSession2, cancelChatCaptainInviteImplementation, 5, 2132020262);
                i2 = 2132020264;
                k7i = K7I.A00;
                hvUA03.A0F(k7i, i2);
                Fv4.A12(hvUA03);
                return Unit.INSTANCE;
            case 128:
                InviteChatCaptainImplementation inviteChatCaptainImplementation = (InviteChatCaptainImplementation) ((Km1) obj).A00;
                FbUserSession fbUserSession4 = inviteChatCaptainImplementation.A03;
                K3q k3qA0W2 = HqC.A0W(inviteChatCaptainImplementation.A04);
                FbUserSession fbUserSession5 = inviteChatCaptainImplementation.A03;
                JQu jQu3 = inviteChatCaptainImplementation.A06;
                ThreadSummary threadSummary10 = jQu3.A02;
                String strA0j5 = null;
                if (threadSummary10 == null || (threadKey5 = threadSummary10.A0c) == null) {
                    strA0j2 = null;
                    if (threadSummary10 == null) {
                        lA0e2 = null;
                    }
                    String strValueOf3 = String.valueOf(lA0e2);
                    if (threadSummary10 != null && (threadKey4 = threadSummary10.A0e) != null) {
                        strA0j5 = 18m.A0j(threadKey4);
                    }
                    k3qA0W2.A02(fbUserSession5, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j2, strValueOf3, strA0j5, inviteChatCaptainImplementation.A09.A18, (String) null, "invite_chat_host_popup", "invite_chat_host_popup_rendered", "profile_bottom_sheet", (String) null, JWo.A00(jQu3.A04)));
                    190.A03(82008);
                    Context context4 = inviteChatCaptainImplementation.A00;
                    hvUA03 = 7lj.A03(context4, inviteChatCaptainImplementation.A08);
                    User user4 = inviteChatCaptainImplementation.A09;
                    HqD.A11(context4, hvUA03, user4.A0b.firstName, 2132026770);
                    String str16 = user4.A0b.firstName;
                    threadSummary4 = inviteChatCaptainImplementation.A06.A02;
                    if (threadSummary4 != null) {
                        str12 = threadSummary4.A1n;
                    } else {
                        str12 = null;
                    }
                    hvUA03.A0C(Fv4.A0l(context4, str16, str12, 2132026768));
                    K88.A00(hvUA03, fbUserSession4, inviteChatCaptainImplementation, 6, 2132026769);
                    i2 = 2132026767;
                    k7i = K7J.A00;
                    hvUA03.A0F(k7i, i2);
                    Fv4.A12(hvUA03);
                    return Unit.INSTANCE;
                }
                strA0j2 = 18m.A0j(threadKey5);
                lA0e2 = HqA.A0e(threadSummary10);
                String strValueOf4 = String.valueOf(lA0e2);
                if (threadSummary10 != null) {
                    strA0j5 = 18m.A0j(threadKey4);
                }
                k3qA0W2.A02(fbUserSession5, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j2, strValueOf4, strA0j5, inviteChatCaptainImplementation.A09.A18, (String) null, "invite_chat_host_popup", "invite_chat_host_popup_rendered", "profile_bottom_sheet", (String) null, JWo.A00(jQu3.A04)));
                190.A03(82008);
                Context context5 = inviteChatCaptainImplementation.A00;
                hvUA03 = 7lj.A03(context5, inviteChatCaptainImplementation.A08);
                User user5 = inviteChatCaptainImplementation.A09;
                HqD.A11(context5, hvUA03, user5.A0b.firstName, 2132026770);
                String str17 = user5.A0b.firstName;
                threadSummary4 = inviteChatCaptainImplementation.A06.A02;
                if (threadSummary4 != null) {
                    str12 = threadSummary4.A1n;
                } else {
                    str12 = null;
                }
                hvUA03.A0C(Fv4.A0l(context5, str17, str12, 2132026768));
                K88.A00(hvUA03, fbUserSession4, inviteChatCaptainImplementation, 6, 2132026769);
                i2 = 2132026767;
                k7i = K7J.A00;
                hvUA03.A0F(k7i, i2);
                Fv4.A12(hvUA03);
                return Unit.INSTANCE;
            case 129:
                RemoveChatCaptainImplementation removeChatCaptainImplementation = (RemoveChatCaptainImplementation) ((Km1) obj).A00;
                FbUserSession fbUserSession6 = removeChatCaptainImplementation.A03;
                K3q k3qA0W3 = HqC.A0W(removeChatCaptainImplementation.A04);
                FbUserSession fbUserSession7 = removeChatCaptainImplementation.A03;
                JQu jQu4 = removeChatCaptainImplementation.A06;
                ThreadSummary threadSummary11 = jQu4.A02;
                String strA0j6 = null;
                if (threadSummary11 == null || (threadKey3 = threadSummary11.A0c) == null) {
                    strA0j = null;
                    if (threadSummary11 == null) {
                        lA0e = null;
                    }
                    String strValueOf5 = String.valueOf(lA0e);
                    if (threadSummary11 != null && (threadKey2 = threadSummary11.A0e) != null) {
                        strA0j6 = 18m.A0j(threadKey2);
                    }
                    k3qA0W3.A02(fbUserSession7, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j, strValueOf5, strA0j6, removeChatCaptainImplementation.A09.A18, (String) null, "remove_chat_host_popup", "remove_chat_host_popup_rendered", "profile_bottom_sheet", (String) null, JWo.A00(jQu4.A04)));
                    190.A03(82008);
                    Context context6 = removeChatCaptainImplementation.A00;
                    hvUA03 = 7lj.A03(context6, removeChatCaptainImplementation.A08);
                    User user6 = removeChatCaptainImplementation.A09;
                    HqD.A11(context6, hvUA03, user6.A0b.firstName, 2132036284);
                    String str18 = user6.A0b.firstName;
                    threadSummary3 = removeChatCaptainImplementation.A06.A02;
                    if (threadSummary3 != null) {
                        str11 = threadSummary3.A1n;
                    } else {
                        str11 = null;
                    }
                    hvUA03.A0C(Fv4.A0l(context6, str18, str11, 2132036282));
                    K88.A00(hvUA03, fbUserSession6, removeChatCaptainImplementation, 7, 2132036283);
                    i2 = 2132036281;
                    k7i = K7K.A00;
                    hvUA03.A0F(k7i, i2);
                    Fv4.A12(hvUA03);
                    return Unit.INSTANCE;
                }
                strA0j = 18m.A0j(threadKey3);
                lA0e = HqA.A0e(threadSummary11);
                String strValueOf6 = String.valueOf(lA0e);
                if (threadSummary11 != null) {
                    strA0j6 = 18m.A0j(threadKey2);
                }
                k3qA0W3.A02(fbUserSession7, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j, strValueOf6, strA0j6, removeChatCaptainImplementation.A09.A18, (String) null, "remove_chat_host_popup", "remove_chat_host_popup_rendered", "profile_bottom_sheet", (String) null, JWo.A00(jQu4.A04)));
                190.A03(82008);
                Context context7 = removeChatCaptainImplementation.A00;
                hvUA03 = 7lj.A03(context7, removeChatCaptainImplementation.A08);
                User user7 = removeChatCaptainImplementation.A09;
                HqD.A11(context7, hvUA03, user7.A0b.firstName, 2132036284);
                String str19 = user7.A0b.firstName;
                threadSummary3 = removeChatCaptainImplementation.A06.A02;
                if (threadSummary3 != null) {
                    str11 = threadSummary3.A1n;
                } else {
                    str11 = null;
                }
                hvUA03.A0C(Fv4.A0l(context7, str19, str11, 2132036282));
                K88.A00(hvUA03, fbUserSession6, removeChatCaptainImplementation, 7, 2132036283);
                i2 = 2132036281;
                k7i = K7K.A00;
                hvUA03.A0F(k7i, i2);
                Fv4.A12(hvUA03);
                return Unit.INSTANCE;
            case 130:
                ((CommunityCreationDescriptionInputImplementation) ((Km1) obj).A00).A04.A05(((Uic) obj2).A00());
                return Unit.INSTANCE;
            case 131:
                communityCreationEducationTipsBottomSheetFragment = new CommunityCreationEducationTipsBottomSheetFragment();
                Bundle bundleA06 = 001.A06();
                bundleA06.putBoolean("agr_is_gcu", true);
                communityCreationEducationTipsBottomSheetFragment.setArguments(bundleA06);
                r1 = ((CommunityCreationGroupChatUpgradesFooterAccessoryImplementation) ((Km1) obj).A00).A01;
                if (08o.A01(r1)) {
                    communityCreationEducationTipsBottomSheetFragment.A1L(r1, "CommunityCreationEducationTipsBottomSheetFragment");
                }
                return Unit.INSTANCE;
            case 132:
                Uic uic = (Uic) obj2;
                ((CommunityCreationNameInputImplementation) A02(uic, (Km1) obj)).A04.A06(uic.A00());
                return Unit.INSTANCE;
            case 133:
                boolean zA1V = 001.A1V(obj2);
                CommunityCreationRequestToJoinToggleImplementation communityCreationRequestToJoinToggleImplementation = (CommunityCreationRequestToJoinToggleImplementation) ((Km1) obj).A00;
                K5L k5l = communityCreationRequestToJoinToggleImplementation.A05;
                boolean z = !zA1V;
                CommunityCreationState communityCreationStateA01 = K5L.A01(k5l);
                if (communityCreationStateA01 != null) {
                    K5L.A02(CommunityCreationState.A02(communityCreationStateA01, (CommunityCreationStatus) null, (Long) null, 61439, z), k5l);
                }
                K3y k3yA0a = HqC.A0a(communityCreationRequestToJoinToggleImplementation.A03);
                FbUserSession fbUserSession8 = communityCreationRequestToJoinToggleImplementation.A01;
                csz.A0n(fbUserSession8);
                HqC.A0W(k3yA0a.A00).A03(fbUserSession8, new CommunityMessagingLoggerModel(JHL.A0B, (2zL) null, (String) null, (String) null, (String) null, (String) null, "require_approval_to_join_toggle", "community_creation_sheet_guided", z ? "enable_require_approval_to_join" : "disable_require_approval_to_join", (String) null, (String) null, (java.util.Map) null));
                return Unit.INSTANCE;
            case 134:
                csz.A0q(obj2, 0);
                CommunityCreationVisibilityImplementation communityCreationVisibilityImplementation = (CommunityCreationVisibilityImplementation) ((Km1) obj).A00;
                HqC.A0W(communityCreationVisibilityImplementation.A02).A03(communityCreationVisibilityImplementation.A01, new CommunityMessagingLoggerModel(JHL.A0B, (2zL) null, (String) null, (String) null, (String) null, (String) null, "who_can_see_this_community_button", "community_creation_sheet_guided", "render_who_can_see_this_community", (String) null, (String) null, (java.util.Map) null));
                communityCreationEducationTipsBottomSheetFragment = new CommunityCreationEducationTipsBottomSheetFragment();
                Bundle bundleA07 = 001.A06();
                bundleA07.putBoolean("agr_is_gcu", false);
                communityCreationEducationTipsBottomSheetFragment.setArguments(bundleA07);
                r1 = communityCreationVisibilityImplementation.A00;
                if (08o.A01(r1)) {
                    communityCreationEducationTipsBottomSheetFragment.A1L(r1, "CommunityCreationEducationTipsBottomSheetFragment");
                }
                return Unit.INSTANCE;
            case 135:
                ShareToLineHscrollButtonImplementation shareToLineHscrollButtonImplementation = (ShareToLineHscrollButtonImplementation) ((Km1) obj).A00;
                fbUserSession = shareToLineHscrollButtonImplementation.A01;
                threadSummary2 = shareToLineHscrollButtonImplementation.A02;
                if (threadSummary2 == null) {
                    throw 001.A0P();
                }
                str9 = shareToLineHscrollButtonImplementation.A05;
                str10 = "share_to_line_rendered";
                r0 = shareToLineHscrollButtonImplementation.A00;
                K5S.A01(r0, fbUserSession, threadSummary2, str9, str10);
                return Unit.INSTANCE;
            case 136:
                ShareToTelegramHscrollButtonImplementation shareToTelegramHscrollButtonImplementation = (ShareToTelegramHscrollButtonImplementation) ((Km1) obj).A00;
                fbUserSession = shareToTelegramHscrollButtonImplementation.A01;
                threadSummary2 = shareToTelegramHscrollButtonImplementation.A02;
                if (threadSummary2 == null) {
                    throw 001.A0P();
                }
                str9 = shareToTelegramHscrollButtonImplementation.A05;
                str10 = "share_to_telegram_rendered";
                r0 = shareToTelegramHscrollButtonImplementation.A00;
                K5S.A01(r0, fbUserSession, threadSummary2, str9, str10);
                return Unit.INSTANCE;
            case 137:
                csz.A0n(obj2);
                K3q k3qA0k = Fv7.A0k();
                ItL itL = (ItL) ((Km1) obj).A00;
                FbUserSession fbUserSession9 = itL.A00;
                J1J j1j = itL.A01;
                k3qA0k.A02(fbUserSession9, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(j1j.A00), String.valueOf(j1j.A01), (String) null, (String) null, "highlighted_insights", "channel_list", "chat_suggestion_badge_rendered", (String) null, (String) null, (java.util.Map) null));
                return Unit.INSTANCE;
            case 138:
                AddModeratorMenuItemImplementation addModeratorMenuItemImplementation = (AddModeratorMenuItemImplementation) ((Km1) obj).A00;
                K1E k1eA0D = HqF.A0D();
                JQu jQu5 = addModeratorMenuItemImplementation.A07;
                addModeratorMenuItemImplementation.A00 = k1eA0D.A01(jQu5);
                addModeratorMenuItemImplementation.A01 = k1eA0D.A02(jQu5);
                if (jQu5.A03 == 1CW.A0F) {
                    ThreadKey threadKeyA00 = K1E.A00(jQu5);
                    if (threadKeyA00 == null) {
                        throw 001.A0P();
                    }
                    addModeratorMenuItemImplementation.A0B = 4HW.A0q(threadKeyA00);
                }
                K3q k3qA0W4 = HqC.A0W(addModeratorMenuItemImplementation.A05);
                FbUserSession fbUserSession10 = addModeratorMenuItemImplementation.A04;
                String strValueOf7 = String.valueOf(addModeratorMenuItemImplementation.A00);
                String strValueOf8 = String.valueOf(addModeratorMenuItemImplementation.A01);
                String str20 = null;
                String strA0s = HqD.A0s(addModeratorMenuItemImplementation.A0B);
                String str21 = addModeratorMenuItemImplementation.A0A.A18;
                ParcelableSecondaryData parcelableSecondaryData = addModeratorMenuItemImplementation.A07.A04;
                if (parcelableSecondaryData != null && (adminActionsLoggingExtrasA0V14 = HqC.A0V(parcelableSecondaryData)) != null) {
                    str20 = adminActionsLoggingExtrasA0V14.A01;
                }
                k3qA0W4.A03(fbUserSession10, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strValueOf7, strValueOf8, strA0s, str21, "add_as_moderator_button", "profile_popup", "add_member_as_moderator_initiated", str20, (String) null, (java.util.Map) null));
                Jqj jqjA00 = Jqj.A00(addModeratorMenuItemImplementation.A03);
                InterfaceC0809Kpz.A00(addModeratorMenuItemImplementation.A08, "promote_to_moderator_user_dialog");
                hvUA03 = 7lj.A03(addModeratorMenuItemImplementation.A02, addModeratorMenuItemImplementation.A09);
                hvUA03.A0O(HqF.A0P(addModeratorMenuItemImplementation.A02.getResources(), addModeratorMenuItemImplementation.A0A, 2132018179));
                hvUA03.A0C(HqF.A0P(addModeratorMenuItemImplementation.A02.getResources(), addModeratorMenuItemImplementation.A0A, 2132018178));
                K88.A00(hvUA03, jqjA00, addModeratorMenuItemImplementation, 8, 2132018177);
                i2 = 2132018176;
                k7i = K7N.A00;
                hvUA03.A0F(k7i, i2);
                Fv4.A12(hvUA03);
                return Unit.INSTANCE;
            case 139:
                BanMemberFromChatImplementation banMemberFromChatImplementation = (BanMemberFromChatImplementation) ((Km1) obj).A00;
                banMemberFromChatImplementation.A04.EZf("ban_member_from_chat");
                0YG r5 = banMemberFromChatImplementation.A00;
                User user8 = banMemberFromChatImplementation.A06;
                ThreadSummary threadSummary12 = banMemberFromChatImplementation.A03.A02;
                if (threadSummary12 == null) {
                    throw 001.A0P();
                }
                ThreadKey threadKeyA0S = 18k.A0S(threadSummary12);
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                18n.A19(r5, user8);
                BanMemberFromChatBottomSheet banMemberFromChatBottomSheet = new BanMemberFromChatBottomSheet();
                Fv3.A1H(banMemberFromChatBottomSheet, 4HW.A1b("threadKey", threadKeyA0S, 02y.A00("user", user8)));
                banMemberFromChatBottomSheet.A1L(r5, "BanMemberFromChatBottomSheet");
                return Unit.INSTANCE;
            case 140:
                ((InterfaceC0809Kpz) ((Km1) obj).A00).EQX(new C0224KVz(0));
                return Unit.INSTANCE;
            case 141:
                BlockMemberFromGroupMenuItemImplementation blockMemberFromGroupMenuItemImplementation = (BlockMemberFromGroupMenuItemImplementation) ((Km1) obj).A00;
                FbUserSession fbUserSession11 = blockMemberFromGroupMenuItemImplementation.A03;
                K3q k3qA0k2 = Fv7.A0k();
                ParcelableSecondaryData parcelableSecondaryData2 = blockMemberFromGroupMenuItemImplementation.A05.A04;
                if (parcelableSecondaryData2 != null) {
                    adminActionsLoggingExtrasA0V12 = HqC.A0V(parcelableSecondaryData2);
                    if (adminActionsLoggingExtrasA0V12 == null || (str = adminActionsLoggingExtrasA0V12.A02) == null) {
                    }
                    if (adminActionsLoggingExtrasA0V12 != null || (str7 = adminActionsLoggingExtrasA0V12.A01) == null) {
                        str7 = "remove_from_group_button";
                    }
                    if (adminActionsLoggingExtrasA0V12 != null || (str8 = adminActionsLoggingExtrasA0V12.A00) == null) {
                        if (parcelableSecondaryData2 != null || (adminActionsLoggingExtrasA0V13 = HqC.A0V(parcelableSecondaryData2)) == null) {
                            str8 = null;
                        } else {
                            str8 = adminActionsLoggingExtrasA0V13.A01;
                        }
                    }
                    if (adminActionsLoggingExtrasA0V12 != null || (mapA0N4 = adminActionsLoggingExtrasA0V12.A03) == null) {
                        mapA0N4 = 4NS.A0N();
                    }
                    InterfaceC0811Kq1 interfaceC0811Kq1 = blockMemberFromGroupMenuItemImplementation.A0A;
                    5v9[] r6 = BlockMemberFromGroupMenuItemImplementation.A0B;
                    String strA02 = InterfaceC0811Kq1.A01(interfaceC0811Kq1, r6, 0);
                    String strValueOf9 = String.valueOf(blockMemberFromGroupMenuItemImplementation.A00);
                    Long l = blockMemberFromGroupMenuItemImplementation.A09;
                    k3qA0k2.A03(fbUserSession11, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA02, strValueOf9, l != null ? 18l.A0p(l) : null, blockMemberFromGroupMenuItemImplementation.A08.A18, str7, str, "group_admin_block_participant_initiated", str8, (String) null, mapA0N4));
                    blockMemberFromGroupMenuItemImplementation.A06.EZf("block_from_group_user_dialog");
                    BlockMemberOptionsBottomSheetFragment.A03(blockMemberFromGroupMenuItemImplementation.A02, blockMemberFromGroupMenuItemImplementation.A08, blockMemberFromGroupMenuItemImplementation.A05.A04, InterfaceC0811Kq1.A00(blockMemberFromGroupMenuItemImplementation.A0A, r6, 0), blockMemberFromGroupMenuItemImplementation.A00, 18n.A05(blockMemberFromGroupMenuItemImplementation.A09));
                    return Unit.INSTANCE;
                }
                adminActionsLoggingExtrasA0V12 = null;
                String str22 = "profile_popup";
                if (adminActionsLoggingExtrasA0V12 != null) {
                    str7 = "remove_from_group_button";
                } else {
                    str7 = "remove_from_group_button";
                }
                if (adminActionsLoggingExtrasA0V12 != null) {
                    if (parcelableSecondaryData2 != null) {
                        str8 = null;
                    } else {
                        str8 = null;
                    }
                } else if (parcelableSecondaryData2 != null) {
                    str8 = null;
                } else {
                    str8 = null;
                }
                if (adminActionsLoggingExtrasA0V12 != null) {
                    mapA0N4 = 4NS.A0N();
                } else {
                    mapA0N4 = 4NS.A0N();
                }
                InterfaceC0811Kq1 interfaceC0811Kq2 = blockMemberFromGroupMenuItemImplementation.A0A;
                5v9[] r7 = BlockMemberFromGroupMenuItemImplementation.A0B;
                String strA03 = InterfaceC0811Kq1.A01(interfaceC0811Kq2, r7, 0);
                String strValueOf10 = String.valueOf(blockMemberFromGroupMenuItemImplementation.A00);
                Long l2 = blockMemberFromGroupMenuItemImplementation.A09;
                k3qA0k2.A03(fbUserSession11, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA03, strValueOf10, l2 != null ? 18l.A0p(l2) : null, blockMemberFromGroupMenuItemImplementation.A08.A18, str7, str22, "group_admin_block_participant_initiated", str8, (String) null, mapA0N4));
                blockMemberFromGroupMenuItemImplementation.A06.EZf("block_from_group_user_dialog");
                BlockMemberOptionsBottomSheetFragment.A03(blockMemberFromGroupMenuItemImplementation.A02, blockMemberFromGroupMenuItemImplementation.A08, blockMemberFromGroupMenuItemImplementation.A05.A04, InterfaceC0811Kq1.A00(blockMemberFromGroupMenuItemImplementation.A0A, r7, 0), blockMemberFromGroupMenuItemImplementation.A00, 18n.A05(blockMemberFromGroupMenuItemImplementation.A09));
                return Unit.INSTANCE;
            case 142:
                CancelAdminInviteMenuItemImplementation cancelAdminInviteMenuItemImplementation = (CancelAdminInviteMenuItemImplementation) ((Km1) obj).A00;
                K1E k1eA0D2 = HqF.A0D();
                JQu jQu6 = cancelAdminInviteMenuItemImplementation.A05;
                long jA01 = k1eA0D2.A01(jQu6);
                InterfaceC0811Kq1 interfaceC0811Kq3 = cancelAdminInviteMenuItemImplementation.A0A;
                5v9[] r8 = CancelAdminInviteMenuItemImplementation.A0C;
                InterfaceC0811Kq1.A02(interfaceC0811Kq3, r8, 1, jA01);
                InterfaceC0811Kq1.A02(cancelAdminInviteMenuItemImplementation.A0B, r8, 2, k1eA0D2.A02(jQu6));
                if (jQu6.A03 == 1CW.A0F) {
                    ThreadKey threadKeyA01 = K1E.A00(jQu6);
                    if (threadKeyA01 == null) {
                        throw 001.A0P();
                    }
                    cancelAdminInviteMenuItemImplementation.A09 = 4HW.A0q(threadKeyA01);
                }
                K3q k3qA0W5 = HqC.A0W(cancelAdminInviteMenuItemImplementation.A03);
                FbUserSession fbUserSession12 = cancelAdminInviteMenuItemImplementation.A02;
                String strA04 = InterfaceC0811Kq1.A01(cancelAdminInviteMenuItemImplementation.A0A, r8, 1);
                String strA05 = InterfaceC0811Kq1.A01(cancelAdminInviteMenuItemImplementation.A0B, r8, 2);
                String str23 = null;
                String strA0s2 = HqD.A0s(cancelAdminInviteMenuItemImplementation.A09);
                String str24 = cancelAdminInviteMenuItemImplementation.A08.A18;
                ParcelableSecondaryData parcelableSecondaryData3 = cancelAdminInviteMenuItemImplementation.A05.A04;
                if (parcelableSecondaryData3 != null && (adminActionsLoggingExtrasA0V11 = HqC.A0V(parcelableSecondaryData3)) != null) {
                    str23 = adminActionsLoggingExtrasA0V11.A01;
                }
                k3qA0W5.A03(fbUserSession12, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA04, strA05, strA0s2, str24, "cnacel_admin_invite_button", "profile_popup", "cancel_admin_invite_initiated", str23, (String) null, (java.util.Map) null));
                Jqj jqjA01 = Jqj.A00(cancelAdminInviteMenuItemImplementation.A01);
                InterfaceC0809Kpz.A00(cancelAdminInviteMenuItemImplementation.A06, "cancel_admin_invite_user_dialog");
                hvUA03 = 7lj.A03(cancelAdminInviteMenuItemImplementation.A00, cancelAdminInviteMenuItemImplementation.A07);
                hvUA03.A0O(HqF.A0P(cancelAdminInviteMenuItemImplementation.A00.getResources(), cancelAdminInviteMenuItemImplementation.A08, 2132020247));
                hvUA03.A0C(HqF.A0P(cancelAdminInviteMenuItemImplementation.A00.getResources(), cancelAdminInviteMenuItemImplementation.A08, 2132020246));
                K88.A00(hvUA03, jqjA01, cancelAdminInviteMenuItemImplementation, 9, 2132020244);
                i2 = 2132020243;
                k7i = K7O.A00;
                hvUA03.A0F(k7i, i2);
                Fv4.A12(hvUA03);
                return Unit.INSTANCE;
            case 143:
                CancelModeratorInviteMenuItemImplementation cancelModeratorInviteMenuItemImplementation = (CancelModeratorInviteMenuItemImplementation) ((Km1) obj).A00;
                K1E k1eA0D3 = HqF.A0D();
                JQu jQu7 = cancelModeratorInviteMenuItemImplementation.A05;
                long jA02 = k1eA0D3.A01(jQu7);
                InterfaceC0811Kq1 interfaceC0811Kq4 = cancelModeratorInviteMenuItemImplementation.A0A;
                5v9[] r9 = CancelModeratorInviteMenuItemImplementation.A0C;
                InterfaceC0811Kq1.A02(interfaceC0811Kq4, r9, 1, jA02);
                InterfaceC0811Kq1.A02(cancelModeratorInviteMenuItemImplementation.A0B, r9, 2, k1eA0D3.A02(jQu7));
                if (jQu7.A03 == 1CW.A0F) {
                    ThreadKey threadKeyA02 = K1E.A00(jQu7);
                    if (threadKeyA02 == null) {
                        throw 001.A0P();
                    }
                    cancelModeratorInviteMenuItemImplementation.A09 = 4HW.A0q(threadKeyA02);
                }
                K3q k3qA0W6 = HqC.A0W(cancelModeratorInviteMenuItemImplementation.A03);
                FbUserSession fbUserSession13 = cancelModeratorInviteMenuItemImplementation.A02;
                String strA06 = InterfaceC0811Kq1.A01(cancelModeratorInviteMenuItemImplementation.A0A, r9, 1);
                String strA07 = InterfaceC0811Kq1.A01(cancelModeratorInviteMenuItemImplementation.A0B, r9, 2);
                String str25 = null;
                String strA0s3 = HqD.A0s(cancelModeratorInviteMenuItemImplementation.A09);
                String str26 = cancelModeratorInviteMenuItemImplementation.A08.A18;
                ParcelableSecondaryData parcelableSecondaryData4 = cancelModeratorInviteMenuItemImplementation.A05.A04;
                if (parcelableSecondaryData4 != null && (adminActionsLoggingExtrasA0V10 = HqC.A0V(parcelableSecondaryData4)) != null) {
                    str25 = adminActionsLoggingExtrasA0V10.A01;
                }
                k3qA0W6.A03(fbUserSession13, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA06, strA07, strA0s3, str26, "cancel_moderator_invite_button", "profile_popup", "cancel_moderator_invite_initiated", str25, (String) null, (java.util.Map) null));
                Jqj jqjA02 = Jqj.A00(cancelModeratorInviteMenuItemImplementation.A01);
                InterfaceC0809Kpz.A00(cancelModeratorInviteMenuItemImplementation.A06, "cancel_moderator_invite_user_dialog");
                hvUA03 = 7lj.A03(cancelModeratorInviteMenuItemImplementation.A00, cancelModeratorInviteMenuItemImplementation.A07);
                hvUA03.A0O(HqF.A0P(cancelModeratorInviteMenuItemImplementation.A00.getResources(), cancelModeratorInviteMenuItemImplementation.A08, 2132020284));
                hvUA03.A0C(HqF.A0P(cancelModeratorInviteMenuItemImplementation.A00.getResources(), cancelModeratorInviteMenuItemImplementation.A08, 2132020283));
                K88.A00(hvUA03, jqjA02, cancelModeratorInviteMenuItemImplementation, 10, 2132020281);
                i2 = 2132020280;
                k7i = K7P.A00;
                hvUA03.A0F(k7i, i2);
                Fv4.A12(hvUA03);
                return Unit.INSTANCE;
            case 144:
                MuteMemberFromGroupMenuItemImplementation muteMemberFromGroupMenuItemImplementation = (MuteMemberFromGroupMenuItemImplementation) ((Km1) obj).A00;
                FbUserSession fbUserSession14 = muteMemberFromGroupMenuItemImplementation.A03;
                K3q k3qA0k3 = Fv7.A0k();
                ParcelableSecondaryData parcelableSecondaryData5 = muteMemberFromGroupMenuItemImplementation.A05.A04;
                if (parcelableSecondaryData5 != null) {
                    adminActionsLoggingExtrasA0V8 = HqC.A0V(parcelableSecondaryData5);
                    if (adminActionsLoggingExtrasA0V8 == null || (str = adminActionsLoggingExtrasA0V8.A02) == null) {
                    }
                    if (adminActionsLoggingExtrasA0V8 != null || (str5 = adminActionsLoggingExtrasA0V8.A01) == null) {
                        str5 = "remove_from_group_button";
                    }
                    if (adminActionsLoggingExtrasA0V8 != null || (str6 = adminActionsLoggingExtrasA0V8.A00) == null) {
                        if (parcelableSecondaryData5 != null || (adminActionsLoggingExtrasA0V9 = HqC.A0V(parcelableSecondaryData5)) == null) {
                            str6 = null;
                        } else {
                            str6 = adminActionsLoggingExtrasA0V9.A01;
                        }
                    }
                    if (adminActionsLoggingExtrasA0V8 != null || (mapA0N3 = adminActionsLoggingExtrasA0V8.A03) == null) {
                        mapA0N3 = 4NS.A0N();
                    }
                    InterfaceC0811Kq1 interfaceC0811Kq5 = muteMemberFromGroupMenuItemImplementation.A0A;
                    5v9[] r11 = MuteMemberFromGroupMenuItemImplementation.A0B;
                    String strA08 = InterfaceC0811Kq1.A01(interfaceC0811Kq5, r11, 0);
                    Long l3 = muteMemberFromGroupMenuItemImplementation.A09;
                    k3qA0k3.A03(fbUserSession14, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA08, String.valueOf(muteMemberFromGroupMenuItemImplementation.A00), l3 != null ? 18l.A0p(l3) : null, muteMemberFromGroupMenuItemImplementation.A08.A18, str5, str, "suspend_member_in_group_initiated", str6, (String) null, mapA0N3));
                    muteMemberFromGroupMenuItemImplementation.A06.EZf("mute_from_group_user_dialog");
                    MuteMemberOptionsFragment.A05(muteMemberFromGroupMenuItemImplementation.A02, muteMemberFromGroupMenuItemImplementation.A08, muteMemberFromGroupMenuItemImplementation.A05.A04, Long.valueOf(18n.A05(muteMemberFromGroupMenuItemImplementation.A09)), InterfaceC0811Kq1.A00(muteMemberFromGroupMenuItemImplementation.A0A, r11, 0), muteMemberFromGroupMenuItemImplementation.A00);
                    return Unit.INSTANCE;
                }
                adminActionsLoggingExtrasA0V8 = null;
                String str27 = "profile_popup";
                if (adminActionsLoggingExtrasA0V8 != null) {
                    str5 = "remove_from_group_button";
                } else {
                    str5 = "remove_from_group_button";
                }
                if (adminActionsLoggingExtrasA0V8 != null) {
                    if (parcelableSecondaryData5 != null) {
                        str6 = null;
                    } else {
                        str6 = null;
                    }
                } else if (parcelableSecondaryData5 != null) {
                    str6 = null;
                } else {
                    str6 = null;
                }
                if (adminActionsLoggingExtrasA0V8 != null) {
                    mapA0N3 = 4NS.A0N();
                } else {
                    mapA0N3 = 4NS.A0N();
                }
                InterfaceC0811Kq1 interfaceC0811Kq6 = muteMemberFromGroupMenuItemImplementation.A0A;
                5v9[] r12 = MuteMemberFromGroupMenuItemImplementation.A0B;
                String strA09 = InterfaceC0811Kq1.A01(interfaceC0811Kq6, r12, 0);
                Long l4 = muteMemberFromGroupMenuItemImplementation.A09;
                k3qA0k3.A03(fbUserSession14, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA09, String.valueOf(muteMemberFromGroupMenuItemImplementation.A00), l4 != null ? 18l.A0p(l4) : null, muteMemberFromGroupMenuItemImplementation.A08.A18, str5, str27, "suspend_member_in_group_initiated", str6, (String) null, mapA0N3));
                muteMemberFromGroupMenuItemImplementation.A06.EZf("mute_from_group_user_dialog");
                MuteMemberOptionsFragment.A05(muteMemberFromGroupMenuItemImplementation.A02, muteMemberFromGroupMenuItemImplementation.A08, muteMemberFromGroupMenuItemImplementation.A05.A04, Long.valueOf(18n.A05(muteMemberFromGroupMenuItemImplementation.A09)), InterfaceC0811Kq1.A00(muteMemberFromGroupMenuItemImplementation.A0A, r12, 0), muteMemberFromGroupMenuItemImplementation.A00);
                return Unit.INSTANCE;
            case 145:
                PromoteMemberToAdminMenuItemImplementation promoteMemberToAdminMenuItemImplementation = (PromoteMemberToAdminMenuItemImplementation) ((Km1) obj).A00;
                K1E k1eA0D4 = HqF.A0D();
                JQu jQu8 = promoteMemberToAdminMenuItemImplementation.A05;
                long jA03 = k1eA0D4.A01(jQu8);
                InterfaceC0811Kq1 interfaceC0811Kq7 = promoteMemberToAdminMenuItemImplementation.A0A;
                5v9[] r13 = PromoteMemberToAdminMenuItemImplementation.A0C;
                InterfaceC0811Kq1.A02(interfaceC0811Kq7, r13, 1, jA03);
                InterfaceC0811Kq1.A02(promoteMemberToAdminMenuItemImplementation.A0B, r13, 2, k1eA0D4.A02(jQu8));
                if (jQu8.A03 == 1CW.A0F) {
                    ThreadKey threadKeyA03 = K1E.A00(jQu8);
                    if (threadKeyA03 == null) {
                        throw 001.A0P();
                    }
                    promoteMemberToAdminMenuItemImplementation.A09 = 4HW.A0q(threadKeyA03);
                }
                K3q k3qA0W7 = HqC.A0W(promoteMemberToAdminMenuItemImplementation.A03);
                FbUserSession fbUserSession15 = promoteMemberToAdminMenuItemImplementation.A02;
                String strA010 = InterfaceC0811Kq1.A01(promoteMemberToAdminMenuItemImplementation.A0A, r13, 1);
                String strA011 = InterfaceC0811Kq1.A01(promoteMemberToAdminMenuItemImplementation.A0B, r13, 2);
                String str28 = null;
                String strA0s4 = HqD.A0s(promoteMemberToAdminMenuItemImplementation.A09);
                String str29 = promoteMemberToAdminMenuItemImplementation.A08.A18;
                ParcelableSecondaryData parcelableSecondaryData6 = promoteMemberToAdminMenuItemImplementation.A05.A04;
                if (parcelableSecondaryData6 != null && (adminActionsLoggingExtrasA0V7 = HqC.A0V(parcelableSecondaryData6)) != null) {
                    str28 = adminActionsLoggingExtrasA0V7.A01;
                }
                k3qA0W7.A03(fbUserSession15, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA010, strA011, strA0s4, str29, "add_as_moderator_button", "profile_popup", "add_member_as_admin_initiated", str28, (String) null, (java.util.Map) null));
                Jqj jqjA03 = Jqj.A00(promoteMemberToAdminMenuItemImplementation.A01);
                InterfaceC0809Kpz.A00(promoteMemberToAdminMenuItemImplementation.A06, "promote_to_admin_user_dialog");
                hvUA03 = 7lj.A03(promoteMemberToAdminMenuItemImplementation.A00, promoteMemberToAdminMenuItemImplementation.A07);
                hvUA03.A0O(HqF.A0P(promoteMemberToAdminMenuItemImplementation.A00.getResources(), promoteMemberToAdminMenuItemImplementation.A08, 2132035589));
                hvUA03.A0C(HqF.A0P(promoteMemberToAdminMenuItemImplementation.A00.getResources(), promoteMemberToAdminMenuItemImplementation.A08, K5C.A00.A03(InterfaceC0811Kq1.A00(promoteMemberToAdminMenuItemImplementation.A0B, r13, 2)) ? 2132035588 : 2132035587));
                K88.A00(hvUA03, jqjA03, promoteMemberToAdminMenuItemImplementation, 11, 2132035591);
                i2 = 2132035585;
                k7i = K7Q.A00;
                hvUA03.A0F(k7i, i2);
                Fv4.A12(hvUA03);
                return Unit.INSTANCE;
            case 146:
                RemoveAdminMenuItemImplementation removeAdminMenuItemImplementation = (RemoveAdminMenuItemImplementation) ((Km1) obj).A00;
                K1E k1eA0D5 = HqF.A0D();
                JQu jQu9 = removeAdminMenuItemImplementation.A05;
                long jA04 = k1eA0D5.A01(jQu9);
                InterfaceC0811Kq1 interfaceC0811Kq8 = removeAdminMenuItemImplementation.A0A;
                5v9[] r14 = RemoveAdminMenuItemImplementation.A0C;
                InterfaceC0811Kq1.A02(interfaceC0811Kq8, r14, 1, jA04);
                InterfaceC0811Kq1.A02(removeAdminMenuItemImplementation.A0B, r14, 2, k1eA0D5.A02(jQu9));
                if (jQu9.A03 == 1CW.A0F) {
                    ThreadKey threadKeyA04 = K1E.A00(jQu9);
                    if (threadKeyA04 == null) {
                        throw 001.A0P();
                    }
                    removeAdminMenuItemImplementation.A09 = 4HW.A0q(threadKeyA04);
                }
                K3q k3qA0W8 = HqC.A0W(removeAdminMenuItemImplementation.A03);
                FbUserSession fbUserSession16 = removeAdminMenuItemImplementation.A02;
                String strA012 = InterfaceC0811Kq1.A01(removeAdminMenuItemImplementation.A0A, r14, 1);
                String strA013 = InterfaceC0811Kq1.A01(removeAdminMenuItemImplementation.A0B, r14, 2);
                String str30 = null;
                String strA0s5 = HqD.A0s(removeAdminMenuItemImplementation.A09);
                String str31 = removeAdminMenuItemImplementation.A08.A18;
                ParcelableSecondaryData parcelableSecondaryData7 = removeAdminMenuItemImplementation.A05.A04;
                if (parcelableSecondaryData7 != null && (adminActionsLoggingExtrasA0V6 = HqC.A0V(parcelableSecondaryData7)) != null) {
                    str30 = adminActionsLoggingExtrasA0V6.A01;
                }
                k3qA0W8.A03(fbUserSession16, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA012, strA013, strA0s5, str31, "remove_admin_button", "profile_popup", "remove_as_admin_initiated", str30, (String) null, (java.util.Map) null));
                Jqj jqjA04 = Jqj.A00(removeAdminMenuItemImplementation.A01);
                InterfaceC0809Kpz.A00(removeAdminMenuItemImplementation.A06, "remove_admin_user_dialog");
                hvUA03 = 7lj.A03(removeAdminMenuItemImplementation.A00, removeAdminMenuItemImplementation.A07);
                hvUA03.A0O(HqF.A0P(removeAdminMenuItemImplementation.A00.getResources(), removeAdminMenuItemImplementation.A08, 2132036269));
                hvUA03.A0C(HqF.A0P(removeAdminMenuItemImplementation.A00.getResources(), removeAdminMenuItemImplementation.A08, 2132036268));
                K88.A00(hvUA03, jqjA04, removeAdminMenuItemImplementation, 12, 2132036266);
                i2 = 2132036265;
                k7i = K7R.A00;
                hvUA03.A0F(k7i, i2);
                Fv4.A12(hvUA03);
                return Unit.INSTANCE;
            case 147:
                RemoveMemberFromChatMenuItemImplementation removeMemberFromChatMenuItemImplementation = (RemoveMemberFromChatMenuItemImplementation) ((Km1) obj).A00;
                FbUserSession fbUserSession17 = removeMemberFromChatMenuItemImplementation.A04;
                K1E k1eA0D6 = HqF.A0D();
                JQu jQu10 = removeMemberFromChatMenuItemImplementation.A06;
                removeMemberFromChatMenuItemImplementation.A00 = k1eA0D6.A01(jQu10);
                removeMemberFromChatMenuItemImplementation.A01 = k1eA0D6.A02(jQu10);
                if (jQu10.A03 == 1CW.A0F) {
                    ThreadKey threadKeyA05 = K1E.A00(jQu10);
                    if (threadKeyA05 == null) {
                        throw 001.A0P();
                    }
                    removeMemberFromChatMenuItemImplementation.A0A = 4HW.A0q(threadKeyA05);
                }
                K3q k3qA0k4 = Fv7.A0k();
                ParcelableSecondaryData parcelableSecondaryData8 = removeMemberFromChatMenuItemImplementation.A06.A04;
                if (parcelableSecondaryData8 != null) {
                    adminActionsLoggingExtrasA0V4 = HqC.A0V(parcelableSecondaryData8);
                    if (adminActionsLoggingExtrasA0V4 == null || (str = adminActionsLoggingExtrasA0V4.A02) == null) {
                    }
                    if (adminActionsLoggingExtrasA0V4 != null || (str3 = adminActionsLoggingExtrasA0V4.A01) == null) {
                        str3 = "remove_from_chat_button";
                    }
                    if (adminActionsLoggingExtrasA0V4 != null || (str4 = adminActionsLoggingExtrasA0V4.A00) == null) {
                        if (parcelableSecondaryData8 != null || (adminActionsLoggingExtrasA0V5 = HqC.A0V(parcelableSecondaryData8)) == null) {
                            str4 = null;
                        } else {
                            str4 = adminActionsLoggingExtrasA0V5.A01;
                        }
                    }
                    if (adminActionsLoggingExtrasA0V4 != null || (mapA0N2 = adminActionsLoggingExtrasA0V4.A03) == null) {
                        mapA0N2 = 4NS.A0N();
                    }
                    FbUserSession fbUserSession18 = removeMemberFromChatMenuItemImplementation.A04;
                    String strValueOf11 = String.valueOf(removeMemberFromChatMenuItemImplementation.A00);
                    String strValueOf12 = String.valueOf(removeMemberFromChatMenuItemImplementation.A01);
                    Long l5 = removeMemberFromChatMenuItemImplementation.A0A;
                    k3qA0k4.A03(fbUserSession18, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strValueOf11, strValueOf12, l5 != null ? 18l.A0p(l5) : null, removeMemberFromChatMenuItemImplementation.A09.A18, str3, str, "remove_member_from_group_initiated", str4, (String) null, mapA0N2));
                    UserFlowLogger userFlowLogger = (UserFlowLogger) 195.A02(163949);
                    jGenerateNewFlowId = userFlowLogger.generateNewFlowId(57147394);
                    7Bs.A1I(userFlowLogger, "profile_popup", jGenerateNewFlowId, false);
                    r10 = (7hU) 190.A03(114999);
                    r10.A00 = new KPD(removeMemberFromChatMenuItemImplementation);
                    jQu = removeMemberFromChatMenuItemImplementation.A06;
                    threadSummary = jQu.A02;
                    r2 = removeMemberFromChatMenuItemImplementation.A05;
                    if (threadSummary != null) {
                        r10.A01(r2.A0B, fbUserSession17, threadSummary, removeMemberFromChatMenuItemImplementation.A09, jGenerateNewFlowId);
                    } else {
                        context = r2.A0B;
                        user = removeMemberFromChatMenuItemImplementation.A09;
                        threadKey = jQu.A01;
                        if (threadKey != null) {
                            throw 001.A0P();
                        }
                        Fv6.A1X(fbUserSession17, context, user);
                        if (ThreadKey.A0n(threadKey)) {
                            7hU.A00(context, fbUserSession17, threadKey, r10, user, HqA.A0u(user), jGenerateNewFlowId);
                        } else {
                            7Bs.A0W(r10.A04).flowEndFail(jGenerateNewFlowId, 7Bq.A00(1472), (String) null);
                        }
                    }
                    return Unit.INSTANCE;
                }
                adminActionsLoggingExtrasA0V4 = null;
                String str32 = "profile_popup";
                if (adminActionsLoggingExtrasA0V4 != null) {
                    str3 = "remove_from_chat_button";
                } else {
                    str3 = "remove_from_chat_button";
                }
                if (adminActionsLoggingExtrasA0V4 != null) {
                    if (parcelableSecondaryData8 != null) {
                        str4 = null;
                    } else {
                        str4 = null;
                    }
                } else if (parcelableSecondaryData8 != null) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                if (adminActionsLoggingExtrasA0V4 != null) {
                    mapA0N2 = 4NS.A0N();
                } else {
                    mapA0N2 = 4NS.A0N();
                }
                FbUserSession fbUserSession19 = removeMemberFromChatMenuItemImplementation.A04;
                String strValueOf13 = String.valueOf(removeMemberFromChatMenuItemImplementation.A00);
                String strValueOf14 = String.valueOf(removeMemberFromChatMenuItemImplementation.A01);
                Long l6 = removeMemberFromChatMenuItemImplementation.A0A;
                k3qA0k4.A03(fbUserSession19, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strValueOf13, strValueOf14, l6 != null ? 18l.A0p(l6) : null, removeMemberFromChatMenuItemImplementation.A09.A18, str3, str32, "remove_member_from_group_initiated", str4, (String) null, mapA0N2));
                UserFlowLogger userFlowLogger2 = (UserFlowLogger) 195.A02(163949);
                jGenerateNewFlowId = userFlowLogger2.generateNewFlowId(57147394);
                7Bs.A1I(userFlowLogger2, "profile_popup", jGenerateNewFlowId, false);
                r10 = (7hU) 190.A03(114999);
                r10.A00 = new KPD(removeMemberFromChatMenuItemImplementation);
                jQu = removeMemberFromChatMenuItemImplementation.A06;
                threadSummary = jQu.A02;
                r2 = removeMemberFromChatMenuItemImplementation.A05;
                if (threadSummary != null) {
                    r10.A01(r2.A0B, fbUserSession17, threadSummary, removeMemberFromChatMenuItemImplementation.A09, jGenerateNewFlowId);
                } else {
                    context = r2.A0B;
                    user = removeMemberFromChatMenuItemImplementation.A09;
                    threadKey = jQu.A01;
                    if (threadKey != null) {
                        throw 001.A0P();
                    }
                    Fv6.A1X(fbUserSession17, context, user);
                    if (ThreadKey.A0n(threadKey)) {
                        7Bs.A0W(r10.A04).flowEndFail(jGenerateNewFlowId, 7Bq.A00(1472), (String) null);
                    } else {
                        7hU.A00(context, fbUserSession17, threadKey, r10, user, HqA.A0u(user), jGenerateNewFlowId);
                    }
                }
                return Unit.INSTANCE;
            case 148:
                RemoveMemberFromGroupMenuItemImplementation removeMemberFromGroupMenuItemImplementation = (RemoveMemberFromGroupMenuItemImplementation) ((Km1) obj).A00;
                K3q k3qA0k5 = Fv7.A0k();
                ParcelableSecondaryData parcelableSecondaryData9 = removeMemberFromGroupMenuItemImplementation.A05.A04;
                if (parcelableSecondaryData9 != null) {
                    adminActionsLoggingExtrasA0V2 = HqC.A0V(parcelableSecondaryData9);
                    if (adminActionsLoggingExtrasA0V2 == null || (str = adminActionsLoggingExtrasA0V2.A02) == null) {
                    }
                    if (adminActionsLoggingExtrasA0V2 != null || (str = adminActionsLoggingExtrasA0V2.A01) == null) {
                        str = "remove_from_group_button";
                    }
                    if (adminActionsLoggingExtrasA0V2 != null || (str2 = adminActionsLoggingExtrasA0V2.A00) == null) {
                        if (parcelableSecondaryData9 != null || (adminActionsLoggingExtrasA0V3 = HqC.A0V(parcelableSecondaryData9)) == null) {
                            str2 = null;
                        } else {
                            str2 = adminActionsLoggingExtrasA0V3.A01;
                        }
                    }
                    if (adminActionsLoggingExtrasA0V2 != null || (mapA0N = adminActionsLoggingExtrasA0V2.A03) == null) {
                        mapA0N = 4NS.A0N();
                    }
                    FbUserSession fbUserSession20 = removeMemberFromGroupMenuItemImplementation.A03;
                    InterfaceC0811Kq1 interfaceC0811Kq9 = removeMemberFromGroupMenuItemImplementation.A0A;
                    5v9[] r15 = RemoveMemberFromGroupMenuItemImplementation.A0B;
                    String strA014 = InterfaceC0811Kq1.A01(interfaceC0811Kq9, r15, 0);
                    String strValueOf15 = String.valueOf(removeMemberFromGroupMenuItemImplementation.A00);
                    Long l7 = removeMemberFromGroupMenuItemImplementation.A09;
                    k3qA0k5.A03(fbUserSession20, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA014, strValueOf15, l7 != null ? 18l.A0p(l7) : null, removeMemberFromGroupMenuItemImplementation.A08.A18, str, str, "remove_member_from_group_initiated", str2, (String) null, mapA0N));
                    removeMemberFromGroupMenuItemImplementation.A06.EZf("remove_from_group_user_dialog");
                    RemoveMemberOptionsBottomSheetFragment.A03(removeMemberFromGroupMenuItemImplementation.A02, removeMemberFromGroupMenuItemImplementation.A08, removeMemberFromGroupMenuItemImplementation.A05.A04, InterfaceC0811Kq1.A00(removeMemberFromGroupMenuItemImplementation.A0A, r15, 0), removeMemberFromGroupMenuItemImplementation.A00, 18n.A05(removeMemberFromGroupMenuItemImplementation.A09));
                    return Unit.INSTANCE;
                }
                adminActionsLoggingExtrasA0V2 = null;
                String str33 = "profile_popup";
                if (adminActionsLoggingExtrasA0V2 != null) {
                    str = "remove_from_group_button";
                } else {
                    str = "remove_from_group_button";
                }
                if (adminActionsLoggingExtrasA0V2 != null) {
                    if (parcelableSecondaryData9 != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                } else if (parcelableSecondaryData9 != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                if (adminActionsLoggingExtrasA0V2 != null) {
                    mapA0N = 4NS.A0N();
                } else {
                    mapA0N = 4NS.A0N();
                }
                FbUserSession fbUserSession21 = removeMemberFromGroupMenuItemImplementation.A03;
                InterfaceC0811Kq1 interfaceC0811Kq10 = removeMemberFromGroupMenuItemImplementation.A0A;
                5v9[] r16 = RemoveMemberFromGroupMenuItemImplementation.A0B;
                String strA015 = InterfaceC0811Kq1.A01(interfaceC0811Kq10, r16, 0);
                String strValueOf16 = String.valueOf(removeMemberFromGroupMenuItemImplementation.A00);
                Long l8 = removeMemberFromGroupMenuItemImplementation.A09;
                k3qA0k5.A03(fbUserSession21, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA015, strValueOf16, l8 != null ? 18l.A0p(l8) : null, removeMemberFromGroupMenuItemImplementation.A08.A18, str, str33, "remove_member_from_group_initiated", str2, (String) null, mapA0N));
                removeMemberFromGroupMenuItemImplementation.A06.EZf("remove_from_group_user_dialog");
                RemoveMemberOptionsBottomSheetFragment.A03(removeMemberFromGroupMenuItemImplementation.A02, removeMemberFromGroupMenuItemImplementation.A08, removeMemberFromGroupMenuItemImplementation.A05.A04, InterfaceC0811Kq1.A00(removeMemberFromGroupMenuItemImplementation.A0A, r16, 0), removeMemberFromGroupMenuItemImplementation.A00, 18n.A05(removeMemberFromGroupMenuItemImplementation.A09));
                return Unit.INSTANCE;
            case 149:
                RemoveModeratorMenuItemImplementation removeModeratorMenuItemImplementation = (RemoveModeratorMenuItemImplementation) ((Km1) obj).A00;
                K1E k1eA0D7 = HqF.A0D();
                JQu jQu11 = removeModeratorMenuItemImplementation.A05;
                long jA05 = k1eA0D7.A01(jQu11);
                InterfaceC0811Kq1 interfaceC0811Kq11 = removeModeratorMenuItemImplementation.A0A;
                5v9[] r17 = RemoveModeratorMenuItemImplementation.A0C;
                InterfaceC0811Kq1.A02(interfaceC0811Kq11, r17, 1, jA05);
                InterfaceC0811Kq1.A02(removeModeratorMenuItemImplementation.A0B, r17, 2, k1eA0D7.A02(jQu11));
                if (jQu11.A03 == 1CW.A0F) {
                    ThreadKey threadKeyA06 = K1E.A00(jQu11);
                    if (threadKeyA06 == null) {
                        throw 001.A0P();
                    }
                    removeModeratorMenuItemImplementation.A09 = 4HW.A0q(threadKeyA06);
                }
                K3q k3qA0W9 = HqC.A0W(removeModeratorMenuItemImplementation.A03);
                FbUserSession fbUserSession22 = removeModeratorMenuItemImplementation.A02;
                String strA016 = InterfaceC0811Kq1.A01(removeModeratorMenuItemImplementation.A0A, r17, 1);
                String strA017 = InterfaceC0811Kq1.A01(removeModeratorMenuItemImplementation.A0B, r17, 2);
                String str34 = null;
                String strA0s6 = HqD.A0s(removeModeratorMenuItemImplementation.A09);
                String str35 = removeModeratorMenuItemImplementation.A08.A18;
                ParcelableSecondaryData parcelableSecondaryData10 = removeModeratorMenuItemImplementation.A05.A04;
                if (parcelableSecondaryData10 != null && (adminActionsLoggingExtrasA0V = HqC.A0V(parcelableSecondaryData10)) != null) {
                    str34 = adminActionsLoggingExtrasA0V.A01;
                }
                k3qA0W9.A03(fbUserSession22, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA016, strA017, strA0s6, str35, "remove_mod_button", "profile_popup", "remove_moderator_initiated", str34, (String) null, (java.util.Map) null));
                Jqj jqjA05 = Jqj.A00(removeModeratorMenuItemImplementation.A01);
                InterfaceC0809Kpz.A00(removeModeratorMenuItemImplementation.A06, "remove_as_moderator_user_dialog");
                hvUA03 = 7lj.A03(removeModeratorMenuItemImplementation.A00, removeModeratorMenuItemImplementation.A07);
                hvUA03.A0O(HqF.A0P(removeModeratorMenuItemImplementation.A00.getResources(), removeModeratorMenuItemImplementation.A08, 2132036314));
                hvUA03.A0C(HqF.A0P(removeModeratorMenuItemImplementation.A00.getResources(), removeModeratorMenuItemImplementation.A08, 2132036313));
                K88.A00(hvUA03, jqjA05, removeModeratorMenuItemImplementation, 13, 2132036312);
                i2 = 2132036311;
                k7i = K7T.A00;
                hvUA03.A0F(k7i, i2);
                Fv4.A12(hvUA03);
                return Unit.INSTANCE;
            case 150:
                function0 = ((IuF) ((Km1) obj).A00).A03;
                function0.invoke();
                return Unit.INSTANCE;
            case 151:
                6BW r18 = Fv3.A0m(obj2);
                int integer = r18 != null ? r18.resultSet.getInteger(0, 0) : 0;
                ThreadBansModel threadBansModel = new ThreadBansModel();
                threadBansModel.A00 = integer;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return threadBansModel;
            case 152:
            case 155:
                return ((Km1) obj).A00;
            case 153:
                r3 = (2Vu) A02(obj2, (Km1) obj);
                function1A01 = A04(obj2, 152);
                r3.A04(function1A01);
                return Unit.INSTANCE;
            case 154:
                boolean zA1V2 = 001.A1V(obj2);
                r3 = (2Vu) ((Km1) obj).A00;
                function1A01 = new C0596Kln(zA1V2, 4);
                r3.A04(function1A01);
                return Unit.INSTANCE;
            case 156:
                ((5nA) A02(obj2, (Km1) obj)).A00(obj2);
                return Unit.INSTANCE;
            case 157:
                ((5nA) A02(obj2, (Km1) obj)).A00(obj2);
                return Unit.INSTANCE;
            case 158:
                r3 = (2Vu) ((Km1) obj).A00;
                function1A01 = HqP.A01(65);
                r3.A04(function1A01);
                return Unit.INSTANCE;
            case 159:
                GCv gCv = (GCv) obj2;
                CrossAppSavesBottomSheet crossAppSavesBottomSheet = (CrossAppSavesBottomSheet) A02(gCv, (Km1) obj);
                1cg r19 = BaseMigBottomSheetDialogFragment.A00;
                Hw2 hw2 = (Hw2) crossAppSavesBottomSheet.A04.getValue();
                GCv gCv2 = hw2.A04;
                if (gCv2 != null) {
                    String str36 = gCv2.A01;
                    if (!"all".equals(str36) && "all".equals(gCv.A01)) {
                        bJ2 bj2 = hw2.A03;
                        csz.A0n(str36);
                        bJ2.A02(JHJ.A04, bj2, new cFx(str36, 0));
                    }
                }
                hw2.A04 = gCv;
                bJ2 bj3 = hw2.A03;
                String str37 = gCv.A01;
                csz.A0n(str37);
                bJ2.A02(JHJ.A0K, bj3, new cFx(str37, 2));
                hw2.A02();
                return Unit.INSTANCE;
            case 160:
                Function1 function1 = (Function1) ((Km1) obj).A00;
                if (function1 != null) {
                    18l.A1V(true, function1);
                }
                return Unit.INSTANCE;
            case 161:
                Km1 km2 = (Km1) obj;
                if (001.A1V(obj2)) {
                    001.A07().post(new RunnableC0299KYy((Hw2) km2.A00));
                }
                return Unit.INSTANCE;
            case 162:
                Hvi hvi = (Hvi) ((Km1) obj).A00;
                JrF jrF = (JrF) 18k.A0q(hvi.A0J);
                QJa<KJz> qJa = (List) hvi.A0I.get();
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                if (!qJa.isEmpty()) {
                    ImmutableList.Builder builder3 = ImmutableList.builder();
                    for (KJz kJz4 : qJa) {
                        if (!(kJz4 instanceof Ird)) {
                            if (!(kJz4 instanceof KJz)) {
                                throw 18k.A1A();
                            }
                            ThreadSummary threadSummary13 = kJz4.A00;
                            2hk r20 = new 2hk(threadSummary13);
                            r20.A06 = 18n.A05((Number) ANS.A0l(((JLQ) 19I.A0F(hvi.A04)).A00, HqA.A01(threadSummary13)));
                            ThreadSummary threadSummary14 = new ThreadSummary(r20);
                            kJz4 = new KJz();
                            kJz4.A00 = threadSummary14;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        builder3.add(kJz4);
                    }
                    ImmutableList immutableListA01 = 393.A00(builder3);
                    if (!immutableListA01.equals(qJa)) {
                        jrF.A02.Ero(immutableListA01);
                    }
                }
                return Unit.INSTANCE;
            case 163:
                ThreadKey threadKey10 = (ThreadKey) obj2;
                K5y.A04((K5y) A02(threadKey10, (Km1) obj), threadKey10.A12());
                return Unit.INSTANCE;
            case 164:
                ThreadKey threadKey11 = (ThreadKey) obj2;
                K5y.A05((K5y) A02(threadKey11, (Km1) obj), threadKey11.A12());
                return Unit.INSTANCE;
            case 165:
                ThreadKey threadKey12 = (ThreadKey) obj2;
                JRm jRm = (JRm) ((Km1) obj).A00;
                Q6D q6d2 = (Q6D) 18k.A0n(jRm.A04);
                csz.A0p(threadKey12);
                return q6d2.Apj(jRm.A03, threadKey12);
            default:
                return null;
        }
    }

    public static Object A02(Object obj, Km1 km1) {
        csz.A0n(obj);
        return km1.A00;
    }

    public static Function1 A03(2Gk r1, Object obj, int i) {
        Function1 function1A01 = 2Vi.A01(r1, new Km1(obj, i));
        r1.A07();
        return function1A01;
    }

    public static Km1 A04(Object obj, int i) {
        return new Km1(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:131:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:20:0x005a A[PHI: r0 r1
      0x005a: PHI (r0v334 X.Iok) = (r0v333 X.Iok), (r0v337 X.Iok) binds: [B:19:0x0058, B:16:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r1v187 X.1R7) = (r1v186 X.1R7), (r1v188 X.1R7) binds: [B:19:0x0058, B:16:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:238:0x079b A[PHI: r0
      0x079b: PHI (r0v322 kotlin.jvm.functions.Function0) = 
      (r0v111 kotlin.jvm.functions.Function0)
      (r0v114 kotlin.jvm.functions.Function0)
      (r0v117 kotlin.jvm.functions.Function0)
      (r0v119 kotlin.jvm.functions.Function0)
      (r0v147 kotlin.jvm.functions.Function0)
      (r0v157 kotlin.jvm.functions.Function0)
      (r0v168 kotlin.jvm.functions.Function0)
      (r0v177 kotlin.jvm.functions.Function0)
      (r0v180 kotlin.jvm.functions.Function0)
      (r0v183 kotlin.jvm.functions.Function0)
      (r0v186 kotlin.jvm.functions.Function0)
      (r0v194 kotlin.jvm.functions.Function0)
      (r0v212 kotlin.jvm.functions.Function0)
      (r0v234 kotlin.jvm.functions.Function0)
      (r0v248 kotlin.jvm.functions.Function0)
      (r0v250 kotlin.jvm.functions.Function0)
      (r0v253 kotlin.jvm.functions.Function0)
      (r0v270 kotlin.jvm.functions.Function0)
      (r0v273 kotlin.jvm.functions.Function0)
      (r0v285 kotlin.jvm.functions.Function0)
      (r0v290 kotlin.jvm.functions.Function0)
      (r0v312 kotlin.jvm.functions.Function0)
      (r0v315 kotlin.jvm.functions.Function0)
      (r0v318 kotlin.jvm.functions.Function0)
      (r0v321 kotlin.jvm.functions.Function0)
      (r0v325 kotlin.jvm.functions.Function0)
     binds: [B:237:0x0795, B:236:0x078e, B:234:0x077c, B:233:0x0770, B:200:0x0627, B:161:0x04be, B:150:0x045f, B:147:0x043d, B:146:0x0435, B:145:0x042d, B:144:0x0425, B:152:0x046d, B:117:0x0359, B:100:0x02e2, B:84:0x0259, B:83:0x0253, B:82:0x024b, B:61:0x01d9, B:60:0x01d1, B:50:0x019d, B:48:0x0182, B:30:0x00ac, B:29:0x00a4, B:28:0x009c, B:27:0x0094, B:26:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:318:0x0b7b  */
    /* JADX WARN: Code duplicated, block: B:342:0x0c01  */
    /* JADX WARN: Code duplicated, block: B:344:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:355:0x0c26  */
    /* JADX WARN: Code duplicated, block: B:356:0x0c2a  */
    /* JADX WARN: Code duplicated, block: B:358:0x0c2e  */
    /* JADX WARN: Code duplicated, block: B:359:0x0c35  */
    /* JADX WARN: Code duplicated, block: B:361:0x0c3d  */
    /* JADX WARN: Code duplicated, block: B:362:0x0c41  */
    /* JADX WARN: Code duplicated, block: B:364:0x0c71  */
    /* JADX WARN: Code duplicated, block: B:365:0x0c76  */
    /* JADX WARN: Code duplicated, block: B:367:0x0c7d  */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0c13, code lost:
    
        if (r0 != null) goto L351;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r45) throws X.0S4 {
        /*
            Method dump skipped, instruction units count: 3430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.Km1.invoke(java.lang.Object):java.lang.Object");
    }
}
