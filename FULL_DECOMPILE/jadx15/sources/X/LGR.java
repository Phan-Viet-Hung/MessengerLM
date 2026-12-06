package X;

import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LGR extends LH3 {
    public C4568MUt A00;
    public ImmutableList.Builder A01;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        csz.A0q(c4439MPo, 0);
        1PS r5 = this.A02;
        C3708LxS c3708LxS = new C3708LxS();
        C2570Let c2570Let = new C2570Let(c3708LxS, r5, 0);
        c2570Let.A03 = new String[]{"context", "isGlimmerComponent", "overrides"};
        BitSet bitSetA0y = Fv3.A0y(3);
        c2570Let.A02 = bitSetA0y;
        c2570Let.A00 = c3708LxS;
        c2570Let.A01 = r5;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3708LxS.A00 = c4439MPo;
        bitSetA0y.set(0);
        bitSetA0y.set(1);
        ImmutableList immutableListBuild = this.A01.build();
        C3708LxS c3708LxS2 = c2570Let.A00;
        c3708LxS2.A03 = immutableListBuild;
        c3708LxS2.A01 = this.A00;
        c2570Let.A02.set(2);
        return c2570Let;
    }
}
