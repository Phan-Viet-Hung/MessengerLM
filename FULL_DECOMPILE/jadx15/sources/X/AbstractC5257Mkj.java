package X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mkj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5257Mkj {
    public static final Bundle A00(NR7 nr7, NR8 nr8, InterfaceC6707NSb interfaceC6707NSb) {
        csz.A0n(nr7);
        csz.A0o(interfaceC6707NSb);
        Bundle bundleA06 = 001.A06();
        T0J.A00(bundleA06, nr7, "fragment_props");
        T0J.A00(bundleA06, new C6055N0d(nr8), "bottomsheet_container");
        T0J.A00(bundleA06, interfaceC6707NSb, "session");
        return bundleA06;
    }

    public static final LithoView A01(Context context, LifecycleOwner lifecycleOwner, 1Jx r6, MEJ mej) {
        int iOrdinal = mej.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw 18k.A1A();
            }
            1bu.A00();
        }
        return LithoView.A0F.A06(context, AbstractC4987Mew.A00(lifecycleOwner, r6, Fv5.A0E(context)));
    }

    public static final 2r2 A02(Context context, NR8 nr8, InterfaceC6707NSb interfaceC6707NSb, Function0 function0) {
        02y[] r1 = 7Bs.A1b(InterfaceC6707NSb.class, interfaceC6707NSb, 02y.A00(7HR.class, 1Y8.A0A("IMPLEMENTATION")), 02y.A00(NR8.class, nr8));
        csz.A0n(context);
        3Hi.A01(context);
        return AbstractC1601L6u.A0Z((1Jx) function0.invoke(), r1);
    }

    public static final C3248Lq0 A03(Context context, MEJ mej, NR8 nr8, InterfaceC6707NSb interfaceC6707NSb, Function0 function0) {
        csz.A0o(mej);
        return new C3248Lq0(mej, L7M.A00(function0, interfaceC6707NSb, context, nr8, 54));
    }
}
