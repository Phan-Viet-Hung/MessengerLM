package X;

import android.R;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lw5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3624Lw5 extends 1NX {
    public static final CallerContext A07 = CallerContext.A0A("ShareAttachmentComponent");
    public final FbUserSession A00;
    public final Dh8 A01;
    public final Message A02;
    public final NSI A03;
    public final 1Rt A04;
    public final ThreadViewColorScheme A05;
    public final boolean A06;

    public C3624Lw5(FbUserSession fbUserSession, 1Rt r2, Dh8 dh8, Message message, NSI nsi, ThreadViewColorScheme threadViewColorScheme, boolean z) {
        7Bs.A1N(fbUserSession, message, threadViewColorScheme);
        csz.A0i(nsi);
        this.A00 = fbUserSession;
        this.A01 = dh8;
        this.A06 = z;
        this.A02 = message;
        this.A05 = threadViewColorScheme;
        this.A03 = nsi;
        this.A04 = r2;
    }

    private final 1Jx A03(FbUserSession fbUserSession, Bts bts, 65P r8, ThreadViewColorScheme threadViewColorScheme, boolean z, boolean z2) {
        String strA0T;
        if (z || bts == null || (strA0T = bts.A0T()) == null || strA0T.length() == 0) {
            return null;
        }
        C2589LfM c2589LfMA04 = C3753LyC.A04(r8.BMg());
        c2589LfMA04.A23(fbUserSession);
        20V r0 = 20V.A04;
        C3753LyC c3753LyC = c2589LfMA04.A01;
        c3753LyC.A06 = r0;
        c3753LyC.A05 = 2QF.A0D;
        c3753LyC.A01 = 6;
        c3753LyC.A00 = ((3DF) c2589LfMA04).A03.A03(2.0f);
        c2589LfMA04.A01.A08 = strA0T;
        c2589LfMA04.A0Y(14.0f);
        c2589LfMA04.A0i(3.0f);
        c2589LfMA04.A01.A07 = threadViewColorScheme.A0G;
        if (z2) {
            Fv5.A1K(c2589LfMA04, 2QH.A03);
        }
        return c2589LfMA04.A22();
    }

    private final 1Jx A04(FbUserSession fbUserSession, 65P r5, ThreadViewColorScheme threadViewColorScheme, String str, boolean z) {
        if (str == null || str.length() == 0) {
            return null;
        }
        C2589LfM c2589LfMA04 = C3753LyC.A04(r5.BMg());
        c2589LfMA04.A23(fbUserSession);
        20V r0 = 20V.A04;
        C3753LyC c3753LyC = c2589LfMA04.A01;
        c3753LyC.A06 = r0;
        c3753LyC.A05 = 2QF.A0D;
        c3753LyC.A01 = 1;
        c3753LyC.A08 = str;
        c2589LfMA04.A0o(3.0f);
        c2589LfMA04.A01.A07 = threadViewColorScheme.A0G;
        if (z) {
            Fv5.A1K(c2589LfMA04, 2QH.A03);
        }
        return c2589LfMA04.A22();
    }

    private final 1Jx A05(FbUserSession fbUserSession, 65P r6, ThreadViewColorScheme threadViewColorScheme, String str, boolean z) {
        if (str == null || str.length() == 0) {
            return null;
        }
        C2589LfM c2589LfMA04 = C3753LyC.A04(r6.BMg());
        c2589LfMA04.A23(fbUserSession);
        C3753LyC c3753LyC = c2589LfMA04.A01;
        c3753LyC.A08 = str;
        c3753LyC.A06 = 20V.A0E;
        c3753LyC.A05 = 2QF.A0B;
        c3753LyC.A00 = ((3DF) c2589LfMA04).A03.A03(2.0f);
        c2589LfMA04.A0Y(16.0f);
        c2589LfMA04.A0o(ANR.A01(2QH.A04));
        c2589LfMA04.A01.A07 = threadViewColorScheme.A0G;
        if (z) {
            Fv5.A1K(c2589LfMA04, 2QH.A03);
        }
        return c2589LfMA04.A22();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    public 1Jx render(2Gk r42) {
        String strA0Y;
        5il r0;
        String strA0T;
        boolean z;
        String str;
        2IP r15;
        5T1 r6;
        1Jx r1;
        InterfaceC6752NTz interfaceC6752NTz;
        AUz aUzA0c;
        String cachedNullableString;
        TreeJNI cachedNullableTree;
        csz.A0q(r42, 0);
        190.A03(66217);
        19I r3 = 19H.A00(229440);
        19I r10 = 19H.A00(229458);
        3EZ r2 = this.A01;
        B28 b28CAz = r2.CAz();
        if (b28CAz != null) {
            19I.A0H(r3);
            if ("Video".equals(b28CAz.getTypeName()) && (cachedNullableTree = b28CAz.getCachedNullableTree(106164915, 37K.class, 1307891402)) != null && cachedNullableTree.getBooleanValue(-103505974)) {
                3EZ r4 = b28CAz.A0F(37K.class, 918849899);
                strA0Y = r4 != null ? r4.A0T() : null;
                3EZ cachedNullableTree2 = b28CAz.getCachedNullableTree(106164915, 37K.class, 1307891402);
                strA0T = cachedNullableTree2 != null ? cachedNullableTree2.A0U() : null;
                str = "facebook.com/watch";
                z = true;
            } else {
                strA0Y = r2.A0Y();
                r0 = r2.D5D();
                if (r0 != null) {
                    strA0T = r0.A0T();
                } else {
                    strA0T = null;
                }
                z = false;
                str = null;
            }
        } else {
            strA0Y = r2.A0Y();
            r0 = r2.D5D();
            if (r0 != null) {
                strA0T = r0.A0T();
            } else {
                strA0T = null;
            }
            z = false;
            str = null;
        }
        Bts btsBVm = r2.BVm();
        Uri uriA04 = null;
        if (b28CAz != null && (aUzA0c = b28CAz.A0c()) != null && (cachedNullableString = aUzA0c.getCachedNullableString(116076)) != null) {
            try {
                uriA04 = 09E.A04(cachedNullableString);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        1PS r5 = r42.A0D;
        2pS r7 = 2pQ.A00(r5, 0);
        r7.A0n(12.0f);
        boolean z2 = this.A06;
        if (z2 || uriA04 == null) {
            r15 = null;
        } else {
            20X r16 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            8f2 r8 = 8f0.A05(r5);
            ANS.A1A(r8, HqC.A0K());
            r8.A24(uriA04);
            r8.A28(A07);
            r8.A23(1.9f);
            ANS.A1B(r8, arrayListA0z);
            r15 = new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        r7.A27(r15);
        r7.A1I(new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r42, this, 106)));
        FbUserSession fbUserSession = this.A00;
        ThreadViewColorScheme threadViewColorScheme = this.A05;
        if (!z || (interfaceC6752NTz = (InterfaceC6752NTz) 19I.A0F(r10)) == null) {
            r6 = null;
        } else {
            2KG r11 = AbstractC1601L6u.A0I(interfaceC6752NTz.At8(r5.A0B, ady.A0x, EnumC4248MHx.SIZE_20, EnumC4250MHz.FILLED), r5);
            r11.A24(R.color.white);
            r11.A1Z(2J8.A02, 8.0f);
            8w1 r9 = new 8w1(threadViewColorScheme.A0G.BUy());
            r9.Ffm(true);
            r6 = new 5T1(r5, (String) null);
            ((2Ik) r6).A03 = 2JS.A04;
            ((2Ik) r6).A04 = 2JR.A03;
            20X r12 = 1Rt.A02;
            long jA0A = 2J6.A0A();
            r6.A27(new 2Km(r9, ImageView.ScaleType.FIT_CENTER, 2H1.A0C(2H1.A0D(r12, jA0A), jA0A), true));
            r11.A0L();
            r6.A26(r11);
            Fv5.A1M(r6, 2QH.A04);
            r6.A1Y(2J8.A07, ANR.A01(2QH.A03));
        }
        r7.A0v(threadViewColorScheme.A0F);
        if (r6 == null) {
            r7.A27(A05(fbUserSession, r42, threadViewColorScheme, strA0Y, true));
            r7.A27(A03(fbUserSession, btsBVm, r42, threadViewColorScheme, z2, true));
            r7.A27(A04(fbUserSession, r42, threadViewColorScheme, strA0T, true));
            r1 = A04(fbUserSession, r42, threadViewColorScheme, str, true);
        } else {
            5T1 r13 = AbstractC4916Mdl.A00(r5);
            ((2Ik) r13).A03 = 2JS.A07;
            r13.A26(r6);
            20X r17 = 1Rt.A02;
            1Rz r14 = Fv3.A0a();
            r14.A00(A05(fbUserSession, r42, threadViewColorScheme, strA0Y, false));
            r14.A00(A03(fbUserSession, btsBVm, r42, threadViewColorScheme, z2, false));
            r14.A00(A04(fbUserSession, r42, threadViewColorScheme, strA0T, false));
            r13.A27(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(A04(fbUserSession, r42, threadViewColorScheme, str, false), r14), false));
            Fv5.A1K(r13, 2QH.A03);
            r1 = r13.A22();
        }
        r7.A27(r1);
        return Fv7.A0c(r7.A22(), this.A04, 2IW.A00(r5));
    }
}
