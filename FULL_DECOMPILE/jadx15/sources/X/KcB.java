package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcB implements Runnable {
    public static final String __redex_internal_original_name = "NotificationMessagesManageMenuController$routeManageMenuByTosStatus$2";
    public final /* synthetic */ Jrl A00;
    public final /* synthetic */ 9pT A01;
    public final /* synthetic */ 7gv A02;
    public final /* synthetic */ String A03;

    public KcB(Jrl jrl, 9pT r2, 7gv r3, String str) {
        this.A02 = r3;
        this.A03 = str;
        this.A01 = r2;
        this.A00 = jrl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        7gv r3 = this.A02;
        String str = this.A03;
        7gv.A00(this.A00, this.A01, r3, str);
    }
}
