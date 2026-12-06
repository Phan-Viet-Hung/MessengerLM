package X;

import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: renamed from: X.Lq6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3254Lq6 extends 1NX {
    public static final CallerContext A02 = CallerContext.A0A("NTFDSButtonComponentSpec");
    public Vln A00;
    public 9Ae A01;

    public 1Jx render(2Gk r7) {
        1PS r4 = Fv3.A0N(r7);
        Vln vln = this.A00;
        C5077MgZ c5077MgZA00 = AbstractC4465MQq.A00(r4, vln.getString(49));
        String string = vln.getString(38);
        if (c5077MgZA00 == null || string == null) {
            return null;
        }
        LGH lgh = new LGH(r4);
        ((AbstractC1824LGq) lgh).A00 = c5077MgZA00;
        lgh.A0P(string);
        Object objOr = AbstractC1604L6x.A0S(vln, EnumC4149MDs.class, "", 54).or(EnumC4149MDs.A07);
        csz.A0a(objOr);
        ((AbstractC1824LGq) lgh).A02 = (EnumC4149MDs) objOr;
        Object objOr2 = AbstractC1604L6x.A0S(vln, EnumC4150MDt.class, "", 58).or(EnumC4150MDt.A04);
        csz.A0a(objOr2);
        ((AbstractC1824LGq) lgh).A03 = (EnumC4150MDt) objOr2;
        lgh.A08 = !vln.getBoolean(45, false);
        Uut uutA04 = Ssq.A04(vln, this.A01, 57);
        lgh.A06 = uutA04 == null ? null : ANR.A0T(C6610NOh.A03(uutA04, 96));
        return lgh.A0D(A02);
    }
}
