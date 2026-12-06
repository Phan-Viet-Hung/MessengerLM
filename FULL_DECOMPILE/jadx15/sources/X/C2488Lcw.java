package X;

import android.net.Uri;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lcw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2488Lcw extends DataClassSuper {
    public final long A00;
    public final Uri A01;
    public final 5ve A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final boolean A0D;
    public final Integer A0E;

    public C2488Lcw(Uri uri, 5ve r3, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, boolean z) {
        csz.A0g(str2);
        this.A00 = j;
        this.A09 = str;
        this.A01 = uri;
        this.A07 = str2;
        this.A0A = str3;
        this.A05 = str4;
        this.A03 = num;
        this.A06 = str5;
        this.A0E = num2;
        this.A0D = z;
        this.A04 = str6;
        this.A0C = str7;
        this.A0B = str8;
        this.A08 = str9;
        this.A02 = r3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2488Lcw) {
                C2488Lcw c2488Lcw = (C2488Lcw) obj;
                if (this.A00 != c2488Lcw.A00 || !csz.areEqual(this.A09, c2488Lcw.A09) || !csz.areEqual(this.A01, c2488Lcw.A01) || !csz.areEqual(this.A07, c2488Lcw.A07) || !csz.areEqual(this.A0A, c2488Lcw.A0A) || !csz.areEqual(this.A05, c2488Lcw.A05) || !csz.areEqual(this.A03, c2488Lcw.A03) || !csz.areEqual(this.A06, c2488Lcw.A06) || !csz.areEqual(this.A0E, c2488Lcw.A0E) || this.A0D != c2488Lcw.A0D || !csz.areEqual(this.A04, c2488Lcw.A04) || !csz.areEqual(this.A0C, c2488Lcw.A0C) || !csz.areEqual(this.A0B, c2488Lcw.A0B) || !csz.areEqual(this.A08, c2488Lcw.A08) || this.A02 != c2488Lcw.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((2n6.A03(this.A0D, (((((((((002.A06(this.A07, (((7Bt.A04(this.A00) + 18o.A03(this.A09)) * 31) + 002.A04(this.A01)) * 31) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A05)) * 31) + 002.A04(this.A03)) * 31) + 18o.A03(this.A06)) * 31) + 002.A04(this.A0E)) * 31) + 2n6.A00()) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A0C)) * 31) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A08)) * 31) + 18l.A04(this.A02);
    }
}
