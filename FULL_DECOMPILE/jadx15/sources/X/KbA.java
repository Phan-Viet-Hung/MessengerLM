package X;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbA implements Runnable {
    public static final String __redex_internal_original_name = "RestrictedListFetcher$getRestrictedListViaGraphQL$futureCallback$1$onSuccess$2";
    public final /* synthetic */ ImmutableList A00;
    public final /* synthetic */ fum A01;

    public KbA(ImmutableList immutableList, fum fumVar) {
        this.A01 = fumVar;
        this.A00 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.invoke(this.A00, (Object) null);
    }
}
