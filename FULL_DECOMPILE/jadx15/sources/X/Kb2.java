package X;

import com.facebook.user.model.UserKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kb2 implements Runnable {
    public static final String __redex_internal_original_name = "ThreadPresenceHandler$scheduleTypingExpiry$runnable$1";
    public final /* synthetic */ 7nO A00;
    public final /* synthetic */ UserKey A01;

    public Kb2(7nO r1, UserKey userKey) {
        this.A00 = r1;
        this.A01 = userKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ADO ado;
        7nO r1 = this.A00;
        java.util.Map map = r1.A08;
        UserKey userKey = this.A01;
        map.remove(userKey);
        if (r1.A07.remove(userKey) == null || (ado = r1.A01) == null) {
            return;
        }
        ado.F7e(4Xh.A08, userKey);
    }
}
