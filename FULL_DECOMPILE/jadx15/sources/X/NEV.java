package X;

import android.net.Uri;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEV implements InterfaceC6732NTa {
    public C5152Mhr A00;
    public MQ1 A01;
    public C4798Mbp A02;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "video";
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000f  */
    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        C4805Mbw c4805Mbw;
        String str;
        C5152Mhr c5152Mhr = this.A00;
        C4805Mbw c4805Mbw2 = null;
        if (c5152Mhr == null || (str = c5152Mhr.A05) == null) {
            c4805Mbw = null;
        } else {
            Uri uriA04 = null;
            try {
                uriA04 = 09E.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null) {
                c4805Mbw = new C4805Mbw(uriA04, 0Rv.A00, 0Rv.A01, c5152Mhr.A04, null);
            } else {
                c4805Mbw = null;
            }
        }
        MQ1 mq1 = this.A01;
        String str2 = mq1.A06;
        if (str2 != null) {
            Uri uriA05 = null;
            try {
                uriA05 = 09E.A04(str2);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            if (uriA05 != null) {
                String str3 = mq1.A05;
                Integer num = 0Rv.A01;
                c4805Mbw2 = new C4805Mbw(uriA05, num, num, str3, null);
            }
        }
        List listA0L = 18r.A0L(new C4805Mbw[]{c4805Mbw, c4805Mbw2});
        csz.A0n(listA0L);
        C5240MkM c5240MkM = new C5240MkM();
        c5240MkM.A00 = listA0L;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        List listSingletonList = Collections.singletonList(c5240MkM);
        if (!(listSingletonList instanceof Collection) || !listSingletonList.isEmpty()) {
            Iterator it = listSingletonList.iterator();
            while (it.hasNext()) {
                if (C5240MkM.A01(it)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* bridge */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* bridge */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* bridge */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* bridge */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NEV) {
                NEV nev = (NEV) obj;
                if (!csz.areEqual(this.A00, nev.A00) || !csz.areEqual(this.A01, nev.A01) || !csz.areEqual(this.A02, nev.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A01, 002.A04(this.A00) * 31));
    }

    public String toString() {
        C5152Mhr c5152Mhr = this.A00;
        MQ1 mq1 = this.A01;
        C4798Mbp c4798Mbp = this.A02;
        StringBuilder sbA0t = 001.A0t(c5152Mhr, "UnifiedResponseVideoContent(thumbnail=");
        sbA0t.append(", video=");
        sbA0t.append(mq1);
        return 18n.A0U(c4798Mbp, Yor.A00(8), sbA0t);
    }
}
