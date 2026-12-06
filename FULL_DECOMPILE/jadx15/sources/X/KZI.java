package X;

import com.facebook.messaging.montage.composer.fragment.MusicPostSelectionBottomSheetFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZI implements Runnable {
    public static final String __redex_internal_original_name = "MontageComposerController$postSelectedMusic$1";
    public final /* synthetic */ MusicPostSelectionBottomSheetFragment A00;

    public KZI(MusicPostSelectionBottomSheetFragment musicPostSelectionBottomSheetFragment) {
        this.A00 = musicPostSelectionBottomSheetFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicPostSelectionBottomSheetFragment musicPostSelectionBottomSheetFragment = this.A00;
        0YG r2 = musicPostSelectionBottomSheetFragment.A02;
        if (r2 != null && r2.A0a("MusicPostSelectionBottomSheetFragment") == null && 08o.A01(r2)) {
            musicPostSelectionBottomSheetFragment.A1L(r2, "MusicPostSelectionBottomSheetFragment");
        }
    }
}
