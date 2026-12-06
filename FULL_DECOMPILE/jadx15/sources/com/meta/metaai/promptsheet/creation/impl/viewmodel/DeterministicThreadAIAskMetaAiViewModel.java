package com.meta.metaai.promptsheet.creation.impl.viewmodel;

import X.001;
import X.04M;
import X.18k;
import X.1HI;
import X.1bk;
import X.1cu;
import X.1dx;
import X.3D3;
import X.5Bx;
import X.7Br;
import X.7Bs;
import X.ANR;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1604L6x;
import X.C4650MXy;
import X.C4811Mc3;
import X.C5278Ml5;
import X.C5328MmY;
import X.C6358NCh;
import X.C6436NGe;
import X.EnumC4082MBc;
import X.FbQ;
import X.Fuk;
import X.InterfaceC6707NSb;
import X.JvK;
import X.KHh;
import X.M9D;
import X.MU1;
import X.MUK;
import X.NHo;
import X.NII;
import X.Scg;
import X.Yoq;
import X.csz;
import X.fvE;
import X.hrL;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.meta.metaai.promptsheet.creation.impl.data.ThreadPromptSheetAIRepository;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DeterministicThreadAIAskMetaAiViewModel extends ViewModel {
    public Context A00;
    public InterfaceC6707NSb A01;
    public C5278Ml5 A02;
    public C5328MmY A03;
    public ThreadPromptSheetAIRepository A04;
    public M9D A05;
    public Yoq A06;
    public Fuk A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:36:0x0195  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    public static final Object A00(DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel, 5Bx r24) throws Exception {
        boolean z;
        C6436NGe c6436NGeA00;
        Object objA1D;
        String str;
        if (r24 instanceof C6436NGe) {
            z = ((C6436NGe) r24).$t == 16;
        }
        if (z) {
            c6436NGeA00 = (C6436NGe) r24;
            int i = c6436NGeA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6436NGeA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6436NGeA00 = C6436NGe.A00(deterministicThreadAIAskMetaAiViewModel, r24, 16);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(deterministicThreadAIAskMetaAiViewModel, r24, 16);
        }
        Object hrl = c6436NGeA00.A02;
        1HI r13 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                objA1D = c6436NGeA00.A01;
                04M.A01(hrl);
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                04M.A01(hrl);
            }
            return Unit.INSTANCE;
        }
        04M.A01(hrl);
        C5278Ml5.A00(deterministicThreadAIAskMetaAiViewModel.A02, "request_start");
        deterministicThreadAIAskMetaAiViewModel.A08 = false;
        deterministicThreadAIAskMetaAiViewModel.A09 = false;
        deterministicThreadAIAskMetaAiViewModel.A0A = false;
        objA1D = 7Br.A1D();
        ThreadPromptSheetAIRepository threadPromptSheetAIRepository = deterministicThreadAIAskMetaAiViewModel.A04;
        M9D m9d = deterministicThreadAIAskMetaAiViewModel.A05;
        c6436NGeA00.A01 = objA1D;
        c6436NGeA00.A00 = 1;
        C4650MXy c4650MXy = threadPromptSheetAIRepository.A01;
        String str2 = m9d.A07;
        String str3 = m9d.A08;
        Integer num = m9d.A02;
        EnumC4082MBc enumC4082MBc = EnumC4082MBc.META_AI;
        String str4 = m9d.A06;
        List list = m9d.A09;
        csz.A0q(str2, 0);
        AbstractC1602L6v.A19(1, 2, str3, num, str4);
        try {
            Object objA0n = 7Bs.A0n("create", JvK.class);
            csz.A0t(objA0n, "null cannot be cast to non-null type com.meta.metaai.promptsheet.graphql.model.GenAIAskMetaAiStreamMutation.BuilderForParams");
            KHh kHh = (KHh) objA0n;
            1bk r8 = AbstractC1600L6t.A0N(230);
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                str = "IG_DIRECT";
            } else {
                if (iIntValue != 1) {
                    throw 18k.A1A();
                }
                str = "MESSENGER";
            }
            r8.A0F("surface_type", str);
            r8.A0F("task_name", C4650MXy.A00(enumC4082MBc));
            1bk r7 = AbstractC1600L6t.A0N(238);
            1bk r3 = AbstractC1600L6t.A0N(240);
            r3.A0F("thread_id", str2);
            r3.A0F("thread_type", str3);
            r3.A0F("param", "messages");
            1bk r0 = new 1bk((Integer) null, (Integer) null, (DefaultConstructorMarker) null, 3, 232);
            r0.A0E("max_messages", 10);
            r3.A0H(r0, "limit_clause");
            if (list != null && ANR.A1Y(list)) {
                r3.A0G("message_list", C4811Mc3.A00(list));
            }
            r7.A0H(r3, "messenger_thread");
            1bk r4 = AbstractC1600L6t.A0N(239);
            r4.A0F("param", "user_prompt");
            csz.A0q(str4, 0);
            r4.A0F("value", str4);
            r7.A0H(r4, "input_field");
            r8.A0H(r7, "task_context");
            kHh.A01.A01(r8, "params");
            1dx r5 = KHh.A00(kHh);
            r5.A06(0L);
            ((3D3) r5).A03 = 0L;
            ((3D3) r5).A07 = 1cu.A03;
            hrl = new hrL(new hrL(MUK.A00(MU1.A00(c4650MXy.A00, r5), 50L), 14), 10);
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw 001.A0Y(e);
            }
            throw e;
        }
        fvE fveA0h = AbstractC1601L6u.A0h(new FbQ(8, (5Bx) null), AbstractC1604L6x.A0P(new NII(deterministicThreadAIAskMetaAiViewModel, objA1D, null, 10), MUK.A00(AbstractC1601L6u.A0g(new NHo(deterministicThreadAIAskMetaAiViewModel, (5Bx) null, 11), (Scg) hrl), 200L)));
        C6358NCh c6358NCh = new C6358NCh(objA1D, deterministicThreadAIAskMetaAiViewModel, 25);
        c6436NGeA00.A01 = null;
        c6436NGeA00.A00 = 2;
        if (fveA0h.collect(c6358NCh, c6436NGeA00) == r13) {
            return r13;
        }
        return Unit.INSTANCE;
    }
}
