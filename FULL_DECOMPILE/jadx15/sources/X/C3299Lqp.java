package X;

import java.util.List;

/* JADX INFO: renamed from: X.Lqp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3299Lqp extends 1NX {
    public static final long A03 = 2J6.A07();
    public 1Rt A00;
    public C6403NEb A01;
    public List A02;

    public 1Jx render(2Gk r5) {
        csz.A0q(r5, 0);
        boolean zA03 = AbstractC5253Mkf.A03(r5);
        r5.A09(1817454822, 0);
        try {
            List listA15 = Fv6.A15(r5, C6565NMn.A00(this, 50, zA03), new Object[]{this.A02, Boolean.valueOf(zA03)});
            if (listA15.isEmpty()) {
                return null;
            }
            return AP1.A02(r5, this.A00, C6615NOm.A04(listA15, this, 144), AbstractC1600L6t.A0D());
        } catch (Throwable th) {
            r5.A07();
            throw th;
        }
    }
}
