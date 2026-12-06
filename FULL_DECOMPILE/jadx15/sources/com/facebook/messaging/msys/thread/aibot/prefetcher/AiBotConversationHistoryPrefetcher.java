package com.facebook.messaging.msys.thread.aibot.prefetcher;

import X.04M;
import X.18k;
import X.18m;
import X.1HI;
import X.1cj;
import X.1cl;
import X.1cu;
import X.1dx;
import X.3D3;
import X.4li;
import X.5Bx;
import X.7Br;
import X.C6481NJg;
import X.HqD;
import X.LU0;
import X.NGF;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AiBotConversationHistoryPrefetcher {
    public static final AiBotConversationHistoryPrefetcher A00 = new AiBotConversationHistoryPrefetcher();

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public final Object A00(FbUserSession fbUserSession, ThreadKey threadKey, 5Bx r23) {
        boolean z;
        NGF ngf;
        if (r23 instanceof NGF) {
            z = ((NGF) r23).$t == 1;
        }
        if (z) {
            ngf = (NGF) r23;
            int i = ngf.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngf.A00 = i - Integer.MIN_VALUE;
            } else {
                ngf = new NGF(this, r23, 1);
            }
        } else {
            ngf = new NGF(this, r23, 1);
        }
        Object obj = ngf.A03;
        1HI r2 = 1HI.A02;
        int i2 = ngf.A00;
        try {
            if (i2 == 0) {
                04M.A01(obj);
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                GraphQlQueryParamSet.A00(7Br.A0K(GraphQlCallInput.A02, 18m.A0j(threadKey), "thread_id"), graphQlQueryParamSetA0Q, "data");
                1dx r1 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(LU0.class, "AiBotFetchConversationHistoryMutation", (String) null, (String) null, "fbandroid", C6481NJg.A00, 1610295495, 0, 3608881651L, 3608881651L, false));
                ((3D3) r1).A07 = 1cu.A03;
                SettableFuture settableFutureA0l = HqD.A0l(r1, fbUserSession);
                ngf.A01 = null;
                ngf.A02 = null;
                ngf.A00 = 1;
                if (4li.A00(settableFutureA0l, ngf) == r2) {
                    return r2;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
        } catch (Throwable th) {
            04M.A00(th);
        }
        return Unit.INSTANCE;
    }
}
