package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ly6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3747Ly6 extends 1Nm {
    public static final int[][] A05 = AbstractC1604L6x.A1b();

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4439MPo A00;
    public 5nA A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A02;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A04;

    public C3747Ly6() {
        super("FDSCheckBoxImplComponent");
    }

    public void A0q(1PS r5, 1OT r6, 1Oh r7, 1Nv r8, int i, int i2) {
        csz.A0n(r5);
        csz.A0h(r8);
        Context context = r5.A0B;
        csz.A0n(context);
        AbstractC1603L6w.A17(new LCQ(context, null, 2130969024), r8, i, i2);
    }

    public void A0r(1PS r1, 1Oh r2, Object obj) {
        AppCompatCheckBox appCompatCheckBox = (LCQ) obj;
        csz.A0o(appCompatCheckBox);
        appCompatCheckBox.setOnCheckedChangeListener(appCompatCheckBox);
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [X.LCQ, android.view.View, android.widget.CompoundButton, androidx.appcompat.widget.AppCompatCheckBox, java.lang.Object] */
    public void A0s(1PS r11, 1Oh r12, Object obj) {
        ?? r13 = (LCQ) obj;
        boolean z = this.A02;
        boolean z2 = this.A04;
        boolean z3 = this.A03;
        37y r1 = r11.A0E();
        C4439MPo c4439MPo = this.A00;
        MMN mmn = new MMN();
        mmn.A01 = r1;
        mmn.A00 = c4439MPo;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        2Gt r8 = Fv5.A0F(r1, 0);
        ColorStateList colorStateListA0L = (ColorStateList) r11.A0I(r8, mmn);
        if (colorStateListA0L == null) {
            C4439MPo c4439MPo2 = this.A00;
            csz.A0q(c4439MPo2, 0);
            colorStateListA0L = AbstractC1602L6v.A0L(A05, c4439MPo2.A00(1js.A01), c4439MPo2.A00(1js.A29));
            r11.A0O(r8, mmn, colorStateListA0L);
        }
        37y r2 = r11.A0E();
        C4439MPo c4439MPo3 = this.A00;
        MMM mmm = new MMM();
        mmm.A01 = r2;
        mmm.A00 = c4439MPo3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        2Gt r3 = Fv5.A0F(r2, 1);
        ColorStateList colorStateListValueOf = (ColorStateList) r11.A0I(r3, mmm);
        if (colorStateListValueOf == null) {
            C4439MPo c4439MPo4 = this.A00;
            csz.A0n(c4439MPo4);
            colorStateListValueOf = ColorStateList.valueOf(c4439MPo4.A00(1js.A0f));
            csz.A0a(colorStateListValueOf);
            r11.A0O(r3, mmm, colorStateListValueOf);
        }
        csz.A0q((Object) r13, 1);
        C3747Ly6 c3747Ly6 = r11.A01;
        r13.A00 = c3747Ly6 == null ? null : c3747Ly6.A01;
        r13.setChecked(z);
        r13.setEnabled(z2);
        if (!z2) {
            colorStateListA0L = colorStateListValueOf;
        }
        XMQ xmq = ((AppCompatCheckBox) r13).A01;
        if (xmq != null) {
            xmq.A00 = colorStateListA0L;
            xmq.A02 = true;
            XMQ.A00(xmq);
        }
        r13.setClickable(z3);
        r13.setButtonDrawable(2132541791);
    }

    public void A0t(1PS r2, 1Oh r3, Object obj) {
        CompoundButton compoundButton = (CompoundButton) obj;
        csz.A0o(compoundButton);
        compoundButton.setOnCheckedChangeListener(null);
    }

    public void A0u(1PS r2, 1Oh r3, Object obj) {
        LCQ lcq = (LCQ) obj;
        csz.A0o(lcq);
        lcq.A00 = null;
    }

    public boolean canMeasure() {
        return true;
    }

    public 2Gc getMountType() {
        return 2Gc.A04;
    }

    public boolean isEquivalentProps(1Jx r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C3747Ly6 c3747Ly6 = (C3747Ly6) r5;
                C4439MPo c4439MPo = this.A00;
                C4439MPo c4439MPo2 = c3747Ly6.A00;
                if (c4439MPo != null) {
                    if (c4439MPo.equals(c4439MPo2)) {
                    }
                } else if (c4439MPo2 != null) {
                    return false;
                }
                if (this.A02 != c3747Ly6.A02 || this.A03 != c3747Ly6.A03 || this.A04 != c3747Ly6.A04) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public Object onCreateMountContent(Context context) {
        csz.A0n(context);
        return new LCQ(context, null, 2130969024);
    }
}
