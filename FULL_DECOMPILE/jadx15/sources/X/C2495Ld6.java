package X;

import android.net.Uri;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;

/* JADX INFO: renamed from: X.Ld6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2495Ld6 extends DataClassSuper {
    public final int A00;
    public final int A01;
    public final Uri A02;
    public final Uri A03;
    public final Uri A04;
    public final Uri A05;
    public final Uri A06;
    public final acE A07;
    public final 5ve A08;
    public final JG2 A09;
    public final GCo A0A;
    public final ThreadKey A0B;
    public final Integer A0C;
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
    public final String A0P;
    public final String A0Q;
    public final String A0R;
    public final List A0S;
    public final List A0T;
    public final java.util.Map A0U;
    public final 02y A0V;
    public final 02y A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final boolean A0e;
    public final boolean A0f;
    public final boolean A0g;

    public C2495Ld6(Uri uri, Uri uri2, Uri uri3, Uri uri4, Uri uri5, acE ace, 5ve r10, JG2 jg2, GCo gCo, ThreadKey threadKey, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, List list, List list2, java.util.Map map, 02y r33, 02y r34, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        csz.A0j(str3);
        csz.A0q(list2, 28);
        this.A0B = threadKey;
        this.A0I = str;
        this.A0D = str2;
        this.A05 = uri;
        this.A03 = uri2;
        this.A02 = uri3;
        this.A0H = str3;
        this.A0K = str4;
        this.A01 = i;
        this.A0d = z;
        this.A0Z = z2;
        this.A0A = gCo;
        this.A0L = str5;
        this.A08 = r10;
        this.A0E = str6;
        this.A0J = str7;
        this.A0P = str8;
        this.A0Q = str9;
        this.A0R = str10;
        this.A0F = str11;
        this.A0G = str12;
        this.A0M = str13;
        this.A0N = str14;
        this.A0O = str15;
        this.A0f = z3;
        this.A0e = z4;
        this.A0T = list;
        this.A00 = i2;
        this.A0S = list2;
        this.A0U = map;
        this.A09 = jg2;
        this.A07 = ace;
        this.A0a = z5;
        this.A0b = z6;
        this.A06 = uri4;
        this.A04 = uri5;
        this.A0W = r33;
        this.A0V = r34;
        this.A0C = num;
        this.A0Y = z7;
        this.A0c = z8;
        this.A0X = z9;
        this.A0g = z10;
    }

    public final boolean A00() {
        return (this.A02 == null || this.A03 == null) ? false : true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2495Ld6) {
                C2495Ld6 c2495Ld6 = (C2495Ld6) obj;
                if (!csz.areEqual(this.A0B, c2495Ld6.A0B) || !csz.areEqual(this.A0I, c2495Ld6.A0I) || !csz.areEqual(this.A0D, c2495Ld6.A0D) || !csz.areEqual(this.A05, c2495Ld6.A05) || !csz.areEqual(this.A03, c2495Ld6.A03) || !csz.areEqual(this.A02, c2495Ld6.A02) || !csz.areEqual(this.A0H, c2495Ld6.A0H) || !csz.areEqual(this.A0K, c2495Ld6.A0K) || this.A01 != c2495Ld6.A01 || this.A0d != c2495Ld6.A0d || this.A0Z != c2495Ld6.A0Z || !csz.areEqual(this.A0A, c2495Ld6.A0A) || !csz.areEqual(this.A0L, c2495Ld6.A0L) || this.A08 != c2495Ld6.A08 || !csz.areEqual(this.A0E, c2495Ld6.A0E) || !csz.areEqual(this.A0J, c2495Ld6.A0J) || !csz.areEqual(this.A0P, c2495Ld6.A0P) || !csz.areEqual(this.A0Q, c2495Ld6.A0Q) || !csz.areEqual(this.A0R, c2495Ld6.A0R) || !csz.areEqual(this.A0F, c2495Ld6.A0F) || !csz.areEqual(this.A0G, c2495Ld6.A0G) || !csz.areEqual(this.A0M, c2495Ld6.A0M) || !csz.areEqual(this.A0N, c2495Ld6.A0N) || !csz.areEqual(this.A0O, c2495Ld6.A0O) || this.A0f != c2495Ld6.A0f || this.A0e != c2495Ld6.A0e || !csz.areEqual(this.A0T, c2495Ld6.A0T) || this.A00 != c2495Ld6.A00 || !csz.areEqual(this.A0S, c2495Ld6.A0S) || !csz.areEqual(this.A0U, c2495Ld6.A0U) || this.A09 != c2495Ld6.A09 || this.A07 != c2495Ld6.A07 || this.A0a != c2495Ld6.A0a || this.A0b != c2495Ld6.A0b || !csz.areEqual(this.A06, c2495Ld6.A06) || !csz.areEqual(this.A04, c2495Ld6.A04) || !csz.areEqual(this.A0W, c2495Ld6.A0W) || !csz.areEqual(this.A0V, c2495Ld6.A0V) || !csz.areEqual(this.A0C, c2495Ld6.A0C) || this.A0Y != c2495Ld6.A0Y || this.A0c != c2495Ld6.A0c || this.A0X != c2495Ld6.A0X || this.A0g != c2495Ld6.A0g) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0g, 2n6.A03(this.A0X, 2n6.A03(this.A0c, 2n6.A03(this.A0Y, (((((((((2n6.A03(this.A0b, 2n6.A03(this.A0a, (((002.A05(this.A0U, 002.A05(this.A0S, (002.A05(this.A0T, 2n6.A03(this.A0e, 2n6.A03(this.A0f, (((((((((((((((((((((((002.A05(this.A0A, 2n6.A03(this.A0Z, 2n6.A03(this.A0d, (((002.A06(this.A0H, (((((((((18k.A07(this.A0B) + 18o.A03(this.A0I)) * 31) + 18o.A03(this.A0D)) * 31) + 002.A04(this.A05)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A02)) * 31) + 18o.A03(this.A0K)) * 31) + this.A01) * 31))) + 18o.A03(this.A0L)) * 31) + 002.A04(this.A08)) * 31) + 18o.A03(this.A0E)) * 31) + 18o.A03(this.A0J)) * 31) + 18o.A03(this.A0P)) * 31) + 18o.A03(this.A0Q)) * 31) + 18o.A03(this.A0R)) * 31) + 18o.A03(this.A0F)) * 31) + 18o.A03(this.A0G)) * 31) + 18o.A03(this.A0M)) * 31) + 18o.A03(this.A0N)) * 31) + 18o.A03(this.A0O)) * 31))) + this.A00) * 31)) + 002.A04(this.A09)) * 31) + 002.A04(this.A07)) * 31)) + 002.A04(this.A06)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A0W)) * 31) + 002.A04(this.A0V)) * 31) + 18l.A04(this.A0C)) * 31))));
    }
}
