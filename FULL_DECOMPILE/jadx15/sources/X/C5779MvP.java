package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* JADX INFO: renamed from: X.MvP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5779MvP implements InterfaceC0669Kni {
    public final int $t;
    public final Object A00;

    public C5779MvP(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0669Kni
    public final void FGr() {
        switch (this.$t) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet = (MetaAiThreadSummaryBottomSheet) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                LDP ldpA0d = AbstractC1601L6u.A0d(metaAiThreadSummaryBottomSheet);
                5ru.A00((5ru) 18k.A0q(ldpA0d.A0D), (Long) null, ldpA0d.A0A, 6L);
                break;
            case 3:
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet2 = (MetaAiThreadSummaryBottomSheet) this.A00;
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                LDP ldpA0d2 = AbstractC1601L6u.A0d(metaAiThreadSummaryBottomSheet2);
                5ru.A00((5ru) 18k.A0q(ldpA0d2.A0D), (Long) null, ldpA0d2.A0A, 0L);
                break;
            default:
                Runnable runnable = (Runnable) this.A00;
                if (runnable != null) {
                    runnable.run();
                }
                break;
        }
    }
}
