package X;

import android.graphics.Paint;
import android.graphics.Typeface;

/* JADX INFO: renamed from: X.My4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5943My4 implements 4He {
    public long A00;
    public Typeface A01;
    public String A02;

    public /* synthetic */ boolean BqV() {
        return false;
    }

    public /* synthetic */ boolean Dxs(4He r2) {
        return 18m.A1R(r2, this);
    }

    public 1RW E95(1RU r6, long j) {
        csz.A0n(r6);
        Paint paintA0F = AbstractC1600L6t.A0F(1);
        paintA0F.setTextSize(AbstractC1600L6t.A08(r6.Ctt(), 1, this.A00));
        paintA0F.setTypeface(this.A01);
        return AbstractC1604L6x.A0R((int) paintA0F.measureText(this.A02), (int) (paintA0F.getFontMetrics().descent - paintA0F.getFontMetrics().ascent));
    }

    public /* synthetic */ int EIl(1RU r2, long j) {
        return 98G.A00(this, r2, j);
    }

    public /* synthetic */ int EIp(1RU r2, long j) {
        return 98G.A01(this, r2, j);
    }

    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return 18m.A1R(obj, this);
    }
}
