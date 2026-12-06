package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LyO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3765LyO extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MQR A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A02;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A03;
    public static final C5320MmP A05 = new C5320MmP();
    public static final CallerContext A04 = CallerContext.A0A("NavigationBarComponent");

    public C3765LyO() {
        super("NavigationBarComponent");
    }

    public static 0K2 A04(InterfaceC6707NSb interfaceC6707NSb) {
        return 1Nf.A00(((9Ml) 1DJ.A06(interfaceC6707NSb, 131345)).A00).A5Z("navbar_api_event");
    }

    public static String A05(0K2 r2, String str, int i) {
        r2.A9w("surface_identifier", str);
        r2.A9w("event_type", "click");
        return i != 0 ? "standard_nav_bar" : "tab_nav_bar";
    }

    public 1Jx A0w(1PS r16) {
        MDH mdh;
        FbUserSession fbUserSession = this.A00;
        MQR mqr = this.A01;
        boolean z = this.A03;
        String str = this.A02;
        Fv6.A1X(r16, fbUserSession, mqr);
        csz.A0j(str);
        190.A03(246089);
        82C r5 = new 82C(fbUserSession, r16.A0B);
        if (18k.A1Y(1B2.A06(), 72339704681140085L)) {
            mdh = MDH.CUSTOM;
        } else {
            mdh = 18k.A1Y(1B2.A06(), 72339704681074548L) ? MDH.CONSTRAINTS : MDH.LEGACY;
        }
        return mdh == MDH.CUSTOM ? C5320MmP.A02(fbUserSession, r16, r5, mdh, mqr, null, null, str, null, null, z, false) : AbstractC1600L6t.A0T(new NPG(fbUserSession, r16, r5, mdh, mqr, str, z));
    }

    public 1QY A0z(1PS r2) {
        csz.A0o(this.A01);
        return null;
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0133, code lost:
    
        if (r0 != null) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object A11(X.5nA r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C3765LyO.A11(X.5nA, java.lang.Object):java.lang.Object");
    }

    public final Object[] getProps() {
        return new Object[]{null, null, this.A00, Boolean.valueOf(this.A03), this.A01, 001.A0L(), null, this.A02, null};
    }
}
