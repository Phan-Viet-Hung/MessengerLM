package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.adminactions.blockmemberoptions.BlockMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.adminactions.removememberoptions.RemoveMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoinlistitem.RequestToJoinListItemImplementation;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.integrity.frx.model.CustomButton;
import com.facebook.messaging.integrity.frx.ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.facebook.messaging.reels.unreadviewer.UnreadReelsViewerActionMenuDialogFragment;
import com.facebook.messaging.storagemanagement.threadmanager.fragment.ThreadManagerSeeAllFragment;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.deprecated.bottomsheet.LegacyMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KQw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0094KQw implements Q9h {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C0094KQw(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:187:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:190:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:327:0x0abf  */
    /* JADX WARN: Code duplicated, block: B:328:0x0ac6  */
    /* JADX WARN: Code duplicated, block: B:330:0x0aca  */
    /* JADX WARN: Code duplicated, block: B:331:0x0ad1  */
    /* JADX WARN: Code duplicated, block: B:333:0x0ad7  */
    /* JADX WARN: Code duplicated, block: B:334:0x0adb  */
    /* JADX WARN: Code duplicated, block: B:336:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:337:0x0ae7  */
    /* JADX WARN: Code duplicated, block: B:339:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:340:0x0af5  */
    /* JADX WARN: Code duplicated, block: B:98:0x02c0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v111 */
    /* JADX WARN: Type inference failed for: r1v112 */
    /* JADX WARN: Type inference failed for: r1v113 */
    /* JADX WARN: Type inference failed for: r1v114 */
    /* JADX WARN: Type inference failed for: r1v115 */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v117 */
    /* JADX WARN: Type inference failed for: r1v53, types: [int] */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v58, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v59, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v63, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v64, types: [int] */
    /* JADX WARN: Type inference failed for: r1v70, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v71, types: [int] */
    public final void onClick(View view) throws 0S4 {
        HvU hvU;
        int i;
        K8A k8aA00;
        ValueAnimator valueAnimator;
        ImmutableList immutableListOf;
        Context context;
        String str;
        String str2;
        boolean z;
        AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel;
        AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModelA00;
        String str3;
        InterfaceC0743Kou interfaceC0743Kou;
        AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModelA00;
        BuS buS;
        String str4;
        BlockMemberOptionsBottomSheetFragment blockMemberOptionsBottomSheetFragment;
        MutableLiveData mutableLiveDataA05;
        int i2;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA00;
        KBh kBhA00;
        T7o t7oA0t;
        FbUserSession fbUserSession;
        ThreadSummary threadSummary;
        K3y k3yA0a;
        boolean z2;
        String str5;
        String str6;
        View viewFindFocus;
        boolean z3;
        Context context2;
        String str7;
        switch (this.$t) {
            case 0:
                ((ItD) this.A01).A02.invoke(Fv3.A0w(this.A00));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(view);
                KmF.A03(view, (MigColorScheme) this.A00, this.A01, Jcl.A00, 1);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                J3Q j3q = (J3Q) this.A01;
                Context context3 = (Context) this.A00;
                86s r2 = 86s.A04;
                FbUserSession fbUserSession2 = j3q.A00;
                if (fbUserSession2 == null) {
                    18k.A1I();
                } else {
                    EPj ePjA00 = ES7.A00(context3, r2, fbUserSession2);
                    if (ePjA00 != null) {
                        ePjA00.A00();
                    }
                    Jzq jzq = Jzq.A00;
                    FbUserSession fbUserSession3 = j3q.A00;
                    if (fbUserSession3 != null) {
                        jzq.A00(context3, r2, fbUserSession3);
                        return;
                    }
                    18k.A1I();
                }
                throw 0S4.createAndThrow();
            case 3:
                Jgb jgb = (Jgb) this.A01;
                Io5 io5 = (Io5) this.A00;
                csz.A0q(io5, 0);
                blockMemberOptionsBottomSheetFragment = jgb.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                UserKey userKey = (UserKey) 18k.A0o(19h.A03(16518));
                K21 k21 = (K21) Fv3.A0v(blockMemberOptionsBottomSheetFragment, 115201);
                User user = blockMemberOptionsBottomSheetFragment.A04;
                if (user == null) {
                    HqA.A10();
                    throw 0S4.createAndThrow();
                }
                String str8 = user.A18;
                String str9 = userKey.id;
                long j = blockMemberOptionsBottomSheetFragment.A01;
                if (002.A0n((j > 0L ? 1 : (j == 0L ? 0 : -1))) && io5.A01) {
                    Long l = blockMemberOptionsBottomSheetFragment.A06;
                    if (l == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    long jLongValue = l.longValue();
                    csz.A0p(str8);
                    k21.A09(jLongValue, j, Long.parseLong(str8));
                }
                long j2 = blockMemberOptionsBottomSheetFragment.A00;
                csz.A0p(str8);
                long j3 = Long.parseLong(str8);
                csz.A0p(str9);
                long j4 = Long.parseLong(str9);
                Long l2 = blockMemberOptionsBottomSheetFragment.A06;
                if (l2 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                mutableLiveDataA05 = k21.A08(blockMemberOptionsBottomSheetFragment.A05, Long.valueOf(blockMemberOptionsBottomSheetFragment.A01), 0, j2, j3, j4, l2.longValue(), io5.A00, io5.A01);
                kBhA00 = KBh.A00(io5, blockMemberOptionsBottomSheetFragment, 4);
                mutableLiveDataA05.observe(blockMemberOptionsBottomSheetFragment, kBhA00);
                return;
            case 4:
                Jgd jgd = (Jgd) this.A00;
                Iq7 iq7 = (Iq7) this.A01;
                csz.A0q(iq7, 0);
                blockMemberOptionsBottomSheetFragment = jgd.A00;
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                UserKey userKey2 = (UserKey) 18k.A0o(19h.A03(16518));
                K21 k22 = (K21) Fv3.A0v(blockMemberOptionsBottomSheetFragment, 115201);
                User user2 = ((RemoveMemberOptionsBottomSheetFragment) blockMemberOptionsBottomSheetFragment).A05;
                if (user2 == null) {
                    HqA.A10();
                    throw 0S4.createAndThrow();
                }
                long jA07 = 7Bs.A07(user2);
                long j5 = ((RemoveMemberOptionsBottomSheetFragment) blockMemberOptionsBottomSheetFragment).A02;
                if (j5 != 0 && iq7.A02) {
                    k22.A09(((RemoveMemberOptionsBottomSheetFragment) blockMemberOptionsBottomSheetFragment).A00, j5, jA07);
                }
                if (iq7.A00) {
                    mutableLiveDataA05 = k22.A08(((RemoveMemberOptionsBottomSheetFragment) blockMemberOptionsBottomSheetFragment).A06, Long.valueOf(((RemoveMemberOptionsBottomSheetFragment) blockMemberOptionsBottomSheetFragment).A02), 0, ((RemoveMemberOptionsBottomSheetFragment) blockMemberOptionsBottomSheetFragment).A01, jA07, 7Bs.A08(userKey2), ((RemoveMemberOptionsBottomSheetFragment) blockMemberOptionsBottomSheetFragment).A00, iq7.A01, iq7.A02);
                    i2 = 5;
                } else {
                    Long lValueOf = Long.valueOf(((RemoveMemberOptionsBottomSheetFragment) blockMemberOptionsBottomSheetFragment).A02);
                    Long lValueOf2 = Long.valueOf(((RemoveMemberOptionsBottomSheetFragment) blockMemberOptionsBottomSheetFragment).A00);
                    long j6 = ((RemoveMemberOptionsBottomSheetFragment) blockMemberOptionsBottomSheetFragment).A01;
                    boolean z4 = iq7.A01;
                    boolean z5 = iq7.A02;
                    ParcelableSecondaryData parcelableSecondaryData = ((RemoveMemberOptionsBottomSheetFragment) blockMemberOptionsBottomSheetFragment).A06;
                    Boolean boolValueOf = Boolean.valueOf(z4);
                    LinkedHashMap linkedHashMapA01 = K21.A01(boolValueOf, boolValueOf, boolValueOf, boolValueOf);
                    linkedHashMapA01.put("delete_recent_messages", K21.A00(Boolean.valueOf(z5)));
                    k22.A08.A03(k22.A02, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(lValueOf2), String.valueOf(j6), String.valueOf(lValueOf), String.valueOf(jA07), "remove_from_group_button", "messenger", "group_admin_remove_member", (parcelableSecondaryData == null || (adminActionsLoggingExtrasA00 = ParcelableSecondaryData.A00(parcelableSecondaryData, AdminActionsLoggingExtras.class, (String) null)) == null) ? null : adminActionsLoggingExtrasA00.A01, (String) null, linkedHashMapA01));
                    mutableLiveDataA05 = HqA.A05();
                    30y r8 = HqC.A0I(k22.A05);
                    long jA00 = K5C.A00(j6, lValueOf2);
                    HqT hqTA01 = HqT.A01(mutableLiveDataA05, k22, 43);
                    5He r5 = 18k.A0a(r8, 0);
                    MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r5, hqTA01);
                    18m.A15(mailboxFutureImplA05, r5, new KSM(1, jA07, jA00, mailboxFutureImplA05, r8, boolValueOf), false);
                    i2 = 6;
                }
                kBhA00 = KBh.A00(iq7, blockMemberOptionsBottomSheetFragment, i2);
                mutableLiveDataA05.observe(blockMemberOptionsBottomSheetFragment, kBhA00);
                return;
            case 5:
                csz.A0q(view, 0);
                IwL iwL = (IwL) this.A01;
                2Gk r1 = (2Gk) this.A00;
                MigColorScheme migColorScheme = iwL.A05;
                ThreadSummary threadSummary2 = iwL.A04;
                CallerContext callerContext = iwL.A02;
                0YG r11 = iwL.A00;
                FbUserSession fbUserSession4 = iwL.A01;
                190.A03(100006);
                t7oA0t = HqC.A0t(view, migColorScheme);
                Xv3 xv3 = ((XOG) t7oA0t).A04;
                JfN jfN = (JfN) 1c4.A00(18j.A00(1868), "ActionItems", new Object[]{r1.A0D.A0B, 2C2.A00(view), r11, threadSummary2, callerContext, fbUserSession4});
                JKc jKc = new JKc();
                jKc.A00 = jfN;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Jze jze = jfN.A00;
                AtomicInteger atomicIntegerA18 = 18k.A18();
                1cF r9 = jze.A0B;
                r9.A05("messaging.communitymessaging.manageinboxitemactions.ManageInboxItemActionsInterfaceSpec", "getManageChannelItems");
                try {
                    int i3 = jze.A00;
                    ?? r3 = i3;
                    if (i3 == -1) {
                        ?? A01 = Jze.A01(jze);
                        ?? r4 = A01;
                        if (Jze.A00(jze)) {
                            r4 = A01 + 1;
                        }
                        jze.A00 = r4;
                        r3 = r4;
                    }
                    ArrayList<JVT> arrayListA10 = 001.A10((int) r3);
                    try {
                        if (Jze.A01(jze)) {
                            atomicIntegerA18.getAndIncrement();
                            r9.A04("messaging.communitymessaging.channelorganization.manageinboxitemactions.editchannelmanageitem.EditChannelManageItemImplementation", "getManageChannelItems");
                            try {
                                String string = jze.A08.A00.getString(2132022919);
                                JVT jvt = new JVT();
                                jvt.A01 = null;
                                jvt.A00 = 1;
                                jvt.A02 = string;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA10.add(jvt);
                                18n.A0h();
                                0sS.A0U(2);
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        if (Jze.A00(jze)) {
                            atomicIntegerA18.getAndIncrement();
                            r9.A04("messaging.communitymessaging.channelorganization.manageinboxitemactions.deletechannelmanageitem.DeleteChannelManageItemImplementation", "getManageChannelItems");
                            String string2 = jze.A07.A00.getString(2132022364);
                            4OB r0 = 4OB.A08;
                            JVT jvt2 = new JVT();
                            jvt2.A01 = r0;
                            jvt2.A00 = 2;
                            jvt2.A02 = string2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA10.add(jvt2);
                            18n.A0h();
                            0sS.A0U(2);
                        }
                        while (true) {
                            int size = arrayListA10.size();
                            int i4 = jze.A00;
                            ?? r6 = i4;
                            if (i4 == -1) {
                                ?? A02 = Jze.A01(jze);
                                ?? r7 = A02;
                                if (Jze.A00(jze)) {
                                    r7 = A02 + 1;
                                }
                                jze.A00 = r7;
                                r6 = r7;
                            }
                            if (size >= r6) {
                                r9.A00();
                                for (JVT jvt3 : arrayListA10) {
                                    ?? r10 = jvt3.A02;
                                    5Dq r12 = jvt3.A01;
                                    if (r12 != null) {
                                        SpannableString spannableString = new SpannableString(r10);
                                        spannableString.setSpan(new ForegroundColorSpan(migColorScheme.FZ9(r12)), 0, r10.length(), 18);
                                        r10 = spannableString;
                                    }
                                    MenuItem menuItemAdd = xv3.add(0, jvt3.A00, 0, (CharSequence) r10);
                                    menuItemAdd.setContentDescription(001.A0j(" Button", 18m.A0m(menuItemAdd.getTitle())));
                                }
                                ((XOG) t7oA0t).A01 = new KBC(jKc, 1);
                                t7oA0t.A01();
                                return;
                            }
                            arrayListA10.add(null);
                        }
                    } catch (Throwable th) {
                        18n.A0h();
                        0sS.A0U(2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    r9.A00();
                    throw th2;
                }
                break;
            case 6:
                CommunityEditingProfileFragment communityEditingProfileFragment = (CommunityEditingProfileFragment) this.A01;
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A00;
                InputMethodManager inputMethodManagerA05 = HqF.A05(communityEditingProfileFragment);
                View view2 = ((Fragment) communityEditingProfileFragment).mView;
                inputMethodManagerA05.hideSoftInputFromWindow(view2 != null ? view2.getWindowToken() : null, 0);
                LithoView lithoView = communityEditingProfileFragment.A00;
                if (lithoView == null) {
                    Fv3.A18();
                } else {
                    2JR r13 = 2JR.A03;
                    1Rt r14 = 2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
                    MigColorScheme migColorScheme2 = communityEditingProfileFragment.A07;
                    if (migColorScheme2 == null) {
                        csz.A0x("colorScheme");
                    } else {
                        1Rt r15 = Fv5.A0X(r14, migColorScheme2);
                        ArrayList arrayListA0z = 001.A0z();
                        MigColorScheme migColorScheme3 = communityEditingProfileFragment.A07;
                        if (migColorScheme3 == null) {
                            csz.A0x("colorScheme");
                        } else {
                            arrayListA0z.add(new GWY((1Rt) null, 2HT.A02, migColorScheme3, r13, (Float) null));
                            lithoView.A11(new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r13, (5tT) null, (String) null, arrayListA0z, false));
                            JtH jtH = communityEditingProfileFragment.A01;
                            if (jtH == null) {
                                csz.A0x("profileCache");
                            } else {
                                IqN iqN = jtH.A01;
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
                                            long jA0A = HqC.A0A(community2);
                                            1Dx r16 = communityEditingProfileFragment.A0C;
                                            long jA03 = HqE.A03(r16);
                                            JtH jtH2 = communityEditingProfileFragment.A01;
                                            if (jtH2 == null) {
                                                csz.A0x("profileCache");
                                            } else {
                                                String strValueOf = String.valueOf(jtH2.A01.A00);
                                                JtH jtH3 = communityEditingProfileFragment.A01;
                                                if (jtH3 == null) {
                                                    csz.A0x("profileCache");
                                                } else {
                                                    String strValueOf2 = String.valueOf(jtH3.A01.A01);
                                                    String strValueOf3 = String.valueOf(iqN.A06);
                                                    String str10 = iqN.A02;
                                                    if (str10 != null) {
                                                        z3 = str10.length() > 0;
                                                    }
                                                    K0O.A01(k0o, strValueOf, strValueOf2, strValueOf3, 3, jA09, jA0A, jA03, z3);
                                                    19I.A0H(communityEditingProfileFragment.A0B);
                                                    Community community3 = communityEditingProfileFragment.A03;
                                                    if (community3 == null) {
                                                        csz.A0x("community");
                                                    } else {
                                                        long jA010 = HqC.A09(community3);
                                                        long jA04 = HqE.A03(r16);
                                                        String strValueOf4 = String.valueOf(iqN.A06);
                                                        String strValueOf5 = String.valueOf(iqN.A02);
                                                        JtH jtH4 = communityEditingProfileFragment.A01;
                                                        if (jtH4 != null) {
                                                            IqN iqN2 = jtH4.A01;
                                                            Long l3 = iqN2.A01;
                                                            Long l4 = iqN2.A00;
                                                            Hr9 hr9 = new Hr9(25, iqN, interfaceC6707NSb, communityEditingProfileFragment);
                                                            csz.A0q(interfaceC6707NSb, 0);
                                                            30y r17 = HqF.A06(interfaceC6707NSb);
                                                            5He r18 = ((MailboxFeature) r17).mMailboxApiHandleMetaProvider.Amp(0);
                                                            MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r18);
                                                            MailboxFutureImpl mailboxFutureImplA06 = 390.A05(r18, hr9);
                                                            if (r18.Faj(new KTM(r17, mailboxFutureImplA06, mailboxFutureImplA03, l4, l3, strValueOf4, strValueOf5, jA010, jA04))) {
                                                                return;
                                                            }
                                                            mailboxFutureImplA03.cancel(false);
                                                            mailboxFutureImplA06.cancel(false);
                                                            return;
                                                        }
                                                        csz.A0x("profileCache");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 7:
                Ixg ixg = (Ixg) this.A01;
                5KX r19 = ixg.A04;
                if (r19 != null) {
                    2Gk r20 = (2Gk) this.A00;
                    ThreadKey threadKey = ixg.A0D;
                    if (threadKey != null) {
                        Jpj jpj = (Jpj) 190.A03(115226);
                        ParcelableSecondaryData parcelableSecondaryData2 = ixg.A0K;
                        String str11 = null;
                        Community community4 = parcelableSecondaryData2 != null ? (Community) ParcelableSecondaryData.A00(parcelableSecondaryData2, Community.class, (String) null) : null;
                        FbUserSession fbUserSession5 = ixg.A03;
                        Context context4 = r20.A0D.A0B;
                        if (community4 != null) {
                            str7 = community4.A0a;
                            str11 = community4.A0Z;
                        } else {
                            str7 = null;
                        }
                        7Bs.A1O(fbUserSession5, context4, r19);
                        String strA0f = 18l.A0f();
                        0MK r21 = HqA.A09(jpj.A00);
                        HqJ.A01(context4, 2zL.A17, fbUserSession5, threadKey, str7, str11, strA0f, "community_settings", "community_member_list", "invite_button", Fv2.A00(66));
                        r21.get();
                        HqJ.A03(fbUserSession5, r19, JF3.A07, threadKey, str11, strA0f);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                csz.A0n(view);
                K3q k3qA0k = Fv7.A0k();
                B2t.A01(view);
                View rootView = view.getRootView();
                if (rootView != null && (viewFindFocus = rootView.findFocus()) != null) {
                    viewFindFocus.clearFocus();
                }
                Iwi iwi = (Iwi) this.A01;
                String str12 = iwi.A07;
                5eF r22 = iwi.A04;
                Long l5 = iwi.A06;
                Bundle bundleA06 = 001.A06();
                bundleA06.putString("community_creation_fragment_entry_point", str12);
                if (l5 != null) {
                    bundleA06.putLong("community_creation_preview_upgraded_from_group_thread_id", l5.longValue());
                }
                I17 i17 = new I17();
                i17.setArguments(bundleA06);
                if (r22 != null) {
                    i17.A06 = r22;
                }
                k3qA0k.A03((FbUserSession) this.A00, new CommunityMessagingLoggerModel(JHL.A0B, Jwe.A01(str12), (String) null, (String) null, (String) null, (String) null, "community_preview_button", "community_creation_sheet_guided", "render_community_creation_chat_bundle", (String) null, (String) null, (java.util.Map) null));
                K5L k5l = iwi.A03;
                csz.A0n(k5l);
                i17.A04 = k5l;
                iwi.A02.FtV(i17, "CommunityCreationPreviewFragment");
                return;
            case 9:
                RequestToJoinListItemImplementation requestToJoinListItemImplementation = (RequestToJoinListItemImplementation) this.A01;
                InterfaceC0803Kpt interfaceC0803Kpt = (InterfaceC0803Kpt) 19I.A0F(requestToJoinListItemImplementation.A03);
                fbUserSession = requestToJoinListItemImplementation.A02;
                threadSummary = requestToJoinListItemImplementation.A06;
                if (threadSummary == null) {
                    throw 001.A0Q("Required value was null.");
                }
                long j7 = threadSummary.A08;
                long jA01 = HqE.A01(threadSummary);
                C0280KYe c0280KYe = requestToJoinListItemImplementation.A07;
                if (c0280KYe == null) {
                    throw 001.A0Q("Required value was null.");
                }
                interfaceC0803Kpt.FSZ(fbUserSession, new KJn(this.A00, requestToJoinListItemImplementation, 3), threadSummary.A0e, j7, jA01, 7Bs.A07(c0280KYe.A03));
                k3yA0a = HqC.A0a(requestToJoinListItemImplementation.A05);
                z2 = false;
                K3q k3qA0W = HqC.A0W(k3yA0a.A00);
                String strA0Y = HqF.A0Y(threadSummary);
                String strA0l = HqA.A0l(threadSummary);
                String strA0q = HqD.A0q(threadSummary);
                if (z2) {
                    str5 = "accept_button";
                    str6 = "approve_member_join_request";
                } else {
                    str5 = "decline_button";
                    str6 = "decline_member_join_request";
                }
                k3qA0W.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0Y, strA0l, strA0q, (String) null, str5, "thread_member_requests_page", str6, (String) null, (String) null, K3y.A01(threadSummary)));
                return;
            case 10:
                RequestToJoinListItemImplementation requestToJoinListItemImplementation2 = (RequestToJoinListItemImplementation) this.A01;
                InterfaceC0803Kpt interfaceC0803Kpt2 = (InterfaceC0803Kpt) 19I.A0F(requestToJoinListItemImplementation2.A03);
                fbUserSession = requestToJoinListItemImplementation2.A02;
                threadSummary = requestToJoinListItemImplementation2.A06;
                if (threadSummary == null) {
                    throw 001.A0Q("Required value was null.");
                }
                long j8 = threadSummary.A08;
                long jA02 = HqE.A01(threadSummary);
                C0280KYe c0280KYe2 = requestToJoinListItemImplementation2.A07;
                if (c0280KYe2 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                interfaceC0803Kpt2.A5K(fbUserSession, new KJn(this.A00, requestToJoinListItemImplementation2, 4), threadSummary.A0e, j8, jA02, 7Bs.A07(c0280KYe2.A03));
                k3yA0a = HqC.A0a(requestToJoinListItemImplementation2.A05);
                z2 = true;
                K3q k3qA0W2 = HqC.A0W(k3yA0a.A00);
                String strA0Y2 = HqF.A0Y(threadSummary);
                String strA0l2 = HqA.A0l(threadSummary);
                String strA0q2 = HqD.A0q(threadSummary);
                if (z2) {
                    str5 = "accept_button";
                    str6 = "approve_member_join_request";
                } else {
                    str5 = "decline_button";
                    str6 = "decline_member_join_request";
                }
                k3qA0W2.A03(fbUserSession, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, strA0Y2, strA0l2, strA0q2, (String) null, str5, "thread_member_requests_page", str6, (String) null, (String) null, K3y.A01(threadSummary)));
                return;
            case 11:
                csz.A0n(view);
                IzP izP = (IzP) this.A01;
                OIO oio = izP.A03;
                InterfaceC0794Kpj interfaceC0794Kpj = izP.A02;
                MigColorScheme migColorScheme4 = izP.A05;
                interfaceC0794Kpj.F1o(oio, migColorScheme4);
                JYP.A00(view, migColorScheme4, 1BH.A01);
                return;
            case 12:
                csz.A0n(view);
                IzP izP2 = (IzP) this.A01;
                izP2.A02.EpF(view, izP2.A03, izP2.A05);
                return;
            case 13:
                csz.A0n(view);
                IzP izP3 = (IzP) this.A01;
                izP3.A02.F1o(izP3.A03, izP3.A05);
                return;
            case 14:
                JhF jhF = ((Iwk) this.A01).A02;
                User user3 = (User) this.A00;
                19p r23 = 18m.A0E();
                J3j j3j = jhF.A00;
                Context contextA0C = HqC.A0C(j3j, j3j.A05);
                FbUserSession fbUserSessionA0H = r23.A0H();
                csz.A0f(fbUserSessionA0H);
                18w r24 = 18w.A00(246847);
                1EC r25 = new 1EC(contextA0C, 116078);
                r24.get();
                new eSf(contextA0C, fbUserSessionA0H, user3, 1).A00();
                Jqc.A00(3FW.A03, fbUserSessionA0H, (Jqc) r25.get(), HqA.A0u(user3), "privacy_setting", QJC.A00(101), "confirmed", -1);
                return;
            case 15:
                csz.A0q(view, 0);
                RF6 rf6 = (RF6) this.A01;
                List<JlO> list = (List) this.A00;
                19I.A0H(rf6.A02);
                MigColorScheme migColorScheme5 = rf6.A03;
                t7oA0t = HqC.A0t(view, migColorScheme5);
                Xv3 xv4 = ((XOG) t7oA0t).A04;
                xv4.setGroupDividerEnabled(true);
                for (JlO jlO : list) {
                    int iChL = migColorScheme5.ChL();
                    SpannableString spannableString2 = new SpannableString(view.getContext().getString(jlO.A00));
                    HqE.A0w(spannableString2, iChL, 0);
                    MenuItem menuItemAdd2 = xv4.add(0, 0, 0, spannableString2);
                    menuItemAdd2.setIcon(19I.A07(rf6.A01).A0B(jlO.A01, iChL));
                    menuItemAdd2.setOnMenuItemClickListener(new KAC(view, jlO, 0));
                }
                t7oA0t.A00();
                t7oA0t.A01();
                return;
            case 16:
                DeletionFlowFragment deletionFlowFragment = (DeletionFlowFragment) this.A01;
                if (deletionFlowFragment.getContext() != null) {
                    7Bs.A0W(deletionFlowFragment.A0B).flowMarkPoint(deletionFlowFragment.A01, "thread_list_delete_click");
                    ImmutableSet immutableSet = (ImmutableSet) this.A00;
                    FbUserSession fbUserSession6 = deletionFlowFragment.A02;
                    if (fbUserSession6 == null) {
                        18k.A1I();
                    } else {
                        Object objA06 = 1DJ.A06(fbUserSession6, 115352);
                        19I r26 = 19h.A00(115585);
                        Context contextA0B = HqD.A0B(deletionFlowFragment);
                        MigColorScheme migColorScheme6 = deletionFlowFragment.A07;
                        if (migColorScheme6 != null) {
                            hvU = new HvU(contextA0B, migColorScheme6);
                            7Bs.A0W(deletionFlowFragment.A0B).flowMarkPoint(deletionFlowFragment.A01, "delete_popup_impression");
                            long j9 = deletionFlowFragment.A01;
                            int i5 = deletionFlowFragment.A00;
                            UserFlowLogger userFlowLoggerA0W = 7Bs.A0W(deletionFlowFragment.A0B);
                            csz.A0g(objA06);
                            csz.A0h(userFlowLoggerA0W);
                            userFlowLoggerA0W.flowAnnotate(j9, 0SF.A0V("e2ee_one_to_one_attempt_count_", i5), Jx4.A00(immutableSet, ThreadKey.A00(2Mq.A03)));
                            userFlowLoggerA0W.flowAnnotate(j9, 0SF.A0V("e2ee_group_attempt_count_", i5), Jx4.A00(immutableSet, ThreadKey.A00(2Mq.A02)));
                            userFlowLoggerA0W.flowAnnotate(j9, 0SF.A0V("open_one_to_one_attempt_count_", i5), Jx4.A00(immutableSet, ThreadKey.A00(2Mq.A0P)));
                            userFlowLoggerA0W.flowAnnotate(j9, 0SF.A0V("open_group_attempt_count_", i5), Jx4.A00(immutableSet, ThreadKey.A00(2Mq.A0E)));
                            int size2 = immutableSet.size();
                            Context contextRequireContext = deletionFlowFragment.requireContext();
                            String string3 = size2 == 1 ? contextRequireContext.getResources().getString(2132022475) : 4HW.A0y(contextRequireContext.getResources(), Integer.valueOf(size2), 2132022474);
                            csz.A0a(string3);
                            hvU.A0O(string3);
                            HqB.A0p(7Bs.A0A(deletionFlowFragment), hvU, 2132022444);
                            hvU.A0G(new K89(8, r26, immutableSet, deletionFlowFragment), 2132022472);
                            i = 2132022455;
                            k8aA00 = K8A.A00(deletionFlowFragment, 50);
                            hvU.A0F(k8aA00, i);
                            Fv4.A12(hvU);
                            return;
                        }
                        Fv3.A1B();
                    }
                    throw 0S4.createAndThrow();
                }
                return;
            case 17:
                AdditionalAction additionalAction = (AdditionalAction) this.A00;
                Jhk jhk = (Jhk) this.A01;
                if (additionalAction.A09) {
                    jhk.A00.A07(additionalAction);
                    return;
                }
                return;
            case 18:
                K5f k5f = (K5f) this.A01;
                String strA0b = ((CustomButton) this.A00).A01;
                FeedbackReportFragment feedbackReportFragment = k5f.A0F;
                if (feedbackReportFragment == null) {
                    throw 001.A0P();
                }
                if (URLUtil.isHttpUrl(strA0b) || URLUtil.isHttpsUrl(strA0b)) {
                    strA0b = 0SF.A0b("fb://faceweb/f?href=", strA0b);
                }
                Uri uriA04 = null;
                try {
                    uriA04 = 09E.A04(strA0b);
                    break;
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                feedbackReportFragment.A1o();
                if (uriA04 == null || (context2 = feedbackReportFragment.getContext()) == null) {
                    return;
                }
                0e7.A09(context2, 4HW.A0F(uriA04));
                return;
            case 19:
                K3m k3m = (K3m) this.A00;
                FeedbackReportFragment feedbackReportFragment2 = k3m.A07;
                if (feedbackReportFragment2 == null) {
                    throw 001.A0P();
                }
                k3m.A06.A03("victim_search_started");
                feedbackReportFragment2.A21((String) null, false);
                return;
            case 20:
                ((IyR) this.A01).A01.A00(((AutomatedResponseCustomQuestionModel) this.A00).A00);
                return;
            case 21:
                J3X j3x = (J3X) this.A01;
                JuO juO = j3x.A02;
                if (juO == null) {
                    csz.A0x("faqLogger");
                } else {
                    String str13 = j3x.A07;
                    if (str13 == null) {
                        HqA.A12();
                    } else {
                        FbUserSession fbUserSession7 = juO.A00;
                        0K2 r27 = 1Nf.A00(fbUserSession7).A5Z(18j.A00(2537));
                        if (r27.isSampled()) {
                            18k.A1M(r27, "business_inbox_faq");
                            HxY hxY = new HxY();
                            hxY.A07("entrypoint", JuO.A00(str13));
                            18o.A0I(r27, hxY, fbUserSession7);
                        }
                        BuS buS2 = j3x.A04;
                        if (buS2 == null) {
                            csz.A0x("faqDetailsStorageHandler");
                        } else {
                            AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = buS2.A00().A00;
                            if (automatedResponseCustomQuestionListModel == null || (immutableListOf = automatedResponseCustomQuestionListModel.A00) == null) {
                                immutableListOf = ImmutableList.of();
                            }
                            BuS buS3 = j3x.A04;
                            if (buS3 != null) {
                                if ("success".equals(((JVm) 1DJ.A06(buS3.A00, 116187)).A05)) {
                                    String str14 = j3x.A08;
                                    if (str14 == null) {
                                        csz.A0x("mode");
                                    } else if (str14.equals("edit")) {
                                        AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel2 = j3x.A03;
                                        if (automatedResponseCustomQuestionModel2 == null) {
                                            csz.A0x("editingFAQModel");
                                        } else {
                                            str4 = J3X.A04(j3x, automatedResponseCustomQuestionModel2, immutableListOf) ? "Disable update FAQ list since fetching faq details status is not success" : "Disable update FAQ list since editing faq is no valid";
                                            context = (Context) this.A00;
                                            str = j3x.A05;
                                            if (str == null) {
                                                csz.A0x("editingQuestion");
                                            } else {
                                                str2 = j3x.A06;
                                                if (str2 == null) {
                                                    csz.A0x("editingResponse");
                                                } else {
                                                    z = j3x.A09;
                                                    automatedResponseCustomQuestionModel = j3x.A03;
                                                    if (automatedResponseCustomQuestionModel == null) {
                                                        csz.A0x("editingFAQModel");
                                                    } else {
                                                        automatedResponseCustomQuestionModelA00 = JxM.A00(automatedResponseCustomQuestionModel, str, str2, z);
                                                        str3 = j3x.A08;
                                                        if (str3 == null) {
                                                            csz.A0x("mode");
                                                        } else {
                                                            interfaceC0743Kou = j3x.A0F;
                                                            automatedResponseCustomQuestionListModelA00 = Ja7.A00(automatedResponseCustomQuestionModelA00, immutableListOf, str3);
                                                            buS = j3x.A04;
                                                            if (buS == null) {
                                                                buS.A02(context, interfaceC0743Kou, automatedResponseCustomQuestionListModelA00);
                                                                return;
                                                            }
                                                            csz.A0x("faqDetailsStorageHandler");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        context = (Context) this.A00;
                                        str = j3x.A05;
                                        if (str == null) {
                                            csz.A0x("editingQuestion");
                                        } else {
                                            str2 = j3x.A06;
                                            if (str2 == null) {
                                                csz.A0x("editingResponse");
                                            } else {
                                                z = j3x.A09;
                                                automatedResponseCustomQuestionModel = j3x.A03;
                                                if (automatedResponseCustomQuestionModel == null) {
                                                    csz.A0x("editingFAQModel");
                                                } else {
                                                    automatedResponseCustomQuestionModelA00 = JxM.A00(automatedResponseCustomQuestionModel, str, str2, z);
                                                    str3 = j3x.A08;
                                                    if (str3 == null) {
                                                        csz.A0x("mode");
                                                    } else {
                                                        interfaceC0743Kou = j3x.A0F;
                                                        automatedResponseCustomQuestionListModelA00 = Ja7.A00(automatedResponseCustomQuestionModelA00, immutableListOf, str3);
                                                        buS = j3x.A04;
                                                        if (buS == null) {
                                                            buS.A02(context, interfaceC0743Kou, automatedResponseCustomQuestionListModelA00);
                                                            return;
                                                        }
                                                        csz.A0x("faqDetailsStorageHandler");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                J3X.A02(j3x, str4);
                                return;
                            }
                            csz.A0x("faqDetailsStorageHandler");
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 22:
                19I r28 = (19I) this.A00;
                Gq9 gq11 = MigBottomSheetDialogFragment.A00;
                19I.A0H(r28);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A01;
                2Or r29 = 2Or.A08(HqB.A05(baseMigBottomSheetDialogFragment.fbUserSession));
                if (0K2.A00(r29)) {
                    r29.A0F("event", "new_friend_bump_education_sheet_ok_button_click");
                    r29.EAs();
                }
                Context contextRequireContext2 = baseMigBottomSheetDialogFragment.requireContext();
                baseMigBottomSheetDialogFragment.A1O();
                Fv7.A16(contextRequireContext2, JZa.A00(contextRequireContext2, "new_friend_bump_sheet", (String) null));
                return;
            case 23:
                I0E i0e = ((IzA) this.A01).A03.A01;
                JL9 jl9 = i0e.A05;
                if (jl9 == null) {
                    csz.A0x("unreadReelsLogger");
                } else {
                    0K2 r30 = 1Nf.A00(jl9.A00).A5Z("messenger_reels_recap_click_event");
                    if (r30.isSampled()) {
                        r30.A7o(2bI.A05, "event_type");
                        HyM hyM = new HyM();
                        18n.A0w(2bL.A0T, hyM);
                        r30.A9z(hyM, "surface");
                        HyO hyO = new HyO();
                        hyO.A01(2bQ.A07, "type");
                        HyN hyN = new HyN();
                        hyN.A01(2lG.A0P, "type");
                        hyO.A02(hyN, "button");
                        HqB.A0u(r30, hyO);
                    }
                    5KX r31 = i0e.A01;
                    if (r31 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r31.E4M()) {
                            return;
                        }
                        5KX r32 = i0e.A01;
                        if (r32 != null) {
                            r32.FUk("UnreadReelsViewerFragment");
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                }
                throw 0S4.createAndThrow();
            case 24:
                I0E i0e2 = ((IzA) this.A01).A03.A01;
                MontageProgressIndicatorView montageProgressIndicatorView = i0e2.A03;
                if (montageProgressIndicatorView != null && (valueAnimator = montageProgressIndicatorView.A02) != null) {
                    valueAnimator.cancel();
                }
                Gq9 gq12 = MigBottomSheetDialogFragment.A00;
                JiV jiV = i0e2.A07;
                if (jiV == null) {
                    csz.A0x("unreadReelsViewerActionMenuListener");
                    throw 0S4.createAndThrow();
                }
                UnreadReelsViewerActionMenuDialogFragment unreadReelsViewerActionMenuDialogFragment = new UnreadReelsViewerActionMenuDialogFragment();
                unreadReelsViewerActionMenuDialogFragment.A00 = jiV;
                unreadReelsViewerActionMenuDialogFragment.A1L(i0e2.getChildFragmentManager(), "UnreadReelsViewerFragment");
                return;
            case 25:
                ThreadManagerSeeAllFragment threadManagerSeeAllFragment = (ThreadManagerSeeAllFragment) this.A01;
                AbstractCollection abstractCollection = (AbstractCollection) this.A00;
                FbUserSession fbUserSession8 = threadManagerSeeAllFragment.A00;
                if (fbUserSession8 == null) {
                    18k.A1I();
                } else {
                    19I r33 = 1DJ.A01(fbUserSession8, 115217);
                    Context contextA0B2 = HqD.A0B(threadManagerSeeAllFragment);
                    MigColorScheme migColorScheme7 = threadManagerSeeAllFragment.A04;
                    if (migColorScheme7 != null) {
                        hvU = new HvU(contextA0B2, migColorScheme7);
                        hvU.A0O(7Bs.A0A(threadManagerSeeAllFragment).getQuantityString(2131886518, abstractCollection.size(), 001.A1Y(abstractCollection.size())));
                        HqB.A0p(7Bs.A0A(threadManagerSeeAllFragment), hvU, 2132039284);
                        hvU.A0G(new K89(13, r33, abstractCollection, threadManagerSeeAllFragment), 2132039286);
                        i = 2132039285;
                        k8aA00 = K81.A00;
                        hvU.A0F(k8aA00, i);
                        Fv4.A12(hvU);
                        return;
                    }
                    Fv3.A1B();
                }
                throw 0S4.createAndThrow();
            case 26:
                csz.A0n(view);
                LegacyMigBottomSheetDialogFragment legacyMigBottomSheetDialogFragment = ((7l8) this.A01).A00;
                if (legacyMigBottomSheetDialogFragment != null) {
                    legacyMigBottomSheetDialogFragment.A1O();
                }
                ((HCN) this.A00).A01.onClick(view);
                return;
            default:
                Jj3 jj3 = ((GVM) this.A01).A01;
                String str15 = (String) Fv3.A0w(this.A00);
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet = jj3.A00;
                Gq9 gq13 = MigBottomSheetDialogFragment.A00;
                0V3 r34 = metaAiThreadSummaryBottomSheet.A09;
                LDP ldp = (LDP) r34.getValue();
                if (!ldp.A07.A1G()) {
                    long j10 = ((C2359Lai) ldp.A0M.getValue()).A00;
                    if (j10 > 0) {
                        ((C5325MmU) ((MetaAiThreadSummaryRepository) ldp.A0E.getValue()).A0C.getValue()).A09(new C0245KWv(), String.valueOf(j10), str15, true);
                    }
                }
                LDP ldp2 = (LDP) r34.getValue();
                5ru r35 = (5ru) 18k.A0q(ldp2.A0D);
                List listA0E = 3Bc.A0E(str15);
                String str16 = ldp2.A0A;
                csz.A0f(listA0E);
                r35.A00.A01(0Rv.A00, 6L, 4L, str16, listA0E, 10L, 22L);
                ldp2.A0F.invoke();
                return;
        }
    }
}
