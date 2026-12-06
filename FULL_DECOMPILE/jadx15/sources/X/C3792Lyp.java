package X;

import com.facebook.litho.annotations.Comparable;

/* JADX INFO: renamed from: X.Lyp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3792Lyp extends 2vS {

    @Comparable(type = 3)
    public boolean A00;

    @Comparable(type = 3)
    public boolean A01;

    public void A01(2of r3) {
        1OM r1;
        boolean z;
        int i = r3.A00;
        if (i == 0) {
            r1 = new 1OM();
            ((54R) r1).A00 = Boolean.valueOf(this.A00);
            z = true;
        } else {
            if (i != 1) {
                return;
            }
            r1 = new 1OM();
            ((54R) r1).A00 = Boolean.valueOf(this.A00);
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        ((54R) r1).A00 = boolValueOf;
        this.A00 = boolValueOf.booleanValue();
    }
}
