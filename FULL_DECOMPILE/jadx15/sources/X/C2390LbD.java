package X;

import android.net.Uri;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LbD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2390LbD extends DataClassSuper {
    public Uri A00;
    public C2437Lby A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2390LbD) {
                C2390LbD c2390LbD = (C2390LbD) obj;
                if (!csz.areEqual(this.A01, c2390LbD.A01) || !csz.areEqual(this.A00, c2390LbD.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A07(this.A01));
    }
}
