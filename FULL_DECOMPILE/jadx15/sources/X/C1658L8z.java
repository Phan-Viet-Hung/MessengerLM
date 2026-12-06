package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.meta.foa.cds.CdsBottomSheetTopSpan;

/* JADX INFO: renamed from: X.L8z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1658L8z implements Vfc {
    public final /* synthetic */ float A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ CdsBottomSheetTopSpan A02;

    public C1658L8z(Context context, CdsBottomSheetTopSpan cdsBottomSheetTopSpan, float f) {
        this.A02 = cdsBottomSheetTopSpan;
        this.A00 = f;
        this.A01 = context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final int Ceh(View view, int i) throws 0Up {
        float f;
        CdsBottomSheetTopSpan cdsBottomSheetTopSpan = this.A02;
        if (cdsBottomSheetTopSpan == null) {
            f = this.A00;
        } else if (cdsBottomSheetTopSpan instanceof CdsBottomSheetTopSpan.Dp) {
            i -= (int) TypedValue.applyDimension(1, ((CdsBottomSheetTopSpan.Dp) cdsBottomSheetTopSpan).A00, 7Bs.A0D(this.A01));
            f = this.A00;
        } else {
            if (!(cdsBottomSheetTopSpan instanceof CdsBottomSheetTopSpan.ScreenPercent)) {
                throw 18k.A1A();
            }
            f = this.A00 - (((CdsBottomSheetTopSpan.ScreenPercent) cdsBottomSheetTopSpan).A00 / 100.0f);
        }
        return (int) (f * i);
    }
}
