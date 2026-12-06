package X;

import com.meta.arenafoa.market.models.ArenaMarket;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPJ {
    public ArenaMarket A00;
    public List A01;
    public List A02;
    public java.util.Map A03;
    public java.util.Map A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPJ) {
                MPJ mpj = (MPJ) obj;
                if (!csz.areEqual(this.A00, mpj.A00) || !csz.areEqual(this.A01, mpj.A01) || !csz.areEqual(this.A04, mpj.A04) || !csz.areEqual(this.A03, mpj.A03) || !csz.areEqual(this.A02, mpj.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A03, 002.A05(this.A04, 002.A05(this.A01, 18k.A07(this.A00)))));
    }

    public String toString() {
        ArenaMarket arenaMarket = this.A00;
        List list = this.A01;
        java.util.Map map = this.A04;
        java.util.Map map2 = this.A03;
        List list2 = this.A02;
        StringBuilder sbA0t = 001.A0t(arenaMarket, "ArenaMarketDetailData(market=");
        sbA0t.append(", outcomes=");
        sbA0t.append(list);
        sbA0t.append(", outcomeEvents=");
        sbA0t.append(map);
        sbA0t.append(", friendsByOutcome=");
        sbA0t.append(map2);
        return 18n.A0U(list2, ", takes=", sbA0t);
    }
}
