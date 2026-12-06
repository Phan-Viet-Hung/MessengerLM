package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lz9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3812Lz9 extends 3DI {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public CallerContext A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C5172MiB A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4351MLy A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2o2 A03;

    public C3812Lz9() {
        super("FDSPeoplePickerPatternPersonTileSection");
    }

    public 2CY A0H(2Ae r6) {
        C5172MiB c5172MiB = this.A01;
        csz.A0n(r6);
        csz.A0o(c5172MiB);
        2CX r4 = new 2CX();
        2kk r3 = new 2kk();
        ArrayList arrayListA02 = c5172MiB.A02();
        csz.A0n(arrayListA02);
        r3.A05 = new SRQ(arrayListA02);
        r3.A02 = 61V.A06(r6, C3812Lz9.class, "FDSPeoplePickerPatternPersonTileSection");
        r3.A01 = 61V.A08(r6, C3812Lz9.class, "FDSPeoplePickerPatternPersonTileSection");
        r3.A00 = 61V.A09(r6, C3812Lz9.class, "FDSPeoplePickerPatternPersonTileSection");
        r4.A01(r3);
        return r4.A00;
    }

    public Object A0I(5nA r17, Object obj) {
        C4716MaT c4716MaT;
        Object obj2;
        int i = r17.A01;
        if (i == 851046848) {
            4Zn r2 = (4Zn) obj;
            c4716MaT = (C4716MaT) r2.A01;
            obj2 = r2.A00;
        } else {
            if (i != 947264300) {
                if (i != 1463818325) {
                    return null;
                }
                2lE r3 = (2lE) obj;
                1K1 r1 = r17.A00;
                C3812Lz9 c3812Lz9 = r1.A01;
                1PS r15 = r1.A00;
                C4716MaT c4716MaT2 = (C4716MaT) r3.A01;
                int i2 = r3.A00;
                C3812Lz9 c3812Lz10 = c3812Lz9;
                C4351MLy c4351MLy = c3812Lz10.A02;
                CallerContext callerContext = c3812Lz10.A00;
                boolean zA1Q = 18m.A1Q(r15, c4351MLy);
                csz.A0q(callerContext, 2);
                csz.A0q(c4716MaT2, 3);
                2kr r6 = new 2kr();
                C3738Lxx c3738Lxx = new C3738Lxx();
                C2568Ler c2568Ler = new C2568Ler(c3738Lxx, r15, 0);
                String[] strArr = {"callerContext", "index", "person", "rowToggleListener"};
                c2568Ler.A03 = strArr;
                BitSet bitSetA0y = Fv3.A0y(4);
                c2568Ler.A02 = bitSetA0y;
                c2568Ler.A00 = c3738Lxx;
                c2568Ler.A01 = r15;
                bitSetA0y.clear();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c3738Lxx.A03 = c4716MaT2;
                bitSetA0y.set(2);
                c3738Lxx.A02 = c4351MLy;
                bitSetA0y.set(3);
                c3738Lxx.A01 = callerContext;
                bitSetA0y.set(0);
                c3738Lxx.A00 = i2;
                7Bs.A1F(c2568Ler, bitSetA0y, strArr, zA1Q ? 1 : 0, 4);
                r6.A00 = c2568Ler.A00;
                return new 2ks(r6);
            }
            2l1 r4 = (2l1) obj;
            c4716MaT = (C4716MaT) r4.A01;
            obj2 = r4.A00;
        }
        C4716MaT c4716MaT3 = (C4716MaT) obj2;
        csz.A0o(c4716MaT);
        csz.A0f(c4716MaT3);
        return Dhh.A0Y(c4716MaT.A03, c4716MaT3.A03);
    }

    public void A0U(2Ae r3) {
        LinearLayoutManager linearLayoutManager;
        2o2 r0 = this.A03;
        csz.A0o(r0);
        RecyclerView recyclerViewA02 = r0.A02();
        if (recyclerViewA02 != null) {
            LinearLayoutManager linearLayoutManager2 = recyclerViewA02.A0J;
            if (!(linearLayoutManager2 instanceof LinearLayoutManager) || (linearLayoutManager = linearLayoutManager2) == null) {
                return;
            }
            linearLayoutManager.A1m(linearLayoutManager.A23());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean A0f(X.3DI r5) {
        /*
            r4 = this;
            r3 = 1
            if (r4 == r5) goto L52
            r2 = 0
            if (r5 == 0) goto L1e
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r0 = r5.getClass()
            if (r1 != r0) goto L1e
            X.Lz9 r5 = (X.C3812Lz9) r5
            com.facebook.common.callercontext.CallerContext r1 = r4.A00
            com.facebook.common.callercontext.CallerContext r0 = r5.A00
            if (r1 == 0) goto L1f
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L22
        L1e:
            return r2
        L1f:
            if (r0 == 0) goto L22
            return r2
        L22:
            X.MiB r1 = r4.A01
            X.MiB r0 = r5.A01
            if (r1 == 0) goto L2f
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L32
            return r2
        L2f:
            if (r0 == 0) goto L32
            return r2
        L32:
            X.2o2 r1 = r4.A03
            X.2o2 r0 = r5.A03
            if (r1 == 0) goto L3f
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L42
            return r2
        L3f:
            if (r0 == 0) goto L42
            return r2
        L42:
            X.MLy r1 = r4.A02
            X.MLy r0 = r5.A02
            if (r1 == 0) goto L4f
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L52
            return r2
        L4f:
            if (r0 == 0) goto L52
            return r2
        L52:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C3812Lz9.A0f(X.3DI):boolean");
    }
}
