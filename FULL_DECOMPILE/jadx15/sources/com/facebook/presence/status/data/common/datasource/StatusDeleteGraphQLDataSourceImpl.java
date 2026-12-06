package com.facebook.presence.status.data.common.datasource;

import X.001;
import X.04M;
import X.072;
import X.18k;
import X.19I;
import X.19h;
import X.1HI;
import X.1cj;
import X.1cl;
import X.1dx;
import X.5BA;
import X.5Bx;
import X.5h8;
import X.7Br;
import X.7VL;
import X.C6493NJs;
import X.HqB;
import X.LVQ;
import X.NGF;
import X.NVD;
import X.NVE;
import X.PBN;
import X.Qt3;
import X.csz;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusDeleteGraphQLDataSourceImpl {
    public final 19I A00 = 19h.A00(148157);

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    public Object A00(Context context, FbUserSession fbUserSession, String str, String str2, 5Bx r26) {
        NGF ngf;
        String str3;
        NVD nvdDbS;
        Object obj = str2;
        if (r26 instanceof NGF) {
            ngf = (NGF) r26;
            if (ngf.$t == 2) {
                int i = ngf.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngf.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngf = new NGF(this, r26, 2);
                }
            } else {
                ngf = new NGF(this, r26, 2);
            }
        } else {
            ngf = new NGF(this, r26, 2);
        }
        Object objA00 = ngf.A03;
        1HI r3 = 1HI.A02;
        int i2 = ngf.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                csz.A0q(obj, 0);
                072 r8 = 7Br.A0K(GraphQlCallInput.A02, obj, "note_id");
                072.A00(r8, (Object) null, "idempotence_token");
                072.A00(r8, (Object) null, "session_id");
                GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r8, str, "idempotence_token");
                GraphQlQueryParamSet.A00(r8, graphQlQueryParamSetA0A, "data");
                1dx r7 = 1cj.A00(graphQlQueryParamSetA0A, new 1cl(LVQ.class, "MessengerNotesDeleteNoteMutation", (String) null, (String) null, "fbandroid", C6493NJs.A00, 1806210098, 0, 1241247081L, 1241247081L, false));
                r7.A01 = 7VL.A00;
                PBN pbn = (PBN) 19I.A0F(this.A00);
                ngf.A01 = null;
                ngf.A02 = obj;
                ngf.A00 = 1;
                objA00 = pbn.A00(context, fbUserSession, r7, str, ngf);
                if (objA00 == r3) {
                    return r3;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                obj = ngf.A02;
                04M.A01(objA00);
            }
            NVE nve = (NVE) ((5BA) ((GraphQLResult) objA00)).A03;
            String strBVF = (nve == null || (nvdDbS = nve.DbS()) == null) ? null : nvdDbS.BVF();
            if (csz.areEqual(strBVF, obj)) {
                return new Qt3(Unit.INSTANCE);
            }
            if (nve == null) {
                str3 = "Deletion response was null";
            } else {
                str3 = strBVF == null ? "Deletion response did not include a deleted status id" : "Deletion response returned a different deleted status id";
            }
            return new 5h8((Object) null, 001.A0Q(str3));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new 5h8((Object) null, e2);
        }
    }
}
