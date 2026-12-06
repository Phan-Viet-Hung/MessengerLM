package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.montage.model.MontageCard;

/* JADX INFO: renamed from: X.Laj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2360Laj extends DataClassSuper {
    public MontageCard A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2360Laj) && csz.areEqual(this.A00, ((C2360Laj) obj).A00));
    }

    public int hashCode() {
        MontageCard montageCard = this.A00;
        if (montageCard == null) {
            return 0;
        }
        return montageCard.hashCode();
    }
}
