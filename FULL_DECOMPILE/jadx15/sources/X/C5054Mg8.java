package X;

import android.content.Context;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mg8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5054Mg8 {
    public static final C5054Mg8 A00 = new C5054Mg8();

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final C2425Lbm A00(Context context, AudienceType audienceType, NotesSettingsCreationController notesSettingsCreationController) throws 0Up {
        NotesAudienceControlType notesAudienceControlType;
        int i;
        int iA07 = 7Br.A07(audienceType, 1);
        if (iA07 == 0) {
            notesAudienceControlType = NotesAudienceControlType.PUBLIC;
        } else if (iA07 == 2) {
            notesAudienceControlType = NotesAudienceControlType.FRIENDS;
        } else if (iA07 == 1) {
            notesAudienceControlType = NotesAudienceControlType.CLOSE_FRIENDS;
        } else {
            if (iA07 != 3 && iA07 != 4) {
                throw 18k.A1A();
            }
            notesAudienceControlType = NotesAudienceControlType.CUSTOM;
        }
        NotesAudienceListType notesAudienceListTypeA05 = notesSettingsCreationController.A05(notesAudienceControlType);
        if (iA07 == 0) {
            i = 2132033287;
        } else if (iA07 == 2) {
            i = 2132033281;
        } else if (iA07 == 1) {
            i = 2132033268;
        } else {
            if (iA07 != 3 && iA07 != 4) {
                throw 18k.A1A();
            }
            i = 2132038361;
        }
        String string = context.getString(i);
        C2425Lbm c2425Lbm = new C2425Lbm();
        c2425Lbm.A00 = notesAudienceControlType;
        c2425Lbm.A01 = notesAudienceListTypeA05;
        c2425Lbm.A03 = null;
        c2425Lbm.A02 = string;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2425Lbm;
    }
}
