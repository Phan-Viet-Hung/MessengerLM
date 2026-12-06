package X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.LinkedList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4U extends AbstractC1711LBd {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M4U(Context context) {
        super(context, null);
        csz.A0n(context);
        Paint paintA0E = AbstractC1600L6t.A0E();
        AbstractC1600L6t.A1K(paintA0E);
        paintA0E.setAntiAlias(true);
        this.A0J = paintA0E;
        this.A0R = 0Rv.A00;
        this.A0P = new C5156Mhv(0.5f, 1.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
        this.A0Q = new C5156Mhv(0.5f, 1.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
        this.A03 = 1.0f;
        this.A08 = 0.1f;
        this.A09 = 1.0f;
        this.A0I = new Matrix();
        this.A0H = new Matrix();
        this.A0L = AbstractC1600L6t.A0G();
        this.A0K = AbstractC1600L6t.A0G();
        this.A07 = 1.0f;
        this.A0S = new LinkedList();
        this.A0F = 10;
        this.A0U = new float[]{1.0f, 1.0f, 1.0f};
        this.A0V = new float[]{1.0f, 1.0f, 1.0f};
        this.A02 = 1.0f;
        this.A0C = 1.0f;
        iUE iue = new iUE();
        iue.A00 = this;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0O = iue;
        getWidth();
        getHeight();
        AbstractC1711LBd.A02(this);
        AbstractC1711LBd.A04(this, 0Rv.A0N);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final void A06(AbstractC4520MSx abstractC4520MSx) throws 0Up {
        Integer num;
        if (abstractC4520MSx.equals(C3910M4a.A00)) {
            num = 0Rv.A01;
        } else if (abstractC4520MSx.equals(M4Z.A00) || AbstractC4520MSx.A00(abstractC4520MSx)) {
            num = 0Rv.A0C;
        } else if (abstractC4520MSx.equals(C3913M4d.A00)) {
            num = 0Rv.A0j;
        } else if (abstractC4520MSx.equals(C3912M4c.A00)) {
            num = 0Rv.A0Y;
        } else {
            if (!(abstractC4520MSx instanceof C3914M4e) && !(abstractC4520MSx instanceof M4Y)) {
                throw 18k.A1A();
            }
            num = 0Rv.A0u;
        }
        AbstractC1711LBd.A04(this, num);
    }
}
