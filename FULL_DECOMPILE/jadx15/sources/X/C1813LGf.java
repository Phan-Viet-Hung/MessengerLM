package X;

import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LGf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1813LGf extends LH3 {
    public MI3 A00;
    public EnumC4141MDk A01;
    public iRE A02;
    public 5nA A03;
    public CharSequence A04;
    public CharSequence A05;
    public CharSequence A06;
    public Object A07;
    public boolean A08;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        String string;
        csz.A0q(c4439MPo, 0);
        if (this.A02 == null) {
            throw 001.A0Q("Required value was null.");
        }
        if (this.A00 == null) {
            throw 001.A0Q("Required value was null.");
        }
        EnumC4141MDk enumC4141MDk = this.A01;
        if (enumC4141MDk == null) {
            throw 001.A0Q("Required value was null.");
        }
        if (enumC4141MDk == EnumC4141MDk.A02) {
            ((AbstractC5347Mmr) this).A00 = true;
        }
        1PS r7 = super.A02;
        C3745Ly4 c3745Ly4 = new C3745Ly4();
        C2593LfQ c2593LfQ = new C2593LfQ(c3745Ly4, r7, 0);
        c2593LfQ.A03 = new String[]{"context", "style", "textInputOptions", "type"};
        BitSet bitSetA0y = Fv3.A0y(4);
        c2593LfQ.A02 = bitSetA0y;
        c2593LfQ.A00 = c3745Ly4;
        c2593LfQ.A01 = r7;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3745Ly4.A00 = c4439MPo;
        bitSetA0y.set(0);
        c3745Ly4.A05 = this.A04;
        CharSequence charSequence = this.A05;
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        C3745Ly4 c3745Ly5 = c2593LfQ.A00;
        c3745Ly5.A06 = string;
        c3745Ly5.A07 = this.A06;
        c3745Ly5.A03 = this.A02;
        c2593LfQ.A02.set(2);
        c3745Ly5.A04 = this.A03;
        c2593LfQ.A1x(!this.A08);
        Object obj = this.A07;
        C3745Ly4 c3745Ly6 = c2593LfQ.A00;
        c3745Ly6.A08 = obj;
        c3745Ly6.A02 = enumC4141MDk;
        BitSet bitSet = c2593LfQ.A02;
        bitSet.set(3);
        c3745Ly6.A01 = this.A00;
        bitSet.set(1);
        return c2593LfQ;
    }
}
