package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2632Lg3 extends 1NX {
    public boolean A00;

    public 1Jx render(2Gk r27) {
        1PS r5 = Fv3.A0N(r27);
        Object objA0L = r5.A0L(C5090Mgp.class);
        if (objA0L == null) {
            throw 001.A0Q("Required value was null.");
        }
        Object objA0L2 = r5.A0L(C5283MlA.class);
        if (objA0L2 == null) {
            throw 001.A0Q("Required value was null.");
        }
        2JS r8 = 2JS.A04;
        2JR r9 = 2JR.A03;
        1Rt r3 = 20Y.A0X(20Y.A0S(2QL.A0R(1Rt.A02, r8), "language_picker"), new SlU(78, objA0L, objA0L2, r27), this.A00);
        ArrayList arrayListA0z = 001.A0z();
        String displayName = AbstractC4942MeC.A00(r5.A0B).getDisplayName();
        csz.A0a(displayName);
        Integer num = 0Rv.A0j;
        arrayListA0z.add(new C3430Lsw(3IL.A0i, null, 1QN.A07, displayName, num, 0, 2J6.A07(), 2J6.A09(), false));
        return new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r8, r9, (5tT) null, (String) null, arrayListA0z, false);
    }
}
