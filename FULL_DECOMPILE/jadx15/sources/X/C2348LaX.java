package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.LaX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2348LaX extends V7l {
    public final int $t;

    public C2348LaX(int i) {
        this.$t = i;
    }

    public void ENQ(78v r2) {
        switch (this.$t) {
            case 0:
                csz.A0n(r2);
                r2.FWR();
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(r2);
                r2.FWR();
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(r2);
                r2.FWQ(3);
                r2.FL5();
                break;
            case 3:
                csz.A0n(r2);
                r2.FWR().FL5();
                break;
            case 4:
                csz.A0n(r2);
                r2.FWR();
                break;
            case 5:
                csz.A0n(r2);
                r2.FWQ(1);
                break;
            case 6:
                r2.FWR();
                break;
        }
    }
}
