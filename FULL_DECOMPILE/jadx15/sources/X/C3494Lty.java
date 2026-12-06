package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lty, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3494Lty extends 1NX {
    public final int A00;
    public final long A01;
    public final long A02;
    public final emx A03;
    public final C2394LbH A04;
    public final C2394LbH A05;
    public final 1Jx A06;
    public final 2Qs A07;
    public final 1S9 A08;
    public final 1S9 A09;
    public final 1S9 A0A;
    public final Integer A0B;
    public final Integer A0C;
    public final Integer A0D;
    public final String A0E;
    public final Function1 A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final int A0J;
    public final Integer A0K;
    public final Integer A0L;
    public final Integer A0M;
    public final Function0 A0N;
    public final Function0 A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;

    public C3494Lty(emx emxVar, C2394LbH c2394LbH, C2394LbH c2394LbH2, 1Jx r6, 2Qs r7, 1S9 r8, 1S9 r9, 1S9 r10, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, Function0 function0, Function0 function1, Function1 function2, int i, int i2, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        csz.A0n(emxVar);
        csz.A0m(function0);
        this.A03 = emxVar;
        this.A00 = i;
        this.A0B = num;
        this.A0E = str;
        this.A07 = r7;
        this.A04 = c2394LbH;
        this.A05 = c2394LbH2;
        this.A0J = i2;
        this.A0N = function0;
        this.A0L = num2;
        this.A0O = function1;
        this.A0M = num3;
        this.A0S = z;
        this.A0P = z2;
        this.A0R = z3;
        this.A0Q = z4;
        this.A0K = num4;
        this.A06 = r6;
        this.A0A = r8;
        this.A0D = num5;
        this.A09 = r9;
        this.A08 = r10;
        this.A01 = j;
        this.A02 = j2;
        this.A0C = num6;
        this.A0H = z5;
        this.A0G = z6;
        this.A0I = z7;
        this.A0F = function2;
    }

    public 1Jx render(2Gk r38) {
        csz.A0q(r38, 0);
        r38.A09(1073767828, 0);
        try {
            5O7 r1 = 66C.A00(r38);
            r38.A07();
            4zV r7 = 5O7.A00(r1, 0);
            4zV r2 = 5O7.A00(r1, 1);
            4zV r3 = 5O7.A00(r1, 2);
            20X r12 = 1Rt.A02;
            1Rt r27 = 20Y.A0c(r12, true);
            ArrayList arrayListA0z = 001.A0z();
            NPT nptA01 = NPT.A01(3);
            L89 l89A00 = L89.A00(r7, this, r2, 0);
            long jA07 = ANS.A07();
            arrayListA0z.add(AbstractC5327MmX.A07(r38, r12, l89A00, nptA01, null, jA07, jA07, false, false, false, false));
            if (!this.A0H) {
                Float fA0i = ANR.A0i();
                1Rt r17 = 2Jv.A00(r3, 2QL.A0Q(r12, (1S9) null, fA0i, fA0i, (Float) null));
                ArrayList arrayListA0z2 = 001.A0z();
                emx emxVar = this.A03;
                int i = this.A0J;
                Function0 function0 = this.A0N;
                Integer num = this.A0L;
                Function0 function1 = this.A0O;
                Integer num2 = this.A0M;
                boolean z = this.A0P;
                boolean z2 = this.A0R;
                boolean z3 = this.A0Q;
                Integer num3 = this.A0K;
                csz.A0q(emxVar, 0);
                csz.A0q(function0, 2);
                C3115Lnr c3115Lnr = new C3115Lnr();
                c3115Lnr.A01 = emxVar;
                c3115Lnr.A00 = i;
                c3115Lnr.A05 = function0;
                c3115Lnr.A03 = num;
                c3115Lnr.A06 = function1;
                c3115Lnr.A04 = num2;
                c3115Lnr.A07 = z;
                c3115Lnr.A09 = z2;
                c3115Lnr.A08 = z3;
                c3115Lnr.A02 = num3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3115Lnr);
                if (this.A0S) {
                    C2607Lfe c2607Lfe = new C2607Lfe();
                    c2607Lfe.A00 = emxVar;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c2607Lfe);
                }
                arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            }
            return new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r38.A07();
            throw th;
        }
    }
}
