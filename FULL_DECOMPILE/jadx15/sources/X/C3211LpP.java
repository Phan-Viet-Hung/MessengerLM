package X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LpP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3211LpP extends 1NX {
    public final C4290MJn A00;

    public C3211LpP(1Rt r12, EnumC4078MAy enumC4078MAy, MBU mbu, EnumC4079MAz enumC4079MAz, CharSequence charSequence, Function0 function0, boolean z) {
        csz.A0n(charSequence);
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        linkedHashMapA13.put(N07.class, new C6527NLb(4, function0, r12, enumC4078MAy, enumC4079MAz, mbu, charSequence, z));
        java.util.Map mapA0I = 4NS.A0I(linkedHashMapA13);
        C4290MJn c4290MJn = new C4290MJn();
        c4290MJn.A00 = mapA0I;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c4290MJn;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r27) throws 0Up {
        Function0 function0;
        NR4 nr4;
        IyK gzb;
        1PS r5 = Fv3.A0N(r27);
        Object objA0L = r5.A0L(C4362MMo.class);
        if (objA0L == null) {
            throw 001.A0P();
        }
        C4362MMo c4362MMo = (C4362MMo) objA0L;
        java.util.Map map = this.A00.A00;
        Function0 function1 = (Function0) map.get(N06.class);
        if ((function1 == null || (nr4 = (NR4) function1.invoke()) == null) && ((function0 = (Function0) map.get(N07.class)) == null || (nr4 = (NR4) function0.invoke()) == null)) {
            throw 001.A0Q(002.A0J(NR4.class, " or ", 001.A0t(N06.class, "No model found for ")));
        }
        MigColorScheme migColorSchemeA0h = c4362MMo.A00;
        if (migColorSchemeA0h == null) {
            migColorSchemeA0h = Fv8.A0h();
        }
        N07 n07 = (N07) nr4;
        20X r0 = n07.A00;
        if (r0 == null) {
            r0 = 1Rt.A02;
        }
        2Ib r1 = 2IW.A00(r5);
        if (!(nr4 instanceof N07)) {
            throw 001.A0O("Unsupported ButtonModel type");
        }
        Function0 function2 = n07.A05;
        2LP r9 = function2 != null ? new 2LP((1PS) null, (Function0) null, C1612L7f.A03(function2, 57)) : null;
        int iOrdinal = n07.A02.ordinal();
        if (iOrdinal == 0) {
            int iOrdinal2 = n07.A01.ordinal();
            if (iOrdinal2 == 0) {
                FbUserSession fbUserSessionA0J = 18m.A0E().A0J((Bundle) null);
                CharSequence charSequence = n07.A04;
                gzb = new GZB(fbUserSessionA0J, (1i4) null, r9, (1Rt) null, 9A8.A03, 8fq.A02, migColorSchemeA0h, charSequence, charSequence, n07.A06);
            } else {
                if (iOrdinal2 != 1) {
                    throw 18k.A1A();
                }
                CharSequence charSequence2 = n07.A04;
                gzb = new GYs(r9, (1Rt) null, 9A8.A03, 8fq.A02, migColorSchemeA0h, charSequence2, charSequence2, n07.A06);
            }
        } else if (iOrdinal == 1) {
            int iOrdinal3 = n07.A01.ordinal();
            if (iOrdinal3 == 0) {
                CharSequence charSequence3 = n07.A04;
                gzb = new G1v((FbUserSession) null, (1i4) null, r9, (1Rt) null, 9A8.A03, 8fq.A02, EnumC1667L9i.DEFAULT, migColorSchemeA0h, charSequence3, charSequence3, Integer.MIN_VALUE, n07.A06);
            } else {
                if (iOrdinal3 != 1) {
                    throw 18k.A1A();
                }
                CharSequence charSequence4 = n07.A04;
                gzb = new GYt(r9, (1Rt) null, 9A8.A03, 8fq.A02, migColorSchemeA0h, charSequence4, charSequence4, n07.A06);
            }
        } else {
            if (iOrdinal != 2) {
                throw 18k.A1A();
            }
            int iOrdinal4 = n07.A01.ordinal();
            if (iOrdinal4 != 0 && iOrdinal4 != 1) {
                throw 18k.A1A();
            }
            CharSequence charSequence5 = n07.A04;
            gzb = new IyK(r9, (1Rt) null, 8fq.A02, migColorSchemeA0h, charSequence5, charSequence5, n07.A06);
        }
        return Fv7.A0c(gzb, r0, r1);
    }
}
