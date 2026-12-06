package X;

import android.app.Application;
import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel;
import com.facebook.messaging.sharedalbum.nux.SharedAlbumNuxFragment;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.quickfilterchip.SharedByParticipantPickerFragment;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.media.quickfilterchip.OmSharedByParticipantPickerFragment;
import com.facebook.messaging.sharedcontent.plugins.media.tabcontent.SharedMediaTabContentImplementation;
import com.facebook.messaging.sharedcontent.tlccontroller.TlcOpenThreadMediaGalleryActivity;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;
import com.facebook.messaging.wellbeing.selfremediation.block.group.groupwarning.WarningBottomSheetFragment;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.bannercta.ProactiveWarningOpenThreadBannerCtaHandlerImplementation;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Klo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0597Klo extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0597Klo(Object obj, Object obj2, int i) {
        super(1);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public static C0597Klo A00(Object obj, Object obj2, int i) {
        return new C0597Klo(obj, obj2, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.Map] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        boolean z;
        InterfaceC1341Kya interfaceC1341KyaAHg;
        InterfaceC1340KyZ interfaceC1340KyZC4B;
        L3R l3rAK9;
        String id;
        String strA0v;
        InterfaceC1347Kyg interfaceC1347Kyg;
        InterfaceC1346Kyf interfaceC1346KyfCFT;
        Context context;
        String str;
        Long lA1S;
        User user;
        Capabilities capabilities;
        String str2;
        Long lA1S2;
        User user2;
        User user3;
        String str3;
        Long lA1S3;
        String str4;
        String str5;
        3X8 r2;
        3Wy r3;
        Long l;
        InterfaceC1358Kyr interfaceC1358Kyr;
        HwK hwK;
        0YG r7;
        SharedByParticipantPickerFragment omSharedByParticipantPickerFragment;
        boolean z2;
        2D6 r4;
        switch (this.$t) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                J3L j3l = (J3L) this.A01;
                19I.A0H(j3l.A04);
                if (j3l.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (18k.A1Y(1B2.A06(), 72344420544168187L)) {
                    JkO jkO = (JkO) 19I.A0F(j3l.A02);
                    FbUserSession fbUserSession = j3l.A00;
                    if (fbUserSession == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    KdM kdM = (KdM) this.A00;
                    csz.A0f(kdM);
                    0MK r5 = jkO.A00.A00;
                    2D6 r23 = 2Cw.A00(new 2D4((1RK) 1DJ.A06(fbUserSession, 164793)), (2Cw) r5.get());
                    boolean zA1Y = 18k.A1Y(19I.A09(jkO.A01), 72344420543971576L);
                    2Cw r8 = (2Cw) r5.get();
                    if (!zBooleanValue) {
                        z2 = true;
                        r4 = new 2D6(false, true, true, true, true, true);
                    } else if (zA1Y) {
                        z2 = true;
                        r4 = new 2D6(true, true, false, true, true, true);
                    } else {
                        z2 = true;
                        r4 = new 2D6(true, false, false, true, true, true);
                    }
                    r8.A00.set(z2);
                    2Cw.A03(fbUserSession, r4, r8);
                    1xf r9 = new 1xf();
                    K1t k1t = (K1t) 1DJ.A06(fbUserSession, 115307);
                    K30 k30 = (K30) 18k.A0n(k1t.A02);
                    FbUserSession fbUserSession2 = k1t.A00;
                    Application applicationA00 = 0ZN.A00();
                    csz.A0q(fbUserSession2, 0);
                    072 r10 = 7Br.A0K(GraphQlCallInput.A02, 18l.A0f(), "client_mutation_id");
                    GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r10, bool, 7Bq.A00(234));
                    GraphQlQueryParamSet.A00(r10, graphQlQueryParamSetA0A, "data");
                    1wa.A03(1Ef.A01(1EX.A02()), new 6Ca(new KfD(jkO, null, r9), new 6Ca(new C0426Kez(fbUserSession, r23, jkO, (5Bx) null, kdM, r9), new fvC(KfD.A00(new fvE(K30.A00(applicationA00, fbUserSession2, 1cj.A00(graphQlQueryParamSetA0A, new 1cl(gGm.class, "FbQuicksnapSetInstantsOptOutMutation", (String) null, "data", "fbandroid", C0536Kjf.A00, -1374885633, 32, 336058511L, 336058511L, false)), k30), k30, 40), 15), 60), 4), 0));
                } else {
                    j3l.A1q();
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (18m.A1Z((AtomicBoolean) this.A00)) {
                    ((5Bx) this.A01).resumeWith(obj);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Gjw gjw = (Gjw) obj;
                csz.A0n(gjw);
                J3l j3l2 = (J3l) this.A01;
                j3l2.A03 = gjw;
                gjw.addResultCallback(HqT.A01(this.A00, j3l2, 75));
                return Unit.INSTANCE;
            case 3:
                Iyf iyf = (Iyf) this.A01;
                long j = Iyf.A0B;
                JkP jkP = iyf.A06;
                UnreadReelModel unreadReelModel = (UnreadReelModel) this.A00;
                int i = iyf.A01;
                csz.A0n(unreadReelModel);
                I0E i0e = jkP.A01;
                JL9 jl9 = i0e.A05;
                if (jl9 == null) {
                    csz.A0x("unreadReelsLogger");
                    throw 0S4.createAndThrow();
                }
                String str6 = unreadReelModel.D0G().A02;
                FbUserSession fbUserSession3 = jl9.A00;
                0K2 r6 = 1Nf.A00(fbUserSession3).A5Z("messenger_reels_recap_click_event");
                if (r6.isSampled()) {
                    1DJ.A06(fbUserSession3, 164449);
                    if (18k.A1Y(1B2.A06(), 72340589433723444L)) {
                        str6 = null;
                    }
                    r6.A7o(2bI.A05, "event_type");
                    HyM hyM = new HyM();
                    18n.A0w(2bL.A0T, hyM);
                    r6.A9z(hyM, "surface");
                    HyO hyO = new HyO();
                    HqA.A19(2bQ.A0r, hyO);
                    HyQ hyQ = new HyQ();
                    hyQ.A06("id", str6 != null ? 18l.A0Z(str6) : null);
                    hyO.A02(hyQ, "user");
                    HyP hyP = new HyP();
                    hyP.A06("relative_position", 18k.A0k(i));
                    hyO.A02(hyP, "ranking");
                    HqB.A0u(r6, hyO);
                }
                9F4 r11 = Fv7.A0n();
                FbUserSession fbUserSession4 = i0e.A00;
                if (fbUserSession4 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                r11.A0I(18l.A08(jkP.A00), 4HW.A0G(unreadReelModel.Dhm()), fbUserSession4, "UnreadReelsViewerFragment.onClickReel");
                return Unit.INSTANCE;
            case 4:
            case 8:
            case 9:
            default:
                ((Ixw) this.A01).A01.A00.ETK();
                return Unit.INSTANCE;
            case 5:
                63B r12 = (63B) obj;
                InterfaceC1344Kyd interfaceC1344KydBL0 = null;
                if (r12 != null && (interfaceC1347Kyg = (InterfaceC1347Kyg) r12.Cue()) != null && (interfaceC1346KyfCFT = interfaceC1347Kyg.CFT()) != null) {
                    interfaceC1344KydBL0 = interfaceC1346KyfCFT.AHe().BL0();
                }
                if (interfaceC1344KydBL0 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                if (interfaceC1344KydBL0.BZF().size() <= 0) {
                    throw 18k.A0j();
                }
                InterfaceC1342Kyb interfaceC1342KybC1W = ((InterfaceC1343Kyc) QJb.A0x(interfaceC1344KydBL0.BZF())).C1W();
                if (interfaceC1342KybC1W == null || (interfaceC1341KyaAHg = interfaceC1342KybC1W.AHg()) == null || (interfaceC1340KyZC4B = interfaceC1341KyaAHg.C4B()) == null || (l3rAK9 = interfaceC1340KyZC4B.AK9()) == null || (id = l3rAK9.getId()) == null) {
                    throw 001.A0Q("Required value was null.");
                }
                User userA00 = ((BHv) 18k.A0n(((UeQ) this.A01).A02)).A00((FbUserSession) this.A00, 4HW.A0U(id));
                return (userA00 == null || (strA0v = HqA.A0v(userA00)) == null) ? l3rAK9.D1x() : strA0v;
            case 6:
                JiW jiW = ((Iwp) this.A01).A03;
                if (jiW != null) {
                    7js.A05(jiW.A00, false);
                }
                return Unit.INSTANCE;
            case 7:
                ((fum) this.A00).invoke(this.A01, obj);
                return Unit.INSTANCE;
            case 10:
                csz.A0n(obj);
                ANR.A0T(A00(this.A00, this.A01, 9)).A00(obj);
                return Unit.INSTANCE;
            case 11:
                93N r0 = ((Isy) this.A01).A01;
                r0.A00.FGn(r0.A01);
                return Unit.INSTANCE;
            case 12:
                if (001.A00(obj) == 0) {
                    ((2Vu) this.A00).A02(2ZT.A0I((5aO) this.A01, 2132037857));
                }
                return Unit.INSTANCE;
            case 13:
                SharedAlbumNuxFragment sharedAlbumNuxFragment = (SharedAlbumNuxFragment) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                ThreadKey threadKey = sharedAlbumNuxFragment.A00;
                if (threadKey != null) {
                    C0089KQr c0089KQr = (C0089KQr) this.A01;
                    K1e k1e = (K1e) 19I.A0F(sharedAlbumNuxFragment.A02);
                    FbUserSession fbUserSession5 = c0089KQr.A00;
                    if (sharedAlbumNuxFragment.A01) {
                        1Dh r13 = K1e.A06;
                        0MK r14 = k1e.A02.A00;
                        int iA05 = 18k.A05(18k.A0b(r14), r13) + 1;
                        5jn r1 = 18n.A0D(r14);
                        r1.FOt(r13, iA05);
                        r1.commit();
                    }
                    19I.A0H(k1e.A03);
                    UwF.A03(UAW.A0A, fbUserSession5, threadKey, "impression", "none", 0L);
                }
                return Unit.INSTANCE;
            case 14:
                Function0 function0 = (Function0) obj;
                csz.A0n(function0);
                AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = (AdvancedCryptoSharedMediaTabContentImplementation) this.A01;
                advancedCryptoSharedMediaTabContentImplementation.A0J.A0L(advancedCryptoSharedMediaTabContentImplementation.A04, "shared_by");
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                r7 = advancedCryptoSharedMediaTabContentImplementation.A01;
                K5y k5y = advancedCryptoSharedMediaTabContentImplementation.A0E;
                Set set = advancedCryptoSharedMediaTabContentImplementation.A0U;
                Function1 function1 = (Function1) this.A00;
                HqN hqNA05 = HqN.A05(advancedCryptoSharedMediaTabContentImplementation, 74);
                Hqz hqzA02 = Hqz.A02(advancedCryptoSharedMediaTabContentImplementation, 45);
                18n.A1B(r7, k5y, set, function1);
                omSharedByParticipantPickerFragment = new SharedByParticipantPickerFragment();
                omSharedByParticipantPickerFragment.A00 = k5y;
                omSharedByParticipantPickerFragment.A01 = set;
                omSharedByParticipantPickerFragment.A05 = function1;
                omSharedByParticipantPickerFragment.A03 = hqNA05;
                omSharedByParticipantPickerFragment.A04 = hqzA02;
                omSharedByParticipantPickerFragment.A02 = function0;
                omSharedByParticipantPickerFragment.A1L(r7, "SharedByParticipantPickerFragment");
                return Unit.INSTANCE;
            case 15:
                ThreadKey threadKey2 = (ThreadKey) obj;
                csz.A0n(threadKey2);
                190.A03(115675);
                ANR.A1M(this.A00, Jxa.A00(((AdvancedCryptoSharedMediaTabContentImplementation) this.A01).A0C.A0B, threadKey2, true));
                return Unit.INSTANCE;
            case 16:
                ThreadKey threadKey3 = (ThreadKey) obj;
                csz.A0q(threadKey3, 0);
                AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation2 = (AdvancedCryptoSharedMediaTabContentImplementation) this.A01;
                7Bt.A0g((19I) this.A00).A0A(advancedCryptoSharedMediaTabContentImplementation2.A0C.A0B, TlcOpenThreadMediaGalleryActivity.A1H(advancedCryptoSharedMediaTabContentImplementation2.A0C.A0B, threadKey3, true, false));
                return Unit.INSTANCE;
            case 17:
                Function0 function2 = (Function0) obj;
                csz.A0n(function2);
                SharedMediaTabContentImplementation sharedMediaTabContentImplementation = (SharedMediaTabContentImplementation) this.A01;
                sharedMediaTabContentImplementation.A0T.A0L(sharedMediaTabContentImplementation.A06, "shared_by");
                Gq9 gq11 = MigBottomSheetDialogFragment.A00;
                r7 = sharedMediaTabContentImplementation.A01;
                K1z k1z = sharedMediaTabContentImplementation.A0J;
                Set set2 = sharedMediaTabContentImplementation.A0d;
                Function1 function3 = (Function1) this.A00;
                HqN hqNA06 = HqN.A05(sharedMediaTabContentImplementation, 88);
                Hqz hqzA03 = Hqz.A02(sharedMediaTabContentImplementation, 59);
                18n.A1B(r7, k1z, set2, function3);
                omSharedByParticipantPickerFragment = new OmSharedByParticipantPickerFragment();
                ((OmSharedByParticipantPickerFragment) omSharedByParticipantPickerFragment).A00 = k1z;
                ((OmSharedByParticipantPickerFragment) omSharedByParticipantPickerFragment).A01 = set2;
                ((OmSharedByParticipantPickerFragment) omSharedByParticipantPickerFragment).A05 = function3;
                ((OmSharedByParticipantPickerFragment) omSharedByParticipantPickerFragment).A03 = hqNA06;
                ((OmSharedByParticipantPickerFragment) omSharedByParticipantPickerFragment).A04 = hqzA03;
                ((OmSharedByParticipantPickerFragment) omSharedByParticipantPickerFragment).A02 = function2;
                omSharedByParticipantPickerFragment.A1L(r7, "SharedByParticipantPickerFragment");
                return Unit.INSTANCE;
            case 18:
                2np r15 = (2np) this.A00;
                if (!Fv7.A1a(r15)) {
                    r15.A01();
                    GWK gwk = (GWK) this.A01;
                    long j2 = GWK.A04;
                    gwk.A03.invoke();
                }
                return Unit.INSTANCE;
            case 19:
                hwK = (HwK) this.A01;
                IpL ipL = (IpL) this.A00;
                csz.A0n(ipL);
                if (18m.A1b(hwK.A02)) {
                    hwK.A01.add(ipL.A03);
                    HwK.A00(hwK);
                }
                return Unit.INSTANCE;
            case 20:
                hwK = (HwK) this.A01;
                IpL ipL2 = (IpL) this.A00;
                csz.A0n(ipL2);
                hwK.A01.remove(ipL2.A03);
                HwK.A00(hwK);
                return Unit.INSTANCE;
            case 21:
                63B r16 = (63B) obj;
                Boolean boolValueOf = (r16 == null || (interfaceC1358Kyr = (InterfaceC1358Kyr) r16.Cue()) == null) ? null : Boolean.valueOf(interfaceC1358Kyr.Cug());
                ((655) this.A00).onSuccess(boolValueOf);
                HqA.A1N(this.A01, boolValueOf);
                return Unit.INSTANCE;
            case 22:
                Throwable th = (Throwable) obj;
                csz.A0n(th);
                ((655) this.A00).Edf(th);
                ((3Bl) this.A01).setException(th);
                return Unit.INSTANCE;
            case 23:
                int iA00 = 001.A00(obj);
                FbUserSession fbUserSession6 = (FbUserSession) this.A00;
                boolean zA1S = 18n.A1S(18l.A0I(), false);
                if (iA00 == 3) {
                    if (zA1S) {
                        195.A02(99367);
                        str4 = "longpressinbox:favorite";
                        csz.A0q(fbUserSession6, 0);
                        r2 = 3X8.A03;
                        r3 = 3Wy.A02;
                        l = null;
                        str5 = "";
                        7he.A00(r2, r3, fbUserSession6, l, str5, "INBOX", str4, l);
                    }
                } else if (zA1S) {
                    195.A02(99367);
                    str4 = "longpressinbox:favorite";
                    csz.A0q(fbUserSession6, 0);
                    str5 = "thread_pinned";
                    r2 = 3X8.A08;
                    r3 = 3Wy.A03;
                    l = null;
                    7he.A00(r2, r3, fbUserSession6, l, str5, "INBOX", str4, l);
                }
                return Unit.INSTANCE;
            case 24:
                Iyq iyq = (Iyq) this.A01;
                if (iyq.A07 != null) {
                    2np r17 = (2np) this.A00;
                    if (!Fv7.A1a(r17)) {
                        r17.A01();
                        iyq.A07.run();
                    }
                }
                return Unit.INSTANCE;
            case 25:
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) obj;
                csz.A0n(mailboxObservableImpl);
                K4s k4s = (K4s) this.A01;
                mailboxObservableImpl.addResultCallback(19I.A0G(k4s.A01), new HqT((InterfaceC0691Ko4) this.A00, k4s, 88));
                return Unit.INSTANCE;
            case 26:
                7kr r18 = ((Iyb) this.A01).A03.A00;
                7kq r19 = r18.A00;
                if (r19 != null) {
                    FbUserSession fbUserSession7 = r18.A04;
                    if (r19.A06 && r19.A07) {
                        User user4 = r19.A02;
                        long jLongValue = (user4 == null || (str3 = user4.A18) == null || (lA1S3 = Skh.A1S(str3)) == null) ? -1L : lA1S3.longValue();
                        7kq.A02(r19);
                        K4H.A00(fbUserSession7, "block_component", r19.A0G, jLongValue);
                        if (((Htn) r19).A00 != null && (user3 = r19.A02) != null) {
                            7kr r20 = (7kr) r19.A0j();
                            MigColorScheme migColorScheme = r19.A01;
                            csz.A0q(migColorScheme, 1);
                            LithoView lithoViewA00 = r20.A09.A00();
                            csz.A0p(lithoViewA00);
                            1PS r21 = lithoViewA00.A0B;
                            19I.A0H(r20.A06);
                            HvU hvUA03 = 7lj.A03(r21.A0B, migColorScheme);
                            hvUA03.A0L(2132039872);
                            hvUA03.A0C(Fv4.A0n(r21, user3.A0b.displayName, 2132039871));
                            hvUA03.A0D(true);
                            hvUA03.A04(new K6U(user3, r20, 3));
                            hvUA03.A0F(new K88(user3, r20, 41), 2132020251);
                            K88.A00(hvUA03, user3, r20, 42, 2132039870);
                            Fv4.A12(hvUA03);
                        }
                    } else if (((Htn) r19).A00 != null && (user2 = r19.A02) != null) {
                        7kr r22 = (7kr) r19.A0j();
                        K5p.A02(r22.A03, r22.A04, r19.A00, JGJ.A0Z, (K5p) 18k.A0q(r22.A0B), user2);
                    }
                }
                return Unit.INSTANCE;
            case 27:
                7kr r24 = ((Iyb) this.A01).A03.A00;
                7kq r25 = r24.A00;
                if (r25 != null) {
                    FbUserSession fbUserSession8 = r24.A04;
                    if (r25.A06 && r25.A07) {
                        User user5 = r25.A02;
                        long jLongValue2 = (user5 == null || (str2 = user5.A18) == null || (lA1S2 = Skh.A1S(str2)) == null) ? -1L : lA1S2.longValue();
                        7kq.A02(r25);
                        K4H.A00(fbUserSession8, "report_component", r25.A0G, jLongValue2);
                    } else if (((Htn) r25).A00 != null && (user = r25.A02) != null) {
                        7kr r26 = (7kr) r25.A0j();
                        ThreadSummary threadSummary = r25.A00;
                        InterfaceC0804Kpu interfaceC0804KpuA00 = Fv7.A0m().A00(r26.A02);
                        190.A03(115111);
                        if (threadSummary == null || ((capabilities = threadSummary.A0y) != null && capabilities.A00(30))) {
                            ThreadKey threadKeyA03 = ((8DA) 19I.A0F(r26.A07)).A03(7Bs.A07(user));
                            if (threadKeyA03 == null) {
                                throw 001.A0P();
                            }
                            interfaceC0804KpuA00.FtL(r26.A03, fbUserSession8, threadKeyA03, threadSummary, AOv.A03);
                        } else {
                            AOx aOxA00 = ((AOw) 190.A03(99598)).A00(fbUserSession8, threadSummary, 0Rv.A00);
                            if (aOxA00 != null) {
                                interfaceC0804KpuA00.FtR(r26.A03, fbUserSession8, aOxA00, threadSummary, AOv.A03);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 28:
                7kr r27 = ((Iyb) this.A01).A03.A00;
                7kq r28 = r27.A00;
                if (r28 != null) {
                    FbUserSession fbUserSession9 = r27.A04;
                    if (((Htn) r28).A00 != null) {
                        if (r28.A07) {
                            r28.A04 = true;
                            r28.A03 = "warning_dismissed";
                            User user6 = r28.A02;
                            long jLongValue3 = (user6 == null || (str = user6.A18) == null || (lA1S = Skh.A1S(str)) == null) ? -1L : lA1S.longValue();
                            7kq.A02(r28);
                            K4H.A00(fbUserSession9, "dismiss_component", r28.A0G, jLongValue3);
                            7kq.A01(fbUserSession9, r28, Nc0.A00(364));
                        }
                        ((7kr) r28.A0j()).A09.A02();
                    }
                }
                return Unit.INSTANCE;
            case 29:
                1R7 r29 = Fv3.A0L(obj);
                Jmd jmd = ((Ixb) this.A01).A02;
                View viewA00 = r29.A00();
                if (jmd != null && (context = (Context) jmd.A04.get()) != null) {
                    FbUserSession fbUserSession10 = jmd.A01;
                    0YG r30 = jmd.A00;
                    ThreadKey threadKey4 = jmd.A02;
                    HqE.A0P(fbUserSession10, threadKey4).A00(new KKQ(context, viewA00, r30, fbUserSession10, fbUserSession10, threadKey4, jmd.A03, 0));
                }
                return Unit.INSTANCE;
            case 30:
                MZN mzn = (MZN) obj;
                csz.A0n(mzn);
                Jme jme = ((Ixb) this.A01).A03;
                View viewA01 = mzn.A00();
                if (jme != null) {
                    Context context2 = (Context) jme.A04.get();
                    if (context2 != null) {
                        FbUserSession fbUserSession11 = jme.A01;
                        0YG r31 = jme.A00;
                        ThreadKey threadKey5 = jme.A02;
                        HqE.A0P(fbUserSession11, threadKey5).A00(new KKQ(context2, viewA01, r31, fbUserSession11, fbUserSession11, threadKey5, jme.A03, 1));
                    }
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 31:
                boolean zA1V = 001.A1V(obj);
                AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = (AdvancedSafeBrowsingUrlSyncHandler) this.A01;
                if (zA1V) {
                    AdvancedSafeBrowsingUrlSyncHandler.A04((L6R) this.A00, advancedSafeBrowsingUrlSyncHandler);
                } else {
                    AdvancedSafeBrowsingUrlSyncHandler.A09(advancedSafeBrowsingUrlSyncHandler, 001.A0Q("Failed to delete decisions"), 970334098);
                }
                return Unit.INSTANCE;
            case 32:
                Throwable th2 = (Throwable) obj;
                csz.A0n(th2);
                0sS.A0H(7Bq.A00(316), "Uncaught exception during downloading black hole url from server", th2);
                AdvancedSafeBrowsingUrlSyncHandler.A07((AdvancedSafeBrowsingUrlSyncHandler) this.A01, (InterfaceC0694Ko7) this.A00, 0SF.A0b(7Bq.A00(771), th2.getMessage()));
                return Unit.INSTANCE;
            case 33:
                ANS.A0J().A05(new RunnableC0377Kby((St1) this.A01, (Kn2) this.A00, 001.A1V(obj)));
                return Unit.INSTANCE;
            case 34:
                WarningBottomSheetFragment warningBottomSheetFragment = ((Iwb) this.A01).A01.A00;
                Gq9 gq12 = MigBottomSheetDialogFragment.A00;
                J1O j1o = warningBottomSheetFragment.A00;
                if (j1o != null) {
                    FbUserSession fbUserSession12 = ((BaseMigBottomSheetDialogFragment) warningBottomSheetFragment).fbUserSession;
                    csz.A0n(fbUserSession12);
                    KCO kco = (KCO) 19I.A0F(j1o.A02);
                    0YG r32 = j1o.A01;
                    ThreadSummary threadSummary2 = j1o.A07;
                    csz.A0o(r32);
                    csz.A0f(threadSummary2);
                    kco.A02(r32, fbUserSession12, (InterfaceC0777KpS) null, threadSummary2, (InterfaceC0755Kp6) null);
                    j1o.A08.A04(fbUserSession12);
                    Fv3.A1V(j1o.A0j());
                }
                return Unit.INSTANCE;
            case 35:
                WarningBottomSheetFragment warningBottomSheetFragment2 = ((Iwb) this.A01).A01.A00;
                Gq9 gq13 = MigBottomSheetDialogFragment.A00;
                J1O j1o2 = warningBottomSheetFragment2.A00;
                if (j1o2 != null) {
                    FbUserSession fbUserSession13 = ((BaseMigBottomSheetDialogFragment) warningBottomSheetFragment2).fbUserSession;
                    csz.A0n(fbUserSession13);
                    j1o2.A06.A00.invoke();
                    Fv3.A1V(j1o2.A0j());
                    j1o2.A08.A03(fbUserSession13);
                }
                return Unit.INSTANCE;
            case 36:
                KGK kgk = (KGK) obj;
                csz.A0n(kgk);
                ProactiveWarningOpenThreadBannerCtaHandlerImplementation proactiveWarningOpenThreadBannerCtaHandlerImplementation = (ProactiveWarningOpenThreadBannerCtaHandlerImplementation) this.A01;
                ThreadSummary threadSummary3 = (ThreadSummary) this.A00;
                ProactiveWarningInfo proactiveWarningInfo = kgk.A00;
                if (csz.areEqual(kgk.A01, threadSummary3.A0e) && proactiveWarningInfo.A00 == 0) {
                    AtomicReference atomicReference = proactiveWarningOpenThreadBannerCtaHandlerImplementation.A0A;
                    fum fumVar = (fum) atomicReference.get();
                    if (fumVar != null) {
                        fumVar.invoke(proactiveWarningInfo, threadSummary3);
                    }
                    atomicReference.set(null);
                    ((BFn) 19I.A0F(proactiveWarningOpenThreadBannerCtaHandlerImplementation.A03)).A00();
                }
                return Unit.INSTANCE;
            case 37:
                ((It6) this.A01).A01.A00.onClick(Fv3.A0L(obj).A00());
                return Unit.INSTANCE;
            case 38:
                ((Function1) this.A00).invoke(((GZA) this.A01).A02);
                return Unit.INSTANCE;
        }
    }
}
