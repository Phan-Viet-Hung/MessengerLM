package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract /* synthetic */ class MS9 {
    public static C2425Lbm A00(NotesAudienceControlType notesAudienceControlType, NotesSettingsCreationController notesSettingsCreationController, String str) {
        NotesAudienceListType notesAudienceListTypeA05;
        List list;
        csz.A0o(notesAudienceControlType);
        csz.A0f(str);
        List listA1O = null;
        switch (notesAudienceControlType.ordinal()) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                notesAudienceListTypeA05 = notesSettingsCreationController.A05(notesAudienceControlType);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                notesAudienceListTypeA05 = NotesAudienceListType.ALLOWLIST;
                break;
            case 3:
            case 4:
            case 5:
                notesAudienceListTypeA05 = null;
                break;
            default:
                throw 18k.A1A();
        }
        if (notesAudienceControlType == NotesAudienceControlType.CUSTOM && (list = notesSettingsCreationController.A01) != null) {
            listA1O = QJb.A1O(list);
        }
        C2425Lbm c2425Lbm = new C2425Lbm();
        c2425Lbm.A00 = notesAudienceControlType;
        c2425Lbm.A01 = notesAudienceListTypeA05;
        c2425Lbm.A03 = listA1O;
        c2425Lbm.A02 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2425Lbm;
    }
}
