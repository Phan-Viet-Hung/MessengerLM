package X;

import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LH6 extends AbstractC3495Ltz {
    public CallerContext A00;
    public C2365Lao A01;

    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r6, MM5 mm5) {
        csz.A0n(r6);
        C1812LGe c1812LGe = new C1812LGe(r6.A0D);
        MEA mea = MEA.A03;
        c1812LGe.A01 = mea;
        c1812LGe.A00 = C4565MUq.A00;
        c1812LGe.A02 = MD2.A02;
        c1812LGe.A05 = LI8.A01;
        c1812LGe.A04 = LI7.A00;
        c1812LGe.A07 = true;
        LI5 li5 = new LI5();
        C2365Lao c2365Lao = this.A01;
        li5.A02 = c2365Lao.A01;
        li5.A00 = 0Rv.A01;
        c1812LGe.A05 = new LI8(li5);
        CharSequence charSequence = c2365Lao.A00;
        LI4 li4 = new LI4();
        li4.A02 = charSequence;
        c1812LGe.A04 = new LI7(li4);
        c1812LGe.A0L(2J8.A03, 16.0f);
        c1812LGe.A01 = mea;
        return c1812LGe.A0D(this.A00);
    }
}
