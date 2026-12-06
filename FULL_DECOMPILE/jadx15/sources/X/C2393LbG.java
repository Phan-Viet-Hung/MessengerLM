package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;

/* JADX INFO: renamed from: X.LbG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2393LbG extends DataClassSuper {
    public Reaction A00;
    public Reactor A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2393LbG) {
                C2393LbG c2393LbG = (C2393LbG) obj;
                if (!csz.areEqual(this.A00, c2393LbG.A00) || !csz.areEqual(this.A01, c2393LbG.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A07(this.A00));
    }
}
