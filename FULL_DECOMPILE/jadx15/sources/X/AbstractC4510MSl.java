package X;

import android.content.Context;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MSl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4510MSl {
    public static final LithoView A00(AbstractC1735LCe abstractC1735LCe, Function0 function0) {
        C6025MzZ c6025MzZ;
        InterfaceC7004NbZ interfaceC7004NbZ;
        NR8 nr8A0E = abstractC1735LCe.A0E();
        if (!(nr8A0E instanceof C6025MzZ) || (c6025MzZ = (C6025MzZ) nr8A0E) == null) {
            throw 001.A0Q("No FoaCdsContainer found!");
        }
        02y[] r5 = 02y.A01(new 2CW(NS1.class), new C2526LeA(1f1.A04, c6025MzZ.A00.A05));
        NR8 nr8A0E2 = abstractC1735LCe.A0E();
        if (!(nr8A0E2 instanceof InterfaceC7004NbZ) || (interfaceC7004NbZ = (InterfaceC7004NbZ) nr8A0E2) == null) {
            throw 001.A0Q("No FoaContainer found!");
        }
        1PS r4 = Fv5.A0E(abstractC1735LCe.requireContext());
        InterfaceC6707NSb interfaceC6707NSbA0F = abstractC1735LCe.A0F();
        ComponentTree componentTreeA00 = AbstractC4987Mew.A00(abstractC1735LCe, AbstractC1601L6u.A0Z((1Jx) new C6554NMc(interfaceC7004NbZ, abstractC1735LCe, function0, r5).invoke(), 4HW.A1b(InterfaceC6707NSb.class, interfaceC6707NSbA0F, 02y.A00(NR8.class, interfaceC7004NbZ))), r4);
        abstractC1735LCe.A0F();
        1uA r1 = LithoView.A0F;
        Context context = abstractC1735LCe.getContext();
        if (context != null) {
            return r1.A06(context, componentTreeA00);
        }
        throw 18l.A0W();
    }
}
