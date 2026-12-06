package com.meta.metaai.stopgeneration.data;

import X.001;
import X.04M;
import X.0Rv;
import X.18k;
import X.1HI;
import X.1dx;
import X.3D3;
import X.5Bx;
import X.5tF;
import X.7Bq;
import X.8Fl;
import X.AoM;
import X.C5699Mu7;
import X.C6434NGc;
import X.InterfaceC6707NSb;
import X.M4F;
import X.MGM;
import X.MUN;
import X.Nc0;
import X.afs;
import X.csz;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StopGenerationRepository {
    public 5tF A00;
    public InterfaceC6707NSb A01;

    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    public final Object A00(String str, String str2, String str3, String str4, 5Bx r11) throws Exception {
        C6434NGc c6434NGc;
        if (r11 instanceof C6434NGc) {
            c6434NGc = (C6434NGc) r11;
            if (c6434NGc.$t == 6) {
                int i = c6434NGc.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6434NGc.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6434NGc = new C6434NGc(this, r11, 6);
                }
            } else {
                c6434NGc = new C6434NGc(this, r11, 6);
            }
        } else {
            c6434NGc = new C6434NGc(this, r11, 6);
        }
        Object objA01 = c6434NGc.A06;
        1HI r5 = 1HI.A02;
        int i2 = c6434NGc.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            C5699Mu7 c5699Mu7A00 = MUN.A00();
            csz.A0n(str);
            GraphQlQueryParamSet graphQlQueryParamSet = c5699Mu7A00.A01;
            graphQlQueryParamSet.A06(Nc0.A00(626), str);
            csz.A0n(str2);
            graphQlQueryParamSet.A06(7Bq.A00(1389), str2);
            graphQlQueryParamSet.A06("message_id_string", str2);
            graphQlQueryParamSet.A06("surface", str3);
            graphQlQueryParamSet.A06("mode", str4);
            1dx r2 = C5699Mu7.A00(c5699Mu7A00);
            ((3D3) r2).A03 = 0L;
            r2.A06(0L);
            5tF r0 = this.A00;
            C6434NGc.A01(c6434NGc, 1);
            objA01 = 8Fl.A01(r0, r2, c6434NGc);
            if (objA01 == r5) {
                return r5;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA01);
        }
        afs afsVar = (afs) objA01;
        if (!(afsVar instanceof M4F)) {
            return true;
        }
        String message = ((Throwable) ((M4F) afsVar).A00).getMessage();
        if (message == null) {
            message = "";
        }
        Integer num = 0Rv.A0I;
        Integer num2 = 0Rv.A0N;
        AoM aoM = new AoM();
        aoM.A02 = 0Rv.A01;
        aoM.A00 = 0Rv.A0C;
        aoM.A01 = num;
        aoM.A03 = num2;
        aoM.A04(MGM.ErrorMessage, message);
        aoM.A03();
        return 001.A0L();
    }
}
