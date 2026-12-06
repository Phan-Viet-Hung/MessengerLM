package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.creation.engine.MsgrQuicksnapCaptureSendActionsImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlV extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlV(Object obj, Object obj2, String str, int i, boolean z) {
        super(1);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A03 = z;
        this.A02 = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4, 0Up {
        List list;
        J2D j2d;
        List list2;
        Integer num;
        switch (this.$t) {
            case 0:
                csz.A0n(obj);
                Gbs gbs = (Gbs) this.A01;
                List list3 = Gbs.A0K;
                if (!18m.A1b(gbs.A06)) {
                    ((2Vu) this.A00).A04(new FfM(obj, this.A02, 1, this.A03));
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Ojs ojs = (Ojs) obj;
                csz.A0q(ojs, 0);
                Nhc nhc = (Nhc) this.A01;
                String str = this.A02;
                boolean z = this.A03;
                if (str == null || str.length() == 0 || z) {
                    num = 0Rv.A0N;
                } else {
                    String str2 = ojs.A00;
                    if (AbstractC1599L6s.A00(384).equals(str2)) {
                        num = 0Rv.A00;
                    } else {
                        String str3 = ojs.A01;
                        if (str3 == null || str3.length() == 0 || !("DEFAULT".equals(str2) || "CLOSE_FRIENDS".equals(str2))) {
                            num = 0Rv.A0N;
                        } else {
                            num = 0Rv.A0C;
                        }
                    }
                }
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    Nhc.A12(nhc);
                } else if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        throw 18k.A1A();
                    }
                    Nhc.A0y(nhc);
                } else {
                    Nhc.A14(nhc, str);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                J2D j2d2 = ((Iqm) this.A00).A03;
                boolean z2 = j2d2 instanceof J2D;
                if (z2) {
                    list = j2d2.A08;
                } else {
                    if (!(j2d2 instanceof J2C) && !(j2d2 instanceof J2B)) {
                        throw 18k.A1A();
                    }
                    list = QJa.A00;
                }
                I0h i0h = (I0h) this.A01;
                MigColorScheme migColorSchemeA0W = ANS.A0W(i0h.A0G);
                FbUserSession fbUserSession = i0h.A02;
                HqO hqOA0G = null;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                Di1 di1 = new Di1(i0h, 104);
                HqO hqOA0G2 = HqO.A0G(i0h, 114);
                if (z2 && (j2d = j2d2) != null && (list2 = j2d.A08) != null && (!list2.isEmpty())) {
                    hqOA0G = HqO.A0G(i0h, 115);
                }
                String str4 = this.A02;
                boolean z3 = this.A03;
                boolean zA07 = I0h.A07(i0h);
                csz.A0n(list);
                csz.A0f(migColorSchemeA0W);
                Iyi iyi = new Iyi();
                iyi.A03 = list;
                iyi.A08 = z2;
                iyi.A01 = migColorSchemeA0W;
                iyi.A00 = fbUserSession;
                iyi.A04 = di1;
                iyi.A05 = hqOA0G2;
                iyi.A06 = hqOA0G;
                iyi.A02 = str4;
                iyi.A07 = z3;
                iyi.A09 = zA07;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return iyi;
            case 3:
                if (obj != null && this.A03 && !((1xf) this.A00).element) {
                    MsgrQuicksnapCaptureSendActionsImpl msgrQuicksnapCaptureSendActionsImpl = (MsgrQuicksnapCaptureSendActionsImpl) this.A01;
                    ((Riz) 19I.A0F(msgrQuicksnapCaptureSendActionsImpl.A05)).A01(msgrQuicksnapCaptureSendActionsImpl.A01).A03.A00(this.A02);
                }
                break;
            case 4:
                Emo emo = (Emo) obj;
                csz.A0n(emo);
                List<Eap> list4 = (List) this.A01;
                String str5 = this.A02;
                boolean z4 = this.A03;
                Object obj2 = this.A00;
                for (Eap eap : list4) {
                    emo.A00(0SF.A0o(str5, ":", eap.A05), css.A00(151), XYn.A01(new Ffy(4, eap, obj2, z4), 955677990));
                }
                break;
            default:
                EsQ esQ = (EsQ) obj;
                csz.A0n(esQ);
                List list5 = (List) this.A01;
                String str6 = this.A02;
                boolean z5 = this.A03;
                Object obj3 = this.A00;
                Iterator it = list5.iterator();
                while (it.hasNext()) {
                    esQ.A01(XYn.A01(new Flj(obj3, it.next(), str6, 2, z5), 882467580));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
