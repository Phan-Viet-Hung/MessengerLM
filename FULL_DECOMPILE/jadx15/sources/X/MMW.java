package X;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMW {
    public C4439MPo A00;
    public 37y A01;
    public CharSequence A02;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r3 = 1
            if (r4 == r5) goto L31
            r2 = 0
            if (r5 == 0) goto L22
            boolean r0 = r5 instanceof X.MMW
            if (r0 == 0) goto L22
            X.MMW r5 = (X.MMW) r5
            X.37y r1 = r4.A01
            X.37y r0 = r5.A01
            boolean r0 = X.csz.areEqual(r1, r0)
            if (r0 == 0) goto L22
            X.MPo r1 = r4.A00
            X.MPo r0 = r5.A00
            if (r1 == 0) goto L23
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L26
        L22:
            return r2
        L23:
            if (r0 == 0) goto L26
            return r2
        L26:
            java.lang.CharSequence r1 = r4.A02
            java.lang.CharSequence r0 = r5.A02
            boolean r0 = X.1Ux.A02(r1, r0)
            if (r0 != 0) goto L31
            return r2
        L31:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.MMW.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A00, this.A02, getClass()});
    }
}
