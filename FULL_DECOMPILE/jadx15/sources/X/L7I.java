package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7I extends 1NX {
    public final float A00;
    public final boolean A01;
    public final Function0 A02;
    public final boolean A03;
    public final boolean A04;

    public L7I(Function0 function0, float f, boolean z, boolean z2, boolean z3) {
        this.A00 = f;
        this.A04 = z;
        this.A02 = function0;
        this.A01 = z2;
        this.A03 = z3;
    }

    public 1Jx render(2Gk r9) {
        csz.A0q(r9, 0);
        r9.A09(828559475, 0);
        try {
            1PX r3 = Fv7.A0Q(r9, 0.0f);
            r9.A09(828559476, 0);
            1PX r4 = Fv4.A0K(r9, false);
            r9.A09(828559477, 0);
            2np r2 = Fv3.A0Q(r9, L7G.A03(r3, 67));
            r9.A09(828559478, 0);
            2Vw.A00(r9, L7M.A00(r2, this, r3, r4, 30), new Object[]{Float.valueOf(this.A00), Boolean.valueOf(this.A01)});
            return new L7J(r3, r4, this.A02, this.A03, this.A04);
        } finally {
            r9.A07();
        }
    }
}
