package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.adminactions.banmemberfromchat.BanMemberFromChatBottomSheet;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.MuteMemberOptionsFragment;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.model.CommunityRule;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.categorycreation.CreateOrRenameCategoryDialogFragment;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.channelimageediting.model.EmojiGradientModel;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetModel;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.ChatTemplate;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItem;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.CommunityCreationStatus;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.selectmessages.ReviewSelectedMessagesFragment;
import com.facebook.messaging.integrity.frx.selectmessages.SelectMessagesFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.entrypoint.TASEntrypointButton;
import com.facebook.messaging.presence.settings.activestatus.pausedialog.ActiveStatusPauseBottomSheetDialog;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.settings.mesettings.surface.MessengerMePreferenceActivity;
import com.facebook.messaging.storagemanagement.mediamanager.fragment.FullScreenMediaViewFragment;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.messaging.storagemanagement.threadmanager.fragment.ThreadManagerSeeAllFragment;
import com.facebook.messaging.wellbeing.selfremediation.globalblock.redesign.BlockPeoplePickerActivityV2;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.ui.media.attachments.model.MediaResource;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.feature.communitymessaging.category.model.CommunityCategory;
import com.facebook.xapp.messaging.message.multiselect.bottomsheet.BulkDeleteBottomDialogFragment;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRA implements Q9h {
    public final int $t;
    public final Object A00;

    public KRA(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static 4sW A00(55h r1, Object obj, int i) {
        r1.A06 = new KRA(obj, i);
        return new 4sW(r1);
    }

    public static KRA A01(Object obj, int i) {
        return new KRA(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
    /* JADX WARN: Code duplicated, block: B:181:0x0548  */
    /* JADX WARN: Code duplicated, block: B:19:0x0080  */
    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:24:0x009c  */
    /* JADX WARN: Code duplicated, block: B:257:0x0739  */
    /* JADX WARN: Code duplicated, block: B:259:0x0749  */
    /* JADX WARN: Code duplicated, block: B:260:0x074e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:338:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:339:0x09be  */
    /* JADX WARN: Code duplicated, block: B:343:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:345:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:347:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:350:0x09f9  */
    /* JADX WARN: Code duplicated, block: B:351:0x09fe  */
    /* JADX WARN: Code duplicated, block: B:352:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:354:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:355:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:357:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:384:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:496:0x0e4c  */
    /* JADX WARN: Code duplicated, block: B:498:0x0e50  */
    /* JADX WARN: Code duplicated, block: B:500:0x0e5a  */
    /* JADX WARN: Code duplicated, block: B:502:0x0e64  */
    /* JADX WARN: Code duplicated, block: B:505:0x0e74 A[LOOP:8: B:503:0x0e6e->B:505:0x0e74, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:508:0x0e85  */
    /* JADX WARN: Code duplicated, block: B:510:0x0e8f  */
    /* JADX WARN: Code duplicated, block: B:513:0x0ea0  */
    /* JADX WARN: Code duplicated, block: B:516:0x0eb5  */
    /* JADX WARN: Code duplicated, block: B:518:0x0ebf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:519:0x0ec1  */
    /* JADX WARN: Code duplicated, block: B:522:0x0ec9  */
    /* JADX WARN: Code duplicated, block: B:523:0x0ed1  */
    /* JADX WARN: Code duplicated, block: B:524:0x0ed5  */
    /* JADX WARN: Code duplicated, block: B:525:0x0ed9  */
    /* JADX WARN: Code duplicated, block: B:527:0x0eef  */
    /* JADX WARN: Code duplicated, block: B:530:0x0f09  */
    /* JADX WARN: Code duplicated, block: B:565:0x0fe7  */
    /* JADX WARN: Code duplicated, block: B:728:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:729:? A[LOOP:0: B:28:0x00e8->B:729:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:771:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:793:? A[RETURN, SYNTHETIC] */
    public final void onClick(View view) throws 0S4 {
        Boolean bool;
        List<ChatTemplate> list;
        ArrayList arrayListA02;
        Long l;
        String strA12;
        ImmutableList immutableListA00;
        02y r0;
        ImmutableList.Builder builder;
        Iterator it;
        String str;
        ImmutableList immutableList;
        CommunityCategory communityCategory;
        Long lA0g;
        String str2;
        JVI jvi;
        MessengerApprovalMode messengerApprovalMode;
        String str3;
        boolean z;
        String strA0j;
        Long lA0e;
        String strValueOf;
        ThreadSummary threadSummary;
        String strA0j2;
        User user;
        java.util.Map mapA00;
        K21 k21;
        ThreadKey threadKey;
        long jA12;
        User user2;
        FbUserSession fbUserSession;
        Context contextRequireContext;
        ThreadSummary threadSummary2;
        ThreadKey threadKey2;
        ThreadKey threadKey3;
        Function0 function0;
        Object value;
        boolean z2;
        boolean z3;
        boolean z4;
        String str4;
        Yod yod;
        boolean z5;
        EnumC4147MDq enumC4147MDq;
        boolean z6;
        GfM gfM;
        FragmentActivity activity;
        FragmentActivity activity2;
        ThreadKey threadKey4;
        CtF ctF;
        Fragment fragment;
        1oU r3;
        java.util.Map mapA03;
        String str5;
        String str6;
        String str7;
        ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel;
        Integer numA05;
        Integer num;
        K4e k4e;
        ThreadSummary threadSummary3;
        Object obj;
        ListIterator listIteratorA0s;
        Fragment fragment2;
        FragmentActivity activity3;
        Object objPrevious;
        ThreadSummary threadSummary4;
        Context contextRequireContext2;
        0YG parentFragmentManager;
        LifecycleOwner viewLifecycleOwner;
        ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel2;
        switch (this.$t) {
            case 0:
                function0 = ((Iwu) this.A00).A05;
                function0.invoke();
                return;
            case TonePalette.NEUTRAL /* 1 */:
                function0 = ((IxO) this.A00).A05;
                function0.invoke();
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Hvb hvb = (Hvb) ((J3a) this.A00).A04.getValue();
                Yoq yoq = hvb.A08;
                do {
                    value = yoq.getValue();
                    IqR iqR = (IqR) value;
                    z2 = !iqR.A07;
                    z3 = iqR.A04;
                    z4 = iqR.A05;
                    str4 = iqR.A01;
                    yod = iqR.A02;
                    z5 = iqR.A03;
                    enumC4147MDq = iqR.A00;
                    z6 = iqR.A06;
                    csz.A0g(yod);
                    csz.A0j(enumC4147MDq);
                } while (!yoq.AYl(value, new IqR(enumC4147MDq, str4, yod, z3, z4, z2, z5, z6)));
                hvb.A01();
                return;
            case 3:
                csz.A0q(view, 0);
                BanMemberFromChatBottomSheet banMemberFromChatBottomSheet = (BanMemberFromChatBottomSheet) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                K3q k3q = (K3q) banMemberFromChatBottomSheet.A03.getValue();
                FbUserSession fbUserSession2 = ((BaseMigBottomSheetDialogFragment) banMemberFromChatBottomSheet).fbUserSession;
                ThreadSummary threadSummary5 = banMemberFromChatBottomSheet.A01;
                if (threadSummary5 == null || (threadKey3 = threadSummary5.A0c) == null) {
                    strA0j = null;
                    if (threadSummary5 == null) {
                        lA0e = null;
                    }
                    strValueOf = String.valueOf(lA0e);
                    threadSummary = banMemberFromChatBottomSheet.A01;
                    if (threadSummary != null || (threadKey2 = threadSummary.A0e) == null) {
                        strA0j2 = null;
                    } else {
                        strA0j2 = 18m.A0j(threadKey2);
                    }
                    user = banMemberFromChatBottomSheet.A02;
                    if (user == null) {
                        csz.A0x("user");
                    } else {
                        String str8 = user.A18;
                        if (threadSummary != null) {
                            fbUserSession = ((BaseMigBottomSheetDialogFragment) banMemberFromChatBottomSheet).fbUserSession;
                            contextRequireContext = banMemberFromChatBottomSheet.requireContext();
                            threadSummary2 = banMemberFromChatBottomSheet.A01;
                            if (threadSummary2 != null) {
                                throw 001.A0P();
                            }
                            mapA00 = JWs.A00(contextRequireContext, fbUserSession, threadSummary2);
                        } else {
                            mapA00 = null;
                        }
                        k3q.A03(fbUserSession2, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j, strValueOf, strA0j2, str8, (String) null, "ban_from_chat_bottom_sheet", "ban_chat_member", "thread_view", (String) null, mapA00));
                        k21 = (K21) Fv3.A0v(banMemberFromChatBottomSheet, 115201);
                        threadKey = banMemberFromChatBottomSheet.A00;
                        if (threadKey == null) {
                            HqA.A11();
                        } else {
                            jA12 = threadKey.A12();
                            user2 = banMemberFromChatBottomSheet.A02;
                            if (user2 == null) {
                                long jA07 = 7Bs.A07(user2);
                                MutableLiveData mutableLiveDataA05 = HqA.A05();
                                MailboxFeature mailboxFeatureA0r = HqC.A0r(k21.A06);
                                HqT hqTA01 = HqT.A01(mutableLiveDataA05, k21, 32);
                                5He r1 = 18k.A0a(mailboxFeatureA0r, 0);
                                MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r1);
                                MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r1, hqTA01);
                                Fv8.A1P(mailboxFutureImplA03, mailboxFutureImplA05, r1, new KSM(10, jA12, jA07, mailboxFutureImplA05, mailboxFeatureA0r, mailboxFutureImplA03));
                                Hqa.A02(banMemberFromChatBottomSheet.getViewLifecycleOwner(), mutableLiveDataA05, banMemberFromChatBottomSheet, 4);
                                return;
                            }
                            csz.A0x("user");
                        }
                    }
                    throw 0S4.createAndThrow();
                }
                strA0j = 18m.A0j(threadKey3);
                lA0e = HqA.A0e(threadSummary5);
                strValueOf = String.valueOf(lA0e);
                threadSummary = banMemberFromChatBottomSheet.A01;
                if (threadSummary != null) {
                    strA0j2 = null;
                } else {
                    strA0j2 = null;
                }
                user = banMemberFromChatBottomSheet.A02;
                if (user == null) {
                    csz.A0x("user");
                } else {
                    String str9 = user.A18;
                    if (threadSummary != null) {
                        fbUserSession = ((BaseMigBottomSheetDialogFragment) banMemberFromChatBottomSheet).fbUserSession;
                        contextRequireContext = banMemberFromChatBottomSheet.requireContext();
                        threadSummary2 = banMemberFromChatBottomSheet.A01;
                        if (threadSummary2 != null) {
                            throw 001.A0P();
                        }
                        mapA00 = JWs.A00(contextRequireContext, fbUserSession, threadSummary2);
                    } else {
                        mapA00 = null;
                    }
                    k3q.A03(fbUserSession2, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0j, strValueOf, strA0j2, str9, (String) null, "ban_from_chat_bottom_sheet", "ban_chat_member", "thread_view", (String) null, mapA00));
                    k21 = (K21) Fv3.A0v(banMemberFromChatBottomSheet, 115201);
                    threadKey = banMemberFromChatBottomSheet.A00;
                    if (threadKey == null) {
                        HqA.A11();
                    } else {
                        jA12 = threadKey.A12();
                        user2 = banMemberFromChatBottomSheet.A02;
                        if (user2 == null) {
                            long jA08 = 7Bs.A07(user2);
                            MutableLiveData mutableLiveDataA06 = HqA.A05();
                            MailboxFeature mailboxFeatureA0r2 = HqC.A0r(k21.A06);
                            HqT hqTA02 = HqT.A01(mutableLiveDataA06, k21, 32);
                            5He r2 = 18k.A0a(mailboxFeatureA0r2, 0);
                            MailboxFutureImpl mailboxFutureImplA04 = 390.A03(r2);
                            MailboxFutureImpl mailboxFutureImplA06 = 390.A05(r2, hqTA02);
                            Fv8.A1P(mailboxFutureImplA04, mailboxFutureImplA06, r2, new KSM(10, jA12, jA08, mailboxFutureImplA06, mailboxFeatureA0r2, mailboxFutureImplA04));
                            Hqa.A02(banMemberFromChatBottomSheet.getViewLifecycleOwner(), mutableLiveDataA06, banMemberFromChatBottomSheet, 4);
                            return;
                        }
                        csz.A0x("user");
                    }
                }
                throw 0S4.createAndThrow();
            case 4:
                MuteMemberOptionsFragment muteMemberOptionsFragment = ((Jgc) this.A00).A00;
                FbUserSession fbUserSession3 = muteMemberOptionsFragment.A02;
                if (fbUserSession3 == null) {
                    18k.A1I();
                } else {
                    K21 k22 = (K21) 1DJ.A06(fbUserSession3, 115201);
                    User user3 = muteMemberOptionsFragment.A06;
                    if (user3 == null) {
                        HqA.A10();
                    } else {
                        String str10 = user3.A18;
                        String str11 = muteMemberOptionsFragment.A09;
                        if (str11 == null) {
                            csz.A0x("adminNotes");
                        } else {
                            boolean z7 = muteMemberOptionsFragment.A0D;
                            ArrayList arrayListA0z = 001.A0z();
                            Iterator itA15 = 001.A15(muteMemberOptionsFragment.A0B);
                            while (itA15.hasNext()) {
                                java.util.Map.Entry entryA1A = 001.A1A(itA15);
                                CommunityRule communityRule = (CommunityRule) entryA1A.getKey();
                                if (001.A1V(entryA1A.getValue())) {
                                    18l.A1U(arrayListA0z, communityRule.A00);
                                }
                            }
                            java.util.Map mapA0M = 4NS.A0M(new 02y[]{02y.A00("radio_button_tag_12_hr", 43200L), 02y.A00("radio_button_tag_24_hr", 86400L), 02y.A00("radio_button_tag_3_day", 259200L), 02y.A00("radio_button_tag_7_day", 604800L), 02y.A00("radio_button_tag_14_day", 1209600L), 02y.A00("radio_button_tag_28_day", 2419200L)});
                            String str12 = muteMemberOptionsFragment.A0A;
                            if (str12 != null) {
                                Number numberA0m = 18k.A0m(str12, mapA0M);
                                long jLongValue = numberA0m != null ? numberA0m.longValue() : 86400L;
                                if (muteMemberOptionsFragment.A0C) {
                                    z = muteMemberOptionsFragment.A01 != 0;
                                }
                                if (z) {
                                    Long l2 = muteMemberOptionsFragment.A08;
                                    if (l2 == null) {
                                        throw 001.A0Q("Required value was null.");
                                    }
                                    long jLongValue2 = l2.longValue();
                                    long j = muteMemberOptionsFragment.A01;
                                    csz.A0p(str10);
                                    k22.A09(jLongValue2, j, Long.parseLong(str10));
                                }
                                long j2 = muteMemberOptionsFragment.A00;
                                csz.A0p(str10);
                                long j3 = Long.parseLong(str10);
                                Long l3 = muteMemberOptionsFragment.A08;
                                if (l3 == null) {
                                    throw 001.A0Q("Required value was null.");
                                }
                                k22.A07(muteMemberOptionsFragment.A07, Boolean.valueOf(z7), Boolean.valueOf(muteMemberOptionsFragment.A0C), Long.valueOf(muteMemberOptionsFragment.A01), Long.valueOf(jLongValue), str11, arrayListA0z, 0, j2, j3, l3.longValue()).observe(muteMemberOptionsFragment, new KBQ(muteMemberOptionsFragment, jLongValue));
                                return;
                            }
                            csz.A0x("selectedMuteLengthIndex");
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 5:
                I0O i0o = ((InterfaceC1597L6m) this.A00).A00;
                0YG r4 = 18l.A0E(i0o);
                ThreadKey threadKey5 = i0o.A02;
                if (threadKey5 == null) {
                    csz.A0x("folderThreadKey");
                } else {
                    String str13 = i0o.A05;
                    if (str13 != null) {
                        CreateOrRenameCategoryDialogFragment.A03(r4, threadKey5, (Long) null, str13, (String) null);
                        return;
                    }
                    csz.A0x("groupId");
                }
                throw 0S4.createAndThrow();
            case 6:
                I0j i0j = ((Iyy) this.A00).A02.A00;
                if (!I0j.A07(i0j)) {
                    Hvs hvs = i0j.A03;
                    if (hvs == null) {
                        csz.A0x("channelCreationViewModel");
                    } else {
                        02y r5 = 02y.A00("privacy", hvs.A00().name());
                        Hvs hvs2 = i0j.A03;
                        if (hvs2 == null) {
                            csz.A0x("channelCreationViewModel");
                        } else {
                            Object value2 = hvs2.A05.getValue();
                            if (value2 == null) {
                                throw 001.A0P();
                            }
                            02y r6 = 02y.A00("thread_name", 4HW.A12((String) value2));
                            Hvs hvs3 = i0j.A03;
                            if (hvs3 == null) {
                                csz.A0x("channelCreationViewModel");
                            } else {
                                I0j.A06(i0j, "thread_create", (String) null, ANT.A0q("member_join_request_enabled", String.valueOf(hvs3.A01().value), r5, r6));
                            }
                        }
                    }
                    throw 0S4.createAndThrow();
                }
                ChannelCreationViewState channelCreationViewStateA00 = K44.A00(i0j);
                02y r7 = 02y.A00("privacy", channelCreationViewStateA00.A01.name());
                String strA13 = 4HW.A12(channelCreationViewStateA00.A0B);
                if (strA13 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                I0j.A06(i0j, "thread_create", "create_chat_button", ANT.A0q("member_join_request_enabled", String.valueOf(channelCreationViewStateA00.A02.value), r7, 02y.A00("thread_name", strA13)));
                if (I0j.A07(i0j)) {
                    K44 k44A01 = I0j.A01(i0j);
                    FbUserSession fbUserSession4 = i0j.A00;
                    if (fbUserSession4 != null) {
                        ChannelCreationViewState channelCreationViewStateA02 = k44A01.A02();
                        K3q k3qA0k = Fv7.A0k();
                        LinkedHashMap linkedHashMapA13 = 18k.A13();
                        String str14 = channelCreationViewStateA02.A07;
                        if (str14 != null) {
                            linkedHashMapA13.put("entry_point", str14);
                        }
                        MessengerApprovalMode messengerApprovalMode2 = channelCreationViewStateA02.A02;
                        linkedHashMapA13.put("member_join_request_enabled", String.valueOf(messengerApprovalMode2.value));
                        Long l4 = channelCreationViewStateA02.A04;
                        String strValueOf2 = String.valueOf(l4);
                        String str15 = channelCreationViewStateA02.A09;
                        k3qA0k.A03(fbUserSession4, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strValueOf2, str15, (String) null, (String) null, "chat_create_button", "chat_creation_sheet", "thread_create", channelCreationViewStateA02.A0C, (String) null, linkedHashMapA13));
                        0MK r14 = k44A01.A01.A00;
                        Jrn jrn = (Jrn) r14.get();
                        if (l4 == null) {
                            throw 001.A0O("Required value was null.");
                        }
                        long jLongValue3 = l4.longValue();
                        if (str15 == null) {
                            throw 001.A0O("Required value was null.");
                        }
                        long j4 = Long.parseLong(str15);
                        String str16 = channelCreationViewStateA02.A0B;
                        int chatPrivacy = channelCreationViewStateA02.A01.getChatPrivacy();
                        Long l5 = channelCreationViewStateA02.A03;
                        if (str14 == null) {
                            str14 = "";
                        }
                        long j5 = messengerApprovalMode2.value;
                        String str17 = channelCreationViewStateA02.A08;
                        List list2 = channelCreationViewStateA02.A0D;
                        boolean z8 = channelCreationViewStateA02.A0G;
                        Long lValueOf = Long.valueOf(j5);
                        csz.A0q(str16, 3);
                        csz.A0l(list2);
                        HqT hqTA03 = HqT.A01(fbUserSession4, jrn, 45);
                        30y r10 = HqC.A0J(fbUserSession4);
                        Integer numValueOf = Integer.valueOf(chatPrivacy);
                        Integer numValueOf2 = Integer.valueOf(z8 ? 1 : 0);
                        5He r8 = 18k.A0a(r10, 0);
                        MailboxFutureImpl mailboxFutureImplA07 = 390.A05(r8, hqTA03);
                        18m.A15(mailboxFutureImplA07, r8, new KTU(r10, mailboxFutureImplA07, l5, numValueOf, numValueOf2, lValueOf, str16, str17, str14, list2, jLongValue3), false);
                        Jt6 jt6 = (Jt6) 19I.A0F(jrn.A02);
                        String strValueOf3 = String.valueOf(j4);
                        0MK r9 = jt6.A00.A00;
                        18l.A0P(r9).markerStart(231287744);
                        18l.A0P(r9).markerAnnotate(231287744, "group_id", strValueOf3);
                        MutableLiveData mutableLiveData = ((Jrn) r14.get()).A01;
                        java.util.Map map = k44A01.A03;
                        Object obj2 = map.get(fbUserSession4);
                        Object obj3 = obj2;
                        if (obj2 == null) {
                            KBh kBhA00 = KBh.A00(fbUserSession4, k44A01, 9);
                            map.put(fbUserSession4, kBhA00);
                            obj3 = kBhA00;
                        }
                        mutableLiveData.observeForever((Observer) obj3);
                        return;
                    }
                    18k.A1I();
                } else {
                    JVI jvi2 = i0j.A04;
                    if (jvi2 == null) {
                        csz.A0x("channelEditingInterface");
                    } else {
                        Hvs hvs4 = i0j.A03;
                        if (hvs4 == null) {
                            csz.A0x("channelCreationViewModel");
                        } else {
                            String str18 = hvs4.A0B;
                            Object value3 = hvs4.A05.getValue();
                            if (value3 == null) {
                                throw 001.A0P();
                            }
                            String strA14 = 4HW.A12((String) value3);
                            Hvs hvs5 = i0j.A03;
                            if (hvs5 == null) {
                                csz.A0x("channelCreationViewModel");
                            } else {
                                CommunityChannelPrivacyType communityChannelPrivacyTypeA00 = hvs5.A00();
                                Hvs hvs6 = i0j.A03;
                                if (hvs6 == null) {
                                    csz.A0x("channelCreationViewModel");
                                } else {
                                    Long l6 = hvs6.A07;
                                    String str19 = hvs6.A0A;
                                    Long l7 = hvs6.A08;
                                    String str20 = hvs6.A0C;
                                    String str21 = hvs6.A09;
                                    String str22 = (String) hvs6.A01.getValue();
                                    ImmutableList immutableListA02 = I0j.A02(i0j);
                                    Hvs hvs7 = i0j.A03;
                                    if (hvs7 != null) {
                                        MessengerApprovalMode messengerApprovalModeA01 = hvs7.A01();
                                        i0j.requireArguments().getString("ARG_SOURCE");
                                        jvi2.A00(communityChannelPrivacyTypeA00, messengerApprovalModeA01, (ThreadSummary) null, immutableListA02, l6, l7, "create_chat", str18, strA14, (String) null, (String) null, str19, str20, (String) null, str21, str22);
                                        return;
                                    }
                                    csz.A0x("channelCreationViewModel");
                                }
                            }
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 7:
                I0k i0k = ((KmX) this.A00).A00;
                int i = I0k.A0k;
                String str23 = i0k.A0E;
                if (str23 == null) {
                    csz.A0x("channelEditingVersion");
                } else {
                    boolean zEquals = str23.equals("CREATION_TEMPLATE");
                    String strA15 = i0k.A0F;
                    if (zEquals) {
                        if (strA15 == null) {
                            csz.A0x("channelName");
                        } else {
                            strA12 = i0k.A0D;
                            if (strA12 == null) {
                                csz.A0x("channelDescription");
                            } else {
                                immutableListA00 = null;
                                if (I0k.A0C(i0k)) {
                                    String str24 = i0k.A0B;
                                    if (EmojiGradientModel.A01(i0k.A08)) {
                                        ImmutableList immutableList2 = i0k.A08;
                                        builder = ImmutableList.builder();
                                        it = immutableList2.iterator();
                                        while (it.hasNext()) {
                                            builder.add(HqE.A0q(it));
                                        }
                                        immutableListA00 = 393.A00(builder);
                                    }
                                    r0 = 02y.A00(str24, immutableListA00);
                                    str = (String) r0.first;
                                    immutableList = (ImmutableList) r0.second;
                                    communityCategory = i0k.A06;
                                    if (communityCategory != null) {
                                        lA0g = Long.valueOf(communityCategory.A00);
                                        str2 = communityCategory.A01;
                                    } else {
                                        lA0g = null;
                                        str2 = null;
                                    }
                                    if ("edit_chat".equals(I0k.A01(i0k))) {
                                        if (!csz.areEqual(i0k.A06, i0k.A07)) {
                                            lA0g = null;
                                            str2 = null;
                                        } else if (lA0g == null) {
                                            lA0g = ANS.A0g();
                                        }
                                    }
                                    jvi = i0k.A03;
                                    if (jvi == null) {
                                        String strA01 = I0k.A01(i0k);
                                        String str25 = i0k.A0J;
                                        String str26 = i0k.A0G;
                                        Long l8 = i0k.A0A;
                                        ThreadSummary threadSummary6 = i0k.A05;
                                        String str27 = i0k.A0K;
                                        String str28 = i0k.A0M;
                                        String str29 = i0k.A0C;
                                        if (i0k.A0Q) {
                                            messengerApprovalMode = MessengerApprovalMode.A03;
                                        } else {
                                            messengerApprovalMode = MessengerApprovalMode.A04;
                                        }
                                        jvi.A00((CommunityChannelPrivacyType) null, messengerApprovalMode, threadSummary6, immutableList, lA0g, l8, strA01, str25, strA15, strA12, str2, str26, str27, str28, str29, str);
                                        return;
                                    }
                                    csz.A0x("channelEditingOperationInterface");
                                } else {
                                    str3 = i0k.A0E;
                                    if (str3 == null) {
                                        csz.A0x("channelEditingVersion");
                                    } else {
                                        if (!str3.equals("EDIT")) {
                                            String str210 = i0k.A0B;
                                            if (EmojiGradientModel.A01(i0k.A08)) {
                                                ImmutableList immutableList3 = i0k.A08;
                                                builder = ImmutableList.builder();
                                                it = immutableList3.iterator();
                                                while (it.hasNext()) {
                                                    builder.add(HqE.A0q(it));
                                                }
                                                immutableListA00 = 393.A00(builder);
                                            }
                                            r0 = 02y.A00(str210, immutableListA00);
                                        } else {
                                            r0 = new 02y((Object) null, (Object) null);
                                        }
                                        str = (String) r0.first;
                                        immutableList = (ImmutableList) r0.second;
                                        communityCategory = i0k.A06;
                                        if (communityCategory != null) {
                                            lA0g = Long.valueOf(communityCategory.A00);
                                            str2 = communityCategory.A01;
                                        } else {
                                            lA0g = null;
                                            str2 = null;
                                        }
                                        if ("edit_chat".equals(I0k.A01(i0k))) {
                                            if (!csz.areEqual(i0k.A06, i0k.A07)) {
                                                lA0g = null;
                                                str2 = null;
                                            } else if (lA0g == null) {
                                                lA0g = ANS.A0g();
                                            }
                                        }
                                        jvi = i0k.A03;
                                        if (jvi == null) {
                                            String strA02 = I0k.A01(i0k);
                                            String str211 = i0k.A0J;
                                            String str212 = i0k.A0G;
                                            Long l9 = i0k.A0A;
                                            ThreadSummary threadSummary7 = i0k.A05;
                                            String str213 = i0k.A0K;
                                            String str214 = i0k.A0M;
                                            String str215 = i0k.A0C;
                                            if (i0k.A0Q) {
                                                messengerApprovalMode = MessengerApprovalMode.A03;
                                            } else {
                                                messengerApprovalMode = MessengerApprovalMode.A04;
                                            }
                                            jvi.A00((CommunityChannelPrivacyType) null, messengerApprovalMode, threadSummary7, immutableList, lA0g, l9, strA02, str211, strA15, strA12, str2, str212, str213, str214, str215, str);
                                            return;
                                        }
                                        csz.A0x("channelEditingOperationInterface");
                                    }
                                }
                            }
                        }
                    } else if (strA15 == null) {
                        csz.A0x("channelName");
                    } else {
                        strA15 = !strA15.equals(i0k.A0I) ? 4HW.A12(strA15) : null;
                        String str30 = i0k.A0D;
                        if (str30 == null) {
                            csz.A0x("channelDescription");
                        } else {
                            strA12 = !str30.equals(i0k.A0H) ? 4HW.A12(str30) : null;
                            immutableListA00 = null;
                            if (I0k.A0C(i0k)) {
                                String str216 = i0k.A0B;
                                if (EmojiGradientModel.A01(i0k.A08)) {
                                    ImmutableList immutableList4 = i0k.A08;
                                    builder = ImmutableList.builder();
                                    it = immutableList4.iterator();
                                    while (it.hasNext()) {
                                        builder.add(HqE.A0q(it));
                                    }
                                    immutableListA00 = 393.A00(builder);
                                }
                                r0 = 02y.A00(str216, immutableListA00);
                                str = (String) r0.first;
                                immutableList = (ImmutableList) r0.second;
                                communityCategory = i0k.A06;
                                if (communityCategory != null) {
                                    lA0g = Long.valueOf(communityCategory.A00);
                                    str2 = communityCategory.A01;
                                } else {
                                    lA0g = null;
                                    str2 = null;
                                }
                                if ("edit_chat".equals(I0k.A01(i0k))) {
                                    if (!csz.areEqual(i0k.A06, i0k.A07)) {
                                        lA0g = null;
                                        str2 = null;
                                    } else if (lA0g == null) {
                                        lA0g = ANS.A0g();
                                    }
                                }
                                jvi = i0k.A03;
                                if (jvi == null) {
                                    String strA03 = I0k.A01(i0k);
                                    String str217 = i0k.A0J;
                                    String str218 = i0k.A0G;
                                    Long l10 = i0k.A0A;
                                    ThreadSummary threadSummary8 = i0k.A05;
                                    String str219 = i0k.A0K;
                                    String str2110 = i0k.A0M;
                                    String str2111 = i0k.A0C;
                                    if (i0k.A0Q) {
                                        messengerApprovalMode = MessengerApprovalMode.A03;
                                    } else {
                                        messengerApprovalMode = MessengerApprovalMode.A04;
                                    }
                                    jvi.A00((CommunityChannelPrivacyType) null, messengerApprovalMode, threadSummary8, immutableList, lA0g, l10, strA03, str217, strA15, strA12, str2, str218, str219, str2110, str2111, str);
                                    return;
                                }
                                csz.A0x("channelEditingOperationInterface");
                            } else {
                                str3 = i0k.A0E;
                                if (str3 == null) {
                                    csz.A0x("channelEditingVersion");
                                } else {
                                    if (!str3.equals("EDIT")) {
                                        r0 = new 02y((Object) null, (Object) null);
                                    } else {
                                        String str2112 = i0k.A0B;
                                        if (EmojiGradientModel.A01(i0k.A08)) {
                                            ImmutableList immutableList5 = i0k.A08;
                                            builder = ImmutableList.builder();
                                            it = immutableList5.iterator();
                                            while (it.hasNext()) {
                                                builder.add(HqE.A0q(it));
                                            }
                                            immutableListA00 = 393.A00(builder);
                                        }
                                        r0 = 02y.A00(str2112, immutableListA00);
                                    }
                                    str = (String) r0.first;
                                    immutableList = (ImmutableList) r0.second;
                                    communityCategory = i0k.A06;
                                    if (communityCategory != null) {
                                        lA0g = Long.valueOf(communityCategory.A00);
                                        str2 = communityCategory.A01;
                                    } else {
                                        lA0g = null;
                                        str2 = null;
                                    }
                                    if ("edit_chat".equals(I0k.A01(i0k))) {
                                        if (!csz.areEqual(i0k.A06, i0k.A07)) {
                                            lA0g = null;
                                            str2 = null;
                                        } else if (lA0g == null) {
                                            lA0g = ANS.A0g();
                                        }
                                    }
                                    jvi = i0k.A03;
                                    if (jvi == null) {
                                        String strA04 = I0k.A01(i0k);
                                        String str2113 = i0k.A0J;
                                        String str2114 = i0k.A0G;
                                        Long l11 = i0k.A0A;
                                        ThreadSummary threadSummary9 = i0k.A05;
                                        String str2115 = i0k.A0K;
                                        String str2116 = i0k.A0M;
                                        String str2117 = i0k.A0C;
                                        if (i0k.A0Q) {
                                            messengerApprovalMode = MessengerApprovalMode.A03;
                                        } else {
                                            messengerApprovalMode = MessengerApprovalMode.A04;
                                        }
                                        jvi.A00((CommunityChannelPrivacyType) null, messengerApprovalMode, threadSummary9, immutableList, lA0g, l11, strA04, str2113, strA15, strA12, str2, str2114, str2115, str2116, str2117, str);
                                        return;
                                    }
                                    csz.A0x("channelEditingOperationInterface");
                                }
                            }
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 8:
                csz.A0q(view, 0);
                19p r11 = (19p) 195.A02(81927);
                ChannelJoiningBottomSheetDialogFragment channelJoiningBottomSheetDialogFragment = (ChannelJoiningBottomSheetDialogFragment) this.A00;
                FbUserSession fbUserSessionA0K = r11.A0K(channelJoiningBottomSheetDialogFragment);
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                K3q k3qA0k2 = Fv7.A0k();
                FbUserSession fbUserSessionA0K2 = ((19p) 195.A02(81927)).A0K(channelJoiningBottomSheetDialogFragment);
                ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel3 = channelJoiningBottomSheetDialogFragment.A00;
                if (channelJoiningBottomSheetModel3 == null) {
                    csz.A0x("model");
                } else {
                    int iIntValue = ChannelJoiningBottomSheetDialogFragment.A05(fbUserSessionA0K2, channelJoiningBottomSheetModel3).intValue();
                    if (iIntValue == 1) {
                        mapA03 = 39C.A03("member_join_request_enabled", "1");
                        str5 = "request_to_participate";
                        str6 = "request_to_participate_bottom_sheet";
                        str7 = "request_to_participate_button";
                    } else if (iIntValue == 3) {
                        mapA03 = null;
                        str5 = "cancel_chat_join_request";
                        str6 = "chat_join_sheet";
                        str7 = "cancel_request_button";
                    } else {
                        channelJoiningBottomSheetModel = channelJoiningBottomSheetDialogFragment.A00;
                        if (channelJoiningBottomSheetModel == null) {
                            csz.A0x("model");
                        } else {
                            numA05 = ChannelJoiningBottomSheetDialogFragment.A05(fbUserSessionA0K, channelJoiningBottomSheetModel);
                            num = 0Rv.A0N;
                            k4e = (K4e) 19I.A0F(channelJoiningBottomSheetDialogFragment.A03);
                            if (numA05 != num) {
                                threadSummary4 = channelJoiningBottomSheetDialogFragment.A02;
                                if (threadSummary4 == null) {
                                    csz.A0x("threadSummary");
                                } else {
                                    contextRequireContext2 = channelJoiningBottomSheetDialogFragment.requireContext();
                                    parentFragmentManager = channelJoiningBottomSheetDialogFragment.getParentFragmentManager();
                                    viewLifecycleOwner = channelJoiningBottomSheetDialogFragment.getViewLifecycleOwner();
                                    channelJoiningBottomSheetModel2 = channelJoiningBottomSheetDialogFragment.A00;
                                    if (channelJoiningBottomSheetModel2 == null) {
                                        K4e.A00(contextRequireContext2, parentFragmentManager, viewLifecycleOwner, 2zL.A17, fbUserSessionA0K, k4e, JEu.A05, threadSummary4, channelJoiningBottomSheetModel2.A02, (String) null, HqS.A03(channelJoiningBottomSheetDialogFragment, 23), (Function1) null, KmF.A02(channelJoiningBottomSheetDialogFragment, 16), channelJoiningBottomSheetModel2.A09);
                                        return;
                                    }
                                    csz.A0x("model");
                                }
                            } else {
                                threadSummary3 = channelJoiningBottomSheetDialogFragment.A02;
                                if (threadSummary3 == null) {
                                    Context contextRequireContext3 = channelJoiningBottomSheetDialogFragment.requireContext();
                                    0YG parentFragmentManager2 = channelJoiningBottomSheetDialogFragment.getParentFragmentManager();
                                    K5A k5a = (K5A) 1DJ.A06(fbUserSessionA0K, 115764);
                                    long j6 = threadSummary3.A0e.A04;
                                    MailboxFeature mailboxFeatureA0r3 = HqC.A0r(k5a.A05);
                                    5He r12 = 18k.A0a(mailboxFeatureA0r3, 0);
                                    MailboxFutureImpl mailboxFutureImplA08 = 390.A03(r12);
                                    18m.A15(mailboxFutureImplA08, r12, new HuI(7, j6, mailboxFeatureA0r3, mailboxFutureImplA08), false);
                                    String string = contextRequireContext3.getString(2132024564);
                                    obj = null;
                                    K4e.A01(parentFragmentManager2, k4e, (JEu) null);
                                    18w r13 = new 18w(contextRequireContext3, 82039);
                                    listIteratorA0s = HqE.A0s(parentFragmentManager2);
                                    while (listIteratorA0s.hasPrevious()) {
                                        objPrevious = listIteratorA0s.previous();
                                        if (((Fragment) objPrevious).mView != null) {
                                            obj = objPrevious;
                                            fragment2 = (Fragment) obj;
                                            if (fragment2 != null || (activity3 = fragment2.getActivity()) == null) {
                                                return;
                                            }
                                            7lk r15 = (7lk) r13.get();
                                            View viewA04 = HqA.A04(activity3);
                                            csz.A0a(viewA04);
                                            r15.A05(viewA04, ANS.A0W(k4e.A01), string);
                                            return;
                                        }
                                    }
                                    fragment2 = (Fragment) obj;
                                    if (fragment2 != null) {
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                csz.A0x("threadSummary");
                            }
                        }
                    }
                    k3qA0k2.A03(fbUserSessionA0K2, ChannelJoiningBottomSheetDialogFragment.A03(channelJoiningBottomSheetDialogFragment, str5, str6, str7, mapA03));
                    channelJoiningBottomSheetModel = channelJoiningBottomSheetDialogFragment.A00;
                    if (channelJoiningBottomSheetModel == null) {
                        csz.A0x("model");
                    } else {
                        numA05 = ChannelJoiningBottomSheetDialogFragment.A05(fbUserSessionA0K, channelJoiningBottomSheetModel);
                        num = 0Rv.A0N;
                        k4e = (K4e) 19I.A0F(channelJoiningBottomSheetDialogFragment.A03);
                        if (numA05 != num) {
                            threadSummary4 = channelJoiningBottomSheetDialogFragment.A02;
                            if (threadSummary4 == null) {
                                csz.A0x("threadSummary");
                            } else {
                                contextRequireContext2 = channelJoiningBottomSheetDialogFragment.requireContext();
                                parentFragmentManager = channelJoiningBottomSheetDialogFragment.getParentFragmentManager();
                                viewLifecycleOwner = channelJoiningBottomSheetDialogFragment.getViewLifecycleOwner();
                                channelJoiningBottomSheetModel2 = channelJoiningBottomSheetDialogFragment.A00;
                                if (channelJoiningBottomSheetModel2 == null) {
                                    K4e.A00(contextRequireContext2, parentFragmentManager, viewLifecycleOwner, 2zL.A17, fbUserSessionA0K, k4e, JEu.A05, threadSummary4, channelJoiningBottomSheetModel2.A02, (String) null, HqS.A03(channelJoiningBottomSheetDialogFragment, 23), (Function1) null, KmF.A02(channelJoiningBottomSheetDialogFragment, 16), channelJoiningBottomSheetModel2.A09);
                                    return;
                                }
                                csz.A0x("model");
                            }
                        } else {
                            threadSummary3 = channelJoiningBottomSheetDialogFragment.A02;
                            if (threadSummary3 == null) {
                                Context contextRequireContext4 = channelJoiningBottomSheetDialogFragment.requireContext();
                                0YG parentFragmentManager3 = channelJoiningBottomSheetDialogFragment.getParentFragmentManager();
                                K5A k5a2 = (K5A) 1DJ.A06(fbUserSessionA0K, 115764);
                                long j7 = threadSummary3.A0e.A04;
                                MailboxFeature mailboxFeatureA0r4 = HqC.A0r(k5a2.A05);
                                5He r16 = 18k.A0a(mailboxFeatureA0r4, 0);
                                MailboxFutureImpl mailboxFutureImplA09 = 390.A03(r16);
                                18m.A15(mailboxFutureImplA09, r16, new HuI(7, j7, mailboxFeatureA0r4, mailboxFutureImplA09), false);
                                String string2 = contextRequireContext4.getString(2132024564);
                                obj = null;
                                K4e.A01(parentFragmentManager3, k4e, (JEu) null);
                                18w r17 = new 18w(contextRequireContext4, 82039);
                                listIteratorA0s = HqE.A0s(parentFragmentManager3);
                                while (listIteratorA0s.hasPrevious()) {
                                    objPrevious = listIteratorA0s.previous();
                                    if (((Fragment) objPrevious).mView != null) {
                                        obj = objPrevious;
                                        fragment2 = (Fragment) obj;
                                        if (fragment2 != null) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                fragment2 = (Fragment) obj;
                                if (fragment2 != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            csz.A0x("threadSummary");
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 9:
                I17 i17 = ((Iv8) this.A00).A02.A00;
                K5L k5l = i17.A04;
                if (k5l == null) {
                    csz.A0x("communityCreationViewData");
                } else {
                    2zL r18 = i17.A00;
                    if (r18 == null) {
                        csz.A0x("creationFlowEntrypoint");
                    } else {
                        CommunityCreationState communityCreationStateA00 = K5L.A00(k5l);
                        if (communityCreationStateA00 != null) {
                            K5L.A02(CommunityCreationState.A00(r18, communityCreationStateA00, (CommunityCreationStatus) null, (MediaResource) null, (Integer) null, (Long) null, (Long) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, 49151, false), k5l);
                        }
                        K5L k5l2 = i17.A04;
                        if (k5l2 == null) {
                            csz.A0x("communityCreationViewData");
                        } else {
                            FbUserSession fbUserSession5 = i17.A01;
                            if (fbUserSession5 == null) {
                                csz.A0x("fbUserSession");
                            } else {
                                K3q k3qA0k3 = Fv7.A0k();
                                CommunityCreationState communityCreationStateA01 = K5L.A00(k5l2);
                                k3qA0k3.A03(fbUserSession5, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, (String) null, (String) null, (String) null, (String) null, "community_create_button", "community_creation_sheet_guided", "render_first_chat_creation_sheet", "community_creation_sheet_guided", (String) null, (java.util.Map) null));
                                if (communityCreationStateA01 != null) {
                                    List list3 = communityCreationStateA01.A0D;
                                    if (list3 != null) {
                                        ArrayList arrayListA0z2 = 001.A0z();
                                        for (Object obj4 : list3) {
                                            if (((ChatTemplate) obj4).A05) {
                                                arrayListA0z2.add(obj4);
                                            }
                                        }
                                        arrayListA02 = 39B.A02(arrayListA0z2);
                                        Iterator it2 = arrayListA0z2.iterator();
                                        while (it2.hasNext()) {
                                            18l.A1U(arrayListA02, ((ChatTemplate) it2.next()).A00);
                                        }
                                    } else {
                                        arrayListA02 = null;
                                    }
                                    Long l12 = communityCreationStateA01.A07;
                                    if (l12 != null) {
                                        l = l12.longValue() != 0 ? l12 : null;
                                    }
                                    K1w k1w = k5l2.A03;
                                    String str31 = communityCreationStateA01.A09;
                                    String str32 = communityCreationStateA01.A08;
                                    Integer num2 = communityCreationStateA01.A03;
                                    String strA05 = num2 != null ? bGK.A01(num2) : null;
                                    QJa qJa = communityCreationStateA01.A0E;
                                    if (qJa == null) {
                                        qJa = QJa.A00;
                                    }
                                    if (arrayListA02 == null) {
                                        arrayListA02 = QJa.A00;
                                    }
                                    k1w.A03(communityCreationStateA01.A00, (Long) null, l, str31, str32, strA05, qJa, arrayListA02, QJa.A00, communityCreationStateA01.A0F, false);
                                    k1w.A04.observeForever(k5l2.A01);
                                }
                                K5L k5l3 = i17.A04;
                                if (k5l3 == null) {
                                    csz.A0x("communityCreationViewData");
                                } else {
                                    CommunityCreationState communityCreationStateA02 = K5L.A00(k5l3);
                                    String strA0j3 = "";
                                    if (communityCreationStateA02 != null && (list = communityCreationStateA02.A0D) != null) {
                                        for (ChatTemplate chatTemplate : list) {
                                            if (chatTemplate.A05) {
                                                int length = strA0j3.length();
                                                long j8 = chatTemplate.A00;
                                                strA0j3 = 001.A0j(length > 0 ? 0SF.A0W(",", j8) : String.valueOf(j8), 18m.A0m(strA0j3));
                                            }
                                        }
                                    }
                                    K3q k3qA0W = HqC.A0W(i17.A08);
                                    FbUserSession fbUserSession6 = i17.A01;
                                    if (fbUserSession6 == null) {
                                        csz.A0x("fbUserSession");
                                    } else {
                                        2zL r19 = i17.A00;
                                        if (r19 == null) {
                                            csz.A0x("creationFlowEntrypoint");
                                        } else {
                                            K5L k5l4 = i17.A04;
                                            if (k5l4 == null) {
                                                csz.A0x("communityCreationViewData");
                                            } else {
                                                CommunityCreationState communityCreationStateA03 = K5L.A00(k5l4);
                                                02y r20 = 02y.A00("uploaded_community_image", (communityCreationStateA03 != null ? communityCreationStateA03.A02 : null) != null ? "1" : "0");
                                                02y r21 = 02y.A00("first_chats", strA0j3);
                                                K5L k5l5 = i17.A04;
                                                if (k5l5 != null) {
                                                    CommunityCreationState communityCreationStateA04 = K5L.A00(k5l5);
                                                    k3qA0W.A03(fbUserSession6, new CommunityMessagingLoggerModel((JHL) null, r19, (String) null, (String) null, (String) null, (String) null, "create_community_button", "community_creation_chat_bundle", "create_community", "community_creation_sheet_guided", (String) null, ANT.A0q("privacy_type", (communityCreationStateA04 == null || communityCreationStateA04.A0F) ? "2" : "1", r20, r21)));
                                                    return;
                                                }
                                                csz.A0x("communityCreationViewData");
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 10:
                I0g i0g = ((IxH) this.A00).A03.A00;
                if (i0g.A07 != null) {
                    FbUserSession fbUserSession7 = i0g.A02;
                    if (fbUserSession7 == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        MailboxFeature mailboxFeatureA0W = HqA.A0W(fbUserSession7, 65579);
                        if (!4HW.A12(i0g.A0A).equals(i0g.A0D) && 4HW.A12(i0g.A0A).length() > 0) {
                            I0g.A05(i0g, "community_name_text_box");
                            Long l13 = i0g.A07;
                            if (l13 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            long jLongValue4 = l13.longValue();
                            String strA16 = 4HW.A12(i0g.A0A);
                            5He r22 = mailboxFeatureA0W.mMailboxApiHandleMetaProvider.Amp(0);
                            MailboxFutureImpl mailboxFutureImplA010 = 390.A03(r22);
                            18m.A15(mailboxFutureImplA010, r22, new HvE(mailboxFeatureA0W, mailboxFutureImplA010, strA16, 4, jLongValue4), false);
                        }
                        if (!4HW.A12(i0g.A09).equals(i0g.A0C) && 4HW.A12(i0g.A0A).length() > 0) {
                            I0g.A05(i0g, "community_description_text_box");
                            Long l14 = i0g.A07;
                            if (l14 == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            long jLongValue5 = l14.longValue();
                            String strA17 = 4HW.A12(i0g.A09);
                            5He r23 = mailboxFeatureA0W.mMailboxApiHandleMetaProvider.Amp(0);
                            MailboxFutureImpl mailboxFutureImplA011 = 390.A03(r23);
                            18m.A15(mailboxFutureImplA011, r23, new HvE(mailboxFeatureA0W, mailboxFutureImplA011, strA17, 3, jLongValue5), false);
                        }
                        if ((!csz.areEqual(i0g.A06, i0g.A05)) && (bool = i0g.A05) != null) {
                            boolean zBooleanValue = bool.booleanValue();
                            K3q k3qA0W2 = HqC.A0W(i0g.A0I);
                            FbUserSession fbUserSession8 = i0g.A02;
                            if (zBooleanValue) {
                                if (fbUserSession8 == null) {
                                    csz.A0x("fbUserSession");
                                } else {
                                    k3qA0W2.A03(fbUserSession8, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(i0g.A07), (String) null, (String) null, (String) null, (String) null, "community_edit_sheet", "pin_community_intro_from_toggle", (String) null, (String) null, (java.util.Map) null));
                                    190.A03(100056);
                                    i0g.requireContext();
                                    Long l15 = i0g.A07;
                                    JED jed = JED.A02;
                                    FbUserSession fbUserSession9 = i0g.A02;
                                    if (fbUserSession9 == null) {
                                        csz.A0x("fbUserSession");
                                    } else {
                                        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                                        graphQlQueryParamSetA0Q.A06("community_id", String.valueOf(l15));
                                        graphQlQueryParamSetA0Q.A03("pin_for_everyone");
                                        String string3 = jed.toString();
                                        csz.A0q(string3, 0);
                                        graphQlQueryParamSetA0Q.A06("task_type", string3);
                                        7Bu.A0z(graphQlQueryParamSetA0Q, new 1cl(ISg.class, "CommunityPinOnboardingTask", (String) null, (String) null, "fbandroid", C0497Khs.A00, -1254715003, 0, 4088011434L, 4088011434L, false), fbUserSession9);
                                    }
                                }
                            } else if (fbUserSession8 == null) {
                                csz.A0x("fbUserSession");
                            } else {
                                k3qA0W2.A03(fbUserSession8, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(i0g.A07), (String) null, (String) null, (String) null, (String) null, "community_edit_sheet", "unpin_community_intro_from_toggle", (String) null, (String) null, (java.util.Map) null));
                                190.A03(100055);
                                i0g.requireContext();
                                Long l16 = i0g.A07;
                                JED jed2 = JED.A02;
                                FbUserSession fbUserSession10 = i0g.A02;
                                if (fbUserSession10 == null) {
                                    csz.A0x("fbUserSession");
                                } else {
                                    H94.A00(fbUserSession10, jed2, l16, true);
                                }
                            }
                        }
                    }
                    throw 0S4.createAndThrow();
                }
                I0g.A03(i0g);
                return;
            case 11:
                I12 i12 = ((Ivm) this.A00).A01;
                K3q k3qA0W3 = HqC.A0W(i12.A07);
                FbUserSession fbUserSession11 = i12.A00;
                if (fbUserSession11 == null) {
                    csz.A0x("fbUserSession");
                } else {
                    k3qA0W3.A03(fbUserSession11, new CommunityMessagingLoggerModel((JHL) null, Jwe.A01(i12.A04), (String) null, (String) null, (String) null, (String) null, 18j.A00(359), "community_creation_community_category", "render_community_creation_sheet_guided", "community_creation_nux_interstitial", (String) null, 39C.A03("community_topics", 39B.A01(", ", i12.A06))));
                    if (i12.A00 == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        5KX r24 = i12.A01;
                        if (r24 != null) {
                            I0m.A01(r24, i12.A03, Fv5.A0v(i12.requireArguments(), "community_creation_template_upgraded_from_group_thread_id"), i12.requireArguments().getString("community_creation_template_entry_point"), i12.A06);
                            return;
                        }
                        Fv3.A1C();
                    }
                }
                throw 0S4.createAndThrow();
            case 12:
                I0v i0v = ((Ivn) this.A00).A01;
                i0v.A0A = true;
                K3q k3qA0W4 = HqC.A0W(i0v.A0D);
                FbUserSession fbUserSession12 = i0v.A00;
                if (fbUserSession12 == null) {
                    csz.A0x("fbUserSession");
                } else {
                    k3qA0W4.A03(fbUserSession12, new CommunityMessagingLoggerModel(JHL.A0C, Jwe.A01(i0v.A06), (String) null, (String) null, (String) null, (String) null, 18j.A00(462), "community_creation_message_group_chat", fv3.A00(6), (String) null, (String) null, (java.util.Map) null));
                    PfV pfV = new PfV(i0v.A04, i0v.A07, i0v.A05, (String) null, (String) null, (String) null, true);
                    ThreadKey threadKey6 = i0v.A01;
                    if (threadKey6 == null) {
                        return;
                    }
                    6iR r110 = (6iR) 190.A03(115465);
                    Context contextRequireContext5 = i0v.requireContext();
                    FbUserSession fbUserSession13 = i0v.A00;
                    if (fbUserSession13 != null) {
                        List listSingletonList = Collections.singletonList(threadKey6);
                        String str33 = i0v.A09;
                        String str34 = i0v.A08;
                        if (str34 == null) {
                            str34 = "";
                        }
                        r110.A01(contextRequireContext5, fbUserSession13, new Jgo(i0v), pfV, str33, str34, (String) null, listSingletonList, 18n.A05(i0v.A03), true, true, true);
                        I0v.A01(i0v);
                        return;
                    }
                    csz.A0x("fbUserSession");
                }
                throw 0S4.createAndThrow();
            case 13:
                IzF izF = (IzF) this.A00;
                if (izF.A08) {
                    I13 i13 = izF.A03.A00;
                    Jgr jgr = (Jgr) 19I.A0F(i13.A0E);
                    FbUserSession fbUserSession14 = i13.A03;
                    if (fbUserSession14 == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        ImmutableList<CommunityItem> immutableList6 = i13.A05;
                        ImmutableList<CommunityItem> immutableList7 = i13.A06;
                        18n.A1A(immutableList6, immutableList7);
                        ArrayList arrayListA0z3 = 001.A0z();
                        ArrayList arrayListA0z4 = 001.A0z();
                        ArrayList arrayListA0z5 = 001.A0z();
                        ArrayList arrayListA0z6 = 001.A0z();
                        LinkedHashSet linkedHashSetA18 = 4HW.A18();
                        for (CommunityItem communityItem : immutableList7) {
                            if (communityItem.A00) {
                                linkedHashSetA18.add(communityItem.A02.A01);
                            }
                        }
                        for (CommunityItem communityItem2 : immutableList6) {
                            boolean z9 = communityItem2.A00;
                            String str35 = communityItem2.A02.A01;
                            if (z9) {
                                arrayListA0z4.add(str35);
                                if (!linkedHashSetA18.contains(str35)) {
                                    arrayListA0z6.add(str35);
                                }
                            } else {
                                arrayListA0z3.add(str35);
                                if (linkedHashSetA18.contains(str35)) {
                                    arrayListA0z5.add(str35);
                                }
                            }
                        }
                        HqC.A0W(jgr.A00).A03(fbUserSession14, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, (String) null, (String) null, (String) null, (String) null, "ia_inbox", "messenger", "manage_communities_submit", (String) null, (String) null, 7Bt.A15("removed", QJb.A15(",", "", "", arrayListA0z6, HqP.A01(45)), 02y.A00("isVisible", QJb.A15(",", "", "", arrayListA0z3, HqP.A01(42))), 02y.A00("isHidden", QJb.A15(",", "", "", arrayListA0z4, HqP.A01(43))), 02y.A00("added", QJb.A15(",", "", "", arrayListA0z5, HqP.A01(44))))));
                        ArrayList arrayListA0z7 = 001.A0z();
                        for (CommunityItem communityItem3 : i13.A05) {
                            ImmutableMap.Builder builder2 = new ImmutableMap.Builder();
                            builder2.put("community_id", Long.valueOf(communityItem3.A02.A00));
                            builder2.put("is_hidden", Boolean.valueOf(communityItem3.A00));
                            ImmutableMap immutableMapBuild = builder2.build();
                            csz.A0a(immutableMapBuild);
                            arrayListA0z7.add(immutableMapBuild);
                        }
                        FbUserSession fbUserSession15 = i13.A03;
                        if (fbUserSession15 != null) {
                            ((30y) 1DJ.A06(fbUserSession15, 65579)).A0I(ImmutableList.copyOf(arrayListA0z7));
                            I13.A01(i13);
                            return;
                        }
                        csz.A0x("fbUserSession");
                    }
                    throw 0S4.createAndThrow();
                }
                return;
            case 14:
                function0 = ((IxJ) this.A00).A09;
                function0.invoke();
                return;
            case 15:
                csz.A0n(view);
                ((IxK) this.A00).A06.invoke(view);
                return;
            case 16:
                J3j j3j = (J3j) this.A00;
                5KX r25 = j3j.A01;
                if (r25 == null) {
                    csz.A0x("contentViewManager");
                } else {
                    if (!r25.E4M()) {
                        return;
                    }
                    if (j3j.A00 == null) {
                        18k.A1I();
                    } else {
                        5KX r26 = j3j.A01;
                        if (r26 != null) {
                            HqA.A16(new I0b(), r26, "HiddenContactListSearchFragment");
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                }
                throw 0S4.createAndThrow();
            case 17:
                csz.A0n(view);
                ANR.A1M(this.A00, view);
                return;
            case 18:
                csz.A0n(view);
                ANR.A1M(this.A00, view);
                return;
            case 19:
                csz.A0q(view, 0);
                DeletionFlowFragment deletionFlowFragment = (DeletionFlowFragment) this.A00;
                if (deletionFlowFragment.getContext() == null || (r3 = deletionFlowFragment.A06) == null) {
                    return;
                }
                JhW jhW = (JhW) 19I.A0F(deletionFlowFragment.A09);
                if (deletionFlowFragment.A02 == null) {
                    18k.A1I();
                } else {
                    MigColorScheme migColorScheme = deletionFlowFragment.A07;
                    if (migColorScheme != null) {
                        boolean zA1t = r3.A1t();
                        JhX jhX = deletionFlowFragment.A05;
                        int i2 = 1;
                        19I.A0H(jhW.A00);
                        T7o t7oA00 = UtS.A00(view, migColorScheme, 5);
                        ((XOG) t7oA00).A01 = new KBC(jhX, 2);
                        Xv3 xv3 = ((XOG) t7oA00).A04;
                        int i3 = 2132025789;
                        if (!zA1t) {
                            i2 = 0;
                            i3 = 2132025786;
                        }
                        xv3.add(0, i2, 0, i3);
                        t7oA00.A01();
                        return;
                    }
                    Fv3.A1B();
                }
                throw 0S4.createAndThrow();
            case 20:
                csz.A0n(view);
                ((IxM) this.A00).A01.onClick(view);
                return;
            case 21:
                SelectMessagesFragment selectMessagesFragment = ((Jhc) this.A00).A00;
                J1Q j1q = selectMessagesFragment.A02;
                if (j1q == null) {
                    Fv3.A19();
                } else {
                    FbUserSession fbUserSession16 = selectMessagesFragment.A00;
                    if (fbUserSession16 != null) {
                        String str36 = j1q.A07;
                        Parcelable parcelable = j1q.A01;
                        if (((Htn) j1q).A00 != null && str36 != null) {
                            SelectMessagesFragment selectMessagesFragment2 = (SelectMessagesFragment) j1q.A0j();
                            ImmutableList immutableListCopyOf = ImmutableList.copyOf(j1q.A08);
                            Jhi jhi = selectMessagesFragment2.A04;
                            if (parcelable != null && jhi != null) {
                                ArrayList<String> arrayListA11 = 001.A11(immutableListCopyOf);
                                Bundle bundleA06 = 001.A06();
                                bundleA06.putParcelable("frx_params_key", parcelable);
                                bundleA06.putStringArrayList("selected_message_ids_params_key", arrayListA11);
                                bundleA06.putString("prompt_token_id_key", str36);
                                bundleA06.putParcelable("frx_params_key", parcelable);
                                Fragment fragment3 = ((Fragment) selectMessagesFragment2).mParentFragment;
                                if (fragment3 == null || (fragment = fragment3.mParentFragment) == null) {
                                    ctF = new CtF();
                                    ctF.A02 = -1;
                                    ctF.A01 = -1;
                                    ctF.A00 = -1;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    ctF = CtF.A00(fragment);
                                }
                                ctF.A01(bundleA06);
                                ReviewSelectedMessagesFragment reviewSelectedMessagesFragment = new ReviewSelectedMessagesFragment();
                                reviewSelectedMessagesFragment.setArguments(bundleA06);
                                reviewSelectedMessagesFragment.A04 = jhi;
                                reviewSelectedMessagesFragment.A1L(selectMessagesFragment2.getParentFragmentManager(), 03I.A00(reviewSelectedMessagesFragment.getClass()));
                            }
                        }
                        CiC ciC = j1q.A02;
                        if (parcelable == null || (threadKey4 = ((FRXParams) parcelable).A05) == null || ciC == null) {
                            return;
                        }
                        List list4 = j1q.A08;
                        Message messageA04 = new P9L(ciC.A01, threadKey4, list4).A00().A04();
                        if (messageA04 != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - messageA04.A08;
                            K67 k67 = (K67) 190.A03(116152);
                            AOx aOx = ((FRXParams) parcelable).A01;
                            csz.A0a(aOx);
                            String str37 = j1q.A06;
                            long size = list4.size();
                            double d = jCurrentTimeMillis;
                            AOv aOv = ((FRXParams) parcelable).A0A;
                            csz.A0a(aOv);
                            0K2 r27 = 1Nf.A00(fbUserSession16).A5Z(18j.A00(2143));
                            if (r27.isSampled()) {
                                K3Z.A00(r27, fbUserSession16, k67);
                                r27.A8Y("selected_message_count", Long.valueOf(size));
                                r27.A9w("thread_type", K0A.A00(fbUserSession16, aOx, threadKey4));
                                r27.A7i("time_to_report", Double.valueOf(d));
                                r27.A8Y("thread_id", K67.A01(threadKey4));
                                K67.A06(r27, fbUserSession16, threadKey4, aOv, str37);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    18k.A1I();
                }
                throw 0S4.createAndThrow();
            case 22:
                gfM = (GfM) this.A00;
                FbUserSession fbUserSessionA0E = Fv8.A0E(gfM);
                GDi gDi = gfM.A00;
                if (gDi != null) {
                    19I.A0H(gfM.A01);
                    if (GfM.A01(fbUserSessionA0E, gDi, 18k.A09(18l.A0M(fbUserSessionA0E), 72626342197267179L))) {
                        2dt r28 = (2dt) 1DJ.A06(fbUserSessionA0E, 114898);
                        GDi gDiA02 = r28.A02();
                        if (!r28.A04() || !gDi.equals(r28.A02())) {
                            5jn r29 = 2dt.A00(r28).edit();
                            String str38 = r28.A00.A00;
                            1Dn r30 = 2Lv.A00;
                            csz.A0n(str38);
                            1Dn r31 = 2Lv.A00;
                            5jn r32 = r29.putBoolean(1Dn.A05(r31, "enabled", str38), gDi.A03);
                            r32.FOt(1Dn.A05(r31, "start_minute", str38), gDi.A01);
                            r32.FOt(1Dn.A05(r31, "end_minute", str38), gDi.A00);
                            r32.FOt(1Dn.A05(r31, "days", str38), GrV.A00(gDi.A02));
                            r32.FU8(1Dn.A05(r31, 18j.A00(978), str38));
                            r32.commit();
                        }
                        7pW r33 = (7pW) 1DJ.A06(fbUserSessionA0E, 99052);
                        String id = TimeZone.getDefault().getID();
                        csz.A0a(id);
                        7pW.A00(r33, id, 18k.A0E(19I.A00(r33.A01)));
                        HAe hAe = gfM.A02;
                        boolean z10 = gDiA02.A03;
                        boolean z11 = gDi.A03;
                        if (z10 != z11 && 18k.A1Y(19I.A09(hAe.A00), 72341079059734473L)) {
                            Jt1 jt1 = (Jt1) 19I.A0F(hAe.A01);
                            JSONObject jSONObject = new JSONObject();
                            List list5 = HAe.A02;
                            ArrayList arrayListA0z8 = 001.A0z();
                            for (Object obj5 : list5) {
                                if (gDi.A02.contains(obj5)) {
                                    arrayListA0z8.add(obj5);
                                }
                            }
                            ArrayList arrayListA03 = 39B.A02(arrayListA0z8);
                            Iterator it3 = arrayListA0z8.iterator();
                            while (it3.hasNext()) {
                                arrayListA03.add(((GrV) it3.next()).name());
                            }
                            jt1.A00(39L, z11, 18k.A0w(jSONObject.put("days", new JSONArray((Collection) arrayListA03)).put("end_minute", gDi.A00).put("start_minute", gDi.A01)));
                        }
                        if (z11 && (activity2 = gfM.getActivity()) != null) {
                            activity2.setResult(-1);
                        }
                        activity = gfM.getActivity();
                        if (activity != null) {
                            activity.finish();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 23:
                function0 = ((Ivy) this.A00).A03;
                function0.invoke();
                return;
            case 24:
                function0 = ((Ivy) this.A00).A02;
                function0.invoke();
                return;
            case 25:
                TASEntrypointButton tASEntrypointButton = (TASEntrypointButton) this.A00;
                HvB hvB = (HvB) 19I.A0F(tASEntrypointButton.A04);
                FbUserSession fbUserSession17 = tASEntrypointButton.A02;
                ThreadKey threadKey7 = tASEntrypointButton.A06;
                HvB.A00(6Iv.A01, HvC.A01, fbUserSession17, hvB, HqA.A0j(threadKey7), 4HW.A11(threadKey7));
                ((4ct) 19I.A0F(tASEntrypointButton.A03)).A00(tASEntrypointButton.A00, tASEntrypointButton.A01, fbUserSession17, threadKey7, "chat_header");
                return;
            case 26:
                InterfaceC0745Kow interfaceC0745Kow = (InterfaceC0745Kow) this.A00;
                if (interfaceC0745Kow != null) {
                    interfaceC0745Kow.Ees();
                    return;
                }
                return;
            case 27:
                function0 = ((Ixc) this.A00).A08;
                function0.invoke();
                return;
            case 28:
                ActiveStatusPauseBottomSheetDialog activeStatusPauseBottomSheetDialog = (ActiveStatusPauseBottomSheetDialog) this.A00;
                Gq9 gq11 = MigBottomSheetDialogFragment.A00;
                FragmentActivity activity4 = activeStatusPauseBottomSheetDialog.getActivity();
                View viewA05 = activity4 != null ? HqA.A04(activity4) : null;
                activeStatusPauseBottomSheetDialog.A1O();
                ImmutableList immutableList8 = activeStatusPauseBottomSheetDialog.A02;
                if (immutableList8 == null) {
                    csz.A0x("pauseDialogOptionsData");
                } else {
                    InterfaceC0746Kox interfaceC0746Kox = (InterfaceC0746Kox) 18l.A0e(immutableList8, activeStatusPauseBottomSheetDialog.A00);
                    Integer numCTz = interfaceC0746Kox.CTz();
                    if (numCTz == 0Rv.A01) {
                        InterfaceC1596L6l interfaceC1596L6l = (InterfaceC1596L6l) interfaceC0746Kox;
                        0MK r34 = activeStatusPauseBottomSheetDialog.A06.A00;
                        long jDIU = interfaceC1596L6l.DIU((JrV) r34.get());
                        ActiveStatusPauseBottomSheetDialog.A05(activeStatusPauseBottomSheetDialog, jDIU);
                        if (viewA05 != null) {
                            ActiveStatusPauseBottomSheetDialog.A03(viewA05, activeStatusPauseBottomSheetDialog, Long.valueOf(jDIU));
                        }
                        19I.A0H(activeStatusPauseBottomSheetDialog.A05);
                        FbUserSession fbUserSession18 = ((BaseMigBottomSheetDialogFragment) activeStatusPauseBottomSheetDialog).fbUserSession;
                        String str39 = activeStatusPauseBottomSheetDialog.A03;
                        if (str39 != null) {
                            JzA.A00(fbUserSession18, Long.valueOf(interfaceC1596L6l.CZK((JrV) r34.get())), str39, activeStatusPauseBottomSheetDialog.A00);
                            return;
                        }
                        csz.A0x("paramValueForPauseOptions");
                    } else {
                        if (numCTz != 0Rv.A0C) {
                            return;
                        }
                        ActiveStatusPauseBottomSheetDialog.A05(activeStatusPauseBottomSheetDialog, 0L);
                        if (viewA05 != null) {
                            ActiveStatusPauseBottomSheetDialog.A03(viewA05, activeStatusPauseBottomSheetDialog, (Long) null);
                        }
                        19I.A0H(activeStatusPauseBottomSheetDialog.A05);
                        FbUserSession fbUserSession19 = ((BaseMigBottomSheetDialogFragment) activeStatusPauseBottomSheetDialog).fbUserSession;
                        String str40 = activeStatusPauseBottomSheetDialog.A03;
                        if (str40 != null) {
                            JzA.A00(fbUserSession19, (Long) null, str40, activeStatusPauseBottomSheetDialog.A00);
                            return;
                        }
                        csz.A0x("paramValueForPauseOptions");
                    }
                }
                throw 0S4.createAndThrow();
            case 29:
                function0 = ((Ivb) this.A00).A03;
                function0.invoke();
                return;
            case 30:
                ((IyE) this.A00).A02.F3I();
                return;
            case 31:
                function0 = ((IwY) this.A00).A05;
                function0.invoke();
                return;
            case 32:
                MessengerMePreferenceActivity messengerMePreferenceActivity = (MessengerMePreferenceActivity) this.A00;
                1j4 r35 = messengerMePreferenceActivity.A02;
                if (r35 != null) {
                    JpE jpE = QrCodeFragment.A0D;
                    if (messengerMePreferenceActivity.A01 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    jpE.A00(r35, "settings_top");
                    return;
                }
                return;
            case 33:
                FullScreenMediaViewFragment fullScreenMediaViewFragment = ((Jiu) this.A00).A00;
                Jtl jtl = fullScreenMediaViewFragment.A02;
                if (jtl == null) {
                    csz.A0x("mediaManagerLogger");
                } else if (fullScreenMediaViewFragment.A01 == null) {
                    18k.A1I();
                } else {
                    jtl.A01("MEDIA_MANAGER_DELETE_CLICK", "SURFACE", "SINGLE_MEDIA_VIEW");
                    Context contextA0B = HqD.A0B(fullScreenMediaViewFragment);
                    MigColorScheme migColorScheme2 = fullScreenMediaViewFragment.A05;
                    if (migColorScheme2 != null) {
                        HvU hvU = new HvU(contextA0B, migColorScheme2);
                        HqB.A0q(7Bs.A0A(fullScreenMediaViewFragment), hvU, 2132028174);
                        hvU.A0C(fullScreenMediaViewFragment.getString(2132028173));
                        K8A.A02(hvU, fullScreenMediaViewFragment.getString(2132028164), fullScreenMediaViewFragment, 81);
                        hvU.A0I(K8A.A00(fullScreenMediaViewFragment, 82), fullScreenMediaViewFragment.getString(2132028167));
                        hvU.A0E();
                        return;
                    }
                    Fv3.A1B();
                }
                throw 0S4.createAndThrow();
            case 34:
                FullScreenMediaViewFragment fullScreenMediaViewFragment2 = ((Jiu) this.A00).A00;
                MediaItem mediaItem = fullScreenMediaViewFragment2.A03;
                if (mediaItem != null) {
                    K42 k42 = fullScreenMediaViewFragment2.A04;
                    if (k42 == null) {
                        Fv3.A17();
                        throw 0S4.createAndThrow();
                    }
                    Context contextRequireContext6 = fullScreenMediaViewFragment2.requireContext();
                    K42.A00(k42).A01("MEDIA_MANAGER_SAVE_CLICK", "SURFACE", "SINGLE_MEDIA_VIEW");
                    K42.A01(contextRequireContext6, k42, Collections.singletonList(mediaItem));
                    return;
                }
                return;
            case 35:
                I0A i0a = ((Iw9) this.A00).A03.A00;
                Jtl jtl2 = i0a.A01;
                if (jtl2 == null) {
                    csz.A0x("mediaManagerLogger");
                } else if (i0a.A00 == null) {
                    18k.A1I();
                } else {
                    jtl2.A01("MEDIA_MANAGER_SAVE_CLICK", "SURFACE", "MEDIA_GALLERY");
                    K42 k43 = i0a.A02;
                    if (k43 != null) {
                        Context contextRequireContext7 = i0a.requireContext();
                        K42.A00(k43).A01("MEDIA_MANAGER_SAVE_CLICK", "SURFACE", "MEDIA_GALLERY");
                        K42.A01(contextRequireContext7, k43, HqD.A0w(k43.A04));
                        return;
                    }
                    Fv3.A17();
                }
                throw 0S4.createAndThrow();
            case 36:
                I0A i0a2 = ((Iw9) this.A00).A03.A00;
                Jtl jtl3 = i0a2.A01;
                if (jtl3 == null) {
                    csz.A0x("mediaManagerLogger");
                } else if (i0a2.A00 == null) {
                    18k.A1I();
                } else {
                    jtl3.A01("MEDIA_MANAGER_DELETE_CLICK", "SURFACE", "MEDIA_GALLERY");
                    190.A03(82008);
                    K42 k44 = i0a2.A02;
                    if (k44 == null) {
                        Fv3.A17();
                    } else {
                        List list6 = (List) k44.A04.getValue();
                        int size2 = list6 != null ? list6.size() : 0;
                        Context contextRequireContext8 = i0a2.requireContext();
                        MigColorScheme migColorScheme3 = i0a2.A03;
                        if (migColorScheme3 != null) {
                            HvU hvU2 = new HvU(contextRequireContext8, migColorScheme3);
                            hvU2.A0O(4HX.A0i(7Bs.A0A(i0a2), size2, 2131886302));
                            hvU2.A0C(i0a2.getString(2132028166));
                            K8A.A02(hvU2, i0a2.getString(2132028164), i0a2, 83);
                            hvU2.A0I(K8A.A00(i0a2, 84), i0a2.getString(2132028167));
                            hvU2.A0E();
                            return;
                        }
                        Fv3.A1B();
                    }
                }
                throw 0S4.createAndThrow();
            case 37:
                1oU r36 = ((ThreadManagerSeeAllFragment) this.A00).A03;
                if (r36 != null) {
                    r36.A1m();
                    return;
                }
                return;
            case 38:
                1oU r37 = ((ThreadManagerSeeAllFragment) this.A00).A03;
                if (r37 != null) {
                    r37.A1n();
                    return;
                }
                return;
            case 39:
                csz.A0n(view);
                ((View.OnClickListener) this.A00).onClick(view);
                return;
            case 40:
                csz.A0n(view);
                Jo6 jo6 = (Jo6) this.A00;
                if (jo6.A06) {
                    jo6.A05.EkG(view);
                    return;
                }
                return;
            case 41:
                csz.A0n(view);
                ((Jo6) this.A00).A05.EkG(view);
                return;
            case 42:
                csz.A0n(view);
                J5r j5r = (J5r) this.A00;
                int i4 = 4zs.A00;
                View.OnClickListener onClickListener = j5r.A00;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 43:
                gfM = (09m) this.A00;
                gfM.A1P();
                activity = gfM.getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                ((Jtt) this.A00).A00();
                return;
            case 45:
            case 46:
            default:
                ((Jtt) this.A00).A01();
                return;
            case 47:
                csz.A0n(view);
                ((View.OnClickListener) this.A00).onClick(view);
                return;
            case 48:
                KCM kcm = ((I0d) this.A00).A02;
                if (kcm == null) {
                    Fv3.A19();
                    throw 0S4.createAndThrow();
                }
                I0d i0d = kcm.A0A;
                I0d.A01(i0d);
                FragmentActivity activity5 = i0d.getActivity();
                if (activity5 != null) {
                    Intent intentA0K = 18k.A0K(activity5, BlockPeoplePickerActivityV2.class);
                    intentA0K.putExtra("block_people_type", (Serializable) i0d.A01);
                    18l.A0Q().A09(activity5, intentA0K, 101);
                    return;
                }
                return;
            case 49:
                JzZ jzZ = ((I0G) this.A00).A02;
                if (jzZ == null) {
                    Fv3.A19();
                    throw 0S4.createAndThrow();
                }
                I0G i0g2 = jzZ.A09;
                if (i0g2 == null || !((5KX) i0g2.A05.getValue()).E4M()) {
                    return;
                }
                HqA.A16(new NsZ(), (5KX) i0g2.A05.getValue(), Nc0.A00(582));
                return;
            case 50:
                csz.A0q(view, 0);
                MessageRequestsHomeFragment messageRequestsHomeFragment = (MessageRequestsHomeFragment) this.A00;
                if (messageRequestsHomeFragment.getContext() != null) {
                    0MK r38 = messageRequestsHomeFragment.A0E.A00;
                    JmP jmP = (JmP) r38.get();
                    JjL jjL = messageRequestsHomeFragment.A0L;
                    csz.A0q(jjL, 0);
                    jmP.A00 = jjL;
                    1oU r39 = messageRequestsHomeFragment.A05;
                    if (r39 != null) {
                        JmP jmP2 = (JmP) r38.get();
                        if (messageRequestsHomeFragment.A01 == null) {
                            18k.A1I();
                        } else {
                            MigColorScheme migColorScheme4 = messageRequestsHomeFragment.A08;
                            if (migColorScheme4 != null) {
                                boolean zA1t2 = r39.A1t();
                                boolean zA1v = r39.A1v();
                                19I.A0H(jmP2.A02);
                                T7o t7oA01 = UtS.A00(view, migColorScheme4, 5);
                                ((XOG) t7oA01).A01 = jmP2.A01;
                                Xv3 xv4 = ((XOG) t7oA01).A04;
                                if (zA1v) {
                                    2Ub.A00();
                                }
                                int i5 = 2;
                                int i6 = 2132028729;
                                if (zA1t2) {
                                    i5 = 3;
                                    i6 = 2132028736;
                                }
                                xv4.add(0, i5, 0, i6);
                                t7oA01.A01();
                                return;
                            }
                            Fv3.A1B();
                        }
                        throw 0S4.createAndThrow();
                    }
                    return;
                }
                return;
            case 51:
                MessageRequestsHomeFragment.A04((MessageRequestsHomeFragment) this.A00);
                return;
            case 52:
                1oU r40 = ((MessageRequestsHomeFragment) this.A00).A05;
                if (r40 != null) {
                    r40.A1o();
                    return;
                }
                return;
            case 53:
                csz.A0n(view);
                190.A03(100006);
                MessageRequestsHomeFragment messageRequestsHomeFragment2 = (MessageRequestsHomeFragment) this.A00;
                MigColorScheme migColorScheme5 = messageRequestsHomeFragment2.A08;
                if (migColorScheme5 == null) {
                    Fv3.A1B();
                } else {
                    T7o t7oA02 = UtS.A00(view, migColorScheme5, 5);
                    FbUserSession fbUserSession20 = messageRequestsHomeFragment2.A01;
                    if (fbUserSession20 != null) {
                        1CW r41 = MessageRequestsHomeFragment.A02(messageRequestsHomeFragment2);
                        csz.A0n(fbUserSession20);
                        csz.A0o(r41);
                        AUX aux = new AUX();
                        HqA.A19(2lG.A1M, aux);
                        Ht3.A02(aux, fbUserSession20, r41);
                        KAE.A00(((XOG) t7oA02).A04.add(2132032859), messageRequestsHomeFragment2, 9);
                        t7oA02.A01();
                        return;
                    }
                    18k.A1I();
                }
                throw 0S4.createAndThrow();
            case 54:
                1oU r42 = ((MessageRequestsHomeFragment) this.A00).A05;
                if (r42 != null) {
                    r42.A1l();
                    return;
                }
                return;
            case 55:
                1oU r43 = ((MessageRequestsHomeFragment) this.A00).A05;
                if (r43 != null) {
                    r43.A1p();
                    return;
                }
                return;
            case 56:
                BulkDeleteBottomDialogFragment bulkDeleteBottomDialogFragment = ((Iwt) this.A00).A04.A00;
                bulkDeleteBottomDialogFragment.getParentFragmentManager().A1T(4HV.A00(338), Bundle.EMPTY);
                bulkDeleteBottomDialogFragment.A1O();
                return;
        }
    }
}
