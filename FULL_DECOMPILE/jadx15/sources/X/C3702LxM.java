package X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LxM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3702LxM extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C5077MgZ A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C5033Mfk A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MDy A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public EnumC4139MDi A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public EnumC4137MDg A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4439MPo A05;
    public 5nA A06;

    @Comparable(type = 16)
    @Prop(resType = iHq.A09)
    public CharSequence A07;

    @Comparable(type = 16)
    @Prop(resType = iHq.A09)
    public CharSequence A08;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A09;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0C;

    public C3702LxM() {
        super("FDSToggleButtonImplComponent");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    public 1Jx A0w(1PS r15) {
        boolean z;
        C5077MgZ c5077MgZ = this.A00;
        C4439MPo c4439MPo = this.A05;
        String str = this.A09;
        CharSequence charSequence = this.A07;
        CharSequence charSequence2 = this.A08;
        boolean z2 = this.A0C;
        EnumC4137MDg enumC4137MDg = this.A04;
        EnumC4139MDi enumC4139MDi = this.A03;
        MDy mDy = this.A02;
        C5033Mfk c5033Mfk = this.A01;
        boolean z3 = this.A0B;
        boolean z4 = this.A0A;
        r15.A0K(ContextChain.class);
        csz.A0f(c4439MPo);
        csz.A0l(enumC4137MDg);
        AbstractC1602L6v.A1R(enumC4139MDi, mDy, c5033Mfk);
        MEC mec = (!z2 ? z3 : !z3) ? enumC4137MDg.inactive : enumC4137MDg.active;
        LGI lgi = new LGI(r15);
        ((AbstractC1833LGz) lgi).A00 = c5077MgZ;
        CharSequence charSequence3 = charSequence2;
        if (z2) {
            charSequence3 = charSequence;
        }
        lgi.A0P(charSequence3);
        lgi.A0a(str);
        lgi.A0X(mec);
        lgi.A0W(mDy);
        ((AbstractC1833LGz) lgi).A03 = null;
        lgi.A0Y(enumC4139MDi);
        ((AbstractC1833LGz) lgi).A01 = z2 ? EnumC4250MHz.FILLED : EnumC4250MHz.OUTLINE;
        lgi.A07 = r15.A0A(C3702LxM.class, "FDSToggleButtonImplComponent");
        lgi.A0B = z4;
        lgi.A0R("android.widget.Button");
        if (charSequence != null) {
            z = charSequence.equals(charSequence2);
        }
        LH3.A08(lgi).A1P(r15.A0C(C3702LxM.class, "FDSToggleButtonImplComponent", new Object[]{Boolean.valueOf(z2), Boolean.valueOf(z)}, 466811311));
        ((AbstractC1833LGz) lgi).A02 = c5033Mfk;
        CallerContext callerContext = c4439MPo.A00;
        if (callerContext == null) {
            callerContext = CallerContext.A08;
        }
        return lgi.A0D(callerContext);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public Object A11(5nA r11, Object obj) throws 0Up {
        5nA r2;
        int i = r11.A01;
        if (i == -1351902487) {
            1K1 r1 = r11.A00;
            C3702LxM c3702LxM = r1.A01;
            1PS r5 = r1.A00;
            View view = ((1R7) obj).A00;
            boolean z = c3702LxM.A0C;
            csz.A0n(r5);
            csz.A0o(view);
            if (18k.A1Y(AbstractC1603L6w.A0S(), 72340658153527956L)) {
                AbstractC5180MiP.A02(view, !z ? MDZ.TOGGLE_ON : MDZ.TOGGLE_OFF);
            }
            C3702LxM c3702LxM2 = r5.A01;
            if (c3702LxM2 != null && (r2 = c3702LxM2.A06) != null) {
                MXO mxo = new MXO();
                mxo.A00 = view;
                mxo.A01 = !z;
                r2.A00(mxo);
                return null;
            }
        } else {
            if (i == -1048037474) {
                7Bs.A1G(r11, obj);
                return null;
            }
            if (i == 466811311) {
                C5115MhF c5115MhF = (C5115MhF) obj;
                1PS r8 = r11.A00.A00;
                View view2 = c5115MhF.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c5115MhF.A02;
                0JY r6 = c5115MhF.A01;
                Object[] objArr = r11.A03;
                boolean zA0i = 18o.A0i(objArr, 0);
                boolean zA0i2 = 18o.A0i(objArr, 1);
                csz.A0n(r8);
                7Bs.A17(1, view2, accessibilityNodeInfoCompat, r6);
                r6.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A02.setHintText(r8.A0M(2132023790));
                if (zA0i2) {
                    accessibilityNodeInfoCompat.A0N(true);
                    accessibilityNodeInfoCompat.A0O(zA0i);
                }
            }
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A07, this.A05, Boolean.valueOf(this.A0A), this.A01, this.A00, this.A08, Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C), this.A09, null, this.A02, this.A04, this.A03};
    }
}
