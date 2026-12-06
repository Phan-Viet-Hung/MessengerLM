package X;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.emoji.quickemojipicker.controller.QuickEmojiPickerController;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.audio.gen.EnableAudioParameters;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import com.meta.metaai.imagine.presets.repo.ImaginePresetsIntentsRepository;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHW extends Vuz implements fum {
    public final int $t;
    public int A00;
    public boolean A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHW(LDZ ldz, 5Bx r3) {
        super(2, r3);
        this.$t = 9;
        this.A02 = ldz;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        Object obj2;
        boolean z;
        int i;
        switch (this.$t) {
            case 0:
                obj2 = this.A02;
                z = this.A01;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A02;
                z = this.A01;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj2 = this.A02;
                z = this.A01;
                i = 2;
                break;
            case 3:
                obj2 = this.A02;
                z = this.A01;
                i = 3;
                break;
            case 4:
                obj2 = this.A02;
                z = this.A01;
                i = 4;
                break;
            case 5:
                obj2 = this.A02;
                z = this.A01;
                i = 5;
                break;
            case 6:
                obj2 = this.A02;
                z = this.A01;
                i = 6;
                break;
            case 7:
                obj2 = this.A02;
                z = this.A01;
                i = 7;
                break;
            case 8:
                obj2 = this.A02;
                z = this.A01;
                i = 8;
                break;
            default:
                return new NHW((LDZ) this.A02, r6);
        }
        return new NHW(obj2, r6, i, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        NHW nhw;
        if (9 - this.$t != 0) {
            nhw = (NHW) 18k.A1C(obj2, obj, this);
        } else {
            nhw = new NHW((LDZ) this.A02, (5Bx) obj2);
        }
        return nhw.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:13:0x004b A[RETURN] */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object value;
        C5242MkQ c5242MkQ;
        Object value2;
        C5242MkQ c5242MkQ2;
        List list;
        1HI r1;
        Object objA00;
        Lifecycle lifecycle;
        MetaAINuxRepository metaAINuxRepository;
        EnumC4132MDb enumC4132MDb;
        Object objA01 = obj;
        switch (this.$t) {
            case 0:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                18l.A1V(this.A01, (Function1) this.A02);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                18l.A1V(this.A01, ((6wr) this.A02).A0C);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1HI r2 = 1HI.A02;
                int i = this.A00;
                if (i == 0) {
                    04M.A01(objA01);
                    AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) this.A02;
                    aiBotImmersiveRepository.A05 = 18l.A0f();
                    AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = aiBotImmersiveRepository.A04;
                    Application applicationA00 = 0ZN.A00();
                    FbUserSession fbUserSession = aiBotImmersiveRepository.A00;
                    String str = aiBotImmersiveRepository.A05;
                    boolean z = this.A01;
                    this.A00 = 1;
                    objA01 = AiBotImmersivePreviewFetchService.A04(applicationA00, fbUserSession, aiBotImmersivePreviewFetchService, str, this, z);
                    if (objA01 == r2) {
                        return r2;
                    }
                } else {
                    if (i != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                ((AiBotImmersiveRepository) this.A02).A03.A02(((C2502LdD) objA01).A02);
                return Unit.INSTANCE;
            case 3:
                r1 = 1HI.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                } else {
                    04M.A01(objA01);
                    C5985Mym c5985Mym = (C5985Mym) this.A02;
                    Fragment fragment = c5985Mym.A05;
                    if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
                        Lifecycle.State state = Lifecycle.State.STARTED;
                        Fb8 fb8 = new Fb8(c5985Mym, (5Bx) null, this.A01);
                        this.A00 = 1;
                        objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, fb8, this);
                        if (objA00 == r1) {
                            return r1;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 4:
                1HI r3 = 1HI.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    04M.A01(objA01);
                    3CK r5 = 1EX.A03(1EW.A05);
                    VvP vvP = new VvP(this.A02, (5Bx) null, 54);
                    this.A00 = 1;
                    objA01 = 1G9.A00(this, r5, vvP);
                    if (objA01 == r3) {
                        return r3;
                    }
                } else {
                    if (i3 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                int iA00 = 001.A00(objA01);
                QuickEmojiPickerController quickEmojiPickerController = (QuickEmojiPickerController) this.A02;
                List list2 = QuickEmojiPickerController.A1d;
                if (iA00 == quickEmojiPickerController.A02) {
                    QuickEmojiPickerController.A0J(quickEmojiPickerController);
                    if (this.A01) {
                        QuickEmojiPickerController.A0G(quickEmojiPickerController);
                    }
                } else if (quickEmojiPickerController.A1a || this.A01) {
                    quickEmojiPickerController.A1a = false;
                    WFA wfa = quickEmojiPickerController.A0K;
                    if (wfa != null) {
                        wfa.A03 = null;
                    }
                    QuickEmojiPickerController.A0G(quickEmojiPickerController);
                }
                return Unit.INSTANCE;
            case 5:
                1HI r4 = 1HI.A02;
                int i4 = this.A00;
                try {
                    if (i4 == 0) {
                        04M.A01(objA01);
                        LDA lda = (LDA) this.A02;
                        5tF r6 = (5tF) 1DJ.A06(lda.A03, 65620);
                        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                        graphQlQueryParamSetA0Q.A04("include_profile_pics", Boolean.valueOf(this.A01));
                        graphQlQueryParamSetA0Q.A05("profile_picture_size", 7Br.A0v(lda.A00));
                        1ck r7 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(LV6.class, "HatchSocialContextFbQuery", (String) null, "fbandroid", C6488NJn.A00, 765965483, 0, 2477360380L, 2477360380L, false));
                        this.A00 = 1;
                        objA01 = 8Fl.A01(r6, r7, this);
                        if (objA01 == r4) {
                            return r4;
                        }
                    } else {
                        if (i4 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA01);
                    }
                    8Jm r8 = (afs) objA01;
                    LDA lda2 = (LDA) this.A02;
                    if (r8 instanceof 8Jm) {
                        NV2 nv2 = (NV2) HqD.A0n(r8);
                        YnB ynBDdq = nv2 != null ? nv2.Ddq() : null;
                        String strD4g = ynBDdq != null ? ynBDdq.D4g() : null;
                        if (strD4g != null && strD4g.length() != 0) {
                            lda2.A04.A00(WbC.A00);
                            lda2.A02.setValue(ynBDdq);
                        }
                        r8 = AbstractC1600L6t.A0e(Unit.INSTANCE);
                    } else if (!(r8 instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    if (!(r8 instanceof 8Jm)) {
                        if (!(r8 instanceof M4F)) {
                            throw 18k.A1A();
                        }
                        Throwable th = (Throwable) ((M4F) r8).A00;
                        lda2.A05 = false;
                        String string = th.toString();
                        WDG wdg = lda2.A04;
                        wdg.A00(WbB.A00);
                        wdg.A0B.Fuu("OxygenInstallSDK_Error", (string == null || string.length() == 0) ? "failed to fetch hatch social context" : 0SF.A0b("failed to fetch hatch social context: ", string));
                    }
                } catch (CancellationException e) {
                    ((LDA) this.A02).A05 = false;
                    throw e;
                } catch (Throwable th2) {
                    LDA lda3 = (LDA) this.A02;
                    lda3.A05 = false;
                    WDG wdg2 = lda3.A04;
                    wdg2.A00(WbB.A00);
                    wdg2.A0B.softReport("OxygenInstallSDK_Error", "failed to fetch hatch social context", th2);
                }
                return Unit.INSTANCE;
            case 6:
                1HI r9 = 1HI.A02;
                int i5 = this.A00;
                if (i5 == 0) {
                    04M.A01(objA01);
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A02;
                    this.A00 = 1;
                    if (MetaAiRsysSdkRealTimeSession.A03(metaAiRsysSdkRealTimeSession, this) == r9) {
                        return r9;
                    }
                } else {
                    if (i5 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                EnableAudioParameters enableAudioParameters = new EnableAudioParameters("0", 9, this.A01);
                C5166Mi5 c5166Mi5 = ((MetaAiRsysSdkRealTimeSession) this.A02).A0C;
                Bxm bxm = new Bxm(enableAudioParameters, 38);
                Db7 db7 = c5166Mi5.A0D;
                if (db7 != null) {
                    bxm.invoke(db7);
                } else {
                    C5024MfZ.A00(4de.A00, c5166Mi5, bxm, "EnableAudioParameters called before call object is available. Caching the action to execute later");
                }
                return Unit.INSTANCE;
            case 7:
                r1 = 1HI.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                C1739LCk c1739LCk = (C1739LCk) this.A02;
                C5335Mmf c5335Mmf = c1739LCk.A01;
                AiStudioHomeParams aiStudioHomeParams = c1739LCk.A02;
                EnumC4098MBs enumC4098MBs = aiStudioHomeParams.A04;
                MBW mbw = aiStudioHomeParams.A05;
                Integer numA0v = 7Br.A0v(c1739LCk.A01());
                int i7 = aiStudioHomeParams.A02;
                boolean z2 = this.A01;
                this.A00 = 1;
                objA00 = C5335Mmf.A00(c5335Mmf, enumC4098MBs, mbw, numA0v, null, this, i7, z2, false);
                if (objA00 == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            case 8:
                1HI r10 = 1HI.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    04M.A01(objA01);
                    ImaginePresetsIntentsRepository imaginePresetsIntentsRepository = ((LDO) this.A02).A01;
                    boolean z3 = this.A01;
                    this.A00 = 1;
                    String str2 = ImaginePresetsIntentsRepository.A02;
                    objA01 = imaginePresetsIntentsRepository.A01(null, this, z3);
                    if (objA01 == r10) {
                        return r10;
                    }
                } else {
                    if (i8 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                NRU nru = (NRU) objA01;
                LDO ldo = (LDO) this.A02;
                C5039Mfq c5039Mfq = ldo.A02;
                Integer num = c5039Mfq.A03;
                if (num != null) {
                    AbstractC1600L6t.A0Y(c5039Mfq.A05).markerPoint(325715839, num.intValue(), "query_end");
                }
                if (nru instanceof N4F) {
                    MOF mof = ((N4F) nru).A00;
                    ldo.A04 = mof.A00;
                    ldo.A0D = mof.A02;
                    Yoq yoq = ldo.A09;
                    do {
                        value2 = yoq.getValue();
                        c5242MkQ2 = (C5242MkQ) value2;
                        list = mof.A01;
                    } while (!C5242MkQ.A01(c5242MkQ2, value2, c5242MkQ2.A00, EyS.A02(list), yoq));
                    C5039Mfq c5039Mfq2 = ldo.A02;
                    boolean zIsEmpty = list.isEmpty();
                    Integer num2 = c5039Mfq2.A03;
                    if (num2 != null) {
                        C5039Mfq.A00(c5039Mfq2, zIsEmpty ? "empty" : "loaded", num2.intValue(), (short) 2);
                    }
                } else {
                    if (!(nru instanceof N4E)) {
                        throw 18k.A1A();
                    }
                    ldo.A04 = null;
                    ldo.A0D = false;
                    Yoq yoq2 = ldo.A09;
                    do {
                        value = yoq2.getValue();
                        c5242MkQ = (C5242MkQ) value;
                    } while (!C5242MkQ.A01(c5242MkQ, value, c5242MkQ.A00, null, yoq2));
                    C5039Mfq c5039Mfq3 = ldo.A02;
                    Integer num3 = c5039Mfq3.A03;
                    if (num3 != null) {
                        int iIntValue = num3.intValue();
                        C5039Mfq.A01(c5039Mfq3, QJC.A00(20), "fetch", iIntValue);
                        C5039Mfq.A00(c5039Mfq3, "error", iIntValue, (short) 3);
                    }
                }
                return Unit.INSTANCE;
            default:
                r1 = 1HI.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 == 1) {
                        04M.A01(objA01);
                    } else {
                        04M.A01(objA01);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                LDZ ldz = (LDZ) this.A02;
                MetaAINuxRepository metaAINuxRepository2 = ldz.A06;
                EnumC4132MDb enumC4132MDb2 = ldz.A07;
                this.A00 = 1;
                objA01 = metaAINuxRepository2.A02(enumC4132MDb2, this);
                if (objA01 == r1) {
                    return r1;
                }
                LDZ ldz2 = (LDZ) this.A02;
                boolean zA1V = 001.A1V(objA01);
                if (!zA1V) {
                    ldz2.A0F();
                    Yoq yoq3 = ldz2.A0C;
                    Dhh.A1I(yoq3, new C5111MhB(M9L.A00, ((C5111MhB) yoq3.getValue()).A01));
                    if (!ldz2.A0F) {
                        metaAINuxRepository = ldz2.A06;
                        enumC4132MDb = ldz2.A07;
                        this.A01 = zA1V;
                        this.A00 = 3;
                    }
                    return Unit.INSTANCE;
                }
                Yoq yoq4 = ldz2.A0C;
                C5111MhB c5111MhB = (C5111MhB) yoq4.getValue();
                M9K m9k = new M9K();
                m9k.A00 = false;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Dhh.A1I(yoq4, new C5111MhB(m9k, c5111MhB.A01));
                metaAINuxRepository = ldz2.A06;
                enumC4132MDb = ldz2.A07;
                this.A01 = zA1V;
                this.A00 = 2;
                objA00 = MetaAINuxRepository.A00(metaAINuxRepository, enumC4132MDb, this);
                if (objA00 == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHW(Object obj, 5Bx r3, int i, boolean z) {
        super(2, r3);
        this.$t = i;
        this.A02 = obj;
        this.A01 = z;
    }
}
