package X;

import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAX implements Runnable {
    public static final String __redex_internal_original_name = "NotesCreationFragment$openMusicPicker$1";
    public final /* synthetic */ MusicPickerBottomSheetFragment A00;
    public final /* synthetic */ NotesCreationFragment A01;

    public NAX(MusicPickerBottomSheetFragment musicPickerBottomSheetFragment, NotesCreationFragment notesCreationFragment) {
        this.A00 = musicPickerBottomSheetFragment;
        this.A01 = notesCreationFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A23(18l.A0E(this.A01));
    }
}
