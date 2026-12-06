package X;

import androidx.fragment.app.Fragment;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mdy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4928Mdy {
    public static final void A00(Fragment fragment, 2lG r10, 8eU r11, MsgrNoteEntryPoint msgrNoteEntryPoint, Note note, Function0 function0, Function0 function1) {
        fragment.getParentFragmentManager().A1P(new C5478MqX(function0, 7), fragment, "creation_result_key");
        fragment.getParentFragmentManager().A1P(new C5478MqX(function1, 8), fragment, "cancel_result_key");
        5KX r3 = 2C2.A00(fragment.requireView());
        NotesCreationFragment notesCreationFragmentA00 = AbstractC4498MRy.A00(r10, r11, msgrNoteEntryPoint, note, MAq.STANDALONE, false, false);
        notesCreationFragmentA00.A0X = null;
        notesCreationFragmentA00.A0R = null;
        r3.FtW(notesCreationFragmentA00, 0Rv.A0j, "NotesCreationFragment");
    }
}
