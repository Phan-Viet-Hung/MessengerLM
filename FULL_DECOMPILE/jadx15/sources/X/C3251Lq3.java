package X;

import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: renamed from: X.Lq3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3251Lq3 extends 1NX {
    public static final CallerContext A02 = CallerContext.A0A("NTFDSActionTextButtonComponentSpec");
    public Vln A00;
    public 9Ae A01;

    public 1Jx render(2Gk r8) {
        Uut uutA04;
        2LP r2;
        csz.A0q(r8, 0);
        Vln vln = this.A00;
        String string = vln.getString(48);
        if (string == null || (uutA04 = Ssq.A04(vln, this.A01, 54)) == null || (r2 = ANR.A0T(C6610NOh.A03(uutA04, 96))) == null) {
            return null;
        }
        String string2 = vln.getString(38);
        LGC lgc = new LGC(r8.A0D);
        lgc.A05 = string;
        ((AbstractC1825LGr) lgc).A03 = r2;
        if (string2 != null) {
            string = string2;
        }
        lgc.A0W(string);
        lgc.A06 = !vln.getBoolean(43, false);
        MCZ mcz = (MCZ) AbstractC1604L6x.A0S(vln, MCZ.class, "LEVEL_2", 46).orNull();
        if (mcz != null) {
            ((AbstractC1825LGr) lgc).A00 = mcz;
        }
        EnumC4127MCw enumC4127MCw = (EnumC4127MCw) AbstractC1604L6x.A0S(vln, EnumC4127MCw.class, "TWO_LINES", 50).or(EnumC4127MCw.TWO_LINES);
        if (enumC4127MCw != null) {
            ((AbstractC1825LGr) lgc).A02 = enumC4127MCw;
        }
        return lgc.A0D(A02);
    }
}
