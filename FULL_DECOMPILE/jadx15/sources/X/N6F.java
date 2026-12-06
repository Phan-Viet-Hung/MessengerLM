package X;

import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N6F implements InterfaceC7007Nbc {
    public final MFS A00;
    public final Integer A01;
    public final String A02;
    public final C5152Mhr A03;
    public final C5152Mhr A04;
    public final C5152Mhr A05;
    public final C5152Mhr A06;
    public final C4831McN A07;
    public final C1916LKr A08;
    public final List A09;
    public final List A0A;

    public N6F(MFS mfs, C1916LKr c1916LKr, Integer num, String str, List list, List list2, C5152Mhr c5152Mhr, C5152Mhr c5152Mhr2, C5152Mhr c5152Mhr3, C5152Mhr c5152Mhr4, C4831McN c4831McN) {
        this.A06 = c5152Mhr;
        this.A05 = c5152Mhr2;
        this.A07 = c4831McN;
        this.A01 = num;
        this.A02 = str;
        this.A04 = c5152Mhr3;
        this.A03 = c5152Mhr4;
        this.A0A = list;
        this.A09 = list2;
        this.A08 = c1916LKr;
        this.A00 = mfs;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "media_images";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        C4805Mbw c4805Mbw;
        C5152Mhr c5152Mhr = this.A06;
        String str = c5152Mhr.A05;
        C4805Mbw c4805Mbw2 = null;
        if (str != null) {
            c4805Mbw = new C4805Mbw(09E.A04(str), 0Rv.A00, 0Rv.A01, c5152Mhr.A04, this.A02);
        } else {
            c4805Mbw = null;
        }
        C5152Mhr c5152Mhr2 = this.A05;
        String str2 = c5152Mhr2.A05;
        if (str2 != null) {
            Uri uriA04 = 09E.A04(str2);
            String str3 = c5152Mhr2.A04;
            Integer num = 0Rv.A01;
            c4805Mbw2 = new C4805Mbw(uriA04, num, num, str3, this.A02);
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
        if (this != obj) {
            if (obj instanceof N6F) {
                N6F n6f = (N6F) obj;
                if (!this.A06.equals(n6f.A06) || !this.A05.equals(n6f.A05) || !csz.areEqual(this.A07, n6f.A07) || this.A01 != n6f.A01 || !csz.areEqual(this.A02, n6f.A02) || !csz.areEqual(this.A04, n6f.A04) || !csz.areEqual(this.A03, n6f.A03) || !csz.areEqual(this.A0A, n6f.A0A) || !csz.areEqual(this.A09, n6f.A09) || !csz.areEqual(this.A08, n6f.A08) || this.A00 != n6f.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA08;
        int iA05 = (002.A05(this.A05, 18k.A07(this.A06)) + 002.A04(this.A07)) * 31;
        Integer num = this.A01;
        if (num == null) {
            iA08 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "FETCHED";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "FAILED";
                    break;
                default:
                    str = "FETCHING";
                    break;
            }
            iA08 = Dhj.A08(str, iIntValue);
        }
        return ((((((((((((((iA05 + iA08) * 31) + 18o.A03(this.A02)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A0A)) * 31) + 002.A04(this.A09)) * 31) + 002.A04(this.A08)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str;
        C5152Mhr c5152Mhr = this.A06;
        C5152Mhr c5152Mhr2 = this.A05;
        C4831McN c4831McN = this.A07;
        Integer num = this.A01;
        String str2 = this.A02;
        C5152Mhr c5152Mhr3 = this.A04;
        C5152Mhr c5152Mhr4 = this.A03;
        List list = this.A0A;
        List list2 = this.A09;
        C1916LKr c1916LKr = this.A08;
        MFS mfs = this.A00;
        StringBuilder sbA0t = 001.A0t(c5152Mhr, "RichResponseMediaImagesContent(preview=");
        sbA0t.append(", full=");
        sbA0t.append(c5152Mhr2);
        sbA0t.append(", source=");
        sbA0t.append(c4831McN);
        sbA0t.append(", assetQueryStatus=");
        if (num != null) {
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "FETCHED";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "FAILED";
                    break;
                default:
                    str = "FETCHING";
                    break;
            }
        } else {
            str = "null";
        }
        sbA0t.append(str);
        sbA0t.append(", contentHash=");
        sbA0t.append(str2);
        sbA0t.append(", darkModePreview=");
        sbA0t.append(c5152Mhr3);
        sbA0t.append(", darkModeFull=");
        sbA0t.append(c5152Mhr4);
        sbA0t.append(", followUpPills=");
        sbA0t.append(list);
        sbA0t.append(", conversationStarterArgs=");
        sbA0t.append(list2);
        sbA0t.append(", portraitStudioMetadata=");
        sbA0t.append(c1916LKr);
        return 18n.A0U(mfs, ", imageType=", sbA0t);
    }
}
