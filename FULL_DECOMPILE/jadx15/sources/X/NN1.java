package X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NN1 extends Vuw implements Function1 {
    public final int $t;
    public final float A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NN1(Object obj, float f, int i) {
        super(1);
        this.$t = i;
        this.A01 = obj;
        this.A00 = f;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.$t != 0) {
            eif eifVar = (eif) obj;
            csz.A0n(eifVar);
            float fA01 = Dhi.A01(eifVar.A00.A00);
            float f = this.A00;
            float f2 = (fA01 - f) / 2.0f;
            dMh dmh = new dMh(eifVar.A03(), f2);
            C2967LlT c2967LlT = (C2967LlT) this.A01;
            eif.A00(eifVar, new dMc(c2967LlT.A02), dmh, f, 0);
            eif.A00(eifVar, new dMc(c2967LlT.A01), eAj.A00(f2, -90.0f, (c2967LlT.A00 * 360.0f) - 90.0f, eifVar.A03()), f, 1);
            return Unit.INSTANCE;
        }
        C2354Lad c2354Lad = (C2354Lad) obj;
        csz.A0n(c2354Lad);
        java.util.Map map = c2354Lad.A04;
        Object obj2 = this.A01;
        C2477Lcl c2477Lcl = (C2477Lcl) map.get(obj2);
        if (c2477Lcl == null || ANR.A00(this.A00, c2477Lcl.A00) >= 1.0f) {
            return c2354Lad;
        }
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            if (!csz.areEqual(entryA1A.getKey(), obj2)) {
                002.A0j(linkedHashMapA13, entryA1A);
            }
        }
        int size = c2354Lad.A02.size() - linkedHashMapA13.size();
        int i = c2354Lad.A00;
        ImmutableList immutableList = c2354Lad.A02;
        java.util.Map map2 = c2354Lad.A03;
        csz.A0o(immutableList);
        csz.A0g(map2);
        C2354Lad c2354Lad2 = new C2354Lad();
        c2354Lad2.A00 = i;
        c2354Lad2.A02 = immutableList;
        c2354Lad2.A04 = linkedHashMapA13;
        c2354Lad2.A03 = map2;
        c2354Lad2.A01 = size;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2354Lad2;
    }
}
