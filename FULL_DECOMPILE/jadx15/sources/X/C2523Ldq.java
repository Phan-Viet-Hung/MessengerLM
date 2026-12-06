package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.Ldq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2523Ldq extends DataClassSuper {
    public final long A00;
    public final InterfaceC6667NQm A01;
    public final NTO A02;
    public final C2425Lbm A03;
    public final InterfaceC6671NQq A04;
    public final List A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;

    public C2523Ldq(InterfaceC6667NQm interfaceC6667NQm, NTO nto, C2425Lbm c2425Lbm, InterfaceC6671NQq interfaceC6671NQq, List list, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A03 = c2425Lbm;
        this.A05 = list;
        this.A01 = interfaceC6667NQm;
        this.A04 = interfaceC6671NQq;
        this.A00 = j;
        this.A02 = nto;
        this.A06 = z;
        this.A07 = z2;
        this.A09 = z3;
        this.A08 = z4;
    }

    public static /* synthetic */ C2523Ldq A00(InterfaceC6667NQm interfaceC6667NQm, NTO nto, C2523Ldq c2523Ldq, InterfaceC6671NQq interfaceC6671NQq, int i, long j, boolean z, boolean z2) {
        InterfaceC6667NQm interfaceC6667NQm2 = interfaceC6667NQm;
        NTO nto2 = nto;
        InterfaceC6671NQq interfaceC6671NQq2 = interfaceC6671NQq;
        long j2 = j;
        boolean z3 = z;
        boolean z4 = z2;
        C2425Lbm c2425Lbm = c2523Ldq.A03;
        List list = c2523Ldq.A05;
        if ((i & 4) != 0) {
            interfaceC6667NQm2 = c2523Ldq.A01;
        }
        if ((i & 8) != 0) {
            interfaceC6671NQq2 = c2523Ldq.A04;
        }
        if ((i & 16) != 0) {
            j2 = c2523Ldq.A00;
        }
        if ((i & 32) != 0) {
            nto2 = c2523Ldq.A02;
        }
        if ((i & 64) != 0) {
            z3 = c2523Ldq.A06;
        }
        boolean z5 = c2523Ldq.A07;
        boolean z6 = c2523Ldq.A09;
        if ((i & 512) != 0) {
            z4 = c2523Ldq.A08;
        }
        18m.A1C(list, interfaceC6667NQm2, interfaceC6671NQq2);
        return new C2523Ldq(interfaceC6667NQm2, nto2, c2425Lbm, interfaceC6671NQq2, list, j2, z3, z5, z6, z4);
    }

    public static /* synthetic */ C2523Ldq A01(C2523Ldq c2523Ldq, InterfaceC6671NQq interfaceC6671NQq, int i, long j) {
        return A00(null, null, c2523Ldq, interfaceC6671NQq, i, j, false, false);
    }

    public static void A02(C2523Ldq c2523Ldq, InterfaceC6671NQq interfaceC6671NQq, Yoq yoq, int i) {
        yoq.Fpa(A01(c2523Ldq, interfaceC6671NQq, i, 0L));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2523Ldq) {
                C2523Ldq c2523Ldq = (C2523Ldq) obj;
                if (!csz.areEqual(this.A03, c2523Ldq.A03) || !csz.areEqual(this.A05, c2523Ldq.A05) || !csz.areEqual(this.A01, c2523Ldq.A01) || !csz.areEqual(this.A04, c2523Ldq.A04) || this.A00 != c2523Ldq.A00 || !csz.areEqual(this.A02, c2523Ldq.A02) || this.A06 != c2523Ldq.A06 || this.A07 != c2523Ldq.A07 || this.A09 != c2523Ldq.A09 || this.A08 != c2523Ldq.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A08, 2n6.A03(this.A09, 2n6.A03(this.A07, 2n6.A03(this.A06, (Dhl.A03(this.A00, 002.A05(this.A04, 002.A05(this.A01, 002.A05(this.A05, 002.A04(this.A03) * 31)))) + 18l.A04(this.A02)) * 31))));
    }

    public C2523Ldq() {
        this(C5828MwC.A00, null, null, C5840MwO.A00, QJa.A00, 0L, false, false, false, false);
    }
}
