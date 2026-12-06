package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.gadget.data.model.PetAction;

/* JADX INFO: renamed from: X.LeK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2536LeK extends DataClassSuper implements NQX {
    public PetAction A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2536LeK) && this.A00 == ((C2536LeK) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Care(action=", this.A00);
    }
}
