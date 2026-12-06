package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LEZ extends RecyclerView {
    public long A00;
    public LG0 A01;
    public 5Jf A02;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(LEZ lez) {
        5Jf r1 = lez.A02;
        1Gc r0 = null;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(lez);
        if (lifecycleOwner != null) {
            r0 = 1G9.A05(L8I.A0R(lez, null, 56), LifecycleOwnerKt.getLifecycleScope(lifecycleOwner));
        }
        lez.A02 = r0;
    }

    public void A1A(3DA r1) {
        super.A1A(r1);
        this.A01 = (LG0) r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        int iA06 = 05s.A06(-1420968981);
        super.onAttachedToWindow();
        setOnTouchListener(new ViewOnTouchListenerC5452Mq7(this, 5));
        A00(this);
        05s.A0C(1766289855, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(2057881019);
        super.onDetachedFromWindow();
        5Jf r1 = this.A02;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        this.A02 = null;
        setOnTouchListener(null);
        05s.A0C(-541617202, iA06);
    }
}
