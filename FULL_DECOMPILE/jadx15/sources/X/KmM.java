package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmM extends Vuw implements 1X5 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmM(K5Y k5y, int i) {
        super(6);
        this.$t = i;
        this.A00 = k5y;
    }

    public static K5Y A00(Object obj, Object obj2, KmM kmM) {
        csz.A0n(obj);
        csz.A0g(obj2);
        return (K5Y) kmM.A00;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        2Or r0;
        int i;
        int i2 = this.$t;
        String str = (String) obj;
        ThreadKey threadKey = (ThreadKey) obj2;
        long jA04 = 001.A04(obj3);
        JHM jhm = (JHM) obj4;
        JHI jhi = (JHI) obj5;
        JGz jGz = (JGz) obj6;
        K5Y k5yA00 = A00(str, jhm, this);
        K4u k4u = (K4u) 19I.A0F(k5yA00.A05);
        FbUserSession fbUserSession = k5yA00.A03;
        0Iz r1 = HqB.A05(fbUserSession);
        switch (i2) {
            case 0:
                r0 = 7Br.A0J(r1.A5Z(18j.A00(920)), 201);
                i = 5;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                r0 = 7Br.A0J(r1.A5Z(18j.A00(920)), 201);
                i = 5;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r0 = 7Br.A0J(r1.A5Z(18j.A00(921)), 207);
                i = 8;
                break;
            case 3:
                r0 = 7Br.A0J(r1.A5Z(18j.A00(921)), 207);
                i = 8;
                break;
            case 4:
                r0 = 7Br.A0J(r1.A5Z(18j.A00(2687)), 197);
                i = 1;
                break;
            case 5:
                r0 = 7Br.A0J(r1.A5Z(18j.A00(2688)), 198);
                i = 2;
                break;
            case 6:
                r0 = 7Br.A0J(r1.A5Z(18j.A00(2689)), 199);
                i = 3;
                break;
            case 7:
                r0 = 7Br.A0J(r1.A5Z(18j.A00(2692)), 204);
                i = 16;
                break;
            default:
                r0 = 7Br.A0J(r1.A5Z(18j.A00(2695)), 210);
                i = 11;
                break;
        }
        8kF.A00(r0, new C0608Klz(jhm, jhi, jGz, fbUserSession, threadKey, k4u, str, i, jA04));
        return Unit.INSTANCE;
    }
}
