package X;

import com.facebook.xapp.messaging.feature.arenamarket.event.OnArenaMarketXmaInvisible;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBA implements Runnable {
    public static final String __redex_internal_original_name = "ArenaMarketXmaRefreshEventHandler$onCardInvisible$1";
    public final /* synthetic */ C5989Myq A00;
    public final /* synthetic */ OnArenaMarketXmaInvisible A01;
    public final /* synthetic */ String A02;

    public NBA(C5989Myq c5989Myq, OnArenaMarketXmaInvisible onArenaMarketXmaInvisible, String str) {
        this.A00 = c5989Myq;
        this.A02 = str;
        this.A01 = onArenaMarketXmaInvisible;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5989Myq c5989Myq = this.A00;
        java.util.Map map = c5989Myq.A08;
        String str = this.A02;
        MYS mys = (MYS) map.get(str);
        if (mys == null || !mys.A02.equals(this.A01.A01)) {
            return;
        }
        map.remove(str);
        mys.A01.A01(false);
        if (map.isEmpty()) {
            C5989Myq.A04(c5989Myq);
        }
    }
}
