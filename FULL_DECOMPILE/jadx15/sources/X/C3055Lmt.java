package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lmt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3055Lmt extends 1NX {
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public C3939M5e A02;
    public ImageAspectRatio A03;
    public MB3 A04;
    public Function1 A05;
    public boolean A06;

    public 1Jx render(2Gk r23) {
        csz.A0q(r23, 0);
        C3939M5e c3939M5e = this.A02;
        NRY nry = c3939M5e.A00;
        boolean z = c3939M5e.A01;
        r23.A09(-1049839879, 0);
        try {
            List listA13 = Fv7.A13(r23, new C1643L8k(14, nry, this, r23, z), new Object[]{nry, Boolean.valueOf(z), this.A04});
            if (nry instanceof N4T) {
                return new C3243Lpv(this.A00, C6556NMe.A02(this, 115));
            }
            InterfaceC6707NSb interfaceC6707NSb = this.A01;
            ImageAspectRatio imageAspectRatio = this.A03;
            Integer num = 0Rv.A01;
            1Rt r9 = this.A00;
            C6613NOk c6613NOkA04 = C6613NOk.A04(this, 44);
            C6613NOk c6613NOkA05 = C6613NOk.A04(this, 45);
            NPZ npz = new NPZ(this, 14);
            L7H l7hA02 = L7H.A02(this, 97);
            C6556NMe c6556NMeA02 = C6556NMe.A02(this, 116);
            C6556NMe c6556NMeA03 = C6556NMe.A02(this, 117);
            C6556NMe c6556NMeA04 = C6556NMe.A02(this, 118);
            C6556NMe c6556NMeA05 = C6556NMe.A02(this, 119);
            C6556NMe c6556NMeA06 = C6556NMe.A02(this, 112);
            C6556NMe c6556NMeA07 = C6556NMe.A02(this, 113);
            C6556NMe c6556NMeA08 = C6556NMe.A02(this, 114);
            C6567NMp c6567NMpA08 = C6567NMp.A08(167);
            csz.A0q(listA13, 1);
            csz.A0q(imageAspectRatio, 2);
            csz.A0q(r9, 24);
            C3581LvO c3581LvOA0U = AbstractC1604L6x.A0U(interfaceC6707NSb, imageAspectRatio, listA13, c6613NOkA04, null);
            c3581LvOA0U.A0G = c6613NOkA05;
            c3581LvOA0U.A0H = null;
            c3581LvOA0U.A0J = npz;
            c3581LvOA0U.A0I = l7hA02;
            c3581LvOA0U.A04 = num;
            c3581LvOA0U.A0M = true;
            c3581LvOA0U.A0L = true;
            c3581LvOA0U.A0B = c6556NMeA02;
            c3581LvOA0U.A0D = c6556NMeA03;
            c3581LvOA0U.A05 = null;
            c3581LvOA0U.A0E = c6567NMpA08;
            c3581LvOA0U.A0N = true;
            c3581LvOA0U.A00 = 0;
            c3581LvOA0U.A0A = c6556NMeA04;
            c3581LvOA0U.A0C = c6556NMeA05;
            c3581LvOA0U.A07 = c6556NMeA06;
            c3581LvOA0U.A08 = c6556NMeA07;
            c3581LvOA0U.A09 = c6556NMeA08;
            c3581LvOA0U.A01 = r9;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3581LvOA0U;
        } catch (Throwable th) {
            r23.A07();
            throw th;
        }
    }
}
