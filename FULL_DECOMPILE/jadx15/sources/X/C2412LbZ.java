package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.ui.media.attachments.model.MediaResource;

/* JADX INFO: renamed from: X.LbZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2412LbZ extends DataClassSuper {
    public MediaResource A00;
    public String A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2412LbZ) {
                C2412LbZ c2412LbZ = (C2412LbZ) obj;
                if (!csz.areEqual(this.A00, c2412LbZ.A00) || !csz.areEqual(this.A01, c2412LbZ.A01) || this.A02 != c2412LbZ.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, (18k.A07(this.A00) + 18o.A03(this.A01)) * 31);
    }
}
