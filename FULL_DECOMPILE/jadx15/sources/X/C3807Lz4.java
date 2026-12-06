package X;

import android.view.animation.Interpolator;
import com.facebook.litho.annotations.Comparable;

/* JADX INFO: renamed from: X.Lz4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3807Lz4 extends 2vS implements 4uf {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 3)
    public boolean A01;

    @Comparable(type = 3)
    public boolean A02;

    @Comparable(type = 3)
    public boolean A03;

    @Comparable(type = 13)
    public final Boolean A04;

    @Comparable(type = 13)
    public final Boolean A05;

    public void A01(2of r2) {
        if (ACQ(r2) != null) {
            throw new UnsupportedOperationException();
        }
    }

    public 1QY ACQ(2of r10) {
        int i;
        Object[] objArr = r10.A01;
        int i2 = r10.A00;
        if (i2 != Integer.MIN_VALUE) {
            if (i2 == -2147483647) {
                i = objArr[0];
            } else {
                if (i2 == 0) {
                    this.A03 = 18o.A0i(objArr, 0);
                    return null;
                }
                if (i2 == 1) {
                    i = 0;
                    this.A02 = true;
                    this.A01 = true;
                } else {
                    if (i2 == 2) {
                        this.A02 = false;
                        return null;
                    }
                    if (i2 == 3) {
                        Interpolator interpolator = 1QY.A00;
                        2mE r4 = new 2mE(300.0d, 35.0d);
                        2mN r3 = 1QY.A07("continue_transition_key");
                        61W r2 = 2ae.A09;
                        r3.A04(r2);
                        ((3DM) r3).A02 = r4;
                        r3.A01(150.0f);
                        r3.A02(150.0f);
                        2mN r1 = 1QY.A07("quit_transition_key");
                        r1.A04(r2);
                        ((3DM) r1).A02 = r4;
                        r1.A01(850.0f);
                        r1.A02(850.0f);
                        1Qc r5 = AbstractC1601L6u.A0Q(r3, r1);
                        this.A02 = true;
                        this.A01 = true;
                        this.A00 = 0;
                        return r5;
                    }
                    if (i2 == 4) {
                        2mN r6 = 1QY.A07("game_icon_transition_key");
                        r6.A04(2ae.A00);
                        ((3DM) r6).A02 = new 2mE(300.0d, 35.0d);
                        this.A02 = false;
                        return r6;
                    }
                }
            }
            this.A00 = 001.A00(i);
            return null;
        }
        this.A01 = 18o.A0i(objArr, 0);
        return null;
    }
}
