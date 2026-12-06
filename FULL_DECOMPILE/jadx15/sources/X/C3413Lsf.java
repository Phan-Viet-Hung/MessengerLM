package X;

import android.text.Layout;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lsf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3413Lsf extends 1NX {
    public MigColorScheme A00;
    public EnumC4147MDq A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;

    public static final 2JV A03(1js r26, CharSequence charSequence, Function0 function0) {
        2JS r23 = 2JS.A04;
        1Rt r18 = C6610NOh.A00(2H1.A0C(2H1.A0m(1Rt.A02, Fv5.A0m(), Fv5.A0l()), 2J6.A0D()), function0, 151);
        ArrayList arrayListA0z = 001.A0z();
        Integer num = 0Rv.A0N;
        Integer num2 = 0Rv.A00;
        arrayListA0z.add(new LHX(Layout.Alignment.ALIGN_NORMAL, r26, null, null, null, null, C5078Mgb.A00(charSequence, null, num2), null, MBF.ON_SURFACE, null, null, null, num, num2, false, true));
        return new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r23, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r11) {
        1Rt r4 = 2QL.A0Q(Fv3.A0S(r11, 0), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        C6610NOh c6610NOhA03 = C6610NOh.A03(this, 150);
        long jA07 = ANS.A07();
        return AbstractC5327MmX.A03(r11, r4, c6610NOhA03, jA07, jA07);
    }
}
