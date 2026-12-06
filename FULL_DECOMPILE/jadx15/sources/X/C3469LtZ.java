package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LtZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3469LtZ extends 1NX {
    public final FbUserSession A00;
    public final NTN A01;
    public final InterfaceC6727NSv A02;
    public final OIb A03;
    public final MigColorScheme A04;
    public final Function1 A05;
    public final Function1 A06;
    public final Function1 A07;
    public final Function1 A08;
    public final Function1 A09;
    public final 9S6 A0A;
    public final Q9C A0B;
    public final Integer A0C;

    public C3469LtZ(9S6 r1, FbUserSession fbUserSession, NTN ntn, InterfaceC6727NSv interfaceC6727NSv, Q9C q9c, OIb oIb, MigColorScheme migColorScheme, Integer num, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5) {
        18m.A1B(migColorScheme, oIb, q9c);
        4HX.A1R(interfaceC6727NSv, ntn, fbUserSession, function1);
        csz.A0l(function2);
        csz.A0m(function3);
        this.A04 = migColorScheme;
        this.A03 = oIb;
        this.A0C = num;
        this.A0B = q9c;
        this.A02 = interfaceC6727NSv;
        this.A01 = ntn;
        this.A00 = fbUserSession;
        this.A09 = function1;
        this.A07 = function2;
        this.A06 = function3;
        this.A0A = r1;
        this.A05 = function4;
        this.A08 = function5;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0096  */
    public 1Jx render(2Gk r55) {
        boolean z;
        ImmutableList immutableListA00;
        csz.A0q(r55, 0);
        18w r9 = 18w.A00(99536);
        Q9C q9c = this.A0B;
        int iDLm = q9c.DLm();
        int iDLl = q9c.DLl();
        r55.A09(11971844, 0);
        try {
            0Li r3 = (0Li) 2Gp.A00(r55, new L7X(r55, iDLm, 19), new Object[]{Integer.valueOf(iDLm)});
            r55.A07();
            double dDoubleValue = ((Number) r3.first).doubleValue();
            double dDoubleValue2 = ((Number) r3.second).doubleValue();
            int iA00 = 001.A00(r3.third);
            r55.A09(11971845, 0);
            int iA03 = Fv8.A03(r55, new C6511NKk(r55, dDoubleValue, iDLl), new Object[]{Double.valueOf(dDoubleValue), Integer.valueOf(iDLl)});
            r55.A09(11971846, 0);
            62i r28 = AbstractC1601L6u.A0b(r55);
            r55.A09(11971847, 0);
            2np r40 = L75.A00(r55, 120);
            OIb oIb = this.A03;
            if (oIb.A04 && !oIb.A00.isEmpty()) {
                z = q9c.E0V();
            }
            ImmutableList immutableList = oIb.A00;
            if (immutableList.isEmpty() && q9c.E0V()) {
                ImmutableList.Builder builder = ImmutableList.builder();
                MigColorScheme migColorScheme = this.A04;
                Integer num = this.A0C;
                csz.A0q(migColorScheme, 1);
                builder.add(new Nmk(MC1.COMPOSE, (MontageBucketPreview) null, (MontageCard) null, migColorScheme, num, "", 0, false, false, false));
                if (oIb.A03) {
                    1L5 r2 = new 1L5(1, 4);
                    ArrayList arrayListA02 = 39B.A02(r2);
                    5dB it = r2.iterator();
                    while (it.hasNext()) {
                        it.A00();
                        arrayListA02.add(Nmk.A00(migColorScheme, num));
                    }
                    builder.addAll(arrayListA02);
                }
                immutableListA00 = builder.build();
            } else {
                C1638L8f c1638L8f = new C1638L8f(this.A01, immutableList, ImmutableList.of(), "");
                r9.get();
                FbUserSession fbUserSession = this.A00;
                MigColorScheme migColorScheme2 = this.A04;
                c1638L8f.A02.size();
                Integer num2 = this.A0C;
                immutableListA00 = C1639L8g.A00(fbUserSession, c1638L8f, migColorScheme2, num2, null, oIb.A05);
                if (z) {
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    builder2.addAll(immutableListA00);
                    builder2.add(Nmk.A00(migColorScheme2, num2));
                    immutableListA00 = builder2.build();
                    csz.A0p(immutableListA00);
                }
            }
            csz.A0p(immutableListA00);
            int size = immutableListA00.size();
            if (z) {
                size--;
            }
            boolean z2 = oIb.A01;
            r55.A09(11971848, 0);
            1X4 r46 = (1X4) 2Gp.A00(r55, C6565NMn.A00(this, 15, z2), new Object[]{this.A08, Boolean.valueOf(z2)});
            20X r7 = Fv3.A0R(r55);
            long jA04 = Fv3.A04(iA00);
            1Rt r10 = 2H1.A0C(2H1.A09(r7, jA04), jA04);
            1S9 r8 = Fv5.A0t();
            long jA0G = 2J6.A0G();
            1Rt r23 = 2QR.A06(2QR.A07(2H1.A0j(r10, r8, 1S9.A06(jA0G)), new NNI(r40, iA03, this, size, 0), 0.0f, 0.0f), L8W.A03(this, 79), 0.0f, 0.0f);
            9S6 r15 = this.A0A;
            8ej r19 = AbstractC1603L6w.A0R(r55, Fv7.A0x(iDLl), jA0G);
            C6640NPl c6640NPl = new C6640NPl(this, size);
            long jA07 = ANS.A07();
            6C6 r18 = 8et.A0U;
            1PS r4 = r55.A0D;
            04s r1 = r4.A03.A01;
            XTE xte = r1.A06;
            boolean z3 = r1.A0O;
            boolean z4 = r1.A0g;
            Integer num3 = 0Rv.A00;
            8ek r5 = Fv3.A0b(r4);
            8ek.A05(r5, QJb.A1a(immutableListA00), L8W.A03(this, 80), new C6622NOt(this, dDoubleValue, dDoubleValue2, size));
            return new 8er(r18, r19, (5yA) null, r15, (2Cj) null, r23, (2rI) null, (5pK) null, 9Pv.A06(r4, xte, AbstractC1601L6u.A03(r4, 1, jA07), z3, z4), r5.A01, r28, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num3, (List) null, (Function0) null, (Function0) null, r46, c6640NPl, true, true, true, true, false);
        } catch (Throwable th) {
            r55.A07();
            throw th;
        }
    }
}
