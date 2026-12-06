package X;

import android.content.Context;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MSs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4515MSs {
    public static final LithoView A00(AbstractC1735LCe abstractC1735LCe, Function0 function0, 02y[] r10) {
        Object objInvoke;
        02y[] r2;
        Object obj;
        Context contextRequireContext = abstractC1735LCe.requireContext();
        NR8 nr8A0E = abstractC1735LCe.A0E();
        if (nr8A0E == null) {
            throw 001.A0Q("No Container found!");
        }
        boolean zDwR = nr8A0E instanceof InterfaceC6706NSa ? ((InterfaceC6706NSa) nr8A0E).DwR() : 1bu.A00();
        1PS r3 = new 1PS(contextRequireContext, (1uG) null, (1Pk) null);
        if (nr8A0E instanceof C6022MzW) {
            r2 = new 02y[1];
            obj = C6022MzW.class;
        } else if (nr8A0E instanceof C6023MzX) {
            r2 = new 02y[1];
            obj = C6023MzX.class;
        } else {
            if (!(nr8A0E instanceof C6025MzZ)) {
                if (nr8A0E instanceof C6024MzY) {
                    r2 = new 02y[1];
                    obj = C6024MzY.class;
                } else {
                    objInvoke = function0.invoke();
                }
                InterfaceC6707NSb interfaceC6707NSbA0F = abstractC1735LCe.A0F();
                return 1uA.A03(r3, AbstractC4987Mew.A00(abstractC1735LCe, AbstractC4514MSr.A00(contextRequireContext, AbstractC1601L6u.A0Z((1Jx) C1664L9f.A03(objInvoke, r10, 137).invoke(), 4HW.A1b(InterfaceC6707NSb.class, interfaceC6707NSbA0F, 02y.A00(NR8.class, nr8A0E))), zDwR), r3));
            }
            r2 = new 02y[1];
            obj = C6025MzZ.class;
        }
        r2[0] = 02y.A00(obj, nr8A0E);
        objInvoke = Fv3.A0Y((1Jx) function0.invoke(), r2, (02y[]) null);
        InterfaceC6707NSb interfaceC6707NSbA0F2 = abstractC1735LCe.A0F();
        return 1uA.A03(r3, AbstractC4987Mew.A00(abstractC1735LCe, AbstractC4514MSr.A00(contextRequireContext, AbstractC1601L6u.A0Z((1Jx) C1664L9f.A03(objInvoke, r10, 137).invoke(), 4HW.A1b(InterfaceC6707NSb.class, interfaceC6707NSbA0F2, 02y.A00(NR8.class, nr8A0E))), zDwR), r3));
    }
}
