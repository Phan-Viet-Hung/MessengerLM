package X;

import android.os.Bundle;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;

/* JADX INFO: renamed from: X.MRy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4498MRy {
    public static final NotesCreationFragment A00(2lG r4, 8eU r5, MsgrNoteEntryPoint msgrNoteEntryPoint, Note note, MAq mAq, boolean z, boolean z2) {
        NotesCreationFragment notesCreationFragment = new NotesCreationFragment();
        Bundle bundleA06 = 001.A06();
        bundleA06.putSerializable("entrypoint_key", msgrNoteEntryPoint);
        bundleA06.putSerializable("original_entrypoint_key", r5);
        bundleA06.putSerializable("action_context_entrypoint_key", r4);
        0Da.A02(bundleA06, note, "copied_note_key");
        bundleA06.putBoolean("is_moods_note_entrypoint_key", false);
        bundleA06.putBoolean("host_controls_visibility_key", z);
        bundleA06.putBoolean("suppress_initial_text_focus_key", z2);
        bundleA06.putString(18j.A00(218), mAq.name());
        notesCreationFragment.setArguments(bundleA06);
        return notesCreationFragment;
    }
}
