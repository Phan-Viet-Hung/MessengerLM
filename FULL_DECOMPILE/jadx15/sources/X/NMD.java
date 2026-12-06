package X;

import android.app.Application;
import android.content.Context;
import android.media.MediaPlayer;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.litho.widget.LithoScrollView;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.meta.metaai.shared.litho.ui.feedback.FeedbackFragmentArgs;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import com.meta.metaai.voicecard.core.impl.ui.litho.VoiceCardBotTranscriptionComponentV3;
import com.meta.metaai.voicecard.nux.impl.fb.fragment.FbMetaAIVoiceNuxFragment;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMD extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMD(Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
    }

    public static NMD A00(Object obj, int i) {
        return new NMD(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:126:0x0450  */
    /* JADX WARN: Code duplicated, block: B:128:0x0455  */
    /* JADX WARN: Code duplicated, block: B:132:0x045f  */
    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0176  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a2  */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4 {
        Function1 function1A00;
        MJL mjl;
        04K c5212Mjo;
        MNJ mnj;
        LDY ldyA02;
        Function0 function0;
        VoiceCardFragment voiceCardFragment;
        MJL ma1;
        0YG r0;
        boolean z;
        String str;
        int length;
        Object obj;
        C4014M8l c4014M8l;
        Integer num;
        FeedbackFragmentArgs feedbackFragmentArgs;
        C5341Mml c5341MmlA00;
        NR8 nr8A0E;
        LithoScrollView lithoScrollView;
        switch (this.$t) {
            case 0:
                function1A00 = N0U.A00((AbstractC1735LCe) this.A00);
                mjl = MAA.A00;
                c5212Mjo = new C5212Mjo(C4041M9m.A00, mjl);
                AbstractC1601L6u.A1X(function1A00, c5212Mjo);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                function1A00 = N0U.A00((AbstractC1735LCe) this.A00);
                mjl = MA7.A00;
                c5212Mjo = new C5212Mjo(C4041M9m.A00, mjl);
                AbstractC1601L6u.A1X(function1A00, c5212Mjo);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((VoiceCardFragment) this.A00).A0A.A00((short) 2);
                return Unit.INSTANCE;
            case 3:
                VoiceCardFragment voiceCardFragment2 = (VoiceCardFragment) this.A00;
                voiceCardFragment2.A07 = true;
                Context contextA08 = Dhg.A08(voiceCardFragment2.requireContext());
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) voiceCardFragment2.A0B.getValue();
                NTG ntgA00 = MSL.A00(voiceCardFragment2.A0F());
                csz.A0a(ntgA00);
                3CK r23 = 1EX.A00();
                csz.A0a(r23);
                C4679MZf c4679MZf = voiceCardFragment2.A0A;
                boolean z2 = N0X.A00(voiceCardFragment2).A0P;
                boolean z3 = N0X.A00(voiceCardFragment2).A0N;
                boolean z4 = N0X.A00(voiceCardFragment2).A0O;
                boolean z5 = N0X.A00(voiceCardFragment2).A0Q;
                boolean z6 = N0X.A00(voiceCardFragment2).A0S;
                boolean zA1T = 001.A1T(N0X.A00(voiceCardFragment2).A0J);
                FbUserSession fbUserSessionA0F = voiceCardFragment2.A0F();
                csz.A0n(fbUserSessionA0F);
                195.A02(81950);
                boolean z7 = 18k.A1Y(18l.A0N(fbUserSessionA0F, 0), 36318707315062623L) || 18k.A1Y(1B2.A06(), 72340701106805588L);
                String str2 = N0X.A00(voiceCardFragment2).A07;
                String str3 = N0X.A00(voiceCardFragment2).A0H;
                String str4 = N0X.A00(voiceCardFragment2).A0E;
                voiceCardFragment2.A0D();
                MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC4229MHe.MISC, null, null, str2, str3, null, str4, null, null, null, null, null, null, null);
                C6562NMk c6562NMkA04 = C6562NMk.A04(voiceCardFragment2, 166);
                C6562NMk c6562NMkA05 = C6562NMk.A04(voiceCardFragment2, 167);
                C6562NMk c6562NMkA06 = C6562NMk.A04(voiceCardFragment2, 168);
                C6562NMk c6562NMkA07 = C6562NMk.A04(voiceCardFragment2, 169);
                NMD nmdA00 = A00(voiceCardFragment2, 0);
                NMD nmdA01 = A00(voiceCardFragment2, 1);
                NPZ npz = new NPZ(voiceCardFragment2, 20);
                NMD nmdA02 = A00(voiceCardFragment2, 2);
                QJa qJa = QJa.A00;
                C3910M4a c3910M4a = C3910M4a.A00;
                Integer num2 = 0Rv.A01;
                6VF r11 = 6VF.A04;
                LinkedHashMap linkedHashMapA13 = 18k.A13();
                LinkedHashMap linkedHashMapA14 = 18k.A13();
                C5112MhC c5112MhC = new C5112MhC(C4038M9j.A00, qJa);
                C5338Mmi c5338Mmi = new C5338Mmi();
                C5338Mmi.A08(c3910M4a, c5338Mmi, qJa);
                c5338Mmi.A0a = true;
                c5338Mmi.A01 = null;
                c5338Mmi.A0F = num2;
                c5338Mmi.A0A = null;
                c5338Mmi.A0X = false;
                c5338Mmi.A0L = null;
                C5338Mmi.A09(c5338Mmi, r11, linkedHashMapA13, linkedHashMapA14);
                c5338Mmi.A07 = null;
                c5338Mmi.A0D = c5112MhC;
                c5338Mmi.A05 = null;
                c5338Mmi.A06 = null;
                c5338Mmi.A09 = null;
                c5338Mmi.A0c = false;
                c5338Mmi.A0C = null;
                c5338Mmi.A03 = null;
                c5338Mmi.A04 = null;
                c5338Mmi.A0T = false;
                c5338Mmi.A0e = false;
                c5338Mmi.A0W = false;
                c5338Mmi.A02 = null;
                c5338Mmi.A0N = qJa;
                c5338Mmi.A0Q = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                csz.A0q(interfaceC6707NSb, 1);
                csz.A0g(r23);
                C5514Mr7 c5514Mr7 = new C5514Mr7();
                c5514Mr7.A00 = contextA08;
                c5514Mr7.A02 = interfaceC6707NSb;
                c5514Mr7.A01 = ntgA00;
                c5514Mr7.A06 = r23;
                c5514Mr7.A08 = c6562NMkA04;
                c5514Mr7.A07 = c6562NMkA05;
                c5514Mr7.A0A = c6562NMkA06;
                c5514Mr7.A0C = c6562NMkA07;
                c5514Mr7.A0B = nmdA00;
                c5514Mr7.A0D = nmdA01;
                c5514Mr7.A0E = npz;
                c5514Mr7.A09 = nmdA02;
                c5514Mr7.A05 = c4679MZf;
                c5514Mr7.A0K = z2;
                c5514Mr7.A0H = z3;
                c5514Mr7.A0J = z4;
                c5514Mr7.A0L = z5;
                c5514Mr7.A0G = z7;
                c5514Mr7.A04 = metaAILoggingParams;
                c5514Mr7.A0M = z6;
                c5514Mr7.A0I = false;
                c5514Mr7.A0F = zA1T;
                c5514Mr7.A03 = c5338Mmi;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5514Mr7;
            case 4:
                function1A00 = N0U.A00((AbstractC1735LCe) this.A00);
                c5212Mjo = new C5212Mjo(C4045M9q.A00, MA6.A00);
                AbstractC1601L6u.A1X(function1A00, c5212Mjo);
                return Unit.INSTANCE;
            case 5:
                mnj = ((VoiceCardBotTranscriptionComponentV3) this.A00).A01;
                if (mnj != null) {
                    z = true;
                    if (!mnj.A01 && (str = mnj.A00) != null) {
                        length = str.length();
                        if (length == 0) {
                        }
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            case 6:
                Dhh.A1E(this.A00);
                return Unit.INSTANCE;
            case 7:
                C3300Lqq c3300Lqq = (C3300Lqq) this.A00;
                Set set = C3300Lqq.A03;
                mnj = c3300Lqq.A01;
                if (mnj != null) {
                    z = true;
                    if (!mnj.A01) {
                    }
                    break;
                }
                z = false;
                return Boolean.valueOf(z);
            case 8:
                ldyA02 = ((C3573LvG) this.A00).A03;
                function0 = ldyA02.A0T;
                function0.invoke();
                return Unit.INSTANCE;
            case 9:
                2np r1 = (2np) this.A00;
                csz.A0n(r1);
                LEQ leq = new LEQ();
                leq.A00 = r1;
                obj = leq;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 10:
            case 11:
                return Boolean.valueOf(((C3573LvG) this.A00).A0C);
            case 12:
                return ((C3573LvG) this.A00).A03.A0I;
            case 13:
                ldyA02 = VoiceCardFragment.A02(((C3915M4f) ((C3356Lrk) this.A00).A00).A00);
                function0 = ldyA02.A0T;
                function0.invoke();
                return Unit.INSTANCE;
            case 14:
                voiceCardFragment = ((C3915M4f) ((C3356Lrk) this.A00).A00).A00;
                C5212Mjo.A00(C4050M9v.A00, N0U.A00(voiceCardFragment));
                ma1 = MA4.A00;
                C5212Mjo.A00(ma1, N0U.A00(voiceCardFragment));
                return Unit.INSTANCE;
            case 15:
                C3356Lrk c3356Lrk = (C3356Lrk) this.A00;
                c3356Lrk.A00.A00(c3356Lrk.A02);
                return Unit.INSTANCE;
            case 16:
                C3356Lrk c3356Lrk2 = (C3356Lrk) this.A00;
                c3356Lrk2.A00.A01(c3356Lrk2.A04);
                return Unit.INSTANCE;
            case 17:
                voiceCardFragment = ((C3915M4f) ((C3356Lrk) this.A00).A00).A00;
                C5212Mjo.A00(C4051M9w.A00, N0U.A00(voiceCardFragment));
                voiceCardFragment.A0J();
                FragmentActivity activity = voiceCardFragment.getActivity();
                if (activity != null && (r0 = activity.DCY()) != null) {
                    r0.A0v();
                }
                ma1 = new MA1();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C5212Mjo.A00(ma1, N0U.A00(voiceCardFragment));
                return Unit.INSTANCE;
            case 18:
                return new 1wq(Fv3.A06(this.A00), false);
            case 19:
                return new RunnableC6277N9e((XLx) this.A00);
            case 20:
                mnj = ((C3097LnZ) this.A00).A03;
                if (mnj != null) {
                    z = true;
                    if (!mnj.A01) {
                    }
                    break;
                }
                z = false;
                return Boolean.valueOf(z);
            case 21:
                Serializable serializable = ((Fragment) this.A00).requireArguments().getSerializable("AI_AGENT_ENTRY_POINT");
                if (serializable instanceof 7HZ) {
                    return serializable;
                }
                return null;
            case 22:
                FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment = (FbMetaAIVoiceNuxFragment) this.A00;
                Application applicationA0A = AbstractC1603L6w.A0A(fbMetaAIVoiceNuxFragment);
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSessionA0H = ((19p) 18k.A0n(fbMetaAIVoiceNuxFragment.A01)).A0H();
                EnumC4132MDb enumC4132MDb = EnumC4132MDb.VOICE;
                MetaAILoggingParams metaAILoggingParams2 = new MetaAILoggingParams(EnumC4229MHe.MISC, null, null, "", null, null, null, null, null, null, null, null, null, null);
                7HQ r8 = fbMetaAIVoiceNuxFragment.A02;
                Integer num3 = 0Rv.A0N;
                Bundle bundleA00 = 08y.A00(new 02y[]{02y.A00("VOICE_NUX_TYPE", fbMetaAIVoiceNuxFragment.A05.getValue())});
                csz.A0q(fbUserSessionA0H, 1);
                csz.A0j(r8);
                C5519MrC c5519MrC = new C5519MrC();
                c5519MrC.A00 = applicationA0A;
                c5519MrC.A02 = fbUserSessionA0H;
                c5519MrC.A05 = enumC4132MDb;
                c5519MrC.A08 = "";
                c5519MrC.A09 = null;
                c5519MrC.A04 = metaAILoggingParams2;
                c5519MrC.A03 = r8;
                c5519MrC.A0C = false;
                c5519MrC.A0B = false;
                c5519MrC.A06 = num3;
                c5519MrC.A0A = false;
                c5519MrC.A01 = bundleA00;
                c5519MrC.A0D = true;
                c5519MrC.A07 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5519MrC;
            case 23:
                Serializable serializable2 = ((Fragment) this.A00).requireArguments().getSerializable("VOICE_NUX_TYPE");
                csz.A0t(serializable2, "null cannot be cast to non-null type com.meta.metaai.voicecard.nux.model.MetaAIVoiceNuxType");
                return serializable2;
            case 24:
            case 27:
            case 30:
                return this.A00;
            case 25:
            case 28:
            case 31:
                return ((Function0) this.A00).invoke();
            case 26:
            case 29:
            case 32:
            default:
                return Fv8.A0C(this.A00);
            case 33:
                FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment2 = (FbMetaAIVoiceNuxFragment) this.A00;
                Application applicationA0A2 = AbstractC1603L6w.A0A(fbMetaAIVoiceNuxFragment2);
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSessionA0H2 = ((19p) 18k.A0n(fbMetaAIVoiceNuxFragment2.A01)).A0H();
                Fuk fuk = ((LDZ) fbMetaAIVoiceNuxFragment2.A04.getValue()).A0D;
                Fuk fuk2 = ((LDN) fbMetaAIVoiceNuxFragment2.A07.getValue()).A0B;
                WeakReference weakReferenceA10 = 18k.A10(fbMetaAIVoiceNuxFragment2);
                7HZ r3 = (7HZ) fbMetaAIVoiceNuxFragment2.A03.getValue();
                boolean z8 = fbMetaAIVoiceNuxFragment2.requireArguments().getBoolean("SKIP_PERMISSION_REQUEST");
                MCO mco = fbMetaAIVoiceNuxFragment2.A05.getValue() == EnumC4103MBx.VOICE_SELECTOR_ONLY ? MCO.NUX_PREVIOUSLY_ACCEPTED : MCO.INITIAL;
                18m.A1C(fbUserSessionA0H2, fuk, fuk2);
                C5512Mr5 c5512Mr5 = new C5512Mr5();
                c5512Mr5.A00 = applicationA0A2;
                c5512Mr5.A02 = fbUserSessionA0H2;
                c5512Mr5.A05 = fuk;
                c5512Mr5.A06 = fuk2;
                c5512Mr5.A04 = weakReferenceA10;
                c5512Mr5.A01 = r3;
                c5512Mr5.A07 = z8;
                c5512Mr5.A03 = mco;
                obj = c5512Mr5;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 34:
                FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment3 = (FbMetaAIVoiceNuxFragment) this.A00;
                Application applicationA0A3 = AbstractC1603L6w.A0A(fbMetaAIVoiceNuxFragment3);
                Gq9 gq11 = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSessionA0H3 = ((19p) 18k.A0n(fbMetaAIVoiceNuxFragment3.A01)).A0H();
                csz.A0o(fbUserSessionA0H3);
                C5494Mqn c5494Mqn = new C5494Mqn();
                c5494Mqn.A00 = applicationA0A3;
                c5494Mqn.A01 = fbUserSessionA0H3;
                obj = c5494Mqn;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 35:
                LDN ldn = ((C3224Lpc) this.A00).A00;
                LDN.A00(ldn);
                try {
                    MediaPlayer mediaPlayer = ldn.A01;
                    mediaPlayer.reset();
                    mediaPlayer.release();
                    break;
                } catch (IllegalStateException unused) {
                }
                return Unit.INSTANCE;
            case 36:
                return AbstractC5346Mmq.A0N((2Gk) this.A00, MGY.A2b, null);
            case 37:
                Fragment fragment = (Fragment) this.A00;
                LDQ.A01(C4014M8l.A01(fragment).A0Q(), C4014M8l.A01(fragment).A0R(), C4014M8l.A01(fragment).A0S(), null);
                return Unit.INSTANCE;
            case 38:
                C4014M8l.A01((Fragment) this.A00).A0Q().A04();
                return Unit.INSTANCE;
            case 39:
                AbstractC1735LCe abstractC1735LCe = (AbstractC1735LCe) this.A00;
                return new C5088Mgn(AbstractC1602L6v.A0K(abstractC1735LCe), abstractC1735LCe.requireContext(), ((N0L) abstractC1735LCe.A0D()).A00.A00);
            case 40:
                function1A00 = ((N0L) AbstractC1600L6t.A0d(this.A00)).A01;
                c5212Mjo = AbstractC4532MTj.A00(null);
                AbstractC1601L6u.A1X(function1A00, c5212Mjo);
                return Unit.INSTANCE;
            case 41:
                c4014M8l = (C4014M8l) this.A00;
                num = 0Rv.A00;
                feedbackFragmentArgs = new FeedbackFragmentArgs(((N0L) c4014M8l.A0D()).A00.A00, ((C4761MbD) c4014M8l.A0Q().A07.getValue()).A00, num, null, new N6Z().BjV());
                if (num.intValue() != 1) {
                    c5341MmlA00 = C5341Mml.A00(null, null, c4014M8l.A0K(), null, c4014M8l.A0Q().A03(), null, null, null, null, null, null, null, 1073733631, 0L, false, false, false, false, false, false, false);
                } else {
                    c5341MmlA00 = C5341Mml.A00(null, null, c4014M8l.A0K(), null, c4014M8l.A0Q().A02(), null, null, null, null, null, null, null, 1073733631, 0L, false, false, false, false, false, false, false);
                }
                c4014M8l.A0N(c5341MmlA00);
                nr8A0E = c4014M8l.A0E();
                if (nr8A0E != null) {
                    AbstractC5296Mlq.A01(AbstractC1735LCe.A0A(feedbackFragmentArgs, nr8A0E, ((N0L) c4014M8l.A0D()).A00.A00), c4014M8l);
                }
                return Unit.INSTANCE;
            case 42:
                C4014M8l c4014M8l2 = (C4014M8l) this.A00;
                AbstractC5296Mlq.A03(c4014M8l2, C3902M3s.class);
                WriteWithAICreationViewModel writeWithAICreationViewModel = c4014M8l2.A05;
                if (writeWithAICreationViewModel != null) {
                    c4014M8l2.A0N(C5341Mml.A00(null, null, c4014M8l2.A0K(), null, writeWithAICreationViewModel.A08(), null, null, null, null, null, null, null, 1073733631, 0L, false, false, false, false, false, false, false));
                    return Unit.INSTANCE;
                }
                AbstractC1600L6t.A1B();
                throw 0S4.createAndThrow();
            case 43:
                ((AbstractC3907M3x) this.A00).A0P(null);
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                c4014M8l = (C4014M8l) this.A00;
                num = 0Rv.A01;
                feedbackFragmentArgs = new FeedbackFragmentArgs(((N0L) c4014M8l.A0D()).A00.A00, ((C4761MbD) c4014M8l.A0Q().A07.getValue()).A00, num, null, new N6Z().BjV());
                if (num.intValue() != 1) {
                    c5341MmlA00 = C5341Mml.A00(null, null, c4014M8l.A0K(), null, c4014M8l.A0Q().A03(), null, null, null, null, null, null, null, 1073733631, 0L, false, false, false, false, false, false, false);
                } else {
                    c5341MmlA00 = C5341Mml.A00(null, null, c4014M8l.A0K(), null, c4014M8l.A0Q().A02(), null, null, null, null, null, null, null, 1073733631, 0L, false, false, false, false, false, false, false);
                }
                c4014M8l.A0N(c5341MmlA00);
                nr8A0E = c4014M8l.A0E();
                if (nr8A0E != null) {
                    AbstractC5296Mlq.A01(AbstractC1735LCe.A0A(feedbackFragmentArgs, nr8A0E, ((N0L) c4014M8l.A0D()).A00.A00), c4014M8l);
                }
                return Unit.INSTANCE;
            case 45:
                WriteWithAICreationViewModel writeWithAICreationViewModel2 = ((C4014M8l) this.A00).A05;
                if (writeWithAICreationViewModel2 != null) {
                    writeWithAICreationViewModel2.A0B(((C5163Mi2) writeWithAICreationViewModel2.A0D.getValue()).A04);
                    return Unit.INSTANCE;
                }
                AbstractC1600L6t.A1B();
                throw 0S4.createAndThrow();
            case 46:
                ((62i) this.A00).A02(0, 0);
                return Unit.INSTANCE;
            case 47:
                C5231MkA c5231MkA = ((C2983Llj) this.A00).A00.A02;
                InterfaceC6738NTg interfaceC6738NTg = c5231MkA.A03;
                C4846Mcd c4846Mcd = c5231MkA.A05;
                N50.A01(EnumC4237MHm.WRITE, AbstractC4963MeX.A00(c4846Mcd.A05), (N50) interfaceC6738NTg, "error_toast_impression", c4846Mcd.A0B, null, 4NS.A0N());
                return Unit.INSTANCE;
            case 48:
                C5231MkA c5231MkA2 = ((C2983Llj) this.A00).A00.A02;
                C5231MkA.A00(null, EnumC4225MHa.SUGGESTED_PROMPT, c5231MkA2, null, "composer_impression", null, null, c5231MkA2.A05.A02.A03);
                return Unit.INSTANCE;
            case 49:
            case 50:
                function0 = (Function0) this.A00;
                function0.invoke();
                return Unit.INSTANCE;
            case 51:
                return L9P.A01(this.A00);
            case 52:
                Dhj.A14((2np) this.A00);
                return Unit.INSTANCE;
            case 53:
                XLx xLx = ((C3551Luu) this.A00).A04;
                if (xLx != null && (lithoScrollView = xLx.A01) != null) {
                    lithoScrollView.A0N(130);
                }
                return Fv3.A0K(C1655L8w.A01(92));
            case 54:
                C3471Ltb c3471Ltb = (C3471Ltb) this.A00;
                long j = C3471Ltb.A0D;
                function0 = c3471Ltb.A06;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 55:
                return Long.valueOf(19I.A01(((C4671MYt) this.A00).A00));
            case 56:
                20q r2 = (20q) this.A00;
                if (r2 != null) {
                    return r2.A02.CJm();
                }
                return null;
            case 57:
                C4855Mcm c4855Mcm = (C4855Mcm) this.A00;
                csz.A0n(c4855Mcm);
                List list = c4855Mcm.A06;
                QJa qJa2 = c4855Mcm.A05;
                if (qJa2 == null) {
                    qJa2 = QJa.A00;
                }
                C5307Mm5 c5307Mm5 = (C5307Mm5) QJb.A12(list);
                boolean z9 = (c5307Mm5 != null ? c5307Mm5.A00 : null) instanceof N6E;
                if (!qJa2.isEmpty()) {
                    C5307Mm5 c5307Mm6 = (C5307Mm5) QJb.A12(qJa2);
                    length = (c5307Mm6 != null ? c5307Mm6.A00 : null) instanceof N5V ? 1 : 0;
                }
                if (z9) {
                    z = true;
                    if (length == 0) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
