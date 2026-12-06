package X;

import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kd4 implements Comparator {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public Kd4(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    /* JADX WARN: Code duplicated, block: B:34:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x0092  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a0  */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Object obj3;
        Object obj4;
        String str;
        String str2;
        if (this.$t == 0) {
            Function1 function1 = (Function1) this.A00;
            Object objInvoke = function1.invoke(obj);
            Object objInvoke2 = function1.invoke(obj2);
            2ix r7 = objInvoke != null ? (2ix) ((AbstractMap) this.A02).get(objInvoke) : null;
            2ix r5 = objInvoke2 != null ? (2ix) ((AbstractMap) this.A02).get(objInvoke2) : null;
            if (r7 != null) {
                z = r7.A09;
            }
            if (r5 != null) {
                z2 = r5.A09;
            }
            if (objInvoke != null) {
                z3 = ((Set) this.A01).contains(objInvoke);
            }
            if (objInvoke2 != null) {
                z4 = ((Set) this.A01).contains(objInvoke2);
            }
            if (z) {
                if (!z2) {
                    return -1;
                }
            } else if (z2) {
                return 1;
            }
            if (!z3) {
                return z4 ? 1 : 0;
            }
            if (z4) {
                return csz.A01(r5 != null ? r5.A03 : Long.MIN_VALUE, r7 != null ? r7.A03 : Long.MIN_VALUE);
            }
            return -1;
        }
        Comparator comparator = (Comparator) this.A00;
        java.util.Map map = (java.util.Map) this.A02;
        Eap eap = (Eap) map.get(obj);
        String str3 = "";
        if (eap == null || (str2 = eap.A03) == null) {
            ((java.util.Map) this.A01).get(obj);
            obj3 = "";
        } else {
            boolean zA19 = QJX.A19(str2);
            obj3 = str2;
            if (zA19) {
                obj3 = obj;
                if (obj == null) {
                    ((java.util.Map) this.A01).get(obj);
                    obj3 = "";
                }
            }
        }
        Eap eap2 = (Eap) map.get(obj2);
        if (eap2 == null || (str = eap2.A03) == null) {
            ((java.util.Map) this.A01).get(obj2);
            obj4 = str3;
        } else {
            boolean zA110 = QJX.A19(str);
            Object obj5 = str;
            if (zA110) {
                obj5 = obj2;
                if (obj2 == null) {
                    ((java.util.Map) this.A01).get(obj2);
                    obj4 = str3;
                }
            }
            obj4 = obj5;
        }
        return comparator.compare(obj3, obj4);
    }
}
