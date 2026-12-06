package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: X.NBf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6330NBf implements Runnable {
    public static final String __redex_internal_original_name = "StatusCloseFriendsListSizeFetcher$fetchAndSubscribe$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ cKL A02;
    public final /* synthetic */ C5484Mqd A03;

    public RunnableC6330NBf(FbUserSession fbUserSession, cKL ckl, C5484Mqd c5484Mqd, long j) {
        this.A00 = j;
        this.A03 = c5484Mqd;
        this.A02 = ckl;
        this.A01 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.A00;
        C5484Mqd c5484Mqd = this.A03;
        if (j != c5484Mqd.A00 || c5484Mqd.A01) {
            return;
        }
        cKL ckl = this.A02;
        ckl.F7d(C5828MwC.A00);
        02k.A05("fetchAndSubscribeCloseFriendsListSize", 146851052);
        try {
            1ck r9 = 7Br.A0O(7Br.A0Q(), new 1cj(C2194LVj.class, "StatusCloseFriendsListSize", (String) null, "fbandroid", C6500NJz.A00, 84655664, 0, 3720925214L, 3720925214L, false));
            r9.A0B();
            ((352) c5484Mqd.A08.getValue()).A07(this.A01, new be0(1, j, c5484Mqd, ckl), new be8(2, j, c5484Mqd, ckl), r9, "StatusCFListSizeFetcher", (ExecutorService) 19I.A0F(c5484Mqd.A07));
            int i = -372886518;
        } finally {
            02k.A00(-644478597);
        }
    }
}
