package X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.Lz7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3810Lz7 extends 3DI {

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A00;

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A01;

    public C3810Lz7() {
        super("AppointmentDetailSection");
    }

    public 2CY A0H(2Ae r5) {
        1Jx r0 = this.A01;
        1Jx r3 = this.A00;
        csz.A0n(r5);
        csz.A0o(r0);
        2CX r2 = new 2CX();
        2kY r1 = 2kX.A00(r5);
        r1.A05(r0);
        r1.A07("header");
        r2.A00(r1);
        if (r3 != null) {
            2kY r4 = 2kX.A00(r5);
            r4.A05(r3);
            r4.A07("body");
            r2.A00(r4);
        }
        return r2.A00;
    }

    public /* bridge */ /* synthetic */ 3DI A0d(boolean z) {
        C3810Lz7 c3810Lz7 = (C3810Lz7) super.A0d(z);
        1Jx r0 = c3810Lz7.A00;
        c3810Lz7.A00 = r0 != null ? r0.makeShallowCopy() : null;
        1Jx r1 = c3810Lz7.A01;
        c3810Lz7.A01 = r1 != null ? r1.makeShallowCopy() : null;
        return c3810Lz7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (X.1QF.A05(r1, r0) == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean A0f(X.3DI r5) {
        /*
            r4 = this;
            r3 = 1
            if (r4 == r5) goto L32
            r2 = 0
            if (r5 == 0) goto L1e
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r0 = r5.getClass()
            if (r1 != r0) goto L1e
            X.Lz7 r5 = (X.C3810Lz7) r5
            X.1Jx r1 = r4.A00
            X.1Jx r0 = r5.A00
            if (r1 == 0) goto L1f
            boolean r0 = X.1QF.A05(r1, r0)
            if (r0 != 0) goto L22
        L1e:
            return r2
        L1f:
            if (r0 == 0) goto L22
            return r2
        L22:
            X.1Jx r1 = r4.A01
            X.1Jx r0 = r5.A01
            if (r1 == 0) goto L2f
            boolean r0 = X.1QF.A05(r1, r0)
            if (r0 != 0) goto L32
            return r2
        L2f:
            if (r0 == 0) goto L32
            return r2
        L32:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C3810Lz7.A0f(X.3DI):boolean");
    }
}
