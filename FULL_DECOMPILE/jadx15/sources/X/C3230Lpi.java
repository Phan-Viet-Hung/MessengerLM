package X;

import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: X.Lpi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3230Lpi extends 1NX {
    public final Vll A00;
    public final C2402LbP A01;

    public C3230Lpi(Vll vll, C2402LbP c2402LbP) {
        csz.A0o(vll);
        this.A01 = c2402LbP;
        this.A00 = vll;
    }

    public 1Jx render(2Gk r32) {
        String str;
        TcJ tcJ;
        csz.A0q(r32, 0);
        r32.A09(-614854593, 0);
        try {
            Boolean bool = (Boolean) 2Gp.A00(r32, C1629L7w.A03(r32, 63), new Object[0]);
            boolean zBooleanValue = bool.booleanValue();
            r32.A07();
            r32.A09(-614854592, 0);
            2Vu r20 = Fv5.A0H(r32, C6566NMo.A07(149));
            r32.A09(-614854591, 0);
            2np r4 = C6566NMo.A02(r32, 148);
            r32.A09(-614854590, 0);
            2np r18 = Fv3.A0Q(r32, C1629L7w.A03(this, 62));
            float fA00 = Fv8.A00(r32);
            r32.A09(-614854589, 0);
            2Vw.A00(r32, new NLV(r18, r4, r20, this, fA00, 1, zBooleanValue), new Object[]{this.A01, this.A00, Float.valueOf(fA00), bool});
            r32.A07();
            r32.A09(-614854588, 0);
            C1629L7w.A04(r32, r4, new Object[]{Unit.INSTANCE}, 61);
            20X r9 = Fv3.A0R(r32);
            1Rt r21 = 2QL.A0E(2QL.A06(r9), Fv8.A0o());
            ArrayList arrayListA0z = 001.A0z();
            for (C5046Mfx c5046Mfx : (Iterable) r20.getValue()) {
                String strA0W = 0SF.A0W("cf_burst_particle_", c5046Mfx.A07);
                2JS r15 = 2JS.A04;
                2JR r16 = 2JR.A03;
                1Rt r11 = 5H5.A00(c5046Mfx.A09, 5H5.A02(c5046Mfx.A0A, Fv4.A0N(c5046Mfx.A0B, 5H5.A06(c5046Mfx.A0D, 5H5.A05(c5046Mfx.A0C, Fv8.A0P(2QL.A0J(2QL.A06(r9), Fv7.A0w((c5046Mfx.A02 / fA00) - 20.0f), Fv7.A0w((c5046Mfx.A03 / fA00) - 20.0f)), 40.0f))))));
                ArrayList arrayListA0z2 = 001.A0z();
                TcJ tcJ2 = c5046Mfx.A0E;
                if (!(tcJ2 instanceof TcJ) || (tcJ = tcJ2) == null || (str = tcJ.A00) == null) {
                    str = "❤";
                }
                arrayListA0z2.add(new C3231Lpj(str, 40.0f));
                2IP r10 = new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, r15, r16, (5tT) null, (String) null, arrayListA0z2, false);
                AjZ.A00(r10, strA0W);
                arrayListA0z.add(r10);
            }
            return new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r32.A07();
            throw th;
        }
    }
}
