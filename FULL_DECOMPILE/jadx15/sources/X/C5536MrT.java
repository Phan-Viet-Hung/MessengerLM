package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import com.meta.foa.cds.CdsBottomSheetTopSpan;

/* JADX INFO: renamed from: X.MrT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5536MrT implements Vfc {
    public final /* synthetic */ float A00;
    public final /* synthetic */ CdsBottomSheetTopSpan A01;

    public C5536MrT(CdsBottomSheetTopSpan cdsBottomSheetTopSpan, float f) {
        this.A01 = cdsBottomSheetTopSpan;
        this.A00 = f;
    }

    public final int Ceh(View view, int i) {
        float f;
        CdsBottomSheetTopSpan cdsBottomSheetTopSpan = this.A01;
        if (cdsBottomSheetTopSpan instanceof CdsBottomSheetTopSpan.Dp) {
            if (view != null) {
                CdsBottomSheetTopSpan.Dp dp = (CdsBottomSheetTopSpan.Dp) cdsBottomSheetTopSpan;
                Context contextA08 = 18l.A08(view);
                csz.A0n(dp);
                i -= (int) TypedValue.applyDimension(1, dp.A00, 7Bs.A0D(contextA08));
            }
            f = this.A00;
        } else {
            boolean z = cdsBottomSheetTopSpan instanceof CdsBottomSheetTopSpan.ScreenPercent;
            f = this.A00;
            if (z) {
                f -= ((CdsBottomSheetTopSpan.ScreenPercent) cdsBottomSheetTopSpan).A00 / 100.0f;
            }
        }
        ViewParent parent = view != null ? view.getParent() : null;
        View view2 = parent instanceof View ? (View) parent : null;
        int paddingBottom = view2 != null ? view2.getPaddingBottom() : 0;
        return Math.min((view != null ? view.getMeasuredHeight() : 0) + paddingBottom, ((int) (f * (i - paddingBottom))) + paddingBottom);
    }
}
