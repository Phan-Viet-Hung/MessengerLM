package X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lsn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3421Lsn extends 1NX {
    public static final CallerContext A08 = CallerContext.A0A("StatusPhotoFullScreenComponent");
    public int A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public Function0 A04;
    public Function0 A05;
    public boolean A06;
    public boolean A07;

    public 1Jx render(2Gk r40) {
        ady adyVar;
        csz.A0q(r40, 0);
        r40.A09(1088773224, 0);
        try {
            2Vu r16 = AbstractC1602L6v.A0X(r40, L7B.A06(57));
            long jA0c = 2J6.A0c(18.0f);
            float fA00 = Fv3.A00(r40, jA0c);
            r40.A09(1088773225, 0);
            2Vw.A00(r40, new NMG(r40, this, fA00, 7), new Object[]{Integer.valueOf(this.A00), this.A02});
            20X r3 = Fv3.A0R(r40);
            Float fA0d = 7Bs.A0d();
            1Rt r29 = 20Y.A0b(Fv5.A0X(2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null), this.A01), true);
            ArrayList arrayListA0z = 001.A0z();
            boolean z = this.A07;
            1js r34 = z ? 1js.A1e : 1js.A1c;
            2JS r23 = 2JS.A04;
            2JR r24 = 2JR.A08;
            1Rt r9 = 2QL.A0Q(Fv5.A0R(r3, 56.0f), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
            long jA0U = 2J6.A0U();
            1Rt r18 = 2H1.A0h(r9, 1S9.A06(jA0U), Fv6.A0p());
            ArrayList arrayListA0z2 = 001.A0z();
            ady adyVar2 = ady.A76;
            EnumC4250MHz enumC4250MHz = EnumC4250MHz.FILLED;
            EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_32;
            L79 l79 = L78.A00;
            arrayListA0z2.add(new C1834LHb(adyVar2, enumC4248MHx, enumC4250MHz, r34, l79.A0R(C6611NOi.A03(this, 36)), false));
            if (this.A06) {
                if (z) {
                    adyVar = ady.AGE;
                    enumC4250MHz = EnumC4250MHz.OUTLINE;
                } else {
                    adyVar = ady.AG0;
                }
                arrayListA0z2.add(new C1834LHb(adyVar, EnumC4248MHx.SIZE_24, enumC4250MHz, r34, l79.A0R(C6611NOi.A03(this, 37)), false));
            }
            arrayListA0z.add(new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r23, r24, (5tT) null, (String) null, arrayListA0z2, false));
            2JR r20 = 2JR.A03;
            1Rt r15 = Fv6.A0X(2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null), jA0U);
            ArrayList arrayListA0z3 = 001.A0z();
            Uri uriA04 = 09E.A04(this.A02);
            String str = this.A03;
            Uri uriA05 = null;
            if (str != null) {
                try {
                    uriA05 = 09E.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
            float fA01 = Fv3.A00(r40, jA0c);
            Number number = (Number) r16.getValue();
            8f2 r8 = Fv3.A0G(r40);
            r8.A28(A08);
            r8.A27(8f3.A02(uriA05, uriA04));
            2Qr r2 = new 2Qr(AbstractC4593MVs.A01);
            Fv3.A1M(r2, fA01);
            ANS.A1A(r8, r2);
            r8.A25(new LIB(r16, this, 5));
            if (number != null) {
                r8.A0M();
                r8.A0O(number.floatValue());
            } else {
                r8.A18(1);
                r8.A0z(1);
            }
            Fv7.A1I(r8, arrayListA0z3);
            arrayListA0z.add(new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, r23, r20, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r40.A07();
            throw th;
        }
    }
}
