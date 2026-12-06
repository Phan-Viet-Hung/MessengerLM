package X;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import com.meta.metaai.voicecard.nux.impl.fb.fragment.FbMetaAIVoiceNuxFragment;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHT extends Vuz implements fum {
    public final int $t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHT(Object obj, 5Bx r3, int i) {
        super(2, r3);
        this.$t = i;
        this.A01 = obj;
    }

    public static Object A00(Object obj, NHT nht, 4HU r4, int i) {
        C6357NCg c6357NCg = new C6357NCg(obj, i);
        nht.A00 = 1;
        return r4.collect(c6357NCg, nht);
    }

    public final 5Bx create(Object obj, 5Bx r5) {
        int i;
        int i2 = this.$t;
        Object obj2 = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            case 7:
                i = 7;
                break;
            case 8:
                i = 8;
                break;
            case 9:
                i = 9;
                break;
            case 10:
                i = 10;
                break;
            case 11:
                i = 11;
                break;
            case 12:
                i = 12;
                break;
            case 13:
                i = 13;
                break;
            case 14:
                i = 14;
                break;
            case 15:
                i = 15;
                break;
            case 16:
                i = 16;
                break;
            case 17:
                i = 17;
                break;
            default:
                i = 18;
                break;
        }
        return new NHT(obj2, r5, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i;
        int i2 = this.$t;
        5Bx r5 = (5Bx) obj2;
        Object obj3 = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            case 7:
                i = 7;
                break;
            case 8:
                i = 8;
                break;
            case 9:
                i = 9;
                break;
            case 10:
                i = 10;
                break;
            case 11:
                i = 11;
                break;
            case 12:
                i = 12;
                break;
            case 13:
                i = 13;
                break;
            case 14:
                i = 14;
                break;
            case 15:
                i = 15;
                break;
            case 16:
                i = 16;
                break;
            case 17:
                i = 17;
                break;
            default:
                i = 18;
                break;
        }
        return new NHT(obj3, r5, i).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0V2 */
    /* JADX WARN: Code duplicated, block: B:74:0x0257 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0258  */
    public final Object invokeSuspend(Object obj) throws Exception {
        1HI r3;
        Object objRepeatOnLifecycle;
        int i;
        Fragment fragment;
        Lifecycle lifecycleA0L;
        Lifecycle.State state;
        5Bx r1;
        int i2;
        fum nht;
        List list;
        Object objA04 = obj;
        switch (this.$t) {
            case 0:
                r3 = 1HI.A02;
                i = 1;
                if (this.A00 == 0) {
                    04M.A01(objA04);
                    Fragment fragment2 = (Fragment) this.A01;
                    lifecycleA0L = AbstractC1600L6t.A0L(fragment2);
                    state = Lifecycle.State.STARTED;
                    nht = new NHo(fragment2, (5Bx) null, 29);
                    this.A00 = i;
                    objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0L, state, nht, this);
                    if (objRepeatOnLifecycle == r3) {
                        return r3;
                    }
                } else {
                    04M.A01(objA04);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                r3 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(objA04);
                    VoiceCardFragment voiceCardFragment = (VoiceCardFragment) this.A01;
                    Scg scg = VoiceCardFragment.A02(voiceCardFragment).A0Z;
                    NCZ ncz = new NCZ(voiceCardFragment, 25);
                    this.A00 = 1;
                    objRepeatOnLifecycle = scg.collect(ncz, this);
                    if (objRepeatOnLifecycle == r3) {
                        return r3;
                    }
                } else {
                    04M.A01(objA04);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r3 = 1HI.A02;
                i = 1;
                if (this.A00 == 0) {
                    04M.A01(objA04);
                    Fragment fragment3 = (Fragment) this.A01;
                    lifecycleA0L = AbstractC1600L6t.A0L(fragment3);
                    state = Lifecycle.State.STARTED;
                    nht = new NHT(fragment3, null, 1);
                    this.A00 = i;
                    objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0L, state, nht, this);
                    if (objRepeatOnLifecycle == r3) {
                        return r3;
                    }
                } else {
                    04M.A01(objA04);
                }
                return Unit.INSTANCE;
            case 3:
                1HI r4 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA04);
                } else {
                    04M.A01(objA04);
                    FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment = (FbMetaAIVoiceNuxFragment) this.A01;
                    Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                    if (A00(fbMetaAIVoiceNuxFragment, this, ((LDM) fbMetaAIVoiceNuxFragment.A06.getValue()).A09, 42) == r4) {
                        return r4;
                    }
                }
                throw Dhg.A0r();
            case 4:
                r3 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(objA04);
                    Fragment fragment4 = (Fragment) this.A01;
                    Lifecycle.State state2 = Lifecycle.State.STARTED;
                    NHT nht2 = new NHT(fragment4, null, 3);
                    this.A00 = 1;
                    objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment4, state2, nht2, this);
                    if (objRepeatOnLifecycle == r3) {
                        return r3;
                    }
                } else {
                    04M.A01(objA04);
                }
                return Unit.INSTANCE;
            case 5:
                1HI r5 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA04);
                } else {
                    04M.A01(objA04);
                    LDM ldm = (LDM) this.A01;
                    if (ldm.A07.getValue() != MCO.INITIAL) {
                        if (ldm.A07.getValue() == MCO.NUX_PREVIOUSLY_ACCEPTED) {
                            if (ldm.A0B) {
                                LDM.A01(ldm);
                            } else {
                                1G9.A07(new NHo(ldm, (5Bx) null, 31), ViewModelKt.getViewModelScope(ldm));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    N50.A00(ldm.A01, null, null, (N50) ldm.A03, null, null, 1, 38, Integer.MIN_VALUE);
                    if (A00(ldm, this, ldm.A08, 43) == r5) {
                        return r5;
                    }
                }
                throw Dhg.A0r();
            case 6:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA04);
                LDM ldm2 = (LDM) this.A01;
                Application application = ldm2.A00;
                InterfaceC6707NSb interfaceC6707NSb = ldm2.A02;
                5zU viewModelScope = ViewModelKt.getViewModelScope(ldm2);
                csz.A0n(application);
                csz.A0o(interfaceC6707NSb);
                AtomicReference atomicReference = AbstractC4997Mf6.A00;
                if (atomicReference.get() == null) {
                    MMj mMj = (MMj) 1DJ.A06(interfaceC6707NSb, 131300);
                    mMj.A01(application, viewModelScope);
                    atomicReference.set(1wn.A03(new NIL(22, (5Bx) null), mMj.A08, mMj.A09));
                }
                return Unit.INSTANCE;
            case 7:
                1HI r6 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA04);
                } else {
                    04M.A01(objA04);
                    LDM ldm3 = (LDM) this.A01;
                    if (A00(ldm3, this, ldm3.A0A, 44) == r6) {
                        return r6;
                    }
                }
                throw Dhg.A0r();
            case 8:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA04);
                ((WriteSuggestionsRepository) this.A01).A03.A06();
                return Unit.INSTANCE;
            case 9:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA04);
                C5324MmT c5324MmT = ((WriteSuggestionsRepository) this.A01).A03;
                C5324MmT.A04(c5324MmT, "error_message", "empty_response");
                C5324MmT.A05(c5324MmT, "error_message", "empty_response");
                C5324MmT.A00(c5324MmT);
                C5324MmT.A01(c5324MmT);
                return Unit.INSTANCE;
            case 10:
                1HI r7 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA04);
                } else {
                    04M.A01(objA04);
                    C4014M8l c4014M8l = (C4014M8l) this.A01;
                    LDZ ldz = c4014M8l.A02;
                    if (ldz == null) {
                        csz.A0x("nuxViewModel");
                        throw 0S4.createAndThrow();
                    }
                    if (A00(c4014M8l, this, ldz.A0D, 45) == r7) {
                        return r7;
                    }
                }
                throw Dhg.A0r();
            case 11:
                r3 = 1HI.A02;
                i = 1;
                if (this.A00 == 0) {
                    04M.A01(objA04);
                    fragment = (Fragment) this.A01;
                    lifecycleA0L = AbstractC1600L6t.A0L(fragment);
                    state = Lifecycle.State.CREATED;
                    r1 = null;
                    i2 = 10;
                    nht = new NHT(fragment, r1, i2);
                    this.A00 = i;
                    objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0L, state, nht, this);
                    if (objRepeatOnLifecycle == r3) {
                        return r3;
                    }
                } else {
                    04M.A01(objA04);
                }
                return Unit.INSTANCE;
            case 12:
                1HI r8 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA04);
                } else {
                    04M.A01(objA04);
                    C4014M8l c4014M8l2 = (C4014M8l) this.A01;
                    WriteWithAICreationViewModel writeWithAICreationViewModel = c4014M8l2.A05;
                    if (writeWithAICreationViewModel == null) {
                        AbstractC1600L6t.A1B();
                        throw 0S4.createAndThrow();
                    }
                    if (A00(c4014M8l2, this, writeWithAICreationViewModel.A0C, 46) == r8) {
                        return r8;
                    }
                }
                throw Dhg.A0r();
            case 13:
                r3 = 1HI.A02;
                i = 1;
                if (this.A00 == 0) {
                    04M.A01(objA04);
                    fragment = (Fragment) this.A01;
                    lifecycleA0L = AbstractC1600L6t.A0L(fragment);
                    state = Lifecycle.State.CREATED;
                    r1 = null;
                    i2 = 12;
                    nht = new NHT(fragment, r1, i2);
                    this.A00 = i;
                    objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0L, state, nht, this);
                    if (objRepeatOnLifecycle == r3) {
                        return r3;
                    }
                } else {
                    04M.A01(objA04);
                }
                return Unit.INSTANCE;
            case 14:
                1HI r9 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA04);
                } else {
                    04M.A01(objA04);
                    C4014M8l c4014M8l3 = (C4014M8l) this.A01;
                    WriteWithAICreationViewModel writeWithAICreationViewModel2 = c4014M8l3.A05;
                    if (writeWithAICreationViewModel2 == null) {
                        AbstractC1600L6t.A1B();
                        throw 0S4.createAndThrow();
                    }
                    if (A00(c4014M8l3, this, writeWithAICreationViewModel2.A0B, 47) == r9) {
                        return r9;
                    }
                }
                throw Dhg.A0r();
            case 15:
                r3 = 1HI.A02;
                i = 1;
                if (this.A00 == 0) {
                    04M.A01(objA04);
                    fragment = (Fragment) this.A01;
                    lifecycleA0L = AbstractC1600L6t.A0L(fragment);
                    state = Lifecycle.State.CREATED;
                    r1 = null;
                    i2 = 14;
                    nht = new NHT(fragment, r1, i2);
                    this.A00 = i;
                    objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0L, state, nht, this);
                    if (objRepeatOnLifecycle == r3) {
                        return r3;
                    }
                } else {
                    04M.A01(objA04);
                }
                return Unit.INSTANCE;
            case 16:
                1HI r10 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA04);
                } else {
                    04M.A01(objA04);
                    C4014M8l c4014M8l4 = (C4014M8l) this.A01;
                    if (A00(c4014M8l4, this, c4014M8l4.A0Q().A08, 48) == r10) {
                        return r10;
                    }
                }
                throw Dhg.A0r();
            case 17:
                r3 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(objA04);
                    Fragment fragment5 = (Fragment) this.A01;
                    Lifecycle lifecycleA0L2 = AbstractC1600L6t.A0L(fragment5);
                    Lifecycle.State state3 = Lifecycle.State.CREATED;
                    NHT nht3 = new NHT(fragment5, null, 16);
                    this.A00 = 1;
                    objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0L2, state3, nht3, this);
                    if (objRepeatOnLifecycle == r3) {
                        return r3;
                    }
                } else {
                    04M.A01(objA04);
                }
                return Unit.INSTANCE;
            default:
                1HI r11 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(objA04);
                    WriteWithAICreationViewModel writeWithAICreationViewModel3 = (WriteWithAICreationViewModel) this.A01;
                    List list2 = writeWithAICreationViewModel3.A06.A0C;
                    ArrayList arrayListA0z = 001.A0z();
                    for (Object obj2 : list2) {
                        ANS.A1I(((C6230N7i) obj2).A03, writeWithAICreationViewModel3.A06.A02.A02, obj2, arrayListA0z);
                    }
                    boolean zIsEmpty = arrayListA0z.isEmpty();
                    list = arrayListA0z;
                    if (zIsEmpty) {
                        WriteSuggestionsRepository writeSuggestionsRepository = writeWithAICreationViewModel3.A04;
                        C4846Mcd c4846Mcd = writeWithAICreationViewModel3.A06;
                        this.A00 = 1;
                        objA04 = writeSuggestionsRepository.A04(c4846Mcd, this);
                        if (objA04 == r11) {
                            return r11;
                        }
                    }
                    WriteWithAICreationViewModel writeWithAICreationViewModel4 = (WriteWithAICreationViewModel) this.A01;
                    Yoq yoq = writeWithAICreationViewModel4.A0A;
                    C5163Mi2 c5163Mi2A0s = AbstractC1600L6t.A0s(yoq);
                    C5133MhX c5133MhX = AbstractC1600L6t.A0s(writeWithAICreationViewModel4.A0A).A02;
                    boolean z = c5133MhX.A03;
                    boolean z2 = c5133MhX.A01;
                    csz.A0g(list);
                    C5133MhX c5133MhX2 = new C5133MhX(list, z, false, z2);
                    InterfaceC6719NSn interfaceC6719NSn = c5163Mi2A0s.A04;
                    String str = c5163Mi2A0s.A06;
                    String str2 = c5163Mi2A0s.A07;
                    String str3 = c5163Mi2A0s.A05;
                    AbstractC4348MLt abstractC4348MLt = c5163Mi2A0s.A01;
                    yoq.Fpa(C5163Mi2.A00(c5163Mi2A0s.A00, abstractC4348MLt, c5133MhX2, c5163Mi2A0s.A03, interfaceC6719NSn, str, str2, str3, c5163Mi2A0s.A08, c5163Mi2A0s.A09));
                    return Unit.INSTANCE;
                }
                04M.A01(objA04);
                list = ((C4739Mar) objA04).A00;
                WriteWithAICreationViewModel writeWithAICreationViewModel5 = (WriteWithAICreationViewModel) this.A01;
                Yoq yoq2 = writeWithAICreationViewModel5.A0A;
                C5163Mi2 c5163Mi2A0s2 = AbstractC1600L6t.A0s(yoq2);
                C5133MhX c5133MhX3 = AbstractC1600L6t.A0s(writeWithAICreationViewModel5.A0A).A02;
                boolean z3 = c5133MhX3.A03;
                boolean z4 = c5133MhX3.A01;
                csz.A0g(list);
                C5133MhX c5133MhX4 = new C5133MhX(list, z3, false, z4);
                InterfaceC6719NSn interfaceC6719NSn2 = c5163Mi2A0s2.A04;
                String str4 = c5163Mi2A0s2.A06;
                String str5 = c5163Mi2A0s2.A07;
                String str6 = c5163Mi2A0s2.A05;
                AbstractC4348MLt abstractC4348MLt2 = c5163Mi2A0s2.A01;
                yoq2.Fpa(C5163Mi2.A00(c5163Mi2A0s2.A00, abstractC4348MLt2, c5133MhX4, c5163Mi2A0s2.A03, interfaceC6719NSn2, str4, str5, str6, c5163Mi2A0s2.A08, c5163Mi2A0s2.A09));
                return Unit.INSTANCE;
        }
    }
}
