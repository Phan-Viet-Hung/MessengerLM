package X;

import com.facebook.resources.ui.FbAutoFitTextView;

/* JADX INFO: renamed from: X.MyQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5965MyQ implements NSO {
    public final /* synthetic */ FbAutoFitTextView A00;

    public C5965MyQ(FbAutoFitTextView fbAutoFitTextView) {
        this.A00 = fbAutoFitTextView;
    }

    @Override // X.NSO
    public void F5Q(float f) {
        FbAutoFitTextView fbAutoFitTextView = this.A00;
        super/*android.widget.TextView*/.setTextSize(0, f);
        fbAutoFitTextView.A01.F5Q(f);
    }
}
