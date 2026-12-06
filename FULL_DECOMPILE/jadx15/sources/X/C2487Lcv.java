package X;

import android.net.Uri;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lcv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2487Lcv extends DataClassSuper {
    public final int A00;
    public final long A01;
    public final Uri A02;
    public final 5ve A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final boolean A0E;

    public C2487Lcv(Uri uri, 5ve r3, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, long j, boolean z) {
        this.A01 = j;
        this.A0A = str;
        this.A02 = uri;
        this.A09 = str2;
        this.A0B = str3;
        this.A06 = str4;
        this.A00 = i;
        this.A07 = str5;
        this.A04 = num;
        this.A0E = z;
        this.A05 = str6;
        this.A0D = str7;
        this.A0C = str8;
        this.A08 = str9;
        this.A03 = r3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2487Lcv) {
                C2487Lcv c2487Lcv = (C2487Lcv) obj;
                if (this.A01 != c2487Lcv.A01 || !csz.areEqual(this.A0A, c2487Lcv.A0A) || !csz.areEqual(this.A02, c2487Lcv.A02) || !csz.areEqual(this.A09, c2487Lcv.A09) || !csz.areEqual(this.A0B, c2487Lcv.A0B) || !csz.areEqual(this.A06, c2487Lcv.A06) || this.A00 != c2487Lcv.A00 || !csz.areEqual(this.A07, c2487Lcv.A07) || !csz.areEqual(this.A04, c2487Lcv.A04) || this.A0E != c2487Lcv.A0E || !csz.areEqual(this.A05, c2487Lcv.A05) || !csz.areEqual(this.A0D, c2487Lcv.A0D) || !csz.areEqual(this.A0C, c2487Lcv.A0C) || !csz.areEqual(this.A08, c2487Lcv.A08) || this.A03 != c2487Lcv.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((2n6.A03(this.A0E, (((((((((002.A06(this.A09, (((7Bt.A04(this.A01) + 18o.A03(this.A0A)) * 31) + 002.A04(this.A02)) * 31) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A06)) * 31) + this.A00) * 31) + 18o.A03(this.A07)) * 31) + 002.A04(this.A04)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A0D)) * 31) + 18o.A03(this.A0C)) * 31) + 18o.A03(this.A08)) * 31) + 18l.A04(this.A03);
    }
}
