package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;

/* JADX INFO: renamed from: X.Mdz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4929Mdz {
    public static final NotesAudienceControlType A00(7IE r0) {
        switch (r0.ordinal()) {
            case TonePalette.NEUTRAL /* 1 */:
                return NotesAudienceControlType.CLOSE_FRIENDS;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return NotesAudienceControlType.CONTACTS;
            case 3:
                return NotesAudienceControlType.CUSTOM;
            case 4:
                return NotesAudienceControlType.FRIENDS;
            case 5:
                return NotesAudienceControlType.INTERNAL;
            case 6:
                return NotesAudienceControlType.PUBLIC;
            default:
                return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final String A01(NotesAudienceControlType notesAudienceControlType) throws 0Up {
        switch (4HW.A03(notesAudienceControlType)) {
            case 0:
                return "FRIENDS";
            case TonePalette.NEUTRAL /* 1 */:
                return "CONTACTS";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "CUSTOM";
            case 3:
                return "META_INTERNAL";
            case 4:
                return "PUBLIC";
            case 5:
                return "CLOSE_FRIENDS";
            default:
                throw 18k.A1A();
        }
    }
}
