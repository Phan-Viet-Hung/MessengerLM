package X;

import android.net.Uri;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MkM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5240MkM {
    public List A00;

    public C5240MkM(List list) {
        csz.A0n(list);
        this.A00 = list;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C5240MkM A00(Uri uri, Integer num, Integer num2, String str, String str2) {
        return new C5240MkM(Collections.singletonList(new C4805Mbw(uri, num, num2, str, str2)));
    }

    public static boolean A01(Iterator it) {
        return !((C5240MkM) it.next()).A00.isEmpty();
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C5240MkM) && this.A00.equals(((C5240MkM) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("UnifiedResponseMediaProvidingModel(mediaProvidingModels=", this.A00);
    }
}
