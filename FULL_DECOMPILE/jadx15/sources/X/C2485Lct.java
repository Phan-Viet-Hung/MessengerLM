package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lct, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2485Lct extends DataClassSuper {
    public Integer A00;
    public final 1i4 A01;
    public final C4677MYz A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final Function1 A08;
    public final Function1 A09;
    public final int A0A;

    public C2485Lct(1i4 r1, C4677MYz c4677MYz, Integer num, String str, String str2, String str3, String str4, String str5, Function1 function1, Function1 function2, int i) {
        csz.A0o(str2);
        csz.A0g(str3);
        this.A04 = str;
        this.A07 = str2;
        this.A01 = r1;
        this.A03 = str3;
        this.A05 = str4;
        this.A06 = str5;
        this.A0A = i;
        this.A08 = function1;
        this.A09 = function2;
        this.A00 = num;
        this.A02 = c4677MYz;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2485Lct) {
                C2485Lct c2485Lct = (C2485Lct) obj;
                if (!csz.areEqual(this.A04, c2485Lct.A04) || !csz.areEqual(this.A07, c2485Lct.A07) || this.A01 != c2485Lct.A01 || !csz.areEqual(this.A03, c2485Lct.A03) || !csz.areEqual(this.A05, c2485Lct.A05) || !csz.areEqual(this.A06, c2485Lct.A06) || this.A0A != c2485Lct.A0A || !csz.areEqual(this.A08, c2485Lct.A08) || !csz.areEqual(this.A09, c2485Lct.A09) || !csz.areEqual(this.A00, c2485Lct.A00) || !csz.areEqual(this.A02, c2485Lct.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.A09, 002.A05(this.A08, AbstractC1600L6t.A06((((002.A06(this.A03, (002.A06(this.A07, 18k.A0A(this.A04)) + 002.A04(this.A01)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A06)) * 31, this.A0A))) + 002.A04(this.A00)) * 31) + 18l.A04(this.A02);
    }
}
