package com.meta.metaai.promptsheet.creation.impl.data;

import X.001;
import X.04M;
import X.0Rv;
import X.18j;
import X.18k;
import X.18m;
import X.1HI;
import X.1bk;
import X.1cu;
import X.1wG;
import X.5Bx;
import X.5Mf;
import X.5tF;
import X.7HS;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.C4650MXy;
import X.C4811Mc3;
import X.C6352NCb;
import X.EnumC4082MBc;
import X.InterfaceC6707NSb;
import X.Jvw;
import X.KHA;
import X.M9B;
import X.MGY;
import X.MU1;
import X.MUK;
import X.NGZ;
import X.NI9;
import X.NT6;
import X.Scg;
import X.csz;
import X.fvE;
import X.fvd;
import X.gbB;
import X.hrL;
import app.hushmessenger.extension.TonePalette;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ThreadPromptSheetAIRepository {
    public final InterfaceC6707NSb A00;
    public final C4650MXy A01;

    public /* synthetic */ ThreadPromptSheetAIRepository(InterfaceC6707NSb interfaceC6707NSb) {
        5tF r0 = AbstractC1601L6u.A0N(interfaceC6707NSb);
        C4650MXy c4650MXy = new C4650MXy();
        c4650MXy.A01 = interfaceC6707NSb;
        c4650MXy.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = interfaceC6707NSb;
        this.A01 = c4650MXy;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C6352NCb A00(ThreadPromptSheetAIRepository threadPromptSheetAIRepository, M9B m9b, EnumC4082MBc enumC4082MBc, List list) throws Exception {
        String str;
        C4650MXy c4650MXy = threadPromptSheetAIRepository.A01;
        String str2 = m9b.A05;
        String str3 = m9b.A06;
        Integer num = m9b.A02;
        String str4 = m9b.A04;
        18m.A1A(str2, str3, num);
        csz.A0q(enumC4082MBc, 3);
        csz.A0i(str4);
        1bk r5 = AbstractC1600L6t.A0N(240);
        csz.A0q(str2, 0);
        r5.A0F("thread_id", str2);
        csz.A0q(str3, 0);
        r5.A0F("thread_type", str3);
        r5.A0F("param", "messages");
        1bk r9 = new 1bk((Integer) null, (Integer) null, (DefaultConstructorMarker) null, 3, 232);
        r9.A0E("max_messages", Integer.valueOf(18k.A09(AbstractC1600L6t.A0V(c4650MXy.A01), 72622373647615220L)));
        r5.A0H(r9, "limit_clause");
        if (list != null && !list.isEmpty()) {
            r5.A0G("message_list", C4811Mc3.A00(list));
        }
        1bk r8 = AbstractC1600L6t.A0N(238);
        r8.A0H(r5, "messenger_thread");
        try {
            Object objA13 = AbstractC1602L6v.A13(Jvw.class);
            csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.promptsheet.graphql.model.ThreadPromptSheetMessagingChatTasksQuery.BuilderForParams");
            KHA kha = (KHA) objA13;
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                str = "IG_DIRECT";
            } else {
                if (iIntValue != 1) {
                    throw 18k.A1A();
                }
                str = "MESSENGER";
            }
            1bk r7 = new 1bk(r8, str, (String) null, (String) null, (DefaultConstructorMarker) null, 12, 233);
            r7.A0F(18j.A00(3220), C4650MXy.A00(enumC4082MBc));
            r7.A0F("prompt_session_id", str4);
            kha.A01.A01(r7, "params");
            5Mf r3 = kha.ASe();
            r3.setMaxToleratedCacheAgeMs(0L);
            r3.setFreshCacheAgeMs(0L);
            r3.setOverrideRequestURL(1cu.A03);
            return new C6352NCb(threadPromptSheetAIRepository, new hrL(MUK.A00(MU1.A00(c4650MXy.A00, r3), 50L), 15), 6);
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw 001.A0Y(e);
            }
            throw e;
        }
    }

    public static final 7HS A01(Integer num) {
        switch (num.intValue()) {
            case 11:
                return 7HS.A2D;
            case 12:
            case 17:
            default:
                return 7HS.A0g;
            case 13:
                return 7HS.A2L;
            case 14:
                return 7HS.A0H;
            case 15:
                return 7HS.A1Z;
            case 16:
                return 7HS.A2A;
            case 18:
                return 7HS.A0C;
        }
    }

    public static final MGY A02(Integer num) {
        switch (num.intValue()) {
            case 8:
                return MGY.A1E;
            case 9:
            case 10:
            case 12:
            case 17:
            default:
                return MGY.A2b;
            case 11:
                return MGY.A1B;
            case 13:
                return MGY.A18;
            case 14:
                return MGY.A1G;
            case 15:
                return MGY.A1H;
            case 16:
                return MGY.A1I;
            case 18:
                return MGY.A1D;
        }
    }

    public static final Integer A03(gbB gbb) {
        switch (gbb.ordinal()) {
            case TonePalette.NEUTRAL /* 1 */:
                return 0Rv.A15;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return 0Rv.A03;
            case 3:
                return 0Rv.A04;
            case 4:
                return 0Rv.A05;
            case 5:
                return 0Rv.A06;
            case 6:
                return 0Rv.A07;
            case 7:
                return 0Rv.A1P;
            case 8:
                return 0Rv.A1G;
            case 9:
                return 0Rv.A0N;
            case 10:
                return 0Rv.A0C;
            case 11:
                return 0Rv.A08;
            case 12:
            default:
                return 0Rv.A00;
            case 13:
                return 0Rv.A0A;
            case 14:
                return 0Rv.A09;
            case 15:
                return 0Rv.A02;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    public final Object A04(M9B m9b, EnumC4082MBc enumC4082MBc, 5Bx r14) {
        NGZ ngz;
        Object obj = enumC4082MBc;
        Object obj2 = m9b;
        if (r14 instanceof NGZ) {
            ngz = (NGZ) r14;
            if (ngz.$t == 15) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(this, r14, 15);
                }
            } else {
                ngz = new NGZ(this, r14, 15);
            }
        } else {
            ngz = new NGZ(this, r14, 15);
        }
        Object objBMw = ngz.A03;
        1HI r3 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(objBMw);
            if (!m9b.A08) {
                ngz.A01 = null;
                ngz.A02 = null;
                ngz.A00 = 2;
                return A00(this, m9b, enumC4082MBc, null);
            }
            NT6 nt6 = m9b.A01;
            ngz.A01 = m9b;
            ngz.A02 = enumC4082MBc;
            ngz.A00 = 1;
            objBMw = nt6.BMw();
            if (objBMw == r3) {
                return r3;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                04M.A01(objBMw);
                return objBMw;
            }
            obj = ngz.A02;
            obj2 = ngz.A01;
            04M.A01(objBMw);
        }
        NI9 ni9 = new NI9(obj, obj2, this, (5Bx) null, 29);
        int i3 = 1wG.A00;
        return new fvd(new fvE(ni9, (Scg) objBMw, 79), 2);
    }
}
