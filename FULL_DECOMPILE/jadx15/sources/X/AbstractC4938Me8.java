package X;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Me8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4938Me8 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final 1Jx A00(1Jx r21, 65P r22, EnumC4121MCq enumC4121MCq, C5288MlZ c5288MlZ, C4985Meu c4985Meu, Integer num, String str, Function1 function1, long j, boolean z) throws 0Up {
        C5288MlZ c5288MlZ2;
        Function1 c6606NOd;
        String str2;
        if (z && c5288MlZ.A02 == 0Rv.A0N) {
            Integer num2 = 0Rv.A00;
            C4360MMm c4360MMm = c5288MlZ.A00;
            Integer num3 = c5288MlZ.A01;
            java.util.Map map = c5288MlZ.A04;
            java.util.Map map2 = c5288MlZ.A03;
            c5288MlZ2 = new C5288MlZ();
            c5288MlZ2.A00 = c4360MMm;
            c5288MlZ2.A01 = num3;
            c5288MlZ2.A04 = map;
            c5288MlZ2.A03 = map2;
            c5288MlZ2.A02 = num2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c5288MlZ2 = c5288MlZ;
        }
        Integer num4 = 0Rv.A00;
        C4360MMm c4360MMm2 = c5288MlZ2.A00;
        Integer num5 = c5288MlZ2.A01;
        java.util.Map map3 = c5288MlZ2.A04;
        java.util.Map map4 = c5288MlZ2.A03;
        C5288MlZ c5288MlZ3 = new C5288MlZ();
        c5288MlZ3.A00 = c4360MMm2;
        c5288MlZ3.A01 = num5;
        c5288MlZ3.A04 = map3;
        c5288MlZ3.A03 = map4;
        c5288MlZ3.A02 = num4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C6615NOm c6615NOmA04 = C6615NOm.A04(c5288MlZ2, function1, 27);
        1PS r1 = r22.BMg();
        Context context = r1.A0B;
        if (r1.A0J(AbstractC4596MVv.A01) != null) {
            c6606NOd = L89.A00(context, c5288MlZ3, c6615NOmA04, 71);
        } else {
            AbstractC1601L6u.A0y(r22, AbstractC4596MVv.A00);
            c6606NOd = new C6606NOd(context, enumC4121MCq, c5288MlZ3, c6615NOmA04);
        }
        C5087Mgl c5087Mgl = new C5087Mgl(str, null, new C6604NOb(c6606NOd));
        C5621Msr c5621Msr = new C5621Msr(j);
        C5208Mjk c5208Mjk = new C5208Mjk(EnumC4092MBm.NON_MEDIA);
        if (!c4985Meu.equals(C4985Meu.A00)) {
            throw 18k.A1A();
        }
        C5623Mst c5623Mst = C5623Mst.A00;
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            num4 = iIntValue != 1 ? 0Rv.A0C : 0Rv.A01;
        }
        1Jx r2 = AbstractC4864Mcv.A00(null, c5208Mjk, c5087Mgl, c5621Msr, new C5022MfV(c5623Mst, num4), r21, r22, "android.widget.Button", QJa.A00, null, z);
        C4360MMm c4360MMm3 = c5288MlZ.A00;
        if (c4360MMm3 == null || (str2 = c4360MMm3.A00.componentId) == null) {
            return r2;
        }
        2Ib r0 = Fv4.A0Y(r2, r22.BMg());
        r0.A1q(str2);
        return r0.A23();
    }

    public static final 9A6 A01(65P r3, int i, long j) {
        csz.A0n(r3);
        9A6 r2 = Fv6.A0j();
        r2.setColor(i);
        r2.setCornerRadius(AbstractC1600L6t.A08(r3.Ctt(), 1, j));
        return r2;
    }
}
