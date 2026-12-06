package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mi2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5163Mi2 {
    public C5113MhD A00;
    public AbstractC4348MLt A01;
    public C5133MhX A02;
    public C5114MhE A03;
    public InterfaceC6719NSn A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;

    public static final C5163Mi2 A00(C5113MhD c5113MhD, AbstractC4348MLt abstractC4348MLt, C5133MhX c5133MhX, C5114MhE c5114MhE, InterfaceC6719NSn interfaceC6719NSn, String str, String str2, String str3, boolean z, boolean z2) {
        csz.A0n(interfaceC6719NSn);
        4HX.A1N(abstractC4348MLt, c5133MhX, c5113MhD);
        csz.A0l(c5114MhE);
        C5163Mi2 c5163Mi2 = new C5163Mi2();
        c5163Mi2.A04 = interfaceC6719NSn;
        c5163Mi2.A06 = str;
        c5163Mi2.A07 = str2;
        c5163Mi2.A05 = str3;
        c5163Mi2.A01 = abstractC4348MLt;
        c5163Mi2.A02 = c5133MhX;
        c5163Mi2.A00 = c5113MhD;
        c5163Mi2.A08 = z;
        c5163Mi2.A03 = c5114MhE;
        c5163Mi2.A09 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5163Mi2;
    }

    public static void A01(Object obj, String str, Yoq yoq) {
        C5163Mi2 c5163Mi2 = (C5163Mi2) obj;
        InterfaceC6719NSn interfaceC6719NSn = c5163Mi2.A04;
        String str2 = c5163Mi2.A07;
        String str3 = c5163Mi2.A05;
        AbstractC4348MLt abstractC4348MLt = c5163Mi2.A01;
        C5133MhX c5133MhX = c5163Mi2.A02;
        yoq.Fpa(A00(c5163Mi2.A00, abstractC4348MLt, c5133MhX, c5163Mi2.A03, interfaceC6719NSn, str, str2, str3, c5163Mi2.A08, c5163Mi2.A09));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5163Mi2) {
                C5163Mi2 c5163Mi2 = (C5163Mi2) obj;
                if (!csz.areEqual(this.A04, c5163Mi2.A04) || !csz.areEqual(this.A06, c5163Mi2.A06) || !csz.areEqual(this.A07, c5163Mi2.A07) || !csz.areEqual(this.A05, c5163Mi2.A05) || !csz.areEqual(this.A01, c5163Mi2.A01) || !csz.areEqual(this.A02, c5163Mi2.A02) || !csz.areEqual(this.A00, c5163Mi2.A00) || this.A08 != c5163Mi2.A08 || !csz.areEqual(this.A03, c5163Mi2.A03) || this.A09 != c5163Mi2.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A09, 002.A05(this.A03, 2n6.A03(this.A08, 002.A05(this.A00, 002.A05(this.A02, 002.A05(this.A01, (((((18k.A07(this.A04) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A07)) * 31) + 4HW.A07(this.A05)) * 31))))));
    }

    public String toString() {
        InterfaceC6719NSn interfaceC6719NSn = this.A04;
        String str = this.A06;
        String str2 = this.A07;
        String str3 = this.A05;
        AbstractC4348MLt abstractC4348MLt = this.A01;
        C5133MhX c5133MhX = this.A02;
        C5113MhD c5113MhD = this.A00;
        boolean z = this.A08;
        C5114MhE c5114MhE = this.A03;
        boolean z2 = this.A09;
        StringBuilder sbA0t = 001.A0t(interfaceC6719NSn, "UIState(prompt=");
        sbA0t.append(", initialContent=");
        sbA0t.append(str);
        sbA0t.append(", prefetchedSuggestion=");
        sbA0t.append(str2);
        sbA0t.append(", everstoreId=");
        sbA0t.append(str3);
        sbA0t.append(", suggestionState=");
        sbA0t.append(abstractC4348MLt);
        sbA0t.append(", writeTonesState=");
        sbA0t.append(c5133MhX);
        sbA0t.append(", inputComposerState=");
        sbA0t.append(c5113MhD);
        sbA0t.append(", isNuxVisible=");
        sbA0t.append(z);
        sbA0t.append(", errorInfo=");
        sbA0t.append(c5114MhE);
        return 7Bt.A0w(", streamComplete=", sbA0t, z2);
    }
}
