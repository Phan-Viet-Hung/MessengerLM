package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.plugins.core.mesetting.ChatHeadsMeSetting;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Km5 extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Km5(int i, Object obj, Object obj2, Object obj3) {
        super(2);
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                long jA04 = 001.A04(obj);
                ChatHeadsMeSetting.A00((FbUserSession) this.A00, true, false, ChatHeadsMeSetting.A01());
                5jn r1 = 19I.A0B(((Jtz) this.A01).A01);
                r1.FOv(2Kp.A0H, jA04);
                r1.commit();
                ((InterfaceC0677Knq) this.A02).G4Y();
                break;
            case TonePalette.NEUTRAL /* 1 */:
                long jA05 = 001.A04(obj);
                Jov jov = (Jov) this.A02;
                62r r0 = (62r) 19I.A0F(jov.A05);
                ThreadKey threadKey = (ThreadKey) this.A01;
                r0.A05(threadKey, jA05);
                ((62r) 19I.A0F(jov.A05)).A02(threadKey);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                19I.A0H(jov.A0D);
                if (18k.A1Y(18l.A0M(fbUserSession), 72341079059800010L)) {
                    ((Jt1) 19I.A0F(jov.A0E)).A01(threadKey, (String) null, 32L, false);
                }
                jov.A0I.A01.A1q();
                break;
            default:
                8em r7 = (8em) obj;
                Ioh ioh = (Ioh) obj2;
                csz.A0n(r7);
                csz.A0o(ioh);
                Ivc ivc = (Ivc) this.A02;
                1PS r6 = (1PS) this.A00;
                5zU r10 = (5zU) this.A01;
                MigColorScheme migColorScheme = ivc.A01;
                5RA r2 = (5RA) 195.A02(32869);
                String str = ioh.A01;
                99n r3 = new 99n(new PicSquare(new PicSquareUrlWithSize(r2.A00(), ioh.A02), (PicSquareUrlWithSize) null, (PicSquareUrlWithSize) null), 2ZT.A0I(r7, 2132030929), 2);
                96a r4 = 96a.A00(new KR3(r6, r7, ioh, ivc, r10), migColorScheme, 2ZT.A0I(r7, 2132030927), 2ZT.A0J(r7, str, 2132030927));
                98x r5 = Fv3.A0g();
                r5.A04(str);
                r5.A04 = r3;
                HqA.A1I(r5, r4);
                r5.A02(migColorScheme);
                return HqA.A0O(1Rt.A02, r5.A00());
        }
        return Unit.INSTANCE;
    }
}
