package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import java.util.Set;

/* JADX INFO: renamed from: X.LbS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2405LbS extends DataClassSuper {
    public MsgrQuicksnapArchive A00;
    public String A01;
    public Set A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2405LbS) {
                C2405LbS c2405LbS = (C2405LbS) obj;
                if (!csz.areEqual(this.A01, c2405LbS.A01) || !csz.areEqual(this.A00, c2405LbS.A00) || !csz.areEqual(this.A02, c2405LbS.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, ((18o.A03(this.A01) * 31) + 18l.A04(this.A00)) * 31);
    }
}
