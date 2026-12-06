package X;

import android.graphics.Paint;
import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2961LlN extends 1NX {
    public int A00;
    public int A01;
    public RectF A02;
    public Function0 A03;
    public boolean A04;

    public 1Jx render(2Gk r16) {
        csz.A0q(r16, 0);
        RectF rectF = this.A02;
        float f = rectF.left;
        float f2 = f * 100.0f;
        float f3 = rectF.top;
        float f4 = f3 * 100.0f;
        float f5 = (rectF.right - f) * 100.0f;
        float f6 = (rectF.bottom - f3) * 100.0f;
        int i = this.A00;
        float f7 = this.A04 ? 3.0f : 2.0f;
        int i2 = this.A01;
        C1681L9x c1681L9x = new C1681L9x();
        float f8 = AbstractC1601L6u.A0E().density;
        float f9 = f7 * f8;
        c1681L9x.A00 = f9;
        c1681L9x.A01 = 12.0f * f8;
        Paint paintA0E = AbstractC1600L6t.A0E();
        AbstractC1601L6u.A1A(i, paintA0E);
        paintA0E.setStrokeWidth(f9);
        paintA0E.setAntiAlias(true);
        paintA0E.setAlpha(i2);
        c1681L9x.A02 = paintA0E;
        c1681L9x.A03 = AbstractC1600L6t.A0H();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new 2IP(C1612L7f.A00(20Y.A02(c1681L9x, 2H1.A03(2H1.A08(2QL.A0V(AbstractC1600L6t.A0S(), Float.valueOf(f2), Float.valueOf(f4)), f5), f6)), this, 125), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
    }
}
