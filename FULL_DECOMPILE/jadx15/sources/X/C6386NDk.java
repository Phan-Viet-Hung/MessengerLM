package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: X.NDk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6386NDk implements NTJ {
    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:60:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0026 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[LOOP:3: B:53:0x00e6->B:71:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        CGd cGd;
        CFY cfyA0I;
        Iterator it;
        InterfaceC6732NTa c6191N5v;
        Object objA00;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQD) || (cGd = ((NQD) abstractC4550MUbA00).A00) == null || (cfyA0I = cGd.A0I()) == null) {
            return null;
        }
        ImmutableList<L76> immutableListA0A = cfyA0I.A0A("primitives", LK3.class);
        ArrayList arrayListA0z = 001.A0z();
        for (L76 l76 : immutableListA0A) {
            if (4HW.A01(l76) != 1506934596 || (objA00 = MT1.A00(new LK9(l76.A00))) == null) {
                if (4HW.A01(l76) == -1875699676) {
                    objA00 = C5062MgI.A00.A00(new LMF(l76.A00));
                    if (objA00 == null) {
                        if (4HW.A01(l76) == -900614346) {
                            objA00 = C5060MgG.A00.A00(new LKL(l76.A00));
                        }
                    }
                } else if (4HW.A01(l76) == -900614346) {
                    objA00 = C5060MgG.A00.A00(new LKL(l76.A00));
                }
            }
            arrayListA0z.add(objA00);
        }
        if (arrayListA0z.isEmpty()) {
            ImmutableList immutableListA0A2 = cfyA0I.A0A("primitives", LK3.class);
            ArrayList arrayListA0z2 = 001.A0z();
            Iterator it2 = immutableListA0A2.iterator();
            while (it2.hasNext()) {
                AbstractC4550MUb.A00(arrayListA0z2, it2, c5146Mhl);
            }
            if (!arrayListA0z2.isEmpty()) {
                if (!(arrayListA0z2 instanceof Collection) || !arrayListA0z2.isEmpty()) {
                    Iterator it3 = arrayListA0z2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (!(C5307Mm5.A00(it3) instanceof N6G)) {
                                if (!arrayListA0z2.isEmpty()) {
                                    return null;
                                }
                                if (arrayListA0z2 instanceof Collection) {
                                    it = arrayListA0z2.iterator();
                                    while (it.hasNext()) {
                                        if (!(C5307Mm5.A00(it) instanceof N6J)) {
                                            return null;
                                        }
                                    }
                                } else {
                                    it = arrayListA0z2.iterator();
                                    while (it.hasNext()) {
                                        if (!(C5307Mm5.A00(it) instanceof N6J)) {
                                            return null;
                                        }
                                    }
                                }
                                c6191N5v = new C6191N5v(arrayListA0z2);
                            }
                        }
                    }
                }
                c6191N5v = new C6190N5u(arrayListA0z2);
            } else {
                if (!arrayListA0z2.isEmpty()) {
                    return null;
                }
                if ((arrayListA0z2 instanceof Collection) || !arrayListA0z2.isEmpty()) {
                    it = arrayListA0z2.iterator();
                    while (it.hasNext()) {
                        if (!(C5307Mm5.A00(it) instanceof N6J)) {
                            return null;
                        }
                    }
                }
                c6191N5v = new C6191N5v(arrayListA0z2);
            }
        } else {
            c6191N5v = new C6185N5p(arrayListA0z);
        }
        return C5307Mm5.A02(c6191N5v);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return ((interfaceC6732NTa instanceof C6185N5p) || (interfaceC6732NTa instanceof C6190N5u)) ? 400 : null;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        InterfaceC6732NTa interfaceC6732NTaA01 = C5307Mm5.A01(c4797Mbo);
        if ((interfaceC6732NTaA01 instanceof C6185N5p) || (interfaceC6732NTaA01 instanceof C6190N5u)) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
