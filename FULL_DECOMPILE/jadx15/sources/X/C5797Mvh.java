package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mvh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5797Mvh implements InterfaceC0806Kpw {
    public final int $t;
    public final Object A00;

    public C5797Mvh(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0806Kpw
    public void FEB() throws 0S4 {
        09m r0;
        switch (this.$t) {
            case 0:
                r0 = ((C4606MWf) this.A00).A00;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                r0 = (09m) this.A00;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((C3472Ltc) this.A00).A00.onBackPressed();
                return;
            case 3:
                C2997Llx c2997Llx = (C2997Llx) this.A00;
                c2997Llx.A04.invoke(1L);
                c2997Llx.A03.invoke();
                return;
            case 4:
                ((Iyw) this.A00).A09.A00.EPP();
                return;
            default:
                ((C3120Lnw) this.A00).A02.EUD();
                return;
        }
        r0.A1O();
    }
}
