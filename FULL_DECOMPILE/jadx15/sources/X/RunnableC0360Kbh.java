package X;

import com.google.common.collect.ImmutableMultimap;

/* JADX INFO: renamed from: X.Kbh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0360Kbh implements Runnable {
    public static final String __redex_internal_original_name = "MediaViewReactionsController$doLoadMessageReactions$1$1";
    public final /* synthetic */ UlY A00;
    public final /* synthetic */ ImmutableMultimap A01;
    public final /* synthetic */ String A02;

    public RunnableC0360Kbh(UlY ulY, ImmutableMultimap immutableMultimap, String str) {
        this.A00 = ulY;
        this.A01 = immutableMultimap;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A05(this.A01, this.A02);
    }
}
