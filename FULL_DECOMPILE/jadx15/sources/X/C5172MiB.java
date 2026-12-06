package X;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: X.MiB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5172MiB {
    public final ImmutableMap A00;
    public final Integer A01;
    public final Set A02;
    public final boolean A03;

    public C5172MiB(ImmutableMap immutableMap, Integer num, Set set, boolean z) {
        this.A00 = immutableMap;
        this.A01 = num;
        this.A03 = z;
        this.A02 = set;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final int A00() throws 0S4 {
        Collection<Boolean> collectionValues = this.A00.values();
        csz.A0a(collectionValues);
        int i = 0;
        if (!collectionValues.isEmpty()) {
            for (Boolean bool : collectionValues) {
                csz.A0p(bool);
                if (bool.booleanValue() && (i = i + 1) < 0) {
                    3Bc.A0K();
                    throw 0S4.createAndThrow();
                }
            }
        }
        return i;
    }

    public final C5172MiB A01(Object obj, boolean z) {
        csz.A0n(obj);
        ImmutableMap immutableMap = this.A00;
        Object obj2 = immutableMap.get(obj);
        ImmutableMap.Builder builderBuilderWithExpectedSize = ImmutableMap.builderWithExpectedSize(immutableMap.size() + (obj2 == null ? 1 : -1));
        if (obj2 == null) {
            builderBuilderWithExpectedSize.putAll(immutableMap);
            int iIntValue = this.A01.intValue();
            boolean z2 = true;
            if (iIntValue != 1) {
                z2 = false;
                if (iIntValue != 2) {
                    z2 = z;
                }
            }
            builderBuilderWithExpectedSize.put(obj, Fv3.A0t(z2));
        } else {
            DPY dpyA0V = 18l.A0V(immutableMap.entrySet());
            while (dpyA0V.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(dpyA0V);
                if (!csz.areEqual(entryA1A.getKey(), obj)) {
                    builderBuilderWithExpectedSize.put(entryA1A);
                }
            }
        }
        ImmutableMap immutableMapBuild = builderBuilderWithExpectedSize.build();
        csz.A0a(immutableMapBuild);
        return new C5172MiB(immutableMapBuild, this.A01, this.A02, this.A03);
    }

    public final ArrayList A02() {
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = this.A00.entrySet().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(it);
            Object key = entryA1A.getKey();
            csz.A0a(key);
            Object value = entryA1A.getValue();
            csz.A0a(value);
            if (001.A1V(value)) {
                arrayListA0z.add(key);
            }
        }
        return arrayListA0z;
    }

    public final boolean A03() {
        if (this.A01 != 0Rv.A00) {
            return true;
        }
        Set set = this.A02;
        if (set != null) {
            return !set.equals(QJb.A1Z(A02()));
        }
        return (this.A03 && this.A00.isEmpty()) ? false : true;
    }

    public C5172MiB() {
        this(RegularImmutableMap.A03, 0Rv.A00, null, true);
    }
}
