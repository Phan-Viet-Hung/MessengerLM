package X;

import android.text.SpannableString;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.Lc9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2442Lc9 extends DataClassSuper {
    public SpannableString A00;
    public String A01;
    public String A02;
    public List A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2442Lc9) {
                C2442Lc9 c2442Lc9 = (C2442Lc9) obj;
                if (!csz.areEqual(this.A02, c2442Lc9.A02) || !csz.areEqual(this.A01, c2442Lc9.A01) || this.A08 != c2442Lc9.A08 || this.A07 != c2442Lc9.A07 || this.A0B != c2442Lc9.A0B || this.A0A != c2442Lc9.A0A || this.A09 != c2442Lc9.A09 || !csz.areEqual(this.A00, c2442Lc9.A00) || this.A05 != c2442Lc9.A05 || this.A04 != c2442Lc9.A04 || this.A06 != c2442Lc9.A06 || !csz.areEqual(this.A03, c2442Lc9.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 2n6.A03(this.A06, 2n6.A03(this.A04, 2n6.A03(this.A05, (2n6.A03(this.A09, 2n6.A03(this.A0A, 2n6.A03(this.A0B, 2n6.A03(this.A07, 2n6.A03(this.A08, 002.A06(this.A01, 18k.A0A(this.A02))))))) + 002.A04(this.A00)) * 31))));
    }
}
