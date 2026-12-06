package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8R extends 1NX {
    public final List A00;
    public final boolean A01;
    public final boolean A02;
    public final FbUserSession A03;
    public final boolean A04;
    public final boolean A05;

    public L8R(FbUserSession fbUserSession, List list, boolean z, boolean z2, boolean z3, boolean z4) {
        csz.A0n(fbUserSession);
        csz.A0o(list);
        this.A03 = fbUserSession;
        this.A00 = list;
        this.A04 = z;
        this.A01 = z2;
        this.A02 = z3;
        this.A05 = z4;
    }

    public 1Jx render(2Gk r19) {
        C5480MqZ c5480MqZ;
        csz.A0q(r19, 0);
        r19.A09(-1333214789, 0);
        try {
            2Vu r4 = L75.A01(r19, 152);
            r19.A09(-1333214788, 0);
            2np r8 = L75.A00(r19, 153);
            boolean z = this.A02;
            if (z) {
                c5480MqZ = (C5480MqZ) 1DJ.A04(this.A03, 100206);
                if (c5480MqZ != null && !(!c5480MqZ.A01)) {
                    return Fv8.A0a(1Rt.A02, false);
                }
            } else {
                c5480MqZ = null;
            }
            1Rt r9 = 2QR.A06(2QR.A07(Fv7.A0W(AbstractC1600L6t.A0S()), L8U.A00(r4, c5480MqZ, this, r8, 31), 0.0f, 0.0f), L89.A00(c5480MqZ, this, r8, 54), 0.0f, 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            List list = this.A00;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((Number) r4.getValue()).intValue() >= i) {
                    arrayListA0z.add(new L8Y((String) list.get(i), this.A04, this.A01, this.A05, z));
                }
            }
            return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r19.A07();
            throw th;
        }
    }
}
