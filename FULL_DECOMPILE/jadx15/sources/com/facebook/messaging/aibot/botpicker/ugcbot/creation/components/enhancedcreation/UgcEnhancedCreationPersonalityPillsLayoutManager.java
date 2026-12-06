package com.facebook.messaging.aibot.botpicker.ugcbot.creation.components.enhancedcreation;

import X.1ki;
import X.1kx;
import X.5p2;
import X.6C7;
import X.6CD;
import X.7Bs;
import X.C1624L7r;
import X.C2462LcW;
import X.QJb;
import X.csz;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class UgcEnhancedCreationPersonalityPillsLayoutManager extends 6C7 {
    public Context A00;
    public SparseArray A01;
    public C2462LcW A02;

    public void A1A(1ki r4, 1kx r5, int i, int i2) {
        RecyclerView.A0Y(((6C7) this).A07, View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    public 6CD A1l() {
        return new 6CD(-2, -2);
    }

    public void A1s(1ki r14, 1kx r15) {
        C1624L7r c1624L7r;
        csz.A0q(r14, 0);
        if (A0f() != 0) {
            A16(r14);
            float f = 7Bs.A0D(this.A00).widthPixels * 0.9f;
            C2462LcW c2462LcW = this.A02;
            int i = c2462LcW.A01;
            int iA0f = A0f();
            int i2 = 0;
            for (int i3 = 0; i3 < iA0f; i3++) {
                try {
                    View viewA00 = 1ki.A00(r14, i3);
                    if (viewA00 != null) {
                        viewA00.measure(0, 0);
                        int measuredWidth = viewA00.getMeasuredWidth();
                        int measuredHeight = viewA00.getMeasuredHeight();
                        int i4 = c2462LcW.A00;
                        int i5 = i2 + i4;
                        int i6 = i5 + measuredWidth;
                        if (i5 >= f || i6 > f) {
                            i += i + measuredHeight;
                            i5 = i4;
                        }
                        int i7 = measuredWidth + i5;
                        this.A01.put(i3, new C1624L7r(i5, i, i7, measuredHeight + i));
                        i2 = i7;
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            int iA0f2 = A0f();
            for (int i8 = 0; i8 < iA0f2; i8++) {
                View viewA01 = 1ki.A00(r14, i8);
                csz.A0a(viewA01);
                A0w(viewA01);
                if (A0f() != 0) {
                    SparseArray sparseArray = this.A01;
                    if (i8 < sparseArray.size() && (c1624L7r = (C1624L7r) sparseArray.get(i8)) != null) {
                        A12(viewA01, 0, 0);
                        6C7.A06(viewA01, c1624L7r.A01, c1624L7r.A03, c1624L7r.A02, c1624L7r.A00);
                    }
                }
            }
            List list = r14.A06;
            csz.A0a(list);
            Iterator it = QJb.A1O(list).iterator();
            while (it.hasNext()) {
                r14.A09(((5p2) it.next()).A0I);
            }
        }
    }

    public boolean A1w() {
        return false;
    }

    public boolean A1x() {
        return false;
    }
}
