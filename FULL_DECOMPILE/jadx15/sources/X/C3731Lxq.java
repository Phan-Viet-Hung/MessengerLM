package X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Lxq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3731Lxq extends 1Nm {
    public static final 2JS A06;
    public static final 2JS A07;
    public static final 2JS A08;

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A00;

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2JS A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2JS A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2JS A04;

    @Comparable(type = 5)
    @Prop(resType = iHq.A09, varArg = "child")
    public List A05;

    static {
        2JS r0 = 2JS.A07;
        A06 = r0;
        A08 = r0;
        A07 = 2JS.A04;
    }

    public C3731Lxq() {
        super("ImageBlockLayout");
        this.A02 = A06;
        this.A05 = Collections.EMPTY_LIST;
        this.A03 = A07;
        this.A04 = A08;
    }

    public 1Jx A0w(1PS r24) {
        2Ib r1;
        2Ib r0;
        1Jx r2 = this.A01;
        2JS r3 = this.A04;
        List list = this.A05;
        2JS r8 = this.A03;
        1Jx r5 = this.A00;
        2JS r4 = this.A02;
        boolean zA1T = 18m.A1T(r24, r3);
        csz.A0i(r8);
        csz.A0d(r4);
        if (r2 == null) {
            r1 = null;
        } else {
            r1 = Fv4.A0Y(r2, r24);
            r1.A1X(r3);
            r1.A1d(2J8.A08, zA1T ? 1 : 0);
            r1.A1d(2J8.A0A, zA1T ? 1 : 0);
            r1.A0I();
        }
        ArrayList arrayListA0z = 001.A0z();
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj = list.get(i);
                if (obj != null) {
                    arrayListA0z.add(obj);
                }
            }
        }
        if (r5 == null) {
            r0 = null;
        } else {
            r0 = 2IW.A00(r24);
            r0.A24(r5);
            r0.A1X(r4);
            r0.A0I();
        }
        20X r10 = 1Rt.A02;
        ArrayList arrayListA0z2 = 001.A0z();
        if (r1 != null) {
            Fv4.A1L(r1, arrayListA0z2);
        }
        Float fA0d = 7Bs.A0d();
        1Rt r13 = Fv6.A0b(2QL.A0R(2QL.A0Q(r10, (1S9) null, fA0d, fA0d, (Float) null), r8), 1S9.A06(9221401712017801216L), 9221401712017801216L);
        ArrayList arrayListA0z3 = 001.A0z();
        Iterator it = arrayListA0z.iterator();
        while (it.hasNext()) {
            Fv7.A1Y(arrayListA0z3, it);
        }
        arrayListA0z2.add(new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, zA1T));
        if (r0 != null) {
            Fv4.A1L(r0, arrayListA0z2);
        }
        return new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, zA1T);
    }

    public final Object[] getProps() {
        1Jx r0 = this.A00;
        Integer numA0X = 18l.A0X();
        return new Object[]{r0, numA0X, this.A02, this.A05, this.A03, numA0X, numA0X, null, this.A01, numA0X, this.A04};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        C3731Lxq c3731LxqMakeShallowCopy = super/*X.1Jx*/.makeShallowCopy();
        1Jx r0 = c3731LxqMakeShallowCopy.A00;
        c3731LxqMakeShallowCopy.A00 = r0 != null ? r0.makeShallowCopy() : null;
        1Jx r1 = c3731LxqMakeShallowCopy.A01;
        c3731LxqMakeShallowCopy.A01 = r1 != null ? r1.makeShallowCopy() : null;
        return c3731LxqMakeShallowCopy;
    }
}
