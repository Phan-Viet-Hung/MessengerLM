package X;

import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LlU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2968LlU extends 1NX {
    public 1Rt A00;
    public ImagineVideoViewModel A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:18:0x00c4  */
    public 1Jx render(2Gk r45) throws 0Up {
        Function0 function0;
        boolean z;
        csz.A0q(r45, 0);
        r45.A09(14768178, 0);
        try {
            long jA00 = iSV.A00(r45, 0, 2J6.A0J());
            r45.A07();
            r45.A09(14768179, 0);
            C5339Mmj c5339Mmj = (C5339Mmj) 4a9.A01(r45, this.A01.A0R);
            r45.A07();
            2JR r39 = 2JR.A03;
            2JS r37 = 2JS.A04;
            1Rt r11 = this.A00;
            long jA0D = 2J6.A0D();
            long jA0H = 2J6.A0H();
            1Rt r34 = Fv6.A0h(r11, 1S9.A06(jA0H), 1S9.A06(jA0D), jA00);
            ArrayList arrayListA0z = 001.A0z();
            CharSequence charSequence = c5339Mmj.A09;
            MGV mgv = MGV.A0a;
            MGY mgy = MGY.A2d;
            20X r2 = 1Rt.A02;
            long jA0E = 2J6.A0E();
            1Rt r14 = Fv6.A0S(r2, jA0E);
            1QN r15 = 1QN.A07;
            1RT r17 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z.add(new C3489Ltt(null, null, r14, r15, null, r17, mgy, mgv, gqK, charSequence, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            CharSequence charSequence2 = c5339Mmj.A08;
            MGV mgv2 = MGV.A1n;
            arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0M(r2, jA0H), 1QN.A01, null, r17, MGY.A3o, mgv2, gqK, charSequence2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            CharSequence charSequence3 = c5339Mmj.A07;
            Integer num = c5339Mmj.A0C;
            int iIntValue = num.intValue();
            if (iIntValue == 2) {
                function0 = this.A03;
            } else if (iIntValue == 1) {
                function0 = this.A04;
            } else {
                if (iIntValue != 0) {
                    throw 18k.A1A();
                }
                function0 = this.A02;
            }
            1Rt r16 = Fv6.A0M(2H1.A02(r2), jA0E);
            if (num == 0Rv.A01 || num == 0Rv.A00) {
                z = c5339Mmj.A0Q ? false : true;
            }
            arrayListA0z.add(new iDN(r16, MGW.A2H, charSequence3, function0, z));
            return new 2IP(r34, (1S9) null, (1S9) null, r37, r37, r39, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r45.A07();
            throw th;
        }
    }
}
