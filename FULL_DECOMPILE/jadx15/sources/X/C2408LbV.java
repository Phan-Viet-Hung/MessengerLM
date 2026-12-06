package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.presence.note.presentation.models.NotePresentation;
import java.util.List;

/* JADX INFO: renamed from: X.LbV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2408LbV extends DataClassSuper {
    public long A00;
    public NotePresentation A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2408LbV) {
                C2408LbV c2408LbV = (C2408LbV) obj;
                if (this.A00 != c2408LbV.A00 || !csz.areEqual(this.A01, c2408LbV.A01) || !csz.areEqual(this.A02, c2408LbV.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A01, 7Bt.A04(this.A00)));
    }
}
