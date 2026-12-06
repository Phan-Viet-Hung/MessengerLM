package X;

import com.facebook.xapp.messaging.feature.arenamarket.event.OnArenaMarketXmaVisible;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBU implements Runnable {
    public static final String __redex_internal_original_name = "ArenaMarketXmaRefreshEventHandler$onCardVisible$1";
    public final /* synthetic */ C5989Myq A00;
    public final /* synthetic */ C2553Lec A01;
    public final /* synthetic */ OnArenaMarketXmaVisible A02;
    public final /* synthetic */ String A03;

    public NBU(C5989Myq c5989Myq, C2553Lec c2553Lec, OnArenaMarketXmaVisible onArenaMarketXmaVisible, String str) {
        this.A00 = c5989Myq;
        this.A03 = str;
        this.A02 = onArenaMarketXmaVisible;
        this.A01 = c2553Lec;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028 A[DONT_INVERT] */
    @Override // java.lang.Runnable
    public final void run() {
        C2553Lec c2553Lec;
        C5989Myq c5989Myq = this.A00;
        java.util.Map map = c5989Myq.A08;
        String str = this.A03;
        MYS mys = (MYS) map.get(str);
        if (mys == null) {
            String str2 = this.A02.A01;
            c2553Lec = this.A01;
            if (c2553Lec == null) {
                if (mys != null) {
                    c2553Lec = mys.A00;
                } else {
                    c2553Lec = null;
                }
            }
            mys = new MYS(c5989Myq, c2553Lec, str2);
            map.put(str, mys);
        } else if (mys.A02.equals(this.A02.A01)) {
            C2553Lec c2553Lec2 = this.A01;
            if (c2553Lec2 != null) {
                mys.A00 = c2553Lec2;
            }
        } else {
            mys.A01.A01(false);
            String str3 = this.A02.A01;
            c2553Lec = this.A01;
            if (c2553Lec == null) {
                if (mys != null) {
                    c2553Lec = mys.A00;
                } else {
                    c2553Lec = null;
                }
            }
            mys = new MYS(c5989Myq, c2553Lec, str3);
            map.put(str, mys);
        }
        C5080Mgd c5080Mgd = mys.A01;
        boolean zA1T = 001.A1T(c5080Mgd.A00);
        c5080Mgd.A01(c5989Myq.A02);
        if (!zA1T && c5989Myq.A02 && c5989Myq.A00 == 0) {
            C5989Myq.A01(mys, c5989Myq, str);
        }
        C5989Myq.A03(c5989Myq);
    }
}
