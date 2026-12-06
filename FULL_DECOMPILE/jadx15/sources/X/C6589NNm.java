package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6589NNm extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6589NNm(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.A02 = obj4;
        this.A07 = str;
        this.A03 = obj3;
        this.A01 = obj5;
        this.A05 = str2;
        this.A04 = obj2;
        this.A00 = obj;
        this.A06 = str3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        switch (this.$t) {
            case 0:
                long jA04 = 001.A04(obj);
                K4t.A01((FbUserSession) this.A01, (InterfaceC0660KnZ) this.A00, (K4t) this.A04, (AOv) this.A02, this.A05, this.A06, this.A07, (java.util.Map) this.A03, jA04);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                EsQ esQ = (EsQ) obj;
                csz.A0n(esQ);
                Object obj2 = this.A02;
                String str2 = this.A07;
                Object obj3 = this.A03;
                esQ.A01(XYn.A01(new Fml(obj2, obj3, str2, 5), -388423543));
                esQ.A01(XYn.A01(new Fm8(this.A00, this.A04, obj3, obj2, this.A01, this.A05, this.A06, 2), 348476466));
                break;
            default:
                5aO r1 = (5aO) obj;
                20X r10 = Fv3.A0S(r1, 0);
                long jA0G = 2J6.A0G();
                1Rt r38 = 2H1.A0U(r10, 1S9.A06(jA0G));
                C3025LmP c3025LmP = (C3025LmP) this.A04;
                L9P l9p = (L9P) this.A01;
                String str3 = this.A06;
                String str4 = this.A07;
                String str5 = this.A05;
                C5331Mmb c5331Mmb = (C5331Mmb) this.A03;
                Object obj4 = this.A00;
                Object obj5 = this.A02;
                ArrayList arrayListA0z = 001.A0z();
                if (c3025LmP.A05) {
                    String strA0I = 2ZT.A0I(r1, 2132029752);
                    C4431MPg c4431MPg = c3025LmP.A02;
                    if (c4431MPg == null || (str = c4431MPg.A04) == null) {
                        str = "";
                    }
                    MGY mgy = MGY.A07;
                    arrayListA0z.add(new C3490Ltu(null, ANS.A0P(r10, jA0G), l9p, null, mgy, mgy, mgy, mgy, MGT.A0l, MGW.A2D, C6050Mzy.A0G, C6050Mzy.A0H, null, null, strA0I, str, null, C6570NMs.A00(l9p, c3025LmP, 146), null, null, 6, true));
                }
                arrayListA0z.add(new C3287Lqd(2ZT.A0I(r1, 2132029747), str3, L7M.A00(obj4, c3025LmP, obj5, l9p, 49)));
                arrayListA0z.add(new C3287Lqd(2ZT.A0I(r1, 2132029754), 0SF.A0b(str4, str5), L7M.A00(obj4, c3025LmP, c5331Mmb, l9p, 50)));
                arrayListA0z.add(new C3287Lqd(2ZT.A0I(r1, 2132024089), c5331Mmb.A07, C6570NMs.A00(l9p, c3025LmP, 147)));
                return new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        return Unit.INSTANCE;
    }
}
