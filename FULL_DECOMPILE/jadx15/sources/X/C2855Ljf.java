package X;

/* JADX INFO: renamed from: X.Ljf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2855Ljf extends 1NX {
    public float A00;
    public int A01;
    public int A02;
    public int A03;

    public 1Jx render(2Gk r19) {
        csz.A0q(r19, 0);
        int i = this.A03;
        long jA04 = Fv3.A04(i);
        1PW r3 = r19.A0D.A0E;
        float fA08 = AbstractC1600L6t.A08(r3, 1, jA04);
        int i2 = this.A01;
        float fA09 = AbstractC1600L6t.A08(r3, 1, Fv3.A04(i2));
        float fA010 = AbstractC1600L6t.A08(r3, 1, Fv3.A03(this.A00));
        r19.A09(-1872762255, 0);
        try {
            LAO lao = (LAO) 2Gp.A00(r19, new C6517NKr(this, fA08, fA09, fA010), new Object[]{Integer.valueOf(this.A02), Float.valueOf(fA08), Float.valueOf(fA09), Float.valueOf(fA010)});
            float f = i2 * 1.5f;
            1Rt r7 = AbstractC1600L6t.A0S();
            long jA03 = Fv3.A03(i - f);
            long jA05 = Fv3.A03((-i) - f);
            long jA06 = Fv3.A03(-f);
            return new 2IP(20Y.A02(lao, 2QL.A0O(r7, 1S9.A06(jA06), 1S9.A06(jA03), 1S9.A06(jA06), 1S9.A06(jA05))), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        } finally {
            r19.A07();
        }
    }
}
