package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* JADX INFO: renamed from: X.LsR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3399LsR extends 1NX {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public 5nA A03;
    public NTT A04;
    public EnumC4076MAw A05;
    public List A06;

    public static final int A03(int[] iArr, int i, int i2) {
        int length = iArr.length;
        if (length == 0) {
            return i2;
        }
        int i3 = 0;
        int i4 = 0;
        do {
            if (iArr[i3] > i2) {
                i4++;
            }
            i3++;
        } while (i3 < length);
        int i5 = 0;
        int i6 = 0;
        do {
            int i7 = iArr[i5];
            if (i7 <= i2) {
                i7 = 0;
            }
            i6 += i7;
            i5++;
        } while (i5 < length);
        int i8 = (i - i6) / (length - i4);
        return i8 != i2 ? A03(iArr, i, i8) : i2;
    }

    public 1Jx render(2Gk r5) {
        csz.A0q(r5, 0);
        r5.A09(511981874, 0);
        try {
            H2J h2j = (H2J) L7B.A04(r5, new Object[0], 169);
            return AbstractC1601L6u.A0Z(new 2tA(1Rt.A02, L81.A0K(h2j, this, 40)), Fv8.A1a());
        } finally {
            r5.A07();
        }
    }
}
