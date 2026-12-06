package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;

/* JADX INFO: renamed from: X.MRt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4493MRt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MHY A00(NotesAudienceControlType notesAudienceControlType) throws 0Up {
        switch (4HW.A03(notesAudienceControlType)) {
            case 0:
                return MHY.FRIENDS;
            case TonePalette.NEUTRAL /* 1 */:
                return MHY.FRIENDS_AND_CONNECTIONS;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
                return MHY.CUSTOM;
            case 4:
                return MHY.PUBLIC;
            case 5:
                return MHY.CLOSE_FRIENDS;
            default:
                throw 18k.A1A();
        }
    }
}
