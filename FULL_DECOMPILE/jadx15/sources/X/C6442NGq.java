package X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NGq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6442NGq extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public final double A02;
    public final Object A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6442NGq(LDP ldp, 5Bx r3, double d, int i, boolean z) {
        super(2, r3);
        this.$t = i;
        if (i != 0) {
            this.A03 = ldp;
            this.A04 = z;
            this.A02 = d;
        } else {
            this.A04 = z;
            this.A02 = d;
            this.A03 = ldp;
        }
    }

    public final 5Bx create(Object obj, 5Bx r9) {
        if (this.$t != 0) {
            return new C6442NGq((LDP) this.A03, r9, this.A02, 1, this.A04);
        }
        boolean z = this.A04;
        C6442NGq c6442NGq = new C6442NGq((LDP) this.A03, r9, this.A02, 0, z);
        c6442NGq.A01 = obj;
        return c6442NGq;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Exception {
        Object value;
        C2512LdN c2512LdN;
        Object value2;
        boolean z;
        int i;
        String str;
        5Bx r13;
        6Ca r10;
        String str2;
        if (this.$t != 0) {
            1HI r8 = 1HI.A02;
            try {
                if (this.A00 != 0) {
                    04M.A01(obj);
                } else {
                    04M.A01(obj);
                    LDP ldp = (LDP) this.A03;
                    if (18k.A1Y(AbstractC1600L6t.A0U(ldp.A05), 72339459861449049L)) {
                        MetaAiThreadSummaryRepository metaAiThreadSummaryRepository = (MetaAiThreadSummaryRepository) ldp.A0E.getValue();
                        z = this.A04;
                        C5235MkF.A01(metaAiThreadSummaryRepository.A08, "reply_suggestions_streaming_enabled", String.valueOf(true));
                        MKN mkn = (MKN) metaAiThreadSummaryRepository.A0D.getValue();
                        String str3 = metaAiThreadSummaryRepository.A09;
                        i = 0;
                        csz.A0q(str3, 0);
                        ThreadKey threadKey = mkn.A01;
                        csz.A0q(threadKey, 0);
                        if (threadKey.A1b()) {
                            str2 = "GROUP";
                        } else {
                            str2 = threadKey.A1J() ? "COMMUNITY_GROUP" : "ONE_TO_ONE";
                        }
                        String strA0j = 18m.A0j(threadKey);
                        1bk r11 = AbstractC1600L6t.A0N(201);
                        r11.A0F("param", "messages");
                        r11.A0F("thread_id", strA0j);
                        r11.A0F("thread_type", str2);
                        r13 = null;
                        1bk r12 = new 1bk((LIF) null, (LIG) null, (1bk) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (DefaultConstructorMarker) null, 255, 200);
                        r12.A0H(r11, "messenger_thread");
                        072 r14 = 7Br.A0K(GraphQlCallInput.A02, "MESSENGER", "surface_type");
                        072.A00(r14, z ? 18j.A00(610) : "SHORT_REPLIES", "task_name");
                        AbstractC1600L6t.A1Q(r14, r12, "task_context");
                        GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r14, str3, "prompt_session_id");
                        GraphQlQueryParamSet.A00(r14, graphQlQueryParamSetA0A, "params");
                        1dx r9 = 1cj.A00(graphQlQueryParamSetA0A, new 1cl(IkZ.class, "GenAIThreadSummarySuggestedRepliesStreamMutation", (String) null, (String) null, "fbandroid", NK6.A00, -766238859, 0, 1258642741L, 1258642741L, false));
                        ((3D3) r9).A07 = 1cu.A03;
                        r10 = new 6Ca(new NIL(metaAiThreadSummaryRepository, null, 6), new fvC(AbstractC1601L6u.A0g(NIB.A02(metaAiThreadSummaryRepository, null, 50), AbstractC1604L6x.A0Q(new fvE(MU1.A00(HqE.A0J(mkn.A00, 1), r9), mkn, 64), metaAiThreadSummaryRepository, 48)), 71), 0);
                    } else {
                        MetaAiThreadSummaryRepository metaAiThreadSummaryRepository2 = (MetaAiThreadSummaryRepository) ldp.A0E.getValue();
                        z = this.A04;
                        i = 0;
                        C5235MkF.A01(metaAiThreadSummaryRepository2.A08, "reply_suggestions_streaming_enabled", String.valueOf(false));
                        MKN mkn2 = (MKN) metaAiThreadSummaryRepository2.A0D.getValue();
                        String str4 = metaAiThreadSummaryRepository2.A09;
                        csz.A0q(str4, 0);
                        ThreadKey threadKey2 = mkn2.A01;
                        csz.A0q(threadKey2, 0);
                        if (threadKey2.A1b()) {
                            str = "GROUP";
                        } else {
                            str = threadKey2.A1J() ? "COMMUNITY_GROUP" : "ONE_TO_ONE";
                        }
                        String strA0j2 = 18m.A0j(threadKey2);
                        1bk r15 = AbstractC1600L6t.A0N(201);
                        r15.A0F("param", "messages");
                        r15.A0F("thread_id", strA0j2);
                        r15.A0F("thread_type", str);
                        r13 = null;
                        1bk r16 = new 1bk((LIF) null, (LIG) null, (1bk) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (DefaultConstructorMarker) null, 255, 200);
                        r16.A0H(r15, "messenger_thread");
                        072 r17 = 7Br.A0K(GraphQlCallInput.A02, "MESSENGER", "surface_type");
                        072.A00(r17, z ? 18j.A00(610) : "SHORT_REPLIES", "task_name");
                        AbstractC1600L6t.A1Q(r17, r16, "task_context");
                        GraphQlQueryParamSet graphQlQueryParamSetA0A2 = HqB.A0A(r17, str4, "prompt_session_id");
                        GraphQlQueryParamSet.A00(r17, graphQlQueryParamSetA0A2, "params");
                        1dx r18 = 1cj.A00(graphQlQueryParamSetA0A2, new 1cl(gIq.class, "GenAIThreadSummarySuggestedRepliesMutation", (String) null, (String) null, "fbandroid", NK5.A00, -651085316, 0, 4203517709L, 4203517709L, false));
                        ((3D3) r18).A07 = 1cu.A03;
                        r10 = new 6Ca(new NIL(metaAiThreadSummaryRepository2, null, 5), new fvC(AbstractC1601L6u.A0g(NIB.A02(metaAiThreadSummaryRepository2, null, 49), AbstractC1604L6x.A0Q(new fvE(MU1.A00(HqE.A0J(mkn2.A00, 1), r18), mkn2, 63), metaAiThreadSummaryRepository2, 47)), 70), 0);
                    }
                    fvE fveA0h = AbstractC1601L6u.A0h(new NIK(ldp, r13, 11), new 6Ca(new NIK(ldp, r13, 10), r10, i));
                    C6442NGq c6442NGq = new C6442NGq(ldp, r13, this.A02, i, z);
                    this.A01 = r13;
                    this.A00 = 1;
                    if (1wa.A00(this, c6442NGq, fveA0h) == r8) {
                        return r8;
                    }
                }
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    throw e;
                }
                LDP ldp2 = (LDP) this.A03;
                C5235MkF.A00(AbstractC1601L6u.A0k(ldp2), "suggested_replies_error");
                Yoq yoq = ldp2.A0K;
                do {
                    value2 = yoq.getValue();
                } while (!C2512LdN.A00((C2512LdN) value2, value2, yoq, false));
            }
        } else {
            gNH gnh = (gNH) this.A01;
            if (this.A00 != 0) {
                throw 18k.A0i();
            }
            04M.A01(obj);
            ArrayList arrayListA0z = 001.A0z();
            if (!gnh.A00.isEmpty()) {
                boolean z2 = this.A04;
                List list = gnh.A00;
                ArrayList arrayListA02 = 39B.A02(list);
                Iterator it = list.iterator();
                if (z2) {
                    while (it.hasNext()) {
                        gNR gnr = (gNR) it.next();
                        String str5 = gnr.A01;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String str6 = gnr.A02;
                        if (str6 == null) {
                            str6 = "";
                        }
                        C3842Lzg c3842Lzg = new C3842Lzg();
                        c3842Lzg.A00 = str5;
                        c3842Lzg.A01 = str6;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA02.add(c3842Lzg);
                    }
                } else {
                    while (it.hasNext()) {
                        String str7 = ((gNR) it.next()).A02;
                        if (str7 == null) {
                            str7 = "";
                        }
                        C3841Lzf c3841Lzf = new C3841Lzf();
                        c3841Lzf.A00 = str7;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA02.add(c3841Lzf);
                    }
                }
                arrayListA0z.addAll(arrayListA02);
                LDP.A0T.put(Double.valueOf(this.A02), arrayListA0z);
                Yoq yoq2 = ((LDP) this.A03).A0K;
                do {
                    value = yoq2.getValue();
                    c2512LdN = (C2512LdN) value;
                } while (!yoq2.AYl(value, new C2512LdN(c2512LdN.A03, c2512LdN.A02, c2512LdN.A01, arrayListA0z, c2512LdN.A00, c2512LdN.A05, c2512LdN.A06)));
            }
        }
        return Unit.INSTANCE;
    }
}
