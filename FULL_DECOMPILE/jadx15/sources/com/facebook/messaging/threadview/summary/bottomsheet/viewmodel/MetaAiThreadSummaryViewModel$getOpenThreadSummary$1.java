package com.facebook.messaging.threadview.summary.bottomsheet.viewmodel;

import X.04M;
import X.072;
import X.18k;
import X.18m;
import X.1HI;
import X.1bk;
import X.1cj;
import X.1wG;
import X.1wR;
import X.1wa;
import X.5Bx;
import X.5ra;
import X.6Ca;
import X.7Br;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1604L6x;
import X.C2512LdN;
import X.C5235MkF;
import X.C5325MmU;
import X.HqE;
import X.LDP;
import X.MU1;
import X.NHZ;
import X.NHb;
import X.NIB;
import X.NIK;
import X.NIL;
import X.NK4;
import X.Scg;
import X.Vuz;
import X.Yoq;
import X.c7o;
import X.csz;
import X.fum;
import X.fvC;
import X.fvE;
import X.gIk;
import app.hushmessenger.extension.TonePalette;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.google.common.collect.ImmutableList;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.threadview.summary.bottomsheet.viewmodel.MetaAiThreadSummaryViewModel$getOpenThreadSummary$1", f = "MetaAiThreadSummaryViewModel.kt", l = {261}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MetaAiThreadSummaryViewModel$getOpenThreadSummary$1 extends Vuz implements fum {
    public final /* synthetic */ long $responseId;
    public final /* synthetic */ double $startTimestampMs;
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ LDP this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAiThreadSummaryViewModel$getOpenThreadSummary$1(LDP ldp, 5Bx r3, double d, long j) {
        super(2, r3);
        this.this$0 = ldp;
        this.$responseId = j;
        this.$startTimestampMs = d;
    }

    public final 5Bx create(Object obj, 5Bx r9) {
        return new MetaAiThreadSummaryViewModel$getOpenThreadSummary$1(this.this$0, r9, this.$startTimestampMs, this.$responseId);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object value;
        C2512LdN c2512LdN;
        Number numberA0m;
        Scg scgA08;
        fvE fveA0P;
        1HI r6 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            Yoq yoq = this.this$0.A0K;
            do {
                value = yoq.getValue();
                c2512LdN = (C2512LdN) value;
            } while (!yoq.AYl(value, new C2512LdN(c2512LdN.A03, c2512LdN.A02, c2512LdN.A01, c2512LdN.A04, c2512LdN.A00, true, c2512LdN.A06)));
            boolean zA1Y = 18k.A1Y(AbstractC1600L6t.A0U(this.this$0.A05), 72339459861580123L);
            if (zA1Y) {
                numberA0m = null;
            } else {
                long j = this.$responseId;
                if (j > 0) {
                    numberA0m = 7Br.A0w(j);
                } else {
                    numberA0m = 18k.A0m(Double.valueOf(this.$startTimestampMs), LDP.A0S);
                }
            }
            LDP ldp = this.this$0;
            if (numberA0m != null) {
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository = (MetaAiThreadSummaryRepository) ldp.A0E.getValue();
                double d = this.$startTimestampMs;
                long jLongValue = numberA0m.longValue();
                C5235MkF.A01(metaAiThreadSummaryRepository.A08, "is_cached", "true");
                C5325MmU c5325MmU = (C5325MmU) metaAiThreadSummaryRepository.A0C.getValue();
                ThreadKey threadKey = metaAiThreadSummaryRepository.A06;
                csz.A0q(threadKey, 0);
                1bk r11 = C5325MmU.A00(c5325MmU.A00);
                r11.A0F("response_id", String.valueOf(jLongValue));
                072 r1 = 7Br.A0K(GraphQlCallInput.A02, C5325MmU.A05(threadKey), "thread_type");
                072.A00(r1, (Object) null, "ig_thread_id");
                072.A00(r1, (Object) null, "thread_id");
                072.A00(r1, threadKey.A1L() ? "1" : 18m.A0j(threadKey), "thread_id");
                AbstractC1601L6u.A1P(r1, r11, "from_clause");
                r11.A0G("where_clause", ImmutableList.of(C5325MmU.A02(Double.valueOf(d))));
                fveA0P = new fvE(new fvE(MU1.A00(HqE.A0J(c5325MmU.A01, 1), 7Br.A0O(AbstractC1602L6v.A0V(r11), new 1cj(gIk.class, "GenAIThreadSummaryQuery", (String) null, "fbandroid", NK4.A00, 184218364, 0, 888026918L, 888026918L, false))), c5325MmU, 62), metaAiThreadSummaryRepository, 50);
            } else if (ldp.A0P) {
                fveA0P = ldp.A09.A03(this.$startTimestampMs);
            } else {
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository2 = (MetaAiThreadSummaryRepository) ldp.A0E.getValue();
                double d2 = this.$startTimestampMs;
                if (18k.A1Y(AbstractC1600L6t.A0U(metaAiThreadSummaryRepository2.A04), 72339459860728145L)) {
                    scgA08 = 1wG.A00(NIB.A02(metaAiThreadSummaryRepository2, null, 48), new 1wR(new NHb(metaAiThreadSummaryRepository2, (5Bx) null, d2, 0)), 1wG.A00);
                } else {
                    5ra r3 = (5ra) metaAiThreadSummaryRepository2.A04.DRE();
                    ThreadKey threadKey2 = metaAiThreadSummaryRepository2.A06;
                    boolean zA02 = r3.A02(threadKey2);
                    C5325MmU c5325MmU2 = (C5325MmU) metaAiThreadSummaryRepository2.A0C.getValue();
                    scgA08 = zA02 ? c5325MmU2.A08(threadKey2, d2) : c5325MmU2.A07(threadKey2, d2);
                }
                C5235MkF.A00(metaAiThreadSummaryRepository2.A08, "summary_request_start");
                fveA0P = AbstractC1604L6x.A0P(new NIL(metaAiThreadSummaryRepository2, null, 4), new fvC(new 6Ca(NIB.A02(metaAiThreadSummaryRepository2, null, 47), AbstractC1604L6x.A0Q(scgA08, metaAiThreadSummaryRepository2, 46), 4), 69));
            }
            c7o c7oVarA0Q = AbstractC1604L6x.A0Q(new NIK(this.this$0, null, 9), AbstractC1604L6x.A0P(new NIL(this.this$0, null, 3), fveA0P), 77);
            NHZ nhz = new NHZ(this.this$0, (5Bx) null, this.$startTimestampMs);
            this.L$0 = null;
            this.L$1 = null;
            this.Z$0 = zA1Y;
            this.label = 1;
            if (1wa.A00(this, nhz, c7oVarA0Q) == r6) {
                return r6;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }
}
