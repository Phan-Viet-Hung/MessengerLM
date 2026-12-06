package X;

import android.content.Context;
import android.content.Intent;
import app.hushmessenger.extension.TonePalette;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.facebook.payments.p2m.nux.P2mBuyerValuePropBottomSheetActivity;
import com.google.common.collect.ImmutableMap;

/* JADX INFO: renamed from: X.Mvt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5809Mvt implements NSL {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C5809Mvt(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // X.NSL
    public void ETK() {
        switch (this.$t) {
            case 0:
                Context context = (Context) this.A00;
                7Bt.A0g(((WcP) this.A01).A02).A0A(context, new Intent(context, (Class<?>) P2mBuyerValuePropBottomSheetActivity.class));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ((XLX) this.A00).A00(((C2678Lgo) this.A01).A00, WtJ.A04, WtI.A02, new McomThreadIds(null, "", "", 0, "", null, ""), (ImmutableMap) null, "bae_open_help_center");
                break;
            default:
                ((XLX) this.A00).A00(((C2678Lgo) this.A01).A00, WtJ.A04, WtI.A02, new McomThreadIds(null, "", "", 0, "", null, ""), (ImmutableMap) null, "bae_call_kbank");
                break;
        }
    }
}
