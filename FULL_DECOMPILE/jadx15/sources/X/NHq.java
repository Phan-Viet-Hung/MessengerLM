package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.emoji.quickemojipicker.controller.QuickEmojiPickerController;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.meta.metaai.components.voice.viewmodel.LinkAwareSupportToastScheduler;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.shared.quota.impl.BenefitQuotaGate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHq extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public boolean A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHq(Object obj, 5Bx r3, int i, boolean z) {
        super(2, r3);
        this.$t = i;
        this.A03 = obj;
        this.A02 = z;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        Object obj2;
        boolean z;
        int i;
        boolean z2;
        Object obj3;
        Object obj4;
        int i2;
        switch (this.$t) {
            case 0:
                return new NHq(this.A03, r11, 0, this.A02);
            case TonePalette.NEUTRAL /* 1 */:
                obj3 = this.A03;
                obj4 = this.A01;
                z2 = this.A02;
                i2 = 1;
                return new NHq(obj4, obj3, r11, i2, z2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                NHq nHq = new NHq(this.A03, this.A01, r11, 2);
                nHq.A02 = 001.A1V(obj);
                return nHq;
            case 3:
                return new NHq(this.A03, this.A01, r11, 3);
            case 4:
                obj2 = this.A03;
                z = this.A02;
                i = 4;
                break;
            case 5:
                obj2 = this.A03;
                z = this.A02;
                i = 5;
                break;
            case 6:
                z2 = this.A02;
                obj3 = this.A03;
                obj4 = this.A01;
                i2 = 6;
                return new NHq(obj4, obj3, r11, i2, z2);
            default:
                z2 = this.A02;
                obj3 = this.A03;
                obj4 = this.A01;
                i2 = 7;
                return new NHq(obj4, obj3, r11, i2, z2);
        }
        NHq nHq2 = new NHq(obj2, r11, i, z);
        nHq2.A01 = obj;
        return nHq2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:150:0x02ba A[RETURN] */
    public final Object invokeSuspend(Object obj) throws Exception {
        C5344Mmo c5344Mmo;
        MC5 mc5;
        Object value;
        C4792Mbj c4792Mbj;
        Object value2;
        C4792Mbj c4792Mbj2;
        1HI r6;
        Object objA00;
        BenefitQuotaGate benefitQuotaGate;
        Object obj2;
        switch (this.$t) {
            case 0:
                r6 = 1HI.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else {
                    04M.A01(obj);
                    AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) this.A03;
                    C2495Ld6 c2495Ld6A06 = aiBotImmersivePreviewTabViewModel.A06();
                    if (c2495Ld6A06 != null) {
                        AiBotImmersiveRepository aiBotImmersiveRepository = aiBotImmersivePreviewTabViewModel.A07;
                        boolean zA0n = HqC.A0P(aiBotImmersivePreviewTabViewModel.A03).A0n(aiBotImmersivePreviewTabViewModel.A02, c2495Ld6A06.A0B);
                        boolean z = this.A02;
                        this.A01 = null;
                        this.A00 = 1;
                        objA00 = aiBotImmersiveRepository.A03(this, zA0n, z);
                        if (objA00 == r6) {
                            return r6;
                        }
                    }
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r7 = 1HI.A02;
                int i2 = this.A00;
                try {
                    if (i2 == 0) {
                        04M.A01(obj);
                        3CK r8 = 1EX.A03(1EW.A05);
                        VvD vvD = new VvD((XMg) this.A01, (QuickEmojiPickerController) this.A03, (5Bx) null, 50);
                        this.A00 = 1;
                        obj = 1G9.A00(this, r8, vvD);
                        if (obj == r7) {
                            return r7;
                        }
                    } else {
                        if (i2 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(obj);
                    }
                    02y r10 = (02y) obj;
                    java.util.Map map = (java.util.Map) r10.first;
                    List listA01 = (List) r10.second;
                    QuickEmojiPickerController quickEmojiPickerController = (QuickEmojiPickerController) this.A03;
                    List list = QuickEmojiPickerController.A1d;
                    if (quickEmojiPickerController.A1Z) {
                        return Unit.INSTANCE;
                    }
                    if (map.isEmpty()) {
                        quickEmojiPickerController.A1a = true;
                        4NT r0 = quickEmojiPickerController.A0b;
                        if (r0 == null) {
                            r0 = 4NS.A0N();
                        }
                        QuickEmojiPickerController.A0U(quickEmojiPickerController, QuickEmojiPickerController.A02(quickEmojiPickerController, r0));
                        return Unit.INSTANCE;
                    }
                    boolean zA00 = ((XMg) this.A01).A00();
                    4NT r1 = quickEmojiPickerController.A0b;
                    if (r1 == null) {
                        r1 = 4NS.A0N();
                    }
                    LinkedHashMap linkedHashMapA0B = 4NS.A0B(r1, map);
                    List listA02 = QuickEmojiPickerController.A02(quickEmojiPickerController, linkedHashMapA0B);
                    if (!zA00) {
                        listA01 = QuickEmojiPickerController.A01(quickEmojiPickerController, linkedHashMapA0B);
                    }
                    quickEmojiPickerController.A0b = linkedHashMapA0B;
                    quickEmojiPickerController.A0X = listA01;
                    quickEmojiPickerController.A1a = true;
                    if (this.A02 && quickEmojiPickerController.A0s) {
                        quickEmojiPickerController.A0s = false;
                        QuickEmojiPickerController.A0J(quickEmojiPickerController);
                    }
                    Xgc xgc = quickEmojiPickerController.A0P;
                    if (xgc == null) {
                        csz.A0x("emojiDataRepository");
                        throw 0S4.createAndThrow();
                    }
                    int iA0B = xgc.A0B();
                    if (iA0B != quickEmojiPickerController.A02) {
                        quickEmojiPickerController.A02 = iA0B;
                        QuickEmojiPickerController.A0J(quickEmojiPickerController);
                        if (QuickEmojiPickerController.A0d(quickEmojiPickerController)) {
                            QuickEmojiPickerController.A0R(quickEmojiPickerController, quickEmojiPickerController.A0T);
                        }
                    }
                    QuickEmojiPickerController.A0A(quickEmojiPickerController);
                    QuickEmojiPickerController.A0U(quickEmojiPickerController, listA02);
                    if (!QuickEmojiPickerController.A0d(quickEmojiPickerController)) {
                        QuickEmojiPickerController.A0Q(quickEmojiPickerController, new N8U(quickEmojiPickerController), listA01);
                    }
                    if (!this.A02 && quickEmojiPickerController.A0s && 3mc.A01 != null) {
                        quickEmojiPickerController.A1a = false;
                        QuickEmojiPickerController.A0G(quickEmojiPickerController);
                    }
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    0sS.A0K("QuickEmojiPickerCtrl", "Remaining categories load FAILED: %s", new Object[]{e.getMessage()});
                    QuickEmojiPickerController quickEmojiPickerController2 = (QuickEmojiPickerController) this.A03;
                    List list2 = QuickEmojiPickerController.A1d;
                    quickEmojiPickerController2.A1a = true;
                    4NT r2 = quickEmojiPickerController2.A0b;
                    if (r2 == null) {
                        r2 = 4NS.A0N();
                    }
                    QuickEmojiPickerController.A0U(quickEmojiPickerController2, QuickEmojiPickerController.A02(quickEmojiPickerController2, r2));
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                boolean z2 = this.A02;
                1HI r9 = 1HI.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    04M.A01(obj);
                    this.A02 = z2;
                    this.A00 = 1;
                    if (1yl.A01(this, 2000L) == r9) {
                        return r9;
                    }
                } else {
                    if (i3 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                }
                C1791LFi c1791LFi = (C1791LFi) this.A03;
                CallerContext callerContext = C1791LFi.A0x;
                LithoView lithoView = c1791LFi.A08;
                if (lithoView == null) {
                    Fv3.A18();
                    throw 0S4.createAndThrow();
                }
                Integer numA07 = C1791LFi.A07(lithoView, c1791LFi, Fv4.A0m(c1791LFi, 2132038399));
                if (numA07 != null) {
                    int iIntValue = numA07.intValue();
                    1G5 r3 = (1G5) this.A01;
                    Number numberA0v = (Number) r3.element;
                    if (!z2) {
                        if (numberA0v == null) {
                            numberA0v = 7Br.A0v(iIntValue);
                        }
                        r3.element = numberA0v;
                    } else if (numberA0v != null && iIntValue == numberA0v.intValue()) {
                        StatusComposerViewModel statusComposerViewModelA06 = C1791LFi.A06(c1791LFi);
                        Rmz rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModelA06.A0e);
                        C5332Mmc c5332Mmc = statusComposerViewModelA06.A05;
                        if (c5332Mmc == null) {
                            csz.A0x("statusCreationLogger");
                            throw 0S4.createAndThrow();
                        }
                        0I6 r4 = rmzA0W.A01("status_share_rendered_stale", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                        if (r4 != null) {
                            r4.ABQ("element_types", StatusComposerViewModel.A0R(statusComposerViewModelA06));
                            r4.report();
                        }
                    }
                }
                return Unit.INSTANCE;
            case 3:
                r6 = 1HI.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 == 1) {
                        04M.A01(obj);
                    } else {
                        04M.A01(obj);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                LDY ldy = (LDY) this.A03;
                long j = LDY.A0w;
                LinkAwareSupportToastScheduler linkAwareSupportToastScheduler = ldy.A0A;
                Yoq yoq = ldy.A0c;
                this.A00 = 1;
                obj = linkAwareSupportToastScheduler.A00(this, yoq);
                if (obj == r6) {
                    return r6;
                }
                boolean zA1V = 001.A1V(obj);
                if (zA1V) {
                    3CK r5 = 1GE.A00;
                    4Di r11 = 1vc.A00;
                    NIA niaA01 = NIA.A01(this.A01, this.A03, null, 28);
                    this.A02 = zA1V;
                    this.A00 = 2;
                    objA00 = 1G9.A00(this, r11, niaA01);
                    if (objA00 == r6) {
                        return r6;
                    }
                }
                return Unit.INSTANCE;
            case 4:
                02y r12 = (02y) this.A01;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                Yoq yoq2 = ((ImagineGenerationImageRepository) this.A03).A0A;
                boolean z3 = this.A02;
                do {
                    value2 = yoq2.getValue();
                    c4792Mbj2 = (C4792Mbj) value2;
                } while (!yoq2.AYl(value2, c4792Mbj2 == null ? null : ImagineGenerationImageRepository.A00(c4792Mbj2, (C4828McK) r12.first, (AbstractC4275MIy) r12.second, z3)));
                return Unit.INSTANCE;
            case 5:
                02y r13 = (02y) this.A01;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                Yoq yoq3 = ((ImagineGenerationImageRepository) this.A03).A0A;
                boolean z4 = this.A02;
                do {
                    value = yoq3.getValue();
                    c4792Mbj = (C4792Mbj) value;
                } while (!yoq3.AYl(value, c4792Mbj == null ? null : ImagineGenerationImageRepository.A00(c4792Mbj, (C4828McK) r13.first, (AbstractC4275MIy) r13.second, z4)));
                return Unit.INSTANCE;
            case 6:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                if (!this.A02 && (((mc5 = (c5344Mmo = (C5344Mmo) this.A03).A06) == MC5.REMIX || mc5 == MC5.WARDROBE) && !c5344Mmo.A0X)) {
                    ((L9P) this.A01).A05();
                    ((L9P) this.A01).A06();
                }
                return Unit.INSTANCE;
            default:
                1HI r14 = 1HI.A02;
                int i5 = this.A00;
                try {
                    if (i5 == 0) {
                        04M.A01(obj);
                        BenefitQuotaGate benefitQuotaGate2 = (BenefitQuotaGate) this.A03;
                        long j2 = benefitQuotaGate2.A02.A01;
                        NIF nif = new NIF(benefitQuotaGate2, null, 61);
                        this.A00 = 1;
                        obj = 7Hy.A02(this, nif, j2);
                        if (obj == r14) {
                            return r14;
                        }
                    } else {
                        if (i5 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(obj);
                    }
                    InterfaceC6694NRo interfaceC6694NRo = (InterfaceC6694NRo) obj;
                    if (interfaceC6694NRo instanceof N72) {
                        C4401MOc c4401MOc = ((N72) interfaceC6694NRo).A00;
                        if (!c4401MOc.A00.A04) {
                            BenefitQuotaGate.A00(c4401MOc, (BenefitQuotaGate) this.A03, (Function0) this.A01);
                        } else {
                            Function0 function0 = (Function0) this.A01;
                            if (function0 != null) {
                                BenefitQuotaGate.A01((BenefitQuotaGate) this.A03, function0);
                            }
                        }
                    } else {
                        if (interfaceC6694NRo instanceof N70) {
                            benefitQuotaGate = (BenefitQuotaGate) this.A03;
                            obj2 = this.A01;
                        } else if (interfaceC6694NRo instanceof N73) {
                            Function0 function1 = (Function0) this.A01;
                            if (function1 != null) {
                                BenefitQuotaGate.A01((BenefitQuotaGate) this.A03, function1);
                            }
                        } else {
                            if (!(interfaceC6694NRo instanceof N71) && interfaceC6694NRo != null) {
                                throw 18k.A1A();
                            }
                            benefitQuotaGate = (BenefitQuotaGate) this.A03;
                            obj2 = this.A01;
                        }
                        BenefitQuotaGate.A02(benefitQuotaGate, (Function0) obj2);
                    }
                } catch (CancellationException e2) {
                    ((BenefitQuotaGate) this.A03).A04.set(false);
                    throw e2;
                } catch (Exception e3) {
                    0sS.A0H("BenefitQuotaGate", "waitForQuotaInternal: exception", e3);
                    BenefitQuotaGate benefitQuotaGate3 = (BenefitQuotaGate) this.A03;
                    Function0 function2 = (Function0) this.A01;
                    e3.getMessage();
                    BenefitQuotaGate.A02(benefitQuotaGate3, function2);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHq(Object obj, Object obj2, 5Bx r4, int i, boolean z) {
        super(2, r4);
        this.$t = i;
        this.A03 = obj2;
        this.A01 = obj;
        this.A02 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHq(Object obj, Object obj2, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A03 = obj;
        this.A01 = obj2;
    }
}
