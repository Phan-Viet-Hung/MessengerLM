package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.threading.search.data.SearchResultItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmD extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmD(int i, Object obj, Object obj2, boolean z) {
        super(2);
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = z;
    }

    public static Iz7 A00(Object obj, KmD kmD) {
        IpJ ipJ = (IpJ) obj;
        csz.A0o(ipJ);
        Ivi ivi = (Ivi) kmD.A01;
        return new Iz7(ivi.A00, ipJ, ivi.A03, (List) kmD.A00, (Function0) ivi.A05.invoke(ipJ), kmD.A02);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                1xS r11 = (1xS) obj2;
                csz.A0o(r11);
                Iv0 iv0 = (Iv0) this.A01;
                FbUserSession fbUserSession = iv0.A01;
                1Rt r7 = Fv7.A0W(1Rt.A02);
                MigColorScheme migColorScheme = iv0.A03;
                int i = r11.A00;
                Iq6 iq6 = (Iq6) r11.A01;
                boolean z = this.A02;
                boolean z2 = iq6.A02;
                fum fumVar = (fum) this.A00;
                csz.A0n(fbUserSession);
                csz.A0f(migColorScheme);
                csz.A0k(fumVar);
                Iwf iwf = new Iwf();
                iwf.A01 = fbUserSession;
                iwf.A02 = r7;
                iwf.A04 = migColorScheme;
                iwf.A00 = i;
                iwf.A03 = iq6;
                iwf.A07 = z;
                iwf.A06 = z2;
                iwf.A05 = fumVar;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return iwf;
            case TonePalette.NEUTRAL /* 1 */:
                return A00(obj2, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return A00(obj2, this);
            case 3:
                return A00(obj2, this);
            case 4:
                1xS r12 = (1xS) obj2;
                csz.A0o(r12);
                int i2 = r12.A00;
                SearchResultItem searchResultItem = (SearchResultItem) r12.A01;
                Iwg iwg = (Iwg) this.A01;
                MigColorScheme migColorScheme2 = iwg.A03;
                Function0 function0 = (Function0) iwg.A06.invoke(searchResultItem);
                Function0 function1 = (Function0) iwg.A07.invoke(searchResultItem, Integer.valueOf(i2));
                List list = (List) this.A00;
                boolean z3 = this.A02;
                18n.A1B(list, searchResultItem, migColorScheme2, function0);
                IyA iyA = new IyA();
                iyA.A02 = list;
                iyA.A00 = searchResultItem;
                iyA.A01 = migColorScheme2;
                iyA.A03 = function0;
                iyA.A04 = function1;
                iyA.A05 = z3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return iyA;
            default:
                boolean zA1V = 001.A1V(obj);
                boolean zA1V2 = 001.A1V(obj2);
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                1qo r4 = (1qo) this.A01;
                boolean z4 = this.A02;
                boolean zA1U = 18m.A1U(fbUserSession2, r4);
                if (z4) {
                    zA1U = false;
                    if (!18k.A1Y(1B2.A06(), 72341439842099871L)) {
                        zA1U = JxX.A01(fbUserSession2, r4, zA1V, zA1V2);
                    }
                }
                return Boolean.valueOf(zA1U);
        }
    }
}
