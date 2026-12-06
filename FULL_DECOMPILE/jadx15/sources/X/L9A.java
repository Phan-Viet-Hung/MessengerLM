package X;

import android.view.View;
import android.view.ViewParent;
import app.hushmessenger.extension.TonePalette;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9A implements NTR {
    public final int $t;
    public final Object A00;

    public L9A(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.NTR
    public void EbV(0R4 r3) {
        if (this.$t == 0) {
            Szb szb = ((SzZ) this.A00).A0A;
            if (szb.A0H) {
                szb.A0H = false;
            }
        }
    }

    @Override // X.NTR
    public void Ewo(0R4 r1) {
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bf  */
    @Override // X.NTR
    public void Exy(0OP r7, List list) {
        boolean z;
        2Vu r2;
        Object objValueOf;
        int i;
        0DO r3;
        int i2;
        View view;
        int i3;
        switch (this.$t) {
            case 0:
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i = 0;
                csz.A0q(r7, 0);
                0WY r4 = r7.A00;
                r3 = r4.A0E(519);
                csz.A0a(r3);
                0DO r1 = r4.A0E(8);
                csz.A0a(r1);
                i2 = (!r4.A0V(8) || r1.A00 <= r3.A00) ? r3.A00 : 0;
                view = (View) this.A00;
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent instanceof C1647L8o) {
                            if (!((C1647L8o) parent).A04) {
                                i3 = r3.A03;
                            }
                            view.setPadding(i, i3, i, i2);
                        } else {
                            parent = parent.getParent();
                        }
                        break;
                    }
                    i3 = 0;
                    view.setPadding(i, i3, i, i2);
                    break;
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(r7);
                int i4 = r7.A00.A0E(8).A00;
                r2 = (2Vu) this.A00;
                objValueOf = Boolean.valueOf(002.A0o(i4));
                r2.A03(objValueOf);
                break;
            case 3:
            default:
                i = 0;
                csz.A0q(r7, 0);
                0WY r5 = r7.A00;
                r3 = r5.A0E(519);
                csz.A0a(r3);
                i2 = r5.A0V(8) ? 0 : r3.A00;
                view = (View) this.A00;
                i3 = r3.A03;
                view.setPadding(i, i3, i, i2);
                break;
            case 4:
                csz.A0q(r7, 0);
                0DO r0 = r7.A00.A0E(519);
                csz.A0a(r0);
                ((View) this.A00).setPadding(0, r0.A03, 0, r0.A00);
                break;
            case 5:
                csz.A0n(r7);
                0WY r6 = r7.A00;
                int i5 = r6.A0E(2).A00;
                int i6 = r6.A0E(8).A00;
                if (r6.A0V(8)) {
                    z = i6 > i5;
                }
                r2 = (2Vu) this.A00;
                if (z) {
                    i5 = 0;
                }
                MNW mnw = new MNW();
                mnw.A00 = i5;
                mnw.A01 = z;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                objValueOf = mnw;
                r2.A03(objValueOf);
                break;
        }
    }

    @Override // X.NTR
    public void F75(0Rr r4, 0R4 r5) {
        SzZ szZ;
        C1647L8o c1647L8o;
        if (this.$t == 0 && (c1647L8o = (szZ = (SzZ) this.A00).A0B) != null && c1647L8o.A02 == 0Rv.A00) {
            szZ.A0A.A0H = true;
        }
    }
}
