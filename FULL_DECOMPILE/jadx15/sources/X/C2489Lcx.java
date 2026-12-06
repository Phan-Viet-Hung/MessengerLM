package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.Lcx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2489Lcx extends DataClassSuper {
    public final int A00;
    public final int A01;
    public final long A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final List A09;
    public final java.util.Map A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;

    public C2489Lcx(String str, String str2, String str3, String str4, String str5, String str6, List list, java.util.Map map, int i, int i2, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        csz.A0d(list);
        this.A06 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A03 = str4;
        this.A0C = z;
        this.A07 = str5;
        this.A02 = j;
        this.A00 = i;
        this.A0B = z2;
        this.A01 = i2;
        this.A09 = list;
        this.A0A = map;
        this.A08 = str6;
        this.A0E = z3;
        this.A0D = z4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2489Lcx) {
                C2489Lcx c2489Lcx = (C2489Lcx) obj;
                if (!csz.areEqual(this.A06, c2489Lcx.A06) || !csz.areEqual(this.A04, c2489Lcx.A04) || !csz.areEqual(this.A05, c2489Lcx.A05) || !csz.areEqual(this.A03, c2489Lcx.A03) || this.A0C != c2489Lcx.A0C || !csz.areEqual(this.A07, c2489Lcx.A07) || this.A02 != c2489Lcx.A02 || this.A00 != c2489Lcx.A00 || this.A0B != c2489Lcx.A0B || this.A01 != c2489Lcx.A01 || !csz.areEqual(this.A09, c2489Lcx.A09) || !csz.areEqual(this.A0A, c2489Lcx.A0A) || !csz.areEqual(this.A08, c2489Lcx.A08) || this.A0E != c2489Lcx.A0E || this.A0D != c2489Lcx.A0D) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0D, 2n6.A03(this.A0E, (002.A05(this.A0A, 002.A05(this.A09, (2n6.A03(this.A0B, (Dhl.A03(this.A02, 002.A06(this.A07, 2n6.A03(this.A0C, (002.A06(this.A05, 002.A06(this.A04, 18k.A0A(this.A06))) + 18o.A03(this.A03)) * 31))) + this.A00) * 31) + this.A01) * 31)) + 4HW.A07(this.A08)) * 31));
    }
}
