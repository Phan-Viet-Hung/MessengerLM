package X;

import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.LxS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3708LxS extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4439MPo A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4568MUt A01;
    public 1QV A02;

    @Comparable(type = 5)
    @Prop(resType = iHq.A09)
    public ImmutableList A03;

    public C3708LxS() {
        super("FDSTetraTableImplComponent");
    }

    public 1Jx A0w(1PS r6) {
        C4439MPo c4439MPo = this.A00;
        C4568MUt c4568MUt = this.A01;
        ImmutableList immutableList = this.A03;
        Fv6.A17(0, r6, c4439MPo, c4568MUt);
        2pS r2 = new 2pS(r6, (String) null, 0);
        r2.A1Z(2J8.A09, 8.0f);
        r2.A0n(8.0f);
        if (immutableList != null) {
            DPY dpyA0V = 18l.A0V(immutableList);
            while (dpyA0V.hasNext()) {
                r2.A26(((InterfaceC6740NTi) dpyA0V.next()).ASx(c4439MPo));
            }
        }
        return r2.A22();
    }

    public Object A12(1QV r5, Object obj, Object[] objArr) {
        if (r5.A02 != 550255438) {
            return null;
        }
        1PS r3 = r5.A00;
        C4439MPo c4439MPo = r5.A01.A00;
        r3.A0K(ContextChain.class);
        csz.A0o(c4439MPo);
        2pS r1 = new 2pS(r3, (String) null, 0);
        r1.A0k(8.0f);
        return r1.A22();
    }

    public void A13(1PS r2, 1Pd r3) {
        1QV r0 = this.A02;
        if (r0 != null) {
            Fv4.A1F(r2, r0, this, r3);
        }
    }

    public final Object[] getProps() {
        return new Object[]{this.A00, null, 001.A0L(), this.A03, this.A01};
    }
}
