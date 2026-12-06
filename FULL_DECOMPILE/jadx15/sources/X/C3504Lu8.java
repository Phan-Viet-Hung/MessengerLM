package X;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.Lu8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3504Lu8 extends 1NX {
    public static final long A02;
    public static final long A03;
    public static final long A04;
    public static final long A05;
    public static final long A06;
    public static final long A07;
    public static final long A08;
    public static final long A09 = 2J6.A0d(64);
    public static final long A0A;
    public static final long A0B;
    public final EnumC4215MGl A00;
    public final emx A01;

    static {
        long jA0G = 2J6.A0G();
        A08 = jA0G;
        A0A = 2J6.A0d(9);
        A07 = 2J6.A0d(26);
        A06 = jA0G;
        A04 = 2J6.A0H();
        A03 = 2J6.A0d(13);
        A05 = 2J6.A08();
        long jA0E = 2J6.A0E();
        A0B = jA0E;
        A02 = jA0E;
    }

    public /* synthetic */ C3504Lu8(emx emxVar) {
        Object obj;
        Object next;
        String str;
        e1U e1u;
        Iterator it = EnumC4215MGl.A01.iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                str = ((EnumC4215MGl) next).value;
                e1u = emxVar.A0T;
            }
            csz.A0n(emxVar);
            this.A01 = emxVar;
            this.A00 = (EnumC4215MGl) obj;
        } while (!csz.areEqual(str, e1u != null ? e1u.A01.A00.A05 : null));
        obj = next;
        csz.A0n(emxVar);
        this.A01 = emxVar;
        this.A00 = (EnumC4215MGl) obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r35) throws 0Up {
        int iA01;
        long j;
        long j2;
        Integer numValueOf;
        csz.A0q(r35, 0);
        EnumC4215MGl enumC4215MGl = this.A00;
        if (enumC4215MGl == EnumC4215MGl.MASTERCARD) {
            iA01 = enumC4215MGl.A01();
            j = A07;
            j2 = A06;
            numValueOf = null;
        } else {
            iA01 = 2132541963;
            j = A04;
            j2 = A03;
            numValueOf = Integer.valueOf(C4850Mch.A00(this.A01.A0O, 1js.A1e));
        }
        2JS r24 = 2JS.A04;
        2JR r25 = 2JR.A06;
        20X r2 = 1Rt.A02;
        1Rt r19 = 2H1.A0a(r2, 1S9.A06(A0B), 1S9.A06(A02));
        ArrayList arrayListA0z = 001.A0z();
        emx emxVar = this.A01;
        1PS r6 = r35.A0D;
        arrayListA0z.add(C5329MmZ.A05(emxVar, r6, null, 2132541476, A09, A08));
        1Rt r8 = Fv6.A0L(r2, A05);
        ArrayList arrayListA0z2 = 001.A0z();
        C4850Mch c4850Mch = emxVar.A0O;
        long j3 = A0A;
        arrayListA0z2.add(C5329MmZ.A05(emxVar, r6, Integer.valueOf(C4850Mch.A00(c4850Mch, 1js.A29)), 2132476545, j3, j3));
        arrayListA0z.add(new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        arrayListA0z.add(C5329MmZ.A05(emxVar, r6, numValueOf, iA01, j, j2));
        return new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r24, r25, (5tT) null, (String) null, arrayListA0z, false);
    }
}
