package X;

import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContext;
import java.util.BitSet;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lmz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3061Lmz extends 1NX {
    public int A00;
    public int A01;
    public Drawable A02;
    public 1Rt A03;
    public String A04;
    public List A05;
    public boolean A06;

    public 1Jx render(2Gk r9) {
        csz.A0q(r9, 0);
        2Qr r1 = new 2Qr(2Qp.A0i);
        Drawable drawable = this.A02;
        if (drawable == null) {
            drawable = null;
        }
        r1.A06(drawable);
        2Qp r4 = AbstractC1601L6u.A0L(2Qt.A01, r1);
        1PS r6 = r9.A0D;
        C3750Ly9 c3750Ly9 = new C3750Ly9();
        Lf1 lf1 = new Lf1(c3750Ly9, r6, 0);
        lf1.A03 = new String[]{"fadeTransitionMs", "photoTransitionMs"};
        BitSet bitSetA0y = Fv3.A0y(2);
        lf1.A02 = bitSetA0y;
        lf1.A00 = c3750Ly9;
        lf1.A01 = r6;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3750Ly9.A00 = this.A00;
        bitSetA0y.set(0);
        c3750Ly9.A01 = this.A01;
        bitSetA0y.set(1);
        c3750Ly9.A05 = this.A06;
        List list = this.A05;
        if (list != null) {
            if (c3750Ly9.A04.isEmpty()) {
                c3750Ly9.A04 = list;
            } else {
                c3750Ly9.A04.addAll(list);
            }
        }
        CallerContext callerContextA0A = CallerContext.A0A(this.A04);
        C3750Ly9 c3750Ly10 = lf1.A00;
        c3750Ly10.A03 = callerContextA0A;
        c3750Ly10.A02 = r4;
        2Ii.A00(lf1, this.A03);
        3DF.A05(lf1.A02, lf1.A03, 2);
        lf1.A0B();
        C3750Ly9 c3750Ly11 = lf1.A00;
        csz.A0a(c3750Ly11);
        return c3750Ly11;
    }
}
