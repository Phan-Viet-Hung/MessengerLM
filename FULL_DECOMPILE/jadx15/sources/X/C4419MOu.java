package X;

import com.google.common.base.Objects;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: X.MOu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4419MOu {
    public int A00;
    public int A01;
    public N13 A02;
    public List A03;

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C4419MOu)) {
            return false;
        }
        C4419MOu c4419MOu = (C4419MOu) obj;
        return c4419MOu.A01 == this.A01 && c4419MOu.A00 == this.A00 && c4419MOu.A02 == this.A02 && Objects.equal(c4419MOu.A03, this.A03);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A01), Integer.valueOf(this.A00), this.A02, this.A03});
    }

    public String toString() {
        return String.format(Locale.ENGLISH, 4HV.A00(1835), Arrays.copyOf(new Object[]{Integer.valueOf(this.A01), Integer.valueOf(this.A00), this.A02, this.A03}, 4));
    }
}
