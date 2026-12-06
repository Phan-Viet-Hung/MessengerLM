package X;

import android.text.Layout;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ly7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3748Ly7 extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A04)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A04)
    public int A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A02;

    @Comparable(type = 3)
    @Prop(resType = iHq.A04)
    public int A03;

    @Comparable(type = 3)
    @Prop(resType = iHq.A04)
    public int A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 6C6 A05;

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A06;

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A07;

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A08;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2Cj A09;

    @Comparable(type = 15)
    @Prop(resType = iHq.A09)
    public 3DI A0A;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2o2 A0B;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 5kd A0C;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 5nu A0D;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2ZX A0E;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A0F;

    @Comparable(type = 5)
    @Prop(resType = iHq.A09, varArg = "onScrollListener")
    public List A0G;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0I;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0J;
    public static final 5kd A0L = 2o6.A0f;
    public static final 6C6 A0K = 2o6.A0e;
    public static final 2ZX A0M = 2ZX.A02;

    public C3748Ly7() {
        super("ResponseStateComponent");
        this.A0H = true;
        this.A0I = true;
        this.A05 = A0K;
        this.A0G = Collections.EMPTY_LIST;
        this.A0C = A0L;
        this.A02 = -1;
        this.A0E = A0M;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x020c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x020e  */
    /* JADX WARN: Code duplicated, block: B:6:0x007f  */
    public 1Jx A0w(1PS r34) {
        boolean z;
        2Ib r1;
        C3805Lz2 c3805Lz2 = (C3805Lz2) Fv5.A0J(r34);
        3DI r0 = this.A0A;
        5nu r10 = this.A0D;
        List list = this.A0G;
        boolean z2 = this.A0I;
        boolean z3 = this.A0H;
        6C6 r2 = this.A05;
        int i = this.A02;
        int i2 = this.A01;
        int i3 = this.A03;
        int i4 = this.A04;
        int i5 = this.A00;
        boolean z4 = this.A0J;
        String str = this.A0F;
        1Jx r3 = this.A06;
        1Jx r8 = this.A08;
        C3754LyD c3754LyD = this.A07;
        2Cj r4 = this.A09;
        2ZX r6 = this.A0E;
        r34.A0K(6BS.class);
        5kd r5 = c3805Lz2.A02;
        r34.A0K(5N8.class);
        2o2 r7 = c3805Lz2.A01;
        Runnable runnable = c3805Lz2.A05;
        1Pz r9 = c3805Lz2.A00;
        boolean z5 = c3805Lz2.A08;
        Object objA01 = 1FV.A01(r34.A0B, 49392);
        195.A02(32885);
        if (r10 != null) {
            z = r10.A04 == null;
        }
        2pS r11 = 2pQ.A00(r34, 0);
        r11.A0I();
        ((2Ik) r11).A02 = 2JS.A07;
        ImmutableList.Builder builderA0q = 7Br.A0q();
        if (objA01 != null) {
            builderA0q.add(objA01);
            if (list != null && !list.isEmpty()) {
                builderA0q.addAll(list);
            }
        }
        2oG r12 = 2o6.A04(r34);
        2o6 r13 = r12.A01;
        r13.A0U = true;
        r13.A0Y = false;
        r13.A0Z = true;
        r12.A2A(r0);
        r12.A2D(builderA0q.build());
        r13.A0W = z2;
        r13.A0V = z3;
        r13.A0b = true;
        r12.A24(r2);
        r13.A03 = i;
        r13.A02 = 0;
        r13.A01 = i2;
        r13.A05 = i3;
        r13.A06 = i4;
        r13.A00 = i5;
        r13.A0E = null;
        r13.A0P = null;
        r13.A04 = -12425294;
        r13.A0N = null;
        r12.A2E(z4);
        r12.A2C(r5);
        r13.A0Q = str;
        r12.A2B(r7);
        r13.A0D = r34.A0B(C3748Ly7.class, "ResponseStateComponent", -1873243140);
        r12.A1T(r34.A0B(C3748Ly7.class, "ResponseStateComponent", 1803022739));
        r13.A0a = true;
        r13.A0d = false;
        r12.A1n("ResponseStateComponentViewTag");
        r13.A0I = r4;
        r12.A1p("trigger_tag");
        r12.A1V(r9);
        2Ib r14 = 2IW.A00(r34);
        r14.A24(r12.A23());
        r14.A0I();
        r14.A1k(r6);
        r14.A0K();
        r11.A23(r14);
        if (r10 != null && r10.A02 == 2 && !z4 && z5) {
            r7.A03();
            if (r34.A01 != null) {
                r34.A0Q(new 2of(ANR.A1b(false), -2147483647), C3748Ly7.class);
            }
        }
        if (z) {
            if (r10 == null) {
                if (c3754LyD == null) {
                    C2579LfC c2579LfCA04 = C3754LyD.A04(r34);
                    c2579LfCA04.A01.A01 = ((3DF) c2579LfCA04).A03.A0A(2132024444);
                    BitSet bitSet = c2579LfCA04.A02;
                    bitSet.set(0);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    C3754LyD c3754LyD2 = c2579LfCA04.A01;
                    c3754LyD2.A00 = alignment;
                    c3754LyD2.A02 = runnable;
                    3DF.A05(bitSet, c2579LfCA04.A03, 1);
                    c2579LfCA04.A0B();
                    c3754LyD = c2579LfCA04.A01;
                }
                r1 = Fv4.A0Y(c3754LyD, r34);
                r1.A0I();
                r1.A1k(r6);
                r1.A1T(r34.A0B(C3748Ly7.class, "ResponseStateComponent", -1126547906));
            } else {
                int i6 = r10.A02;
                if (i6 == 0 || i6 == 1) {
                    if (r8 == null) {
                        B67 b67A04 = B66.A04(r34);
                        b67A04.A0B();
                        r8 = b67A04.A01;
                    }
                    if (18k.A1Y(1B2.A06(), 72340744052546548L)) {
                        C3713LxX c3713LxX = new C3713LxX();
                        C2580LfD c2580LfD = new C2580LfD(c3713LxX, r34, 0);
                        c2580LfD.A03 = new String[]{"componentType", "loadingComponent"};
                        BitSet bitSetA0y = Fv3.A0y(2);
                        c2580LfD.A02 = bitSetA0y;
                        c2580LfD.A01 = c3713LxX;
                        c2580LfD.A00 = r34;
                        bitSetA0y.clear();
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3713LxX.A00 = Fv7.A0O(r8);
                        BitSet bitSet2 = c2580LfD.A02;
                        bitSet2.set(1);
                        c2580LfD.A01.A01 = "response_state_loading";
                        bitSet2.set(0);
                        3DF.A05(bitSet2, c2580LfD.A03, 2);
                        c2580LfD.A0B();
                        r8 = c2580LfD.A01;
                    }
                } else if (r10.A05 != null) {
                    if (c3754LyD == null) {
                        C2579LfC c2579LfCA05 = C3754LyD.A04(r34);
                        c2579LfCA05.A01.A01 = ((3DF) c2579LfCA05).A03.A0A(2132024444);
                        BitSet bitSet3 = c2579LfCA05.A02;
                        bitSet3.set(0);
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                        C3754LyD c3754LyD3 = c2579LfCA05.A01;
                        c3754LyD3.A00 = alignment2;
                        c3754LyD3.A02 = runnable;
                        3DF.A05(bitSet3, c2579LfCA05.A03, 1);
                        c2579LfCA05.A0B();
                        c3754LyD = c2579LfCA05.A01;
                    }
                    r1 = Fv4.A0Y(c3754LyD, r34);
                    r1.A0I();
                    r1.A1k(r6);
                    r1.A1T(r34.A0B(C3748Ly7.class, "ResponseStateComponent", -1126547906));
                } else if (r3 == null) {
                    C2579LfC c2579LfCA06 = C3754LyD.A04(r34);
                    c2579LfCA06.A01.A01 = ((3DF) c2579LfCA06).A03.A0A(2132023098);
                    BitSet bitSet4 = c2579LfCA06.A02;
                    bitSet4.set(0);
                    Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                    C3754LyD c3754LyD4 = c2579LfCA06.A01;
                    c3754LyD4.A00 = alignment3;
                    c3754LyD4.A02 = runnable;
                    3DF.A05(bitSet4, c2579LfCA06.A03, 1);
                    c2579LfCA06.A0B();
                    r8 = c2579LfCA06.A01;
                } else {
                    r8 = r3;
                }
                r1 = Fv4.A0Y(r8, r34);
                r1.A0I();
                r1.A1k(r6);
            }
            r1.A0K();
            r11.A23(r1);
        }
        return r11.A22();
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3805Lz2();
    }

    public 1QY A0z(1PS r3) {
        2mN r1 = Fv3.A0X("ResponseStateComponentSpec_cta");
        Fv8.A1L(r1);
        AbstractC1601L6u.A1S(r1, 280);
        return r1;
    }

    public 1Pk A10(1PS r5, 1Pk r6) {
        1Pk r3 = 1Pk.A00(r6);
        C3805Lz2 c3805Lz2 = (C3805Lz2) Fv5.A0J(r5);
        r3.A05(9B9.class, (Object) null);
        r3.A05(2Cj.class, this.A09);
        r3.A05(2o2.class, c3805Lz2.A01);
        return r3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public Object A11(5nA r9, Object obj) {
        9B9 r1;
        switch (r9.A01) {
            case -1873243140:
                return 001.A0L();
            case -1651598951:
                1PS r6 = r9.A00.A00;
                2o2 r5 = ((C3805Lz2) Fv5.A0J(r6)).A01;
                if (r6.A01 != null) {
                    r6.A0R(Fv6.A0I(true, 1), C3748Ly7.class, "updateState:ResponseStateComponent.onUpdateIsScrollingToTop");
                }
                if (r6.A01 != null) {
                    r6.A0R(Fv6.A0I(false, 0), C3748Ly7.class, "updateState:ResponseStateComponent.onUpdateIsScrollToTopButtonVisible");
                }
                r5.A05(0, true);
                return null;
            case -1423543958:
                1PS r4 = r9.A00.A00;
                int i = ((2vg) obj).A00;
                1Pz r2 = ((C3805Lz2) Fv5.A0J(r4)).A00;
                if (i != 1 && i != 3 && i != 4) {
                    return null;
                }
                if (r4.A01 != null) {
                    r4.A0Q(AbstractC1602L6v.A0Y(true), C3748Ly7.class);
                }
                1QV eventTrigger = 1Jx.getEventTrigger(r4, -238194236, r2);
                if (eventTrigger != null) {
                    MWY mwy = new MWY();
                    mwy.A00 = 1;
                    eventTrigger.A00(mwy, new Object[0]);
                    return null;
                }
                return null;
            case -1126547906:
                r9.A00.A00.A0K(6BS.class);
                195.A02(32885);
                return null;
            case -1048037474:
                7Bs.A1G(r9, obj);
                return null;
            case -714058481:
                1PS r3 = r9.A00.A00;
                int i2 = ((Uam) obj).A00;
                boolean z = ((C3805Lz2) r3.A0G(Fv5.A0J(r3))).A07;
                6BS r7 = (6BS) r3.A0K(6BS.class);
                2vf r8 = (2vf) 195.A02(16737);
                62e r0 = (62e) 195.A02(32885);
                if (i2 == 0 && (r1 = r0.A04(r7)) != null) {
                    r1.markerPoint("LAYOUT_BEFORE_INSERT");
                    r1.EGL("layout_before_insert_enabled", z);
                    int markerId = r1.getMarkerId();
                    5nA r10 = r3.A0B(C3748Ly7.class, "ResponseStateComponent", -1423543958);
                    0Fp.A05(002.A0n(markerId), "Marker is empty");
                    3ZQ r11 = new 3ZQ();
                    r11.A01 = r10;
                    r11.A00 = markerId;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (r8.A05) {
                        r8.A04.execute(new 44y(r11, r8));
                        return null;
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public void A14(1PS r14, 2vS r15) {
        C3805Lz2 c3805Lz2 = (C3805Lz2) r15;
        1OM r6 = new 1OM();
        2o2 r1 = this.A0B;
        5kd r7 = this.A0C;
        2oA r2 = (2oA) r14.A0K(2oA.class);
        if (r1 == null) {
            r1 = new 2o2();
        }
        ((54R) r6).A00 = r1;
        Hb9 hb9 = new Hb9(r6);
        if (r2 != null) {
            2oA r3 = r7.CqG();
            60j r9 = r3.A00;
            boolean zA1T = 001.A1T(r9);
            2Ar r8 = r3.A02;
            Integer num = r3.A03;
            boolean z = r2.A04;
            boolean z2 = r2.A01;
            if (!zA1T) {
                r9 = r2.A00;
            }
            5fw r0 = r7.A5Y();
            if (r8 == null) {
                r8 = new 2Ar();
            }
            r0.FRI(new 2oA(r8, r9, num, z2, z));
            r7 = r0.ASh();
        }
        1Pz r4 = new 1Pz();
        String strA0f = 18l.A0f();
        Object obj = ((54R) r6).A00;
        if (obj != null) {
            c3805Lz2.A01 = (2o2) obj;
        }
        c3805Lz2.A05 = hb9;
        c3805Lz2.A08 = false;
        c3805Lz2.A07 = false;
        if (r7 != null) {
            c3805Lz2.A02 = r7;
        }
        c3805Lz2.A00 = r4;
        c3805Lz2.A06 = strA0f;
        c3805Lz2.A03 = false;
        c3805Lz2.A04 = false;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        Integer numValueOf = Integer.valueOf(this.A00);
        Boolean boolValueOf = Boolean.valueOf(this.A0H);
        Boolean boolValueOf2 = Boolean.valueOf(this.A0I);
        Boolean boolValueOf3 = Boolean.valueOf(this.A0J);
        1Jx r12 = this.A06;
        1Jx r11 = this.A07;
        2o2 r10 = this.A0B;
        Boolean boolA0M = 001.A0M();
        6C6 r9 = this.A05;
        Integer numValueOf2 = Integer.valueOf(this.A01);
        1Jx r8 = this.A08;
        List list = this.A0G;
        5kd r6 = this.A0C;
        Integer numValueOf3 = Integer.valueOf(this.A02);
        Object[] objArr = new Object[42];
        System.arraycopy(new Object[]{null, -12425294, this.A0D, Integer.valueOf(this.A03), 0, this.A0A, this.A0F, false, false, this.A09, Integer.valueOf(this.A04), null, null, false, this.A0E}, 18m.A1P(new Object[]{numValueOf, boolValueOf, boolValueOf2, boolValueOf3, r12, r11, r10, false, 0, false, false, boolA0M, r9, null, null, numValueOf2, r8, false, boolA0M, null, list, 0, r6, null, null, null, numValueOf3}, objArr) ? 1 : 0, objArr, 27, 15);
        return objArr;
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        C3748Ly7 c3748Ly7MakeShallowCopy = super/*X.1Jx*/.makeShallowCopy();
        1Jx r0 = c3748Ly7MakeShallowCopy.A06;
        c3748Ly7MakeShallowCopy.A06 = r0 != null ? r0.makeShallowCopy() : null;
        1Jx r1 = c3748Ly7MakeShallowCopy.A07;
        c3748Ly7MakeShallowCopy.A07 = r1 != null ? r1.makeShallowCopy() : null;
        1Jx r2 = c3748Ly7MakeShallowCopy.A08;
        c3748Ly7MakeShallowCopy.A08 = r2 != null ? r2.makeShallowCopy() : null;
        3DI r3 = c3748Ly7MakeShallowCopy.A0A;
        c3748Ly7MakeShallowCopy.A0A = r3 != null ? r3.A0c() : null;
        return c3748Ly7MakeShallowCopy;
    }
}
