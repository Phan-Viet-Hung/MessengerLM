package X;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNP implements cNh {
    public final /* synthetic */ I10 A00;

    public KNP(I10 i10) {
        this.A00 = i10;
    }

    public Context Avc() {
        I10 i10 = this.A00;
        if (!i10.isAdded() || ((Fragment) i10).mView == null) {
            return null;
        }
        return i10.getContext();
    }

    public MigColorScheme Cbu() {
        return ANS.A0W(this.A00.A0F);
    }

    public 0YG Cbv() {
        return 18l.A0E(this.A00);
    }

    public void Ev0(Uri uri, String str) {
        csz.A0n(uri);
        I10 i10 = this.A00;
        i10.A09 = str;
        i10.A00 = uri;
        Otg.A00(i10.A00, i10.getParentFragmentManager(), (JGC) null, 0Rv.A0C, (Long) null, (String) null, (String) null, (String) null, i10.A09);
        I10.A06(i10);
    }
}
