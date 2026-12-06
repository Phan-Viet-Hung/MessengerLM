package X;

import com.facebook.litho.annotations.Comparable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: X.Lyx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3800Lyx extends 2vS {

    @Comparable(type = 16)
    public CharSequence A00;

    @Comparable(type = 13)
    public AtomicBoolean A01;

    @Comparable(type = 13)
    public AtomicReference A02;

    public void A01(2of r5) {
        Object obj;
        Object[] objArr = r5.A01;
        int i = r5.A00;
        if (i == Integer.MIN_VALUE) {
            obj = objArr[0];
        } else if (i != 0) {
            return;
        } else {
            obj = (CharSequence) objArr[0];
        }
        this.A00 = (CharSequence) obj;
    }
}
