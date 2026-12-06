package X;

import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N6J implements InterfaceC7007Nbc {
    public final long A00;
    public final Uri A01;
    public final InterfaceC6686NRg A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final EnumC4084MBe A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;

    public N6J(Uri uri, InterfaceC6686NRg interfaceC6686NRg, EnumC4084MBe enumC4084MBe, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, long j, boolean z, boolean z2, boolean z3) {
        this.A07 = str;
        this.A05 = str2;
        this.A06 = str3;
        this.A01 = uri;
        this.A00 = j;
        this.A02 = interfaceC6686NRg;
        this.A03 = num;
        this.A04 = str4;
        this.A08 = z;
        this.A0I = z2;
        this.A0D = str5;
        this.A0A = str6;
        this.A0B = str7;
        this.A0C = str8;
        this.A09 = enumC4084MBe;
        this.A0E = str9;
        this.A0F = str10;
        this.A0H = z3;
        List listA0E = 3Bc.A0E(uri != null ? C5240MkM.A00(uri, 0Rv.A00, 0Rv.A01, "image/jpeg", null) : null);
        boolean z4 = false;
        if (!(listA0E instanceof Collection) || !listA0E.isEmpty()) {
            Iterator it = listA0E.iterator();
            while (it.hasNext()) {
                if (C5240MkM.A01(it)) {
                    z4 = true;
                    break;
                }
            }
        }
        this.A0G = z4;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "compact_entity";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A0G;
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
            if (obj instanceof N6J) {
                N6J n6j = (N6J) obj;
                if (!this.A07.equals(n6j.A07) || !csz.areEqual(this.A05, n6j.A05) || !csz.areEqual(this.A06, n6j.A06) || !csz.areEqual(this.A01, n6j.A01) || this.A00 != n6j.A00 || !csz.areEqual(this.A02, n6j.A02) || this.A03 != n6j.A03 || !csz.areEqual(this.A04, n6j.A04) || this.A08 != n6j.A08 || this.A0I != n6j.A0I || !csz.areEqual(this.A0D, n6j.A0D) || !csz.areEqual(this.A0A, n6j.A0A) || !csz.areEqual(this.A0B, n6j.A0B) || !csz.areEqual(this.A0C, n6j.A0C) || this.A09 != n6j.A09 || !csz.areEqual(this.A0E, n6j.A0E) || !csz.areEqual(this.A0F, n6j.A0F) || this.A0H != n6j.A0H) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA03 = (Dhl.A03(this.A00, (((((18k.A0A(this.A07) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A06)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A02)) * 31;
        int iIntValue = this.A03.intValue();
        switch (iIntValue) {
            case 0:
                str = "CIRCLE";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str = "ROUNDED";
                break;
            default:
                str = "NONE";
                break;
        }
        return 2n6.A02(this.A0H, (((((((((((((2n6.A03(this.A0I, 2n6.A03(this.A08, (Dhl.A0I(str, iIntValue, iA03) + 18o.A03(this.A04)) * 31)) + 18o.A03(this.A0D)) * 31) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A0C)) * 31) + 002.A04(this.A09)) * 31) + 18o.A03(this.A0E)) * 31) + 4HW.A07(this.A0F)) * 31);
    }

    public String toString() {
        String str;
        String str2 = this.A07;
        String str3 = this.A05;
        String str4 = this.A06;
        Uri uri = this.A01;
        long j = this.A00;
        InterfaceC6686NRg interfaceC6686NRg = this.A02;
        Integer num = this.A03;
        String str5 = this.A04;
        boolean z = this.A08;
        boolean z2 = this.A0I;
        String str6 = this.A0D;
        String str7 = this.A0A;
        String str8 = this.A0B;
        String str9 = this.A0C;
        EnumC4084MBe enumC4084MBe = this.A09;
        String str10 = this.A0E;
        String str11 = this.A0F;
        boolean z3 = this.A0H;
        StringBuilder sbA0w = 001.A0w("CompactEntitySectionContent(title=", str2);
        sbA0w.append(", secondaryText=");
        sbA0w.append(str3);
        sbA0w.append(", ternaryText=");
        sbA0w.append(str4);
        sbA0w.append(", image=");
        sbA0w.append(uri);
        sbA0w.append(", entityId=");
        sbA0w.append(j);
        sbA0w.append(", entityType=");
        sbA0w.append(interfaceC6686NRg);
        switch (AbstractC1603L6w.A06(num, ", imagePresentation=", sbA0w)) {
            case 0:
                str = "CIRCLE";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str = "ROUNDED";
                break;
            default:
                str = "NONE";
                break;
        }
        sbA0w.append(str);
        AbstractC1604L6x.A1G(", entityDeeplink=", str5, sbA0w, z);
        sbA0w.append(", showCta=");
        sbA0w.append(z2);
        sbA0w.append(", entityStringId=");
        sbA0w.append(str6);
        sbA0w.append(", actionType=");
        sbA0w.append(str7);
        AbstractC1604L6x.A18(", contextId=", str8, str9, sbA0w);
        sbA0w.append(", sourceApp=");
        sbA0w.append(enumC4084MBe);
        sbA0w.append(", leftAccessoryPrimaryText=");
        sbA0w.append(str10);
        sbA0w.append(", leftAccessorySecondaryText=");
        sbA0w.append(str11);
        return 7Bt.A0w(", isEventRow=", sbA0w, z3);
    }
}
