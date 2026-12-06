package com.meta.metaai.shared.feedback.data;

import X.001;
import X.04M;
import X.04P;
import X.072;
import X.18k;
import X.1HI;
import X.1dx;
import X.5Bx;
import X.5tF;
import X.7Br;
import X.8Fl;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.C4904MdZ;
import X.C5696Mu4;
import X.HqD;
import X.InterfaceC6707NSb;
import X.M4F;
import X.NGX;
import X.Yor;
import X.afs;
import X.csz;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAIFeedbackNetworkService {
    public final 5tF A00;
    public final InterfaceC6707NSb A01;

    public /* synthetic */ MetaAIFeedbackNetworkService(InterfaceC6707NSb interfaceC6707NSb) {
        5tF r0 = AbstractC1601L6u.A0N(interfaceC6707NSb);
        this.A01 = interfaceC6707NSb;
        this.A00 = r0;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d7  */
    public final Object A00(String str, String str2, String str3, String str4, String str5, String str6, 5Bx r20) {
        NGX ngx;
        boolean z;
        04P r3 = null;
        072 r2 = null;
        if (r20 instanceof NGX) {
            ngx = (NGX) r20;
            if (ngx.$t == 4) {
                int i = ngx.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngx.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngx = new NGX(this, r20, 4);
                }
            } else {
                ngx = new NGX(this, r20, 4);
            }
        } else {
            ngx = new NGX(this, r20, 4);
        }
        Object objA01 = ngx.A06;
        1HI r7 = 1HI.A02;
        int i2 = ngx.A00;
        Object obj = null;
        if (i2 == 0) {
            04M.A01(objA01);
            5tF r4 = this.A00;
            try {
                Object objA13 = AbstractC1602L6v.A13(C4904MdZ.class);
                csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.shared.feedback.graphql.MetaAIFeedbackMutation.BuilderForMetagenRequestId");
                C5696Mu4 c5696Mu4 = (C5696Mu4) objA13;
                csz.A0n(str);
                GraphQlQueryParamSet graphQlQueryParamSet = c5696Mu4.A01;
                graphQlQueryParamSet.A06(Yor.A00(462), str);
                csz.A0n(str2);
                graphQlQueryParamSet.A06(Yor.A00(33), str2);
                csz.A0n(str3);
                graphQlQueryParamSet.A06("feedback_kind", str3);
                csz.A0n(str4);
                graphQlQueryParamSet.A06("intent_task", str4);
                csz.A0n(str5);
                graphQlQueryParamSet.A06("surface", str5);
                if (str6 != null) {
                    r3 = GraphQlCallInput.A02;
                    072 r1 = 7Br.A0K(r3, (Object) null, "signal_feedback_id");
                    072.A00(r1, (Object) null, "signal_id");
                    072.A00(r1, str6, "signal_id");
                    r2 = r3.A02();
                    r2.A0H(r1, "transparency_and_control_signal_feedback_payload");
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    072 r0 = graphQlQueryParamSet.A00.A06();
                    if (r2 == null) {
                        r2 = r3.A02();
                    }
                    r0.A0H(r2, "payload");
                }
                1dx r5 = C5696Mu4.A00(c5696Mu4);
                ngx.A01 = null;
                ngx.A02 = null;
                ngx.A03 = null;
                ngx.A04 = null;
                ngx.A05 = null;
                ngx.A00 = 1;
                objA01 = 8Fl.A01(r4, r5, ngx);
                if (objA01 == r7) {
                    return r7;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw 001.A0Y(e);
                }
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        if (afsVar instanceof 8Jm) {
            Object objA0n = HqD.A0n(afsVar);
            if (objA0n != null) {
                return AbstractC1600L6t.A0e(objA0n);
            }
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            obj = ((M4F) afsVar).A00;
        }
        return M4F.A00(obj);
    }
}
