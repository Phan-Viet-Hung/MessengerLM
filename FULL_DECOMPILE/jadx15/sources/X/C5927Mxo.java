package X;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mxo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5927Mxo implements 52v {
    public final /* synthetic */ 5WF A00;
    public final /* synthetic */ 5XL A01;
    public final /* synthetic */ 5XL A02;
    public final /* synthetic */ Object A03;

    public C5927Mxo(5WF r1, 5XL r2, 5XL r3, Object obj) {
        this.A00 = r1;
        this.A03 = obj;
        this.A01 = r2;
        this.A02 = r3;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053 A[PHI: r4
      0x0053: PHI (r4v2 X.5XL) = (r4v0 X.5XL), (r4v3 X.5XL) binds: [B:17:0x0051, B:15:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    public /* bridge */ 2bA ARi(1RF r9, Object obj, Object obj2) {
        5XL r3;
        5XL r5;
        5XL r4;
        Function1 function1;
        Function1 function2;
        csz.A0o(r9);
        View view = (View) obj;
        boolean zA1S = 18m.A1S(r9, view);
        float fA02 = 18k.A02(this.A00.getValue());
        float fAbs = Math.abs(fA02);
        if (fAbs < 0.001f) {
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        } else {
            if (fA02 < 0.0f) {
                r3 = this.A01;
                r5 = this.A02;
            } else {
                r3 = this.A02;
                r5 = this.A01;
            }
            Object parent = view.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            if (r3 != null) {
                r4 = r3;
                if (r3.A01 == null) {
                    r4 = r5;
                    if (r3 != null) {
                        if (r3.A02 != null) {
                            r5 = r3;
                        }
                    }
                } else if (r3.A02 != null) {
                    r5 = r3;
                }
            } else {
                r4 = r5;
                if (r3 != null) {
                    if (r3.A02 != null) {
                        r5 = r3;
                    }
                }
            }
            int width = (r4 == null || r4.A03 != zA1S || view2 == null) ? view.getWidth() : view2.getWidth();
            int height = (r5 == null || r5.A03 != zA1S || view2 == null) ? view.getHeight() : view2.getHeight();
            int iA00 = 0;
            int iA01 = (r4 == null || (function2 = r4.A01) == null) ? 0 : 001.A00(AbstractC1601L6u.A10(function2, width));
            if (r5 != null && (function1 = r5.A02) != null) {
                iA00 = 001.A00(AbstractC1601L6u.A10(function1, height));
            }
            view.setTranslationX(iA01 * fAbs);
            view.setTranslationY(iA00 * fAbs);
        }
        return AbstractC1600L6t.A0a(L7M.A00(view, this.A02, this.A01, this.A03, 9));
    }

    public /* bridge */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
