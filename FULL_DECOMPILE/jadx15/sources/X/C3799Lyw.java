package X;

import com.facebook.litho.annotations.Comparable;
import java.util.Timer;

/* JADX INFO: renamed from: X.Lyw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3799Lyw extends 2vS {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public Timer A01;

    @Comparable(type = 3)
    public boolean A02;

    public void A01(2of r4) {
        Object[] objArr = r4.A01;
        switch (r4.A00) {
            case Integer.MIN_VALUE:
                this.A02 = 18o.A0i(objArr, 0);
                break;
            case -2147483647:
                this.A00 = 001.A00(objArr[0]);
                break;
            case -2147483646:
                this.A01 = (Timer) objArr[0];
                break;
        }
    }
}
