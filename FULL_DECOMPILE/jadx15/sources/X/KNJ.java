package X;

import android.content.Context;
import android.os.BaseBundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.aiagent.groupchat.memberlist.plugins.profileaction.OwnerMuseProfileActionHandler;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.customthreads.threadsettings.nicknames.SetNicknameLiveDialogFragment;
import com.facebook.messaging.linkhandling.logger.model.DeepLinkLauncherSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.messaging.util.launchtimeline.LaunchTimelineHelper;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNJ implements InterfaceC0809Kpz {
    public final /* synthetic */ I0i A00;

    public KNJ(I0i i0i) {
        this.A00 = i0i;
    }

    public static final void A00(ThreadSummary threadSummary, KNJ knj, boolean z) {
        FbUserSession fbUserSession;
        I0i i0i = knj.A00;
        User userA03 = I0i.A03(i0i);
        Context context = i0i.A01;
        if (context == null || (fbUserSession = i0i.A04) == null || threadSummary == null) {
            return;
        }
        0MK r2 = i0i.A0U.A00;
        long jGenerateNewFlowId = 7Bs.A0V(r2).generateNewFlowId(57147394);
        7Bs.A1I(7Bs.A0V(r2), "profile", jGenerateNewFlowId, false);
        7hU r3 = i0i.A0C;
        if (r3 == null) {
            throw 001.A0Q("Required value was null.");
        }
        r3.A00 = new KPE(context, fbUserSession, knj, i0i, userA03, z);
        FbUserSession fbUserSession2 = i0i.A04;
        if (fbUserSession2 == null) {
            throw 001.A0Q("Required value was null.");
        }
        2kC r6 = (2kC) 1DJ.A06(fbUserSession2, 98957);
        if (z || (18k.A1Y(1B2.A06(), 72342586594700993L) && csz.areEqual(userA03.A18, r6.A00(false)))) {
            7hU r14 = i0i.A0C;
            if (r14 == null) {
                throw 001.A0Q("Required value was null.");
            }
            FbUserSession fbUserSession3 = i0i.A04;
            if (fbUserSession3 == null) {
                throw 001.A0Q("Required value was null.");
            }
            Context context2 = i0i.A01;
            if (context2 == null) {
                throw 001.A0Q("Required value was null.");
            }
            r14.A01(context2, fbUserSession3, threadSummary, userA03, jGenerateNewFlowId);
        } else {
            7hU r15 = i0i.A0C;
            if (r15 == null) {
                throw 001.A0Q("Required value was null.");
            }
            FbUserSession fbUserSession4 = i0i.A04;
            if (fbUserSession4 == null) {
                throw 001.A0Q("Required value was null.");
            }
            Context context3 = i0i.A01;
            if (context3 == null) {
                throw 001.A0Q("Required value was null.");
            }
            r15.A02(context3, fbUserSession4, threadSummary, userA03, jGenerateNewFlowId);
        }
        I0i.A07(i0i, userA03, 0Rv.A00);
    }

    @Override // X.InterfaceC0809Kpz
    public void EQX(5iq r17) {
        I0i i0i = this.A00;
        19I.A0F(i0i.A0Q);
        Context context = i0i.A01;
        if (context == null) {
            throw 001.A0Q("Required value was null.");
        }
        JVn jVnA00 = K2z.A00(context, i0i);
        jVnA00.A02 = "block_user_dialog_open";
        if (i0i.A04 == null) {
            throw 001.A0Q("Required value was null.");
        }
        jVnA00.A00();
        I0i.A08(i0i, "block_user_dialog");
        190.A03(247429);
        Context context2 = i0i.A01;
        csz.A0p(context2);
        K5p k5p = new K5p(context2);
        if (i0i.A07 == null) {
            ProfileFragmentParams profileFragmentParamsA02 = I0i.A02(i0i);
            if (profileFragmentParamsA02 == null) {
                throw 001.A0Q("profileFragmentParams should never be null");
            }
            1CW r1 = profileFragmentParamsA02.A02;
            csz.A0p(r1);
            if (r1 == 1CW.A0G) {
                User userA03 = I0i.A03(i0i);
                JGJ jgj = JGJ.A0L;
                JGz jGz = JGz.A02;
                0YG r5 = i0i.requireParentFragment().mFragmentManager;
                if (r5 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                FbUserSession fbUserSession = i0i.A04;
                if (fbUserSession == null) {
                    throw 001.A0Q("Required value was null.");
                }
                k5p.A06(r5, jGz, fbUserSession, (ThreadSummary) null, jgj, r17, userA03);
                return;
            }
        }
        FbUserSession fbUserSession2 = i0i.A04;
        if (fbUserSession2 == null) {
            throw 001.A0Q("Required value was null.");
        }
        User userA04 = I0i.A03(i0i);
        JGJ jgj2 = JGJ.A0L;
        0YG r6 = i0i.requireParentFragment().mFragmentManager;
        if (r6 == null) {
            throw 001.A0Q("Required value was null.");
        }
        k5p.A08(r6, fbUserSession2, i0i.A07, jgj2, (JG8) null, (InterfaceC0697KoA) null, (InterfaceC0792Kph) null, (MigColorScheme) null, r17, userA04, false);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    @Override // X.InterfaceC0809Kpz
    public void EU5(String str) {
        boolean z;
        0YG parentFragmentManager;
        ThreadKey threadKey;
        BaseBundle baseBundle;
        I0i i0i = this.A00;
        ProfileFragmentParams profileFragmentParamsA02 = I0i.A02(i0i);
        if (profileFragmentParamsA02 == null) {
            throw 001.A0Q("profileFragmentParams should never be null");
        }
        ParcelableSecondaryData parcelableSecondaryData = profileFragmentParamsA02.A03;
        if (K03.A00.A00(parcelableSecondaryData)) {
            z = str.equals((parcelableSecondaryData == null || (baseBundle = (BaseBundle) ParcelableSecondaryData.A00(parcelableSecondaryData, (Class) null, "contextual_profile_action_configuration")) == null) ? null : baseBundle.getString("info_entry_point"));
        }
        if (!z) {
            String str2 = I0i.A03(i0i).A18;
            FbUserSessionImpl fbUserSessionImpl = i0i.A04;
            if (fbUserSessionImpl == null) {
                throw 001.A0Q("Required value was null.");
            }
            String str3 = fbUserSessionImpl.A02;
            19I.A0F(i0i.A0Q);
            Context context = i0i.A01;
            if (context == null) {
                throw 001.A0Q("Required value was null.");
            }
            JVn jVnA01 = K2z.A01(context, I0i.A04(i0i), "profile_in_messenger_link_click", I0i.A03(i0i).A18);
            jVnA01.A02 = "link_to_about";
            jVnA01.A03 = str;
            if (i0i.A04 == null) {
                throw 001.A0Q("Required value was null.");
            }
            jVnA01.A00();
            JTJ jtj = i0i.A0B;
            if (jtj == null) {
                throw 001.A0Q("Required value was null.");
            }
            FbUserSession fbUserSession = i0i.A04;
            if (fbUserSession == null) {
                throw 001.A0Q("Required value was null.");
            }
            Context context2 = i0i.A01;
            csz.A0p(context2);
            csz.A0p(str2);
            csz.A0a(1S7.A04("_", new Object[]{"messenger_profile", str3, str2}));
            jtj.A00(context2, fbUserSession, str2);
            I0i.A08(i0i, "exit_to_fb4a");
            return;
        }
        Fragment fragment = ((Fragment) i0i).mParentFragment;
        if (fragment != null) {
            parentFragmentManager = fragment.getParentFragmentManager();
        } else {
            parentFragmentManager = ((Fragment) i0i).mFragmentManager;
            if (parentFragmentManager == null) {
                return;
            }
        }
        String strA00 = ANQ.A00(94);
        FbUserSession fbUserSession2 = i0i.A04;
        if (fbUserSession2 == null) {
            throw 001.A0Q("Required value was null.");
        }
        User userA03 = I0i.A03(i0i);
        KZT kzt = new KZT(i0i);
        String str4 = I0i.A03(i0i).A18;
        FbUserSessionImpl fbUserSessionImpl2 = i0i.A04;
        if (fbUserSessionImpl2 == null) {
            throw 001.A0Q("Required value was null.");
        }
        1cF r2 = (iQ8) 1c4.A00(18j.A00(357), strA00, new Object[]{str, fbUserSession2, userA03, parentFragmentManager, kzt, str4, fbUserSessionImpl2.A02});
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ThreadSummary threadSummary = i0i.A07;
        try {
            if ((threadSummary == null || (threadKey = threadSummary.A0e) == null) && (threadKey = I0i.A04(i0i).A00) == null) {
                iRG irg = ((iQ8) r2).A00;
                AtomicInteger atomicIntegerA18 = 18k.A18();
                r2 = irg.A05;
                r2.A05("messaging.profile.configuredaction.ContextualProfileConfiguredActionInterfaceSpec", "handle");
                if (iRG.A00(irg)) {
                    atomicIntegerA18.getAndIncrement();
                    r2.A04(000.A00(157), "handle");
                    try {
                        try {
                            OwnerMuseProfileActionHandler ownerMuseProfileActionHandler = irg.A03;
                            String str5 = ownerMuseProfileActionHandler.A05;
                            csz.A0q(str5, 0);
                            if (str5.equals("owner_muse_info")) {
                                String str6 = ownerMuseProfileActionHandler.A06;
                                String str7 = ownerMuseProfileActionHandler.A07;
                                0YG r3 = ownerMuseProfileActionHandler.A00;
                                Jy3.A00(r3, (hTU) 19I.A0F(ownerMuseProfileActionHandler.A02), str6, str7, HqA.A0y(ownerMuseProfileActionHandler.A04, 0), Hsm.A04(r3, 16), Hsm.A04(r3, 17));
                            }
                            18n.A0h();
                            0sS.A0U(2);
                        } catch (Throwable th) {
                            th = th;
                            18n.A0h();
                            0sS.A0U(2);
                            throw th;
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
            } else {
                iRG irg2 = ((iQ8) r2).A00;
                AtomicInteger atomicIntegerA19 = 18k.A18();
                r2 = irg2.A05;
                r2.A05("messaging.profile.configuredaction.ContextualProfileConfiguredActionInterfaceSpec", "handleWithThread");
                if (iRG.A00(irg2)) {
                    atomicIntegerA19.getAndIncrement();
                    r2.A04(000.A00(157), "handleWithThread");
                    try {
                        try {
                            OwnerMuseProfileActionHandler ownerMuseProfileActionHandler2 = irg2.A03;
                            String str8 = ownerMuseProfileActionHandler2.A05;
                            csz.A0q(str8, 0);
                            if (str8.equals("owner_muse_info")) {
                                String str9 = ownerMuseProfileActionHandler2.A06;
                                String str10 = ownerMuseProfileActionHandler2.A07;
                                0YG r6 = ownerMuseProfileActionHandler2.A00;
                                Jy3.A00(r6, (hTU) 19I.A0F(ownerMuseProfileActionHandler2.A02), str9, str10, HqA.A0y(ownerMuseProfileActionHandler2.A04, 1), Hsm.A04(r6, 16), HqZ.A01(threadKey, ownerMuseProfileActionHandler2, 3));
                            }
                            18n.A0h();
                            0sS.A0U(2);
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        18n.A0h();
                        0sS.A0U(2);
                        throw th;
                    }
                }
            }
            r2.A00();
        } catch (Throwable th3) {
            r2.A00();
            throw th3;
        }
    }

    @Override // X.InterfaceC0809Kpz
    public void EU6(ParcelableSecondaryData parcelableSecondaryData, String str, String str2) {
        ThreadKey threadKey;
        String strValueOf;
        ThreadKey threadKey2;
        I0i i0i = this.A00;
        FbUserSessionImpl fbUserSessionImpl = i0i.A04;
        if (fbUserSessionImpl == null) {
            throw 001.A0Q("Required value was null.");
        }
        String str3 = fbUserSessionImpl.A00;
        if (I0i.A03(i0i).A2G) {
            return;
        }
        K2z k2z = (K2z) 19I.A0F(i0i.A0Q);
        FbUserSession fbUserSession = i0i.A04;
        if (fbUserSession == null) {
            throw 001.A0Q("Required value was null.");
        }
        if (i0i.A01 == null) {
            throw 001.A0Q("Required value was null.");
        }
        String strA0u = HqA.A0u(I0i.A03(i0i));
        if (str2 == null) {
            throw 001.A0Q("Required value was null.");
        }
        ProfileFragmentParams profileFragmentParamsA02 = I0i.A02(i0i);
        if (profileFragmentParamsA02 == null) {
            throw 001.A0Q("profileFragmentParams should never be null");
        }
        1CW r4 = profileFragmentParamsA02.A02;
        ThreadSummary threadSummary = i0i.A07;
        String strValueOf2 = String.valueOf((threadSummary == null || (threadKey2 = threadSummary.A0e) == null) ? null : 4HW.A0p(threadKey2));
        ThreadSummary threadSummary2 = i0i.A07;
        I0i.A04(i0i);
        csz.A0f(str3);
        boolean z = true;
        boolean z2 = r4 != null && (r4 == 1CW.A0G || r4 == 1CW.A0F);
        if (!"mini_profile_picture".equals(str2) && !"view_profile_button".equals(str2)) {
            z = false;
        }
        if (z2 && z) {
            K3q k3qA0k = Fv7.A0k();
            String str4 = null;
            if (parcelableSecondaryData == null || ParcelableSecondaryData.A00(parcelableSecondaryData, CommunityExtraData.class, (String) null) == null) {
                strValueOf = null;
                if (parcelableSecondaryData != null) {
                }
                k3qA0k.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strValueOf, (String) null, strValueOf2, strA0u, "view_fb_profile_button", "profile_popup", "render_fb_profile", str4, (String) null, (java.util.Map) null));
            } else {
                CommunityExtraData communityExtraDataA00 = ParcelableSecondaryData.A00(parcelableSecondaryData, CommunityExtraData.class, (String) null);
                if (communityExtraDataA00 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                strValueOf = String.valueOf(communityExtraDataA00.A00);
            }
            if (ParcelableSecondaryData.A00(parcelableSecondaryData, AdminActionsLoggingExtras.class, (String) null) != null) {
                AdminActionsLoggingExtras adminActionsLoggingExtrasA00 = ParcelableSecondaryData.A00(parcelableSecondaryData, AdminActionsLoggingExtras.class, (String) null);
                if (adminActionsLoggingExtrasA00 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                str4 = adminActionsLoggingExtrasA00.A01;
            }
            k3qA0k.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strValueOf, (String) null, strValueOf2, strA0u, "view_fb_profile_button", "profile_popup", "render_fb_profile", str4, (String) null, (java.util.Map) null));
        }
        if (2mY.A09(threadSummary2)) {
            195.A02(99359);
            Biv.A0A(fbUserSession, Long.valueOf((threadSummary2 == null || (threadKey = threadSummary2.A0e) == null) ? 0L : threadKey.A04), (String) null, Collections.singletonList(18l.A0Z(strA0u)), ANT.A0l("ACTOR_IS_ADMIN", String.valueOf(HqD.A1T(k2z.A00, threadSummary2))), 69, 2, 36, 14, 1);
        }
        Xan xan = (Xan) 19I.A0F(k2z.A01);
        long j = Long.parseLong(str3);
        String strA00 = K0F.A01.A00(0Rv.A00);
        JSONObject jSONObject = new JSONObject();
        Xan.A01(xan, (String) null, jSONObject, new String[]{"com.facebook.katana", "com.facebook.lite"});
        0K2 r5 = 1Nf.A00(fbUserSession).A5Z(18j.A00(2944));
        if (r5.isSampled()) {
            r5.A8Y(7Bq.A00(239), Long.valueOf(j));
            Xan.A00(r5, xan, jSONObject, strA00);
            r5.A7P(000.A00(299), 001.A0L());
            r5.EAs();
        }
        19I.A0F(i0i.A0Q);
        Context context = i0i.A01;
        if (context == null) {
            throw 001.A0Q("Required value was null.");
        }
        JVn jVnA01 = K2z.A01(context, I0i.A04(i0i), "profile_in_messenger_link_click", I0i.A03(i0i).A18);
        jVnA01.A02 = "link_to_profile";
        jVnA01.A03 = str2;
        if (i0i.A04 == null) {
            throw 001.A0Q("Required value was null.");
        }
        jVnA01.A00();
        K0x k0x = i0i.A0D;
        if (k0x == null) {
            throw 001.A0Q("Required value was null.");
        }
        FbUserSession fbUserSession2 = i0i.A04;
        if (fbUserSession2 == null) {
            throw 001.A0Q("Required value was null.");
        }
        0YG r6 = ((Fragment) i0i).mFragmentManager;
        csz.A0p(r6);
        csz.A0a(str);
        LaunchTimelineHelper.ProfileParam profileParamA00 = LaunchTimelineHelper.ProfileParam.A00((JDc) null, (JDd) null, (PicSquare) null, new ContextualProfileLoggingData((ThreadKey) null, RegularImmutableMap.A03, "", "", false), str, "");
        HqC.A0S(fbUserSession2).A02(profileParamA00.A07 ? DeepLinkLauncherSource.A18 : DeepLinkLauncherSource.A1F);
        K0x.A00(r6, fbUserSession2, profileParamA00, k0x);
        I0i.A08(i0i, "exit_to_fb4a");
    }

    @Override // X.InterfaceC0809Kpz
    public void EU7(String str) {
        csz.A0n(str);
        I0i i0i = this.A00;
        if (i0i.A01 != null) {
            P7z p7z = (P7z) 195.A02(149399);
            Context context = i0i.A01;
            if (context == null) {
                throw 001.A0Q("Required value was null.");
            }
            FbUserSession fbUserSession = i0i.A04;
            if (fbUserSession == null) {
                throw 001.A0Q("Required value was null.");
            }
            p7z.A00(context, fbUserSession, str);
        }
    }

    @Override // X.InterfaceC0809Kpz
    public void EZf(String str) {
        I0i.A08(this.A00, str);
    }

    @Override // X.InterfaceC0809Kpz
    public void EZr(ThreadKey threadKey, String str) {
        I0i i0i = this.A00;
        JuM juM = (JuM) 19I.A0F(i0i.A0R);
        FbUserSession fbUserSession = i0i.A04;
        if (fbUserSession == null) {
            throw 001.A0Q("Required value was null.");
        }
        ThreadSummary threadSummary = i0i.A07;
        ProfileFragmentParams profileFragmentParamsA02 = I0i.A02(i0i);
        User userA00 = profileFragmentParamsA02 == null ? null : profileFragmentParamsA02.A00();
        Context context = i0i.A01;
        if (context == null) {
            throw 001.A0Q("Required value was null.");
        }
        19I.A0I(i0i.A0P, new KY8(threadKey, i0i, str, 4), juM.A01(context, fbUserSession, threadSummary, userA00));
    }

    @Override // X.InterfaceC0809Kpz
    public void Eb8() {
        I0i i0i = this.A00;
        User userA03 = I0i.A03(i0i);
        if (i0i.A07 != null) {
            K5b k5b = (K5b) 19I.A0F(i0i.A0N);
            FbUserSession fbUserSession = i0i.A04;
            if (fbUserSession == null) {
                throw 001.A0P();
            }
            ThreadSummary threadSummary = i0i.A07;
            csz.A0p(threadSummary);
            k5b.A06(fbUserSession, 18k.A0S(threadSummary), "thread_members_settings");
            ThreadSummary threadSummary2 = i0i.A07;
            csz.A0p(threadSummary2);
            SetNicknameLiveDialogFragment.A03(threadSummary2, userA03, (User) null).A1L(i0i.getChildFragmentManager(), "set_nickname");
        }
    }

    @Override // X.InterfaceC0809Kpz
    public void ElS() {
        I0i i0i = this.A00;
        if (i0i.A07 == null || i0i.A01 == null || ((Fragment) i0i).mFragmentManager == null) {
            return;
        }
        19I.A0F(i0i.A0Q);
        Context context = i0i.A01;
        if (context == null) {
            throw 001.A0Q("Required value was null.");
        }
        JVn jVnA00 = K2z.A00(context, i0i);
        jVnA00.A02 = 4HV.A00(317);
        if (i0i.A04 == null) {
            throw 001.A0Q("Required value was null.");
        }
        jVnA00.A00();
        KCO kco = i0i.A05;
        if (kco == null) {
            throw 001.A0Q("Required value was null.");
        }
        if (i0i.A04 == null) {
            throw 001.A0Q("Required value was null.");
        }
        0YG r5 = ((Fragment) i0i).mFragmentManager;
        csz.A0p(r5);
        ThreadSummary threadSummary = i0i.A07;
        csz.A0p(threadSummary);
        kco.A04(r5, new KLQ(i0i, 3), threadSummary, (InterfaceC0755Kp6) null, true);
    }

    @Override // X.InterfaceC0809Kpz
    public void Enn(InterfaceC0777KpS interfaceC0777KpS) {
        I0i i0i = this.A00;
        User userA03 = I0i.A03(i0i);
        19I.A0F(i0i.A0Q);
        Context context = i0i.A01;
        if (context == null) {
            throw 001.A0Q("Required value was null.");
        }
        JVn jVnA00 = K2z.A00(context, i0i);
        jVnA00.A02 = "make_admin_dialog_open";
        if (i0i.A04 == null) {
            throw 001.A0Q("Required value was null.");
        }
        jVnA00.A00();
        KCO kco = i0i.A05;
        if (kco == null) {
            throw 001.A0Q("Required value was null.");
        }
        FbUserSession fbUserSession = i0i.A04;
        if (fbUserSession == null) {
            throw 001.A0Q("Required value was null.");
        }
        UserKey userKey = userA03.A0p;
        String str = userA03.A0b.displayName;
        ThreadSummary threadSummary = i0i.A07;
        if (threadSummary == null) {
            throw 001.A0Q("Required value was null.");
        }
        0YG r6 = ((Fragment) i0i).mFragmentManager;
        csz.A0p(r6);
        kco.A03(r6, fbUserSession, new KLR(interfaceC0777KpS, i0i, 2), threadSummary, userKey, str);
    }

    @Override // X.InterfaceC0809Kpz
    public void F0Q(InterfaceC0777KpS interfaceC0777KpS) {
        I0i i0i = this.A00;
        User userA03 = I0i.A03(i0i);
        19I.A0F(i0i.A0Q);
        Context context = i0i.A01;
        if (context == null) {
            throw 001.A0Q("Required value was null.");
        }
        JVn jVnA00 = K2z.A00(context, i0i);
        jVnA00.A02 = "remove_admin_dialog_open";
        if (i0i.A04 == null) {
            throw 001.A0Q("Required value was null.");
        }
        jVnA00.A00();
        KCO kco = i0i.A05;
        if (kco == null) {
            throw 001.A0Q("Required value was null.");
        }
        UserKey userKey = userA03.A0p;
        String str = userA03.A0b.displayName;
        ThreadSummary threadSummary = i0i.A07;
        if (threadSummary == null) {
            throw 001.A0Q("Required value was null.");
        }
        0YG r6 = ((Fragment) i0i).mFragmentManager;
        csz.A0p(r6);
        kco.A05(r6, new KLR(interfaceC0777KpS, i0i, 3), threadSummary, userKey, str);
    }

    @Override // X.InterfaceC0809Kpz
    public void F0U() {
        BaseBundle baseBundle;
        BaseBundle baseBundle2;
        I0i i0i = this.A00;
        ProfileFragmentParams profileFragmentParamsA02 = I0i.A02(i0i);
        if (profileFragmentParamsA02 == null) {
            throw 001.A0Q("profileFragmentParams should never be null");
        }
        ParcelableSecondaryData parcelableSecondaryData = profileFragmentParamsA02.A03;
        String string = (parcelableSecondaryData == null || (baseBundle2 = (BaseBundle) ParcelableSecondaryData.A00(parcelableSecondaryData, (Class) null, "contextual_profile_action_configuration")) == null) ? null : baseBundle2.getString("remove_entry_point");
        ProfileFragmentParams profileFragmentParamsA03 = I0i.A02(i0i);
        if (profileFragmentParamsA03 == null) {
            throw 001.A0Q("profileFragmentParams should never be null");
        }
        ParcelableSecondaryData parcelableSecondaryData2 = profileFragmentParamsA03.A03;
        String string2 = (parcelableSecondaryData2 == null || (baseBundle = (BaseBundle) ParcelableSecondaryData.A00(parcelableSecondaryData2, (Class) null, "contextual_profile_action_configuration")) == null) ? null : baseBundle.getString("remove_from_group_title");
        ThreadSummary threadSummary = i0i.A07;
        if (string == null || QJX.A19(string)) {
            A00(threadSummary, this, false);
            return;
        }
        if (i0i.A0J || threadSummary == null || !i0i.isAdded() || string2 == null || QJX.A19(string2)) {
            return;
        }
        i0i.A0J = true;
        String strA00 = ANQ.A00(94);
        FbUserSession fbUserSession = i0i.A04;
        if (fbUserSession == null) {
            throw 001.A0Q("Required value was null.");
        }
        User userA03 = I0i.A03(i0i);
        Fragment fragment = ((Fragment) i0i).mParentFragment;
        0YG parentFragmentManager = fragment != null ? fragment.getParentFragmentManager() : i0i.getParentFragmentManager();
        KZU kzu = new KZU(i0i);
        String str = I0i.A03(i0i).A18;
        FbUserSessionImpl fbUserSessionImpl = i0i.A04;
        if (fbUserSessionImpl == null) {
            throw 001.A0Q("Required value was null.");
        }
        iQ8 iq8 = (iQ8) 1c4.A00(18j.A00(357), strA00, new Object[]{string, fbUserSession, userA03, parentFragmentManager, kzu, str, fbUserSessionImpl.A02});
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (Jau.A00(i0i.requireContext(), i0i.getViewLifecycleOwner(), iq8, threadSummary, new KNM(this, i0i), ANS.A0W(i0i.A0V))) {
            return;
        }
        i0i.A0J = false;
    }
}
