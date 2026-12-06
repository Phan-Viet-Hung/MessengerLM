package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LFf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1788LFf extends 38y implements 5o5 {
    public static final String __redex_internal_original_name = "HomebaseChatConfirmationFragment";
    public FbUserSession A00;
    public 5KX A01;
    public NQZ A02;
    public OmF A03;
    public InterfaceC6655NQa A04;
    public InterfaceC6655NQa A05;
    public 1zk A06;
    public String A07;
    public Function0 A08;
    public Function0 A09;
    public Function3 A0A;
    public boolean A0B;
    public boolean A0C;
    public LithoView A0D;
    public VuZ A0E;
    public VuZ A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public boolean A0J;
    public boolean A0K;
    public final 19I A0L = Fv4.A0J();
    public final 19I A0M = 19H.A00(81927);
    public final String A0N;

    public C1788LFf() {
        C5769MvF c5769MvF = C5769MvF.A00;
        this.A04 = c5769MvF;
        this.A05 = c5769MvF;
        this.A0N = 18l.A0f();
        this.A07 = "";
    }

    public static final void A01(C1788LFf c1788LFf) {
        LithoView lithoView;
        NQZ nqz = c1788LFf.A02;
        if (nqz == null || (lithoView = c1788LFf.A0D) == null) {
            return;
        }
        FbUserSession fbUserSession = c1788LFf.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        MigColorScheme migColorSchemeA0W = ANS.A0W(c1788LFf.A0L);
        VuZ vuZ = c1788LFf.A0F;
        if (vuZ == null) {
            csz.A0x("memberTile");
            throw 0S4.createAndThrow();
        }
        VuZ vuZ2 = c1788LFf.A0E;
        if (vuZ2 == null) {
            csz.A0x("defaultMemberTile");
            throw 0S4.createAndThrow();
        }
        String str = c1788LFf.A0I;
        if (str == null) {
            csz.A0x("title");
            throw 0S4.createAndThrow();
        }
        String str2 = c1788LFf.A0H;
        String str3 = c1788LFf.A0G;
        if (str3 == null) {
            csz.A0x("membersHeader");
            throw 0S4.createAndThrow();
        }
        String str4 = c1788LFf.A07;
        InterfaceC6655NQa interfaceC6655NQa = c1788LFf.A05;
        boolean z = c1788LFf.A0B;
        NIY niyA13 = AbstractC1600L6t.A13(c1788LFf, 3);
        NIU niuA14 = AbstractC1600L6t.A14(c1788LFf, 25);
        NIU niuA15 = AbstractC1600L6t.A14(c1788LFf, 26);
        NIU niuA16 = AbstractC1600L6t.A14(c1788LFf, 27);
        csz.A0o(migColorSchemeA0W);
        csz.A0l(str4);
        csz.A0m(interfaceC6655NQa);
        C3168Loi c3168Loi = new C3168Loi();
        c3168Loi.A00 = fbUserSession;
        c3168Loi.A03 = migColorSchemeA0W;
        c3168Loi.A05 = vuZ;
        c3168Loi.A04 = vuZ2;
        c3168Loi.A08 = str;
        c3168Loi.A07 = str2;
        c3168Loi.A06 = str3;
        c3168Loi.A01 = nqz;
        c3168Loi.A09 = str4;
        c3168Loi.A02 = interfaceC6655NQa;
        c3168Loi.A0E = z;
        c3168Loi.A0D = niyA13;
        c3168Loi.A0C = niuA14;
        c3168Loi.A0B = niuA15;
        c3168Loi.A0A = niuA16;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A12(c3168Loi);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A02(C1788LFf c1788LFf, String str, String str2) throws 0S4 {
        OmF omF = c1788LFf.A03;
        if (omF != null) {
            XeK xeK = XeK.A04;
            FbUserSession fbUserSession = c1788LFf.A00;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            GwI gwI = omF.A01;
            String str3 = c1788LFf.A0N;
            String str4 = omF.A02;
            xeK.A03(fbUserSession, gwI.A00(str, "homebase_creation", str2, "onboarding", str3, str4, 39C.A04(QJC.A00(41), Integer.valueOf(omF.A00), 02y.A00("new_vs_existing", omF.A03 ? "existing" : "new"))));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A1e(Bundle bundle) throws 0S4 {
        FbUserSession fbUserSessionA0K = ((19p) 19I.A0F(this.A0M)).A0K(this);
        this.A00 = fbUserSessionA0K;
        if (fbUserSessionA0K == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        this.A06 = (1zk) 1DJ.A06(fbUserSessionA0K, 65611);
    }

    public boolean EPP() {
        5KX r1 = this.A01;
        if (r1 == null) {
            return true;
        }
        r1.FUk(__redex_internal_original_name);
        return true;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(1334270880);
        LithoView lithoViewA0K = Fv8.A0K(this);
        18l.A11(lithoViewA0K, -1);
        this.A0D = lithoViewA0K;
        05s.A08(148756277, iA02);
        return lithoViewA0K;
    }

    public void onDestroyView() {
        Function0 function0;
        int iA02 = 05s.A02(-561736730);
        this.A0D = null;
        this.A01 = null;
        Function0 function1 = this.A09;
        if (function1 != null) {
            function1.invoke();
        }
        if (!this.A0C && (function0 = this.A08) != null) {
            function0.invoke();
        }
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        05s.A08(919160505, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void onViewCreated(View view, Bundle bundle) throws 0S4, 0Up {
        List list;
        String strA0t;
        String string;
        5yS r2;
        long j;
        String strA0t2;
        String str;
        InterfaceC6655NQa interfaceC6655NQa;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        5KX r1 = 2C2.A00(view);
        this.A01 = r1;
        OJw oJw = this.A02;
        if (oJw == null || this.A0A == null) {
            r1.FUk(__redex_internal_original_name);
            return;
        }
        boolean z = oJw instanceof OJw;
        if (z) {
            list = oJw.A02;
        } else {
            if (!(oJw instanceof C2539LeN)) {
                throw 18k.A1A();
            }
            list = ((C2539LeN) oJw).A01;
        }
        1zk r6 = this.A06;
        if (r6 == null) {
            csz.A0x("threadTileFactory");
            throw 0S4.createAndThrow();
        }
        List listA1S = QJb.A1S(list, 2);
        ArrayList arrayListA02 = 39B.A02(listA1S);
        Iterator it = listA1S.iterator();
        while (it.hasNext()) {
            arrayListA02.add(((GCq) it.next()).A00);
        }
        VuZ vuZA0X = r6.A0X(1zm.A0V, ImmutableList.copyOf(arrayListA02));
        this.A0E = vuZA0X;
        if (z) {
            ThreadSummary threadSummary = oJw.A00;
            if (threadSummary != null) {
                1zk r0 = this.A06;
                if (r0 == null) {
                    csz.A0x("threadTileFactory");
                    throw 0S4.createAndThrow();
                }
                vuZA0X = r0.A0b(threadSummary);
            }
        } else if (!(oJw instanceof C2539LeN)) {
            throw 18k.A1A();
        }
        this.A0F = vuZA0X;
        if (!this.A0J) {
            if (z) {
                str = oJw.A01;
            } else {
                if (!(oJw instanceof C2539LeN)) {
                    throw 18k.A1A();
                }
                str = ((C2539LeN) oJw).A00;
            }
            this.A07 = str;
            if (z) {
                interfaceC6655NQa = C5769MvF.A00;
            } else {
                if (!(oJw instanceof C2539LeN)) {
                    throw 18k.A1A();
                }
                C2540LeO c2540LeO = new C2540LeO();
                c2540LeO.A00 = 0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC6655NQa = c2540LeO;
            }
            InterfaceC6655NQa interfaceC6655NQa2 = interfaceC6655NQa;
            this.A04 = interfaceC6655NQa2;
            this.A05 = interfaceC6655NQa2;
            this.A0J = true;
        }
        if (!this.A0K) {
            this.A0K = true;
            A02(this, "impression", "screen");
        }
        boolean z2 = oJw instanceof OJw;
        if (z2) {
            if (this.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            strA0t = HqD.A0t(1B2.A06(), 1225828759141352141L);
            if (strA0t == null) {
                strA0t = Fv4.A0m(this, 2132025857);
            }
        } else {
            if (!(oJw instanceof C2539LeN)) {
                throw 18k.A1A();
            }
            if (this.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            strA0t = HqD.A0t(1B2.A06(), 1225828759141089995L);
            if (strA0t == null) {
                strA0t = Fv4.A0m(this, ((C2539LeN) oJw).A02 ? 2132025861 : 2132025860);
            }
        }
        this.A0I = strA0t;
        if (!z2 || !oJw.A03) {
            string = getString(2132025858);
            csz.A0p(string);
        } else {
            if (this.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            string = HqD.A0t(1B2.A06(), 1225828759144563443L);
            if (string == null) {
                string = Fv4.A0m(this, 2132025859);
            }
        }
        this.A0G = string;
        if (z) {
            boolean z3 = oJw.A03;
            strA0t2 = null;
            FbUserSession fbUserSession = this.A00;
            if (z3) {
                if (fbUserSession == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                String strA0t3 = HqD.A0t(1B2.A06(), 1225828759143056098L);
                if (strA0t3 != null) {
                    NumberFormat integerInstance = NumberFormat.getIntegerInstance(Fv8.A14());
                    FbUserSession fbUserSession2 = this.A00;
                    if (fbUserSession2 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    String strA0z = Fv5.A0z(integerInstance, 4sO.A00(fbUserSession2));
                    csz.A0p(strA0z);
                    strA0t2 = 3C9.A0H(3C9.A0H(3C9.A0H(3C9.A0H(3C9.A0H(3C9.A0H(strA0t3, "%1$@", strA0z), "%@", strA0z), "%1$s", strA0z), "%s", strA0z), "%1$d", strA0z), "%d", strA0z);
                }
            } else {
                if (fbUserSession == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r2 = 1B2.A06();
                j = 1225828759141286604L;
            }
            this.A0H = strA0t2;
            A01(this);
        }
        if (!(oJw instanceof C2539LeN)) {
            throw 18k.A1A();
        }
        if (this.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        r2 = 1B2.A06();
        j = 1225828759141024458L;
        strA0t2 = HqD.A0t(r2, j);
        this.A0H = strA0t2;
        A01(this);
    }
}
