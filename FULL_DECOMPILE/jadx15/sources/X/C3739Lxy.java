package X;

import android.content.Context;
import android.content.res.ColorStateList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lxy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3739Lxy extends 1Nm {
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

    public C3739Lxy() {
        super("FDSRadioButtonImplComponent");
    }

    public void A0q(1PS r4, 1OT r5, 1Oh r6, 1Nv r7, int i, int i2) {
        csz.A0n(r4);
        csz.A0h(r7);
        Context context = r4.A0B;
        csz.A0n(context);
        AbstractC1603L6w.A17(new LCS(context, null), r7, i, i2);
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [X.LCS, X.W44, android.view.View, android.widget.CompoundButton, java.lang.Object] */
    public void A0s(1PS r11, 1Oh r12, Object obj) {
        ?? r13 = (LCS) obj;
        boolean z = this.A02;
        boolean z2 = this.A04;
        boolean z3 = this.A03;
        37y r1 = r11.A0E();
        C4439MPo c4439MPo = this.A00;
        MMP mmp = new MMP();
        mmp.A01 = r1;
        mmp.A00 = c4439MPo;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        2Gt r8 = Fv5.A0F(r1, 0);
        ColorStateList colorStateListA0L = (ColorStateList) r11.A0I(r8, mmp);
        if (colorStateListA0L == null) {
            C4439MPo c4439MPo2 = this.A00;
            csz.A0q(c4439MPo2, 0);
            colorStateListA0L = AbstractC1602L6v.A0L(A05, c4439MPo2.A00(1js.A01), c4439MPo2.A00(1js.A29));
            r11.A0O(r8, mmp, colorStateListA0L);
        }
        37y r2 = r11.A0E();
        C4439MPo c4439MPo3 = this.A00;
        MMO mmo = new MMO();
        mmo.A01 = r2;
        mmo.A00 = c4439MPo3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        2Gt r3 = Fv5.A0F(r2, 1);
        ColorStateList colorStateListValueOf = (ColorStateList) r11.A0I(r3, mmo);
        if (colorStateListValueOf == null) {
            C4439MPo c4439MPo4 = this.A00;
            csz.A0n(c4439MPo4);
            colorStateListValueOf = ColorStateList.valueOf(c4439MPo4.A00(1js.A0f));
            csz.A0a(colorStateListValueOf);
            r11.A0O(r3, mmo, colorStateListValueOf);
        }
        csz.A0o((Object) r13);
        r13.setEnabled(z2);
        C3739Lxy c3739Lxy = r11.A01;
        r13.A00 = c3739Lxy == null ? null : c3739Lxy.A01;
        r13.setChecked(z);
        if (!z2) {
            colorStateListA0L = colorStateListValueOf;
        }
        XMQ xmq = ((W44) r13).A01;
        if (xmq != null) {
            xmq.A00 = colorStateListA0L;
            xmq.A02 = true;
            XMQ.A00(xmq);
        }
        r13.setClickable(z3);
    }

    public void A0u(1PS r2, 1Oh r3, Object obj) {
        LCS lcs = (LCS) obj;
        csz.A0o(lcs);
        lcs.A00 = null;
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
                C3739Lxy c3739Lxy = (C3739Lxy) r5;
                C4439MPo c4439MPo = this.A00;
                C4439MPo c4439MPo2 = c3739Lxy.A00;
                if (c4439MPo != null) {
                    if (c4439MPo.equals(c4439MPo2)) {
                    }
                } else if (c4439MPo2 != null) {
                    return false;
                }
                if (this.A02 != c3739Lxy.A02 || this.A03 != c3739Lxy.A03 || this.A04 != c3739Lxy.A04) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public Object onCreateMountContent(Context context) {
        csz.A0n(context);
        return new LCS(context, null);
    }
}
