package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHZ extends AbstractC3495Ltz {
    public static final 2Qp A07;
    public static final 2Qp A08;
    public static final AQ8 A0A;
    public static final 2Qp A0B;
    public static final 2Qp A0C;
    public float A00;
    public C2363Lam A01;
    public C2364Lan A02;
    public Integer A03;
    public Integer A04;
    public Function0 A05;
    public static final CallerContext A06 = CallerContext.A0A("FDSKineticSandloader");
    public static final Executor A09 = NCL.A00;

    static {
        AQ8 aq8 = new AQ8(5, 4.0f, 218103808);
        A0A = aq8;
        2Qr r0 = new 2Qr(2Qp.A0i);
        r0.A0R = aq8;
        A07 = Fv3.A0I(r0);
        2Qr r1 = new 2Qr(2Qp.A0i);
        2Qt r2 = 2Qt.A01;
        r1.A08(r2);
        r1.A0R = aq8;
        A0C = Fv3.A0I(r1);
        A08 = Fv3.A0I(new 2Qr(2Qp.A0i));
        A0B = AbstractC1601L6u.A0L(r2, new 2Qr(2Qp.A0i));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LHZ() {
        super("FDSKineticSandloader");
        Integer num = 0Rv.A0j;
        this.A02 = null;
        this.A00 = 0.0f;
        this.A01 = null;
        this.A04 = null;
        this.A05 = null;
        this.A03 = num;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final 8f0 A03(C2363Lam c2363Lam, 65P r5, 1Rt r6, float f) {
        1Rt r2 = 2QL.A07(2Jv.A03(2Jv.A07(2H1.A02(2QL.A0E(AbstractC1600L6t.A0S(), Fv8.A0o())), c2363Lam.A00)), f).A00(r6);
        8f2 r1 = AbstractC1601L6u.A0J(r5);
        Fv4.A1B(r1, c2363Lam.A01, (java.util.Map) null);
        r1.A26(A0B);
        r1.A28(A06);
        2Ii.A00(r1, r2);
        return Fv5.A0C(r1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:105:0x029c  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x02bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x035b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0367  */
    /* JADX WARN: Code duplicated, block: B:129:0x0390  */
    /* JADX WARN: Code duplicated, block: B:62:0x015c  */
    /* JADX WARN: Code duplicated, block: B:81:0x020a  */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x034d, code lost:
    
        if (r26.getValue() == null) goto L112;
     */
    @Override // X.AbstractC3495Ltz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.1Jx render(X.2Gk r42, X.MM5 r43) throws X.0Up {
        /*
            Method dump skipped, instruction units count: 1040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.LHZ.render(X.2Gk, X.MM5):X.1Jx");
    }
}
