package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LGZ extends LH3 {
    public int A00;
    public ANb A01;
    public C4967Meb A02;
    public EnumC4154MDx A03;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        if (this.A01 == null) {
            throw 001.A0Q("Required value was null.");
        }
        if (this.A03 == null) {
            throw 001.A0Q("Required value was null.");
        }
        this.A02.equals(C4967Meb.A00);
        1PS r1 = super.A02;
        2Ib r6 = 2IW.A00(r1);
        ANb aNb = this.A01;
        if (aNb == null) {
            throw 001.A0Q("Required value was null.");
        }
        EnumC4154MDx enumC4154MDx = this.A03;
        r6.A24(new C3308Lqy(aNb, enumC4154MDx.fdsShapeType, Fv6.A0J(Fv5.A0P(1Rt.A02, this.A00), this.A00), r1.A0E.A03(enumC4154MDx.glimmerBorderRadius)));
        return r6;
    }
}
