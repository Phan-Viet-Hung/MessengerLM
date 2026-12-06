package X;

import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.plugins.thread.threadsettings.NotesThreadSettingsData;
import com.facebook.user.model.User;

/* JADX INFO: renamed from: X.KVc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0204KVc implements cKK {
    public final /* synthetic */ NotesThreadSettingsData A00;

    public C0204KVc(NotesThreadSettingsData notesThreadSettingsData) {
        this.A00 = notesThreadSettingsData;
    }

    public final void EsX(Note note) {
        JtC jtC;
        0BX r0;
        NotesThreadSettingsData notesThreadSettingsData = this.A00;
        User user = notesThreadSettingsData.A00;
        if (user == null || note == null) {
            jtC = notesThreadSettingsData.A01;
            r0 = 0BX.A00();
        } else {
            jtC = notesThreadSettingsData.A01;
            r0 = new 0BX(new NoteWithUserInfo(note, user));
        }
        jtC.A01(r0, "note");
    }
}
