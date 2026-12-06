package X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3073LnB extends 1NX {
    public FbUserSession A00;
    public XIU A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public Function1 A05;
    public Fuk A06;
    public boolean A07;

    public 1Jx render(2Gk r32) {
        boolean z;
        String str;
        csz.A0q(r32, 0);
        r32.A09(375334405, 0);
        try {
            boolean zA1b = AbstractC1603L6w.A1b(r32, this.A01.A02);
            r32.A09(375334406, 0);
            if (AbstractC1603L6w.A1b(r32, this.A06) && this.A07) {
                z = true;
                str = this.A03;
            } else {
                z = false;
                str = this.A04;
            }
            r32.A09(375334407, 0);
            2Vu r12 = Fv5.A0H(r32, new Hif(148));
            r32.A09(375334408, 0);
            2np r14 = Fv3.A0Q(r32, new Hif(149));
            r32.A09(375334409, 0);
            2Vw.A00(r32, new Hib(r14, 136), new Object[]{Unit.INSTANCE});
            r32.A07();
            r32.A09(375334410, 0);
            Function1 function1A0r = Fv4.A0r(r32, new NOR(0, r12, this, r14, zA1b, z));
            20X r1 = 1Rt.A02;
            Float fA0d = 7Bs.A0d();
            1Rt r20 = 2QL.A0Q(r1, (1S9) null, fA0d, fA0d, (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            2JS r15 = 2JS.A04;
            1Rt r9 = 2Jv.A07(2Jv.A09(20Y.A0T(2QL.A0Q(r1, (1S9) null, (Float) null, fA0d, (Float) null), function1A0r), "android.widget.Spinner"), str);
            ArrayList arrayListA0z2 = 001.A0z();
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A02;
            arrayListA0z2.add(new 2VP(fbUserSession, 20Y.A0T(2QL.A0Q(r1, (1S9) null, (Float) null, fA0d, (Float) null), function1A0r), (1qI) null, C5777MvN.A00, migColorScheme, (Integer) null, str, (Function0) null, false));
            1i4 r23 = 4HX.A1X(r12) ? 1i4.A1v : 1i4.A1r;
            1zw r24 = 1zw.A07;
            2HT r26 = 2HT.A0J;
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
            1Rt r4 = Fv4.A0S(r1, 2J6.A0Y());
            2QH r7 = 2QH.A07;
            arrayListA0z2.add(new 8zP(scaleType, r23, r24, 2H1.A0I(r4, 1S9.A07(r7)), r26, migColorScheme, 0Rv.A00));
            if (zA1b) {
                1Rt r2 = 2H1.A0I(r1, 1S9.A07(r7));
                C2669Lgf c2669Lgf = new C2669Lgf();
                c2669Lgf.A01 = migColorScheme;
                c2669Lgf.A00 = r2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c2669Lgf);
            }
            arrayListA0z.add(new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r32.A07();
            throw th;
        }
    }
}
