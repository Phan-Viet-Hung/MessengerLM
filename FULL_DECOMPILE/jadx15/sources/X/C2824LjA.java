package X;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LjA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2824LjA extends 1NX {
    public InterfaceC6707NSb A00;
    public 7HQ A01;
    public LDZ A02;

    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:44:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:52:0x0244  */
    /* JADX WARN: Code duplicated, block: B:54:0x0248  */
    /* JADX WARN: Code duplicated, block: B:57:0x0253  */
    /* JADX WARN: Code duplicated, block: B:62:0x029c  */
    /* JADX WARN: Code duplicated, block: B:75:0x034a  */
    /* JADX WARN: Code duplicated, block: B:86:0x03ab  */
    public 1Jx render(2Gk r65) {
        boolean z;
        7HS r3;
        Application application;
        int i;
        EnumC4132MDb enumC4132MDb;
        EnumC4132MDb enumC4132MDb2;
        C4795Mbm c4795Mbm;
        String string;
        02y[] r1;
        int i2;
        CharSequence charSequenceA0Z;
        csz.A0q(r65, 0);
        LDZ ldz = this.A02;
        Integer num = ldz.A08;
        Integer num2 = 0Rv.A01;
        Drawable drawableA0E = null;
        numA0N = null;
        numA0N = null;
        numA0N = null;
        Integer numA0N = null;
        if (num == num2) {
            7HS r4 = ldz.A0C();
            EnumC4132MDb enumC4132MDb3 = ldz.A07;
            if (enumC4132MDb3 != EnumC4132MDb.MUSIC_ASSISTANT && enumC4132MDb3 != EnumC4132MDb.VOICE && enumC4132MDb3 != EnumC4132MDb.BIZ_VOICE_AGENT && enumC4132MDb3 != EnumC4132MDb.RESPONSE_CARD) {
                numA0N = AbstractC5346Mmq.A0N(r65, MGY.A2n, null);
            }
            drawableA0E = AbstractC5346Mmq.A0E(r65, r4, numA0N);
        }
        20X r7 = 1Rt.A02;
        long jA09 = 2J6.A09();
        1Rt r54 = 2H1.A0G(r7, 1S9.A06(jA09));
        ArrayList arrayListA0z = 001.A0z();
        if (!LDZ.A05(ldz)) {
            z = LDZ.A07(ldz) ? false : true;
        }
        if (z) {
            1Rt r2 = ANS.A0P(2QL.A04(LDZ.A02(r7, ldz)), 2J6.A0E());
            if (drawableA0E == null) {
                throw 001.A0P();
            }
            AbstractC1600L6t.A1L(drawableA0E, ImageView.ScaleType.CENTER_CROP, r2, arrayListA0z);
            String strA0D = ldz.A0D();
            MGV mgv = MGV.A0a;
            MGY mgy = MGY.A2d;
            long jA0d = 2J6.A0d(4);
            arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0c(r7, Fv5.A0n(), jA0d), 1QN.A01, null, 1RT.A03, mgy, mgv, new C4035M9g(jA0d, jA09), strA0D, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        }
        if (LDZ.A05(ldz)) {
            r3 = 7HS.A1b;
            application = ldz.A00;
            i = 2132029665;
        } else if (LDZ.A07(ldz)) {
            r3 = 7HS.A1b;
            application = ldz.A00;
            i = 2132029677;
        } else if (LDZ.A06(ldz)) {
            r3 = 7HS.A1b;
            application = ldz.A00;
            i = 2132029674;
        } else {
            r3 = 7HS.A0U;
            application = ldz.A00;
            i = 2132029638;
        }
        String string2 = application.getString(i);
        C2823Lj9 c2823Lj9 = new C2823Lj9();
        c2823Lj9.A00 = r3;
        c2823Lj9.A01 = string2;
        c2823Lj9.A02 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2823Lj9);
        Application application2 = ldz.A00;
        String string3 = application2.getString(2132029664);
        String string4 = application2.getString(2132029629);
        7HQ r10 = ldz.A03;
        List listAsList = Arrays.asList(02y.A00(string4, r10.A07), 02y.A00(application2.getString(2132029626), r10.A0A), 02y.A00(application2.getString(2132029628), r10.A06), 02y.A00(application2.getString(2132029625), r10.A05));
        if (LDZ.A09(ldz)) {
            csz.A0q(ldz.A02, 0);
            C3916M4g c3916M4g = C3916M4g.A00;
            if (18k.A1Y(1B2.A06(), 72341001750388450L)) {
                Application application3 = ldz.A00;
                string = application3.getString(2132029636);
                String string5 = application3.getString(2132029632);
                7HQ r5 = ldz.A03;
                r1 = 4HW.A1b(application3.getString(2132029624), r5.A00, 02y.A00(string5, r5.A08));
            } else {
                enumC4132MDb = ldz.A07;
                enumC4132MDb2 = EnumC4132MDb.RESPONSE_CARD;
                if (enumC4132MDb == enumC4132MDb2) {
                    csz.A0n(ldz.A02);
                }
                if (LDZ.A09(ldz) || !18k.A1Y(AbstractC1603L6w.A0T(ldz.A02), 72341001750257376L)) {
                    if (ldz.A07 == enumC4132MDb2) {
                        csz.A0n(ldz.A02);
                    }
                    if (LDZ.A09(ldz) || !18k.A1Y(AbstractC1603L6w.A0T(ldz.A02), 72341001750322913L)) {
                        if (ldz.A07 == enumC4132MDb2) {
                            csz.A0n(ldz.A02);
                        }
                        Application application4 = ldz.A00;
                        c4795Mbm = new C4795Mbm(null, null, application4.getString(2132029662), Collections.singletonList(02y.A00(application4.getString(2132029635), ldz.A03.A04)));
                    } else {
                        Application application5 = ldz.A00;
                        string = application5.getString(2132029631);
                        String string6 = application5.getString(2132029632);
                        7HQ r6 = ldz.A03;
                        r1 = 7Bs.A1b(application5.getString(2132029627), r6.A06, 02y.A00(string6, r6.A03), 02y.A00(application5.getString(2132029624), r6.A00));
                    }
                } else {
                    Application application6 = ldz.A00;
                    string = application6.getString(2132029630);
                    String string7 = application6.getString(2132029632);
                    7HQ r11 = ldz.A03;
                    r1 = new 02y[]{02y.A00(string7, r11.A02), 02y.A00(application6.getString(2132029624), r11.A00), 02y.A00(application6.getString(2132029626), r11.A0A), 02y.A00(application6.getString(2132029628), r11.A06), 02y.A00(application6.getString(2132029625), r11.A05)};
                }
            }
            c4795Mbm = new C4795Mbm(null, null, string, Arrays.asList(r1));
        } else {
            enumC4132MDb = ldz.A07;
            enumC4132MDb2 = EnumC4132MDb.RESPONSE_CARD;
            if (enumC4132MDb == enumC4132MDb2) {
                csz.A0n(ldz.A02);
            }
            if (LDZ.A09(ldz)) {
                if (ldz.A07 == enumC4132MDb2) {
                    csz.A0n(ldz.A02);
                }
                if (LDZ.A09(ldz)) {
                }
                if (ldz.A07 == enumC4132MDb2) {
                    csz.A0n(ldz.A02);
                }
                Application application7 = ldz.A00;
                c4795Mbm = new C4795Mbm(null, null, application7.getString(2132029662), Collections.singletonList(02y.A00(application7.getString(2132029635), ldz.A03.A04)));
            } else {
                if (ldz.A07 == enumC4132MDb2) {
                    csz.A0n(ldz.A02);
                }
                if (LDZ.A09(ldz)) {
                }
                if (ldz.A07 == enumC4132MDb2) {
                    csz.A0n(ldz.A02);
                }
                Application application8 = ldz.A00;
                c4795Mbm = new C4795Mbm(null, null, application8.getString(2132029662), Collections.singletonList(02y.A00(application8.getString(2132029635), ldz.A03.A04)));
            }
        }
        if (LDZ.A09(ldz)) {
            i2 = 15;
        } else {
            if (ldz.A07 == EnumC4132MDb.RESPONSE_CARD) {
                csz.A0n(ldz.A02);
            }
            if (LDZ.A07(ldz)) {
                i2 = 15;
            } else {
                long jA0d2 = 2J6.A0d(4);
                1Rt r44 = 2QL.A04(Fv6.A0Y(r7, Fv6.A0u(15), jA0d2));
                ArrayList arrayListA0z2 = 001.A0z();
                ArrayList arrayListA02 = 39B.A02(listAsList);
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    02y r12 = 18k.A1B(it);
                    arrayListA02.add(AbstractC5254Mkg.A00(r65, new C6603NOa(r65.A0D.A0B, C6609NOg.A01(r12, 9), this, (String) r12.second, 10)));
                }
                i2 = 15;
                CharSequence charSequenceA0Z2 = AbstractC1604L6x.A0Z(string3, arrayListA02);
                if (charSequenceA0Z2 == null) {
                    charSequenceA0Z2 = c4795Mbm.A02;
                }
                arrayListA0z2.add(new C3489Ltt(null, null, null, 1QN.A01, null, 1RT.A03, MGY.A2p, MGV.A0D, C4035M9g.A00(jA0d2), charSequenceA0Z2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                arrayListA0z.add(new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            }
        }
        if (!LDZ.A07(ldz)) {
            1Rt r45 = 2QL.A04(AbstractC1603L6w.A0M(r7, 2J6.A0d(i2), 2J6.A0G()));
            ArrayList arrayListA0z3 = 001.A0z();
            List list = c4795Mbm.A03;
            if (list != null) {
                String str = c4795Mbm.A02;
                ArrayList arrayListA03 = 39B.A02(list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    02y r13 = 18k.A1B(it2);
                    arrayListA03.add(AbstractC5254Mkg.A00(r65, new C6603NOa(r65.A0D.A0B, C6609NOg.A01(r13, 10), this, (String) r13.second, 10)));
                }
                charSequenceA0Z = AbstractC1604L6x.A0Z(str, arrayListA03);
                if (charSequenceA0Z == null) {
                    charSequenceA0Z = c4795Mbm.A02;
                }
            } else {
                charSequenceA0Z = c4795Mbm.A02;
            }
            arrayListA0z3.add(new C3489Ltt(null, null, null, 1QN.A01, null, 1RT.A03, MGY.A2p, MGV.A0D, C4035M9g.A00(2J6.A0d(4)), charSequenceA0Z, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        }
        long jA0G = 2J6.A0G();
        arrayListA0z.add(new C3485Ltp(AbstractC5321MmQ.A06(null, 1S9.A06(jA0G), 1S9.A06(jA0G), null, null, null, null), null, null, null, null, null, null, null, 2ZT.A0I(r65, 2132029639), num2, 0Rv.A0Y, num2, 4, 4, C6562NMk.A04(this, 88), true, false));
        return new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
