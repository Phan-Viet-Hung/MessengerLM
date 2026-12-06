package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.Lba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2413Lba extends DataClassSuper {
    public int A00;
    public int A01;
    public List A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2413Lba) {
                C2413Lba c2413Lba = (C2413Lba) obj;
                if (this.A00 != c2413Lba.A00 || !csz.areEqual(this.A02, c2413Lba.A02) || !csz.areEqual(this.A03, c2413Lba.A03) || this.A01 != c2413Lba.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A03, 002.A05(this.A02, this.A00 * 31)) + this.A01;
    }
}
