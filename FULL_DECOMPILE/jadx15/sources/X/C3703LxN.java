package X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LxN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3703LxN extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A02;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C5077MgZ A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public EnumC4149MDs A05;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public EnumC4150MDt A06;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4564MUp A07;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4439MPo A08;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MCB A09;

    @Comparable(type = 12)
    @Prop(resType = iHq.A09)
    public 5nA A0A;

    @Comparable(type = 16)
    @Prop(resType = iHq.A09)
    public CharSequence A0B;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0E;

    public C3703LxN() {
        super("FDSIconToggleButtonImplComponent");
    }

    public 1Jx A0w(1PS r17) {
        C4439MPo c4439MPo = this.A08;
        EnumC4150MDt enumC4150MDt = this.A06;
        MCB mcb = this.A09;
        C5077MgZ c5077MgZ = this.A04;
        EnumC4149MDs enumC4149MDs = this.A05;
        boolean z = this.A0E;
        C4564MUp c4564MUp = this.A07;
        int i = this.A03;
        int i2 = this.A00;
        int i3 = this.A02;
        int i4 = this.A01;
        boolean z2 = this.A0D;
        CharSequence charSequence = this.A0B;
        5nA r0 = this.A0A;
        csz.A0n(r17);
        Fv8.A1R(c4439MPo, enumC4150MDt, mcb, c5077MgZ, enumC4149MDs);
        csz.A0k(c4564MUp);
        LGH lgh = new LGH(r17);
        ((AbstractC1824LGq) lgh).A00 = c5077MgZ;
        lgh.A0P(charSequence);
        ((AbstractC1824LGq) lgh).A01 = z ? EnumC4250MHz.FILLED : EnumC4250MHz.OUTLINE;
        ((AbstractC1824LGq) lgh).A02 = enumC4149MDs;
        ((AbstractC1824LGq) lgh).A03 = enumC4150MDt;
        lgh.A05 = mcb;
        if (r0 == null) {
            r0 = r17.A0B(C3703LxN.class, "FDSIconToggleButtonImplComponent", -192506059);
        }
        lgh.A06 = r0;
        lgh.A0R("android.widget.Button");
        LH3.A08(lgh).A1P(r17.A0C(C3703LxN.class, "FDSIconToggleButtonImplComponent", ANR.A1b(z), 466811311));
        lgh.A0M(2J8.A09, i);
        lgh.A0M(2J8.A03, i2);
        lgh.A0M(2J8.A08, i3);
        lgh.A0M(2J8.A04, i4);
        lgh.A04 = c4564MUp;
        lgh.A08 = z2;
        3DF r1 = lgh.ASx(c4439MPo);
        if (r1 != null) {
            return r1.A22();
        }
        return null;
    }

    public Object A11(5nA r10, Object obj) {
        int i = r10.A01;
        if (i == -1048037474) {
            7Bs.A1G(r10, obj);
            return null;
        }
        if (i == -192506059) {
            1PS r1 = r10.A00.A00;
            View view = ((1R7) obj).A00;
            csz.A0n(r1);
            csz.A0o(view);
            return null;
        }
        if (i == 466811311) {
            C5115MhF c5115MhF = (C5115MhF) obj;
            1K1 r0 = r10.A00;
            C3703LxN c3703LxN = r0.A01;
            1PS r7 = r0.A00;
            View view2 = c5115MhF.A00;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c5115MhF.A02;
            0JY r4 = c5115MhF.A01;
            boolean zA0i = 18o.A0i(r10.A03, 0);
            boolean z = c3703LxN.A0C;
            Fv7.A1X(r7, view2, accessibilityNodeInfoCompat, r4);
            r4.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.A02.setHintText(r7.A0M(2132023790));
            if (z) {
                accessibilityNodeInfoCompat.A0N(z);
                accessibilityNodeInfoCompat.A0O(zA0i);
            }
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A0C), this.A0A, this.A0B, this.A08, Boolean.valueOf(this.A0D), this.A04, this.A05, Boolean.valueOf(this.A0E), Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A07, this.A09, this.A06};
    }
}
