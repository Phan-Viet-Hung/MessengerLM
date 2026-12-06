package X;

import android.text.TextUtils;

/* JADX INFO: renamed from: X.Mln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5293Mln {
    public static int A00(2Gk r1, MCS mcs) {
        int iA01 = A01(r1, mcs);
        r1.A07();
        return iA01;
    }

    public static final int A01(2Gk r2, MCS mcs) {
        InterfaceC6749NTt interfaceC6749NTt = (InterfaceC6749NTt) AbstractC1601L6u.A0y(r2, AbstractC4595MVu.A01);
        if (interfaceC6749NTt == null) {
            interfaceC6749NTt = C6001MzB.A00;
        }
        r2.A08(262823281);
        try {
            return InterfaceC6749NTt.A00(r2, mcs, interfaceC6749NTt);
        } catch (Throwable th) {
            r2.A07();
            throw th;
        }
    }

    public static final C3428Lsu A02(TextUtils.TruncateAt truncateAt, 1Rt r9, 2Qs r10, MCS mcs, CharSequence charSequence, Integer num, int i, boolean z) {
        csz.A0o(num);
        csz.A0f(mcs);
        csz.A0l(r9);
        return new C3428Lsu(truncateAt, r9, r10, mcs, C6003MzD.A00, charSequence, num, i, z);
    }

    public static final C3428Lsu A03(1Rt r8, MCS mcs, CharSequence charSequence, Integer num) {
        return A02(null, r8, null, mcs, charSequence, num, Integer.MAX_VALUE, true);
    }

    public static final C3428Lsu A04(1Rt r8, CharSequence charSequence, Integer num) {
        return A02(null, r8, null, MCS.TEXT_PRIMARY, charSequence, num, Integer.MAX_VALUE, true);
    }
}
