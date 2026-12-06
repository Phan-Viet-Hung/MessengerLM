package com.meta.metaai.promptsheet.creation.impl.viewmodel;

import X.001;
import X.04M;
import X.0Up;
import X.0V3;
import X.18k;
import X.1HI;
import X.1fT;
import X.1wI;
import X.1wL;
import X.1wY;
import X.4NS;
import X.5Bx;
import X.5zU;
import X.6Ca;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC5005MfE;
import X.C4373MNa;
import X.C4374MNb;
import X.C4756Mb8;
import X.C5142Mhh;
import X.C5143Mhi;
import X.C5279Ml6;
import X.C5328MmY;
import X.C6357NCg;
import X.EnumC4082MBc;
import X.Fuk;
import X.InterfaceC6707NSb;
import X.M79;
import X.M9B;
import X.MC7;
import X.MHZ;
import X.MJ3;
import X.MUK;
import X.NGZ;
import X.NHo;
import X.NIL;
import X.RfU;
import X.Scg;
import X.Yoq;
import X.csz;
import X.fvE;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.promptsheet.creation.impl.data.ThreadPromptSheetAIRepository;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DeterministicThreadAIViewModel extends ViewModel {
    public int A00;
    public Context A01;
    public InterfaceC6707NSb A02;
    public C5328MmY A03;
    public C5279Ml6 A04;
    public ThreadPromptSheetAIRepository A05;
    public M9B A06;
    public String A07;
    public List A08;
    public Yoq A09;
    public Fuk A0A;
    public Fuk A0B;
    public Fuk A0C;
    public Fuk A0D;
    public Fuk A0E;
    public Fuk A0F;
    public Fuk A0G;
    public Fuk A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x000e A[SYNTHETIC] */
    public static final C4374MNb A00(DeterministicThreadAIViewModel deterministicThreadAIViewModel, C5142Mhh c5142Mhh) throws 0Up {
        List list;
        C5143Mhi c5143MhiA02 = A02(c5142Mhh);
        List list2 = deterministicThreadAIViewModel.A08;
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list2) {
            boolean z = c5142Mhh.A05;
            switch (((MC7) obj).ordinal()) {
                case 0:
                    arrayListA0z.add(obj);
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    if (c5143MhiA02 == null || c5143MhiA02.A00 == null) {
                        if (!z) {
                        }
                        break;
                    }
                    arrayListA0z.add(obj);
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    if (c5143MhiA02 != null) {
                        list = c5143MhiA02.A04;
                        if (list != null || list.isEmpty()) {
                            if (!z) {
                            }
                        }
                        arrayListA0z.add(obj);
                    } else if (!z) {
                        arrayListA0z.add(obj);
                    }
                    break;
                case 3:
                    if (c5143MhiA02 != null) {
                        list = c5143MhiA02.A03;
                        if (list != null) {
                            if (!z) {
                                arrayListA0z.add(obj);
                            }
                        } else if (!z) {
                            arrayListA0z.add(obj);
                        }
                    } else if (!z) {
                        arrayListA0z.add(obj);
                    }
                    break;
                case 4:
                    break;
                case 5:
                    if (c5143MhiA02 != null) {
                        list = c5143MhiA02.A05;
                        if (list != null) {
                            if (!z) {
                                arrayListA0z.add(obj);
                            }
                        } else if (!z) {
                            arrayListA0z.add(obj);
                        }
                    } else if (!z) {
                        arrayListA0z.add(obj);
                    }
                    break;
                default:
                    throw 18k.A1A();
            }
        }
        boolean z2 = c5142Mhh.A05 && (c5143MhiA02 == null || (c5143MhiA02.A00 == null && c5143MhiA02.A04 == null && c5143MhiA02.A05 == null && c5143MhiA02.A03 == null));
        C4374MNb c4374MNb = new C4374MNb();
        c4374MNb.A00 = arrayListA0z;
        c4374MNb.A01 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4374MNb;
    }

    public static C5142Mhh A01(0V3 r0) {
        return (C5142Mhh) ((DeterministicThreadAIViewModel) r0.getValue()).A0G.getValue();
    }

    public static final C5143Mhi A02(C5142Mhh c5142Mhh) {
        M79 m79;
        MJ3 mj3 = c5142Mhh.A00;
        if (!(mj3 instanceof M79) || (m79 = (M79) mj3) == null) {
            return null;
        }
        return m79.A00;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00f2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.Scg] */
    public static final Object A03(DeterministicThreadAIViewModel deterministicThreadAIViewModel, 5Bx r12) {
        NGZ ngz;
        Object objA01;
        ?? r2;
        6Ca r3;
        C6357NCg c6357NCg;
        if (r12 instanceof NGZ) {
            ngz = (NGZ) r12;
            if (ngz.$t == 16) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(deterministicThreadAIViewModel, r12, 16);
                }
            } else {
                ngz = new NGZ(deterministicThreadAIViewModel, r12, 16);
            }
        } else {
            ngz = new NGZ(deterministicThreadAIViewModel, r12, 16);
        }
        Object objA04 = ngz.A03;
        1HI r6 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                objA01 = ngz.A01;
                04M.A01(objA04);
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                04M.A01(objA04);
            }
            return Unit.INSTANCE;
        }
        04M.A01(objA04);
        objA01 = null;
        C4756Mb8.A00(MHZ.REQUEST_EXECUTION, deterministicThreadAIViewModel.A03.A00, null, 4NS.A0N());
        C5279Ml6.A00(deterministicThreadAIViewModel.A04, "request_start");
        deterministicThreadAIViewModel.A0T = false;
        deterministicThreadAIViewModel.A0U = false;
        deterministicThreadAIViewModel.A0J = false;
        deterministicThreadAIViewModel.A0V = false;
        deterministicThreadAIViewModel.A00 = 0;
        deterministicThreadAIViewModel.A0Q = false;
        deterministicThreadAIViewModel.A0M = false;
        deterministicThreadAIViewModel.A0K = false;
        deterministicThreadAIViewModel.A0O = false;
        deterministicThreadAIViewModel.A0R = false;
        deterministicThreadAIViewModel.A0N = false;
        deterministicThreadAIViewModel.A0L = false;
        deterministicThreadAIViewModel.A0P = false;
        M9B m9b = deterministicThreadAIViewModel.A06;
        String str = m9b.A04;
        5zU r0 = AbstractC5005MfE.A01;
        csz.A0q(str, 0);
        C4373MNa c4373MNa = (C4373MNa) AbstractC5005MfE.A00.remove(str);
        if (c4373MNa == null) {
            ThreadPromptSheetAIRepository threadPromptSheetAIRepository = deterministicThreadAIViewModel.A05;
            ngz.A01 = null;
            ngz.A00 = 1;
            objA04 = threadPromptSheetAIRepository.A04(m9b, EnumC4082MBc.CHAT_SECTIONED_PROMPTS, ngz);
            if (objA04 == r6) {
                return r6;
            }
        } else {
            objA01 = RfU.A01(new NIL(18, (5Bx) null), c4373MNa.A01);
            r2 = objA01;
        }
        C5279Ml6 c5279Ml6 = deterministicThreadAIViewModel.A04;
        boolean zA1Y = 18k.A1Y(AbstractC1600L6t.A0V(deterministicThreadAIViewModel.A02), 72340898673728880L);
        boolean z = objA01 != null;
        C5279Ml6.A01(c5279Ml6, "prefetch_enabled", String.valueOf(zA1Y));
        C5279Ml6.A01(c5279Ml6, "prefetch_hit", String.valueOf(z));
        r3 = new 6Ca(new NIL(deterministicThreadAIViewModel, null, 19), MUK.A00(AbstractC1601L6u.A0g(new NHo(deterministicThreadAIViewModel, (5Bx) null, 13), r2), 500L), 0);
        c6357NCg = new C6357NCg(deterministicThreadAIViewModel, 22);
        ngz.A01 = null;
        ngz.A02 = null;
        ngz.A00 = 2;
        if (r3.collect(c6357NCg, ngz) == r6) {
            return r6;
        }
        return Unit.INSTANCE;
        r2 = (Scg) objA04;
        C5279Ml6 c5279Ml7 = deterministicThreadAIViewModel.A04;
        boolean zA1Y2 = 18k.A1Y(AbstractC1600L6t.A0V(deterministicThreadAIViewModel.A02), 72340898673728880L);
        if (objA01 != null) {
        }
        C5279Ml6.A01(c5279Ml7, "prefetch_enabled", String.valueOf(zA1Y2));
        C5279Ml6.A01(c5279Ml7, "prefetch_hit", String.valueOf(z));
        r3 = new 6Ca(new NIL(deterministicThreadAIViewModel, null, 19), MUK.A00(AbstractC1601L6u.A0g(new NHo(deterministicThreadAIViewModel, (5Bx) null, 13), r2), 500L), 0);
        c6357NCg = new C6357NCg(deterministicThreadAIViewModel, 22);
        ngz.A01 = null;
        ngz.A02 = null;
        ngz.A00 = 2;
        if (r3.collect(c6357NCg, ngz) == r6) {
            return r6;
        }
        return Unit.INSTANCE;
    }

    public static final 1fT A04(DeterministicThreadAIViewModel deterministicThreadAIViewModel, Object obj, Function1 function1) {
        return 1wL.A02(obj, ViewModelKt.getViewModelScope(deterministicThreadAIViewModel), 1wY.A02(new fvE(function1, deterministicThreadAIViewModel.A0G, 75)), 1wI.A00);
    }

    public final void A05() {
        if (!this.A0T) {
            C5279Ml6.A00(this.A04, "first_token_rendered");
            this.A0T = true;
        }
        String str = ((C5142Mhh) this.A09.getValue()).A02;
        if (str == null || this.A0U) {
            return;
        }
        this.A03.A00.A01(str);
        this.A0U = true;
    }

    public final void A06() {
        String str = ((C5142Mhh) this.A09.getValue()).A02;
        if (str == null || this.A0V) {
            return;
        }
        C4756Mb8 c4756Mb8 = this.A03.A00;
        c4756Mb8.A02(str);
        c4756Mb8.A03(str);
        C5279Ml6 c5279Ml6 = this.A04;
        C5279Ml6.A00(c5279Ml6, "last_token_rendered");
        C5279Ml6.A02(c5279Ml6, (short) 2);
        this.A0V = true;
    }
}
