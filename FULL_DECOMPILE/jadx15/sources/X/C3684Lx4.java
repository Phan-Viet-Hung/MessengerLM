package X;

/* JADX INFO: renamed from: X.Lx4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3684Lx4 extends 579 {
    public static final Fuk A05;
    public float A00;
    public 1Rt A01;
    public AbstractC4520MSx A02;
    public Fuk A03;
    public boolean A04;

    static {
        N1D n1d = new N1D();
        n1d.A00 = 0.0f;
        n1d.A01 = 0.0f;
        A05 = Dhh.A0y(n1d);
    }

    public 2L5 A08(2Ks r9) {
        csz.A0q(r9, 0);
        r9.A09(-1314732539, 0);
        try {
            Fuk fuk = this.A03;
            if (fuk == null) {
                fuk = A05;
            }
            r9.A09(1130888989, 0);
            try {
                1PX r4 = (1PX) Fv4.A0i(r9, 2Vk.A01(r9, C6557NMf.A02(fuk, 105), 1OA.A00));
                r9.A09(1130888990, 0);
                5zU r3 = 7HU.A00(r9, 1Eu.A00);
                r9.A07();
                r9.A09(1130888991, 0);
                2Vw.A00(r9, new Fe1(16, r3, r4, fuk), new Object[]{fuk});
                r9.A07();
                r9.A07();
                r9.A09(-1314732538, 0);
                1PX r5 = 4qk.A00(r9, r4, C6607NOe.A02(32));
                return AbstractC1600L6t.A0Q(20Y.A0S(2QL.A04(1Rt.A02), "VoiceBarsEmbodimentView").A00(this.A01), C5959MyK.A00, AbstractC1602L6v.A0o(r9, AbstractC1603L6w.A0a(new f2J(r9), true), new C6605NOc(13, r5, this, r9)));
            } finally {
                r9.A07();
            }
        } catch (Throwable th) {
            r9.A07();
            throw th;
        }
    }
}
