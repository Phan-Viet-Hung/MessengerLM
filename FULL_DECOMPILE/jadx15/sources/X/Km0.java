package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Km0 extends Vuw implements Function1 {
    public final /* synthetic */ InterfaceC0805Kpv $aiChatsClickListener;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ InterfaceC0805Kpv $creatNewQuicksnapEntryPointClickListener;
    public final /* synthetic */ InterfaceC0805Kpv $createCommunityCallListener;
    public final /* synthetic */ InterfaceC0805Kpv $createMessagingAdClickListener;
    public final /* synthetic */ InterfaceC0805Kpv $createNewNoteEntryPointClickListener;
    public final /* synthetic */ InterfaceC0805Kpv $createNewStoryEntryPointClickListener;
    public final /* synthetic */ InterfaceC0805Kpv $createPublicBroadcastChatCallListener;
    public final /* synthetic */ String $currentQuery;
    public final /* synthetic */ Predicate $disabledUsersPredicate;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $hasGroupSizeLimitReached;
    public final /* synthetic */ boolean $hasGroupXacIneligibleUserSelected;
    public final /* synthetic */ boolean $hasXacUserSelected;
    public final /* synthetic */ 2Bn $impressionTracker;
    public final /* synthetic */ InterfaceC0805Kpv $inviteFriendsClickListener;
    public final /* synthetic */ Runnable $inviteFriendsImpressionCallback;
    public final /* synthetic */ InterfaceC0805Kpv $inviteFriendsSearchClickListener;
    public final /* synthetic */ boolean $isAdvancedCryptoThread = false;
    public final /* synthetic */ boolean $isConnectedToInternet;
    public final /* synthetic */ boolean $isFinalResult;
    public final /* synthetic */ boolean $isQueryState;
    public final /* synthetic */ boolean $isServerFailed;
    public final /* synthetic */ InterfaceC0805Kpv $m4GroupCreateEntryPointClickListener;
    public final /* synthetic */ 2Sh $omnipickerSessionManager;
    public final /* synthetic */ InterfaceC0796Kpl $onItemSelectedListener;
    public final /* synthetic */ Q6e $onRenderedCallback;
    public final /* synthetic */ InterfaceC0805Kpv $openChatCreationEntryPointClickListener;
    public final /* synthetic */ InterfaceC0669Kni $openChatCreationEntryPointImpressionCallback;
    public final /* synthetic */ fhc $openChatCreationEntryPointProvider;
    public final /* synthetic */ String $overrideKey;
    public final /* synthetic */ boolean $reachGXACLimitForNonXAC;
    public final /* synthetic */ boolean $reachGXACLimitForXAC;
    public final /* synthetic */ ImmutableList $sections;
    public final /* synthetic */ ImmutableList $selectedUsers;
    public final /* synthetic */ String $sessionId;
    public final /* synthetic */ boolean $shouldShowCreateAiBotChatEntrypoint;
    public final /* synthetic */ boolean $shouldShowCreateNewQuicksnapEntrypoint;
    public final /* synthetic */ boolean $shouldShowSuggestionSection;
    public final /* synthetic */ boolean $showCreateCommunityEntrypoint;
    public final /* synthetic */ boolean $showCreateNewNoteEntrypoint;
    public final /* synthetic */ boolean $showCreateNewStoryEntrypoint;
    public final /* synthetic */ boolean $showCreatePublicBroadcastChatEntrypoint;
    public final /* synthetic */ boolean $showCreateThirdPartyChatEntrypoint;
    public final /* synthetic */ boolean $showCreateThirdPartyGroupChatEntrypoint;
    public final /* synthetic */ boolean $showInviteFriendsEntrypoint;
    public final /* synthetic */ boolean $showM4GroupCreateEntrypoint;
    public final /* synthetic */ boolean $showOpenChatCreationEntrypoint;
    public final /* synthetic */ boolean $showSpectraAddContactsEntrypoint;
    public final /* synthetic */ InterfaceC0805Kpv $spectraAddContactsClickListener;
    public final /* synthetic */ Runnable $spectraAddContactsImpressionCallback;
    public final /* synthetic */ InterfaceC0805Kpv $thirdPartyChatsClickListener;
    public final /* synthetic */ InterfaceC0805Kpv $thirdPartyGroupChatsClickListener;
    public final /* synthetic */ Q5c $tryAgainButtonListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Km0(FbUserSession fbUserSession, 2Sh r4, 2Bn r5, InterfaceC0669Kni interfaceC0669Kni, Q6e q6e, fhc fhcVar, InterfaceC0796Kpl interfaceC0796Kpl, Q5c q5c, InterfaceC0805Kpv interfaceC0805Kpv, InterfaceC0805Kpv interfaceC0805Kpv2, InterfaceC0805Kpv interfaceC0805Kpv3, InterfaceC0805Kpv interfaceC0805Kpv4, InterfaceC0805Kpv interfaceC0805Kpv5, InterfaceC0805Kpv interfaceC0805Kpv6, InterfaceC0805Kpv interfaceC0805Kpv7, InterfaceC0805Kpv interfaceC0805Kpv8, InterfaceC0805Kpv interfaceC0805Kpv9, InterfaceC0805Kpv interfaceC0805Kpv10, InterfaceC0805Kpv interfaceC0805Kpv11, InterfaceC0805Kpv interfaceC0805Kpv12, InterfaceC0805Kpv interfaceC0805Kpv13, InterfaceC0805Kpv interfaceC0805Kpv14, MigColorScheme migColorScheme, Predicate predicate, ImmutableList immutableList, ImmutableList immutableList2, Runnable runnable, Runnable runnable2, String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22) {
        super(1);
        this.$colorScheme = migColorScheme;
        this.$fbUserSession = fbUserSession;
        this.$inviteFriendsClickListener = interfaceC0805Kpv;
        this.$showInviteFriendsEntrypoint = z;
        this.$inviteFriendsImpressionCallback = runnable;
        this.$showCreateNewStoryEntrypoint = z2;
        this.$createNewStoryEntryPointClickListener = interfaceC0805Kpv2;
        this.$showCreateNewNoteEntrypoint = z3;
        this.$createNewNoteEntryPointClickListener = interfaceC0805Kpv3;
        this.$shouldShowCreateNewQuicksnapEntrypoint = z4;
        this.$creatNewQuicksnapEntryPointClickListener = interfaceC0805Kpv4;
        this.$showM4GroupCreateEntrypoint = z5;
        this.$m4GroupCreateEntryPointClickListener = interfaceC0805Kpv5;
        this.$showOpenChatCreationEntrypoint = z6;
        this.$openChatCreationEntryPointProvider = fhcVar;
        this.$openChatCreationEntryPointClickListener = interfaceC0805Kpv6;
        this.$openChatCreationEntryPointImpressionCallback = interfaceC0669Kni;
        this.$showSpectraAddContactsEntrypoint = z7;
        this.$spectraAddContactsClickListener = interfaceC0805Kpv7;
        this.$createMessagingAdClickListener = interfaceC0805Kpv8;
        this.$showCreatePublicBroadcastChatEntrypoint = z8;
        this.$createPublicBroadcastChatCallListener = interfaceC0805Kpv9;
        this.$showCreateCommunityEntrypoint = z9;
        this.$createCommunityCallListener = interfaceC0805Kpv10;
        this.$shouldShowCreateAiBotChatEntrypoint = z10;
        this.$aiChatsClickListener = interfaceC0805Kpv11;
        this.$showCreateThirdPartyChatEntrypoint = z11;
        this.$thirdPartyChatsClickListener = interfaceC0805Kpv12;
        this.$showCreateThirdPartyGroupChatEntrypoint = z12;
        this.$thirdPartyGroupChatsClickListener = interfaceC0805Kpv13;
        this.$sections = immutableList;
        this.$selectedUsers = immutableList2;
        this.$sessionId = str;
        this.$isFinalResult = z13;
        this.$isConnectedToInternet = z14;
        this.$isServerFailed = z15;
        this.$onItemSelectedListener = interfaceC0796Kpl;
        this.$omnipickerSessionManager = r4;
        this.$currentQuery = str2;
        this.$isQueryState = z16;
        this.$shouldShowSuggestionSection = z17;
        this.$hasGroupXacIneligibleUserSelected = z18;
        this.$hasXacUserSelected = z19;
        this.$hasGroupSizeLimitReached = z20;
        this.$disabledUsersPredicate = predicate;
        this.$impressionTracker = r5;
        this.$overrideKey = str3;
        this.$reachGXACLimitForXAC = z21;
        this.$reachGXACLimitForNonXAC = z22;
        this.$inviteFriendsSearchClickListener = interfaceC0805Kpv14;
        this.$tryAgainButtonListener = q5c;
        this.$onRenderedCallback = q6e;
        this.$spectraAddContactsImpressionCallback = runnable2;
    }

    public static final int A00(FbUserSession fbUserSession, 1iX r4, 1zx r5) {
        int i;
        csz.A0n(fbUserSession);
        csz.A0o(r5);
        int iA02 = r5.A02(r4);
        int iOrdinal = r4.ordinal();
        if (iOrdinal == 119) {
            i = 2132478205;
        } else if (iOrdinal == 110) {
            i = 2132478157;
        } else if (iOrdinal == 144) {
            i = 2132478257;
        } else {
            if (iOrdinal != 42) {
                if (iOrdinal == 66) {
                    i = 2132478261;
                }
            }
            i = 2132478263;
        }
        return Fv8.A1U() ? i : iA02;
    }

    public static 2kX A01(1Jx r0, 2kY r1, String str) {
        r1.A05(r0);
        r1.A07(str);
        return r1.A03();
    }

    public static void A02(98x r4, MigColorScheme migColorScheme, int i) {
        r4.A04 = 99r.A03("", i, migColorScheme.BZv(), migColorScheme.ChD(), 0);
    }

    public static void A03(98x r3, MigColorScheme migColorScheme, String str, int i) {
        r3.A04 = 99r.A03(str, i, migColorScheme.BZv(), migColorScheme.ChD(), 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String strA0M;
        2kX r14;
        3DI r3;
        1i4 r7;
        1zw r4;
        3DI r5;
        3DI r6;
        3DI r8;
        2kX r9;
        2kX r10;
        3DI r11;
        2kX r12;
        2kX r13;
        2kX r15;
        2kX r16;
        2kX r17;
        eyj eyjVar;
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolE1y;
        Boolean boolA01;
        2Ae r18 = (2Ae) obj;
        MigColorScheme migColorSchemeA0H = this.$colorScheme;
        if (migColorSchemeA0H == null) {
            migColorSchemeA0H = 18m.A0H();
        }
        1zx r19 = Fv4.A0C();
        2CX r0 = new 2CX();
        boolean zA1Y = 18k.A1Y(HqE.A0a(), 36315713721804506L);
        boolean zA00 = ((1mO) 195.A02(98873)).A00(this.$fbUserSession);
        String strA0M2 = r18.A0M(2132033519);
        String strA0M3 = r18.A0M(2132027322);
        String strA0M4 = r18.A0M(2132035667);
        FbUserSession fbUserSession = this.$fbUserSession;
        JfE jfE = (JfE) 1c4.A00(18j.A00(739), "AiBotResourcePluginImplementations", new Object[0]);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        JPU jpu = jfE.A00;
        AtomicInteger atomicIntegerA18 = 18k.A18();
        1cF r20 = jpu.A02;
        r20.A05("messaging.aibot.common.intf.AiBotResourceProviderPluginSpec", "getResourceProvider");
        try {
            if (jpu.A03 == null) {
                atomicIntegerA18.getAndIncrement();
                1cF r110 = jpu.A02;
                r110.A02("messaging.aibot.common.core.AiBotResourceProviderPluginImpl");
                try {
                    try {
                        1cE r2 = jpu.A01;
                        if (r2 == null || (boolA01 = r2.A01("com.facebook.messaging.aibot.plugins.common.core.AiBotResourceProviderPluginImpl")) == null) {
                            4pe r21 = jpu.A00;
                            if (r21 == null || (boolE1y = r21.E1y("com.facebook.messaging.aibot.plugins.common.AiBotCommonKillSwitch")) == null) {
                                int i = 1c4.A00;
                                int i2 = JIB.A00;
                                if (i2 != i || (bool = JIB.A01) == null) {
                                    if (JIB.A01 == null || i2 != i) {
                                        atomicIntegerA18.getAndIncrement();
                                        r110.A03("messaging.aibot.common.AiBotCommonKillSwitch");
                                        try {
                                            try {
                                                JIB.A01 = Boolean.valueOf(((1y8) 195.A02(98868)).A0l(4HX.A0F()));
                                                JIB.A00 = i;
                                                r110.A01();
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } catch (Throwable th) {
                                            r110.A01();
                                            throw th;
                                        }
                                    }
                                    zBooleanValue = JIB.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            } else {
                                zBooleanValue = boolE1y.booleanValue();
                            }
                            if (zBooleanValue) {
                                jpu.A03 = 1c4.A02;
                            } else {
                                jpu.A03 = 1c4.A03;
                            }
                        } else if (boolA01.booleanValue()) {
                            jpu.A03 = 1c4.A02;
                        } else {
                            jpu.A03 = 1c4.A03;
                        }
                        18n.A0g();
                        0sS.A0U(2);
                    } catch (Exception e2) {
                        jpu.A03 = 1c4.A03;
                        throw e2;
                    }
                } catch (Throwable th2) {
                    if (Systrace.A0F(4L)) {
                        09g.A01(4L, -1763805368);
                    }
                    0sS.A0U(2);
                    throw th2;
                }
            }
            if (jpu.A03 != 1c4.A03) {
                atomicIntegerA18.getAndIncrement();
                r20.A04("messaging.aibot.common.core.AiBotResourceProviderPluginImpl", "getResourceProvider");
                18n.A0h();
                0sS.A0U(2);
                r20.A00();
                195.A02(98868);
                strA0M = r18.A0M(18k.A1Y(18k.A0X(fbUserSession, 0), 72340035383595854L) ? 2132018655 : 2132033521);
            } else {
                r20.A00();
                strA0M = null;
            }
            boolean zA02 = ((1WQ) 190.A03(114877)).A02(this.$fbUserSession, true);
            String strA0M5 = r18.A0M(2132033495);
            String strA0M6 = r18.A0M(2132039097);
            String strA0M7 = r18.A0M(2132039158);
            String strA0M8 = r18.A0M(2132033100);
            boolean zA09 = ((2OW) 190.A03(98874)).A09(this.$fbUserSession);
            String strA0M9 = r18.A0M(zA09 ? 2132033107 : 2132033093);
            String strA0M10 = r18.A0M(2132033108);
            String strA0M11 = r18.A0M(2132033517);
            String strA0M12 = r18.A0M(2132038183);
            InterfaceC0805Kpv interfaceC0805Kpv = this.$inviteFriendsClickListener;
            if (interfaceC0805Kpv == null || !this.$showInviteFriendsEntrypoint) {
                r14 = null;
            } else {
                Runnable runnable = this.$inviteFriendsImpressionCallback;
                1Rt r111 = HqB.A0N(1Rt.A02, "omnipicker_invite_friends_entrypoint");
                98x r22 = HqE.A0X(strA0M11);
                A03(r22, migColorSchemeA0H, strA0M11, r19.A04(1i4.A2D));
                r14 = A01(new Ixl(HqE.A0N(r111, interfaceC0805Kpv, r22, migColorSchemeA0H, strA0M11), new C5779MvP(runnable, 1)), 2kX.A00(r18), "omnipicker_invite_friends_entrypoint");
            }
            if (this.$showCreateNewStoryEntrypoint) {
                2kY r112 = 2kX.A00(r18);
                1Rt r113 = HqB.A0N(1Rt.A02, "omnipicker_create_new_story_entrypoint");
                98x r23 = HqE.A0X(strA0M10);
                r23.A04 = cyW.A01.A02(((1PS) r18).A0B, this.$fbUserSession, 1i4.A6n, r19, strA0M10, migColorSchemeA0H.BZv(), migColorSchemeA0H.ChD(), 0);
                r3 = A01(HqE.A0N(r113, this.$createNewStoryEntryPointClickListener, r23, migColorSchemeA0H, strA0M10), r112, "omnipicker_create_new_story_entrypoint");
            } else {
                r3 = null;
            }
            r0.A01(r3);
            if (this.$showCreateNewNoteEntrypoint) {
                2kY r114 = 2kX.A00(r18);
                1Rt r115 = HqB.A0N(1Rt.A02, "omnipicker_create_new_note_entrypoint");
                98x r116 = HqE.A0X(strA0M9);
                if (zA09) {
                    r7 = 1i4.A2E;
                    r4 = 1zw.A08;
                } else {
                    r7 = 1i4.A4x;
                    r4 = 1zw.A07;
                }
                A03(r116, migColorSchemeA0H, strA0M9, r19.A05(r7, r4));
                r5 = A01(HqE.A0N(r115, this.$createNewNoteEntryPointClickListener, r116, migColorSchemeA0H, strA0M9), r114, "omnipicker_create_new_note_entrypoint");
            } else {
                r5 = null;
            }
            r0.A01(r5);
            if (this.$shouldShowCreateNewQuicksnapEntrypoint) {
                2kY r117 = 2kX.A00(r18);
                1Rt r118 = HqB.A0N(1Rt.A02, "omnipicker_create_new_quicksnap_entrypoint");
                98x r24 = HqE.A0X(strA0M8);
                A03(r24, migColorSchemeA0H, strA0M8, r19.A04(1i4.A5i));
                r6 = A01(HqE.A0N(r118, this.$creatNewQuicksnapEntryPointClickListener, r24, migColorSchemeA0H, strA0M8), r117, "omnipicker_create_new_quicksnap_entrypoint");
            } else {
                r6 = null;
            }
            r0.A01(r6);
            if (this.$showM4GroupCreateEntrypoint) {
                2kY r119 = 2kX.A00(r18);
                1Rt r120 = HqB.A0N(1Rt.A02, "omnipicker_create_group_entrypoint");
                98x r121 = HqE.A0X(strA0M2);
                A02(r121, migColorSchemeA0H, A00(this.$fbUserSession, 18k.A1Y(HqE.A0a(), 36315713721804506L) ? 1iX.A1F : 1iX.A1S, r19));
                r119.A05(HqE.A0N(r120, this.$m4GroupCreateEntryPointClickListener, r121, migColorSchemeA0H, strA0M2));
                r119.A07("m4_group_create_entry_point");
                r8 = r119.A03();
            } else {
                r8 = null;
            }
            r0.A01(r8);
            if (!this.$showOpenChatCreationEntrypoint || (eyjVar = this.$openChatCreationEntryPointProvider) == null) {
                r9 = null;
            } else {
                InterfaceC0805Kpv interfaceC0805Kpv2 = this.$openChatCreationEntryPointClickListener;
                InterfaceC0669Kni interfaceC0669Kni = this.$openChatCreationEntryPointImpressionCallback;
                eyj eyjVar2 = eyjVar;
                7Bs.A17(1, migColorSchemeA0H, interfaceC0805Kpv2, interfaceC0669Kni);
                Object objA02 = 195.A02(98841);
                KMs kMs = new KMs(interfaceC0669Kni, eyjVar2, 1);
                csz.A0f(objA02);
                2kY r25 = 2kX.A00(r18);
                KQ6 kq6A00 = KQ6.A00(interfaceC0805Kpv2, eyjVar2, 37);
                eLo elo = (eLo) eyjVar2.A0A.getValue();
                faY fay = new faY(eyjVar2, 23);
                Km7 km7 = new Km7(4, migColorSchemeA0H, objA02, eyjVar2, kq6A00);
                csz.A0q(elo, 0);
                Iw6 iw6 = new Iw6();
                iw6.A01 = elo;
                iw6.A00 = kMs;
                iw6.A02 = interfaceC0805Kpv2;
                iw6.A03 = eyjVar2;
                iw6.A04 = fay;
                iw6.A05 = km7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r25.A05(iw6);
                r25.A07("open_chat_creation_entry_point");
                r9 = r25.A03();
            }
            r0.A01(r9);
            if (!this.$showSpectraAddContactsEntrypoint || this.$spectraAddContactsClickListener == null) {
                r10 = null;
            } else {
                1Rt r122 = HqB.A0N(1Rt.A02, "omnipicker_spectra_add_contacts_entry_point");
                98x r26 = HqE.A0X(strA0M12);
                A03(r26, migColorSchemeA0H, strA0M12, r19.A04(1i4.A3R));
                r10 = A01(new Ixl(HqE.A0N(r122, this.$spectraAddContactsClickListener, r26, migColorSchemeA0H, strA0M12), new C5779MvP(this.$spectraAddContactsImpressionCallback, 0)), 2kX.A00(r18), "omnipicker_spectra_add_contacts_entry_point");
            }
            r0.A01(r10);
            if (zA02) {
                2kY r27 = 2kX.A00(r18);
                1Rt r123 = HqB.A0N(1Rt.A02, "omnipicker_start_messaging_ad_entrypoint");
                98x r28 = HqE.A0X(strA0M5);
                A02(r28, migColorSchemeA0H, A00(this.$fbUserSession, 1iX.A1m, r19));
                r27.A05(HqE.A0N(r123, this.$createMessagingAdClickListener, r28, migColorSchemeA0H, strA0M5));
                r27.A07("create_messaging_ad_entry_point");
                r11 = r27.A03();
            } else {
                r11 = null;
            }
            r0.A01(r11);
            if (this.$showCreatePublicBroadcastChatEntrypoint) {
                2kY r124 = 2kX.A00(r18);
                1Rt r125 = HqB.A0N(1Rt.A02, "omnipicker_create_public_broadcast_chat_entrypoint");
                98x r29 = HqE.A0X(strA0M4);
                A02(r29, migColorSchemeA0H, A00(this.$fbUserSession, 1iX.A0S, r19));
                r12 = A01(HqE.A0N(r125, this.$createPublicBroadcastChatCallListener, r29, migColorSchemeA0H, strA0M4), r124, "omnipicker_create_public_broadcast_chat_entrypoint");
            } else {
                r12 = null;
            }
            r0.A01(r12);
            if (this.$showCreateCommunityEntrypoint) {
                2kY r126 = 2kX.A00(r18);
                1Rt r127 = HqB.A0N(1Rt.A02, "omnipicker_create_community_entrypoint");
                98x r30 = HqE.A0X(strA0M3);
                A02(r30, migColorSchemeA0H, A00(this.$fbUserSession, zA1Y ? 1iX.A1S : 1iX.A0l, r19));
                r13 = A01(HqE.A0N(r127, this.$createCommunityCallListener, r30, migColorSchemeA0H, strA0M3), r126, "omnipicker_create_community_entrypoint");
            } else {
                r13 = null;
            }
            r0.A01(r13);
            if (!this.$shouldShowCreateAiBotChatEntrypoint || strA0M == null) {
                r15 = null;
            } else {
                2kY r128 = 2kX.A00(r18);
                1Rt r129 = HqB.A0N(1Rt.A02, "omnipicker_create_ai_bot_chat_entrypoint");
                98x r31 = HqE.A0X(strA0M);
                A02(r31, migColorSchemeA0H, r19.A04(1i4.A2B));
                r15 = A01(HqE.A0N(r129, this.$aiChatsClickListener, r31, migColorSchemeA0H, strA0M), r128, "omnipicker_create_ai_bot_chat_entrypoint");
            }
            r0.A01(r15);
            if (this.$showCreateThirdPartyChatEntrypoint) {
                2kY r32 = 2kX.A00(r18);
                1Rt r130 = HqB.A0N(1Rt.A02, "omnipicker_create_third_party_chat_entrypoint");
                98x r33 = HqE.A0X(strA0M6);
                A03(r33, migColorSchemeA0H, strA0M6, r19.A04(1i4.A75));
                r16 = A01(HqE.A0N(r130, this.$thirdPartyChatsClickListener, r33, migColorSchemeA0H, strA0M6), r32, "omnipicker_create_third_party_chat_entrypoint");
            } else {
                r16 = null;
            }
            r0.A01(r16);
            if (this.$showCreateThirdPartyGroupChatEntrypoint) {
                2kY r34 = 2kX.A00(r18);
                1Rt r35 = HqB.A0N(1Rt.A02, "omnipicker_create_third_party_group_chat_entrypoint");
                98x r36 = HqE.A0X(strA0M7);
                A03(r36, migColorSchemeA0H, strA0M7, r19.A04(1i4.A75));
                r17 = A01(HqE.A0N(r35, this.$thirdPartyGroupChatsClickListener, r36, migColorSchemeA0H, strA0M7), r34, "omnipicker_create_third_party_group_chat_entrypoint");
            } else {
                r17 = null;
            }
            r0.A01(r17);
            r0.A01(r14);
            5Yq r37 = 5Yq.A0H;
            boolean zA01 = 0Ac.A00(this.$sections);
            ImmutableList immutableListOf = this.$selectedUsers;
            if (immutableListOf == null) {
                immutableListOf = ImmutableList.of();
            }
            String str = this.$sessionId;
            if (str == null) {
                str = "";
            }
            FbUserSession fbUserSession2 = this.$fbUserSession;
            ImmutableList immutableList = this.$sections;
            boolean z = this.$isFinalResult;
            boolean z2 = this.$isConnectedToInternet;
            boolean z3 = this.$isServerFailed;
            InterfaceC0796Kpl interfaceC0796Kpl = this.$onItemSelectedListener;
            2Sh r38 = this.$omnipickerSessionManager;
            String str2 = this.$currentQuery;
            boolean z4 = this.$isQueryState;
            boolean z5 = this.$shouldShowSuggestionSection;
            boolean z6 = this.$hasGroupXacIneligibleUserSelected;
            boolean z7 = this.$hasXacUserSelected;
            boolean z8 = this.$hasGroupSizeLimitReached;
            boolean z9 = this.$isAdvancedCryptoThread;
            Predicate predicate = this.$disabledUsersPredicate;
            2Bn r39 = this.$impressionTracker;
            String str3 = this.$overrideKey;
            boolean z10 = this.$reachGXACLimitForXAC;
            boolean z11 = this.$reachGXACLimitForNonXAC;
            InterfaceC0805Kpv interfaceC0805Kpv3 = this.$inviteFriendsSearchClickListener;
            Q5c q5c = this.$tryAgainButtonListener;
            Q6e q6e = this.$onRenderedCallback;
            QJZ qjz = QJZ.A00;
            csz.A0q(fbUserSession2, 1);
            csz.A0f(immutableList);
            csz.A0j(interfaceC0796Kpl);
            csz.A0q(migColorSchemeA0H, 29);
            19I r210 = 19h.A00(116132);
            2CR r40 = new 2CR();
            r40.A02 = new Q4A(fbUserSession2, r210, r38, r39, (K5e) null, (ThreadSummary) null, interfaceC0796Kpl, r37, q5c, interfaceC0805Kpv3, migColorSchemeA0H, predicate, immutableList, immutableListOf, (ImmutableList) null, (ImmutableList) null, str, str2, str3, (String) null, (String) null, (String) null, (List) null, qjz, false, z4, false, zA01, z6, z7, z8, z9, z10, z11, false, true, false, z, z5, z2, z3, zA00);
            r40.A03 = new Q4i(q6e, immutableList, z);
            r0.A01(r40);
            return r0;
        } catch (Throwable th3) {
            r20.A00();
            throw th3;
        }
    }
}
