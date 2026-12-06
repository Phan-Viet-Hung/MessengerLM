package X;

import android.content.Context;
import com.facebook.user.model.User;
import com.google.common.base.Predicate;

/* JADX INFO: renamed from: X.KXm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0262KXm implements Predicate {
    public Context A00;
    public 19I A01;
    public String A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ boolean apply(Object obj) throws 0S4 {
        Ndq ndq = (Ndq) obj;
        if (ndq == null) {
            return false;
        }
        Ndx ndxA02 = ndq.A02();
        if (!(ndxA02 instanceof Ndx)) {
            return true;
        }
        User user = ndxA02.A00;
        try {
            user = (User) ((2Sn) 19I.A0F(this.A01)).A00(this.A00, 4HX.A0F(), user.A0p).A00().get();
        } catch (Exception e) {
            0sS.A0I("ExcludeLowIntentRestrictedPredicate", "Failed to fetch cached user", e);
        }
        csz.A0p(user);
        if (!4IW.A00(user)) {
            return true;
        }
        String strA12 = 4HW.A12(HqC.A18(user));
        int length = strA12.length();
        if (length == 0) {
            return false;
        }
        String str = this.A02;
        if (str == null) {
            csz.A0x("searchInput");
            throw 0S4.createAndThrow();
        }
        if (!strA12.regionMatches(true, 0, str, 0, str.length())) {
            return false;
        }
        String str2 = this.A02;
        if (str2 != null) {
            return (str2.length() * 100) / length >= 70;
        }
        csz.A0x("searchInput");
        throw 0S4.createAndThrow();
    }
}
