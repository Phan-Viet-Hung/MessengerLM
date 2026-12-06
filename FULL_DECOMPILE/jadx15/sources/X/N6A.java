package X;

import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N6A implements InterfaceC7007Nbc {
    public final Uri A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final List A06;
    public final C5152Mhr A07;
    public final boolean A08;
    public final boolean A09;

    public N6A(Uri uri, Integer num, Integer num2, String str, String str2, String str3, C5152Mhr c5152Mhr, boolean z) {
        String str4;
        this.A00 = uri;
        this.A07 = c5152Mhr;
        this.A03 = str;
        this.A05 = str2;
        this.A04 = str3;
        this.A01 = num;
        this.A02 = num2;
        this.A09 = z;
        this.A08 = 001.A1T(c5152Mhr);
        this.A06 = 3Bc.A0E((c5152Mhr == null || (str4 = c5152Mhr.A05) == null) ? null : C5240MkM.A00(09E.A04(str4), 0Rv.A00, 0Rv.A01, c5152Mhr.A04, null));
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "comment";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A08;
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
            if (obj instanceof N6A) {
                N6A n6a = (N6A) obj;
                if (!csz.areEqual(this.A00, n6a.A00) || !csz.areEqual(this.A07, n6a.A07) || !this.A03.equals(n6a.A03) || !csz.areEqual(this.A05, n6a.A05) || !csz.areEqual(this.A04, n6a.A04) || !csz.areEqual(this.A01, n6a.A01) || !csz.areEqual(this.A02, n6a.A02) || this.A09 != n6a.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A09, (((((((002.A06(this.A03, ((002.A04(this.A00) * 31) + 002.A04(this.A07)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A04)) * 31) + 002.A04(this.A01)) * 31) + 18l.A04(this.A02)) * 31);
    }

    public String toString() {
        Uri uri = this.A00;
        C5152Mhr c5152Mhr = this.A07;
        String str = this.A03;
        String str2 = this.A05;
        String str3 = this.A04;
        Integer num = this.A01;
        Integer num2 = this.A02;
        boolean z = this.A09;
        StringBuilder sbA0t = 001.A0t(uri, "CommentSectionContent(commentUrl=");
        sbA0t.append(", profileImage=");
        sbA0t.append(c5152Mhr);
        sbA0t.append(", actorName=");
        sbA0t.append(str);
        AbstractC1604L6x.A1Q(sbA0t, str2);
        sbA0t.append(", commentText=");
        sbA0t.append(str3);
        sbA0t.append(", likesCount=");
        sbA0t.append(num);
        sbA0t.append(", repliesCount=");
        sbA0t.append(num2);
        return 7Bt.A0w(", isVerified=", sbA0t, z);
    }
}
