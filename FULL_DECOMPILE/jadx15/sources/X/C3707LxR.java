package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LxR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3707LxR extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A02;

    public C3707LxR() {
        super("FigNTCardHeaderComponent");
    }

    public 1Jx A0w(1PS r19) {
        FbUserSession fbUserSession = this.A00;
        Vln vln = this.A01;
        9Ae r1 = this.A02;
        Fv7.A1X(r19, fbUserSession, vln, r1);
        C3733Lxs c3733Lxs = new C3733Lxs();
        C2574Lex c2574Lex = new C2574Lex(c3733Lxs, r19, 0);
        c2574Lex.A03 = new String[]{"fbUserSession", "title"};
        BitSet bitSetA0y = Fv3.A0y(2);
        c2574Lex.A02 = bitSetA0y;
        c2574Lex.A00 = c3733Lxs;
        c2574Lex.A01 = r19;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3733Lxs.A07 = fbUserSession;
        bitSetA0y.set(0);
        Uut uutA04 = Ssq.A04(vln, r1, 53);
        Uut uutA05 = Ssq.A04(vln, r1, 53);
        String string = vln.getString(65);
        int i = vln.getInt(58, -1);
        String string2 = vln.getString(56);
        int i2 = 0;
        boolean z = vln.getBoolean(63, false);
        boolean z2 = vln.getBoolean(62, false);
        VjA vjAA05 = null;
        try {
            Vln vlnCIu = vln.CIu(55);
            if (vlnCIu != null) {
                vjAA05 = Ssq.A05(vlnCIu, r1);
            }
        } catch (Exception e) {
            UuL.A01(r1, e);
        }
        if (string2 != null && string2.length() != 0) {
            i2 = 1;
        } else if (vjAA05 != null) {
            i2 = 4;
        }
        c2574Lex.A00.A02 = vln.BI7(r1, 61, 71, Fv5.A01(1js.A1e, r19));
        try {
            Vln vlnCIu2 = vln.CIu(59);
            if (vlnCIu2 != null) {
                Ssq.A05(vlnCIu2, r1).FNS(new VFq(c2574Lex, r19, 0));
            }
        } catch (Exception e2) {
            UuL.A01(r1, e2);
        }
        if (string == null) {
            string = "";
        }
        C3733Lxs c3733Lxs2 = c2574Lex.A00;
        c3733Lxs2.A0A = string;
        c2574Lex.A02.set(1);
        c3733Lxs2.A00 = i2;
        c3733Lxs2.A09 = string2;
        c3733Lxs2.A01 = i;
        c3733Lxs2.A0C = z;
        c3733Lxs2.A0B = z2;
        c2574Lex.A00.A08 = uutA05 == null ? null : r19.A0C(C3707LxR.class, "FigNTCardHeaderComponent", new Object[]{uutA05}, 2036748691);
        if (vjAA05 != null) {
            vjAA05.FNS(new VFq(c2574Lex, r19, 1));
        }
        c2574Lex.A1I(uutA04 == null ? null : r19.A0C(C3707LxR.class, "FigNTCardHeaderComponent", new Object[]{uutA04}, -1351902487));
        3DF.A05(c2574Lex.A02, c2574Lex.A03, 2);
        c2574Lex.A0B();
        C3733Lxs c3733Lxs3 = c2574Lex.A00;
        csz.A0a(c3733Lxs3);
        return c3733Lxs3;
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    public Object A11(5nA r5, Object obj) {
        Uut uut;
        int i = r5.A01;
        if (i == -1351902487) {
            uut = (Uut) r5.A03[0];
            if (uut != null) {
                uut.A05();
                return null;
            }
        } else {
            if (i == -1048037474) {
                7Bs.A1G(r5, obj);
                return null;
            }
            if (i == 2036748691) {
                uut = (Uut) r5.A03[0];
                if (uut != null) {
                    uut.A05();
                    return null;
                }
            }
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
