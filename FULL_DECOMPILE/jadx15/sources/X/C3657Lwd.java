package X;

import android.graphics.drawable.ColorDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: X.Lwd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3657Lwd extends 579 {
    public int A00;
    public 1Rt A01;
    public NTD A02;
    public MigColorScheme A03;
    public String A04;

    public 2L5 A08(2Ks r10) {
        csz.A0q(r10, 0);
        r10.A09(1179170373, 0);
        try {
            AtomicBoolean atomicBoolean = (AtomicBoolean) L75.A02(r10, new Object[0], 68);
            r10.A07();
            r10.A09(1179170374, 0);
            AtomicBoolean atomicBoolean2 = (AtomicBoolean) L75.A02(r10, new Object[0], 67);
            r10.A07();
            r10.A09(1179170375, 0);
            ColorDrawable colorDrawable = (ColorDrawable) C1617L7k.A01(r10, this, new Object[]{this.A03}, 0);
            return AbstractC1600L6t.A0Q(this.A01, new 1RY(9221401712017801216L, 9221401712017801216L), AbstractC1602L6v.A0o(r10, AbstractC1602L6v.A0p(C5872Mwv.A00, null, false), L8U.A00(colorDrawable, atomicBoolean2, this, atomicBoolean, 23)));
        } finally {
            r10.A07();
        }
    }
}
