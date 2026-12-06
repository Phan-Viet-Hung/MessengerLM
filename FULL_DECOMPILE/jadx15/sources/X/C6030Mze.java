package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mze, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6030Mze implements NR0 {
    public Iterable A00;
    public Function1 A01;
    public fum A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6030Mze) {
                C6030Mze c6030Mze = (C6030Mze) obj;
                if (!csz.areEqual(this.A00, c6030Mze.A00) || !csz.areEqual(this.A01, c6030Mze.A01) || !csz.areEqual(this.A02, c6030Mze.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A01, 18k.A07(this.A00)));
    }

    public String toString() {
        Iterable iterable = this.A00;
        Function1 function1 = this.A01;
        fum fumVar = this.A02;
        StringBuilder sbA0t = 001.A0t(iterable, "Children(items=");
        sbA0t.append(", id=");
        sbA0t.append(function1);
        return 18n.A0U(fumVar, ", componentFunction=", sbA0t);
    }
}
