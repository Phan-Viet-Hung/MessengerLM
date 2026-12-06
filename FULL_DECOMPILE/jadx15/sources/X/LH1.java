package X;

import android.view.View;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LH1 extends LH3 implements InterfaceC6740NTi {
    public int A00;
    public int A01;
    public View.OnClickListener A02;
    public UXH A03;
    public LI4 A04;
    public LI5 A05;
    public Runnable A06;
    public boolean A07;

    public LH1(1PS r2) {
        super(r2);
        this.A05 = new LI5();
        this.A01 = 1;
        this.A00 = 1;
        this.A07 = true;
    }

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        InterfaceC6740NTi interfaceC6740NTi;
        csz.A0q(c4439MPo, 0);
        LI5 li5 = this.A05;
        ((MYP) li5).A00 = this.A01;
        this.A05 = li5;
        LI4 li4 = this.A04;
        if (li4 != null) {
            li4.A00 = this.A00;
            this.A04 = li4;
        }
        UXH uxh = this.A03;
        MWK mwk = null;
        if (uxh != null && (interfaceC6740NTi = uxh.A00) != null) {
            interfaceC6740NTi.AAd(2JS.A04);
            mwk = new MWK(interfaceC6740NTi);
        }
        1PS r7 = super.A02;
        C3700LxK c3700LxK = new C3700LxK();
        C2563Lem c2563Lem = new C2563Lem(c3700LxK, r7, 0);
        c2563Lem.A03 = new String[]{"context", "headlineText", "isEnabled"};
        BitSet bitSetA0y = Fv3.A0y(3);
        c2563Lem.A02 = bitSetA0y;
        c2563Lem.A00 = c3700LxK;
        c2563Lem.A01 = r7;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3700LxK.A04 = this.A05;
        bitSetA0y.set(1);
        c3700LxK.A03 = this.A04;
        c3700LxK.A01 = mwk;
        c3700LxK.A00 = this.A02;
        c3700LxK.A06 = this.A07;
        bitSetA0y.set(2);
        c3700LxK.A05 = this.A06;
        c3700LxK.A02 = c4439MPo;
        bitSetA0y.set(0);
        return c2563Lem;
    }

    public final void A0V(int i) {
        String strA0M = AbstractC5347Mmr.A0M(this, i);
        if (strA0M == null) {
            ((AbstractC5347Mmr) this).A00 = true;
            return;
        }
        LI4 li4 = new LI4();
        li4.A02 = strA0M;
        li4.A03 = true;
        this.A04 = li4;
    }

    public final void A0W(int i) {
        String strA0M = AbstractC5347Mmr.A0M(this, i);
        if (strA0M == null) {
            ((AbstractC5347Mmr) this).A00 = true;
            return;
        }
        LI5 li5 = this.A05;
        li5.A02 = strA0M;
        li5.A03 = true;
    }

    public final void A0X(CharSequence charSequence) {
        LI4 li4 = new LI4();
        li4.A02 = charSequence;
        this.A04 = li4;
    }

    public final void A0Y(CharSequence charSequence) {
        csz.A0n(charSequence);
        this.A05.A02 = charSequence;
    }
}
