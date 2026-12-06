package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lhg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2732Lhg extends 1NX {
    public AbstractC4520MSx A00;
    public 6VF A01;

    public 1Jx render(2Gk r27) {
        int i;
        20X r2 = Fv3.A0S(r27, 0);
        1Rt r4 = 2QL.A04(r2);
        ArrayList arrayListA0z = 001.A0z();
        float fA00 = MUM.A00(r27) * 0.9f;
        if (345.0f <= fA00) {
            fA00 = 345.0f;
        }
        1Rt r16 = 2Jv.A02(20Y.A0f(Fv5.A0P(r2, fA00), true));
        2Qs r17 = 2Qs.A02;
        int iOrdinal = this.A01.ordinal();
        if (iOrdinal != 1) {
            i = 2132029905;
            if (iOrdinal != 0) {
                i = 2132029954;
            }
        } else {
            i = 2132029906;
            if (AbstractC4947MeH.A01(this.A00)) {
                i = 2132029907;
            }
        }
        arrayListA0z.add(8hY.A0J(r27, r16, r17, 1S9.A06(2J6.A0b(26.0f)), 2ZT.A0I(r27, i), AbstractC5346Mmq.A06(r27, MGY.A1b, null), 0, 1, -1115152, 2J6.A0b(22.0f)));
        return new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
