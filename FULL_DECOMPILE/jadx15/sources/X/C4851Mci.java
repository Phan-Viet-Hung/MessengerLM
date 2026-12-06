package X;

import android.net.Uri;
import com.google.common.collect.ArrayListMultimap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: renamed from: X.Mci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4851Mci {
    public C5401Mnl A00;
    public final 5Sy A01 = new ArrayListMultimap();

    public final void A00(C4614MWo c4614MWo, MKA mka) {
        if (c4614MWo == null || mka == null) {
            return;
        }
        5Sy r2 = this.A01;
        Uri uri = mka.A01;
        if (r2.Aa4(uri, c4614MWo)) {
            return;
        }
        r2.FOh(uri, c4614MWo);
        C5401Mnl c5401Mnl = this.A00;
        if (c5401Mnl != null) {
            Set set = c5401Mnl.A09;
            if (set.contains(this)) {
                return;
            }
            set.add(this);
        }
    }

    public final void A01(MKA mka) {
        Uri uri = mka.A01;
        C5401Mnl c5401Mnl = this.A00;
        if (c5401Mnl != null) {
            c5401Mnl.A06();
            Collection<C4614MWo> collectionAsu = this.A01.Asu(uri);
            csz.A0a(collectionAsu);
            for (C4614MWo c4614MWo : collectionAsu) {
                c4614MWo.A00.A03.A0c(!c5401Mnl.A03 ? 0 : C5401Mnl.A00(c5401Mnl).getDuration(), c5401Mnl.A05());
            }
        }
    }

    public final boolean A02(MKA mka) {
        Uri uri;
        Uri uri2 = mka.A01;
        C5401Mnl c5401Mnl = this.A00;
        if (c5401Mnl == null) {
            return false;
        }
        csz.A0q(uri2, 0);
        return c5401Mnl.A03 && c5401Mnl.A01 == 0Rv.A01 && (uri = c5401Mnl.A00) != null && uri.equals(uri2);
    }

    public final boolean A03(MKA mka) {
        Uri uri;
        Uri uri2;
        Uri uri3 = mka.A01;
        C5401Mnl c5401Mnl = this.A00;
        if (c5401Mnl == null) {
            return false;
        }
        csz.A0q(uri3, 0);
        if (!c5401Mnl.A03 || !C5401Mnl.A00(c5401Mnl).isPlaying() || (uri2 = c5401Mnl.A00) == null || !uri2.equals(uri3)) {
            C5401Mnl c5401Mnl2 = this.A00;
            csz.A0p(c5401Mnl2);
            if (!c5401Mnl2.A03 || c5401Mnl2.A01 != 0Rv.A0N || (uri = c5401Mnl2.A00) == null || !uri.equals(uri3)) {
                return false;
            }
        }
        return true;
    }
}
