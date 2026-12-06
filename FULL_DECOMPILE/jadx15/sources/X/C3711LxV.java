package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LxV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3711LxV extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A02;

    public C3711LxV() {
        super("FigNTRadioButtonComponent");
    }

    public 1Jx A0w(1PS r12) {
        C3777Lya c3777Lya = (C3777Lya) Fv5.A0J(r12);
        FbUserSession fbUserSession = this.A00;
        Vln vln = this.A01;
        9Ae r2 = this.A02;
        boolean z = c3777Lya.A00;
        7Bs.A17(1, fbUserSession, vln, r2);
        AbstractC1604L6x.A0O(vln, r2).A00[1] = Boolean.valueOf(z);
        Uut uutA04 = Ssq.A04(vln, r2, 54);
        boolean z2 = vln.getBoolean(55, true);
        String string = vln.getString(38);
        C3699LxJ c3699LxJ = new C3699LxJ();
        Lf0 lf0 = new Lf0(c3699LxJ, r12, 0);
        lf0.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA0y = Fv3.A0y(1);
        lf0.A02 = bitSetA0y;
        lf0.A00 = c3699LxJ;
        lf0.A01 = r12;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3699LxJ.A01 = fbUserSession;
        bitSetA0y.set(0);
        lf0.A00.A03 = vln.getBoolean(53, false);
        lf0.A00.A02 = (!z2 || uutA04 == null) ? null : r12.A0C(C3711LxV.class, "FigNTRadioButtonComponent", new Object[]{uutA04}, -952092468);
        lf0.A1m(string);
        3DF.A05(lf0.A02, lf0.A03, 1);
        lf0.A0B();
        C3699LxJ c3699LxJ2 = lf0.A00;
        csz.A0a(c3699LxJ2);
        return c3699LxJ2;
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3777Lya();
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public Object A11(5nA r9, Object obj) {
        int i = r9.A01;
        if (i == -1048037474) {
            7Bs.A1G(r9, obj);
            return null;
        }
        if (i == -952092468) {
            C3711LxV c3711LxV = r9.A00.A01;
            boolean z = ((MXN) obj).A01;
            Uut uut = (Uut) r9.A03[0];
            C3711LxV c3711LxV2 = c3711LxV;
            Vln vln = c3711LxV2.A01;
            9Ae r3 = c3711LxV2.A02;
            csz.A0f(vln);
            csz.A0g(r3);
            csz.A0i(uut);
            UEE ueeA0O = AbstractC1604L6x.A0O(vln, r3);
            ueeA0O.A00[1] = Boolean.valueOf(z);
            UwI.A01(r3).A02.A07(r3, new NBS(uut, vln, r3, z));
        }
        return null;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
