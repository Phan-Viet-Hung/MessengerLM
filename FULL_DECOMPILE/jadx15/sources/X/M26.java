package X;

import android.content.res.TypedArray;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M26 extends AbstractC1666L9h {
    public M26() {
        this.A00.A0G = false;
    }

    @Override // X.AbstractC1666L9h
    public /* bridge */ /* synthetic */ void A06(TypedArray typedArray) {
        super.A06(typedArray);
        if (typedArray.hasValue(2)) {
            A07(typedArray.getColor(2, this.A00.A05));
        }
        if (typedArray.hasValue(12)) {
            7eu r1 = this.A00;
            r1.A09 = typedArray.getColor(12, r1.A09);
        }
    }

    public void A07(int i) {
        7eu r2 = this.A00;
        r2.A05 = (i & 16777215) | (r2.A05 & (-16777216));
    }
}
