package com.meta.metaai.shared.socialentity.data;

import X.001;
import X.04M;
import X.18k;
import X.1HI;
import X.5Bx;
import X.5Mf;
import X.5tF;
import X.7Bt;
import X.8Fl;
import X.8Jm;
import X.AbstractC1600L6t;
import X.HqD;
import X.InterfaceC6707NSb;
import X.JvT;
import X.KGx;
import X.M4F;
import X.MGZ;
import X.NGF;
import X.afs;
import X.csz;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class SocialEntityProfileRemoteDataSource {
    public 5tF A00;
    public InterfaceC6707NSb A01;

    public static final 5Mf A00(MGZ mgz, String str) throws Exception {
        try {
            Object objA0p = 7Bt.A0p(JvT.class);
            csz.A0t(objA0p, "null cannot be cast to non-null type com.meta.metaai.shared.socialentity.graphql.GenAISocialEntityDetailsQuery.BuilderForEntityId");
            KGx kGx = (KGx) objA0p;
            csz.A0n(str);
            GraphQlQueryParamSet graphQlQueryParamSet = kGx.A01;
            graphQlQueryParamSet.A06("entity_id", str);
            String string = mgz.toString();
            csz.A0n(string);
            graphQlQueryParamSet.A06("entity_type", string);
            5Mf r2 = kGx.ASe();
            r2.setNetworkTimeoutSeconds(20);
            r2.setFreshCacheAgeMs(900000L);
            r2.setMaxToleratedCacheAgeMs(900000L);
            return r2;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw 001.A0Y(e);
            }
            throw e;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    public final Object A01(MGZ mgz, String str, 5Bx r9) throws Exception {
        NGF ngf;
        Object obj;
        if (r9 instanceof NGF) {
            ngf = (NGF) r9;
            if (ngf.$t == 3) {
                int i = ngf.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngf.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngf = new NGF(this, r9, 3);
                }
            } else {
                ngf = new NGF(this, r9, 3);
            }
        } else {
            ngf = new NGF(this, r9, 3);
        }
        Object objA01 = ngf.A03;
        1HI r4 = 1HI.A02;
        int i2 = ngf.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            5Mf r2 = A00(mgz, str);
            5tF r1 = this.A00;
            ngf.A01 = null;
            ngf.A02 = null;
            ngf.A00 = 1;
            objA01 = 8Fl.A01(r1, r2, ngf);
            if (objA01 == r4) {
                return r4;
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
            obj = null;
        } else {
            if (!(afsVar instanceof M4F)) {
                throw 18k.A1A();
            }
            obj = ((M4F) afsVar).A00;
        }
        return M4F.A00(obj);
    }
}
