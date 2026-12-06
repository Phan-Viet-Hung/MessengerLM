package X;

import com.facebook.fds.contextualmessage.FDSContextualMessageImplComponent;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LGe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1812LGe extends LH3 {
    public C4565MUq A00;
    public MEA A01;
    public MD2 A02;
    public C4300MJx A03;
    public LI7 A04;
    public LI8 A05;
    public 5nA A06;
    public boolean A07;
    public boolean A08;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        csz.A0q(c4439MPo, 0);
        C4697Ma5 c4697Ma5A02 = c4439MPo.A02();
        c4697Ma5A02.A02 = this.A02.hierarchyLevel;
        MEA mea = this.A01;
        if (mea != MEA.A06) {
            c4697Ma5A02.A01 = new C5224Mk3(mea.style.background);
        }
        C4439MPo c4439MPoA00 = c4697Ma5A02.A00();
        1PS r8 = super.A02;
        FDSContextualMessageImplComponent fDSContextualMessageImplComponent = new FDSContextualMessageImplComponent();
        C2564Len c2564Len = new C2564Len(fDSContextualMessageImplComponent, r8, 0);
        c2564Len.A03 = new String[]{"bodyText", "elevationStyle", "fdsContext", "headlineText", "showCloseButton"};
        BitSet bitSetA0y = Fv3.A0y(5);
        c2564Len.A02 = bitSetA0y;
        c2564Len.A00 = fDSContextualMessageImplComponent;
        c2564Len.A01 = r8;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        fDSContextualMessageImplComponent.A02 = c4439MPoA00;
        bitSetA0y.set(2);
        fDSContextualMessageImplComponent.A00 = this.A01;
        bitSetA0y.set(1);
        fDSContextualMessageImplComponent.A04 = this.A05;
        bitSetA0y.set(3);
        fDSContextualMessageImplComponent.A03 = this.A04;
        bitSetA0y.set(0);
        fDSContextualMessageImplComponent.A07 = this.A08;
        bitSetA0y.set(4);
        fDSContextualMessageImplComponent.A05 = this.A06;
        c2564Len.A1I((5nA) null);
        FDSContextualMessageImplComponent fDSContextualMessageImplComponent2 = c2564Len.A00;
        fDSContextualMessageImplComponent2.A06 = this.A07;
        fDSContextualMessageImplComponent2.A01 = this.A03;
        return c2564Len;
    }
}
