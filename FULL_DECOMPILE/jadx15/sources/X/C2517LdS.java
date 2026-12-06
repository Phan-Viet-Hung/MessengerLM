package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LdS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2517LdS extends DataClassSuper {
    public static final 1Rt A07;
    public static final 1Rt A08;
    public final 5nA A00;
    public final 1Rt A01;
    public final EnumC4065MAk A02;
    public final EnumC4065MAk A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    static {
        20X r2 = 1Rt.A02;
        A07 = 2Jv.A01(20Y.A0b(20Y.A0e(20Y.A0E(20Y.A0C(r2, 0.0f), 0.2f), false), false));
        A08 = 2QL.A0B(2QL.A06(r2), 1S9.A06(9221401712017801216L));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
    public C2517LdS(5nA r4, EnumC4065MAk enumC4065MAk, EnumC4065MAk enumC4065MAk2, boolean z) {
        boolean z2;
        csz.A0f(r4);
        this.A02 = enumC4065MAk;
        this.A03 = enumC4065MAk2;
        this.A00 = r4;
        this.A06 = z;
        EnumC4065MAk enumC4065MAk3 = EnumC4065MAk.SEND;
        if (enumC4065MAk == enumC4065MAk3) {
            z2 = z;
        }
        this.A04 = z2;
        this.A05 = enumC4065MAk2 != enumC4065MAk3;
        this.A01 = enumC4065MAk2 == EnumC4065MAk.ICONS ? null : A08;
    }

    public final 1Rt A00(1PS r4, String str) {
        csz.A0n(r4);
        1Rt r2 = 4bK.A02(r4, 1Rt.A02, str);
        return this.A02 != EnumC4065MAk.ICONS ? r2.A00(A07) : r2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2517LdS) {
                C2517LdS c2517LdS = (C2517LdS) obj;
                if (this.A02 != c2517LdS.A02 || this.A03 != c2517LdS.A03 || !csz.areEqual(this.A00, c2517LdS.A00) || this.A06 != c2517LdS.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A06, 002.A05(this.A00, 002.A05(this.A03, 18k.A07(this.A02))));
    }
}
