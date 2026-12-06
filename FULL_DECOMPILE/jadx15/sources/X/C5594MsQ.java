package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MsQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5594MsQ implements NS5 {
    public ady A00;
    public EnumC4250MHz A01;
    public MCd A02;

    @Override // X.NS5
    public MWL FaC(1PS r5, boolean z, boolean z2) {
        C1842LHu c1842LHu = new C1842LHu(r5);
        c1842LHu.A0X(this.A00);
        c1842LHu.A06 = false;
        if (((AbstractC1828LGu) c1842LHu).A03 == null) {
            c1842LHu.A0V();
        }
        c1842LHu.A0Y(EnumC4248MHx.SIZE_24);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC4129MCy enumC4129MCy = this.A02.addOnIconSize;
        EnumC4250MHz enumC4250MHz = this.A01;
        csz.A0o(enumC4129MCy);
        csz.A0f(enumC4250MHz);
        c1842LHu.A0a(1js.A29);
        c1842LHu.A0Y(enumC4129MCy.fbIconSize);
        c1842LHu.A0Z(enumC4250MHz);
        return MWL.A00(c1842LHu);
    }
}
