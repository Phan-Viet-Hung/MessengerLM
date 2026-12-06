package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.contactinfomenu.hidecontactmenuitem.HideContactMenuItemImplementation;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRS {
    public static HideContactMenuItemImplementation A00(Context context, 0YG r3, 3FW r4, FbUserSession fbUserSession, 62T r6, MontageBucketPreview montageBucketPreview, Note note, User user, String str, int i) {
        18n.A1B(context, user, str, r3);
        csz.A0j(fbUserSession);
        HideContactMenuItemImplementation hideContactMenuItemImplementation = new HideContactMenuItemImplementation();
        hideContactMenuItemImplementation.A01 = context;
        hideContactMenuItemImplementation.A09 = user;
        hideContactMenuItemImplementation.A0A = str;
        hideContactMenuItemImplementation.A02 = r3;
        hideContactMenuItemImplementation.A00 = i;
        hideContactMenuItemImplementation.A03 = r4;
        hideContactMenuItemImplementation.A04 = fbUserSession;
        hideContactMenuItemImplementation.A08 = note;
        hideContactMenuItemImplementation.A07 = montageBucketPreview;
        hideContactMenuItemImplementation.A06 = r6;
        hideContactMenuItemImplementation.A05 = 19h.A00(116080);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return hideContactMenuItemImplementation;
    }
}
