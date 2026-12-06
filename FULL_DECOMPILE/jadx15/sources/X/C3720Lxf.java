package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.widget.SwitchCompat;

/* JADX INFO: renamed from: X.Lxf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3720Lxf extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public ColorStateList A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public ColorStateList A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A06)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A06)
    public Drawable A03;
    public 5nA A04;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A06;

    public C3720Lxf() {
        super("Switch");
        this.A06 = true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.M2X, android.view.View, android.widget.CompoundButton, com.facebook.widget.SwitchCompat] */
    public void A0q(1PS r7, 1OT r8, 1Oh r9, 1Nv r10, int i, int i2) {
        boolean z = this.A05;
        boolean z2 = this.A06;
        Drawable drawable = this.A02;
        Drawable drawable2 = this.A03;
        csz.A0n(r7);
        csz.A0h(r10);
        Context context = r7.A0B;
        csz.A0n(context);
        ?? m2x = new M2X(context);
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            ((SwitchCompat) m2x).A0A = drawableMutate;
            drawableMutate.setState(m2x.getDrawableState());
            m2x.requestLayout();
        }
        if (drawable2 != null) {
            Drawable drawableMutate2 = drawable2.mutate();
            ((SwitchCompat) m2x).A0B = drawableMutate2;
            drawableMutate2.setState(m2x.getDrawableState());
            m2x.requestLayout();
        }
        AbstractC1603L6w.A16(m2x, i, i2);
        if (m2x.A01) {
            m2x.setChecked(z);
        } else {
            m2x.A02(z);
        }
        m2x.setEnabled(z2);
        AbstractC1603L6w.A17(m2x, r10, i, i2);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [X.M2X, android.widget.CompoundButton, android.widget.CompoundButton$OnCheckedChangeListener, java.lang.Object] */
    public void A0r(1PS r2, 1Oh r3, Object obj) {
        ?? r4 = (M2X) obj;
        csz.A0n(r2);
        csz.A0o((Object) r4);
        C3720Lxf c3720Lxf = r2.A01;
        r4.A00 = c3720Lxf == null ? null : c3720Lxf.A04;
        r4.setOnCheckedChangeListener(r4);
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [X.M2X, android.view.View, android.widget.CompoundButton, com.facebook.widget.SwitchCompat, java.lang.Object] */
    public void A0s(1PS r9, 1Oh r10, Object obj) {
        Drawable drawable;
        Drawable drawable2;
        ?? r11 = (M2X) obj;
        ColorStateList colorStateList = this.A00;
        ColorStateList colorStateList2 = this.A01;
        boolean z = this.A05;
        boolean z2 = this.A06;
        Drawable drawable3 = this.A02;
        Drawable drawable4 = this.A03;
        boolean zA1S = 18m.A1S(r9, (Object) r11);
        if (r11.A01) {
            r11.setChecked(z);
        } else {
            r11.A02(z);
        }
        r11.setEnabled(z2);
        if (drawable3 != null) {
            Drawable drawableMutate = drawable3.mutate();
            ((SwitchCompat) r11).A0A = drawableMutate;
            drawableMutate.setState(r11.getDrawableState());
            r11.requestLayout();
        }
        if (drawable4 != null) {
            Drawable drawableMutate2 = drawable4.mutate();
            ((SwitchCompat) r11).A0B = drawableMutate2;
            drawableMutate2.setState(r11.getDrawableState());
            r11.requestLayout();
        }
        if (colorStateList != null && (drawable2 = ((SwitchCompat) r11).A0A) != null) {
            drawable2.mutate().setTintList(colorStateList);
            r11.invalidate();
        }
        if (colorStateList2 != null && (drawable = ((SwitchCompat) r11).A0B) != null) {
            drawable.mutate().setTintList(colorStateList2);
            r11.invalidate();
        }
        r11.A01 = zA1S;
        Context context = r9.A0B;
        ((SwitchCompat) r11).A0G = context.getString(2132017943);
        r11.requestLayout();
        ((SwitchCompat) r11).A0F = context.getString(2132017942);
        r11.requestLayout();
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [X.M2X, android.widget.CompoundButton, java.lang.Object] */
    public void A0t(1PS r2, 1Oh r3, Object obj) {
        ?? r4 = (M2X) obj;
        csz.A0o((Object) r4);
        r4.setOnCheckedChangeListener(null);
        r4.A00 = null;
    }

    public boolean canMeasure() {
        return true;
    }

    public 2Gc getMountType() {
        return 2Gc.A04;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        if (r1.equals(r0) == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isEquivalentProps(X.1Jx r5) {
        /*
            r4 = this;
            r3 = 1
            if (r4 == r5) goto L5e
            r2 = 0
            if (r5 == 0) goto L2a
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r0 = r5.getClass()
            if (r1 != r0) goto L2a
            X.Lxf r5 = (X.C3720Lxf) r5
            boolean r1 = r4.A05
            boolean r0 = r5.A05
            if (r1 != r0) goto L2a
            boolean r1 = r4.A06
            boolean r0 = r5.A06
            if (r1 != r0) goto L2a
            android.graphics.drawable.Drawable r1 = r4.A02
            android.graphics.drawable.Drawable r0 = r5.A02
            if (r1 == 0) goto L2b
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L2e
        L2a:
            return r2
        L2b:
            if (r0 == 0) goto L2e
            return r2
        L2e:
            android.content.res.ColorStateList r1 = r4.A00
            android.content.res.ColorStateList r0 = r5.A00
            if (r1 == 0) goto L3b
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3e
            return r2
        L3b:
            if (r0 == 0) goto L3e
            return r2
        L3e:
            android.graphics.drawable.Drawable r1 = r4.A03
            android.graphics.drawable.Drawable r0 = r5.A03
            if (r1 == 0) goto L4b
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L4e
            return r2
        L4b:
            if (r0 == 0) goto L4e
            return r2
        L4e:
            android.content.res.ColorStateList r1 = r4.A01
            android.content.res.ColorStateList r0 = r5.A01
            if (r1 == 0) goto L5b
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L5e
            return r2
        L5b:
            if (r0 == 0) goto L5e
            return r2
        L5e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C3720Lxf.isEquivalentProps(X.1Jx):boolean");
    }

    public boolean isPureRender() {
        return true;
    }

    public Object onCreateMountContent(Context context) {
        csz.A0n(context);
        return new M2X(context);
    }
}
