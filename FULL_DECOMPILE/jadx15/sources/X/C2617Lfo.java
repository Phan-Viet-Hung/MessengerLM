package X;

/* JADX INFO: renamed from: X.Lfo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2617Lfo extends 1NX {
    public Vln A00;

    public 1Jx render(2Gk r11) {
        ANc aNcValueOf;
        ANe aNe;
        Vln vln = this.A00;
        int i = vln.getInt(49, 0);
        String strD9y = vln.D9y(55, "DEFAULT");
        csz.A0a(strD9y);
        String strD9y2 = vln.D9y(43, "LIGHT");
        csz.A0a(strD9y2);
        boolean z = vln.getBoolean(44, false);
        int iA00 = AbstractC4978Mem.A00(vln.BlD(45, 0.0f));
        Integer num = 0Rv.A00;
        try {
            if (!strD9y.equals("DEFAULT")) {
                if (!strD9y.equals("BACKGROUND")) {
                    throw 001.A0O(strD9y);
                }
                num = 0Rv.A01;
            }
        } catch (Exception unused) {
        }
        try {
            aNcValueOf = ANc.valueOf(strD9y2);
        } catch (Exception unused2) {
            aNcValueOf = ANc.A04;
        }
        csz.A0q(aNcValueOf, 0);
        ANb aNb = new ANb(aNcValueOf, num, i, 200);
        if (z) {
            aNe = ANe.A02;
        } else {
            aNe = iA00 == 0 ? ANe.A03 : ANe.A04;
        }
        return new C3308Lqy(aNb, aNe, 1Rt.A02, iA00);
    }
}
