package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MsP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5593MsP implements NS4 {
    public final ady A00;
    public final EnumC4250MHz A01;
    public final EnumC4106MCa A02;

    public C5593MsP(ady adyVar, EnumC4250MHz enumC4250MHz, EnumC4106MCa enumC4106MCa) {
        this.A00 = adyVar;
        this.A01 = enumC4250MHz;
        this.A02 = enumC4106MCa;
    }

    @Override // X.NS4
    public MWK E9D(1PS r3, boolean z) {
        C1844LHx c1844LHx = new C1844LHx(r3);
        c1844LHx.A00 = true;
        c1844LHx.A0X(this.A00);
        c1844LHx.A0Z(this.A01);
        EnumC4128MCx enumC4128MCx = this.A02.color;
        csz.A0n(enumC4128MCx);
        c1844LHx.A0a(enumC4128MCx.color);
        c1844LHx.A00 = z;
        if (((AbstractC1828LGu) c1844LHx).A03 == null) {
            c1844LHx.A0V();
        }
        if (c1844LHx.A04 == null) {
            c1844LHx.A0a(EnumC4128MCx.A03.color);
        }
        if (!c1844LHx.A00) {
            c1844LHx.A0a(1js.A0f);
        }
        c1844LHx.A0Y(EnumC4248MHx.SIZE_24);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new MWK(c1844LHx);
    }
}
