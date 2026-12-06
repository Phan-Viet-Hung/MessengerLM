package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.status.common.bubble.color.StatusColorPalette;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.MjY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5196MjY {
    public static final C5196MjY A00 = new C5196MjY();

    public static final C2518LdT A00(FbUserSession fbUserSession, Note note, Float f) {
        ArrayList arrayListA0z;
        ArrayList arrayListA0z2;
        csz.A0q(note, 0);
        List list = note.A0R;
        if (list != null) {
            arrayListA0z = 001.A0z();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC1604L6x.A1X(arrayListA0z, it);
            }
        } else {
            arrayListA0z = QJa.A00;
        }
        if (list != null) {
            arrayListA0z2 = 001.A0z();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                7Bt.A1U(arrayListA0z2, it2);
            }
        } else {
            arrayListA0z2 = QJa.A00;
        }
        boolean z = note.A0W;
        QJa qJaA01 = note.A0Q;
        if (z) {
            if (qJaA01 == null) {
                qJaA01 = QJa.A00;
            }
        } else if (qJaA01 == null) {
            qJaA01 = StatusColorPalette.A01(fbUserSession, (aaE) null, arrayListA0z2, arrayListA0z, false);
        }
        return new C2518LdT(null, null, null, f, Long.valueOf(note.A05), arrayListA0z, arrayListA0z2, qJaA01, 50, false, false, false, false, false, false, false, true, false);
    }
}
