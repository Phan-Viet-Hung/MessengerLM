package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LsO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3396LsO extends 1NX {
    public final FbUserSession A00;
    public final 1Rt A01;
    public final 62i A02;
    public final InterfaceC6725NSt A03;
    public final MigColorScheme A04;
    public final ImmutableList A05;
    public final ImmutableList A06;

    public C3396LsO(FbUserSession fbUserSession, 1Rt r2, 62i r3, InterfaceC6725NSt interfaceC6725NSt, MigColorScheme migColorScheme, ImmutableList immutableList, ImmutableList immutableList2) {
        4HX.A1P(fbUserSession, r3, interfaceC6725NSt);
        this.A00 = fbUserSession;
        this.A06 = immutableList;
        this.A02 = r3;
        this.A04 = migColorScheme;
        this.A03 = interfaceC6725NSt;
        this.A05 = immutableList2;
        this.A01 = r2;
    }

    public 1Jx render(2Gk r22) {
        csz.A0q(r22, 0);
        1Rt r2 = this.A01;
        20X r1 = 1Rt.A02;
        1Rt r11 = r2.A00(Fv5.A0R(r1, 107.0f));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r0 = C3540Luj.A07;
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A06;
        MigColorScheme migColorScheme = this.A04;
        InterfaceC6725NSt interfaceC6725NSt = this.A03;
        62i r3 = this.A02;
        ImmutableList immutableList2 = this.A05;
        1Rt r4 = 2QL.A0Q(r1, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        Fv7.A1X(fbUserSession, immutableList, migColorScheme, interfaceC6725NSt);
        csz.A0h(r3);
        C3540Luj c3540Luj = new C3540Luj();
        c3540Luj.A00 = fbUserSession;
        c3540Luj.A06 = immutableList;
        c3540Luj.A04 = migColorScheme;
        c3540Luj.A03 = interfaceC6725NSt;
        c3540Luj.A02 = r3;
        c3540Luj.A05 = immutableList2;
        c3540Luj.A01 = r4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3540Luj);
        return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
