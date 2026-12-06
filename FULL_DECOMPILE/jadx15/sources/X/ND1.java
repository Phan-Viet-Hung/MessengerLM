package X;

import android.content.Context;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ND1 implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        Object value;
        4HX.A1O(context, interfaceC6721NSp, c5309Mm7);
        if (interfaceC6721NSp instanceof C6411NEj) {
            C6411NEj c6411NEj = (C6411NEj) interfaceC6721NSp;
            if (c4837McT != null && (c6403NEb = c4837McT.A05) != null && c6403NEb.A0E == 0Rv.A01) {
                Iterator itA0i = Fv9.A0i(InterfaceC7024Nbt.class, c5309Mm7);
                while (true) {
                    if (itA0i.hasNext()) {
                        java.util.Map.Entry entryA1A = 001.A1A(itA0i);
                        5wd r1 = Fv3.A15(entryA1A);
                        value = entryA1A.getValue();
                        if (Fv4.A1b(InterfaceC7024Nbt.class, r1)) {
                            if (!(value instanceof InterfaceC7024Nbt)) {
                                break;
                            }
                            break;
                        }
                    }
                    value = null;
                    break;
                }
                NEX nex = c6411NEj.A00;
                C6615NOm c6615NOmA04 = value != null ? C6615NOm.A04(context, value, 119) : null;
                csz.A0n(nex);
                C3509LuD c3509LuD = new C3509LuD();
                c3509LuD.A01 = nex;
                c3509LuD.A00 = c6403NEb;
                c3509LuD.A02 = c6615NOmA04;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3509LuD;
            }
        }
        return null;
    }
}
