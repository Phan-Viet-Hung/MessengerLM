package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3171Lol extends 1NX {
    public 1Rt A00;
    public ImageAspectRatio A01;
    public List A02;
    public Function1 A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public Function1 A09;
    public Function1 A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public 1Jx render(2Gk r61) {
        csz.A0q(r61, 0);
        r61.A09(244431660, 0);
        try {
            62i r2 = (62i) C6564NMm.A04(r61, new Object[0], 63);
            r61.A07();
            r61.A09(244431661, 0);
            Vxs vxs = (Vxs) 2Gp.A00(r61, new YSg(13), new Object[0]);
            r61.A07();
            r61.A09(244431662, 0);
            ex6 ex6VarA01 = AbstractC4917Mdm.A01(r61, "android.permission.WRITE_EXTERNAL_STORAGE", null);
            r61.A07();
            r61.A09(244431663, 0);
            1Rt r4 = (1Rt) 2Gp.A00(r61, C6570NMs.A00(r61, this, 112), new Object[0]);
            r61.A07();
            r61.A09(244431664, 0);
            C3817LzE c3817LzE = (C3817LzE) C6564NMm.A04(r61, new Object[]{Unit.INSTANCE}, 60);
            r61.A07();
            r61.A09(244431665, 0);
            C6564NMm c6564NMmA05 = C6564NMm.A05(61);
            Object[] objArr = 1OA.A00;
            2Vu r3 = ANR.A0U(r61, c6564NMmA05, objArr);
            r61.A09(244431666, 0);
            C6570NMs.A01(r61, r3, this, new Object[]{r3.getValue()}, 111);
            r61.A07();
            r61.A09(244431667, 0);
            2Vu r7 = C6564NMm.A03(r61, objArr, 62);
            r61.A09(244431668, 0);
            2Vw.A00(r61, new C6554NMc(26, r3, r7, this, r2, r61), new Object[]{null, r7.getValue()});
            r61.A07();
            LEG leg = new LEG(4, r3, r2, this);
            boolean z = this.A0E;
            1Rt r11 = 1Rt.A02;
            if (z) {
                r11 = 2QL.A0Q(r11, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            }
            1Rt r8 = this.A00;
            2JS r54 = 2JS.A04;
            2JR r55 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            2As r24 = 2As.A03;
            C6558NMg c6558NMgA02 = C6558NMg.A02(r7, 122);
            long jA07 = ANS.A07();
            1PS r9 = r61.A0D;
            04s r10 = r9.A03.A01;
            XTE xte = r10.A06;
            boolean z2 = r10.A0O;
            boolean z3 = r10.A0g;
            Integer num = 0Rv.A00;
            8ek r6 = Fv3.A0b(r9);
            8ek.A04(r6, QJb.A1a(this.A02), C6613NOk.A04(this, 153), C6613NOk.A04(r3, 154), new L95(27, r4, ex6VarA01, this));
            arrayListA0z.add(new 8er((6C6) null, c3817LzE, (5yA) null, leg, (2Cj) null, r11, (2rI) null, (5pK) null, 9Pv.A04(vxs, r9, xte, r24, 2147483645, AbstractC1601L6u.A03(r9, 1, jA07), z2, z3), r6.A01, r2, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, c6558NMgA02, (1X4) null, (1X4) null, true, true, true, true, false));
            return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, r54, r55, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r61.A07();
            throw th;
        }
    }
}
