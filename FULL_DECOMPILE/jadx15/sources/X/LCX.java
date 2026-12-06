package X;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCX extends 0Lv implements 0Vk {
    public boolean A00;
    public final View A01;
    public final NT3 A02;
    public final /* synthetic */ C6209N6n A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LCX(View view, NT3 nt3, C6209N6n c6209N6n) {
        super(1);
        this.A03 = c6209N6n;
        this.A01 = view;
        this.A02 = nt3;
    }

    private final void A00(0OP r5) {
        0WY r1 = r5.A00;
        int i = r1.A0E(8).A00 - r1.A0E(2).A00;
        if (i < 0) {
            i = 0;
        }
        View view = this.A01;
        if (view.getPaddingBottom() != i) {
            view.setPadding(0, 0, 0, i);
        }
    }

    public 0Rr A0B(0Rr r3, 0R4 r4) {
        NT3 nt3;
        csz.A0n(r4);
        csz.A0o(r3);
        C6209N6n c6209N6n = this.A03;
        if (c6209N6n.A08 && (nt3 = this.A02) != null) {
            nt3.Eko();
        }
        Iterator itA00 = C1653L8u.A00(c6209N6n.A02);
        while (itA00.hasNext()) {
            ((NTR) itA00.next()).F75(r3, r4);
        }
        return r3;
    }

    public 0OP A0C(0OP r4, List list) {
        csz.A0n(r4);
        csz.A0o(list);
        C6209N6n c6209N6n = this.A03;
        if (c6209N6n.A08) {
            A00(r4);
            c6209N6n.A07 = r4.A00.A0V(8);
        }
        Iterator itA00 = C1653L8u.A00(c6209N6n.A02);
        while (itA00.hasNext()) {
            ((NTR) itA00.next()).Exy(r4, list);
        }
        return r4;
    }

    public void A0D(0R4 r5) {
        csz.A0q(r5, 0);
        C6209N6n c6209N6n = this.A03;
        if (c6209N6n.A08) {
            this.A01.post(new RunnableC6275N9c(c6209N6n));
            NT3 nt3 = this.A02;
            if (nt3 != null) {
                nt3.Ekl();
            }
        }
        Iterator itA00 = C1653L8u.A00(c6209N6n.A02);
        while (itA00.hasNext()) {
            ((NTR) itA00.next()).EbV(r5);
        }
        this.A00 = false;
    }

    public void A0E(0R4 r3) {
        csz.A0n(r3);
        this.A00 = true;
        Iterator itA00 = C1653L8u.A00(this.A03.A02);
        while (itA00.hasNext()) {
            ((NTR) itA00.next()).Ewo(r3);
        }
    }

    public 0OP EO7(View view, 0OP r3) {
        csz.A0n(view);
        csz.A0o(r3);
        if (!this.A00 && this.A03.A08) {
            A00(r3);
        }
        C1654L8v c1654L8v = this.A03.A01;
        if (c1654L8v != null) {
            c1654L8v.EO7(view, r3);
        }
        return r3;
    }
}
