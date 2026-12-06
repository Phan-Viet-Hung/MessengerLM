package X;

import android.app.Application;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.feature.tee.data.TEEMessageForRequest;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MmU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5325MmU {
    public final long A00;
    public final FbUserSession A01;
    public final 0MK A02;
    public final C4756Mb8 A03;
    public final String A04;
    public final Application A05;
    public final 5ra A06;

    public C5325MmU(Application application, FbUserSession fbUserSession, 5ra r23, String str, long j) {
        18m.A1B(application, fbUserSession, str);
        this.A05 = application;
        this.A01 = fbUserSession;
        this.A06 = r23;
        this.A04 = str;
        this.A00 = j;
        this.A02 = 18w.A00(131078);
        this.A03 = AbstractC4530MTh.A00(fbUserSession, new MetaAILoggingParams(EnumC4229MHe.AI_SUMMARY_SHEET, null, null, str, null, null, 5ga.A01(j), null, null, null, null, null, null, null));
    }

    public static final 1bk A00(long j) {
        1bk r4 = AbstractC1600L6t.A0N(166);
        AbstractC1601L6u.A1P(7Br.A0K(GraphQlCallInput.A02, 100, "max_messages"), r4, "limit_clause");
        r4.A0F("surface_type", "MESSENGER");
        String str = "UNREAD_MESSAGES";
        if (j != 2) {
            if (j == 4) {
                str = "UNREAD_MESSAGES_THREAD_PILL";
            } else if (j == 10) {
                str = "UNREAD_MESSAGES_INBOX_PILL";
            }
        }
        r4.A0F("usecase_name", str);
        return r4;
    }

    public static final 1bk A01(TEEMessageForRequest tEEMessageForRequest) {
        String strAfJ = 5Du.A00.AfJ(tEEMessageForRequest.A03);
        csz.A0a(strAfJ);
        1bk r4 = AbstractC1600L6t.A0N(103);
        String strA00 = QJC.A00(0);
        r4.A0F(strA00, strAfJ);
        1bk r5 = AbstractC1600L6t.A0N(103);
        String str = tEEMessageForRequest.A01;
        csz.A0q(str, 0);
        r5.A0F(strA00, str);
        1bk r6 = AbstractC1600L6t.A0N(103);
        String str2 = tEEMessageForRequest.A02;
        if (str2 == null) {
            str2 = "";
        }
        csz.A0q(str2, 0);
        r6.A0F(strA00, str2);
        return new 1bk(r4, r5, r6, String.valueOf(tEEMessageForRequest.A00), 156);
    }

    public static final 1bk A02(Double d) {
        1bk r2 = AbstractC1600L6t.A0N(167);
        r2.A0F("clause_type", "RANGE_OF_TIMESTAMP_MS");
        AbstractC1601L6u.A1P(7Br.A0K(GraphQlCallInput.A02, d, "start_timestamp_ms"), r2, "range_of_timestamp_ms");
        return r2;
    }

    public static final 6Ca A03(C5325MmU c5325MmU, Double d, String str, String str2, List list) {
        ImmutableList immutableListOf = d != null ? ImmutableList.of(A02(d)) : ImmutableList.of();
        1bk r4 = A00(c5325MmU.A00);
        072 r2 = 7Br.A0K(GraphQlCallInput.A02, str2, "thread_type");
        072.A00(r2, (Object) null, "ig_thread_id");
        072.A00(r2, (Object) null, "thread_id");
        072.A00(r2, str, "thread_id");
        AbstractC1601L6u.A1P(r2, r4, "from_clause");
        r4.A0G("where_clause", immutableListOf);
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA02.add(A01((TEEMessageForRequest) it.next()));
        }
        r4.A0G("message_list", arrayListA02);
        r4.A0F("prompt_session_id", c5325MmU.A04);
        1dx r5 = 1cj.A00(AbstractC1602L6v.A0V(r4), new 1cl(LW3.class, "GenAIThreadSummaryGenerateOpenConnectionMutation", (String) null, (String) null, "fbandroid", NK3.A00, -342278117, 0, 2540208556L, 2540208556L, false));
        r5.A04(18k.A09(1B2.A06(), 72620934835863940L));
        ((3D3) r5).A07 = 1cu.A03;
        1xf r13 = new 1xf();
        1G5 r14 = 7Br.A1D();
        return new 6Ca(new NII(c5325MmU, r14, null, 7), AbstractC1601L6u.A0g(new NI9(r13, r14, c5325MmU, (5Bx) null, 16), new fvE(MU1.A00((5tF) 1DJ.A04(c5325MmU.A01, 65620), r5), c5325MmU, 59)), 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final afs A04(afs afsVar) throws 0Up {
        NVX nvxDda;
        ImmutableList immutableListBZF;
        NVW nvw;
        NVV nvvCPv;
        InterfaceC6862NYf interfaceC6862NYfCtz;
        if (!(afsVar instanceof 8Jm)) {
            if (afsVar instanceof M4F) {
                return afsVar;
            }
            throw 18k.A1A();
        }
        NVY nvy = (NVY) HqD.A0n(afsVar);
        C4016M8n c4016M8n = null;
        c4016M8n = null;
        c4016M8n = null;
        c4016M8n = null;
        c4016M8n = null;
        c4016M8n = null;
        c4016M8n = null;
        if (nvy != null && (nvxDda = nvy.Dda()) != null && (immutableListBZF = nvxDda.BZF()) != null && (nvw = (NVW) QJb.A0z(immutableListBZF)) != null && (nvvCPv = nvw.CPv()) != null && (interfaceC6862NYfCtz = nvvCPv.Ctz()) != null) {
            InterfaceC6889NZg interfaceC6889NZgALo = interfaceC6862NYfCtz.ALo();
            if (interfaceC6889NZgALo != null) {
                String strDCG = interfaceC6889NZgALo.DCG();
                if (strDCG != null) {
                    String strCuN = interfaceC6889NZgALo.CuN();
                    return AbstractC1600L6t.A0e(new gNi(strCuN != null ? 39F.A0A(strCuN) : null, strDCG, interfaceC6889NZgALo.CHc()));
                }
            }
            InterfaceC6861NYe interfaceC6861NYeALk = interfaceC6862NYfCtz.ALk();
            if (interfaceC6861NYeALk != null) {
                NVU nvuBel = interfaceC6861NYeALk.Bel();
                Throwable th = new Throwable(18n.A0W(", message ", interfaceC6861NYeALk.getMessage(), 001.A0t(nvuBel != null ? Integer.valueOf(nvuBel.BHd()) : null, "code: ")));
                c4016M8n = new C4016M8n();
                c4016M8n.A00 = th;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        return M4F.A00(c4016M8n);
    }

    public static final String A05(ThreadKey threadKey) {
        if (threadKey.A18()) {
            return "SECURE_MESSAGE_OVER_WA_GROUP";
        }
        if (threadKey.A19()) {
            return 18j.A00(1388);
        }
        if (threadKey.A1b()) {
            return "GROUP";
        }
        return threadKey.A1J() ? "COMMUNITY_GROUP" : "ONE_TO_ONE";
    }

    public final 6Ca A06(JLZ jlz, ThreadKey threadKey, List list) {
        7HZ r12;
        Fv6.A1X(threadKey, list, jlz);
        this.A02.DRE();
        FbUserSession fbUserSession = this.A01;
        long j = this.A00;
        if (j == 2) {
            r12 = 7HZ.A0H;
        } else if (j == 4) {
            r12 = 7HZ.A0F;
        } else {
            r12 = j == 10 ? 7HZ.A0G : 7HZ.A11;
        }
        String str = this.A04;
        195.A02(99473);
        0K2 r8 = 1Nf.A00(fbUserSession).A5Z("messaging_ai_agent_bot_response");
        if (r8.isSampled()) {
            4HW.A1L(r8, "action_type", 10);
            4HW.A1L(r8, "view_name", 84);
            r8.A9w("agent_id", (String) null);
            r8.A7o(5zE.A00(threadKey), "thread_type");
            Fv6.A1A(r8, 18m.A1K(threadKey.A1G() ? 1 : 0, false));
            HqD.A1A(r8, threadKey);
            Fv3.A1J(r12, r8);
            r8.A9w("error_message", (String) null);
            r8.A9w("thread_session_id", (String) null);
            ANR.A1B(r8, str);
            r8.EAs();
        }
        1bk r9 = A00(j);
        072 r7 = 7Br.A0K(GraphQlCallInput.A02, A05(threadKey), "thread_type");
        072.A00(r7, (Object) null, "ig_thread_id");
        072.A00(r7, (Object) null, "thread_id");
        072.A00(r7, threadKey.A1L() ? "1" : 18m.A0j(threadKey), "thread_id");
        AbstractC1601L6u.A1P(r7, r9, "from_clause");
        r9.A0G("where_clause", ImmutableList.of());
        ArrayList arrayListA0T = Dhq.A0T(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0T.add(A01((TEEMessageForRequest) it.next()));
        }
        r9.A0G("message_list", arrayListA0T);
        1dx r5 = 1cj.A00(AbstractC1602L6v.A0V(r9), new 1cl(IkU.class, "GenAIThreadSummaryGenerateE2EEConnectionMutation", (String) null, (String) null, "fbandroid", NK2.A00, 1000575898, 1536, 4038347415L, 4038347415L, false));
        r5.A07(jlz.A00);
        ((3D3) r5).A0I = 18k.A1Y(1B2.A06(), 72339459860269391L);
        r5.A08(jlz.A01);
        if (18k.A1Y(1B2.A06(), 72339459859614026L)) {
            ((3D3) r5).A07 = 1cu.A03;
        }
        return AbstractC1601L6u.A0g(new NIC(new 1xf(), threadKey, this, null, 43), new fvE(MU1.A00((5tF) 1DJ.A04(fbUserSession, 65620), r5), this, 58));
    }

    public final 6Ca A07(ThreadKey threadKey, double d) {
        1bk r3 = A00(this.A00);
        072 r2 = 7Br.A0K(GraphQlCallInput.A02, A05(threadKey), "thread_type");
        072.A00(r2, (Object) null, "ig_thread_id");
        072.A00(r2, (Object) null, "thread_id");
        072.A00(r2, threadKey.A1L() ? "1" : 18m.A0j(threadKey), "thread_id");
        AbstractC1601L6u.A1P(r2, r3, "from_clause");
        r3.A0G("where_clause", ImmutableList.of(A02(Double.valueOf(d))));
        r3.A0F("prompt_session_id", this.A04);
        1dx r4 = 1cj.A00(AbstractC1602L6v.A0V(r3), new 1cl(gJ5.class, "GenAIThreadSummaryWithAdminTextMutation", (String) null, (String) null, "fbandroid", NK8.A00, -97911600, 0, 1080081327L, 1080081327L, false));
        ((3D3) r4).A07 = 1cu.A03;
        1G5 r5 = 7Br.A1D();
        return new 6Ca(new NII(this, r5, null, 8), AbstractC1601L6u.A0g(new NIA(null, r5), new fvE(MU1.A00((5tF) 1DJ.A04(this.A01, 65620), r4), this, 60)), 0);
    }

    public final 6Ca A08(ThreadKey threadKey, double d) {
        1bk r3 = A00(this.A00);
        072 r2 = 7Br.A0K(GraphQlCallInput.A02, A05(threadKey), "thread_type");
        072.A00(r2, (Object) null, "ig_thread_id");
        072.A00(r2, (Object) null, "thread_id");
        072.A00(r2, threadKey.A1L() ? "1" : 18m.A0j(threadKey), "thread_id");
        AbstractC1601L6u.A1P(r2, r3, "from_clause");
        r3.A0G("where_clause", ImmutableList.of(A02(Double.valueOf(d))));
        r3.A0F("prompt_session_id", this.A04);
        1dx r4 = 1cj.A00(AbstractC1602L6v.A0V(r3), new 1cl(LW3.class, "GenAIThreadSummaryGenerateOpenConnectionMutation", (String) null, (String) null, "fbandroid", NK3.A00, -342278117, 0, 2540208556L, 2540208556L, false));
        r4.A04(18k.A09(1B2.A06(), 72620934835863940L));
        ((3D3) r4).A07 = 1cu.A03;
        1xf r13 = new 1xf();
        1G5 r14 = 7Br.A1D();
        return new 6Ca(new NII(this, r14, null, 9), AbstractC1601L6u.A0g(new NI9(r13, r14, this, (5Bx) null, 17), new fvE(MU1.A00((5tF) 1DJ.A04(this.A01, 65620), r4), this, 61)), 0);
    }

    public final void A09(Kn1 kn1, String str, String str2, boolean z) {
        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
        072 r2 = 7Br.A0K(GraphQlCallInput.A02, str, "response_id");
        072.A00(r2, Boolean.valueOf(z), "is_bad_feedback");
        072.A00(r2, str2, "bad_feedback_reason");
        GraphQlQueryParamSet.A00(r2, graphQlQueryParamSetA0Q, "params");
        1dx r4 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(gIz.class, "GenAIThreadSummaryTriggerFrxMutation", (String) null, (String) null, "fbandroid", NK7.A00, -2116466328, 0, 2159489045L, 2159489045L, false));
        ((5tF) 1DJ.A04(this.A01, 65620)).Ank(new C5640MtA(kn1, 4), new hZv(kn1, 8), r4, 7x4.A00);
    }
}
