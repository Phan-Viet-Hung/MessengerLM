package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.N6m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6208N6m implements InterfaceC6716NSk {
    public final int $t;
    public final Object A00;

    public C6208N6m(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static C3246Lpy A00(C5341Mml c5341Mml, Object obj, int i) {
        return new C3246Lpy(c5341Mml, new C6208N6m(obj, i));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC6716NSk
    public void ErJ() {
        0V3 r0;
        C6055N0d c6055N0dA01;
        C6055N0d c6055N0dA02;
        NR8 nr8;
        C6024MzY c6024MzY;
        C6055N0d c6055N0d;
        switch (this.$t) {
            case 0:
                c6055N0dA02 = M41.A01((M41) this.A00);
                nr8 = c6055N0dA02.A00;
                if (nr8 instanceof C6024MzY) {
                    ((C6024MzY) nr8).A01(null);
                    return;
                } else {
                    if (nr8 instanceof AbstractC6054N0c) {
                        ((AbstractC6054N0c) nr8).A00();
                        return;
                    }
                    return;
                }
            case TonePalette.NEUTRAL /* 1 */:
                LDO ldo = ((C2637Lg9) this.A00).A00;
                C6085N1j c6085N1j = (C6085N1j) ldo.A02.A01;
                C6085N1j.A00(c6085N1j).put("current_screen", "inspiration");
                C6085N1j.A02(c6085N1j, "nav_button_tap");
                ldo.A07.G1D(N4I.A00);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                c6055N0dA01 = M40.A01((M40) this.A00);
                c6055N0dA01.A00(null);
                return;
            case 3:
                r0 = ((M40) this.A00).A01;
                AbstractC1600L6t.A0o(r0).A04();
                return;
            case 4:
                M45.A01((M45) this.A00, C6162N4q.A00);
                return;
            case 5:
                AbstractC1600L6t.A0o(((M45) this.A00).A03).A03();
                return;
            case 6:
                r0 = ((M45) this.A00).A03;
                AbstractC1600L6t.A0o(r0).A04();
                return;
            case 7:
                AbstractC1735LCe abstractC1735LCe = (AbstractC1735LCe) this.A00;
                NR8 nr8A0E = abstractC1735LCe.A0E();
                if ((nr8A0E instanceof C6055N0d) && (c6055N0d = (C6055N0d) nr8A0E) != null) {
                    NR8 nr9 = c6055N0d.A00;
                    if (nr9 instanceof C6024MzY) {
                        ((C6024MzY) nr9).A01(null);
                    } else if (nr9 instanceof AbstractC6054N0c) {
                        ((AbstractC6054N0c) nr9).A00();
                    }
                }
                NR8 nr8A0E2 = abstractC1735LCe.A0E();
                if (!(nr8A0E2 instanceof C6024MzY) || (c6024MzY = (C6024MzY) nr8A0E2) == null) {
                    return;
                }
                c6024MzY.AXj(null);
                return;
            case 8:
                c6055N0dA02 = M42.A01((M42) this.A00);
                nr8 = c6055N0dA02.A00;
                if (nr8 instanceof C6024MzY) {
                    ((C6024MzY) nr8).A01(null);
                    return;
                } else {
                    if (nr8 instanceof AbstractC6054N0c) {
                        ((AbstractC6054N0c) nr8).A00();
                        return;
                    }
                    return;
                }
            case 9:
                M43 m43 = (M43) this.A00;
                if (m43.A0E() instanceof C6055N0d) {
                    c6055N0dA02 = AbstractC1735LCe.A0C(m43);
                } else {
                    NR8 nr8A0E3 = m43.A0E();
                    if (nr8A0E3 == null) {
                        throw 001.A0P();
                    }
                    c6055N0dA02 = new C6055N0d(nr8A0E3);
                }
                nr8 = c6055N0dA02.A00;
                if (nr8 instanceof C6024MzY) {
                    ((C6024MzY) nr8).A01(null);
                    return;
                } else {
                    if (nr8 instanceof AbstractC6054N0c) {
                        ((AbstractC6054N0c) nr8).A00();
                        return;
                    }
                    return;
                }
            case 10:
                c6055N0dA01 = M46.A02((M46) this.A00);
                c6055N0dA01.A00(null);
                return;
            case 11:
                c6055N0dA01 = C3908M3y.A01((C3908M3y) this.A00);
                c6055N0dA01.A00(null);
                return;
            case 12:
                c6055N0dA01 = M44.A01((M44) this.A00);
                c6055N0dA01.A00(null);
                return;
            default:
                c6055N0dA01 = C3909M3z.A01((C3909M3z) this.A00);
                c6055N0dA01.A00(null);
                return;
        }
    }
}
