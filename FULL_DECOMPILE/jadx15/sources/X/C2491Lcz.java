package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* JADX INFO: renamed from: X.Lcz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2491Lcz extends DataClassSuper {
    public 7HF A00;
    public 5M9 A01;
    public ThreadThemeInfo A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public static 7HZ A00(C2491Lcz c2491Lcz) {
        return 6jj.A00(c2491Lcz.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2491Lcz) {
                C2491Lcz c2491Lcz = (C2491Lcz) obj;
                if (this.A00 != c2491Lcz.A00 || this.A0B != c2491Lcz.A0B || !csz.areEqual(this.A09, c2491Lcz.A09) || !csz.areEqual(this.A08, c2491Lcz.A08) || !csz.areEqual(this.A06, c2491Lcz.A06) || this.A0A != c2491Lcz.A0A || !csz.areEqual(this.A05, c2491Lcz.A05) || this.A0F != c2491Lcz.A0F || !csz.areEqual(this.A03, c2491Lcz.A03) || !csz.areEqual(this.A04, c2491Lcz.A04) || this.A01 != c2491Lcz.A01 || this.A0E != c2491Lcz.A0E || this.A0D != c2491Lcz.A0D || !csz.areEqual(this.A07, c2491Lcz.A07) || !csz.areEqual(this.A02, c2491Lcz.A02) || this.A0C != c2491Lcz.A0C || this.A0G != c2491Lcz.A0G) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0G, 2n6.A03(this.A0C, (((2n6.A03(this.A0D, 2n6.A03(this.A0E, 002.A05(this.A01, (((2n6.A03(this.A0F, (2n6.A03(this.A0A, (((((2n6.A03(this.A0B, 002.A04(this.A00) * 31) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A04)) * 31))) + 18o.A03(this.A07)) * 31) + 18l.A04(this.A02)) * 31));
    }
}
