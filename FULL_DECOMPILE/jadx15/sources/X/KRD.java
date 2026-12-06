package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.user.model.UserKey;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRD implements Hm0 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public KRD(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public final void ESy(boolean z) {
        2Vu r4;
        Object obj;
        switch (this.$t) {
            case 0:
                ((ItE) this.A01).A01.A00((IpS) this.A00);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                ((fum) this.A01).invoke(this.A00, Boolean.valueOf(z));
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r4 = (2Vu) this.A00;
                HashSet hashSetA1G = QJb.A1G((Iterable) r4.getValue());
                UserKey userKey = (UserKey) this.A01;
                boolean zContains = hashSetA1G.contains(userKey.id);
                String str = userKey.id;
                if (!zContains) {
                    hashSetA1G.add(str);
                    obj = hashSetA1G;
                } else {
                    hashSetA1G.remove(str);
                    obj = hashSetA1G;
                }
                break;
            case 3:
                ((Qqn) this.A01).A09.invoke(this.A00);
                return;
            default:
                r4 = (2Vu) this.A01;
                obj = ((GCi) this.A00).A02;
                break;
        }
        r4.A02(obj);
    }
}
