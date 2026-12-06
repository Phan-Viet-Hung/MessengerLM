package X;

import android.graphics.drawable.Drawable;
import com.meta.metaai.imagine.video.ui.LoadingComponentWithProgress$render$2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LkD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2889LkD extends 1NX {
    public CharSequence A00;
    public Long A01;
    public Long A02;
    public Function1 A03;

    public 1Jx render(2Gk r50) {
        csz.A0q(r50, 0);
        r50.A09(771056137, 0);
        try {
            Unit unit = Unit.INSTANCE;
            int iA03 = Fv8.A03(r50, C6563NMl.A03(r50, 2), new Object[]{unit});
            r50.A09(771056138, 0);
            C6563NMl c6563NMlA03 = C6563NMl.A03(this, 3);
            Object[] objArr = 1OA.A00;
            2Vu r5 = ANR.A0U(r50, c6563NMlA03, objArr);
            r50.A09(771056139, 0);
            C6570NMs.A01(r50, r5, this, new Object[]{this.A01, 4HW.A0r(AbstractC1602L6v.A0z(r5))}, 126);
            r50.A07();
            r50.A09(771056140, 0);
            2Vu r14 = C6564NMm.A03(r50, objArr, 72);
            r50.A09(771056141, 0);
            2Vu r8 = C6564NMm.A03(r50, objArr, 73);
            r50.A09(771056142, 0);
            Long lA0r = 4HW.A0r(AbstractC1602L6v.A0z(r5));
            Long l = this.A02;
            2nS.A00(r50, new LoadingComponentWithProgress$render$2(r5, r14, r8, this, null), new Object[]{lA0r, l});
            r50.A07();
            r50.A09(771056143, 0);
            C3673Lwt c3673Lwt = (C3673Lwt) NMB.A00(r50, new Object[]{Integer.valueOf(iA03)}, iA03, 21);
            r50.A07();
            r50.A09(771056144, 0);
            Drawable drawableA01 = AbstractC5189MiZ.A01(r50, FwJ.A00(r50, 36), new Object[]{unit});
            Object objA0i = Fv4.A0i(r50, r8);
            20X r6 = 1Rt.A02;
            1Rt r2 = objA0i != null ? Fv6.A0X(20Y.A02(drawableA01, r6), 2J6.A0K()) : AbstractC5346Mmq.A0H(r50, r6, MGY.A3K, null);
            2JS r33 = 2JS.A04;
            2JR r34 = 2JR.A03;
            1Rt r39 = Fv5.A0Q(r6, 100.0f);
            ArrayList arrayListA0z = 001.A0z();
            1Rt r28 = Fv5.A0Q(r6, 100.0f);
            ArrayList arrayListA0v = ANS.A0v(c3673Lwt);
            float fA02 = l == null ? 0.0f : 18k.A02(r14.getValue());
            1Rt r10 = 20Y.A0C(2QL.A06(r6), l != null ? 1.0f : 0.0f).A00(r2);
            CharSequence charSequence = (CharSequence) r8.getValue();
            long jA0d = 2J6.A0d(68);
            C2888LkC c2888LkC = new C2888LkC();
            c2888LkC.A00 = fA02;
            c2888LkC.A03 = charSequence;
            c2888LkC.A01 = jA0d;
            c2888LkC.A02 = r10;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0v.add(c2888LkC);
            arrayListA0z.add(new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r33, r34, (5tT) null, (String) null, arrayListA0v, false));
            CharSequence charSequence2 = this.A00;
            if (charSequence2 != null) {
                MGV mgv = MGV.A0D;
                MGY mgy = MGY.A2p;
                long jA0G = 2J6.A0G();
                arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0Y(r6, 1S9.A06(jA0G), jA0G), 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, charSequence2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            return new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, r33, r34, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r50.A07();
            throw th;
        }
    }
}
