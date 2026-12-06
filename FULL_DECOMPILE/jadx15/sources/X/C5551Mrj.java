package X;

import androidx.fragment.app.Fragment;
import com.facebook.presence.note.ui.consumption.StatusViewerBottomSheet;

/* JADX INFO: renamed from: X.Mrj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5551Mrj implements 5KX {
    public final /* synthetic */ StatusViewerBottomSheet A00;

    public C5551Mrj(StatusViewerBottomSheet statusViewerBottomSheet) {
        this.A00 = statusViewerBottomSheet;
    }

    public boolean E4M() {
        StatusViewerBottomSheet statusViewerBottomSheet = this.A00;
        return (AbstractC1601L6u.A1Y(statusViewerBottomSheet) || statusViewerBottomSheet.getChildFragmentManager().A0B) ? false : true;
    }

    public void FLc(String str, boolean z) {
    }

    public void FUk(String str) {
    }

    public void FUl(String str, boolean z) {
    }

    public void FWU(Fragment fragment, String str) {
        this.A00.A1O();
    }

    public void FWV(Fragment fragment, Integer num, String str) {
        this.A00.A1O();
    }

    public void Ft5(09m r2, String str) {
        csz.A0n(r2);
        csz.A0o(str);
        r2.A1L(this.A00.getChildFragmentManager(), str);
    }

    public void FtV(Fragment fragment, String str) {
        this.A00.A1O();
    }

    public void FtW(Fragment fragment, Integer num, String str) {
        this.A00.A1O();
    }
}
