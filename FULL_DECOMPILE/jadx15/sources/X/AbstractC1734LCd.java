package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.litho.LithoView;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LCd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1734LCd extends Fragment {
    public static final String __redex_internal_original_name = "MetaAiBaseContentFragment";
    public final 0V3 A02 = C6563NMl.A02(this, 127);
    public final 0V3 A01 = C6563NMl.A02(this, 126);
    public final 0V3 A04 = C6563NMl.A02(this, 125);
    public final 0V3 A00 = C6563NMl.A02(this, 124);
    public final 0V3 A03 = C6563NMl.A02(this, 129);

    public static Integer A01(M89 m89) {
        return ((ImagineMEmuParams) m89.A05.getValue()).A04;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:140:0x0434  */
    /* JADX WARN: Code duplicated, block: B:211:0x0702  */
    /* JADX WARN: Code duplicated, block: B:240:0x094c  */
    /* JADX WARN: Code duplicated, block: B:245:0x095a  */
    public 1Jx A08() throws 0S4 {
        Integer num;
        boolean z;
        boolean z2;
        1Jx c3180Lou;
        M8V m8v;
        boolean z3;
        M6U m6u;
        List listA0M;
        boolean z4;
        EnumC4147MDq enumC4147MDq;
        M8X m8x;
        M8W m8w;
        AbstractC1735LCe abstractC1735LCe;
        AbstractC4010M8h abstractC4010M8h;
        C4015M8m c4015M8m;
        M8T m8t;
        M8U m8u;
        M8Q m8q;
        M8R m8r;
        if (this instanceof M8I) {
            M8I m8i = (M8I) this;
            if (m8i.getActivity() == null) {
                return AbstractC1600L6t.A0P();
            }
            InterfaceC6707NSb interfaceC6707NSbA0F = M8I.A02(m8i).A0F();
            C4378MNf c4378MNf = ((N0K) M8I.A02(m8i).A00.getValue()).A00.A02;
            LDE lde = (LDE) m8i.A02.getValue();
            csz.A0o(c4378MNf);
            csz.A0f(lde);
            C3505Lu9 c3505Lu9 = new C3505Lu9();
            c3505Lu9.A00 = interfaceC6707NSbA0F;
            c3505Lu9.A01 = c4378MNf;
            c3505Lu9.A02 = lde;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3505Lu9;
        }
        if (this instanceof M84) {
            ((AbstractC1735LCe) this.A02.getValue()).A0D();
            WriteWithAICreationViewModel writeWithAICreationViewModel = C4014M8l.A01(this).A05;
            if (writeWithAICreationViewModel == null) {
                AbstractC1600L6t.A1B();
                throw 0S4.createAndThrow();
            }
            NPS nps = new NPS(this, 31);
            NMD nmdA00 = NMD.A00(this, 37);
            NMD nmdA01 = NMD.A00(this, 38);
            boolean zA04 = C5340Mmk.A04();
            c3180Lou = new C2983Llj();
            c3180Lou.A00 = writeWithAICreationViewModel;
            c3180Lou.A03 = nps;
            c3180Lou.A02 = nmdA00;
            c3180Lou.A01 = nmdA01;
            c3180Lou.A04 = zA04;
        } else {
            if (this instanceof M83) {
                Fragment fragment = ((Fragment) this).mParentFragment;
                if (!(fragment instanceof M8R) || (m8r = (M8R) fragment) == null) {
                    return AbstractC1600L6t.A0P();
                }
                M9C m9c = (M9C) m8r.A0D();
                float[] fArr = C3635LwH.A0E;
                Fuk fuk = ((LD9) m8r.A01.getValue()).A04;
                String str = m9c.A04;
                MGZ mgz = m9c.A02;
                String str2 = m9c.A06;
                boolean z5 = m9c.A08;
                String str3 = m9c.A05;
                InterfaceC6707NSb interfaceC6707NSb = m9c.A00;
                C5309Mm7 c5309Mm7 = m9c.A07;
                C4713MaP c4713MaP = m9c.A01;
                18m.A1A(fuk, str, mgz);
                csz.A0i(str3);
                csz.A0j(interfaceC6707NSb);
                C3635LwH c3635LwH = new C3635LwH();
                c3635LwH.A06 = fuk;
                c3635LwH.A03 = str;
                c3635LwH.A02 = mgz;
                c3635LwH.A05 = str2;
                c3635LwH.A08 = z5;
                c3635LwH.A04 = str3;
                c3635LwH.A00 = interfaceC6707NSb;
                c3635LwH.A07 = c5309Mm7;
                c3635LwH.A01 = c4713MaP;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3635LwH;
            }
            if (this instanceof M82) {
                Fragment fragment2 = ((Fragment) this).mParentFragment;
                if (!(fragment2 instanceof M8Q) || (m8q = (M8Q) fragment2) == null) {
                    return AbstractC1600L6t.A0P();
                }
                M98 m98 = (M98) m8q.A0D();
                Fuk fuk2 = ((LD8) m8q.A01.getValue()).A04;
                InterfaceC6707NSb interfaceC6707NSb2 = m98.A00;
                C5309Mm7 c5309Mm8 = m98.A04;
                C4713MaP c4713MaP2 = m98.A01;
                csz.A0n(fuk2);
                csz.A0o(interfaceC6707NSb2);
                C3623Lw4 c3623Lw4 = new C3623Lw4();
                c3623Lw4.A02 = fuk2;
                c3623Lw4.A00 = interfaceC6707NSb2;
                c3623Lw4.A03 = c5309Mm8;
                c3623Lw4.A01 = c4713MaP2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3623Lw4;
            }
            if (this instanceof M8C) {
                M8C m8c = (M8C) this;
                return new C3292Lqi(C4003M8a.A01(m8c).A0F(), C4003M8a.A01(m8c).A01, (LDZ) m8c.A01.getValue());
            }
            if (this instanceof M81) {
                Fragment fragment3 = ((Fragment) this).mParentFragment;
                if (!(fragment3 instanceof M8U) || (m8u = (M8U) fragment3) == null) {
                    return AbstractC1600L6t.A0P();
                }
                long j = C3261LqD.A02;
                C6609NOg c6609NOgA01 = C6609NOg.A01(m8u, 6);
                Fuk fuk3 = ((LD7) m8u.A01.getValue()).A03;
                csz.A0o(fuk3);
                C3261LqD c3261LqD = new C3261LqD();
                c3261LqD.A00 = c6609NOgA01;
                c3261LqD.A01 = fuk3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3261LqD;
            }
            if (this instanceof M80) {
                Fragment fragment4 = ((Fragment) this).mParentFragment;
                csz.A0t(fragment4, "null cannot be cast to non-null type com.meta.metaai.psi.fragment.MetaAIPsiBaseLauncherFragment");
                LDH ldh = (LDH) ((M8Z) fragment4).A00.getValue();
                csz.A0n(ldh);
                c3180Lou = new C2641LgD();
                c3180Lou.A00 = ldh;
            } else if (this instanceof M8F) {
                M8F m8f = (M8F) this;
                Bundle bundleRequireArguments = m8f.requireArguments();
                String string = bundleRequireArguments.getString("USER_PROMPT_KEY", "");
                Fragment fragment5 = ((Fragment) m8f).mParentFragment;
                csz.A0t(fragment5, "null cannot be cast to non-null type com.meta.metaai.psi.fragment.MetaAIPsiBaseLauncherFragment");
                LDH ldh2 = (LDH) ((M8Z) fragment5).A00.getValue();
                csz.A0p(string);
                MetaAIPsiConversationModel metaAIPsiConversationModelA02 = M8F.A02(m8f);
                boolean z6 = false;
                if (ldh2.A06 && bundleRequireArguments.getBoolean("IS_SINGLE_FRAGMENT", false)) {
                    z6 = true;
                }
                c3180Lou = new C2892LkG();
                c3180Lou.A02 = string;
                c3180Lou.A00 = metaAIPsiConversationModelA02;
                c3180Lou.A03 = z6;
                c3180Lou.A01 = ldh2;
            } else {
                if (this instanceof C4002M7z) {
                    return new C3201LpF();
                }
                if (this instanceof C3995M7s) {
                    Fragment fragment6 = ((Fragment) this).mParentFragment;
                    if (!(fragment6 instanceof M8T) || (m8t = (M8T) fragment6) == null) {
                        throw 001.A0Q("Parent fragment must be ThreadPromptSheetFragment");
                    }
                    m8t.A00.getValue();
                    C6563NMl c6563NMlA03 = C6563NMl.A03(this, 60);
                    C6612NOj c6612NOjA03 = C6612NOj.A03(this, 38);
                    csz.A0n((Object) null);
                    c3180Lou = new C2714LhO();
                    c3180Lou.A00 = c6563NMlA03;
                    c3180Lou.A01 = c6612NOjA03;
                } else {
                    if (this instanceof C3994M7r) {
                        Fragment fragment7 = ((Fragment) this).mParentFragment;
                        if (!(fragment7 instanceof C4015M8m) || (c4015M8m = (C4015M8m) fragment7) == null) {
                            return AbstractC1600L6t.A0P();
                        }
                        C6612NOj c6612NOjA04 = ((N0N) c4015M8m.A0D()).A01 != null ? C6612NOj.A03(this, 35) : null;
                        L7H l7hA02 = 18k.A1Y(AbstractC1600L6t.A0V(AbstractC6053N0b.A00(c4015M8m)), 72340898678054274L) ? L7H.A02(this, 117) : null;
                        DeterministicThreadAIViewModel deterministicThreadAIViewModelA0t = AbstractC1601L6u.A0t(c4015M8m);
                        C6612NOj c6612NOjA05 = C6612NOj.A03(this, 34);
                        C6563NMl c6563NMlA04 = C6563NMl.A03(this, 44);
                        csz.A0n(deterministicThreadAIViewModelA0t);
                        C2970LlW c2970LlW = new C2970LlW();
                        c2970LlW.A00 = deterministicThreadAIViewModelA0t;
                        c2970LlW.A03 = c6612NOjA05;
                        c2970LlW.A01 = c6563NMlA04;
                        c2970LlW.A02 = c6612NOjA04;
                        c2970LlW.A04 = l7hA02;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c2970LlW;
                    }
                    if (this instanceof C3993M7q) {
                        DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel = (DeterministicThreadAIAskMetaAiViewModel) M8Y.A01(this).A00.getValue();
                        C6612NOj c6612NOjA06 = C6612NOj.A03(this, 33);
                        C6563NMl c6563NMlA05 = C6563NMl.A03(this, 39);
                        csz.A0n(deterministicThreadAIAskMetaAiViewModel);
                        c3180Lou = new C2808Liu();
                        c3180Lou.A00 = deterministicThreadAIAskMetaAiViewModel;
                        c3180Lou.A02 = c6612NOjA06;
                        c3180Lou.A01 = c6563NMlA05;
                    } else if (this instanceof C4001M7y) {
                        0V3 r1 = this.A02;
                        InterfaceC6707NSb interfaceC6707NSb3 = ((M97) AbstractC1600L6t.A0d(r1.getValue())).A00;
                        C6170N5a c6170N5a = ((M97) AbstractC1600L6t.A0d(r1.getValue())).A01;
                        C6635NPg c6635NPg = new C6635NPg(this, 7);
                        csz.A0n(interfaceC6707NSb3);
                        csz.A0o(c6170N5a);
                        c3180Lou = new C2806Lis();
                        c3180Lou.A00 = interfaceC6707NSb3;
                        c3180Lou.A01 = c6170N5a;
                        c3180Lou.A02 = c6635NPg;
                    } else {
                        if (this instanceof C4000M7x) {
                            Fragment fragment8 = ((Fragment) this).mParentFragment;
                            if (!(fragment8 instanceof AbstractC4010M8h) || (abstractC4010M8h = (AbstractC4010M8h) fragment8) == null) {
                                return AbstractC1600L6t.A0P();
                            }
                            LDL ldl = (LDL) ((M6z) abstractC4010M8h).A01.getValue();
                            csz.A0n(ldl);
                            C2638LgA c2638LgA = new C2638LgA();
                            c2638LgA.A00 = ldl;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c2638LgA;
                        }
                        if (this instanceof C3992M7p) {
                            Fragment fragment9 = ((Fragment) this).mParentFragment;
                            if (!(fragment9 instanceof M8W) || (m8w = (M8W) fragment9) == null) {
                                throw 001.A0Q("Parent fragment must be MetaAIAppInstallFragment");
                            }
                            m8w.A01.getValue();
                            Fragment fragment10 = ((Fragment) this).mParentFragment;
                            if (!(fragment10 instanceof M8W) || (abstractC1735LCe = (AbstractC1735LCe) fragment10) == null) {
                                throw 001.A0Q("Parent fragment must be MetaAIAppInstallFragment");
                            }
                            abstractC1735LCe.A0D();
                            throw 001.A0U("getParams");
                        }
                        if (this instanceof M8E) {
                            csz.A0n(this);
                            Fragment fragment11 = ((Fragment) this).mParentFragment;
                            if (!(fragment11 instanceof M8X) || (m8x = (M8X) fragment11) == null) {
                                throw 001.A0Q("Parent fragment must be PromptPiecePreviewLauncherFragment");
                            }
                            ImagineVideoViewModel imagineVideoViewModel = m8x.A02;
                            if (imagineVideoViewModel == null) {
                                throw 001.A0Q("ViewModel is null");
                            }
                            ImagineVideoPromptPiece imagineVideoPromptPiece = m8x.A01;
                            if (imagineVideoPromptPiece == null) {
                                throw 001.A0Q("PromptPiece is null");
                            }
                            Function0 function0 = m8x.A03;
                            C6087N1l c6087N1lA03 = AbstractC5255Mkh.A03(AbstractC1601L6u.A0o(this));
                            Fuk fuk4 = imagineVideoViewModel.A0R;
                            String str4 = ((C5339Mmj) fuk4.getValue()).A0F;
                            String strA00 = MTX.A00(((C5339Mmj) fuk4.getValue()).A0C);
                            csz.A0o(str4);
                            LinkedHashMap linkedHashMapA13 = 18k.A13();
                            linkedHashMapA13.put("upsell_type", str4);
                            linkedHashMapA13.put("upsell_button_action", strA00);
                            0K2 r3 = c6087N1lA03.A00.A5Z("nme_gai_waterfall_event");
                            if (r3.isSampled()) {
                                r3.A7o(MH6.MOVIE_GEN, "surface");
                                r3.A7o(MHH.IMPRESSION, "event");
                                r3.A7o(MH5.ENTRYPOINT, "stage");
                                r3.A9w("entrypoint", "nme_gai_meta_ai_movie_gen_generation_dialog");
                                r3.A8a("extra_data", linkedHashMapA13);
                                r3.EAs();
                            }
                            C6571NMt c6571NMtA02 = C6571NMt.A02(imagineVideoViewModel, imagineVideoPromptPiece, this, 123);
                            L7M l7mA00 = L7M.A00(c6087N1lA03, this, imagineVideoViewModel, function0, 46);
                            NIR nir = new NIR(this, 2);
                            1Rt r0 = Fv3.A0T();
                            c3180Lou = new C3059Lmx();
                            c3180Lou.A02 = imagineVideoViewModel;
                            c3180Lou.A01 = imagineVideoPromptPiece;
                            c3180Lou.A06 = true;
                            c3180Lou.A04 = c6571NMtA02;
                            c3180Lou.A05 = l7mA00;
                            c3180Lou.A03 = nir;
                            c3180Lou.A00 = r0;
                        } else if (this instanceof M8K) {
                            ImagineVideoViewModel imagineVideoViewModel2 = (ImagineVideoViewModel) ((M8K) this).A06.getValue();
                            1Rt r2 = Fv7.A0W(1Rt.A02);
                            csz.A0n(imagineVideoViewModel2);
                            c3180Lou = new C3244Lpw();
                            c3180Lou.A01 = imagineVideoViewModel2;
                            c3180Lou.A00 = r2;
                        } else if (this instanceof M8M) {
                            long j2 = C3584LvR.A02;
                            C1743LCt c1743LCtA0s = AbstractC1601L6u.A0s((M8M) this);
                            1Rt r4 = Fv7.A0W(1Rt.A02);
                            csz.A0n(c1743LCtA0s);
                            c3180Lou = new C3584LvR();
                            c3180Lou.A01 = c1743LCtA0s;
                            c3180Lou.A00 = r4;
                        } else if (this instanceof M65) {
                            M89 m89 = (M89) this;
                            AbstractC1742LCp abstractC1742LCpA0r = AbstractC1601L6u.A0r(m89);
                            csz.A0n(((AbstractC1734LCd) m89).A03.getValue());
                            C3916M4g c3916M4g = C3916M4g.A00;
                            csz.A0n(abstractC1742LCpA0r);
                            c3180Lou = new C2636Lg7();
                            c3180Lou.A00 = abstractC1742LCpA0r;
                        } else if (this instanceof M69) {
                            M89 m810 = (M89) this;
                            AbstractC1742LCp abstractC1742LCpA0r2 = AbstractC1601L6u.A0r(m810);
                            csz.A0t(abstractC1742LCpA0r2, "null cannot be cast to non-null type com.meta.metaai.imagine.memu.impl.viewmodel.v3.MEmuOnboardingV3ViewModel");
                            M6U m6u2 = (M6U) abstractC1742LCpA0r2;
                            anl anlVar = m6u2.A05;
                            if (anlVar == null || (listA0M = anlVar.A03) == null) {
                                listA0M = 18r.A0M(EnumC4147MDq.values());
                            }
                            if (listA0M.size() == 1) {
                                z4 = listA0M.contains(EnumC4147MDq.A04);
                            }
                            0V3 r5 = ((AbstractC1734LCd) m810).A03;
                            csz.A0n(r5.getValue());
                            C3916M4g c3916M4g2 = C3916M4g.A00;
                            InterfaceC6707NSb interfaceC6707NSb4 = (InterfaceC6707NSb) r5.getValue();
                            7HQ r7 = (7HQ) m810.A04.getValue();
                            C5316MmJ c5316MmJ = m6u2.A06;
                            C5120MhK c5120MhK = c5316MmJ.A00.A00;
                            Bitmap bitmap = c5120MhK != null ? c5120MhK.A00 : null;
                            JVz jVz = (JVz) QJb.A0y(c5316MmJ.A01.A01);
                            String str5 = jVz != null ? jVz.A01 : null;
                            anl anlVar2 = m6u2.A05;
                            if (anlVar2 == null || (enumC4147MDq = anlVar2.A02) == null) {
                                enumC4147MDq = EnumC4147MDq.A04;
                            }
                            NIY niyA13 = AbstractC1600L6t.A13(m6u2, 80);
                            NIY niyA14 = AbstractC1600L6t.A13(m6u2, 81);
                            Integer numA01 = A01(m810);
                            20X r6 = 1Rt.A02;
                            csz.A0n(interfaceC6707NSb4);
                            csz.A0o(r7);
                            c3180Lou = new C3139LoF();
                            c3180Lou.A02 = interfaceC6707NSb4;
                            c3180Lou.A03 = r7;
                            c3180Lou.A00 = bitmap;
                            c3180Lou.A06 = str5;
                            c3180Lou.A07 = listA0M;
                            c3180Lou.A04 = enumC4147MDq;
                            c3180Lou.A0A = z4;
                            c3180Lou.A09 = niyA13;
                            c3180Lou.A08 = niyA14;
                            c3180Lou.A01 = r6;
                            c3180Lou.A05 = numA01;
                        } else if (this instanceof M67) {
                            AbstractC1742LCp abstractC1742LCpA0r3 = AbstractC1601L6u.A0r((M89) this);
                            csz.A0n(abstractC1742LCpA0r3);
                            c3180Lou = new Lg8();
                            c3180Lou.A00 = abstractC1742LCpA0r3;
                        } else if (this instanceof M68) {
                            M89 m811 = (M89) this;
                            0V3 r8 = m811.A06;
                            boolean z7 = r8.getValue() instanceof M6U;
                            InterfaceC6707NSb interfaceC6707NSbA0o = AbstractC1601L6u.A0o(m811);
                            String str6 = (String) m811.A00.getValue();
                            if (z7) {
                                AbstractC1742LCp abstractC1742LCpA0l = AbstractC1600L6t.A0l(r8);
                                Mm8 mm8A0k = AbstractC1600L6t.A0k(m811.A02);
                                Integer numA02 = A01(m811);
                                18n.A1B(interfaceC6707NSbA0o, str6, abstractC1742LCpA0l, mm8A0k);
                                c3180Lou = new C2965LlR();
                                c3180Lou.A00 = interfaceC6707NSbA0o;
                                c3180Lou.A04 = str6;
                                c3180Lou.A02 = abstractC1742LCpA0l;
                                c3180Lou.A01 = mm8A0k;
                                c3180Lou.A03 = numA02;
                            } else {
                                AbstractC1742LCp abstractC1742LCpA0l2 = AbstractC1600L6t.A0l(r8);
                                Mm8 mm8A0k2 = AbstractC1600L6t.A0k(m811.A02);
                                18n.A1B(interfaceC6707NSbA0o, str6, abstractC1742LCpA0l2, mm8A0k2);
                                c3180Lou = new C2885Lk9();
                                c3180Lou.A00 = interfaceC6707NSbA0o;
                                c3180Lou.A03 = str6;
                                c3180Lou.A02 = abstractC1742LCpA0l2;
                                c3180Lou.A01 = mm8A0k2;
                            }
                        } else {
                            if (this instanceof M6A) {
                                M6A m6a = (M6A) this;
                                1Jx r9 = m6a.A00;
                                if (r9 != null) {
                                    return r9;
                                }
                                InterfaceC6707NSb interfaceC6707NSbA0o2 = AbstractC1601L6u.A0o(m6a);
                                C6613NOk c6613NOkA04 = C6613NOk.A04(m6a, 86);
                                C4688MZu c4688MZu = m6a.A01;
                                C6613NOk c6613NOkA05 = C6613NOk.A04(m6a, 87);
                                Integer numA03 = A01(m6a);
                                csz.A0n(interfaceC6707NSbA0o2);
                                csz.A0g(c4688MZu);
                                C3022LmM c3022LmM = new C3022LmM();
                                c3022LmM.A02 = interfaceC6707NSbA0o2;
                                c3022LmM.A00 = m6a;
                                c3022LmM.A05 = c6613NOkA04;
                                c3022LmM.A01 = c4688MZu;
                                c3022LmM.A04 = c6613NOkA05;
                                c3022LmM.A03 = numA03;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                m6a.A00 = c3022LmM;
                                return c3022LmM;
                            }
                            if (this instanceof M66) {
                                M89 m812 = (M89) this;
                                InterfaceC6707NSb interfaceC6707NSbA0o3 = AbstractC1601L6u.A0o(m812);
                                7HQ r10 = (7HQ) m812.A04.getValue();
                                boolean zA1a = 18m.A1a(m812.A01);
                                Integer numA04 = A01(m812);
                                AbstractC1742LCp abstractC1742LCpA0r4 = AbstractC1601L6u.A0r(m812);
                                Fuk fuk5 = null;
                                if ((abstractC1742LCpA0r4 instanceof M6U) && (m6u = (M6U) abstractC1742LCpA0r4) != null) {
                                    fuk5 = m6u.A0U;
                                }
                                return new C3593Lva(interfaceC6707NSbA0o3, r10, numA04, C6613NOk.A04(m812, 85), fuk5, zA1a, false);
                            }
                            if (this instanceof M87) {
                                LCf lCf = (LCf) ((M87) this).A01.getValue();
                                csz.A0n(lCf);
                                c3180Lou = new C2635Lg6();
                                c3180Lou.A00 = lCf;
                            } else if (this instanceof C3998M7v) {
                                LCo lCo = (LCo) ((C3998M7v) this).A00.getValue();
                                1Rt r11 = Fv7.A0W(1Rt.A02);
                                csz.A0n(lCo);
                                c3180Lou = new C2712LhM();
                                c3180Lou.A01 = lCo;
                                c3180Lou.A00 = r11;
                            } else if (this instanceof M8J) {
                                C1744LCw c1744LCwA0q = AbstractC1601L6u.A0q((M8J) this);
                                1Rt r12 = Fv7.A0W(1Rt.A02);
                                csz.A0n(c1744LCwA0q);
                                c3180Lou = new C2711LhL();
                                c3180Lou.A01 = c1744LCwA0q;
                                c3180Lou.A00 = r12;
                            } else if (this instanceof M8H) {
                                M8H m8h = (M8H) this;
                                1Rt r13 = Fv7.A0W(1Rt.A02);
                                InspirationViewModel inspirationViewModel = (InspirationViewModel) m8h.A01.getValue();
                                InterfaceC6707NSb interfaceC6707NSbA0F2 = C4009M8g.A01(m8h).A0F();
                                1Rt r14 = C3507LuB.A03;
                                csz.A0n(inspirationViewModel);
                                c3180Lou = new C3507LuB();
                                c3180Lou.A02 = inspirationViewModel;
                                c3180Lou.A00 = r13;
                                c3180Lou.A01 = interfaceC6707NSbA0F2;
                            } else if (this instanceof M86) {
                                C1736LCh c1736LCh = (C1736LCh) ((M86) this).A00.getValue();
                                1Rt r15 = Fv7.A0W(1Rt.A02);
                                csz.A0n(c1736LCh);
                                c3180Lou = new C2709LhJ();
                                c3180Lou.A01 = c1736LCh;
                                c3180Lou.A00 = r15;
                            } else if (this instanceof M85) {
                                LD1 ld1 = (LD1) ((M85) this).A00.getValue();
                                1Rt r16 = Fv7.A0W(1Rt.A02);
                                csz.A0n(ld1);
                                c3180Lou = new C2707LhH();
                                c3180Lou.A01 = ld1;
                                c3180Lou.A00 = r16;
                            } else if (this instanceof C3997M7u) {
                                LD0 ld0 = (LD0) ((C3997M7u) this).A00.getValue();
                                1Rt r17 = Fv7.A0W(1Rt.A02);
                                csz.A0n(ld0);
                                c3180Lou = new C2706LhG();
                                c3180Lou.A01 = ld0;
                                c3180Lou.A00 = r17;
                            } else if (this instanceof C3996M7t) {
                                C1738LCj c1738LCj = (C1738LCj) ((C3996M7t) this).A00.getValue();
                                1Rt r18 = Fv7.A0W(1Rt.A02);
                                csz.A0n(c1738LCj);
                                c3180Lou = new C2705LhF();
                                c3180Lou.A01 = c1738LCj;
                                c3180Lou.A00 = r18;
                            } else if (this instanceof M8G) {
                                M8G m8g = (M8G) this;
                                1Rt r19 = Fv7.A0W(1Rt.A02);
                                CanvasIcebreakersViewModel canvasIcebreakersViewModel = (CanvasIcebreakersViewModel) m8g.A01.getValue();
                                InterfaceC6707NSb interfaceC6707NSbA0o4 = AbstractC1601L6u.A0o(m8g);
                                csz.A0n(canvasIcebreakersViewModel);
                                csz.A0f(interfaceC6707NSbA0o4);
                                c3180Lou = new C2795Lih();
                                c3180Lou.A02 = canvasIcebreakersViewModel;
                                c3180Lou.A00 = r19;
                                c3180Lou.A01 = interfaceC6707NSbA0o4;
                            } else if (this instanceof M8A) {
                                M8A m8a = (M8A) this;
                                CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) m8a.A02.getValue();
                                if (AbstractC1600L6t.A0h(C3967M6l.A01(m8a).A0B).A0U) {
                                    z3 = C5340Mmk.A05(C3967M6l.A01(m8a).A0F()) ? false : true;
                                }
                                1Rt r20 = Fv7.A0W(1Rt.A02);
                                csz.A0n(canvasCreationViewModel);
                                c3180Lou = new C3283LqZ();
                                c3180Lou.A01 = canvasCreationViewModel;
                                c3180Lou.A02 = z3;
                                c3180Lou.A00 = r20;
                            } else if (this instanceof M8L) {
                                M8L m8l = (M8L) this;
                                InterfaceC6707NSb interfaceC6707NSbA0o5 = AbstractC1601L6u.A0o(m8l);
                                int iA05 = 18m.A05(m8l.A06);
                                MBT mbt = (MBT) m8l.A09.getValue();
                                C4688MZu c4688MZu2 = (C4688MZu) m8l.A07.getValue();
                                boolean zA1a2 = 18m.A1a(m8l.A0A);
                                String str7 = (String) m8l.A08.getValue();
                                C1612L7f c1612L7fA03 = C1612L7f.A03(m8l, 139);
                                C1618L7l c1618L7lA04 = C1618L7l.A04(m8l, 133);
                                C6567NMp c6567NMpA08 = C6567NMp.A08(140);
                                7Bs.A1N(interfaceC6707NSbA0o5, c4688MZu2, mbt);
                                c3180Lou = new C3127Lo3();
                                c3180Lou.A04 = interfaceC6707NSbA0o5;
                                c3180Lou.A01 = m8l;
                                c3180Lou.A00 = iA05;
                                c3180Lou.A02 = c4688MZu2;
                                c3180Lou.A03 = mbt;
                                c3180Lou.A09 = zA1a2;
                                c3180Lou.A05 = str7;
                                c3180Lou.A08 = c1612L7fA03;
                                c3180Lou.A06 = c1618L7lA04;
                                c3180Lou.A07 = c6567NMpA08;
                            } else if (this instanceof M88) {
                                M88 m88 = (M88) this;
                                C1737LCi c1737LCi = (C1737LCi) m88.A02.getValue();
                                float f = AbstractC1602L6v.A0t(m88).A00;
                                String str8 = AbstractC1602L6v.A0t(m88).A06;
                                1Rt r21 = Fv7.A0W(1Rt.A02);
                                C4731Maj c4731Maj = (C4731Maj) m88.A01.getValue();
                                C1612L7f c1612L7fA04 = C1612L7f.A03(m88, 75);
                                csz.A0n(c1737LCi);
                                csz.A0i(c4731Maj);
                                c3180Lou = new C3018LmI();
                                c3180Lou.A03 = c1737LCi;
                                c3180Lou.A00 = f;
                                c3180Lou.A01 = r21;
                                c3180Lou.A04 = str8;
                                c3180Lou.A05 = c1612L7fA04;
                                c3180Lou.A02 = c4731Maj;
                            } else if (this instanceof M8B) {
                                M8B m8b = (M8B) this;
                                C1739LCk c1739LCk = (C1739LCk) m8b.A02.getValue();
                                LDG ldg = (LDG) m8b.A03.getValue();
                                float f2 = AbstractC1602L6v.A0t(m8b).A00;
                                EnumC4098MBs enumC4098MBs = AbstractC1602L6v.A0t(m8b).A04;
                                MBW mbw = AbstractC1602L6v.A0t(m8b).A05;
                                1Rt r110 = Fv7.A0W(1Rt.A02);
                                NPZ npz = new NPZ(m8b, 7);
                                NPZ npz2 = new NPZ(m8b, 8);
                                C1612L7f c1612L7fA05 = C1612L7f.A03(m8b, 73);
                                NPZ npz3 = new NPZ(m8b, 9);
                                C1612L7f c1612L7fA06 = C1612L7f.A03(m8b, 74);
                                C1618L7l c1618L7lA05 = C1618L7l.A04(m8b, 20);
                                C1618L7l c1618L7lA06 = C1618L7l.A04(m8b, 21);
                                int i = AbstractC1602L6v.A0t(m8b).A01;
                                int i2 = AbstractC1602L6v.A0t(m8b).A03;
                                C4731Maj c4731Maj2 = (C4731Maj) m8b.A01.getValue();
                                18m.A1B(c1739LCk, ldg, enumC4098MBs);
                                csz.A0h(mbw);
                                csz.A0q(c4731Maj2, 15);
                                c3180Lou = new C3174Loo();
                                c3180Lou.A07 = c1739LCk;
                                c3180Lou.A08 = ldg;
                                c3180Lou.A00 = f2;
                                c3180Lou.A05 = enumC4098MBs;
                                c3180Lou.A06 = mbw;
                                c3180Lou.A03 = r110;
                                c3180Lou.A0D = npz;
                                c3180Lou.A0E = npz2;
                                c3180Lou.A0B = c1612L7fA05;
                                c3180Lou.A0F = npz3;
                                c3180Lou.A0C = c1612L7fA06;
                                c3180Lou.A0A = c1618L7lA05;
                                c3180Lou.A09 = c1618L7lA06;
                                c3180Lou.A01 = i;
                                c3180Lou.A02 = i2;
                                c3180Lou.A04 = c4731Maj2;
                            } else if (this instanceof C3999M7w) {
                                Fragment fragment12 = ((Fragment) this).mParentFragment;
                                if (!(fragment12 instanceof M8V) || (m8v = (M8V) fragment12) == null) {
                                    return AbstractC1600L6t.A0P();
                                }
                                C4427MPc c4427MPc = ((M93) m8v.A0D()).A01;
                                csz.A0n(requireContext());
                                6wt r22 = AbstractC1600L6t.A0r();
                                List list = c4427MPc.A01;
                                if (!c4427MPc.A05 || list == null) {
                                    List list2 = c4427MPc.A02;
                                    Integer num2 = 0Rv.A00;
                                    C4736Mao c4736Mao = new C4736Mao();
                                    c4736Mao.A00 = 1;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C4813Mc5 c4813Mc5A00 = C5123MhN.A00(c4736Mao, num2, r22.Aqe(MGU.A0Q));
                                    LD6 ld6 = (LD6) m8v.A02.getValue();
                                    L7H l7hA03 = L7H.A02(m8v, 76);
                                    csz.A0q(list2, 0);
                                    c3180Lou = new C3365Lrt();
                                    c3180Lou.A02 = list2;
                                    c3180Lou.A00 = c4813Mc5A00;
                                    c3180Lou.A01 = ld6;
                                    c3180Lou.A03 = l7hA03;
                                    c3180Lou.A04 = false;
                                } else {
                                    List list3 = c4427MPc.A02;
                                    LD6 ld7 = (LD6) m8v.A02.getValue();
                                    L7H l7hA04 = L7H.A02(m8v, 75);
                                    boolean z8 = c4427MPc.A04;
                                    NPS npsA02 = AbstractC5260Mkm.A02(((M93) m8v.A0D()).A00);
                                    csz.A0n(list3);
                                    csz.A0f(ld7);
                                    c3180Lou = new C3028LmS();
                                    c3180Lou.A02 = list3;
                                    c3180Lou.A01 = list;
                                    c3180Lou.A00 = ld7;
                                    c3180Lou.A03 = l7hA04;
                                    c3180Lou.A05 = z8;
                                    c3180Lou.A04 = npsA02;
                                }
                            } else {
                                M8D m8d = (M8D) this;
                                N5W n5w = M8D.A02(m8d).A07;
                                if (!M8D.A02(m8d).A08()) {
                                    num = 0Rv.A00;
                                } else if (M8D.A02(m8d).A07()) {
                                    num = 0Rv.A0N;
                                } else if (((5Bo) M8D.A02(m8d).A0G.getValue()).A02 == 0Rv.A0N) {
                                    num = 0Rv.A0C;
                                } else {
                                    num = !M8D.A02(m8d).A09() ? 0Rv.A01 : 0Rv.A0Y;
                                }
                                69K r111 = M8D.A02(m8d).A06();
                                C6403NEb c6403NEb = M8D.A02(m8d).A06;
                                InterfaceC6707NSb interfaceC6707NSbA0o6 = AbstractC1601L6u.A0o(m8d);
                                LDU lduA02 = M8D.A02(m8d);
                                if (LDU.A00(lduA02) != null) {
                                    z = QJb.A1f(18r.A0O(new MC2[]{MC2.SAVING, MC2.SAVED}), LDU.A00(lduA02)) ? false : true;
                                }
                                LDU lduA03 = M8D.A02(m8d);
                                if (!lduA03.A0H) {
                                    z2 = lduA03.A02 != null;
                                }
                                boolean z9 = M8D.A02(m8d).A0H;
                                boolean zA1X = 18n.A1X(M8D.A02(m8d).A0E);
                                NKM nkm = new NKM(M8D.A02(m8d), 7);
                                NIY niyA15 = AbstractC1600L6t.A13(M8D.A02(m8d), 35);
                                NIU niuA14 = AbstractC1600L6t.A14(M8D.A02(m8d), 65);
                                NIU niuA15 = AbstractC1600L6t.A14(M8D.A02(m8d), 66);
                                NIU niuA16 = AbstractC1600L6t.A14(M8D.A02(m8d), 67);
                                NIY niyA16 = AbstractC1600L6t.A13(M8D.A02(m8d), 36);
                                NIU niuA17 = AbstractC1600L6t.A14(M8D.A02(m8d), 68);
                                NIU niuA18 = AbstractC1600L6t.A14(M8D.A02(m8d), 69);
                                NIU niuA19 = AbstractC1600L6t.A14(M8D.A02(m8d), 70);
                                csz.A0g(c6403NEb);
                                csz.A0h(interfaceC6707NSbA0o6);
                                c3180Lou = new C3180Lou();
                                c3180Lou.A03 = n5w;
                                c3180Lou.A04 = num;
                                c3180Lou.A01 = r111;
                                c3180Lou.A02 = c6403NEb;
                                c3180Lou.A00 = interfaceC6707NSbA0o6;
                                c3180Lou.A0H = z;
                                c3180Lou.A0F = z2;
                                c3180Lou.A0E = zA1X;
                                c3180Lou.A0D = nkm;
                                c3180Lou.A0C = niyA15;
                                c3180Lou.A06 = niuA14;
                                c3180Lou.A08 = niuA15;
                                c3180Lou.A09 = niuA16;
                                c3180Lou.A0B = niyA16;
                                c3180Lou.A07 = niuA17;
                                c3180Lou.A0A = niuA18;
                                c3180Lou.A05 = niuA19;
                                c3180Lou.A0G = z9;
                            }
                        }
                    }
                }
            }
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3180Lou;
    }

    public MEJ A09() {
        0V3 r0;
        if (this instanceof M8M) {
            r0 = ((M8M) this).A02;
        } else {
            if (this instanceof M68) {
                return MEJ.ForceLightMode;
            }
            if (this instanceof M8J) {
                r0 = ((M8J) this).A01;
            } else if (this instanceof M88) {
                r0 = ((M88) this).A00;
            } else {
                r0 = this instanceof M8B ? ((M8B) this).A00 : this.A04;
            }
        }
        return (MEJ) r0.getValue();
    }

    public final void A0A(C5341Mml c5341Mml) {
        csz.A0n(c5341Mml);
        ((AbstractC3907M3x) this.A02.getValue()).A0N(c5341Mml);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public boolean A0B() throws JSONException, 0S4, 0Up {
        ImagineGenerationImageRepository imagineGenerationImageRepository;
        AbstractC1742LCp abstractC1742LCpA0r;
        AbstractC4951MeL abstractC4951MeL;
        if (this instanceof M8F) {
            Fragment fragment = ((Fragment) this).mParentFragment;
            csz.A0t(fragment, "null cannot be cast to non-null type com.meta.metaai.psi.fragment.MetaAIPsiBaseLauncherFragment");
            ((M8Z) fragment).A0Q();
            return true;
        }
        if (this instanceof M8K) {
            M8K m8k = (M8K) this;
            ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) m8k.A06.getValue();
            NTH nth = imagineVideoViewModel.A0D;
            Integer num = 0Rv.A00;
            ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
            String str = imagineVideoParams.A09;
            nth.EBT(num, num, str, null, str, null, null, "ImagineVideoViewModel", MTU.A00(imagineVideoParams), imagineVideoParams.A0C, ImagineVideoViewModel.A02(imagineVideoViewModel, null), false, true);
            if (imagineVideoViewModel.A01 != null) {
                imagineVideoViewModel.A0O.G16(C5103Mh3.A00);
                return true;
            }
            ImagineVideoViewModel.A06(null, imagineVideoViewModel, new CancellationException("Finish without response"), null);
            M8K.A02(m8k);
            return true;
        }
        if (this instanceof M8M) {
            M8M m8m = (M8M) this;
            0V3 r3 = m8m.A04;
            int iOrdinal = C1743LCt.A00(r3).A06.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal == 1) {
                boolean z = C1743LCt.A00(r3).A07 == MC6.EDIT;
                if (m8m.A01) {
                    C3969M6n c3969M6nA01 = C3969M6n.A01(m8m);
                    if (!z) {
                        c3969M6nA01.A0R();
                        return true;
                    }
                    c3969M6nA01.A0R();
                }
            } else if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
                throw 18k.A1A();
            }
            M8M.A04(m8m);
            return true;
        }
        if (this instanceof M89) {
            M89 m89 = (M89) this;
            if (m89 instanceof M69) {
                abstractC1742LCpA0r = AbstractC1601L6u.A0r(m89);
                abstractC4951MeL = M6Q.A00;
            } else if (m89 instanceof M6A) {
                2aZ.A02((String) null);
                boolean z2 = AbstractC1603L6w.A0f(m89.A05).A0K;
                abstractC1742LCpA0r = AbstractC1601L6u.A0r(m89);
                abstractC4951MeL = z2 ? M6H.A00 : M6Q.A00;
            } else {
                abstractC1742LCpA0r = AbstractC1601L6u.A0r(m89);
                abstractC4951MeL = M6H.A00;
            }
            abstractC1742LCpA0r.A0G(abstractC4951MeL);
            return true;
        }
        if (this instanceof M86) {
            C1736LCh c1736LCh = (C1736LCh) ((M86) this).A00.getValue();
            c1736LCh.A0I.AUe((CancellationException) null);
            imagineGenerationImageRepository = c1736LCh.A05;
        } else {
            if (!(this instanceof M85)) {
                if (this instanceof M8A) {
                    C3967M6l c3967M6lA01 = C3967M6l.A01(this);
                    if (AbstractC1600L6t.A0h(c3967M6lA01.A0B).A0c) {
                        c3967M6lA01.A0P(null);
                        return true;
                    }
                    c3967M6lA01.A0O(null);
                    return true;
                }
                if (this instanceof M8L) {
                    ((M8L) this).A07.getValue();
                    2aZ.A02((String) null);
                    return false;
                }
                if (!(this instanceof M8D)) {
                    return false;
                }
                LDU.A05(M8D.A02((M8D) this), 0Rv.A00, null);
                return true;
            }
            LD1 ld1 = (LD1) ((M85) this).A00.getValue();
            ld1.A0D.AUe((CancellationException) null);
            imagineGenerationImageRepository = ld1.A05;
        }
        imagineGenerationImageRepository.A09();
        imagineGenerationImageRepository.A04.A00.evictAll();
        imagineGenerationImageRepository.A0A();
        return false;
    }

    public C5341Mml A0C() {
        return AbstractC1601L6u.A0v(this);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1431943775);
        ((AbstractC3907M3x) this.A02.getValue()).A0N(A0C());
        MEJ mejA09 = A09();
        C6563NMl c6563NMlA03 = C6563NMl.A03(this, 128);
        csz.A0o(mejA09);
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        InterfaceC6707NSb interfaceC6707NSbA0o = AbstractC1601L6u.A0o(this);
        NR8 nr8 = (NR8) this.A00.getValue();
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(contextRequireContext2, mejA09, nr8 instanceof C6024MzY ? nr8 : null, interfaceC6707NSbA0o, c6563NMlA03), mejA09);
        05s.A08(850272717, iA02);
        return lithoViewA01;
    }
}
