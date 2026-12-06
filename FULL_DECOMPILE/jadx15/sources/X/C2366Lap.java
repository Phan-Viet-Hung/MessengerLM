package X;

import android.graphics.Typeface;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lap, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2366Lap extends DataClassSuper {
    public int A00;
    public Typeface A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2366Lap) {
                C2366Lap c2366Lap = (C2366Lap) obj;
                if (this.A00 != c2366Lap.A00 || !csz.areEqual(this.A01, c2366Lap.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, this.A00 * 31);
    }
}
