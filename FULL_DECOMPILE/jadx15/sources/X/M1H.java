package X;

import com.facebook.presence.note.models.NoteViewerDataModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M1H extends MIR {
    public NoteViewerDataModel A00;
    public Function1 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M1H) {
                M1H m1h = (M1H) obj;
                if (!csz.areEqual(this.A00, m1h.A00) || !csz.areEqual(this.A01, m1h.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A00) + 002.A04(this.A01);
    }
}
