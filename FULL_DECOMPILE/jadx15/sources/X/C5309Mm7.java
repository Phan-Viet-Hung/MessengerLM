package X;

import java.util.Iterator;

/* JADX INFO: renamed from: X.Mm7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5309Mm7 {
    public final java.util.Map A00 = 18k.A13();
    public final 5wd A01;

    public C5309Mm7(5wd r2) {
        this.A01 = r2;
    }

    public static String A00(Class cls, C5309Mm7 c5309Mm7) {
        c5309Mm7.A05("get", new 1X1(cls));
        return "get";
    }

    public static Iterator A01(Class cls, String str, java.util.Map map, C5309Mm7 c5309Mm7) {
        c5309Mm7.A05(str, new 1X1(cls));
        return map.entrySet().iterator();
    }

    public static Iterator A02(Class cls, String str, C5309Mm7 c5309Mm7) {
        c5309Mm7.A05(str, new 1X1(cls));
        return c5309Mm7.A00.entrySet().iterator();
    }

    public static void A03(Class cls, java.util.Map map, C5309Mm7 c5309Mm7) {
        1X1 r1 = new 1X1(cls);
        c5309Mm7.A05("remove", r1);
        map.remove(r1);
    }

    public final void A04(Object obj) {
        1X1 r5 = 18k.A1D(obj.getClass());
        A05("put", r5);
        java.util.Map map = this.A00;
        for (5wd r1 : map.keySet()) {
            if (!csz.areEqual(r1, r5)) {
                if (Fv4.A1b(1XW.A00(r1), r5)) {
                    throw 001.A0O(0SF.A0y(r5.D3d(), " is a subclass of ", r1.D3d(), " which is already in the map"));
                }
                if (Fv4.A1b(1XW.A00(r5), r1)) {
                    throw 001.A0O(0SF.A0y(r1.D3d(), " is a subclass of ", r5.D3d(), " which is being inserted"));
                }
            }
        }
        map.put(r5, obj);
    }

    public final void A05(String str, 5wd r6) {
        5wd r1 = this.A01;
        if (r6.equals(r1)) {
            throw 001.A0O(0SF.A15("Cannot ", str, " with the base type ", r1.D3d(), " directly. Use a concrete subclass instead."));
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5309Mm7) {
                C5309Mm7 c5309Mm7 = (C5309Mm7) obj;
                if (!this.A01.equals(c5309Mm7.A01) || !this.A00.equals(c5309Mm7.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, this.A01.hashCode() * 31);
    }
}
