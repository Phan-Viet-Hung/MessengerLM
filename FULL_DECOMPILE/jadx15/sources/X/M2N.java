package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M2N extends 9Sz {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M2N(int i, Object obj, Object obj2, Object obj3) {
        super(false);
        this.$t = i;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = obj;
    }

    public Class A02() {
        return 7tr.class;
    }

    public /* bridge */ /* synthetic */ void A03(VeL veL) {
        int i = this.$t;
        7tr r6 = (7tr) veL;
        csz.A0n(r6);
        7u1 r1 = r6.A01;
        7u1 r0 = 7u1.A08;
        if (i == 0) {
            if (r1 == r0 && csz.areEqual(Fv3.A0w(this.A00), this.A02)) {
                Fv3.A1W(this.A01);
                return;
            }
            return;
        }
        if (r1 == r0) {
            Fv3.A1W(this.A01);
            C3492Ltw c3492Ltw = (C3492Ltw) this.A02;
            c3492Ltw.A08.A0P((FbUserSession) this.A00, 2, c3492Ltw.A06.A09);
        } else if (r1 == 7u1.A06) {
            C3492Ltw c3492Ltw2 = (C3492Ltw) this.A02;
            c3492Ltw2.A08.A0F(c3492Ltw2.A06.A09, 2);
        }
    }
}
