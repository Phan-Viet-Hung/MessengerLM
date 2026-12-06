package X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.M9e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4033M9e extends MUP {
    public final List A00;
    public final List A01;

    public C4033M9e(List list) {
        this.A00 = list;
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list) {
            if (obj instanceof N7D) {
                arrayListA0z.add(obj);
            }
        }
        this.A01 = arrayListA0z;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4033M9e) && csz.areEqual(this.A00, ((C4033M9e) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Active(rows=", this.A00);
    }
}
