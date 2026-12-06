package X;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kb5 implements Runnable {
    public static final String __redex_internal_original_name = "BlockedPeopleFetcher$deliverGraphQLBlockedContacts$2";
    public final /* synthetic */ JtD A00;
    public final /* synthetic */ ImmutableList A01;

    public Kb5(JtD jtD, ImmutableList immutableList) {
        this.A00 = jtD;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00(this.A01);
    }
}
