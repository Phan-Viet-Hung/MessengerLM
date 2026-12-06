package X;

import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteMentionEntry;
import com.facebook.presence.note.models.shared.MentionData;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.MiT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5184MiT {
    public static final StatusElementModel.StatusActivityElementModel A00(Note note) {
        String str = note.A0M;
        String strA02 = A02(note, StatusElementType.ACTIVITY);
        List<NoteMentionEntry> list = note.A0P;
        ArrayList arrayListA0z = 001.A0z();
        for (NoteMentionEntry noteMentionEntry : list) {
            MentionData mentionDataA00 = MentionData.Companion.A00(str, String.valueOf(noteMentionEntry.A02), noteMentionEntry.A01, noteMentionEntry.A00);
            if (mentionDataA00 != null) {
                arrayListA0z.add(mentionDataA00);
            }
        }
        if (arrayListA0z.isEmpty()) {
            arrayListA0z = null;
        }
        return new StatusElementModel.StatusActivityElementModel((StatusElementType) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, str, strA02, arrayListA0z, false, false);
    }

    public static final StatusElementModel.StatusMusicElementModel A01(Note note) {
        0V3[] r0 = StatusElementModel.StatusMusicElementModel.A0L;
        Long lValueOf = Long.valueOf(note.A02);
        String str = note.A0L;
        String str2 = note.A0J;
        String str3 = note.A0H;
        String str4 = note.A0K;
        long j = note.A08;
        return new StatusElementModel.StatusMusicElementModel((Boolean) null, Boolean.valueOf(note.A0a), (Integer) null, lValueOf, (Long) null, (String) null, (String) null, (String) null, str, str2, str3, str4, (String) null, (String) null, (String) null, (String) null, note.A0G, A02(note, StatusElementType.MUSIC), (List) null, j, note.A0S);
    }

    public static final String A02(Note note, StatusElementType statusElementType) {
        return 0SF.A0v("note_", "_", statusElementType.type, note.A05);
    }
}
