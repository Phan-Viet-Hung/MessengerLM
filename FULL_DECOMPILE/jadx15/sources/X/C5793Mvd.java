package X;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: X.Mvd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5793Mvd implements Q9h {
    public final /* synthetic */ Xfe A00;
    public final /* synthetic */ Q9h A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ AtomicBoolean A03;

    public C5793Mvd(Xfe xfe, Q9h q9h, String str, AtomicBoolean atomicBoolean) {
        this.A03 = atomicBoolean;
        this.A00 = xfe;
        this.A02 = str;
        this.A01 = q9h;
    }

    public final void onClick(View view) {
        csz.A0q(view, 0);
        if (this.A03.compareAndSet(true, false)) {
            Xfe xfe = this.A00;
            AbstractC1603L6w.A1N(xfe, AoL.A00(xfe.A01), this.A02);
        }
        this.A01.onClick(view);
    }
}
