package X;

import android.text.TextUtils;

/* JADX INFO: renamed from: X.LhZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2725LhZ extends 1NX {
    public 1Rt A00;
    public MPA A01;

    public 1Jx render(2Gk r29) {
        int i;
        Object[] objArr;
        csz.A0q(r29, 0);
        Uvi uviA03 = Uvi.A03();
        MPA mpa = this.A01;
        String strA05 = uviA03.A05(mpa.A03);
        Integer num = mpa.A00;
        if (num != null) {
            Integer num2 = mpa.A02;
            if (num2 != null) {
                i = 2132029791;
                objArr = new Object[]{strA05, num, num2};
            } else {
                i = 2132029790;
                objArr = new Object[]{strA05, num};
            }
            strA05 = 2ZT.A0K(r29, objArr, i);
        }
        csz.A0p(strA05);
        MGV mgv = MGV.A05;
        return new C3489Ltt(TextUtils.TruncateAt.END, null, this.A00, 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, GqK.A00, strA05, null, null, null, null, null, 2, 0, 0, false, false, false, false);
    }
}
