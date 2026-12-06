package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.model.Community;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Km2 extends Vuw implements fum {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Km2(int i) {
        super(2);
        this.$t = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                ((Number) obj2).intValue();
                return HqK.A06(13);
            case TonePalette.NEUTRAL /* 1 */:
                Community community = (Community) obj;
                Io8 io8 = (Io8) obj2;
                csz.A0n(community);
                String str = community.A0c;
                csz.A0a(str);
                csz.A0p(io8);
                boolean z = community.A0h;
                Ipd ipd = new Ipd();
                ipd.A01 = str;
                ipd.A00 = io8;
                ipd.A02 = z;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ipd;
            default:
                return null;
        }
    }
}
