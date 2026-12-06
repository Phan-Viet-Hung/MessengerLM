package X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.fds.instantfeedback.FDSInstantFeedback;
import com.facebook.litho.LithoView;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.note.ui.consumption.reactions.NotesReactionsManager;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.status.creation.location.impl.StatusLocationPickerFragment;
import com.facebook.presence.status.creation.voice.StatusVoiceRecorderSheetFragment;
import com.facebook.presence.status.creation.voice.StatusVoiceRecorderViewModel;
import com.facebook.presence.status.data.model.StatusAudioAssetStatus;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.presence.status.data.selfstatuses.repository.SelfStatusesRepositoryImpl;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.presence.status.voice.StatusAudioRecordingController;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6559NMh extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6559NMh(Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static 2ac A00(Object obj, int i) {
        return new 2ac(new C6559NMh(obj, i));
    }

    public static 0V3 A01(Integer num, Object obj, int i) {
        return 0Uz.A00(num, new C6559NMh(obj, i));
    }

    public static C6559NMh A02(Object obj, int i) {
        return new C6559NMh(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:59:0x0116  */
    /* JADX WARN: Type inference failed for: r2v13, types: [X.M2U, android.view.View] */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4 {
        int i;
        FbUserSession fbUserSession;
        InterfaceC6744NTn interfaceC6744NTn;
        4aA r5;
        2bM r4;
        C2524Lds c2524Lds;
        8eU r3;
        2lG r1;
        boolean zA1K;
        Fuk fuk;
        Function0 function0;
        Function1 function1;
        StatusElementModel statusElementModel;
        StatusElementModel.StatusMusicElementModel statusMusicElementModel;
        String strA02;
        Object obj;
        StatusVoiceRecorderViewModel statusVoiceRecorderViewModelA0l;
        Long lA0A;
        5yS r2;
        long j;
        2OW r6;
        FbUserSession fbUserSession2;
        Long lA0A2;
        switch (this.$t) {
            case 0:
                i = 115865;
                fbUserSession = ((NotesCreationFragment) this.A00).A06;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                return 1DJ.A06(fbUserSession, i);
            case TonePalette.NEUTRAL /* 1 */:
                i = 131104;
                fbUserSession = ((NotesCreationFragment) this.A00).A06;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                return 1DJ.A06(fbUserSession, i);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 131437;
                fbUserSession = ((NotesCreationFragment) this.A00).A06;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                return 1DJ.A06(fbUserSession, i);
            case 3:
                i = 98896;
                fbUserSession = ((NotesCreationFragment) this.A00).A06;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                return 1DJ.A06(fbUserSession, i);
            case 4:
                i = 131103;
                fbUserSession = ((NotesCreationFragment) this.A00).A06;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                return 1DJ.A06(fbUserSession, i);
            case 5:
                Context context = ((NotesCreationFragment) this.A00).A00;
                if (context == null) {
                    AbstractC1600L6t.A1A();
                    throw 0S4.createAndThrow();
                }
                5j7 r7 = new 5j7(context);
                r7.A0B(r7.getContext().getString(2132033215));
                r7.setCancelable(false);
                r7.A03 = 0;
                r7.A0C(true);
                return r7;
            case 6:
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A00;
                FbUserSession fbUserSession3 = notesCreationFragment.A06;
                if (fbUserSession3 != null) {
                    return new RwT(fbUserSession3, (55j) null, NotesCreationFragment.A02(notesCreationFragment));
                }
                18k.A1I();
                throw 0S4.createAndThrow();
            case 7:
                return ((NotesCreationFragment) this.A00).A09;
            case 8:
            case 85:
            case 88:
            case 91:
            case 141:
            case 164:
                return this.A00;
            case 9:
            case 86:
            case 89:
            case 92:
            case 142:
            case 165:
                return ((Function0) this.A00).invoke();
            case 10:
            case 87:
            case 90:
            case 93:
            case 143:
            case 166:
            default:
                return Fv8.A0C(this.A00);
            case 11:
                LithoView lithoView = ((NotesCreationFragment) this.A00).A07;
                if (lithoView != null) {
                    return lithoView;
                }
                Fv3.A18();
                throw 0S4.createAndThrow();
            case 12:
                NotesCreationFragment notesCreationFragment2 = (NotesCreationFragment) this.A00;
                LithoView lithoView2 = notesCreationFragment2.A07;
                if (lithoView2 != null) {
                    return new C5412MpT(lithoView2.A0B, notesCreationFragment2.A14, 60);
                }
                Fv3.A18();
                throw 0S4.createAndThrow();
            case 13:
                NotesCreationFragment.A0V((NotesCreationFragment) this.A00);
                return Unit.INSTANCE;
            case 14:
            case 17:
            case 18:
                ((C3619Lw0) this.A00).A0G.ESd();
                return Unit.INSTANCE;
            case 15:
            case 16:
                interfaceC6744NTn = ((C3619Lw0) this.A00).A0G;
                interfaceC6744NTn.F5Y();
                return Unit.INSTANCE;
            case 19:
                XeU xeU = (XeU) ((C3619Lw0) this.A00).A0L.get();
                if (xeU != null) {
                    XeU.A03(xeU, new VyE(134));
                }
                return Unit.INSTANCE;
            case 20:
                return new H7X(Fv3.A06(this.A00));
            case 21:
                String str = ((C3619Lw0) this.A00).A0I;
                return str == null ? "" : str;
            case 22:
                C3619Lw0 c3619Lw0 = (C3619Lw0) this.A00;
                if (!c3619Lw0.A0M) {
                    c3619Lw0.A0G.F4a();
                }
                return Unit.INSTANCE;
            case 23:
            case 35:
                return Integer.valueOf(C5412MpT.A00((String) Fv3.A0w(this.A00)));
            case 24:
                C3348Lrc c3348Lrc = (C3348Lrc) this.A00;
                c3348Lrc.A04.Ega();
                r5 = c3348Lrc.A02;
                r4 = 2bM.A0s;
                c2524Lds = c3348Lrc.A03;
                r3 = c2524Lds.A01;
                r1 = 2lG.A06;
                4aA.A05(r1, c2524Lds.A00, r3, r4, r5, (Long) null, (Long) null, (Long) null, (Long) null);
                return Unit.INSTANCE;
            case 25:
            case 26:
                ((C3348Lrc) this.A00).A04.EqK();
                return Unit.INSTANCE;
            case 27:
                C3348Lrc c3348Lrc2 = (C3348Lrc) this.A00;
                c3348Lrc2.A04.Eqy();
                r5 = c3348Lrc2.A02;
                r4 = 2bM.A0s;
                c2524Lds = c3348Lrc2.A03;
                r3 = c2524Lds.A01;
                r1 = 2lG.A09;
                4aA.A05(r1, c2524Lds.A00, r3, r4, r5, (Long) null, (Long) null, (Long) null, (Long) null);
                return Unit.INSTANCE;
            case 28:
                ((C3348Lrc) this.A00).A04.Ey7();
                return Unit.INSTANCE;
            case 29:
            case 30:
                interfaceC6744NTn = ((C3120Lnw) this.A00).A02;
                interfaceC6744NTn.F5Y();
                return Unit.INSTANCE;
            case 31:
                C5423Mpe c5423Mpe = (C5423Mpe) this.A00;
                Handler handler = (Handler) c5423Mpe.A0B.DRE();
                csz.A0a(handler);
                return new C4690MZx(handler, C6611NOi.A03(c5423Mpe, 6), 100L);
            case 32:
                C4673MYv.A00(null, (C4673MYv) this.A00);
                return Unit.INSTANCE;
            case 33:
                FbUserSession fbUserSession4 = ((C1786LFd) this.A00).A00;
                if (fbUserSession4 != null) {
                    return 1DJ.A01(fbUserSession4, 131103);
                }
                18k.A1I();
                throw 0S4.createAndThrow();
            case 34:
                C1786LFd c1786LFd = (C1786LFd) this.A00;
                LithoView lithoView3 = c1786LFd.A01;
                if (lithoView3 != null) {
                    return new C5412MpT(lithoView3.A0B, c1786LFd.A0C, 60);
                }
                throw 001.A0P();
            case 36:
                Fv3.A1R((2Vu) this.A00, 0);
                return Unit.INSTANCE;
            case 37:
                ?? r8 = (M2U) this.A00;
                r8.A04 = false;
                19p.A00(18m.A0F().A00(18l.A08((View) r8)));
                r8.A0b();
                return Unit.INSTANCE;
            case 38:
                M2U m2u = (M2U) this.A00;
                m2u.A00 = 0;
                M2U.A00(m2u, 0);
                return Unit.INSTANCE;
            case 39:
                ((M2U) this.A00).A09.setOnClickListener(null);
                return Unit.INSTANCE;
            case 40:
                ((View) this.A00).setContentDescription(null);
                return Unit.INSTANCE;
            case 41:
            case 59:
            case 60:
            case 124:
            case 125:
                Dhj.A14((2np) this.A00);
                return Unit.INSTANCE;
            case 42:
                return A00(this.A00, 41);
            case 43:
                ((Hnn) this.A00).cancel();
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            case 45:
                View view = (View) Fv4.A0k(this.A00);
                Interpolator interpolator = AbstractC5194MjW.A00;
                if (view != null) {
                    float fA02 = (AbstractC1602L6v.A02(view) * 300.0f) / 2.0f;
                    view.setPivotX(fA02);
                    view.setPivotY(fA02);
                }
                return Unit.INSTANCE;
            case 46:
            case 48:
                return this.A00;
            case 47:
                List list = (List) this.A00;
                csz.A0n(list);
                MKC mkc = new MKC();
                mkc.A00 = list;
                mkc.A01 = list;
                return mkc;
            case 49:
                String str2 = ((C3617Lvy) this.A00).A04.A07;
                return str2 == null ? "" : str2;
            case 50:
                return C3587LvU.A04(((C3530LuZ) this.A00).A00.A05, 16);
            case 51:
                ((C5292Mlm) this.A00).A06();
                return Unit.INSTANCE;
            case 52:
                return A00(this.A00, 51);
            case 53:
                ((C5292Mlm) this.A00).A05();
                return null;
            case 54:
                C4356MMg c4356MMg = ((C3563Lv6) this.A00).A01;
                zA1K = false;
                if (c4356MMg != null && (fuk = c4356MMg.A07) != null) {
                    zA1K = 18m.A1K(18n.A1X(fuk) ? 1 : 0, false);
                }
                return Boolean.valueOf(zA1K);
            case 55:
                C5292Mlm c5292Mlm = (C5292Mlm) this.A00;
                02y r0 = c5292Mlm.A0C;
                if (r0 == null) {
                    return null;
                }
                String str3 = (String) r0.first;
                8vZ r9 = (8vZ) r0.second;
                FbUserSession fbUserSession5 = c5292Mlm.A03;
                String str4 = c5292Mlm.A09;
                Fv7.A1X(fbUserSession5, str4, str3, r9);
                Uri uriA04 = null;
                try {
                    uriA04 = 09E.A04(str3);
                    break;
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null) {
                    return null;
                }
                return NotesMusicGrootComponent.Companion.A01(fbUserSession5, r9, (Integer) null, str4, str3, (String) null, 0);
            case 56:
                C3563Lv6 c3563Lv6 = (C3563Lv6) this.A00;
                FbUserSession fbUserSession6 = c3563Lv6.A00;
                StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = c3563Lv6.A02;
                boolean z = c3563Lv6.A08;
                boolean zA03 = C3563Lv6.A03(c3563Lv6.A04);
                boolean zA1U = 18m.A1U(fbUserSession6, statusElementModel$StatusAudioElementModel);
                C5292Mlm c5292Mlm2 = new C5292Mlm();
                c5292Mlm2.A03 = fbUserSession6;
                c5292Mlm2.A0R = zA03;
                c5292Mlm2.A04 = statusElementModel$StatusAudioElementModel;
                String str5 = statusElementModel$StatusAudioElementModel.A02;
                c5292Mlm2.A09 = 0SF.A0b("status_audio_", str5);
                c5292Mlm2.A07 = new PlayerOrigin(7tT.A0i, z ? 0SF.A0b("status_audio_composer_", str5) : "status_voice");
                c5292Mlm2.A0A = C5292Mlm.A00(statusElementModel$StatusAudioElementModel);
                String str6 = statusElementModel$StatusAudioElementModel.A04;
                02y r10 = null;
                if (str6 != null && !QJX.A19(statusElementModel$StatusAudioElementModel.A02) && statusElementModel$StatusAudioElementModel.A00 == StatusAudioAssetStatus.READY) {
                    r10 = 02y.A00(str6, 8vZ.A05);
                }
                c5292Mlm2.A0B = r10;
                02y r11 = c5292Mlm2.A0A;
                if (r11 != null) {
                    r10 = r11;
                }
                c5292Mlm2.A0C = r10;
                c5292Mlm2.A06 = 7tW.A0j;
                3Bf r12 = Dhh.A0z(001.A1T(r10));
                c5292Mlm2.A0F = r12;
                c5292Mlm2.A0M = Dhg.A10((5Jf) null, r12);
                3Bf r13 = Dhg.A11(EnumC4095MBp.STOPPED);
                c5292Mlm2.A0J = r13;
                c5292Mlm2.A0Q = Dhg.A10((5Jf) null, r13);
                3Bf r14 = Dhg.A11(ANR.A0i());
                c5292Mlm2.A0H = r14;
                c5292Mlm2.A0O = Dhg.A10((5Jf) null, r14);
                Integer numValueOf = Integer.valueOf(zA1U ? 1 : 0);
                3Bf r15 = Dhg.A11(numValueOf);
                c5292Mlm2.A0I = r15;
                c5292Mlm2.A0P = Dhg.A10((5Jf) null, r15);
                3Bf r16 = Dhg.A11(numValueOf);
                c5292Mlm2.A0G = r16;
                c5292Mlm2.A0N = Dhg.A10((5Jf) null, r16);
                3Bf r17 = Dhh.A0z(zA1U);
                c5292Mlm2.A0E = r17;
                c5292Mlm2.A0L = Dhg.A10((5Jf) null, r17);
                3Bf r18 = Dhg.A11(statusElementModel$StatusAudioElementModel);
                c5292Mlm2.A0D = r18;
                c5292Mlm2.A0K = Dhg.A10((5Jf) null, r18);
                c5292Mlm2.A08 = new M2O(c5292Mlm2);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5292Mlm2;
            case 57:
                int iA01 = AbstractC1601L6u.A01(Fv3.A06(this.A00));
                int longPressTimeout = ViewConfiguration.getLongPressTimeout();
                MMF mmf = new MMF();
                mmf.A01 = iA01;
                mmf.A00 = longPressTimeout;
                obj = mmf;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 58:
                function0 = ((C3488Lts) this.A00).A0B;
                function0.invoke();
                return Unit.INSTANCE;
            case 61:
            case 63:
            case 65:
                C3607Lvo c3607Lvo = (C3607Lvo) this.A00;
                function1 = c3607Lvo.A0M;
                statusElementModel = c3607Lvo.A0D;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 62:
                Fv3.A1W(this.A00);
                return Unit.INSTANCE;
            case 64:
                C3607Lvo c3607Lvo2 = (C3607Lvo) this.A00;
                function1 = c3607Lvo2.A0L;
                statusElementModel = c3607Lvo2.A0D;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 66:
                C4356MMg c4356MMg2 = (C4356MMg) this.A00;
                if (c4356MMg2 != null) {
                    Yoq yoq = c4356MMg2.A03;
                    if (Dhi.A1Y(yoq)) {
                        Boolean boolA0L = 001.A0L();
                        Object objA0f = Dhh.A0f(yoq, boolA0L);
                        Dhg.A1K(c4356MMg2.A04, objA0f, boolA0L);
                        Yoq yoq2 = c4356MMg2.A02;
                        Object value = yoq2.getValue();
                        if (value != null && (statusMusicElementModel = (StatusElementModel.StatusMusicElementModel) c4356MMg2.A00.get(value)) != null && (strA02 = statusMusicElementModel.A02()) != null) {
                            NotesMusicGrootComponent.Companion.A03(PlayerOrigin.A0O, strA02);
                        }
                        yoq2.Fpa(objA0f);
                    }
                }
                return Unit.INSTANCE;
            case 67:
                function0 = ((C3633LwF) this.A00).A0B;
                function0.invoke();
                return Unit.INSTANCE;
            case 68:
                C4662MYk c4662MYk = (C4662MYk) this.A00;
                c4662MYk.A01.post(new RunnableC6268N8v(c4662MYk));
                return Unit.INSTANCE;
            case 69:
                return A00(this.A00, 68);
            case 70:
                C3601Lvi c3601Lvi = (C3601Lvi) this.A00;
                1Rt r19 = C3601Lvi.A0C;
                return Boolean.valueOf(c3601Lvi.A02);
            case 71:
                C1787LFe.A01((C1787LFe) this.A00);
                return Unit.INSTANCE;
            case 72:
                P8d p8d = (P8d) 190.A03(149384);
                19p r20 = 18m.A0E();
                Fragment fragment = (Fragment) this.A00;
                p8d.A00(fragment, r20.A0K(fragment), C6611NOi.A03(fragment, 39));
                return Unit.INSTANCE;
            case 73:
                C5421Mpc c5421Mpc = (C5421Mpc) this.A00;
                return new C4690MZx((Handler) 19I.A0F(c5421Mpc.A09), C6611NOi.A03(c5421Mpc, 41), 100L);
            case 74:
                C5042Mft c5042Mft = (C5042Mft) this.A00;
                c5042Mft.A06 = false;
                c5042Mft.A07 = false;
                c5042Mft.A00 = -1;
                C5042Mft.A00(c5042Mft);
                c5042Mft.A04.A07(L82.A01(20));
                return Unit.INSTANCE;
            case 75:
                C5042Mft c5042Mft2 = (C5042Mft) this.A00;
                c5042Mft2.A06 = true;
                c5042Mft2.A04.A07(C6611NOi.A03(c5042Mft2, 43));
                return A00(c5042Mft2, 74);
            case 76:
                List list2 = ((C2775LiN) this.A00).A02;
                ArrayList arrayListA02 = 39B.A02(list2);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayListA02.add(((MKD) it.next()).A00);
                }
                return arrayListA02;
            case 77:
                List list3 = ((C2775LiN) this.A00).A02;
                ArrayList arrayListA03 = 39B.A02(list3);
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayListA03.add(((MKD) it2.next()).A01);
                }
                return arrayListA03;
            case 78:
                C5042Mft c5042Mft3 = (C5042Mft) this.A00;
                c5042Mft3.A07 = true;
                C5042Mft.A01(c5042Mft3);
                return Unit.INSTANCE;
            case 79:
                62i r21 = (62i) this.A00;
                csz.A0n(r21);
                C5042Mft c5042Mft4 = new C5042Mft();
                c5042Mft4.A04 = r21;
                c5042Mft4.A02 = -1;
                c5042Mft4.A00 = -1;
                obj = c5042Mft4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 80:
                C1791LFi c1791LFi = (C1791LFi) this.A00;
                CallerContext callerContext = C1791LFi.A0x;
                FbUserSession fbUserSession7 = c1791LFi.A06;
                if (fbUserSession7 != null) {
                    return new RwT(fbUserSession7, (55j) null, C1791LFi.A03(c1791LFi));
                }
                18k.A1I();
                throw 0S4.createAndThrow();
            case 81:
                C1791LFi c1791LFi2 = (C1791LFi) this.A00;
                CallerContext callerContext2 = C1791LFi.A0x;
                LithoView lithoView4 = c1791LFi2.A08;
                if (lithoView4 == null) {
                    Fv3.A18();
                    throw 0S4.createAndThrow();
                }
                1PS r22 = lithoView4.A0B;
                Context context2 = c1791LFi2.A00;
                if (context2 == null) {
                    AbstractC1600L6t.A1A();
                    throw 0S4.createAndThrow();
                }
                new FDSInstantFeedback(null, null, new C5072MgU(context2.getString(2132038396), null), r22).A00.A01();
                C1791LFi.A06(c1791LFi2).A0s.Fpa(QJa.A00);
                return Unit.INSTANCE;
            case 82:
                C1791LFi c1791LFi3 = (C1791LFi) this.A00;
                CallerContext callerContext3 = C1791LFi.A0x;
                if (!c1791LFi3.A0L) {
                    return null;
                }
                C1791LFi.A06(c1791LFi3).A0W();
                0V3 r23 = c1791LFi3.A0q;
                if (r23 != null) {
                    return r23.getValue();
                }
                throw 001.A0P();
            case 83:
                i = 131104;
                C1791LFi c1791LFi4 = (C1791LFi) this.A00;
                CallerContext callerContext4 = C1791LFi.A0x;
                fbUserSession = c1791LFi4.A06;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                return 1DJ.A06(fbUserSession, i);
            case 84:
                C1791LFi.A06((C1791LFi) this.A00).A0a();
                return Unit.INSTANCE;
            case 94:
                C1791LFi c1791LFi5 = (C1791LFi) this.A00;
                CallerContext callerContext5 = C1791LFi.A0x;
                FbUserSession fbUserSession8 = c1791LFi5.A06;
                if (fbUserSession8 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                C5492Mql c5492Mql = new C5492Mql();
                c5492Mql.A00 = fbUserSession8;
                obj = c5492Mql;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 95:
                i = 131423;
                C1791LFi c1791LFi6 = (C1791LFi) this.A00;
                CallerContext callerContext6 = C1791LFi.A0x;
                fbUserSession = c1791LFi6.A06;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                return 1DJ.A06(fbUserSession, i);
            case 96:
                return Integer.valueOf(AbstractC1601L6u.A01(Fv3.A06(this.A00)));
            case 97:
                return QJb.A1Z(((C3359Lrn) this.A00).A02);
            case 98:
                C3359Lrn c3359Lrn = (C3359Lrn) this.A00;
                return QJb.A18(c3359Lrn.A01, c3359Lrn.A00);
            case 99:
                function1 = ((C3374Ls2) this.A00).A01;
                statusElementModel = M16.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                function1 = ((C3374Ls2) this.A00).A01;
                statusElementModel = M17.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 101:
                function1 = ((C3374Ls2) this.A00).A01;
                statusElementModel = M1A.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 102:
                function1 = ((C3374Ls2) this.A00).A01;
                statusElementModel = M18.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 103:
                function1 = ((C3374Ls2) this.A00).A01;
                statusElementModel = M19.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 104:
                function1 = ((C3374Ls2) this.A00).A01;
                statusElementModel = M1C.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 105:
                function1 = ((C3374Ls2) this.A00).A01;
                statusElementModel = M1F.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 106:
                function0 = ((C2943Ll5) this.A00).A02;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 107:
                function0 = ((C2943Ll5) this.A00).A03;
                function0.invoke();
                return Unit.INSTANCE;
            case 108:
                function0 = (Function0) this.A00;
                function0.invoke();
                return Unit.INSTANCE;
            case 109:
                function0 = ((C2945Ll7) this.A00).A00;
                function0.invoke();
                return Unit.INSTANCE;
            case 110:
                function0 = ((C2945Ll7) this.A00).A01;
                function0.invoke();
                return Unit.INSTANCE;
            case 111:
                Paint paintA0E = AbstractC1600L6t.A0E();
                paintA0E.setColorFilter(new PorterDuffColorFilter(((C3683Lx3) this.A00).A00, PorterDuff.Mode.SRC_ATOP));
                return paintA0E;
            case 112:
                function1 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = C3863M0v.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 113:
                function1 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = M13.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 114:
                function1 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = M14.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 115:
                function1 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = M1B.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 116:
                function1 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = M11.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 117:
            case 122:
                function1 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = M12.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 118:
                function1 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = M15.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 119:
                function1 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = M1D.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 120:
                function1 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = C3860M0s.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 121:
                function1 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = C3864M0w.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 123:
                ((2np) this.A00).A00();
                return Unit.INSTANCE;
            case 126:
                2np r24 = (2np) this.A00;
                AbstractC1603L6w.A1L(r24);
                r24.A00();
                return Unit.INSTANCE;
            case 127:
                return A00(this.A00, 126);
            case 128:
                return Boolean.valueOf(((C3605Lvm) this.A00).A07.A0B);
            case 129:
                return AbstractC1600L6t.A0t(Fv8.A00((2Gk) this.A00), 60.0f);
            case 130:
            case 131:
                return Boolean.valueOf(((C3605Lvm) this.A00).A07.A0O);
            case 132:
            case 167:
                ((09m) this.A00).A1O();
                return Unit.INSTANCE;
            case 133:
                StatusLocationPickerFragment statusLocationPickerFragment = (StatusLocationPickerFragment) this.A00;
                MX0 mx0 = statusLocationPickerFragment.A05;
                if (mx0 != null) {
                    JBW jbw = new JBW(C6611NOi.A03(statusLocationPickerFragment, 92), 4);
                    C4689MZw c4689MZw = mx0.A00;
                    c4689MZw.A01.A01(c4689MZw.A02, jbw, "status_location_picker", adE.A0b, C4689MZw.A04);
                }
                return Unit.INSTANCE;
            case 134:
                C3046Lmk c3046Lmk = (C3046Lmk) this.A00;
                return C3587LvU.A04(c3046Lmk.A03, c3046Lmk.A00);
            case 135:
                StatusAudioRecordingController statusAudioRecordingController = AbstractC1602L6v.A0l(this.A00).A05;
                1G9.A07(new NIC(statusAudioRecordingController, null, 38), statusAudioRecordingController.A04);
                return Unit.INSTANCE;
            case 136:
                StatusVoiceRecorderViewModel statusVoiceRecorderViewModelA0l2 = AbstractC1602L6v.A0l(this.A00);
                C4822McE c4822McE = statusVoiceRecorderViewModelA0l2.A04;
                if (((C2504LdF) c4822McE.A05.getValue()).A02) {
                    c4822McE.A01();
                } else {
                    StatusVoiceRecorderViewModel.A01(statusVoiceRecorderViewModelA0l2);
                }
                return Unit.INSTANCE;
            case 137:
                StatusVoiceRecorderSheetFragment.A03((StatusVoiceRecorderSheetFragment) this.A00);
                return Unit.INSTANCE;
            case 138:
                statusVoiceRecorderViewModelA0l = AbstractC1602L6v.A0l(this.A00);
                statusVoiceRecorderViewModelA0l.A04();
                return Unit.INSTANCE;
            case 139:
                StatusVoiceRecorderSheetFragment statusVoiceRecorderSheetFragment = (StatusVoiceRecorderSheetFragment) this.A00;
                4OV r25 = StatusVoiceRecorderSheetFragment.A03;
                if (((0SC) statusVoiceRecorderSheetFragment.A01).A00) {
                    StatusVoiceRecorderSheetFragment.A05(statusVoiceRecorderSheetFragment, A02(statusVoiceRecorderSheetFragment, 138));
                } else {
                    statusVoiceRecorderViewModelA0l = (StatusVoiceRecorderViewModel) statusVoiceRecorderSheetFragment.A02.getValue();
                    statusVoiceRecorderViewModelA0l.A04();
                }
                return Unit.INSTANCE;
            case 140:
                StatusVoiceRecorderViewModel statusVoiceRecorderViewModelA0l3 = AbstractC1602L6v.A0l(this.A00);
                5Jf r26 = statusVoiceRecorderViewModelA0l3.A00;
                if (r26 == null || !r26.Dta()) {
                    3Bf.A00((Object) null, true, statusVoiceRecorderViewModelA0l3.A0C);
                    statusVoiceRecorderViewModelA0l3.A00 = 1G9.A05(new NIC(statusVoiceRecorderViewModelA0l3, null, 30), ViewModelKt.getViewModelScope(statusVoiceRecorderViewModelA0l3));
                }
                return Unit.INSTANCE;
            case 144:
                ((StatusVoiceRecorderViewModel) this.A00).A03();
                return Unit.INSTANCE;
            case 145:
                190.A03(100205);
                return new NotesReactionsManager(((SelfStatusesRepositoryImpl) this.A00).A00, 0ZN.A00());
            case 146:
                FriendStatusViewerDelegate.A0G((FriendStatusViewerDelegate) this.A00, M1P.A00);
                return Unit.INSTANCE;
            case 147:
                190.A03(98874);
                if (((FriendStatusViewerDelegate) this.A00).A05 != null) {
                    return 18m.A0O(1B2.A06(), 72342522189458964L);
                }
                AbstractC1600L6t.A1D();
                throw 0S4.createAndThrow();
            case 148:
                FriendStatusViewerDelegate friendStatusViewerDelegate = (FriendStatusViewerDelegate) this.A00;
                GDF gdf = friendStatusViewerDelegate.A0F;
                if (gdf == null) {
                    AbstractC1600L6t.A1H();
                    throw 0S4.createAndThrow();
                }
                String str7 = gdf.A08.A18;
                if (str7 != null && (lA0A = 39F.A0A(str7)) != null) {
                    long jLongValue = lA0A.longValue();
                    FbUserSession fbUserSession9 = friendStatusViewerDelegate.A05;
                    if (fbUserSession9 == null) {
                        AbstractC1600L6t.A1D();
                        throw 0S4.createAndThrow();
                    }
                    Object objOrNull = ((2jA) 1DJ.A06(fbUserSession9, 147507)).A03(jLongValue).orNull();
                    if (objOrNull != null) {
                        return objOrNull;
                    }
                }
                return friendStatusViewerDelegate.A0B;
            case 149:
                0I6 r27 = AbstractC1602L6v.A0W(((FriendStatusViewerDelegate) this.A00).A06).A01("status_legacy_thread_open_failed", "FriendStatusViewerDelegate", (String) null, (String) null);
                if (r27 != null) {
                    r27.report();
                }
                return Unit.INSTANCE;
            case 150:
                FriendStatusViewerDelegate friendStatusViewerDelegate2 = (FriendStatusViewerDelegate) this.A00;
                C5326MmW c5326MmW = friendStatusViewerDelegate2.A0J;
                if (c5326MmW != null) {
                    c5326MmW.A07();
                }
                StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = friendStatusViewerDelegate2.A0L;
                if (statusViewerBottomSheetFragment != null) {
                    statusViewerBottomSheetFragment.A1P();
                }
                friendStatusViewerDelegate2.A0i = false;
                return Unit.INSTANCE;
            case 151:
                FriendStatusViewerDelegate friendStatusViewerDelegate3 = (FriendStatusViewerDelegate) this.A00;
                C5326MmW c5326MmW2 = friendStatusViewerDelegate3.A0J;
                if (c5326MmW2 != null) {
                    c5326MmW2.A0H("thread_open_failed", "Could not resolve a thread key for the status reply nav");
                }
                0I6 r28 = AbstractC1602L6v.A0W(friendStatusViewerDelegate3.A06).A01("status_reply_thread_open_failed", "FriendStatusViewerDelegate", (String) null, (String) null);
                if (r28 != null) {
                    r28.report();
                }
                friendStatusViewerDelegate3.A0i = false;
                friendStatusViewerDelegate3.A0e = false;
                return Unit.INSTANCE;
            case 152:
                2OW r29 = AbstractC1602L6v.A0m();
                FbUserSession fbUserSession10 = ((FriendStatusViewerDelegate) this.A00).A05;
                if (fbUserSession10 == null) {
                    AbstractC1600L6t.A1D();
                    throw 0S4.createAndThrow();
                }
                zA1K = false;
                if (r29.A08(fbUserSession10)) {
                    r2 = 1B2.A06();
                    j = 72342522182774224L;
                    zA1K = 18k.A1Y(r2, j);
                }
                return Boolean.valueOf(zA1K);
            case 153:
                r6 = AbstractC1602L6v.A0m();
                fbUserSession2 = ((FriendStatusViewerDelegate) this.A00).A05;
                if (fbUserSession2 == null) {
                    AbstractC1600L6t.A1D();
                    throw 0S4.createAndThrow();
                }
                zA1K = false;
                if (r6.A08(fbUserSession2)) {
                    r2 = 1B2.A06();
                    j = 72342522182839761L;
                    zA1K = 18k.A1Y(r2, j);
                }
                return Boolean.valueOf(zA1K);
            case 154:
                C5843MwR.A03(null, (C5843MwR) this.A00);
                return Unit.INSTANCE;
            case 155:
                C5326MmW c5326MmW3 = ((C5843MwR) this.A00).A0E;
                if (c5326MmW3 != null) {
                    c5326MmW3.A08();
                }
                return Unit.INSTANCE;
            case 156:
            case 159:
                ((C5843MwR) this.A00).A0H.F0q();
                return Unit.INSTANCE;
            case 157:
                ((C5843MwR) this.A00).A0H.ELy();
                return Unit.INSTANCE;
            case 158:
                ((C5843MwR) this.A00).A0H.EMP();
                return Unit.INSTANCE;
            case 160:
                Note note = ((C5843MwR) this.A00).A07;
                if (note != null) {
                    return Long.valueOf(note.A05);
                }
                AbstractC1600L6t.A19();
                throw 0S4.createAndThrow();
            case 161:
                C5843MwR c5843MwR = (C5843MwR) this.A00;
                GDF gdf2 = c5843MwR.A0A;
                if (gdf2 == null) {
                    AbstractC1600L6t.A1H();
                    throw 0S4.createAndThrow();
                }
                String str8 = gdf2.A08.A18;
                if (str8 != null && (lA0A2 = 39F.A0A(str8)) != null) {
                    long jLongValue2 = lA0A2.longValue();
                    FbUserSession fbUserSession11 = c5843MwR.A01;
                    if (fbUserSession11 == null) {
                        AbstractC1600L6t.A1D();
                        throw 0S4.createAndThrow();
                    }
                    Object objOrNull2 = ((2jA) 1DJ.A06(fbUserSession11, 147507)).A03(jLongValue2).orNull();
                    if (objOrNull2 != null) {
                        return objOrNull2;
                    }
                }
                return c5843MwR.A05;
            case 162:
                C5843MwR c5843MwR2 = (C5843MwR) this.A00;
                LithoView lithoView5 = c5843MwR2.A04;
                if (lithoView5 == null) {
                    throw 001.A0O("contentView must be set before accessing notesReactionsManager");
                }
                190.A03(100205);
                FbUserSession fbUserSession12 = c5843MwR2.A01;
                if (fbUserSession12 != null) {
                    return new NotesReactionsManager(fbUserSession12, lithoView5.getContext());
                }
                AbstractC1600L6t.A1D();
                throw 0S4.createAndThrow();
            case 163:
                r6 = AbstractC1602L6v.A0m();
                fbUserSession2 = ((C5843MwR) this.A00).A01;
                if (fbUserSession2 == null) {
                    AbstractC1600L6t.A1D();
                    throw 0S4.createAndThrow();
                }
                zA1K = false;
                if (r6.A08(fbUserSession2)) {
                    r2 = 1B2.A06();
                    j = 72342522182839761L;
                    zA1K = 18k.A1Y(r2, j);
                }
                return Boolean.valueOf(zA1K);
            case 168:
                function1 = ((C3192Lp6) this.A00).A0D;
                statusElementModel = M1Q.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 169:
                function1 = ((C3192Lp6) this.A00).A0D;
                statusElementModel = M1T.A00;
                function1.invoke(statusElementModel);
                return Unit.INSTANCE;
        }
    }
}
