package X;

import android.view.View;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N1c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6079N1c implements InterfaceC7029Nby {
    public InterfaceC7029Nby A00;
    public AoM A01;

    public static void A00(InterfaceC7029Nby interfaceC7029Nby, AoM aoM, C4713MaP c4713MaP, C5309Mm7 c5309Mm7) {
        aoM.A05(c4713MaP);
        C6079N1c c6079N1c = new C6079N1c();
        c6079N1c.A00 = interfaceC7029Nby;
        c6079N1c.A01 = aoM;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c5309Mm7.A04(c6079N1c);
    }

    @Override // X.InterfaceC7029Nby
    public boolean E5C() {
        return this.A00.E5C();
    }

    @Override // X.InterfaceC7029Nby
    public void Ej9(View view, InterfaceC6707NSb interfaceC6707NSb, AbstractC4347MLs abstractC4347MLs, float f, float f2) {
        AoM aoM = this.A01;
        aoM.A08(4HV.A00(1529));
        String strA14 = 4HW.A14(abstractC4347MLs);
        if (strA14 == null) {
            strA14 = "unknown";
        }
        aoM.A09("entity_type", strA14);
        aoM.A03();
        this.A00.Ej9(view, interfaceC6707NSb, abstractC4347MLs, f, f2);
    }
}
