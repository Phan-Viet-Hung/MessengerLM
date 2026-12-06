package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.LzC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3815LzC extends 3DI {
    public static final MZ2 A03 = new MZ2();

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public QN9 A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Integer A02;

    public C3815LzC() {
        super("DogfoodingAssistantBottomSheetSection");
    }

    public 2CY A0H(2Ae r9) {
        C3786Lyj c3786Lyj = (C3786Lyj) ((3DI) this).A03;
        MZ2 mz2 = A03;
        FbUserSession fbUserSession = this.A00;
        QN9 qn9 = this.A01;
        Integer num = this.A02;
        int i = c3786Lyj.A01;
        int i2 = c3786Lyj.A00;
        18n.A1B(r9, fbUserSession, qn9, num);
        return mz2.A00(r9, fbUserSession, qn9, num, i, i2);
    }

    public Object A0I(5nA r10, Object obj) {
        if (r10.A01 != 1935729872) {
            return null;
        }
        1K1 r0 = r10.A00;
        C3815LzC c3815LzC = r0.A01;
        2Ae r3 = r0.A00;
        C3815LzC c3815LzC2 = c3815LzC;
        C3786Lyj c3786Lyj = (C3786Lyj) ((3DI) this).A03;
        return A03.A00(r3, c3815LzC2.A00, c3815LzC2.A01, c3815LzC2.A02, c3786Lyj.A01, c3786Lyj.A00);
    }

    public void A0M(2vS r2, 2vS r3) {
        C3786Lyj c3786Lyj = (C3786Lyj) r2;
        C3786Lyj c3786Lyj2 = (C3786Lyj) r3;
        c3786Lyj2.A00 = c3786Lyj.A00;
        c3786Lyj2.A01 = c3786Lyj.A01;
    }

    public void A0S(2Ae r6) {
        int i;
        NUC nuc;
        NUB nubBkE;
        NUA nuaDRa;
        ImmutableList immutableListCQb;
        C3786Lyj c3786Lyj = (C3786Lyj) ((3DI) this).A03;
        QN9 qn9 = this.A01;
        csz.A0g(qn9);
        GraphQLResult graphQLResult = qn9.A02;
        if (graphQLResult == null || (nuc = (NUC) ((5BA) graphQLResult).A03) == null || (nubBkE = nuc.BkE()) == null || (nuaDRa = nubBkE.AEW().DRa()) == null || (immutableListCQb = nuaDRa.CQb()) == null) {
            i = 0;
        } else {
            int size = immutableListCQb.size();
            i = 0;
            while (i < size) {
                Object obj = immutableListCQb.get(i);
                csz.A0a(obj);
                if (!((InterfaceC6955Nak) obj).DwY()) {
                    i++;
                }
            }
            i = 0;
        }
        c3786Lyj.A01 = 4HW.A00(i);
        c3786Lyj.A00 = 0;
    }

    public /* bridge */ /* synthetic */ 2vS A0b() {
        return new C3786Lyj();
    }

    public /* bridge */ /* synthetic */ 3DI A0d(boolean z) {
        3DI r1 = super.A0d(z);
        if (!z) {
            r1.A03 = new C3786Lyj();
        }
        return r1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean A0f(X.3DI r5) {
        /*
            r4 = this;
            r3 = 1
            if (r4 == r5) goto L42
            r2 = 0
            if (r5 == 0) goto L1e
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r0 = r5.getClass()
            if (r1 != r0) goto L1e
            X.LzC r5 = (X.C3815LzC) r5
            java.lang.Integer r1 = r4.A02
            java.lang.Integer r0 = r5.A02
            if (r1 == 0) goto L1f
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L22
        L1e:
            return r2
        L1f:
            if (r0 == 0) goto L22
            return r2
        L22:
            com.facebook.auth.usersession.FbUserSession r1 = r4.A00
            com.facebook.auth.usersession.FbUserSession r0 = r5.A00
            if (r1 == 0) goto L2f
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L32
            return r2
        L2f:
            if (r0 == 0) goto L32
            return r2
        L32:
            X.QN9 r1 = r4.A01
            X.QN9 r0 = r5.A01
            if (r1 == 0) goto L3f
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L42
            return r2
        L3f:
            if (r0 == 0) goto L42
            return r2
        L42:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C3815LzC.A0f(X.3DI):boolean");
    }
}
