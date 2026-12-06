package X;

import android.graphics.drawable.RippleDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LxT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3709LxT extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 91q A01;

    public C3709LxT() {
        super("MigSwipeableListItemLayout");
    }

    public 1Jx A0w(1PS r11) {
        C3780Lyd c3780Lyd = (C3780Lyd) Fv5.A0J(r11);
        FbUserSession fbUserSession = this.A00;
        91q r3 = this.A01;
        String str = c3780Lyd.A00;
        18m.A1C(fbUserSession, r3, str);
        ImmutableList.Builder builder = ImmutableList.builder();
        DPY dpyA0V = 18l.A0V(r3.A04);
        while (dpyA0V.hasNext()) {
            ACm aCm = (ACm) dpyA0V.next();
            csz.A0p(aCm);
            builder.add(new 96D(fbUserSession, aCm));
        }
        ImmutableList.Builder builder2 = ImmutableList.builder();
        DPY dpyA0V2 = 18l.A0V(r3.A05);
        while (dpyA0V2.hasNext()) {
            ACm aCm2 = (ACm) dpyA0V2.next();
            csz.A0p(aCm2);
            builder2.add(new 96D(fbUserSession, aCm2));
        }
        int iCzP = r3.A03.CzP();
        RippleDrawable rippleDrawableA01 = 2QY.A01(0.0f, 0, iCzP, iCzP);
        905 r5 = new 905(1Rt.A02, r3.A00);
        C4640MXo c4640MXo = new C4640MXo(r3, str);
        int i = C3544Lun.A0A;
        2lj r4 = r3.A02;
        ImmutableList immutableListBuild = builder.build();
        ImmutableList immutableListBuild2 = builder2.build();
        C3544Lun c3544Lun = new C3544Lun();
        c3544Lun.A01 = r5;
        c3544Lun.A00 = rippleDrawableA01;
        c3544Lun.A03 = c4640MXo;
        c3544Lun.A02 = r4;
        c3544Lun.A05 = immutableListBuild;
        c3544Lun.A06 = immutableListBuild2;
        c3544Lun.A04 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3544Lun;
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3780Lyd();
    }

    public void A14(1PS r2, 2vS r3) {
        ((C3780Lyd) r3).A00 = 18l.A0f();
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
