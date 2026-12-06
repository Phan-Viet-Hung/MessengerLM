package com.facebook.presence.note.music.lyrics;

import X.001;
import X.04M;
import X.18k;
import X.19I;
import X.1B2;
import X.1DJ;
import X.1HI;
import X.1HQ;
import X.1cj;
import X.1ck;
import X.5Bx;
import X.7Bq;
import X.7Br;
import X.7Bt;
import X.HqA;
import X.Hqy;
import X.IjG;
import X.InterfaceC0704KoH;
import X.InterfaceC1571L5m;
import X.JNf;
import X.JjT;
import X.KGe;
import X.Kd7;
import X.KeI;
import X.KkN;
import X.QJX;
import X.Skh;
import X.csz;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class GraphQLLyricsDataSource implements InterfaceC0704KoH {
    public FbUserSession A00;
    public 19I A01;

    /* JADX WARN: Code duplicated, block: B:35:0x0111  */
    @Override // X.InterfaceC0704KoH
    public Object Ap5(5Bx r20, long j) {
        KeI keI;
        Long lA1S;
        Long lA1S2;
        if (r20 instanceof KeI) {
            keI = (KeI) r20;
            if (keI.$t == 3) {
                int i = keI.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    keI.A00 = i - Integer.MIN_VALUE;
                } else {
                    keI = new KeI(this, r20, 3);
                }
            } else {
                keI = new KeI(this, r20, 3);
            }
        } else {
            keI = new KeI(this, r20, 3);
        }
        Object objA0F = keI.A03;
        ArrayList arrayListA0z = 1HI.A02;
        int i2 = keI.A00;
        if (i2 == 0) {
            04M.A01(objA0F);
            JNf jNf = (JNf) 1DJ.A06(this.A00, 115853);
            19I.A0H(this.A01);
            long jA0J = 18k.A0J(1B2.A06(), 72624289206110274L);
            keI.A02 = null;
            keI.A01 = j;
            keI.A00 = 1;
            1HQ r4 = 7Bt.A17(keI, 1);
            GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
            GraphQlQueryParamSet.A00(7Br.A0K(GraphQlCallInput.A02, String.valueOf(j), 7Bq.A00(50)), graphQlQueryParamSetA0Q, "input");
            1ck r9 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(IjG.class, "MessengerFetchSongLyricsQuery", (String) null, "fbandroid", KkN.A00, 337750926, 0, 1427876340L, 1427876340L, false));
            r9.A0D(jA0J);
            r9.A0E(jA0J);
            JjT jjT = jNf.A00;
            Hqy hqy = new Hqy(r4, 16);
            KGe kGe = new KGe(r4, 25);
            ExecutorService executorService = jNf.A01;
            csz.A0g(executorService);
            HqA.A08(jjT.A00, 65620).Ank(kGe, hqy, r9, executorService);
            objA0F = r4.A0F();
            if (objA0F != arrayListA0z) {
            }
            return arrayListA0z;
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        04M.A01(objA0F);
        List<InterfaceC1571L5m> listA00 = Kd7.A00((Iterable) objA0F, 18);
        arrayListA0z = 001.A0z();
        for (InterfaceC1571L5m interfaceC1571L5m : listA00) {
            String strC7v = interfaceC1571L5m.C7v();
            if (strC7v != null && !QJX.A19(strC7v)) {
                String strD6d = interfaceC1571L5m.D6d();
                long jLongValue = 0;
                long jLongValue2 = (strD6d == null || (lA1S2 = Skh.A1S(strD6d)) == null) ? 0L : lA1S2.longValue();
                String strBbs = interfaceC1571L5m.Bbs();
                if (strBbs != null && (lA1S = Skh.A1S(strBbs)) != null) {
                    jLongValue = lA1S.longValue();
                }
                arrayListA0z.add(new LyricsEntry(jLongValue2, jLongValue, strC7v));
            }
        }
        return arrayListA0z;
    }
}
