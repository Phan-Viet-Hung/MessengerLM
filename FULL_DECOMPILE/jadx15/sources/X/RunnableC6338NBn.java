package X;

/* JADX INFO: renamed from: X.NBn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6338NBn implements Runnable {
    public static final String __redex_internal_original_name = "FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$4$1";
    public final /* synthetic */ 2lT A00;
    public final /* synthetic */ 7Gy A01;
    public final /* synthetic */ L9j A02;
    public final /* synthetic */ 0Jy A03;
    public final /* synthetic */ boolean A04;

    public RunnableC6338NBn(2lT r1, 7Gy r2, L9j l9j, 0Jy r4, boolean z) {
        this.A04 = z;
        this.A00 = r1;
        this.A02 = l9j;
        this.A03 = r4;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A04;
        String strA00 = 18j.A00(13);
        if (z) {
            0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=chained_launch_check");
        }
        2lT r9 = this.A00;
        5KX r2 = r9.A04;
        if (r2.E4M()) {
            if (z) {
                0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=chained_launch_accepted");
            }
            L9j l9j = this.A02;
            l9j.A0L = new NPP(5, this.A03, l9j, r9, this.A01);
            if (z) {
                0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=chained_show_requested");
            }
            r2.FtW(l9j, 0Rv.A0j, L9j.__redex_internal_original_name);
            if (!z) {
                return;
            } else {
                0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=chained_show_returned");
            }
        } else if (!z) {
            return;
        }
        0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=chained_launch_check_finished");
    }
}
