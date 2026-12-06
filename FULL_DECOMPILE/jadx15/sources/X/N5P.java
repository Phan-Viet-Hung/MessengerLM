package X;

import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5P implements InterfaceC7007Nbc {
    public C4372MMz A00;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "latex";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        C5240MkM c5240MkMA00;
        C4834McQ c4834McQ = this.A00.A00;
        Uri uri = c4834McQ.A00;
        if (uri != null) {
            String str = c4834McQ.A0A;
            c5240MkMA00 = C5240MkM.A00(uri, 0Rv.A01, 0Rv.A00, str, c4834McQ.A08);
        } else {
            c5240MkMA00 = null;
        }
        List listA0E = 3Bc.A0E(c5240MkMA00);
        if (!(listA0E instanceof Collection) || !listA0E.isEmpty()) {
            Iterator it = listA0E.iterator();
            while (it.hasNext()) {
                if (C5240MkM.A01(it)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N5P) && csz.areEqual(this.A00, ((N5P) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("LatexSectionContent(blockLatexWidgetParams=", this.A00);
    }
}
