package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.montage.model.MontageBucketPreview;

/* JADX INFO: renamed from: X.Lb4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2381Lb4 extends DataClassSuper {
    public long A00;
    public MontageBucketPreview A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2381Lb4) {
                C2381Lb4 c2381Lb4 = (C2381Lb4) obj;
                if (this.A00 != c2381Lb4.A00 || !csz.areEqual(this.A01, c2381Lb4.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 7Bt.A04(this.A00));
    }
}
