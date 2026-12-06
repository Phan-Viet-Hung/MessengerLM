package X;

import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N6H implements InterfaceC7007Nbc {
    public final EnumC4084MBe A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;

    public N6H(EnumC4084MBe enumC4084MBe, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2, int i3, boolean z) {
        Fv6.A1Z(str2, str3, str5);
        this.A05 = str;
        this.A03 = str2;
        this.A06 = str3;
        this.A04 = str4;
        this.A01 = str5;
        this.A02 = str6;
        this.A09 = i;
        this.A08 = i2;
        this.A0A = i3;
        this.A07 = z;
        this.A00 = enumC4084MBe;
        this.A0D = str7;
        this.A0C = str8;
        this.A0B = str9;
        this.A0E = str10;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "reel";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        C5240MkM c5240MkMA00 = null;
        Uri uriA04 = null;
        try {
            uriA04 = 09E.A04(this.A01);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        C5240MkM c5240MkMA01 = null;
        if (uriA04 != null) {
            c5240MkMA00 = C5240MkM.A00(uriA04, 0Rv.A00, 0Rv.A01, "image/jpeg", this.A02);
        }
        Uri uriA05 = null;
        try {
            uriA05 = 09E.A04(this.A06);
        } catch (SecurityException | UnsupportedOperationException unused2) {
        }
        if (uriA05 != null) {
            c5240MkMA01 = C5240MkM.A00(uriA05, 0Rv.A00, 0Rv.A01, "image/jpeg", this.A02);
        }
        List listA0L = 18r.A0L(new C5240MkM[]{c5240MkMA00, c5240MkMA01});
        if (!(listA0L instanceof Collection) || !listA0L.isEmpty()) {
            Iterator it = listA0L.iterator();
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
            if (obj instanceof N6H) {
                N6H n6h = (N6H) obj;
                if (!csz.areEqual(this.A05, n6h.A05) || !this.A03.equals(n6h.A03) || !this.A06.equals(n6h.A06) || !this.A04.equals(n6h.A04) || !this.A01.equals(n6h.A01) || !csz.areEqual(this.A02, n6h.A02) || this.A09 != n6h.A09 || this.A08 != n6h.A08 || this.A0A != n6h.A0A || this.A07 != n6h.A07 || this.A00 != n6h.A00 || !csz.areEqual(this.A0D, n6h.A0D) || !csz.areEqual(this.A0C, n6h.A0C) || !csz.areEqual(this.A0B, n6h.A0B) || !csz.areEqual(this.A0E, n6h.A0E)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((2n6.A03(this.A07, (((((((002.A06(this.A01, 002.A06(this.A04, 002.A06(this.A06, 002.A06(this.A03, 18o.A03(this.A05) * 31)))) + 18o.A03(this.A02)) * 31) + this.A09) * 31) + this.A08) * 31) + this.A0A) * 31) + 002.A04(this.A00)) * 31) + 18o.A03(this.A0D)) * 31) + 18o.A03(this.A0C)) * 31) + 18o.A03(this.A0B)) * 31) + 4HW.A07(this.A0E);
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A03;
        String str3 = this.A06;
        String str4 = this.A04;
        String str5 = this.A01;
        String str6 = this.A02;
        int i = this.A09;
        int i2 = this.A08;
        int i3 = this.A0A;
        boolean z = this.A07;
        EnumC4084MBe enumC4084MBe = this.A00;
        String str7 = this.A0D;
        String str8 = this.A0C;
        String str9 = this.A0B;
        String str10 = this.A0E;
        StringBuilder sbA0w = 001.A0w("ReelSectionContent(postId=", str);
        sbA0w.append(", contentUrl=");
        sbA0w.append(str2);
        sbA0w.append(", thumbnailUrl=");
        sbA0w.append(str3);
        sbA0w.append(", creator=");
        sbA0w.append(str4);
        sbA0w.append(", avatarUrl=");
        sbA0w.append(str5);
        sbA0w.append(", contentHash=");
        sbA0w.append(str6);
        sbA0w.append(", likesCount=");
        sbA0w.append(i);
        sbA0w.append(", commentsCount=");
        sbA0w.append(i2);
        sbA0w.append(", sharesCount=");
        sbA0w.append(i3);
        sbA0w.append(", isVerified=");
        sbA0w.append(z);
        sbA0w.append(", sourceApp=");
        sbA0w.append(enumC4084MBe);
        sbA0w.append(", reelsTitle=");
        sbA0w.append(str7);
        sbA0w.append(", playableUri=");
        sbA0w.append(str8);
        sbA0w.append(", dashManifestXml=");
        sbA0w.append(str9);
        return 4HX.A0l(", trackingCode=", str10, sbA0w);
    }
}
