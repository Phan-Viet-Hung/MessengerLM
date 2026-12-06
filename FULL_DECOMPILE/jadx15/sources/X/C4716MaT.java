package X;

import java.util.AbstractCollection;
import java.util.Iterator;

/* JADX INFO: renamed from: X.MaT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4716MaT {
    public CharSequence A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    public static void A00(AbstractCollection abstractCollection, Iterator it) {
        String str = ((C4716MaT) it.next()).A03;
        if (str != null) {
            abstractCollection.add(str);
        }
    }

    public boolean equals(Object obj) {
        C4716MaT c4716MaT;
        if (!(obj instanceof C4716MaT) || (c4716MaT = (C4716MaT) obj) == null) {
            return false;
        }
        return csz.areEqual(c4716MaT.A03, this.A03);
    }

    public int hashCode() {
        String str = this.A03;
        return str != null ? str.hashCode() : this.A00.hashCode();
    }
}
