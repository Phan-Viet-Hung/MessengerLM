package X;

import android.content.Context;
import android.view.View;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lxh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3722Lxh extends 1Nm {

    @Comparable(type = 10)
    @Prop(resType = iHq.A09)
    public 1Jx A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 7eu A01;

    public C3722Lxh() {
        super("ShimmerComponent");
    }

    public boolean A0V() {
        return true;
    }

    public void A0l(1PS r6, 1OT r7, 1Oh r8) {
        ComponentTree componentTree = ((C3771LyU) Fv5.A0J(r6)).A00;
        csz.A0o(r7);
        csz.A0f(componentTree);
        3cQ r3 = ((2aI) r7).A01;
        componentTree.A0a((1Nv) null, View.MeasureSpec.makeMeasureSpec(r3.A0B(), 1073741824), View.MeasureSpec.makeMeasureSpec(r3.A05(), 1073741824));
    }

    public void A0q(1PS r3, 1OT r4, 1Oh r5, 1Nv r6, int i, int i2) {
        ComponentTree componentTree = ((C3771LyU) Fv5.A0J(r3)).A00;
        1Jx r0 = this.A00;
        csz.A0i(componentTree);
        componentTree.A0U(r0);
        componentTree.A0a(r6, i, i2);
    }

    public void A0s(1PS r5, 1Oh r6, Object obj) {
        C3771LyU c3771LyU = (C3771LyU) Fv5.A0J(r5);
        M27 m27 = (M27) obj;
        7eu r3 = this.A01;
        ComponentTree componentTree = c3771LyU.A00;
        csz.A0o(m27);
        csz.A0g(componentTree);
        LithoView lithoView = m27.A00;
        if (lithoView.A01 != componentTree) {
            lithoView.A13(componentTree);
        }
        m27.A02(r3);
    }

    public void A0u(1PS r3, 1Oh r4, Object obj) {
        M27 m27 = (M27) obj;
        csz.A0o(m27);
        m27.A00.A13((ComponentTree) null);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3771LyU();
    }

    public void A14(1PS r3, 2vS r4) {
        1Jx r1 = this.A00;
        csz.A0n(r3);
        20b r2 = ComponentTree.A04(r1, 1PS.A01(r3));
        r2.A02(r3.A03.A01.A0O);
        ((C3771LyU) r4).A00 = r2.A00();
    }

    public boolean A15() {
        return true;
    }

    public boolean AUK() {
        return true;
    }

    public boolean canMeasure() {
        return true;
    }

    public 2Gc getMountType() {
        return 2Gc.A04;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (X.1QF.A05(r1, r0) == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isEquivalentProps(X.1Jx r5) {
        /*
            r4 = this;
            r3 = 1
            if (r4 == r5) goto L32
            r2 = 0
            if (r5 == 0) goto L1e
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r0 = r5.getClass()
            if (r1 != r0) goto L1e
            X.Lxh r5 = (X.C3722Lxh) r5
            X.1Jx r1 = r4.A00
            X.1Jx r0 = r5.A00
            if (r1 == 0) goto L1f
            boolean r0 = X.1QF.A05(r1, r0)
            if (r0 != 0) goto L22
        L1e:
            return r2
        L1f:
            if (r0 == 0) goto L22
            return r2
        L22:
            X.7eu r1 = r4.A01
            X.7eu r0 = r5.A01
            if (r1 == 0) goto L2f
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L32
            return r2
        L2f:
            if (r0 == 0) goto L32
            return r2
        L32:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C3722Lxh.isEquivalentProps(X.1Jx):boolean");
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        C3722Lxh c3722LxhMakeShallowCopy = super/*X.1Jx*/.makeShallowCopy();
        c3722LxhMakeShallowCopy.A00 = Fv7.A0P(c3722LxhMakeShallowCopy.A00);
        return c3722LxhMakeShallowCopy;
    }

    public Object onCreateMountContent(Context context) {
        csz.A0n(context);
        M27 m27 = new M27(context);
        LithoView lithoViewA0G = Fv5.A0G(context);
        m27.A00 = lithoViewA0G;
        m27.addView(lithoViewA0G);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m27;
    }
}
