package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Mdq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4921Mdq {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final 1Jx A00(65P r11, Vll vll, MigColorScheme migColorScheme, float f, int i, boolean z, boolean z2) throws 0Up {
        String str;
        if (vll instanceof TcJ) {
            str = ((TcJ) vll).A00;
        } else {
            if (!csz.areEqual(vll, V9J.A00)) {
                if (vll != null) {
                    throw 18k.A1A();
                }
                2JS r6 = 2JS.A04;
                2JR r7 = 2JR.A03;
                1Rt r2 = 20Y.A0S(2QL.A0C(Fv4.A0S(1Rt.A02, 2J6.A0A()), Fv7.A0x(i)), "close_friends_feed_footer_heart_glyph");
                ArrayList arrayListA0z = 001.A0z();
                2KG r1 = 2KB.A04(r11.BMg());
                r1.A25(z ? 2132476488 : 2132476468);
                r1.A23(migColorScheme.FZ9(z2 ? 3oJ.A00(migColorScheme) : 2HT.A0G));
                r1.A0f(24.0f);
                r1.A0S(24.0f);
                Fv7.A1H(r1, arrayListA0z);
                return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, r6, r7, (5tT) null, (String) null, arrayListA0z, false);
            }
            str = "❤";
        }
        return new C3231Lpj(str, f);
    }
}
