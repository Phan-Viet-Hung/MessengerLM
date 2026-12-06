package X;

import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LH0 extends LH3 implements InterfaceC6740NTi {
    public iIP A00;
    public AbstractC1830LGw A01;
    public 5nA A02;
    public boolean A03;
    public boolean A04;
    public CharSequence A05;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        csz.A0q(c4439MPo, 0);
        AbstractC1830LGw abstractC1830LGw = this.A01;
        if (abstractC1830LGw != null) {
            iIP iip = this.A00;
            if (iip == null) {
                ((AbstractC5347Mmr) this).A00 = true;
                iip = null;
            }
            CharSequence charSequence = this.A05;
            if (charSequence == null) {
                ((AbstractC5347Mmr) this).A00 = true;
                charSequence = null;
            }
            if (iip != null && charSequence != null) {
                1PS r10 = super.A02;
                C3701LxL c3701LxL = new C3701LxL();
                C2591LfO c2591LfO = new C2591LfO(c3701LxL, r10, 0);
                c2591LfO.A03 = new String[]{"checked", "fdsContext", "listCell", "toggleType"};
                BitSet bitSetA0y = Fv3.A0y(4);
                c2591LfO.A02 = bitSetA0y;
                c2591LfO.A00 = c3701LxL;
                c2591LfO.A01 = r10;
                bitSetA0y.clear();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c3701LxL.A05 = this.A03;
                bitSetA0y.set(0);
                c3701LxL.A00 = iip;
                bitSetA0y.set(3);
                c3701LxL.A04 = charSequence;
                c3701LxL.A01 = abstractC1830LGw;
                bitSetA0y.set(2);
                c3701LxL.A03 = this.A02;
                c3701LxL.A06 = this.A04;
                c3701LxL.A02 = c4439MPo;
                bitSetA0y.set(1);
                return c2591LfO;
            }
        }
        return null;
    }

    @Override // X.LH3
    public void A0P(CharSequence charSequence) {
        if (charSequence == null) {
            ((AbstractC5347Mmr) this).A00 = true;
            charSequence = null;
        }
        this.A05 = charSequence;
    }
}
