package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.user.model.User;
import java.util.List;

/* JADX INFO: renamed from: X.LcE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2447LcE extends DataClassSuper {
    public User A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2447LcE) {
                C2447LcE c2447LcE = (C2447LcE) obj;
                if (!csz.areEqual(this.A00, c2447LcE.A00) || !csz.areEqual(this.A01, c2447LcE.A01) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        User user = this.A00;
        List list = this.A01;
        StringBuilder sbA0t = 001.A0t(user, "StatusCarouselUiModel(user=");
        sbA0t.append(", items=");
        sbA0t.append(list);
        return 4HX.A0l(Yor.A00(220), (String) null, sbA0t);
    }
}
