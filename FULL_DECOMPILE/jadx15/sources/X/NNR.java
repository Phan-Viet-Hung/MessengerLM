package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNR extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNR(Object obj, Object obj2, Object obj3, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
        this.A03 = obj2;
        this.A04 = str;
        this.A02 = obj3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0Up {
        FbUserSession fbUserSession;
        Integer num;
        String str;
        String str2;
        switch (this.$t) {
            case 0:
                JEQ jeq = (JEQ) obj;
                int i = 0;
                csz.A0q(jeq, 0);
                User user = (User) this.A01;
                if (user != null) {
                    OPY opy = (OPY) this.A03;
                    if (OPY.A0S(opy, this.A04, this.A00)) {
                        int iOrdinal = jeq.ordinal();
                        if (iOrdinal == 0) {
                            fbUserSession = (FbUserSession) this.A02;
                            num = 0Rv.A0C;
                            str = null;
                            i = 1;
                        } else if (iOrdinal == 1) {
                            fbUserSession = (FbUserSession) this.A02;
                            num = 0Rv.A0C;
                            str = "continue";
                        } else if (iOrdinal == 2) {
                            fbUserSession = (FbUserSession) this.A02;
                            num = 0Rv.A0C;
                            str = "not_now";
                        } else if (iOrdinal == 3) {
                            fbUserSession = (FbUserSession) this.A02;
                            num = 0Rv.A0C;
                            str = "dismiss";
                            i = 14;
                        } else if (iOrdinal != 4) {
                            throw 18k.A1A();
                        }
                        OPY.A06(fbUserSession, opy, user, num, str, i, Integer.MIN_VALUE);
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                String strA0u = ANR.A0u(obj);
                Ncz ncz = (Ncz) this.A03;
                String str3 = this.A04;
                QJb.A0x((List) this.A01);
                Ncz.A05((ThreadKey) this.A02, ncz, str3, strA0u, this.A00);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Ftv ftv = (Ftv) obj;
                csz.A0n(ftv);
                float fG0O = EXC.A00.G0O(1Zw.A03(((18k.A02(((XeN) this.A01).A02.getValue()) - 1300.0f) - (this.A00 * 60.0f)) / 450.0f, 0.0f, 1.0f));
                float fA02 = csz.areEqual(((Dva) this.A03).A04, this.A04) ? 0.0f : 18k.A02(((Function0) this.A02).invoke());
                ftv.FeN((1.0f - fA02) * fG0O);
                ftv.FpK((ftv.Fzu(48.0f) * (1.0f - fG0O)) + (ftv.Fzu(24.0f) * fA02));
                break;
            default:
                InspirationViewModel inspirationViewModel = ((C3507LuB) this.A03).A02;
                String str4 = this.A04;
                C5160Mhz c5160Mhz = (C5160Mhz) this.A01;
                Object obj2 = this.A02;
                MBZ mbz = MBZ.CAMERA_ROLL_IMAGES;
                if (obj2 == mbz) {
                    str2 = c5160Mhz.A00 == null ? "gallery" : "image";
                } else {
                    str2 = c5160Mhz.A08;
                    if (str2 == null) {
                        str2 = "";
                    }
                }
                int i2 = this.A00;
                String str5 = obj2 == mbz ? c5160Mhz.A00 == null ? "gallery" : "image" : c5160Mhz.A06;
                String str6 = c5160Mhz.A04;
                if (str6 == null) {
                    str6 = "";
                }
                csz.A0n(str4);
                csz.A0o(str2);
                N2A n2a = new N2A();
                n2a.A02 = str4;
                n2a.A03 = str2;
                n2a.A00 = i2;
                n2a.A04 = str5;
                n2a.A01 = str6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                inspirationViewModel.A06(n2a);
                break;
        }
        return Unit.INSTANCE;
    }
}
