package com.facebook.presence.note.ui.shared;

import X.04M;
import X.072;
import X.18k;
import X.1HI;
import X.1bk;
import X.1cj;
import X.1cl;
import X.34p;
import X.39B;
import X.4li;
import X.5Bx;
import X.63B;
import X.7Br;
import X.AbstractC1602L6v;
import X.C2188LVd;
import X.C6437NGf;
import X.C6497NJw;
import X.C6498NJx;
import X.EnumC4131MDa;
import X.HqB;
import X.HqE;
import X.InterfaceC6883NZa;
import X.LU1;
import X.NVM;
import X.QJa;
import X.csz;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.presence.note.ui.nux.model.NuxStatus;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesNuxStatusManager {
    public FbUserSession A00;

    /* JADX WARN: Code duplicated, block: B:18:0x007e  */
    public final Object A00(EnumC4131MDa enumC4131MDa, 5Bx r22) {
        C6437NGf c6437NGfA00;
        if (r22 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r22;
            if (c6437NGfA00.$t == 4) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r22, 4);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r22, 4);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r22, 4);
        }
        Object obj = c6437NGfA00.A04;
        1HI r2 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(obj);
            String str = enumC4131MDa.value;
            csz.A0q(str, 0);
            072 r6 = GraphQlCallInput.A02.A02();
            GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r6, str, "notes_nux_type");
            GraphQlQueryParamSet.A00(r6, graphQlQueryParamSetA0A, "params");
            SettableFuture settableFutureA00 = 34p.A00(HqE.A0J(this.A00, 1), 1cj.A00(graphQlQueryParamSetA0A, new 1cl(LU1.class, "MessengerNotesNuxStatusMutation", (String) null, (String) null, "fbandroid", C6497NJw.A00, 1836969993, 0, 4276088904L, 4276088904L, false)));
            C6437NGf.A02(c6437NGfA00, 1);
            if (4li.A00(settableFutureA00, c6437NGfA00) == r2) {
                return r2;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c0  */
    public final Object A01(List list, 5Bx r21) {
        C6437NGf c6437NGfA00;
        ImmutableList<InterfaceC6883NZa> immutableListCKM;
        if (r21 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r21;
            if (c6437NGfA00.$t == 3) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r21, 3);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r21, 3);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r21, 3);
        }
        Object objA00 = c6437NGfA00.A04;
        ArrayList arrayListA02 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            ArrayList arrayListA03 = 39B.A02(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA03.add(((EnumC4131MDa) it.next()).value);
            }
            SettableFuture settableFutureA00 = 34p.A00(HqE.A0J(this.A00, 1), 7Br.A0O(AbstractC1602L6v.A0V(new 1bk(arrayListA03, 71)), new 1cj(C2188LVd.class, "MessengerNotesNuxStatus", (String) null, "fbandroid", C6498NJx.A00, -1360720681, 0, 513365642L, 513365642L, false)));
            C6437NGf.A02(c6437NGfA00, 1);
            objA00 = 4li.A00(settableFutureA00, c6437NGfA00);
            if (objA00 != arrayListA02) {
            }
            return arrayListA02;
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        04M.A01(objA00);
        NVM nvm = (NVM) ((63B) objA00).Cue();
        if (nvm == null || (immutableListCKM = nvm.CKM()) == null) {
            return QJa.A00;
        }
        arrayListA02 = 39B.A02(immutableListCKM);
        for (InterfaceC6883NZa interfaceC6883NZa : immutableListCKM) {
            arrayListA02.add(new NuxStatus(interfaceC6883NZa.DnD(), interfaceC6883NZa.CR7(), Integer.valueOf(interfaceC6883NZa.C2f())));
        }
        return arrayListA02;
    }
}
