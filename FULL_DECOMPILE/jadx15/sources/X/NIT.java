package X;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIT extends Vvj implements fum {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    public NIT(Object obj, int i) {
        Class<5Vs> cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.$t = i;
        switch (i) {
            case 0:
                cls = LFO.class;
                str = "updateState(Lcom/facebook/messaging/aibot/botpicker/ugcbot/immersive/activemode/viewmodel/AiBotEmbodimentViewModel$UiState;)V";
                i2 = 4;
                i3 = 2;
                str2 = "updateState";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                cls = 5Vs.class;
                str = "onClose(Lcom/facebook/messaging/business/agent/incomposerentrypoint/BusinessAgentInComposerEntrypointModel;Lcom/facebook/messaging/business/agent/incomposerentrypoint/BusinessAgentInComposerEntrypointPresentationHostToken;)Z";
                i2 = 8;
                i3 = 2;
                str2 = "onClose";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                cls = MessageRepliesBottomSheetFragment.class;
                str = "onLikeReply(Ljava/lang/String;ZLjava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onLikeReply";
                break;
            case 3:
                cls = ImagineVideoViewModel.class;
                str = "handleUploadedMediaId(Lcom/meta/metaai/imagine/video/data/ImagineVideoApiResponse;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handleUploadedMediaId";
                break;
            case 4:
                cls = ImagineVideoViewModel.class;
                str = "logRepositoryEvent(Lcom/meta/metaai/imagine/video/analytics/ServerResponseEventLogData;)V";
                i2 = 4;
                i3 = 2;
                str2 = "logRepositoryEvent";
                break;
            case 5:
                cls = ImagineVideoViewModel.class;
                str = "handleUiStateSideEffects(Lcom/meta/metaai/imagine/video/viewmodel/ImagineVideoViewModel$UiState;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handleUiStateSideEffects";
                break;
            case 6:
                cls = ImagineVideoViewModel.class;
                str = "handleQuotaInfoResponse(Lcom/meta/metaai/imagine/video/data/ImagineVideoApiResponse;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handleQuotaInfoResponse";
                break;
            case 7:
                cls = ImagineVideoViewModel.class;
                str = "handlePresetsResponse(Lcom/meta/metaai/imagine/video/data/ImagineVideoApiResponse;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handlePresetsResponse";
                break;
            case 8:
                cls = ImagineVideoViewModel.class;
                str = "handleVideoGenerationResponse(Lcom/meta/metaai/imagine/video/data/ImagineVideoApiResponse;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handleVideoGenerationResponse";
                break;
            default:
                cls = LCn.class;
                str = "handleFrameUpdate(Lkotlinx/collections/immutable/PersistentList;)V";
                i2 = 4;
                i3 = 2;
                str2 = "handleFrameUpdate";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:49:0x0168  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0Up {
        Object value;
        String str;
        String str2;
        1nX r4;
        Object value2;
        C5339Mmj c5339Mmj;
        Yod yodA02;
        Yod yodA03;
        List list;
        Object value3;
        C5339Mmj c5339Mmj2;
        Yod yodA04;
        ArrayList arrayListA10;
        C5314MmH c5314MmHA00;
        ImagineVideoViewModel imagineVideoViewModel;
        Object value4;
        C5339Mmj c5339Mmj3;
        File file;
        Uri uriFromFile;
        C2478Lcm c2478Lcm;
        boolean z;
        Object value5;
        C4810Mc2 c4810Mc2;
        switch (this.$t) {
            case 0:
                Lc4 lc4 = (Lc4) obj;
                LFO lfo = (LFO) ((Vvj) this).receiver;
                C5154Mht c5154Mht = lc4.A03;
                if (lc4.A07 && c5154Mht != null) {
                    ((MYI) lfo.A0E.getValue()).A02.A01(c5154Mht, false);
                }
                LithoView lithoView = lfo.A03;
                if (lithoView != null) {
                    boolean z2 = lc4.A08;
                    lithoView.setVisibility(z2 ? 0 : 8);
                    if (z2) {
                        FbUserSession fbUserSessionA0E = Fv3.A0E(lfo.A0G);
                        MigColorScheme migColorSchemeA0W = ANS.A0W(lfo.A09);
                        String str3 = lc4.A05.A0J;
                        java.util.Map map = lc4.A01.A0U;
                        if (str3 != null) {
                            if (str3.equals(lfo.A07)) {
                                z = System.currentTimeMillis() - lfo.A00 <= 3000;
                            } else {
                                lfo.A07 = str3;
                                lfo.A00 = System.currentTimeMillis();
                            }
                        }
                        csz.A0n(fbUserSessionA0E);
                        csz.A0o(migColorSchemeA0W);
                        GNK gnk = new GNK();
                        gnk.A00 = fbUserSessionA0E;
                        gnk.A01 = migColorSchemeA0W;
                        gnk.A02 = str3;
                        gnk.A03 = map;
                        gnk.A04 = z;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A12(gnk);
                    }
                }
                LithoView lithoView2 = lfo.A02;
                if (lithoView2 != null) {
                    LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lfo);
                    FbUserSession fbUserSessionA0E2 = Fv3.A0E(lfo.A0G);
                    C5338Mmi c5338Mmi = lc4.A05;
                    String str4 = c5338Mmi.A0H;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = c5338Mmi.A0K;
                    String str6 = str5 != null ? str5 : "";
                    MigColorScheme migColorSchemeA0W2 = ANS.A0W(lfo.A09);
                    ThreadKey threadKey = ((AiThreadIdentifier) lfo.A0D.getValue()).A00;
                    MOC moc = c5338Mmi.A06;
                    MOC moc2 = c5338Mmi.A05;
                    MOD mod = c5338Mmi.A07;
                    NRC nrc = c5338Mmi.A0A;
                    N1N n1n = nrc instanceof N1N ? (N1N) nrc : null;
                    boolean z3 = lc4.A06;
                    NIU niuA14 = AbstractC1600L6t.A14(lfo.A0J.getValue(), 3);
                    csz.A0o(fbUserSessionA0E2);
                    csz.A0h(migColorSchemeA0W2);
                    C3142LoI c3142LoI = new C3142LoI();
                    c3142LoI.A0A = lifecycleScope;
                    c3142LoI.A00 = fbUserSessionA0E2;
                    c3142LoI.A07 = str4;
                    c3142LoI.A08 = str6;
                    c3142LoI.A02 = migColorSchemeA0W2;
                    c3142LoI.A01 = threadKey;
                    c3142LoI.A04 = moc;
                    c3142LoI.A03 = moc2;
                    c3142LoI.A05 = mod;
                    c3142LoI.A06 = n1n;
                    c3142LoI.A0B = z3;
                    c3142LoI.A09 = niuA14;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView2.A12(c3142LoI);
                }
                LithoView lithoView3 = lfo.A04;
                if (lithoView3 != null && lc4.A09 && (c2478Lcm = lc4.A00) != null) {
                    FbUserSession fbUserSessionA0E3 = Fv3.A0E(lfo.A0G);
                    MigColorScheme migColorSchemeA0W3 = ANS.A0W(lfo.A09);
                    1zx r3 = 19I.A07(lfo.A0A);
                    C0560Kkd c0560Kkd = new C0560Kkd(lfo.A0J.getValue(), 1);
                    18m.A1A(fbUserSessionA0E3, migColorSchemeA0W3, r3);
                    C2920Lki c2920Lki = new C2920Lki();
                    c2920Lki.A00 = fbUserSessionA0E3;
                    c2920Lki.A03 = migColorSchemeA0W3;
                    c2920Lki.A01 = r3;
                    c2920Lki.A02 = c2478Lcm;
                    c2920Lki.A04 = c0560Kkd;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView3.A12(c2920Lki);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                6P4 r5 = (6P4) obj;
                6Y5 r2 = (6Y5) obj2;
                csz.A0n(r5);
                csz.A0o(r2);
                5Vs.A0F((5Vs) ((Vvj) this).receiver, r5, r2, 0Rv.A00);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String str7 = (String) obj;
                boolean zA1V = 001.A1V(obj2);
                csz.A0n(str7);
                MessageRepliesBottomSheetFragment.A0D((MessageRepliesBottomSheetFragment) ((Vvj) this).receiver, str7, null, zA1V);
                return Unit.INSTANCE;
            case 3:
                InterfaceC6680NRa interfaceC6680NRa = (InterfaceC6680NRa) obj;
                ImagineVideoViewModel imagineVideoViewModel2 = (ImagineVideoViewModel) ((Vvj) this).receiver;
                if (!(imagineVideoViewModel2 instanceof M6w)) {
                    csz.A0q(interfaceC6680NRa, 0);
                    imagineVideoViewModel2.A0H();
                    if (interfaceC6680NRa instanceof N4W) {
                        while (!C5339Mmj.A0A(imagineVideoViewModel2.A0P)) {
                        }
                        c5314MmHA00 = imagineVideoViewModel2.A0H.A03(new NIR(imagineVideoViewModel2, 3));
                        imagineVideoViewModel = imagineVideoViewModel2;
                    } else if (interfaceC6680NRa instanceof N4X) {
                        0V3 r6 = imagineVideoViewModel2.A0K;
                        LCn lCn = (LCn) r6.getValue();
                        5Jf r0 = lCn.A07;
                        if (r0 != null) {
                            r0.AUe((CancellationException) null);
                        }
                        lCn.A07 = null;
                        Yoq yoq = imagineVideoViewModel2.A0P;
                        do {
                            value4 = yoq.getValue();
                            c5339Mmj3 = (C5339Mmj) value4;
                            file = imagineVideoViewModel2.A02;
                        } while (!yoq.AYl(value4, C5339Mmj.A00(null, null, null, c5339Mmj3, null, null, null, null, null, null, null, null, null, (file == null || (uriFromFile = Uri.fromFile(file)) == null) ? null : uriFromFile.toString(), null, null, null, null, null, 0.0f, 0.0f, 0, -65575, 8191, 0L, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                        ((LCn) r6.getValue()).A01();
                        ImagineVideoViewModel.A0F(imagineVideoViewModel2, false);
                    }
                    break;
                } else {
                    M6w m6w = (M6w) imagineVideoViewModel2;
                    csz.A0n(interfaceC6680NRa);
                    m6w.A0H();
                    if (interfaceC6680NRa.equals(idn.A00) || (interfaceC6680NRa instanceof N4X)) {
                        Fuk fuk = m6w.A0R;
                        if (((C5339Mmj) fuk.getValue()).A0Q && ((C5339Mmj) fuk.getValue()).A05 != null) {
                            m6w.A0J(((C5339Mmj) fuk.getValue()).A05, null);
                        }
                    } else if (interfaceC6680NRa instanceof N4W) {
                        c5314MmHA00 = m6w.A05.A03(C6563NMl.A03(m6w, 10));
                        imagineVideoViewModel = m6w;
                    }
                    break;
                }
                return Unit.INSTANCE;
            case 4:
                ImagineVideoViewModel.A04((iN7) obj, (ImagineVideoViewModel) ((Vvj) this).receiver);
                return Unit.INSTANCE;
            case 5:
                C5339Mmj c5339Mmj4 = (C5339Mmj) obj;
                ImagineVideoViewModel imagineVideoViewModel3 = (ImagineVideoViewModel) ((Vvj) this).receiver;
                ImagineVideoViewModel.A08(imagineVideoViewModel3);
                if (!c5339Mmj4.A0h && c5339Mmj4.A0U) {
                    ImagineVideoRepository imagineVideoRepository = imagineVideoViewModel3.A0E;
                    b0N b0n = ImagineVideoRepository.A0K;
                    InterfaceC6707NSb interfaceC6707NSb = imagineVideoRepository.A03;
                    csz.A0q(interfaceC6707NSb, 0);
                    boolean zA0l = 1Y8.A0l(interfaceC6707NSb, "imagine_video_has_seen_free_generations_nux");
                    1Xx.A05(interfaceC6707NSb, "imagine_video_has_seen_free_generations_nux", true);
                    if (!zA0l) {
                        C5109Mh9 c5109Mh9 = imagineVideoViewModel3.A0H;
                        EnumC4097MBr enumC4097MBr = EnumC4097MBr.Success;
                        Context context = c5109Mh9.A00;
                        c5314MmHA00 = C5109Mh9.A00(enumC4097MBr, N0A.A00, c5109Mh9, context.getString(2132029506), context.getString(2132029497), null, null);
                        imagineVideoViewModel = imagineVideoViewModel3;
                    }
                    break;
                }
                return Unit.INSTANCE;
            case 6:
                ((ImagineVideoViewModel) ((Vvj) this).receiver).A0H();
                return Unit.INSTANCE;
            case 7:
                InterfaceC6680NRa interfaceC6680NRa2 = (InterfaceC6680NRa) obj;
                ImagineVideoViewModel imagineVideoViewModel4 = (ImagineVideoViewModel) ((Vvj) this).receiver;
                if (csz.areEqual(interfaceC6680NRa2, idn.A00)) {
                    Yoq yoq2 = imagineVideoViewModel4.A0P;
                    do {
                        value3 = yoq2.getValue();
                        c5339Mmj2 = (C5339Mmj) value3;
                        ArrayList arrayListA11 = 001.A10(4);
                        int i = 0;
                        int i2 = 0;
                        do {
                            arrayListA11.add(null);
                            i2++;
                        } while (i2 < 4);
                        yodA04 = EyS.A02(arrayListA11);
                        arrayListA10 = 001.A10(8);
                        do {
                            arrayListA10.add(null);
                            i++;
                        } while (i < 8);
                    } while (!yoq2.AYl(value3, C5339Mmj.A00(null, null, null, c5339Mmj2, null, null, null, null, null, null, null, null, null, null, null, null, null, yodA04, EyS.A02(arrayListA10), 0.0f, 0.0f, 0, -28673, 8191, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                } else if (interfaceC6680NRa2 instanceof N4W) {
                    C5109Mh9 c5109Mh10 = imagineVideoViewModel4.A0H;
                    NIU niuA15 = AbstractC1600L6t.A14(imagineVideoViewModel4, 129);
                    EnumC4097MBr enumC4097MBr2 = EnumC4097MBr.Error;
                    Context context2 = c5109Mh10.A00;
                    imagineVideoViewModel4.A0I(C5109Mh9.A00(enumC4097MBr2, N09.A00, c5109Mh10, context2.getString(2132029487), null, context2.getString(2132029512), niuA15));
                } else if (interfaceC6680NRa2 instanceof N4X) {
                    Object obj3 = ((N4X) interfaceC6680NRa2).A00;
                    Iterable iterable = (Iterable) obj3;
                    Iterator it = iterable.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            List list2 = ((MNZ) next).A01;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it2 = list2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        continue;
                                    } else if (((ImagineVideoPromptPiece) it2.next()).A07) {
                                        if (next != null) {
                                            1nX r7 = 39B.A05();
                                            ArrayList arrayListA12 = Fv5.A10(next, r7);
                                            for (Object obj4 : iterable) {
                                                if (!csz.areEqual(obj4, next)) {
                                                    arrayListA12.add(obj4);
                                                }
                                            }
                                            r7.addAll(arrayListA12);
                                            r4 = 39B.A07(r7);
                                        }
                                    }
                                }
                            }
                        }
                        r4 = (List) obj3;
                    }
                    MNZ mnz = (MNZ) QJb.A0y(r4);
                    Yoq yoq3 = imagineVideoViewModel4.A0P;
                    do {
                        value2 = yoq3.getValue();
                        c5339Mmj = (C5339Mmj) value2;
                        yodA02 = EyS.A02(r4);
                        if (mnz == null || (list = mnz.A01) == null || (yodA03 = EyS.A02(list)) == null) {
                            yodA03 = huj.A01;
                        }
                    } while (!yoq3.AYl(value2, C5339Mmj.A00(null, null, mnz, c5339Mmj, null, null, null, null, null, null, null, null, null, null, null, null, null, yodA02, yodA03, 0.0f, 0.0f, 0, -28673, 8191, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                    ImagineVideoViewModel.A08(imagineVideoViewModel4);
                }
                return Unit.INSTANCE;
            case 8:
                InterfaceC6680NRa interfaceC6680NRa3 = (InterfaceC6680NRa) obj;
                ImagineVideoViewModel imagineVideoViewModel5 = (ImagineVideoViewModel) ((Vvj) this).receiver;
                if (interfaceC6680NRa3 instanceof N4W) {
                    0sS.A0K("ImagineVideoViewModel", "Error fetching video generation", new Object[]{((N4W) interfaceC6680NRa3).A00});
                    ImagineVideoViewModel.A09(imagineVideoViewModel5);
                    ImagineVideoRepository.A00();
                } else if (interfaceC6680NRa3 instanceof N4X) {
                    ImagineVideoRepository.A00();
                    ImagineVideoGeneration imagineVideoGeneration = (ImagineVideoGeneration) ((N4X) interfaceC6680NRa3).A00;
                    Integer num = imagineVideoGeneration.A03;
                    switch (num.intValue()) {
                        case 0:
                            imagineVideoViewModel5.A04.AUe((CancellationException) null);
                            C4852Mcj c4852Mcj = imagineVideoViewModel5.A0F;
                            ImagineVideoGeneration imagineVideoGeneration2 = imagineVideoViewModel5.A01;
                            if (imagineVideoGeneration2 != null) {
                                str = imagineVideoGeneration2.A08;
                                str2 = imagineVideoGeneration2.A04;
                            } else {
                                str = null;
                                str2 = null;
                            }
                            ImagineVideoPromptPiece imagineVideoPromptPiece = ((C5339Mmj) imagineVideoViewModel5.A0R.getValue()).A05;
                            String str8 = imagineVideoGeneration.A06;
                            String str9 = imagineVideoGeneration.A05;
                            String str10 = imagineVideoGeneration.A09;
                            ImagineVideoGeneration imagineVideoGeneration3 = new ImagineVideoGeneration(imagineVideoPromptPiece, num, str8, str2, str, str9, str10, imagineVideoGeneration.A07, imagineVideoGeneration.A01, imagineVideoGeneration.A00);
                            csz.A0n(imagineVideoGeneration3);
                            ImagineVideoResponse.Success success = new ImagineVideoResponse.Success();
                            success.A00 = imagineVideoGeneration3;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4852Mcj.A01(success);
                            imagineVideoViewModel5.A01 = null;
                            imagineVideoViewModel5.A0I.ELv();
                            ImagineVideoViewModel.A0E(imagineVideoViewModel5, str8, str9);
                            NTH nth = imagineVideoViewModel5.A0D;
                            ImagineVideoParams imagineVideoParams = imagineVideoViewModel5.A0G;
                            String strA00 = MTU.A00(imagineVideoParams);
                            String str11 = imagineVideoParams.A0C;
                            String str12 = imagineVideoParams.A09;
                            EnumC4135MDe enumC4135MDe = EnumC4135MDe.SceneId;
                            String str13 = imagineVideoGeneration.A08;
                            if (str13 == null) {
                                str13 = "";
                            }
                            nth.ECx(strA00, str11, str12, ImagineVideoViewModel.A02(imagineVideoViewModel5, ANT.A0q(EnumC4135MDe.UserPrompt, str10, 02y.A00(enumC4135MDe, str13), 02y.A00(EnumC4135MDe.GeneratedVideoId, str8))), false);
                            break;
                        case TonePalette.NEUTRAL /* 1 */:
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        case 6:
                        case 7:
                            ImagineVideoViewModel.A09(imagineVideoViewModel5);
                            break;
                        case 3:
                        case 4:
                        case 5:
                            long j = imagineVideoGeneration.A01 * 1000;
                            long j2 = imagineVideoGeneration.A00 * 1000;
                            Yoq yoq4 = imagineVideoViewModel5.A0P;
                            do {
                                value = yoq4.getValue();
                            } while (!yoq4.AYl(value, C5339Mmj.A00(null, null, null, (C5339Mmj) value, null, null, null, null, null, null, Long.valueOf(j), Long.valueOf(j2), null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -1275133956, 8063, 0L, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false)));
                            break;
                        default:
                            throw 18k.A1A();
                    }
                }
                return Unit.INSTANCE;
            default:
                Yod yod = (Yod) obj;
                Yoq yoq5 = ((LCn) ((Vvj) this).receiver).A09;
                do {
                    value5 = yoq5.getValue();
                    c4810Mc2 = (C4810Mc2) value5;
                } while (!yoq5.AYl(value5, C4810Mc2.A00(yod, c4810Mc2.A01, c4810Mc2.A00, c4810Mc2.A02, c4810Mc2.A03, c4810Mc2.A05)));
                return Unit.INSTANCE;
        }
        imagineVideoViewModel.A0I(c5314MmHA00);
        return Unit.INSTANCE;
    }
}
