package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;

/* JADX INFO: renamed from: X.Lbj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2422Lbj extends DataClassSuper {
    public int A00;
    public NotesAudienceControlType A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2422Lbj) {
                C2422Lbj c2422Lbj = (C2422Lbj) obj;
                if (this.A01 != c2422Lbj.A01 || !csz.areEqual(this.A02, c2422Lbj.A02) || !csz.areEqual(this.A03, c2422Lbj.A03) || this.A00 != c2422Lbj.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A03, 002.A06(this.A02, 002.A04(this.A01) * 31)) + this.A00;
    }
}
