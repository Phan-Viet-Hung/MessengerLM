package X;

import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: renamed from: X.LgZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2663LgZ extends 1NX {
    public Vln A00;
    public 9Ae A01;

    public 1Jx render(2Gk r8) {
        Uut uutA04;
        1PS r3 = Fv3.A0N(r8);
        Vln vln = this.A00;
        C5077MgZ c5077MgZA00 = AbstractC4465MQq.A00(r3, vln.getString(49));
        if (c5077MgZA00 == null) {
            return null;
        }
        C1823LGp c1823LGp = new C1823LGp(r3);
        c1823LGp.A00 = c5077MgZA00;
        String strD9y = vln.D9y(55, "");
        csz.A0a(strD9y);
        EnumC4151MDu enumC4151MDuValueOf = EnumC4151MDu.valueOf(strD9y);
        if (enumC4151MDuValueOf == null) {
            ((AbstractC5347Mmr) c1823LGp).A00 = true;
            enumC4151MDuValueOf = null;
        }
        c1823LGp.A03 = enumC4151MDuValueOf;
        MI0 mi0 = (MI0) AbstractC1604L6x.A0S(vln, MI0.class, "", 58).or(MI0.A02);
        if (mi0 == null) {
            ((AbstractC5347Mmr) c1823LGp).A00 = true;
            mi0 = null;
        }
        c1823LGp.A02 = mi0;
        c1823LGp.A04 = (vln.getBoolean(44, false) || (uutA04 = Ssq.A04(vln, this.A01, 56)) == null) ? null : ANR.A0T(C6610NOh.A03(uutA04, 96));
        c1823LGp.A05 = vln.getString(38);
        c1823LGp.A07 = !vln.getBoolean(44, false);
        c1823LGp.A06 = vln.getString(50);
        return c1823LGp.A0D(CallerContext.A0A("NTFDSContainedIconButtonComponentSpec"));
    }
}
