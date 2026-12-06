package X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LxE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3694LxE extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A01;

    public C3694LxE() {
        super("NTFDSToggleIconButtonComponent");
    }

    public 1Jx A0w(1PS r8) {
        Vln vln = this.A00;
        9Ae r6 = this.A01;
        boolean zA1Q = 18m.A1Q(r8, vln);
        C5077MgZ c5077MgZA00 = AbstractC4465MQq.A00(r8, vln.getString(46));
        if (c5077MgZA00 == null) {
            return null;
        }
        LG9 lg9 = new LG9(r8);
        Integer num = 0Rv.A00;
        lg9.A06 = num;
        lg9.A08 = zA1Q;
        lg9.A07 = num;
        ((AbstractC1816LGi) lg9).A02 = C4564MUp.A00;
        ((AbstractC1816LGi) lg9).A00 = c5077MgZA00;
        Object objOr = AbstractC1604L6x.A0S(vln, EnumC4149MDs.class, "", 53).or(EnumC4149MDs.A07);
        csz.A0a(objOr);
        ((AbstractC1816LGi) lg9).A01 = (EnumC4149MDs) objOr;
        lg9.A09 = vln.getBoolean(57, false);
        Uut uutA04 = Ssq.A04(vln, r6, vln.getBoolean(57, false) ? 61 : 62);
        ((AbstractC1816LGi) lg9).A03 = uutA04 == null ? null : ANR.A0T(C6610NOh.A03(uutA04, 96));
        String strD9y = vln.D9y(38, "");
        String strD9y2 = vln.D9y(38, "");
        lg9.A04 = strD9y;
        lg9.A05 = strD9y2;
        lg9.A08 = !vln.getBoolean(43, false);
        return lg9.A0D(CallerContext.A0A("NTFDSToggleIconButtonComponentSpec"));
    }

    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
