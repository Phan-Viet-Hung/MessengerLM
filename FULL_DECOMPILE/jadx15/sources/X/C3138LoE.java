package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3138LoE extends 1NX {
    public 1Rt A00;
    public ImageAspectRatio A01;
    public String A02;
    public String A03;
    public List A04;
    public Function0 A05;
    public Function0 A06;
    public fum A07;
    public fum A08;
    public 1X5 A09;
    public boolean A0A;

    public 1Jx render(2Gk r21) {
        csz.A0q(r21, 0);
        r21.A09(1004535740, 0);
        try {
            List listA13 = Fv7.A13(r21, C6556NMe.A02(this, 138), new Object[]{this.A04, this.A03, this.A02});
            ImageAspectRatio imageAspectRatio = this.A01;
            Function0 function0 = this.A05;
            Integer num = 0Rv.A01;
            1Rt r17 = 2QL.A04(this.A00);
            String strA0I = 2ZT.A0I(r21, 2132029449);
            if (!this.A0A) {
                strA0I = null;
            }
            Function0 function1 = this.A06;
            C6613NOk c6613NOkA04 = C6613NOk.A04(this, 56);
            C6636NPh c6636NPh = new C6636NPh(this, listA13, 1);
            C6613NOk c6613NOkA05 = C6613NOk.A04(this, 57);
            L7C l7c = new L7C(10);
            NPT nptA01 = NPT.A01(30);
            C6567NMp c6567NMpA08 = C6567NMp.A08(168);
            C6567NMp c6567NMpA09 = C6567NMp.A08(169);
            C6564NMm c6564NMmA05 = C6564NMm.A05(0);
            C6564NMm c6564NMmA06 = C6564NMm.A05(1);
            csz.A0q(listA13, 1);
            csz.A0q(imageAspectRatio, 2);
            csz.A0q(function1, 16);
            C3581LvO c3581LvOA0U = AbstractC1604L6x.A0U(null, imageAspectRatio, listA13, c6613NOkA04, c6636NPh);
            c3581LvOA0U.A0G = c6613NOkA05;
            c3581LvOA0U.A0H = null;
            c3581LvOA0U.A0J = l7c;
            c3581LvOA0U.A0I = nptA01;
            c3581LvOA0U.A04 = num;
            c3581LvOA0U.A0M = true;
            c3581LvOA0U.A0L = true;
            c3581LvOA0U.A0B = function0;
            c3581LvOA0U.A0D = null;
            c3581LvOA0U.A05 = strA0I;
            c3581LvOA0U.A0E = function1;
            c3581LvOA0U.A0N = true;
            c3581LvOA0U.A00 = 0;
            c3581LvOA0U.A0A = c6567NMpA08;
            c3581LvOA0U.A0C = null;
            c3581LvOA0U.A07 = c6567NMpA09;
            c3581LvOA0U.A08 = c6564NMmA05;
            c3581LvOA0U.A09 = c6564NMmA06;
            c3581LvOA0U.A01 = r17;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3581LvOA0U;
        } catch (Throwable th) {
            r21.A07();
            throw th;
        }
    }
}
