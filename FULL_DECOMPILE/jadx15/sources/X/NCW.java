package X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NCW implements 5Vb, 5pK {
    public final /* synthetic */ fum A00;

    public NCW(fum fumVar) {
        csz.A0n(fumVar);
        this.A00 = fumVar;
    }

    public final /* synthetic */ B5E Eje(MotionEvent motionEvent, RecyclerView recyclerView) {
        return (B5E) this.A00.invoke(recyclerView, motionEvent);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof 5pK) && (obj instanceof 5Vb)) {
            return 5Vb.A00(obj, this.A00);
        }
        return false;
    }

    public final 0V4 getFunctionDelegate() {
        return this.A00;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }
}
