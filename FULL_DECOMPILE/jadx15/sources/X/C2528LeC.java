package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LeC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2528LeC extends DataClassSuper implements NS5 {
    public final MDy A00;
    public final MEC A01;
    public final EnumC4139MDi A02;
    public final String A03;
    public final Function1 A04;
    public final boolean A05 = true;

    public C2528LeC(MDy mDy, MEC mec, EnumC4139MDi enumC4139MDi, String str, Function1 function1) {
        this.A03 = str;
        this.A04 = function1;
        this.A01 = mec;
        this.A00 = mDy;
        this.A02 = enumC4139MDi;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // X.NS5
    public MWL FaC(1PS r6, boolean z, boolean z2) {
        boolean z3;
        LGI lgi = new LGI(r6);
        String str = this.A03;
        lgi.A0a(str);
        lgi.A0A = false;
        lgi.A0X(this.A01);
        Function1 function1 = this.A04;
        lgi.A07 = function1 == null ? null : new 2LP((1PS) null, (Function0) null, function1);
        lgi.A0P(str);
        if (z) {
            z3 = this.A05;
        }
        lgi.A0B = z3;
        ((AbstractC1833LGz) lgi).A03 = null;
        ((AbstractC1833LGz) lgi).A00 = lgi.A0A(null);
        lgi.A0W(this.A00);
        lgi.A0Y(this.A02);
        return MWL.A00(lgi);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2528LeC) {
                C2528LeC c2528LeC = (C2528LeC) obj;
                if (!csz.areEqual(this.A03, c2528LeC.A03) || !csz.areEqual(this.A04, c2528LeC.A04) || this.A01 != c2528LeC.A01 || this.A05 != c2528LeC.A05 || this.A00 != c2528LeC.A00 || this.A02 != c2528LeC.A02 || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 2n6.A03(this.A05, 002.A05(this.A01, (18k.A0A(this.A03) + 002.A04(this.A04)) * 31)) * 31;
        int iA00 = 2n6.A00();
        return (002.A05(this.A02, 002.A05(this.A00, (iA03 + iA00) * 31)) * 31 * 31) + iA00;
    }
}
