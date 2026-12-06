package X;

import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ka9 implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMentionsQueryManager$loadGetCommunityMembersCallback$1$1";
    public final /* synthetic */ K1C A00;
    public final /* synthetic */ ImmutableList A01;

    public Ka9(K1C k1c, ImmutableList immutableList) {
        this.A00 = k1c;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1C k1c = this.A00;
        k1c.A0D = false;
        ImmutableList immutableList = this.A01;
        SettableFuture settableFuture = k1c.A08;
        if (settableFuture != null) {
            settableFuture.set(immutableList);
        }
        2Cp.A01(k1c.A06, k1c.A07);
        k1c.A0C = false;
        k1c.A0A = null;
        k1c.A08 = null;
        K1C.A00(k1c);
    }
}
