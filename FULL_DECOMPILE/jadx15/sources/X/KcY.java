package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcY implements Runnable {
    public static final String __redex_internal_original_name = "SocialCueDismissReporter$send$1$onFailure$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ K35 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public KcY(K35 k35, String str, String str2, int i) {
        this.A01 = k35;
        this.A02 = str;
        this.A03 = str2;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K35.A00(this.A01, this.A02, this.A03, this.A00 + 1);
    }
}
