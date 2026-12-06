package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmN extends Vuw implements 1X5 {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmN(FbUserSession fbUserSession, K1m k1m, int i) {
        super(6);
        this.$t = i;
        this.A01 = k1m;
        this.A00 = fbUserSession;
    }

    public static K4u A00(Object obj, Object obj2, KmN kmN) {
        csz.A0n(obj);
        csz.A0g(obj2);
        return ((K1m) kmN.A01).A02();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        long jA04;
        JHM jhm;
        JHI jhi;
        JGz jGz;
        K4u k4uA00;
        FbUserSession fbUserSession;
        2Or r0;
        int i;
        String str = (String) obj;
        ThreadKey threadKey = (ThreadKey) obj2;
        switch (this.$t) {
            case 0:
                long jA05 = 001.A04(obj3);
                JHM jhm2 = (JHM) obj4;
                A00(str, jhm2, this).A03(jhm2, (JHI) obj5, (JGz) obj6, (FbUserSession) this.A00, threadKey, str, jA05);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                jA04 = 001.A04(obj3);
                jhm = (JHM) obj4;
                jhi = (JHI) obj5;
                jGz = (JGz) obj6;
                k4uA00 = A00(str, jhm, this);
                fbUserSession = (FbUserSession) this.A00;
                r0 = 7Br.A0J(HqB.A05(fbUserSession).A5Z("messenger_wellbeing_message_block_failed"), 205);
                i = 6;
                8kF.A00(r0, new C0608Klz(jhm, jhi, jGz, fbUserSession, threadKey, k4uA00, str, i, jA04));
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                jA04 = 001.A04(obj3);
                jhm = (JHM) obj4;
                jhi = (JHI) obj5;
                jGz = (JGz) obj6;
                k4uA00 = A00(str, jhm, this);
                fbUserSession = (FbUserSession) this.A00;
                r0 = 7Br.A0J(HqB.A05(fbUserSession).A5Z("messenger_wellbeing_message_unblock_failed"), 208);
                i = 9;
                8kF.A00(r0, new C0608Klz(jhm, jhi, jGz, fbUserSession, threadKey, k4uA00, str, i, jA04));
                break;
            case 3:
                long jA06 = 001.A04(obj3);
                JHM jhm3 = (JHM) obj4;
                A00(str, jhm3, this).A04(jhm3, (JHI) obj5, (JGz) obj6, (FbUserSession) this.A00, threadKey, str, jA06);
                break;
            case 4:
                jA04 = 001.A04(obj3);
                jhm = (JHM) obj4;
                jhi = (JHI) obj5;
                jGz = (JGz) obj6;
                k4uA00 = A00(str, jhm, this);
                fbUserSession = (FbUserSession) this.A00;
                r0 = 7Br.A0J(HqB.A05(fbUserSession).A5Z(18j.A00(2693)), 206);
                i = 7;
                8kF.A00(r0, new C0608Klz(jhm, jhi, jGz, fbUserSession, threadKey, k4uA00, str, i, jA04));
                break;
            default:
                jA04 = 001.A04(obj3);
                jhm = (JHM) obj4;
                jhi = (JHI) obj5;
                jGz = (JGz) obj6;
                k4uA00 = A00(str, jhm, this);
                fbUserSession = (FbUserSession) this.A00;
                r0 = 7Br.A0J(HqB.A05(fbUserSession).A5Z(18j.A00(2694)), 209);
                i = 10;
                8kF.A00(r0, new C0608Klz(jhm, jhi, jGz, fbUserSession, threadKey, k4uA00, str, i, jA04));
                break;
        }
        return Unit.INSTANCE;
    }
}
