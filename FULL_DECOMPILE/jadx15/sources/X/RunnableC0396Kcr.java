package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: X.Kcr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0396Kcr implements Runnable {
    public static final String __redex_internal_original_name = "ImpersonationUserFetcher$doFetchUsersFromRemote$runnable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ JsA A02;
    public final /* synthetic */ 0Jy A03;
    public final /* synthetic */ ImmutableList A04;
    public final /* synthetic */ SettableFuture A05;

    public RunnableC0396Kcr(FbUserSession fbUserSession, JsA jsA, 0Jy r3, ImmutableList immutableList, SettableFuture settableFuture, int i) {
        this.A04 = immutableList;
        this.A03 = r3;
        this.A02 = jsA;
        this.A00 = i;
        this.A01 = fbUserSession;
        this.A05 = settableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmutableList immutableListA02;
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        ArrayList arrayListA0z = 001.A0z();
        DPY dpyA0V = 18l.A0V(this.A04);
        while (dpyA0V.hasNext()) {
            UserKey userKey = (UserKey) dpyA0V.next();
            User userA00 = ((1zr) this.A03.get()).A00(userKey);
            if (userA00 == null || userA00.A0T == 0) {
                arrayListA0z.add(HqA.A0w(userKey));
            } else {
                builder.put(userA00.A18, userA00);
            }
        }
        JsA jsA = this.A02;
        0MK r4 = jsA.A02.A00;
        QuickPerformanceLogger quickPerformanceLoggerA0P = 18l.A0P(r4);
        int i = this.A00;
        quickPerformanceLoggerA0P.markerPoint(i, "cache_fetch_complete");
        try {
            FbUserSession fbUserSession = this.A01;
            if (arrayListA0z.isEmpty()) {
                immutableListA02 = ImmutableList.of();
            } else {
                19I.A06(jsA.A00).A00();
                immutableListA02 = ((654) 19I.A0F(jsA.A03)).A02(fbUserSession, arrayListA0z);
                HqC.A0v(fbUserSession).A04(immutableListA02, true);
                18l.A0P(r4).markerPoint(i, "server_fetch_complete");
            }
            DPY dpyA0V2 = 18l.A0V(immutableListA02);
            while (dpyA0V2.hasNext()) {
                User userA0a = HqA.A0a(dpyA0V2);
                builder.put(userA0a.A18, userA0a);
            }
        } catch (InterruptedException | ExecutionException e) {
            0sS.A0J("ImpersonationUserFetcher", "Exception raised while fetching Users from server.", e);
            18l.A0P(r4).markerPoint(i, "server_fetch_error");
            if (builder.build().isEmpty()) {
                this.A05.setException(e);
            }
        }
        this.A05.set(builder.build());
    }
}
