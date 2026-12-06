package X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ln9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3071Ln9 extends 1NX {
    public FbUserSession A00;
    public C2438Lbz A01;
    public MigColorScheme A02;
    public AbstractC4520MSx A03;
    public String A04;
    public List A05;
    public Function0 A06;
    public fum A07;

    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    public 1Jx render(2Gk r40) {
        1NX c3674Lwu;
        Drawable drawable;
        csz.A0q(r40, 0);
        r40.A09(625597043, 0);
        try {
            JqD jqD = (JqD) C6566NMo.A05(r40, new Object[0], 126);
            r40.A07();
            r40.A09(625597044, 0);
            1zx r8 = (1zx) C6566NMo.A05(r40, new Object[0], 127);
            r40.A07();
            r40.A09(625597045, 0);
            2Gp.A00(r40, C6566NMo.A07(125), new Object[0]);
            r40.A07();
            r40.A09(625597046, 0);
            Function1 function1A02 = C6614NOl.A02(r40, this, 1);
            MigColorScheme migColorScheme = this.A02;
            int iChD = migColorScheme.ChD();
            Drawable drawableA0B = r8.A0B(1i4.A5O, iChD);
            Drawable drawableA0B2 = r8.A0B(1i4.A57, iChD);
            K5q k5qA00 = jqD.A00(r40.A0D, migColorScheme);
            List list = this.A05;
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MEZ mez = ((C2438Lbz) it.next()).A00;
                if (mez != null) {
                    arrayListA0z.add(mez);
                }
            }
            for (Object obj : QJb.A1K(arrayListA0z)) {
                ArrayList<C2438Lbz> arrayListA0z2 = 001.A0z();
                for (Object obj2 : list) {
                    if (((C2438Lbz) obj2).A00 == obj) {
                        arrayListA0z2.add(obj2);
                    }
                }
                boolean z = true;
                for (C2438Lbz c2438Lbz : arrayListA0z2) {
                    C2438Lbz c2438Lbz2 = this.A01;
                    String str = c2438Lbz2 != null ? c2438Lbz2.A02 : null;
                    String str2 = c2438Lbz.A02;
                    boolean zAreEqual = csz.areEqual(str, str2);
                    if (z) {
                        String str3 = c2438Lbz.A01;
                        if (str3 == null) {
                            str3 = "";
                        }
                        k5qA00.A0M(str3);
                        z = false;
                    }
                    U60 u60 = U60.A03;
                    Integer num = 0Rv.A00;
                    String str4 = c2438Lbz.A03;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = c2438Lbz.A06;
                    String str6 = str5 != null ? str5 : "";
                    String str7 = this.A04;
                    if (str7 != null) {
                        boolean zEquals = str7.equals(str2);
                        drawable = drawableA0B2;
                        if (!zEquals) {
                            drawable = drawableA0B;
                        }
                    } else {
                        drawable = drawableA0B;
                    }
                    k5qA00.A0D(new Jou(99p.A03(drawable, (String) null, iChD, 0, 0), (JVN) null, new KQ3(3, r40, c2438Lbz, this), 96l.A00(migColorScheme, (String) null, 0, zAreEqual), u60, str4, str6, (CharSequence) null, (CharSequence) null, num, "android.widget.Button", (String) null, 0L, true, true, false, false));
                }
            }
            1Rt r6 = 2QR.A04(Fv7.A0W(1Rt.A02), function1A02);
            ArrayList arrayListA0z3 = 001.A0z();
            if (18k.A1Y(18l.A0N(this.A00, 0), 36321808277914945L)) {
                c3674Lwu = new C3497Lu1();
            } else {
                AbstractC4520MSx abstractC4520MSx = this.A03;
                long j = C3674Lwu.A01;
                csz.A0q(abstractC4520MSx, 0);
                c3674Lwu = new C3674Lwu();
                c3674Lwu.A00 = abstractC4520MSx;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            arrayListA0z3.add(c3674Lwu);
            arrayListA0z3.add(k5qA00.A07());
            return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
        } catch (Throwable th) {
            r40.A07();
            throw th;
        }
    }
}
