package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.status.common.bubble.color.StatusColorPalette;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSE {
    public static final List A00(FbUserSession fbUserSession, Note note) {
        List listA02;
        csz.A0q(fbUserSession, 0);
        List list = note.A0Q;
        if (list == null) {
            List list2 = note.A0R;
            if (list2 != null) {
                ArrayList arrayListA0z = 001.A0z();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    7Bt.A1U(arrayListA0z, it);
                }
                listA02 = StatusColorPalette.A02(StatusColorPalette.A01(fbUserSession, (aaE) null, arrayListA0z, list2, false));
            }
            return null;
        }
        listA02 = StatusColorPalette.A02(list);
        if (listA02.isEmpty()) {
            return null;
        }
        return listA02;
    }
}
