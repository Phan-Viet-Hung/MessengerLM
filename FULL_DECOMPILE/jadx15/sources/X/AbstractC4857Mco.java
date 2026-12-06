package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mco, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4857Mco {
    public final L7A A00;
    public final 1Rt A01;

    public AbstractC4857Mco(L7A l7a, 1Rt r2) {
        this.A01 = r2;
        this.A00 = l7a;
    }

    public AbstractC4857Mco A0F(L7A l7a, 1Rt r5) {
        boolean z = this instanceof L78;
        1Rt r1 = this.A01.A00(r5);
        if (z) {
            if (l7a == null) {
                l7a = this.A00;
            }
            csz.A0q(l7a, 1);
            return new L78(l7a, r1);
        }
        if (l7a == null) {
            l7a = this.A00;
        }
        csz.A0o(l7a);
        return new C1836LHj(l7a, r1);
    }

    public final AbstractC4857Mco A0G(CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        1Rt r1 = 2Jv.A07(1Rt.A02, charSequence);
        L7A l7a = this.A00;
        java.util.Map map = l7a.A06;
        if (charSequence == null) {
            charSequence2 = l7a.A04;
        }
        return A0F(new L7A(l7a.A00, l7a.A01, l7a.A02, charSequence2, l7a.A03, l7a.A05, map), r1);
    }

    public final AbstractC4857Mco A0H(Object obj) {
        return A0F(null, 20Y.A0R(1Rt.A02, obj));
    }

    public final AbstractC4857Mco A0I(String str) {
        return A0F(null, 20Y.A0S(1Rt.A02, str));
    }

    public final AbstractC4857Mco A0J(Function1 function1) {
        return A0F(null, 2QR.A04(1Rt.A02, function1));
    }
}
