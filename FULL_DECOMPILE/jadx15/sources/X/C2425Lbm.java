package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import java.util.List;

/* JADX INFO: renamed from: X.Lbm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2425Lbm extends DataClassSuper {
    public NotesAudienceControlType A00;
    public NotesAudienceListType A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2425Lbm) {
                C2425Lbm c2425Lbm = (C2425Lbm) obj;
                if (this.A00 != c2425Lbm.A00 || this.A01 != c2425Lbm.A01 || !csz.areEqual(this.A03, c2425Lbm.A03) || !csz.areEqual(this.A02, c2425Lbm.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A02, (((18k.A07(this.A00) + 002.A04(this.A01)) * 31) + 18l.A04(this.A03)) * 31);
    }
}
