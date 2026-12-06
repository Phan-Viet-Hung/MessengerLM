package X;

import android.content.Intent;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LHq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1838LHq extends MQS {
    public ArrayList A00;

    public static void A04(MXW mxw, LHp lHp) {
        Intent intent = new Intent();
        intent.putExtra("count", lHp.A05().A00());
        intent.putExtra("is-attempting-to-select", lHp.A0I);
        intent.putExtra("is_create", lHp.A0K);
        mxw.A01.A09();
        mxw.A00.AqX(intent);
    }

    @Override // X.MQS
    public C1811LGd A0C(1PS r7) {
        C1811LGd c1811LGd = new C1811LGd(r7);
        c1811LGd.A03 = EnumC4140MDj.A02;
        Integer num = 0Rv.A00;
        c1811LGd.A07 = num;
        c1811LGd.A01 = EnumC4145MDo.A03;
        c1811LGd.A02 = EnumC4152MDv.A0D;
        LGK lgk = new LGK(r7);
        lgk.A0V(2132023773);
        lgk.A07 = ANR.A0T(new NOZ(r7));
        lgk.A04 = MDy.A02;
        lgk.A06 = EnumC4139MDi.A02;
        C4279MJc c4279MJc = new C4279MJc();
        c4279MJc.A00 = lgk;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1811LGd.A04 = c4279MJc;
        1PW r2 = ((LH3) c1811LGd).A03;
        String strA0A = r2.A0A(2132023774);
        if (strA0A != null) {
            LI5 li5 = new LI5();
            li5.A02 = strA0A;
            li5.A03 = true;
            c1811LGd.A06 = li5;
        }
        c1811LGd.A07 = num;
        String strA0A2 = r2.A0A(2132023772);
        if (strA0A2 != null) {
            LI4 li4 = new LI4();
            li4.A02 = strA0A2;
            li4.A03 = true;
            c1811LGd.A05 = li4;
        }
        return c1811LGd;
    }

    @Override // X.MQS
    public final void A0D(C5172MiB c5172MiB) {
        super.A0D(c5172MiB);
        this.A00 = c5172MiB.A02();
    }
}
