package X;

import android.app.Activity;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KY6 implements 655 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final boolean A02;

    public KY6(Object obj, int i, int i2, boolean z) {
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
        this.A02 = z;
    }

    public void Edf(Throwable th) {
        switch (this.$t) {
            case 0:
                csz.A0n(th);
                J0p j0p = (J0p) this.A01;
                int i = this.A00;
                if (J0p.A06(j0p, i)) {
                    0sS.A0I("OpenMsysSharedMedia", "Failed to read Open shared media from MSYS", th);
                    J0p.A04(j0p, "Failed to read Open shared media from MSYS", i);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                break;
            default:
                csz.A0n(th);
                0sS.A0I("ThreadDetailsOpenFirstPage", "Failed to read the range row", th);
                if (this.A02) {
                    HtQ.A02((HtQ) this.A01, this.A00, true);
                }
                break;
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        switch (this.$t) {
            case 0:
                J0p j0p = (J0p) this.A01;
                int i = this.A00;
                if (J0p.A06(j0p, i)) {
                    if (obj == null) {
                        J0p.A04(j0p, "MSYS returned no Open shared-media snapshot", i);
                        return;
                    }
                    try {
                        ImmutableList immutableList = (ImmutableList) j0p.A0A.invoke(obj);
                        if (this.A02 && immutableList.isEmpty()) {
                            J0p.A00(j0p, i);
                            return;
                        } else {
                            J0p.A02(j0p, immutableList, (String) null, i);
                            return;
                        }
                    } catch (RuntimeException e) {
                        0sS.A0I("OpenMsysSharedMedia", "Failed to translate Open shared media from MSYS", e);
                        J0p.A04(j0p, "Failed to translate Open shared media from MSYS", i);
                        return;
                    }
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(obj);
                if (obj == BKP.A04) {
                    int i2 = this.A00;
                    SnN snN = (SnN) this.A01;
                    if (i2 == snN.A03 && snN.A0d().isPresent()) {
                        snN.A05 = 001.A0M();
                        if (snN.A0d().isPresent()) {
                            ULP ulp = (ULP) 19I.A0F(snN.A0N);
                            Object obj2 = snN.A0d().get();
                            csz.A0t(obj2, 18j.A00(2));
                            ulp.A00((Activity) 02u.A00(((VuJ) snN.A0d().get()).getContext(), Activity.class), (View) obj2, 0Rv.A01, this.A02);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                boolean zA1V = 001.A1V(obj);
                boolean z = this.A02;
                if (!zA1V) {
                    if (z) {
                        HtQ.A02((HtQ) this.A01, this.A00, true);
                        return;
                    }
                    return;
                }
                if (z) {
                    HtQ.A02((HtQ) this.A01, this.A00, false);
                }
                HtQ htQ = (HtQ) this.A01;
                int i3 = this.A00;
                boolean z2 = false;
                if (HtQ.A04(htQ, htQ.A0G)) {
                    synchronized (htQ) {
                        if (HtQ.A03(htQ, i3) && !htQ.A0D) {
                            htQ.A0D = true;
                            z2 = true;
                        }
                        break;
                    }
                    if (z2) {
                        try {
                            1JE.A0G(new KY2(htQ, i3, 3), (ListenableFuture) htQ.A09.invoke(), htQ.A05);
                            return;
                        } catch (RuntimeException e2) {
                            0sS.A0I("ThreadDetailsOpenFirstPage", "Unable to start the first-page read", e2);
                            HtQ.A00(JEW.A05, htQ, (List) null, i3, true, false);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
