package X;

import android.os.Build;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lnm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3110Lnm extends 1NX {
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public C3939M5e A02;
    public ImageAspectRatio A03;
    public MB3 A04;
    public Function1 A05;
    public Function1 A06;
    public boolean A07;
    public boolean A08;

    public 1Jx render(2Gk r32) {
        csz.A0q(r32, 0);
        NRY nry = this.A02.A00;
        String strA00 = Build.VERSION.SDK_INT >= 33 ? 7Bq.A00(3) : 000.A00(2);
        r32.A09(-213642062, 0);
        try {
            C6567NMp c6567NMpA08 = C6567NMp.A08(163);
            Object[] objArr = 1OA.A00;
            2Vu r2 = Fv5.A0I(r32, c6567NMpA08, objArr);
            r32.A09(-213642061, 0);
            2Vu r16 = C6567NMp.A04(r32, objArr, 161);
            r32.A09(-213642060, 0);
            2Vu r12 = 2Vk.A01(r32, C6567NMp.A08(160), objArr);
            r32.A07();
            r32.A09(-213642059, 0);
            2Vu r15 = C6567NMp.A05(r32, objArr, 162);
            r32.A09(-213642058, 0);
            2Vu r13 = C6567NMp.A05(r32, objArr, 164);
            r32.A09(-213642057, 0);
            Function1 function1A03 = C6613NOk.A03(r32, r13, 12);
            r32.A09(-213642056, 0);
            ex6 ex6VarA01 = AbstractC4917Mdm.A01(r32, strA00, function1A03);
            r32.A07();
            r32.A09(-213642055, 0);
            2Vw.A00(r32, new NMU(12, r12, r13, r2, r15, r16, this), new Object[]{r13.getValue()});
            r32.A07();
            r32.A09(-213642054, 0);
            List listA13 = Fv7.A13(r32, C6571NMt.A02(r32, nry, this, 101), new Object[]{nry, Boolean.valueOf(this.A08), this.A04});
            if (nry instanceof N4T) {
                return new C3243Lpv(this.A00, C6556NMe.A02(this, 70));
            }
            InterfaceC6707NSb interfaceC6707NSb = this.A01;
            ImageAspectRatio imageAspectRatio = this.A03;
            Integer num = 0Rv.A01;
            1Rt r6 = this.A00;
            C6615NOm c6615NOmA04 = C6615NOm.A04(listA13, this, 60);
            C6613NOk c6613NOkA04 = C6613NOk.A04(this, 10);
            C6632NPd c6632NPd = new C6632NPd(1, ex6VarA01, r15, this, r16, r12);
            L7H l7hA02 = L7H.A02(this, 92);
            C6556NMe c6556NMeA02 = C6556NMe.A02(this, 71);
            C6556NMe c6556NMeA03 = C6556NMe.A02(this, 72);
            C6613NOk c6613NOkA05 = C6613NOk.A04(this, 11);
            C6613NOk c6613NOkA06 = C6613NOk.A04(this, 6);
            L89 l89A00 = L89.A00(ex6VarA01, this, r2, 80);
            C6613NOk c6613NOkA07 = C6613NOk.A04(this, 7);
            C6613NOk c6613NOkA08 = C6613NOk.A04(this, 8);
            C6613NOk c6613NOkA09 = C6613NOk.A04(this, 9);
            C6556NMe c6556NMeA04 = C6556NMe.A02(this, 67);
            C6556NMe c6556NMeA05 = C6556NMe.A02(this, 68);
            C6556NMe c6556NMeA06 = C6556NMe.A02(this, 69);
            C6567NMp c6567NMpA09 = C6567NMp.A08(150);
            csz.A0q(interfaceC6707NSb, 0);
            csz.A0q(listA13, 1);
            csz.A0q(imageAspectRatio, 2);
            csz.A0q(r6, 25);
            C3580LvN c3580LvN = new C3580LvN();
            c3580LvN.A01 = interfaceC6707NSb;
            c3580LvN.A04 = listA13;
            c3580LvN.A02 = imageAspectRatio;
            c3580LvN.A0D = c6615NOmA04;
            c3580LvN.A0E = c6613NOkA04;
            c3580LvN.A0K = c6632NPd;
            c3580LvN.A0J = l7hA02;
            c3580LvN.A03 = num;
            c3580LvN.A0M = true;
            c3580LvN.A0L = true;
            c3580LvN.A08 = c6556NMeA02;
            c3580LvN.A09 = c6556NMeA03;
            c3580LvN.A0A = c6567NMpA09;
            c3580LvN.A0N = true;
            c3580LvN.A0B = c6613NOkA05;
            c3580LvN.A0F = c6613NOkA06;
            c3580LvN.A0H = l89A00;
            c3580LvN.A0C = c6613NOkA07;
            c3580LvN.A0G = c6613NOkA08;
            c3580LvN.A0I = c6613NOkA09;
            c3580LvN.A00 = r6;
            c3580LvN.A05 = c6556NMeA04;
            c3580LvN.A06 = c6556NMeA05;
            c3580LvN.A07 = c6556NMeA06;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3580LvN;
        } catch (Throwable th) {
            r32.A07();
            throw th;
        }
    }
}
