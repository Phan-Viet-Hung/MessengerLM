package X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N6L implements InterfaceC7007Nbc {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final abm A05;
    public final EnumC4084MBe A06;
    public final Integer A07;
    public final Integer A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final List A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;

    public N6L(abm abmVar, EnumC4084MBe enumC4084MBe, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, List list, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        csz.A0o(str2);
        csz.A0i(str6);
        this.A0F = str;
        this.A0G = str2;
        this.A0E = str3;
        this.A0K = str4;
        this.A0H = str5;
        this.A0O = str6;
        this.A0D = str7;
        this.A0Q = z;
        this.A0T = z2;
        this.A01 = i;
        this.A00 = i2;
        this.A04 = i3;
        this.A0M = str8;
        this.A0J = str9;
        this.A08 = num;
        this.A07 = num2;
        this.A0A = str10;
        this.A0B = str11;
        this.A06 = enumC4084MBe;
        this.A0P = list;
        this.A0R = z3;
        this.A0L = str12;
        this.A0I = str13;
        this.A05 = abmVar;
        this.A0U = z4;
        this.A03 = i4;
        this.A02 = i5;
        this.A0N = str14;
        this.A0S = z5;
        this.A0C = str15;
        this.A09 = str16;
    }

    public static void A00(AoM aoM, N6L n6l) {
        EnumC4084MBe enumC4084MBe = n6l.A06;
        if (enumC4084MBe != null) {
            aoM.A09("source_app", enumC4084MBe.toString());
        }
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "post";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        Uri uriA04 = 09E.A04(this.A0K);
        Integer num = 0Rv.A00;
        Integer num2 = 0Rv.A01;
        List listAsList = Arrays.asList(C5240MkM.A00(uriA04, num, num2, "image/jpeg", null), C5240MkM.A00(09E.A04(this.A0H), num, num2, "image/jpeg", null));
        List list = this.A0P;
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA02.add(C5240MkM.A00(09E.A04(001.A0n(it)), num, num2, "image/jpeg", null));
        }
        ArrayList arrayListA1D = QJb.A1D(arrayListA02, listAsList);
        if (!(arrayListA1D instanceof Collection) || !arrayListA1D.isEmpty()) {
            Iterator it2 = arrayListA1D.iterator();
            while (it2.hasNext()) {
                if (C5240MkM.A01(it2)) {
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
            if (obj instanceof N6L) {
                N6L n6l = (N6L) obj;
                if (!csz.areEqual(this.A0F, n6l.A0F) || !this.A0G.equals(n6l.A0G) || !csz.areEqual(this.A0E, n6l.A0E) || !this.A0K.equals(n6l.A0K) || !this.A0H.equals(n6l.A0H) || !this.A0O.equals(n6l.A0O) || !csz.areEqual(this.A0D, n6l.A0D) || this.A0Q != n6l.A0Q || this.A0T != n6l.A0T || this.A01 != n6l.A01 || this.A00 != n6l.A00 || this.A04 != n6l.A04 || !csz.areEqual(this.A0M, n6l.A0M) || !csz.areEqual(this.A0J, n6l.A0J) || this.A08 != n6l.A08 || this.A07 != n6l.A07 || !csz.areEqual(this.A0A, n6l.A0A) || !csz.areEqual(this.A0B, n6l.A0B) || this.A06 != n6l.A06 || !this.A0P.equals(n6l.A0P) || this.A0R != n6l.A0R || !csz.areEqual(this.A0L, n6l.A0L) || !csz.areEqual(this.A0I, n6l.A0I) || this.A05 != n6l.A05 || this.A0U != n6l.A0U || this.A03 != n6l.A03 || this.A02 != n6l.A02 || !csz.areEqual(this.A0N, n6l.A0N) || this.A0S != n6l.A0S || !csz.areEqual(this.A0C, n6l.A0C) || !csz.areEqual(this.A09, n6l.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA08;
        int iA09;
        int iA03 = (((((((((2n6.A03(this.A0T, 2n6.A03(this.A0Q, (002.A06(this.A0O, 002.A06(this.A0H, 002.A06(this.A0K, (002.A06(this.A0G, 18o.A03(this.A0F) * 31) + 18o.A03(this.A0E)) * 31))) + 18o.A03(this.A0D)) * 31)) + this.A01) * 31) + this.A00) * 31) + this.A04) * 31) + 18o.A03(this.A0M)) * 31) + 18o.A03(this.A0J)) * 31;
        Integer num = this.A08;
        if (num == null) {
            iA08 = 0;
        } else {
            int iIntValue = num.intValue();
            iA08 = Dhj.A08(1 != iIntValue ? "GROUP" : "PAGE", iIntValue);
        }
        int i = (iA03 + iA08) * 31;
        Integer num2 = this.A07;
        if (num2 == null) {
            iA09 = 0;
        } else {
            int iIntValue2 = num2.intValue();
            iA09 = Dhj.A08(1 != iIntValue2 ? "LANDSCAPE" : "PORTRAIT", iIntValue2);
        }
        return ((2n6.A03(this.A0S, (((((2n6.A03(this.A0U, (((((2n6.A03(this.A0R, 002.A05(this.A0P, (((((((i + iA09) * 31) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A0B)) * 31) + 002.A04(this.A06)) * 31)) + 18o.A03(this.A0L)) * 31) + 18o.A03(this.A0I)) * 31) + 002.A04(this.A05)) * 31) + this.A03) * 31) + this.A02) * 31) + 18o.A03(this.A0N)) * 31) + 18o.A03(this.A0C)) * 31) + 4HW.A07(this.A09);
    }

    public String toString() {
        String str;
        String str2;
        String str3 = this.A0F;
        String str4 = this.A0G;
        String str5 = this.A0E;
        String str6 = this.A0K;
        String str7 = this.A0H;
        String str8 = this.A0O;
        String str9 = this.A0D;
        boolean z = this.A0Q;
        boolean z2 = this.A0T;
        int i = this.A01;
        int i2 = this.A00;
        int i3 = this.A04;
        String str10 = this.A0M;
        String str11 = this.A0J;
        Integer num = this.A08;
        Integer num2 = this.A07;
        String str12 = this.A0A;
        String str13 = this.A0B;
        EnumC4084MBe enumC4084MBe = this.A06;
        List list = this.A0P;
        boolean z3 = this.A0R;
        String str14 = this.A0L;
        String str15 = this.A0I;
        abm abmVar = this.A05;
        boolean z4 = this.A0U;
        int i4 = this.A03;
        int i5 = this.A02;
        String str16 = this.A0N;
        boolean z5 = this.A0S;
        String str17 = this.A0C;
        String str18 = this.A09;
        StringBuilder sbA0w = 001.A0w("PostSectionContent(postId=", str3);
        sbA0w.append(", postUrl=");
        sbA0w.append(str4);
        sbA0w.append(", postDeeplink=");
        sbA0w.append(str5);
        AbstractC1604L6x.A19(", thumbnailUrl=", str6, str7, sbA0w);
        sbA0w.append(", username=");
        sbA0w.append(str8);
        sbA0w.append(", postCaption=");
        sbA0w.append(str9);
        sbA0w.append(", isCarousel=");
        sbA0w.append(z);
        sbA0w.append(", isVerified=");
        sbA0w.append(z2);
        sbA0w.append(", likesCount=");
        sbA0w.append(i);
        sbA0w.append(", commentsCount=");
        sbA0w.append(i2);
        sbA0w.append(", sharesCount=");
        sbA0w.append(i3);
        sbA0w.append(", title=");
        sbA0w.append(str10);
        sbA0w.append(", subTitle=");
        sbA0w.append(str11);
        sbA0w.append(", postType=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "GROUP" : "PAGE";
        } else {
            str = "null";
        }
        sbA0w.append(str);
        sbA0w.append(Yor.A00(5));
        if (num2 != null) {
            str2 = 1 - num2.intValue() != 0 ? "LANDSCAPE" : "PORTRAIT";
        } else {
            str2 = "null";
        }
        sbA0w.append(str2);
        sbA0w.append(", footerIconUrl=");
        sbA0w.append(str12);
        sbA0w.append(", footerLabel=");
        sbA0w.append(str13);
        sbA0w.append(", sourceApp=");
        sbA0w.append(enumC4084MBe);
        sbA0w.append(", thumbnailUrls=");
        sbA0w.append(list);
        sbA0w.append(", isReel=");
        sbA0w.append(z3);
        sbA0w.append(", timestamp=");
        sbA0w.append(str14);
        sbA0w.append(", storyGraphqlId=");
        sbA0w.append(str15);
        sbA0w.append(", immersivePostContentType=");
        sbA0w.append(abmVar);
        sbA0w.append(", showWarningOverlay=");
        sbA0w.append(z4);
        sbA0w.append(", originalWidth=");
        sbA0w.append(i4);
        sbA0w.append(", originalHeight=");
        sbA0w.append(i5);
        sbA0w.append(", trackingCode=");
        sbA0w.append(str16);
        sbA0w.append(", isUnavailable=");
        sbA0w.append(z5);
        sbA0w.append(", playableUri=");
        sbA0w.append(str17);
        return 4HX.A0l(", dashManifestXml=", str18, sbA0w);
    }
}
