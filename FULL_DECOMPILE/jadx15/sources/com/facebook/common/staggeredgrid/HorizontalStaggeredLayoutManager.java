package com.facebook.common.staggeredgrid;

import X.001;
import X.0S4;
import X.1ki;
import X.1kx;
import X.3Bc;
import X.3DA;
import X.5p2;
import X.6C7;
import X.6CD;
import X.7Br;
import X.AbstractC1600L6t;
import X.AbstractC1763LDz;
import X.C1624L7r;
import X.C1731LCa;
import X.C2462LcW;
import X.C4609MWi;
import X.NB0;
import X.QJb;
import X.csz;
import android.content.Context;
import android.util.LruCache;
import android.util.SparseArray;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class HorizontalStaggeredLayoutManager extends 6C7 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public RecyclerView A08;
    public C4609MWi A09;
    public final int A0A;
    public final C2462LcW A0C;
    public final boolean A0E;
    public final boolean A0F;
    public final Context A0G;
    public final SparseArray A0B = new SparseArray();
    public final LruCache A0H = new LruCache(100);
    public final ConcurrentMap A0D = 7Br.A1A();

    public HorizontalStaggeredLayoutManager(Context context, C2462LcW c2462LcW, int i, boolean z, boolean z2) {
        this.A0G = context;
        this.A0A = i;
        this.A0C = c2462LcW;
        this.A0F = z;
        this.A0E = z2;
        this.A06 = i;
        this.A02 = i;
    }

    private final C1624L7r A00(int i) {
        Object obj;
        if (this.A05 == 0) {
            return null;
        }
        SparseArray sparseArray = this.A0B;
        if (i < sparseArray.size()) {
            obj = sparseArray.get(i);
        } else {
            LruCache lruCache = this.A0H;
            Integer numValueOf = Integer.valueOf(i);
            if (lruCache.get(numValueOf) == null) {
                C1624L7r c1624L7r = (C1624L7r) sparseArray.get(i % this.A05);
                C1624L7r c1624L7rA00 = A00(i - this.A06);
                if (c1624L7rA00 == null) {
                    return null;
                }
                int i2 = c1624L7rA00.A02 + this.A0C.A00;
                C1624L7r c1624L7r2 = new C1624L7r(i2, c1624L7r.A03, (c1624L7r.A02 - c1624L7r.A01) + i2, c1624L7r.A00);
                lruCache.put(numValueOf, c1624L7r2);
                return c1624L7r2;
            }
            obj = lruCache.get(numValueOf);
        }
        return (C1624L7r) obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final void A05(1ki r15, 1kx r16) throws 0S4 {
        int i;
        int i2;
        C1624L7r c1624L7rA00;
        int measuredWidth;
        int measuredHeight;
        AbstractC1763LDz abstractC1763LDz;
        AbstractC1763LDz abstractC1763LDz2;
        if (A0f() == 0 || (i = this.A06) == 0) {
            return;
        }
        A16(r15);
        RecyclerView recyclerView = this.A08;
        3DA r1 = recyclerView != null ? recyclerView.A0G : null;
        int iA00 = (!(r1 instanceof AbstractC1763LDz) || (abstractC1763LDz2 = (AbstractC1763LDz) r1) == null) ? r16 != null ? r16.A00() : A0f() : abstractC1763LDz2.A0I();
        RecyclerView recyclerView2 = this.A08;
        3DA r2 = recyclerView2 != null ? recyclerView2.A0G : null;
        if ((r2 instanceof AbstractC1763LDz) && r2 != null && A0f() == Integer.MAX_VALUE) {
            iA00 *= i;
        }
        if (this.A05 != iA00) {
            this.A05 = iA00;
            Integer[] numArr = new Integer[i];
            for (int i3 = 0; i3 < i; i3++) {
                numArr[i3] = 0;
            }
            C2462LcW c2462LcW = this.A0C;
            int i4 = 0;
            for (Object obj : QJb.A1S(c2462LcW.A02, i)) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                numArr[i4] = Integer.valueOf(001.A00(obj));
                i4 = i5;
            }
            for (int i6 = 0; i6 < iA00; i6++) {
                RecyclerView recyclerView3 = this.A08;
                3DA r3 = recyclerView3 != null ? recyclerView3.A0G : null;
                int iA01 = (!(r3 instanceof AbstractC1763LDz) || (abstractC1763LDz = (AbstractC1763LDz) r3) == null) ? r16 != null ? r16.A00() : A0f() : abstractC1763LDz.A0I();
                if (i6 < iA01) {
                    try {
                        View viewA00 = 1ki.A00(r15, i6);
                        if (viewA00 != null) {
                            viewA00.measure(0, 0);
                            measuredWidth = viewA00.getMeasuredWidth();
                            measuredHeight = viewA00.getMeasuredHeight();
                            if (this.A0E) {
                                r15.A09(viewA00);
                            }
                        }
                    } catch (IndexOutOfBoundsException unused) {
                    }
                } else {
                    C1624L7r c1624L7r = (C1624L7r) this.A0B.get(i6 % iA01);
                    measuredWidth = c1624L7r.A02 - c1624L7r.A01;
                    measuredHeight = c1624L7r.A00 - c1624L7r.A03;
                }
                int i7 = i6 % i;
                int i8 = c2462LcW.A01;
                int iIntValue = numArr[i7].intValue() + c2462LcW.A00;
                int i9 = measuredWidth + iIntValue;
                int i10 = (i7 * measuredHeight) + i8 + (i8 * i7);
                numArr[i7] = Integer.valueOf(i9);
                this.A0B.put(i6, new C1624L7r(iIntValue, i10, i9, i10 + measuredHeight));
                int iMax = Math.max(this.A01, i9);
                this.A01 = iMax;
                if (iA00 - i6 <= i) {
                    iMax = Math.min(this.A03, iIntValue);
                }
                this.A03 = iMax;
                this.A07 = measuredHeight;
            }
            if (this.A0F && (c1624L7rA00 = A00(iA00 / 2)) != null) {
                int i11 = c1624L7rA00.A01;
                if (i11 < this.A00) {
                    this.A04 = 0;
                }
                this.A00 = i11;
            }
        }
        int i12 = this.A03 - ((6C7) this).A03;
        int i13 = this.A00;
        int i14 = (i13 < i12 || i12 <= 0) ? 0 : i13 / i12;
        int i15 = this.A04;
        SparseArray sparseArray = this.A0B;
        int size = (i14 * sparseArray.size()) + sparseArray.size();
        while (true) {
            if (i15 >= size) {
                i15 = 0;
                break;
            }
            C1624L7r c1624L7rA01 = A00(i15);
            if (c1624L7rA01 != null && c1624L7rA01.A02 >= this.A00) {
                break;
            } else {
                i15++;
            }
        }
        this.A04 = i15;
        int i16 = size - 1;
        int i17 = i16;
        if (i15 <= i16) {
            do {
                C1624L7r c1624L7rA02 = A00(i17);
                if (c1624L7rA02 != null && c1624L7rA02.A01 <= this.A00 + ((6C7) this).A03) {
                    i16 = i17;
                    break;
                } else {
                    i2 = i17;
                    i17--;
                }
            } while (i2 != i15);
        }
        int iA0f = i + i16;
        if (iA0f >= A0f()) {
            iA0f = A0f();
        }
        Integer numValueOf = Integer.valueOf(i15);
        int iIntValue2 = Integer.valueOf(iA0f).intValue();
        for (int iIntValue3 = numValueOf.intValue(); iIntValue3 < iIntValue2; iIntValue3++) {
            View viewA01 = 1ki.A00(r15, iIntValue3);
            csz.A0a(viewA01);
            A0w(viewA01);
            C1624L7r c1624L7rA03 = A00(iIntValue3);
            if (c1624L7rA03 != null) {
                int i18 = c1624L7rA03.A01;
                int i19 = i18 - this.A00;
                int i20 = c1624L7rA03.A02 - i18;
                int i21 = i19 + i20;
                int i22 = c1624L7rA03.A03;
                int i23 = c1624L7rA03.A00 - i22;
                int i24 = i23 + i22;
                boolean z = false;
                float f = 0.0f;
                if (iIntValue3 % i < this.A02) {
                    z = true;
                    f = 1.0f;
                }
                if (viewA01.getAlpha() != f) {
                    ConcurrentMap concurrentMap = this.A0D;
                    if (!csz.A16((Float) concurrentMap.get(viewA01), f)) {
                        concurrentMap.put(viewA01, Float.valueOf(f));
                        AbstractC1600L6t.A1O(viewA01);
                        viewA01.animate().alpha(f).setDuration(80L).withEndAction(new NB0(viewA01, this, z)).start();
                    }
                }
                A12(viewA01, i20, i23);
                6C7.A06(viewA01, i19, i22, i21, i24);
            }
        }
        List list = r15.A06;
        csz.A0a(list);
        Iterator it = QJb.A1O(list).iterator();
        while (it.hasNext()) {
            r15.A09(((5p2) it.next()).A0I);
        }
    }

    public void A0q() {
        this.A0H.evictAll();
    }

    public void A1A(1ki r8, 1kx r9, int i, int i2) {
        int size;
        int iMin;
        int i3;
        int size2 = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            size = View.MeasureSpec.getSize(i2);
        } else {
            SparseArray sparseArray = this.A0B;
            int i4 = this.A06 - 1;
            size = sparseArray.indexOfKey(i4) >= 0 ? ((C1624L7r) sparseArray.get(i4)).A00 + this.A0C.A01 : 0;
        }
        int i5 = this.A0C.A01;
        if (size <= 0 || (i3 = this.A07) <= 0) {
            iMin = this.A06;
        } else {
            iMin = Math.min(size / i3, this.A0A);
            if (size < (i3 * iMin) + (i5 * iMin)) {
                iMin--;
            }
        }
        C4609MWi c4609MWi = this.A09;
        if (c4609MWi != null) {
            C1731LCa c1731LCa = c4609MWi.A00;
            float f = NestedScrollView.A0T;
            if (iMin != c1731LCa.A02 && c1731LCa.A09) {
                c1731LCa.A02 = iMin;
                C1731LCa.A03(c1731LCa);
            }
        }
        RecyclerView.A0Y(((6C7) this).A07, size2, size);
    }

    public void A1H(RecyclerView recyclerView) {
        this.A08 = recyclerView;
    }

    public void A1V(1ki r2, RecyclerView recyclerView) {
        A0q();
        this.A08 = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public int A1a(1ki r4, 1kx r5, int i) throws 0S4 {
        int i2;
        csz.A0o(r4);
        RecyclerView recyclerView = this.A08;
        3DA r1 = recyclerView != null ? recyclerView.A0G : null;
        if ((r1 instanceof AbstractC1763LDz) && r1 != null && A0f() == Integer.MAX_VALUE) {
            i2 = Integer.MAX_VALUE;
        } else {
            i2 = (this.A01 + this.A0C.A00) - ((6C7) this).A03;
            if (i2 <= 0) {
                return 0;
            }
        }
        int i3 = this.A00;
        int i4 = i3 + i;
        if (i4 < i3) {
            this.A04 = 0;
        }
        this.A00 = i4;
        if (i4 < 0) {
            i2 = 0;
        } else {
            if (i4 <= i2) {
                i2 = i4;
            }
            if (i2 < i4) {
                this.A04 = 0;
            }
        }
        this.A00 = i2;
        A05(r4, r5);
        return i;
    }

    public 6CD A1l() {
        return new 6CD(-2, -2);
    }

    public void A1m(int i) {
        float f = RecyclerView.A1E;
        if (i < this.A00) {
            this.A04 = 0;
        }
        this.A00 = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A1s(1ki r1, 1kx r2) throws 0S4 {
        csz.A0n(r1);
        csz.A0o(r2);
        A05(r1, r2);
    }

    public boolean A1w() {
        return true;
    }

    public boolean A1x() {
        return false;
    }
}
