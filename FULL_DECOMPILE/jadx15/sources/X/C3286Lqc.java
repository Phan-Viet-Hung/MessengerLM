package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lqc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3286Lqc extends 1NX {
    public EnumC4147MDq A00 = EnumC4147MDq.A03;
    public Function0 A01 = null;
    public Function0 A02 = null;

    public C3286Lqc() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r47) throws 0Up {
        1Rt r8;
        1Rt r2;
        int i;
        csz.A0q(r47, 0);
        Function0 function0 = this.A02;
        if (function0 != null) {
            r2 = 1Rt.A02;
            r8 = C6613NOk.A00(r2, function0, 159);
        } else {
            r8 = 1Rt.A02;
            r2 = r8;
        }
        Drawable drawableA0C = AbstractC1601L6u.A0C(r47, 2132542429);
        MGY mgy = MGY.A2p;
        drawableA0C.setTint(AbstractC5346Mmq.A06(r47, mgy, null));
        int iOrdinal = this.A00.ordinal();
        if (iOrdinal == 0) {
            i = 2132029460;
        } else if (iOrdinal == 1) {
            i = 2132029461;
        } else if (iOrdinal == 2) {
            i = 2132029459;
        } else {
            if (iOrdinal != 3) {
                throw 18k.A1A();
            }
            i = 2132029458;
        }
        2JS r40 = 2JS.A04;
        2JR r41 = 2JR.A03;
        long jA07 = 2J6.A07();
        1Rt r35 = 2H1.A09(Fv8.A0W(r2, 2J6.A0G(), jA07), 2J6.A0D()).A00(r8);
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new 2IP(AbstractC1602L6v.A0Z(drawableA0C, r2, 2J6.A0E()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        String strA0I = 2ZT.A0I(r47, i);
        MGV mgv = MGV.A0y;
        1Rt r15 = Fv6.A0T(r2, jA07);
        1QN r16 = 1QN.A07;
        1RT r18 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z.add(new C3489Ltt(null, null, r15, r16, null, r18, mgy, mgv, gqK, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        if (this.A01 != null) {
            String strA0I2 = 2ZT.A0I(r47, 2132029457);
            arrayListA0z.add(new C3489Ltt(null, null, 20Y.A0T(Fv3.A0U(Fv6.A0T(r2, jA07)), C6613NOk.A04(this, 158)), r16, null, r18, mgy, MGV.A0z, gqK, strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        }
        return new 2JV(r35, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r40, r41, (5tT) null, (String) null, arrayListA0z, false);
    }
}
