package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDC implements InterfaceC6720NSo {
    /* JADX WARN: Code duplicated, block: B:10:0x001a A[PHI: r1 r5
      0x001a: PHI (r1v8 X.McT) = (r1v1 X.McT), (r1v9 X.McT) binds: [B:9:0x0018, B:7:0x0015] A[DONT_GENERATE, DONT_INLINE]
      0x001a: PHI (r5v6 java.lang.Integer) = (r5v0 java.lang.Integer), (r5v7 java.lang.Integer) binds: [B:9:0x0018, B:7:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x0025 A[PHI: r1 r4 r5
      0x0025: PHI (r1v2 X.McT) = (r1v7 X.McT), (r1v8 X.McT) binds: [B:13:0x0023, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r4v0 java.lang.Integer) = (r4v4 java.lang.Integer), (r4v5 java.lang.Integer) binds: [B:13:0x0023, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r5v1 java.lang.Integer) = (r5v5 java.lang.Integer), (r5v6 java.lang.Integer) binds: [B:13:0x0023, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x002d A[PHI: r1 r4 r5
      0x002d: PHI (r1v6 X.McT) = (r1v2 X.McT), (r1v2 X.McT), (r1v7 X.McT) binds: [B:15:0x0027, B:17:0x002b, B:13:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r4v3 java.lang.Integer) = (r4v0 java.lang.Integer), (r4v0 java.lang.Integer), (r4v4 java.lang.Integer) binds: [B:15:0x0027, B:17:0x002b, B:13:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r5v4 java.lang.Integer) = (r5v1 java.lang.Integer), (r5v1 java.lang.Integer), (r5v5 java.lang.Integer) binds: [B:15:0x0027, B:17:0x002b, B:13:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0033 A[PHI: r1 r3 r4 r5
      0x0033: PHI (r1v4 X.McT) = (r1v2 X.McT), (r1v6 X.McT) binds: [B:17:0x002b, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r3v2 X.4NT) = (r3v0 X.4NT), (r3v3 X.4NT) binds: [B:17:0x002b, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r4v2 java.lang.Integer) = (r4v0 java.lang.Integer), (r4v3 java.lang.Integer) binds: [B:17:0x002b, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r5v3 java.lang.Integer) = (r5v1 java.lang.Integer), (r5v4 java.lang.Integer) binds: [B:17:0x002b, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056 A[PHI: r3 r4 r5
      0x0056: PHI (r3v1 X.4NT) = (r3v2 X.4NT), (r3v3 X.4NT) binds: [B:21:0x0035, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0056: PHI (r4v1 java.lang.Integer) = (r4v2 java.lang.Integer), (r4v3 java.lang.Integer) binds: [B:21:0x0035, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0056: PHI (r5v2 java.lang.Integer) = (r5v3 java.lang.Integer), (r5v4 java.lang.Integer) binds: [B:21:0x0035, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0017 A[PHI: r1
      0x0017: PHI (r1v1 X.McT) = (r1v0 X.McT), (r1v9 X.McT) binds: [B:5:0x000c, B:7:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        Integer numValueOf;
        Integer numValueOf2;
        C6403NEb c6403NEb;
        4NT r3;
        1NX r2;
        int i;
        boolean zA1Z = ANS.A1Z(interfaceC6707NSb, interfaceC6721NSp);
        1NX r4 = null;
        if (interfaceC6721NSp instanceof iev) {
            iev ievVar = (iev) interfaceC6721NSp;
            C4837McT c4837McT2 = null;
            if (c4837McT != null) {
                c4837McT2 = c4837McT;
                int i2 = c4837McT.A00;
                numValueOf = Integer.valueOf(i2);
                if (i2 <= 0) {
                    numValueOf = null;
                    if (c4837McT2 != null) {
                        i = c4837McT2.A01;
                        numValueOf2 = Integer.valueOf(i);
                        if (i >= 0) {
                        }
                        if (c4837McT2.A0A == zA1Z) {
                            N6G n6g = ievVar.A00;
                            20X r0 = 1Rt.A02;
                            csz.A0n(n6g);
                            csz.A0f(r3);
                            C3030LmU c3030LmU = new C3030LmU();
                            c3030LmU.A02 = n6g;
                            c3030LmU.A01 = interfaceC6707NSb;
                            c3030LmU.A05 = r3;
                            c3030LmU.A00 = r0;
                            c3030LmU.A04 = numValueOf2;
                            c3030LmU.A03 = numValueOf;
                            r2 = c3030LmU;
                        } else {
                            N6G n6g2 = ievVar.A00;
                            20X r1 = 1Rt.A02;
                            csz.A0n(n6g2);
                            csz.A0f(r3);
                            C3031LmV c3031LmV = new C3031LmV();
                            c3031LmV.A02 = n6g2;
                            c3031LmV.A01 = interfaceC6707NSb;
                            c3031LmV.A05 = r3;
                            c3031LmV.A00 = r1;
                            c3031LmV.A04 = numValueOf2;
                            c3031LmV.A03 = numValueOf;
                            r2 = c3031LmV;
                        }
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r4 = r2;
                    }
                    r3 = 4NS.A0N();
                    if (c4837McT2 == null) {
                        N6G n6g3 = ievVar.A00;
                        20X r5 = 1Rt.A02;
                        csz.A0n(n6g3);
                        csz.A0f(r3);
                        C3031LmV c3031LmV2 = new C3031LmV();
                        c3031LmV2.A02 = n6g3;
                        c3031LmV2.A01 = interfaceC6707NSb;
                        c3031LmV2.A05 = r3;
                        c3031LmV2.A00 = r5;
                        c3031LmV2.A04 = numValueOf2;
                        c3031LmV2.A03 = numValueOf;
                        r2 = c3031LmV2;
                    } else if (c4837McT2.A0A == zA1Z) {
                        N6G n6g4 = ievVar.A00;
                        20X r6 = 1Rt.A02;
                        csz.A0n(n6g4);
                        csz.A0f(r3);
                        C3030LmU c3030LmU2 = new C3030LmU();
                        c3030LmU2.A02 = n6g4;
                        c3030LmU2.A01 = interfaceC6707NSb;
                        c3030LmU2.A05 = r3;
                        c3030LmU2.A00 = r6;
                        c3030LmU2.A04 = numValueOf2;
                        c3030LmU2.A03 = numValueOf;
                        r2 = c3030LmU2;
                    } else {
                        N6G n6g5 = ievVar.A00;
                        20X r7 = 1Rt.A02;
                        csz.A0n(n6g5);
                        csz.A0f(r3);
                        C3031LmV c3031LmV3 = new C3031LmV();
                        c3031LmV3.A02 = n6g5;
                        c3031LmV3.A01 = interfaceC6707NSb;
                        c3031LmV3.A05 = r3;
                        c3031LmV3.A00 = r7;
                        c3031LmV3.A04 = numValueOf2;
                        c3031LmV3.A03 = numValueOf;
                        r2 = c3031LmV3;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r4 = r2;
                } else {
                    i = c4837McT2.A01;
                    numValueOf2 = Integer.valueOf(i);
                    if (i >= 0) {
                    }
                    if (c4837McT2.A0A == zA1Z) {
                        N6G n6g6 = ievVar.A00;
                        20X r8 = 1Rt.A02;
                        csz.A0n(n6g6);
                        csz.A0f(r3);
                        C3030LmU c3030LmU3 = new C3030LmU();
                        c3030LmU3.A02 = n6g6;
                        c3030LmU3.A01 = interfaceC6707NSb;
                        c3030LmU3.A05 = r3;
                        c3030LmU3.A00 = r8;
                        c3030LmU3.A04 = numValueOf2;
                        c3030LmU3.A03 = numValueOf;
                        r2 = c3030LmU3;
                    } else {
                        N6G n6g7 = ievVar.A00;
                        20X r9 = 1Rt.A02;
                        csz.A0n(n6g7);
                        csz.A0f(r3);
                        C3031LmV c3031LmV4 = new C3031LmV();
                        c3031LmV4.A02 = n6g7;
                        c3031LmV4.A01 = interfaceC6707NSb;
                        c3031LmV4.A05 = r3;
                        c3031LmV4.A00 = r9;
                        c3031LmV4.A04 = numValueOf2;
                        c3031LmV4.A03 = numValueOf;
                        r2 = c3031LmV4;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r4 = r2;
                }
                c6403NEb = c4837McT2.A05;
                if (c6403NEb != null || (r3 = c6403NEb.A0V) == null) {
                    r3 = 4NS.A0N();
                    if (c4837McT2 == null) {
                        N6G n6g8 = ievVar.A00;
                        20X r10 = 1Rt.A02;
                        csz.A0n(n6g8);
                        csz.A0f(r3);
                        C3031LmV c3031LmV5 = new C3031LmV();
                        c3031LmV5.A02 = n6g8;
                        c3031LmV5.A01 = interfaceC6707NSb;
                        c3031LmV5.A05 = r3;
                        c3031LmV5.A00 = r10;
                        c3031LmV5.A04 = numValueOf2;
                        c3031LmV5.A03 = numValueOf;
                        r2 = c3031LmV5;
                    } else if (c4837McT2.A0A == zA1Z) {
                        N6G n6g9 = ievVar.A00;
                        20X r11 = 1Rt.A02;
                        csz.A0n(n6g9);
                        csz.A0f(r3);
                        C3030LmU c3030LmU4 = new C3030LmU();
                        c3030LmU4.A02 = n6g9;
                        c3030LmU4.A01 = interfaceC6707NSb;
                        c3030LmU4.A05 = r3;
                        c3030LmU4.A00 = r11;
                        c3030LmU4.A04 = numValueOf2;
                        c3030LmU4.A03 = numValueOf;
                        r2 = c3030LmU4;
                    } else {
                        N6G n6g10 = ievVar.A00;
                        20X r12 = 1Rt.A02;
                        csz.A0n(n6g10);
                        csz.A0f(r3);
                        C3031LmV c3031LmV6 = new C3031LmV();
                        c3031LmV6.A02 = n6g10;
                        c3031LmV6.A01 = interfaceC6707NSb;
                        c3031LmV6.A05 = r3;
                        c3031LmV6.A00 = r12;
                        c3031LmV6.A04 = numValueOf2;
                        c3031LmV6.A03 = numValueOf;
                        r2 = c3031LmV6;
                    }
                } else if (c4837McT2.A0A == zA1Z) {
                    N6G n6g11 = ievVar.A00;
                    20X r13 = 1Rt.A02;
                    csz.A0n(n6g11);
                    csz.A0f(r3);
                    C3030LmU c3030LmU5 = new C3030LmU();
                    c3030LmU5.A02 = n6g11;
                    c3030LmU5.A01 = interfaceC6707NSb;
                    c3030LmU5.A05 = r3;
                    c3030LmU5.A00 = r13;
                    c3030LmU5.A04 = numValueOf2;
                    c3030LmU5.A03 = numValueOf;
                    r2 = c3030LmU5;
                } else {
                    N6G n6g12 = ievVar.A00;
                    20X r14 = 1Rt.A02;
                    csz.A0n(n6g12);
                    csz.A0f(r3);
                    C3031LmV c3031LmV7 = new C3031LmV();
                    c3031LmV7.A02 = n6g12;
                    c3031LmV7.A01 = interfaceC6707NSb;
                    c3031LmV7.A05 = r3;
                    c3031LmV7.A00 = r14;
                    c3031LmV7.A04 = numValueOf2;
                    c3031LmV7.A03 = numValueOf;
                    r2 = c3031LmV7;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r4 = r2;
            } else {
                numValueOf = null;
                if (c4837McT2 != null) {
                    i = c4837McT2.A01;
                    numValueOf2 = Integer.valueOf(i);
                    if (i >= 0) {
                        c6403NEb = c4837McT2.A05;
                        if (c6403NEb != null) {
                        }
                        N6G n6g13 = ievVar.A00;
                        20X r15 = 1Rt.A02;
                        csz.A0n(n6g13);
                        csz.A0f(r3);
                        C3031LmV c3031LmV8 = new C3031LmV();
                        c3031LmV8.A02 = n6g13;
                        c3031LmV8.A01 = interfaceC6707NSb;
                        c3031LmV8.A05 = r3;
                        c3031LmV8.A00 = r15;
                        c3031LmV8.A04 = numValueOf2;
                        c3031LmV8.A03 = numValueOf;
                        r2 = c3031LmV8;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r4 = r2;
                    }
                    if (c4837McT2.A0A == zA1Z) {
                        N6G n6g14 = ievVar.A00;
                        20X r16 = 1Rt.A02;
                        csz.A0n(n6g14);
                        csz.A0f(r3);
                        C3030LmU c3030LmU6 = new C3030LmU();
                        c3030LmU6.A02 = n6g14;
                        c3030LmU6.A01 = interfaceC6707NSb;
                        c3030LmU6.A05 = r3;
                        c3030LmU6.A00 = r16;
                        c3030LmU6.A04 = numValueOf2;
                        c3030LmU6.A03 = numValueOf;
                        r2 = c3030LmU6;
                    } else {
                        N6G n6g15 = ievVar.A00;
                        20X r17 = 1Rt.A02;
                        csz.A0n(n6g15);
                        csz.A0f(r3);
                        C3031LmV c3031LmV9 = new C3031LmV();
                        c3031LmV9.A02 = n6g15;
                        c3031LmV9.A01 = interfaceC6707NSb;
                        c3031LmV9.A05 = r3;
                        c3031LmV9.A00 = r17;
                        c3031LmV9.A04 = numValueOf2;
                        c3031LmV9.A03 = numValueOf;
                        r2 = c3031LmV9;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r4 = r2;
                }
                r3 = 4NS.A0N();
                if (c4837McT2 == null) {
                    N6G n6g16 = ievVar.A00;
                    20X r18 = 1Rt.A02;
                    csz.A0n(n6g16);
                    csz.A0f(r3);
                    C3031LmV c3031LmV10 = new C3031LmV();
                    c3031LmV10.A02 = n6g16;
                    c3031LmV10.A01 = interfaceC6707NSb;
                    c3031LmV10.A05 = r3;
                    c3031LmV10.A00 = r18;
                    c3031LmV10.A04 = numValueOf2;
                    c3031LmV10.A03 = numValueOf;
                    r2 = c3031LmV10;
                } else if (c4837McT2.A0A == zA1Z) {
                    N6G n6g17 = ievVar.A00;
                    20X r19 = 1Rt.A02;
                    csz.A0n(n6g17);
                    csz.A0f(r3);
                    C3030LmU c3030LmU7 = new C3030LmU();
                    c3030LmU7.A02 = n6g17;
                    c3030LmU7.A01 = interfaceC6707NSb;
                    c3030LmU7.A05 = r3;
                    c3030LmU7.A00 = r19;
                    c3030LmU7.A04 = numValueOf2;
                    c3030LmU7.A03 = numValueOf;
                    r2 = c3030LmU7;
                } else {
                    N6G n6g18 = ievVar.A00;
                    20X r110 = 1Rt.A02;
                    csz.A0n(n6g18);
                    csz.A0f(r3);
                    C3031LmV c3031LmV11 = new C3031LmV();
                    c3031LmV11.A02 = n6g18;
                    c3031LmV11.A01 = interfaceC6707NSb;
                    c3031LmV11.A05 = r3;
                    c3031LmV11.A00 = r110;
                    c3031LmV11.A04 = numValueOf2;
                    c3031LmV11.A03 = numValueOf;
                    r2 = c3031LmV11;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r4 = r2;
            }
            numValueOf2 = null;
            if (c4837McT2 != null) {
                c6403NEb = c4837McT2.A05;
                if (c6403NEb != null) {
                    r3 = 4NS.A0N();
                    if (c4837McT2 == null) {
                        if (c4837McT2.A0A == zA1Z) {
                            N6G n6g19 = ievVar.A00;
                            20X r111 = 1Rt.A02;
                            csz.A0n(n6g19);
                            csz.A0f(r3);
                            C3030LmU c3030LmU8 = new C3030LmU();
                            c3030LmU8.A02 = n6g19;
                            c3030LmU8.A01 = interfaceC6707NSb;
                            c3030LmU8.A05 = r3;
                            c3030LmU8.A00 = r111;
                            c3030LmU8.A04 = numValueOf2;
                            c3030LmU8.A03 = numValueOf;
                            r2 = c3030LmU8;
                        }
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r4 = r2;
                } else {
                    r3 = 4NS.A0N();
                    if (c4837McT2 == null) {
                        if (c4837McT2.A0A == zA1Z) {
                            N6G n6g110 = ievVar.A00;
                            20X r112 = 1Rt.A02;
                            csz.A0n(n6g110);
                            csz.A0f(r3);
                            C3030LmU c3030LmU9 = new C3030LmU();
                            c3030LmU9.A02 = n6g110;
                            c3030LmU9.A01 = interfaceC6707NSb;
                            c3030LmU9.A05 = r3;
                            c3030LmU9.A00 = r112;
                            c3030LmU9.A04 = numValueOf2;
                            c3030LmU9.A03 = numValueOf;
                            r2 = c3030LmU9;
                        }
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r4 = r2;
                }
            } else {
                r3 = 4NS.A0N();
                if (c4837McT2 == null) {
                    if (c4837McT2.A0A == zA1Z) {
                        N6G n6g111 = ievVar.A00;
                        20X r113 = 1Rt.A02;
                        csz.A0n(n6g111);
                        csz.A0f(r3);
                        C3030LmU c3030LmU10 = new C3030LmU();
                        c3030LmU10.A02 = n6g111;
                        c3030LmU10.A01 = interfaceC6707NSb;
                        c3030LmU10.A05 = r3;
                        c3030LmU10.A00 = r113;
                        c3030LmU10.A04 = numValueOf2;
                        c3030LmU10.A03 = numValueOf;
                        r2 = c3030LmU10;
                    }
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r4 = r2;
            }
            N6G n6g112 = ievVar.A00;
            20X r114 = 1Rt.A02;
            csz.A0n(n6g112);
            csz.A0f(r3);
            C3031LmV c3031LmV12 = new C3031LmV();
            c3031LmV12.A02 = n6g112;
            c3031LmV12.A01 = interfaceC6707NSb;
            c3031LmV12.A05 = r3;
            c3031LmV12.A00 = r114;
            c3031LmV12.A04 = numValueOf2;
            c3031LmV12.A03 = numValueOf;
            r2 = c3031LmV12;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r4 = r2;
        }
        return r4;
    }
}
