package X;

import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.util.Iterator;

/* JADX INFO: renamed from: X.L7i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1615L7i extends FrameLayout {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public ObjectAnimator A0B;
    public ComponentTree A0C;
    public ComponentTree A0D;
    public LithoView A0E;
    public 2qz A0F;
    public 2qy A0G;
    public 2lj A0H;
    public NSK A0I;
    public C1644L8l A0J;
    public Integer A0K;
    public Integer A0L;
    public Integer A0M;
    public Integer A0N;
    public String A0O;
    public String A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public float A0W;

    private final float A00() {
        return (this.A0E.getTranslationX() + this.A08) - this.A0A;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        if (A09() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001c, code lost:
    
        return X.0Rv.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0021, code lost:
    
        if (A09() != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0025, code lost:
    
        return X.0Rv.A00;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Integer A01(java.lang.Integer r3) throws X.0Up {
        /*
            r2 = this;
            int r1 = r3.intValue()
            r0 = 0
            if (r1 == r0) goto L14
            r0 = 1
            if (r1 == r0) goto L1d
            r0 = 2
            if (r1 != r0) goto Lf
            r0 = 0
            return r0
        Lf:
            X.0Up r0 = X.18k.A1A()
            throw r0
        L14:
            boolean r0 = r2.A09()
            if (r0 == 0) goto L23
        L1a:
            java.lang.Integer r0 = X.0Rv.A01
            return r0
        L1d:
            boolean r0 = r2.A09()
            if (r0 == 0) goto L1a
        L23:
            java.lang.Integer r0 = X.0Rv.A00
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1615L7i.A01(java.lang.Integer):java.lang.Integer");
    }

    private final void A02() {
        ComponentTree componentTree = this.A0D;
        if (componentTree == null) {
            C1644L8l c1644L8l = this.A0J;
            if (c1644L8l == null || (componentTree = (ComponentTree) c1644L8l.A00.getValue()) == null) {
                componentTree = null;
            } else {
                this.A0D = componentTree;
            }
        }
        LithoView lithoView = this.A0E;
        if (lithoView.A01 == componentTree || componentTree == null) {
            return;
        }
        A04(componentTree, this);
        boolean zA09 = A09();
        int i = this.A07;
        if (!zA09) {
            i = -i;
        }
        this.A06 = i;
        lithoView.setTranslationX(i);
    }

    private final void A03() {
        2lj r3 = this.A0H;
        if (r3 != null) {
            for (C1615L7i c1615L7i : r3.A01) {
                if (!csz.areEqual(c1615L7i, this)) {
                    c1615L7i.A0C();
                }
            }
            r3.A00 = this;
        }
    }

    public static final void A04(ComponentTree componentTree, C1615L7i c1615L7i) {
        1Nv r2 = new 1Nv();
        componentTree.A0a(r2, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        c1615L7i.A03 = r2.A01;
        c1615L7i.A02 = r2.A00;
        c1615L7i.A0E.A13(componentTree);
    }

    public static final void A05(C1615L7i c1615L7i) {
        c1615L7i.A08 = 0;
        c1615L7i.A0A = 0;
        2qy r0 = c1615L7i.A0G;
        if (r0 != null) {
            r0.A00(0, 0);
        }
        LithoView lithoView = c1615L7i.A0E;
        float translationX = lithoView.getTranslationX();
        float f = c1615L7i.A06;
        if (translationX != f) {
            lithoView.setTranslationX(f);
        }
        if (c1615L7i.A0V) {
            LithoView lithoView2 = c1615L7i.A0E;
            if (lithoView2.A01 == c1615L7i.A0D) {
                c1615L7i.A03 = c1615L7i.A05;
                c1615L7i.A02 = c1615L7i.A04;
                c1615L7i.A06 = 0;
                lithoView2.setTranslationX(0.0f);
                lithoView2.A13(c1615L7i.A0C);
            }
        }
    }

    public static final void A06(C1615L7i c1615L7i) {
        ObjectAnimator objectAnimator = c1615L7i.A0B;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            ObjectAnimator objectAnimator2 = c1615L7i.A0B;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            c1615L7i.A0B = null;
        }
        c1615L7i.A0S = false;
        c1615L7i.A06 = 0;
        c1615L7i.A08 = 0;
        c1615L7i.A0A = 0;
        2qy r0 = c1615L7i.A0G;
        if (r0 != null) {
            r0.A00(0, 0);
        }
        c1615L7i.A0E.setTranslationX(c1615L7i.A06);
        c1615L7i.A0M = 0Rv.A0Y;
    }

    public static final void A07(C1615L7i c1615L7i, Integer num) {
        float f;
        int i;
        int i2;
        int i3;
        boolean zA09 = c1615L7i.A09();
        int i4 = c1615L7i.A07;
        if (!zA09) {
            i4 = -i4;
        }
        c1615L7i.A06 = i4;
        LithoView lithoView = c1615L7i.A0E;
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 2) {
                throw 001.A0Q("Unexpected preserved drawer state");
            }
            boolean zA010 = c1615L7i.A09();
            i2 = c1615L7i.A06;
            i3 = c1615L7i.A09;
            i = i2 + i3;
            if (!zA010) {
                i = i2 - i3;
            }
            f = i;
        } else if (c1615L7i.A09()) {
            i2 = c1615L7i.A06;
            i3 = c1615L7i.A07;
            i = i2 - i3;
            f = i;
        } else if (c1615L7i.getLayoutDirection() == 1) {
            i = c1615L7i.A06 + c1615L7i.A09;
            f = i;
        } else {
            f = 0.0f;
        }
        lithoView.setTranslationX(f);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00de A[PHI: r1
      0x00de: PHI (r1v3 int) = (r1v1 int), (r1v24 int) binds: [B:55:0x00d7, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    private final void A08(Integer num, Integer num2, float f, boolean z) {
        int i;
        boolean z2;
        if (!this.A0Q && this.A0N == 0Rv.A00) {
            boolean zA1G = 18m.A1G(getLayoutDirection());
            i = this.A06;
            if (zA1G) {
                f = Math.max(f, i);
            } else {
                f = Math.min(f, i);
            }
        } else if (!this.A0R && this.A0N == 0Rv.A01) {
            boolean zA1G2 = 18m.A1G(getLayoutDirection());
            i = this.A06;
            if (zA1G2) {
                f = Math.min(f, i);
            } else {
                i -= this.A09;
                f = Math.max(f, i);
            }
        }
        2qy r4 = this.A0G;
        if (r4 == null || getLayoutDirection() == 1) {
            this.A08 = 0;
            this.A0A = 0;
        } else {
            float f2 = f - this.A06;
            int iMax = f2 > 0.0f ? Math.max(0, (int) (f2 - this.A07)) : 0;
            int iMax2 = f2 < 0.0f ? Math.max(0, (int) ((-f2) - this.A09)) : 0;
            this.A08 = iMax;
            this.A0A = iMax2;
            r4.A00(iMax > 0 ? this.A07 + iMax : 0, iMax2 > 0 ? this.A09 + iMax2 : 0);
        }
        float f3 = (f - this.A08) + this.A0A;
        if (num2 == null) {
            z2 = f == ((float) this.A06);
        }
        LithoView lithoView = this.A0E;
        if (lithoView.getX() == f3) {
            if (!z2 && num2 != 0Rv.A0Y) {
                return;
            } else {
                this.A0M = num2;
            }
        } else {
            if (z) {
                this.A0M = num;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(lithoView, "translationX", f3);
                objectAnimatorOfFloat.addListener(new C1678L9u(this, num2, z2));
                objectAnimatorOfFloat.setDuration(300L);
                AbstractC1601L6u.A1B(objectAnimatorOfFloat);
                0Hq.A00(objectAnimatorOfFloat);
                this.A0B = objectAnimatorOfFloat;
                return;
            }
            this.A0M = num2;
            lithoView.setTranslationX(f3);
            if (!z2 && num2 != 0Rv.A0Y) {
                return;
            }
        }
        A05(this);
    }

    private final boolean A09() {
        return this.A0T && getLayoutDirection() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    private final boolean A0A(float f) {
        boolean z;
        if (!18m.A1G(getLayoutDirection())) {
            if (f < 0.0f && (this.A09 > 0 || A00() > this.A06)) {
                return true;
            }
            if (f < 0.0f || (this.A07 <= 0 && A00() >= this.A06)) {
                return false;
            }
            return true;
        }
        if (this.A0T) {
            z = this.A07 > 0;
        }
        if ((f <= 0.0f || (this.A09 <= 0 && A00() >= this.A06)) && (f > 0.0f || (!z && A00() <= this.A06))) {
            return false;
        }
        return true;
    }

    private final boolean A0B(Integer num, float f) {
        int i;
        if (18m.A1G(getLayoutDirection()) || (i = this.A05) <= 0) {
            return false;
        }
        return f >= Math.max(((float) i) * 0.5f, ((float) (num == 0Rv.A00 ? this.A07 : this.A09)) * 1.4f);
    }

    public final void A0C() {
        Integer num;
        this.A0L = null;
        this.A0O = null;
        Integer num2 = this.A0M;
        Integer num3 = 0Rv.A0Y;
        if (num2 == num3 || num2 == (num = 0Rv.A0j)) {
            return;
        }
        boolean zA09 = A09();
        int i = this.A07;
        if (!zA09) {
            i = -i;
        }
        this.A06 = i;
        A08(num, num3, i, true);
    }

    public final void A0D() {
        A02();
        boolean zA09 = A09();
        int i = this.A06;
        int i2 = this.A09;
        int i3 = i - i2;
        if (zA09) {
            i3 = i + i2;
        }
        A08(0Rv.A0N, 0Rv.A0C, i3, true);
        2qz r0 = this.A0F;
        if (r0 != null) {
            Iterator it = r0.A00.A01.iterator();
            while (it.hasNext()) {
                ((4OC) it.next()).A05.invoke();
            }
        }
        A03();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(-900139157);
        super.onDetachedFromWindow();
        05s.A0C(2081602042, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        csz.A0n(motionEvent);
        float rawX = motionEvent.getRawX();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A0W = rawX;
            this.A00 = rawX;
        } else if (action == 2) {
            float f = rawX - this.A0W;
            if (Math.abs(f) > this.A01 && A0A(f)) {
                return true;
            }
        }
        this.A00 = rawX;
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        this.A0E.measure(View.MeasureSpec.makeMeasureSpec(this.A03, 1073741824), View.MeasureSpec.makeMeasureSpec(this.A02, 1073741824));
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00db  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:59:0x0102 A[LOOP:0: B:57:0x00fc->B:59:0x0102, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x010e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0114  */
    /* JADX WARN: Code duplicated, block: B:63:0x011a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0120  */
    /* JADX WARN: Code duplicated, block: B:68:0x0128  */
    /* JADX WARN: Code duplicated, block: B:69:0x0130  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws 0Up {
        float f;
        float fA00;
        int iIntValue;
        Integer numA01;
        Integer num;
        float f2;
        int i;
        2qz r0;
        Iterator it;
        NSK nsk;
        Integer numA02;
        boolean zA0B;
        int iA05 = 05s.A05(359162967);
        csz.A0q(motionEvent, 0);
        float rawX = motionEvent.getRawX();
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 1) {
            f = this.A06;
            fA00 = ANR.A00(A00(), this.A06);
            iIntValue = this.A0N.intValue();
            if (iIntValue != 0) {
                if (A00() > this.A06 + 100) {
                    numA01 = A01(this.A0N);
                    if (numA01 != null) {
                        if (A0B(numA01, fA00)) {
                            num = 0Rv.A00;
                            if (numA01 == num) {
                                if (A09()) {
                                    i = this.A06 - this.A07;
                                } else {
                                    if (getLayoutDirection() == 1) {
                                        i = this.A06 + this.A09;
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    A08(0Rv.A01, num, f2, true);
                                    r0 = this.A0F;
                                    if (r0 != null) {
                                        it = r0.A00.A00.iterator();
                                        while (it.hasNext()) {
                                            ((4OC) it.next()).A05.invoke();
                                        }
                                    }
                                    A03();
                                }
                                f2 = i;
                                A08(0Rv.A01, num, f2, true);
                                r0 = this.A0F;
                                if (r0 != null) {
                                    it = r0.A00.A00.iterator();
                                    while (it.hasNext()) {
                                        ((4OC) it.next()).A05.invoke();
                                    }
                                }
                                A03();
                            } else {
                                A0D();
                            }
                        } else {
                            num = 0Rv.A00;
                            if (numA01 == num) {
                                if (A09()) {
                                    i = this.A06 - this.A07;
                                } else {
                                    if (getLayoutDirection() == 1) {
                                        i = this.A06 + this.A09;
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    A08(0Rv.A01, num, f2, true);
                                    r0 = this.A0F;
                                    if (r0 != null) {
                                        it = r0.A00.A00.iterator();
                                        while (it.hasNext()) {
                                            ((4OC) it.next()).A05.invoke();
                                        }
                                    }
                                    A03();
                                }
                                f2 = i;
                                A08(0Rv.A01, num, f2, true);
                                r0 = this.A0F;
                                if (r0 != null) {
                                    it = r0.A00.A00.iterator();
                                    while (it.hasNext()) {
                                        ((4OC) it.next()).A05.invoke();
                                    }
                                }
                                A03();
                            } else {
                                A0D();
                            }
                        }
                    }
                }
                this.A0N = 0Rv.A0C;
                this.A0S = false;
                requestDisallowInterceptTouchEvent(false);
                z = false;
            } else if (iIntValue != 1) {
                if (A00() < this.A06 - 100) {
                    numA01 = A01(this.A0N);
                    if (numA01 != null) {
                        if (A0B(numA01, fA00) || (nsk = this.A0I) == null || !nsk.EgX(numA01)) {
                            num = 0Rv.A00;
                            if (numA01 == num) {
                                if (A09()) {
                                    i = this.A06 - this.A07;
                                } else {
                                    if (getLayoutDirection() == 1) {
                                        i = this.A06 + this.A09;
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    A08(0Rv.A01, num, f2, true);
                                    r0 = this.A0F;
                                    if (r0 != null) {
                                        it = r0.A00.A00.iterator();
                                        while (it.hasNext()) {
                                            ((4OC) it.next()).A05.invoke();
                                        }
                                    }
                                    A03();
                                }
                                f2 = i;
                                A08(0Rv.A01, num, f2, true);
                                r0 = this.A0F;
                                if (r0 != null) {
                                    it = r0.A00.A00.iterator();
                                    while (it.hasNext()) {
                                        ((4OC) it.next()).A05.invoke();
                                    }
                                }
                                A03();
                            } else {
                                A0D();
                            }
                        } else {
                            A08(0Rv.A0j, 0Rv.A0Y, this.A06, false);
                        }
                    }
                }
                this.A0N = 0Rv.A0C;
                this.A0S = false;
                requestDisallowInterceptTouchEvent(false);
                z = false;
            } else if (iIntValue != 2) {
                throw 18k.A1A();
            }
            if (this.A0V) {
                A08(0Rv.A0j, 0Rv.A0Y, f, true);
            } else {
                A08(null, null, f, true);
            }
            this.A0N = 0Rv.A0C;
            this.A0S = false;
            requestDisallowInterceptTouchEvent(false);
            z = false;
        } else if (action != 2) {
            if (action == 3) {
                f = this.A06;
                fA00 = ANR.A00(A00(), this.A06);
                iIntValue = this.A0N.intValue();
                if (iIntValue != 0) {
                    if (A00() > this.A06 + 100) {
                        numA01 = A01(this.A0N);
                        if (numA01 != null) {
                            if (A0B(numA01, fA00)) {
                                num = 0Rv.A00;
                                if (numA01 == num) {
                                    if (A09()) {
                                        i = this.A06 - this.A07;
                                    } else {
                                        if (getLayoutDirection() == 1) {
                                            i = this.A06 + this.A09;
                                        } else {
                                            f2 = 0.0f;
                                        }
                                        A08(0Rv.A01, num, f2, true);
                                        r0 = this.A0F;
                                        if (r0 != null) {
                                            it = r0.A00.A00.iterator();
                                            while (it.hasNext()) {
                                                ((4OC) it.next()).A05.invoke();
                                            }
                                        }
                                        A03();
                                    }
                                    f2 = i;
                                    A08(0Rv.A01, num, f2, true);
                                    r0 = this.A0F;
                                    if (r0 != null) {
                                        it = r0.A00.A00.iterator();
                                        while (it.hasNext()) {
                                            ((4OC) it.next()).A05.invoke();
                                        }
                                    }
                                    A03();
                                } else {
                                    A0D();
                                }
                            } else {
                                num = 0Rv.A00;
                                if (numA01 == num) {
                                    if (A09()) {
                                        i = this.A06 - this.A07;
                                    } else {
                                        if (getLayoutDirection() == 1) {
                                            i = this.A06 + this.A09;
                                        } else {
                                            f2 = 0.0f;
                                        }
                                        A08(0Rv.A01, num, f2, true);
                                        r0 = this.A0F;
                                        if (r0 != null) {
                                            it = r0.A00.A00.iterator();
                                            while (it.hasNext()) {
                                                ((4OC) it.next()).A05.invoke();
                                            }
                                        }
                                        A03();
                                    }
                                    f2 = i;
                                    A08(0Rv.A01, num, f2, true);
                                    r0 = this.A0F;
                                    if (r0 != null) {
                                        it = r0.A00.A00.iterator();
                                        while (it.hasNext()) {
                                            ((4OC) it.next()).A05.invoke();
                                        }
                                    }
                                    A03();
                                } else {
                                    A0D();
                                }
                            }
                        }
                    }
                    this.A0N = 0Rv.A0C;
                    this.A0S = false;
                    requestDisallowInterceptTouchEvent(false);
                } else if (iIntValue != 1) {
                    if (A00() < this.A06 - 100) {
                        numA01 = A01(this.A0N);
                        if (numA01 != null) {
                            if (A0B(numA01, fA00)) {
                                num = 0Rv.A00;
                                if (numA01 == num) {
                                    if (A09()) {
                                        i = this.A06 - this.A07;
                                    } else {
                                        if (getLayoutDirection() == 1) {
                                            i = this.A06 + this.A09;
                                        } else {
                                            f2 = 0.0f;
                                        }
                                        A08(0Rv.A01, num, f2, true);
                                        r0 = this.A0F;
                                        if (r0 != null) {
                                            it = r0.A00.A00.iterator();
                                            while (it.hasNext()) {
                                                ((4OC) it.next()).A05.invoke();
                                            }
                                        }
                                        A03();
                                    }
                                    f2 = i;
                                    A08(0Rv.A01, num, f2, true);
                                    r0 = this.A0F;
                                    if (r0 != null) {
                                        it = r0.A00.A00.iterator();
                                        while (it.hasNext()) {
                                            ((4OC) it.next()).A05.invoke();
                                        }
                                    }
                                    A03();
                                } else {
                                    A0D();
                                }
                            } else {
                                num = 0Rv.A00;
                                if (numA01 == num) {
                                    if (A09()) {
                                        i = this.A06 - this.A07;
                                    } else {
                                        if (getLayoutDirection() == 1) {
                                            i = this.A06 + this.A09;
                                        } else {
                                            f2 = 0.0f;
                                        }
                                        A08(0Rv.A01, num, f2, true);
                                        r0 = this.A0F;
                                        if (r0 != null) {
                                            it = r0.A00.A00.iterator();
                                            while (it.hasNext()) {
                                                ((4OC) it.next()).A05.invoke();
                                            }
                                        }
                                        A03();
                                    }
                                    f2 = i;
                                    A08(0Rv.A01, num, f2, true);
                                    r0 = this.A0F;
                                    if (r0 != null) {
                                        it = r0.A00.A00.iterator();
                                        while (it.hasNext()) {
                                            ((4OC) it.next()).A05.invoke();
                                        }
                                    }
                                    A03();
                                } else {
                                    A0D();
                                }
                            }
                        }
                    }
                    this.A0N = 0Rv.A0C;
                    this.A0S = false;
                    requestDisallowInterceptTouchEvent(false);
                } else if (iIntValue != 2) {
                    throw 18k.A1A();
                }
                if (this.A0V) {
                    A08(0Rv.A0j, 0Rv.A0Y, f, true);
                } else {
                    A08(null, null, f, true);
                }
                this.A0N = 0Rv.A0C;
                this.A0S = false;
                requestDisallowInterceptTouchEvent(false);
            }
            z = false;
        } else {
            requestDisallowInterceptTouchEvent(true);
            float f3 = rawX - this.A00;
            if (A0A(f3)) {
                A02();
                this.A0N = f3 > 0.0f ? 0Rv.A00 : 0Rv.A01;
                A08(null, null, A00() + f3, false);
                if (this.A0I != null && (numA02 = A01(this.A0N)) != null && (zA0B = A0B(numA02, ANR.A00(A00(), this.A06))) != this.A0S) {
                    this.A0S = zA0B;
                    if (zA0B) {
                        064.A0A(this, 1);
                    }
                }
            }
        }
        this.A00 = rawX;
        05s.A0B(-1455410779, iA05);
        return z;
    }
}
