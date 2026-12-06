package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;

/* JADX INFO: renamed from: X.Lbi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2421Lbi extends DataClassSuper {
    public long A00;
    public NotesAudienceControlType A01;
    public NotesAudienceListType A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2421Lbi) {
                C2421Lbi c2421Lbi = (C2421Lbi) obj;
                if (!csz.areEqual(this.A03, c2421Lbi.A03) || this.A00 != c2421Lbi.A00 || this.A01 != c2421Lbi.A01 || this.A02 != c2421Lbi.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, Dhl.A03(this.A00, 18k.A0A(this.A03))) + 002.A04(this.A02);
    }
}
