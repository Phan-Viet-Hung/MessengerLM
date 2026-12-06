package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.litho.ComponentTree;

/* JADX INFO: renamed from: X.L8i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1641L8i {
    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x007d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0097  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:30:0x0109  */
    public static final void A00(Drawable drawable, 1Jx r16, 1Jx r17, 1Jx r18, 1Jx r19, 1PS r20, 54R r21, 54R r22, 54R r23, 54R r24, 54R r25, 54R r26, 54R r27, 1Nv r28, int i, int i2, int i3, boolean z, boolean z2) {
        5T1 r5;
        5T1 r1;
        C1644L8l c1644L8lA00;
        54R r2;
        int i4;
        int i5;
        int i6 = i2;
        int i7 = i3;
        04O r3 = C1640L8h.A0I;
        1Nv r4 = (1Nv) r3.A5R();
        if (r4 == null) {
            r4 = new 1Nv();
        }
        if (r17 != null) {
            if (i6 == -1) {
                AbstractC1602L6v.A1J(r17, r20, r4);
            }
            r26.A00 = Integer.valueOf(i6);
            if (r18 != null) {
                if (i7 == -1) {
                    AbstractC1602L6v.A1J(r18, r20, r4);
                }
                r27.A00 = Integer.valueOf(i7);
                5T1 r6 = new 5T1(r20, (String) null);
                r6.A27(r16);
                r6.A0I();
                r6.A18(View.MeasureSpec.getSize(i));
                ComponentTree componentTreeA00 = ComponentTree.A04(C1640L8h.A04(drawable, r6, r20, z2), r20).A00();
                componentTreeA00.A0a(r4, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                r21.A00 = componentTreeA00;
                r5 = new 5T1(r20, (String) null);
                r5.A27(r17);
                if (r19 == null) {
                    r1 = new 5T1(r20, (String) null);
                    r1.A27(r16);
                } else {
                    2JV r10 = new 2JV(2Jv.A01(1Rt.A02), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r16), false);
                    r1 = new 5T1(r20, (String) null);
                    r1.A27(r10);
                    r1.A27(r19);
                }
                r1.A0I();
                r1.A18(View.MeasureSpec.getSize(i));
                r5.A26(r1);
                r5.A27(r18);
                if (z) {
                    c1644L8lA00 = new C1644L8l(0Uz.A00(0Rv.A00, new C1643L8k(7, drawable, r5, r20, z2)));
                    r2 = r23;
                } else {
                    c1644L8lA00 = ComponentTree.A04(C1640L8h.A04(drawable, r5, r20, z2), r20).A00();
                    r2 = r22;
                }
                r2.A00 = c1644L8lA00;
                i4 = r4.A01;
                r24.A00 = Integer.valueOf(i4);
                i5 = r4.A00;
                r25.A00 = Integer.valueOf(i5);
                if (r28 != null) {
                    r28.A01 = i4;
                    r28.A00 = i5;
                }
                r3.FSf(r4);
            }
            r4.A01 = 0;
            r4.A00 = 0;
            i7 = r4.A01;
            r27.A00 = Integer.valueOf(i7);
            5T1 r7 = new 5T1(r20, (String) null);
            r7.A27(r16);
            r7.A0I();
            r7.A18(View.MeasureSpec.getSize(i));
            ComponentTree componentTreeA01 = ComponentTree.A04(C1640L8h.A04(drawable, r7, r20, z2), r20).A00();
            componentTreeA01.A0a(r4, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            r21.A00 = componentTreeA01;
            r5 = new 5T1(r20, (String) null);
            r5.A27(r17);
            if (r19 == null) {
                r1 = new 5T1(r20, (String) null);
                r1.A27(r16);
            } else {
                2JV r11 = new 2JV(2Jv.A01(1Rt.A02), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r16), false);
                r1 = new 5T1(r20, (String) null);
                r1.A27(r11);
                r1.A27(r19);
            }
            r1.A0I();
            r1.A18(View.MeasureSpec.getSize(i));
            r5.A26(r1);
            r5.A27(r18);
            if (z) {
                c1644L8lA00 = new C1644L8l(0Uz.A00(0Rv.A00, new C1643L8k(7, drawable, r5, r20, z2)));
                r2 = r23;
            } else {
                c1644L8lA00 = ComponentTree.A04(C1640L8h.A04(drawable, r5, r20, z2), r20).A00();
                r2 = r22;
            }
            r2.A00 = c1644L8lA00;
            i4 = r4.A01;
            r24.A00 = Integer.valueOf(i4);
            i5 = r4.A00;
            r25.A00 = Integer.valueOf(i5);
            if (r28 != null) {
                r28.A01 = i4;
                r28.A00 = i5;
            }
            r3.FSf(r4);
        }
        r4.A01 = 0;
        r4.A00 = 0;
        i6 = r4.A01;
        r26.A00 = Integer.valueOf(i6);
        if (r18 != null) {
            if (i7 == -1) {
                AbstractC1602L6v.A1J(r18, r20, r4);
            }
            r27.A00 = Integer.valueOf(i7);
            5T1 r8 = new 5T1(r20, (String) null);
            r8.A27(r16);
            r8.A0I();
            r8.A18(View.MeasureSpec.getSize(i));
            ComponentTree componentTreeA02 = ComponentTree.A04(C1640L8h.A04(drawable, r8, r20, z2), r20).A00();
            componentTreeA02.A0a(r4, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            r21.A00 = componentTreeA02;
            r5 = new 5T1(r20, (String) null);
            r5.A27(r17);
            if (r19 == null) {
                r1 = new 5T1(r20, (String) null);
                r1.A27(r16);
            } else {
                2JV r12 = new 2JV(2Jv.A01(1Rt.A02), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r16), false);
                r1 = new 5T1(r20, (String) null);
                r1.A27(r12);
                r1.A27(r19);
            }
            r1.A0I();
            r1.A18(View.MeasureSpec.getSize(i));
            r5.A26(r1);
            r5.A27(r18);
            if (z) {
                c1644L8lA00 = new C1644L8l(0Uz.A00(0Rv.A00, new C1643L8k(7, drawable, r5, r20, z2)));
                r2 = r23;
            } else {
                c1644L8lA00 = ComponentTree.A04(C1640L8h.A04(drawable, r5, r20, z2), r20).A00();
                r2 = r22;
            }
            r2.A00 = c1644L8lA00;
            i4 = r4.A01;
            r24.A00 = Integer.valueOf(i4);
            i5 = r4.A00;
            r25.A00 = Integer.valueOf(i5);
            if (r28 != null) {
                r28.A01 = i4;
                r28.A00 = i5;
            }
            r3.FSf(r4);
        }
        r4.A01 = 0;
        r4.A00 = 0;
        i7 = r4.A01;
        r27.A00 = Integer.valueOf(i7);
        5T1 r9 = new 5T1(r20, (String) null);
        r9.A27(r16);
        r9.A0I();
        r9.A18(View.MeasureSpec.getSize(i));
        ComponentTree componentTreeA03 = ComponentTree.A04(C1640L8h.A04(drawable, r9, r20, z2), r20).A00();
        componentTreeA03.A0a(r4, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        r21.A00 = componentTreeA03;
        r5 = new 5T1(r20, (String) null);
        r5.A27(r17);
        if (r19 == null) {
            r1 = new 5T1(r20, (String) null);
            r1.A27(r16);
        } else {
            2JV r13 = new 2JV(2Jv.A01(1Rt.A02), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r16), false);
            r1 = new 5T1(r20, (String) null);
            r1.A27(r13);
            r1.A27(r19);
        }
        r1.A0I();
        r1.A18(View.MeasureSpec.getSize(i));
        r5.A26(r1);
        r5.A27(r18);
        if (z) {
            c1644L8lA00 = new C1644L8l(0Uz.A00(0Rv.A00, new C1643L8k(7, drawable, r5, r20, z2)));
            r2 = r23;
        } else {
            c1644L8lA00 = ComponentTree.A04(C1640L8h.A04(drawable, r5, r20, z2), r20).A00();
            r2 = r22;
        }
        r2.A00 = c1644L8lA00;
        i4 = r4.A01;
        r24.A00 = Integer.valueOf(i4);
        i5 = r4.A00;
        r25.A00 = Integer.valueOf(i5);
        if (r28 != null) {
            r28.A01 = i4;
            r28.A00 = i5;
        }
        r3.FSf(r4);
    }
}
