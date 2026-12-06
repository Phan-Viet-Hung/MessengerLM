package X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3436Lt2 extends 1NX {
    public static final long A09;
    public static final long A0A;
    public static final C5135MhZ A0B;
    public InterfaceC6707NSb A00;
    public Hq8 A01;
    public C6403NEb A02;
    public MGV A03;
    public String A04;
    public NEU A05;
    public C5309Mm7 A06;
    public NTK A07;
    public boolean A08;

    static {
        long jA0T = 2J6.A0T();
        A0A = jA0T;
        A09 = jA0T;
        A0B = C5135MhZ.A00();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016e  */
    /* JADX WARN: Code duplicated, block: B:106:0x017f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x0181  */
    /* JADX WARN: Code duplicated, block: B:109:0x0187 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x0189  */
    /* JADX WARN: Code duplicated, block: B:112:0x018d A[DONT_INVERT, PHI: r29
      0x018d: PHI (r29v7 java.lang.String) = (r29v2 java.lang.String), (r29v1 java.lang.String) binds: [B:111:0x018b, B:109:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:113:0x018f A[PHI: r29
      0x018f: PHI (r29v6 java.lang.String) = (r29v2 java.lang.String), (r29v7 java.lang.String) binds: [B:111:0x018b, B:112:0x018d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:115:0x0193 A[DONT_INVERT, PHI: r24 r29
      0x0193: PHI (r24v2 X.QJa) = (r24v8 X.QJa), (r24v1 X.QJa) binds: [B:114:0x0191, B:112:0x018d] A[DONT_GENERATE, DONT_INLINE]
      0x0193: PHI (r29v3 java.lang.String) = (r29v6 java.lang.String), (r29v7 java.lang.String) binds: [B:114:0x0191, B:112:0x018d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x0195 A[PHI: r24 r29
      0x0195: PHI (r24v7 X.QJa) = (r24v2 X.QJa), (r24v8 X.QJa) binds: [B:115:0x0193, B:114:0x0191] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r29v5 java.lang.String) = (r29v3 java.lang.String), (r29v6 java.lang.String) binds: [B:115:0x0193, B:114:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x0199  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:126:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e0 A[PHI: r8 r14
      0x01e0: PHI (r8v13 float) = (r8v8 float), (r8v14 float) binds: [B:135:0x0212, B:129:0x01d4] A[DONT_GENERATE, DONT_INLINE]
      0x01e0: PHI (r14v15 float) = (r14v12 float), (r14v16 float) binds: [B:135:0x0212, B:129:0x01d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:132:0x01e7 A[PHI: r8 r14
      0x01e7: PHI (r8v12 float) = (r8v8 float), (r8v13 float) binds: [B:135:0x0212, B:131:0x01e5] A[DONT_GENERATE, DONT_INLINE]
      0x01e7: PHI (r14v14 float) = (r14v12 float), (r14v15 float) binds: [B:135:0x0212, B:131:0x01e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:134:0x0210  */
    /* JADX WARN: Code duplicated, block: B:137:0x0215  */
    /* JADX WARN: Code duplicated, block: B:139:0x021b  */
    /* JADX WARN: Code duplicated, block: B:141:0x0221 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x02c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:163:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:164:0x02cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:169:0x02d6 A[PHI: r17
      0x02d6: PHI (r17v1 float) = (r17v0 float), (r17v11 float), (r17v11 float) binds: [B:162:0x02c8, B:166:0x02d0, B:168:0x02d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:172:0x031f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0326 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:177:0x032b  */
    /* JADX WARN: Code duplicated, block: B:179:0x032e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x0330  */
    /* JADX WARN: Code duplicated, block: B:182:0x0333 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x0340 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x037f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:192:0x0384  */
    /* JADX WARN: Code duplicated, block: B:195:0x0389 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:198:0x038f  */
    /* JADX WARN: Code duplicated, block: B:19:0x003f A[EDGE_INSN: B:19:0x003f->B:20:0x0041 BREAK  A[LOOP:0: B:28:0x0058->B:294:?]] */
    /* JADX WARN: Code duplicated, block: B:200:0x0397  */
    /* JADX WARN: Code duplicated, block: B:202:0x039d A[DONT_INVERT, PHI: r22
      0x039d: PHI (r22v1 int) = (r22v0 int), (r22v4 int), (r22v4 int) binds: [B:197:0x038d, B:199:0x0395, B:201:0x039b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:203:0x039f  */
    /* JADX WARN: Code duplicated, block: B:206:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:209:0x03bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:211:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:213:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:217:0x041d  */
    /* JADX WARN: Code duplicated, block: B:219:0x0425  */
    /* JADX WARN: Code duplicated, block: B:223:0x0456 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:242:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:244:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:246:0x0500  */
    /* JADX WARN: Code duplicated, block: B:248:0x0504  */
    /* JADX WARN: Code duplicated, block: B:249:0x0508  */
    /* JADX WARN: Code duplicated, block: B:250:0x050b  */
    /* JADX WARN: Code duplicated, block: B:251:0x050f  */
    /* JADX WARN: Code duplicated, block: B:252:0x0512  */
    /* JADX WARN: Code duplicated, block: B:255:0x051a  */
    /* JADX WARN: Code duplicated, block: B:257:0x051e  */
    /* JADX WARN: Code duplicated, block: B:259:0x052d  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:260:0x0530  */
    /* JADX WARN: Code duplicated, block: B:261:0x0534  */
    /* JADX WARN: Code duplicated, block: B:263:0x053b  */
    /* JADX WARN: Code duplicated, block: B:279:0x05d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:280:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:282:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:284:0x0616  */
    /* JADX WARN: Code duplicated, block: B:286:0x062c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:313:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bd A[PHI: r30
      0x00bd: PHI (r30v3 boolean) = (r30v0 boolean), (r30v4 boolean) binds: [B:46:0x00bb, B:44:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    /* JADX WARN: Code duplicated, block: B:80:0x012d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0131  */
    /* JADX WARN: Code duplicated, block: B:96:0x0166  */
    /* JADX WARN: Instruction removed from duplicated block: B:167:0x02d2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:242:0x04f1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:255:0x051a, please report this as an issue */
    public 1Jx render(2Gk r60) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        Drawable drawableA00;
        1Rt r23;
        1Rt r7;
        2JV r8;
        MGV mgv;
        float f;
        2JV c3489Ltt;
        M90 m90A0L;
        2JV c3247Lpz;
        boolean z10;
        String str;
        int i;
        1Jx c3489Ltt2;
        1Jx c3247Lpz2;
        int i2;
        boolean z11;
        InterfaceC6707NSb interfaceC6707NSb;
        int i3;
        1Rt r36;
        ArrayList arrayListA0z;
        long jA09;
        java.util.Map mapA0N;
        2JS r14;
        2JV r3;
        2JR r20;
        1S9 r15;
        Function0 function0;
        List list;
        Object next;
        float fA03;
        float fA04;
        float f2;
        ArrayList arrayListA0z2;
        String str2;
        List list2;
        Object next2;
        List list3;
        String str3 = null;
        QJa qJa = null;
        QJa qJa2 = null;
        String strA0o = null;
        csz.A0q(r60, 0);
        C6403NEb c6403NEb = this.A02;
        if (c6403NEb != null) {
            z = c6403NEb.A1Q;
        }
        NEU neu = this.A05;
        if (neu != null && this.A00 != null && c6403NEb != null && !z && c6403NEb.A0u) {
            List list4 = neu.A01;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                Iterator it = list4.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    if (!((MPG) it.next()).A02.isEmpty()) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
        } else {
            z2 = false;
            break;
        }
        boolean z12 = this.A08;
        if (z12 && !z) {
            z3 = c6403NEb != null;
        }
        r60.A09(-1119417638, 0);
        try {
            C6565NMn.A01(r60, this, new Object[]{neu, Boolean.valueOf(z3), c6403NEb}, 51, z3);
            r60.A07();
            r60.A09(-1119417637, 0);
            float f3 = 1.0f;
            Float fValueOf = Float.valueOf(1.0f);
            1PX r32 = Fv4.A0K(r60, fValueOf);
            r60.A09(-1119417636, 0);
            1PX r31 = Fv4.A0K(r60, fValueOf);
            r60.A09(-1119417635, 0);
            1PX r16 = Fv4.A0K(r60, fValueOf);
            r60.A09(-1119417634, 0);
            1PX r4 = Fv4.A0K(r60, fValueOf);
            if (c6403NEb == null) {
                z4 = false;
                if (c6403NEb != null) {
                    z5 = true;
                    if (!c6403NEb.A19) {
                    }
                }
                if (z4) {
                    z6 = false;
                    z7 = false;
                } else {
                    z6 = false;
                    z7 = false;
                }
                if (!z2) {
                    z8 = false;
                    z9 = false;
                } else {
                    z8 = false;
                    z9 = false;
                }
                if (z6) {
                    strA0o = this.A04;
                } else {
                    strA0o = this.A04;
                }
                if (!z) {
                    str3 = null;
                    if (!z6) {
                        if (qJa2 == null) {
                            if (qJa == null) {
                            }
                        }
                        if (z7) {
                        }
                        r60.A09(-1119417633, 0);
                        drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                        if (z7) {
                            if (c6403NEb == null) {
                                fA03 = 0.0f;
                                fA04 = 0.0f;
                                if (c6403NEb == null) {
                                    f2 = fA04;
                                    if (!c6403NEb.A0m) {
                                    }
                                }
                                r7 = 1Rt.A02;
                                r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                            } else {
                                fA03 = 0.0f;
                                fA04 = 0.0f;
                                if (c6403NEb == null) {
                                    f2 = fA04;
                                    if (!c6403NEb.A0m) {
                                    }
                                }
                                r7 = 1Rt.A02;
                                r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                            }
                            f2 = 0.0f;
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        } else {
                            r23 = 1Rt.A02;
                            r7 = r23;
                        }
                        if (c6403NEb != null) {
                            function0 = c6403NEb.A0Z;
                            String str4 = c6403NEb.A0P;
                            if (function0 != null) {
                                r8 = null;
                            } else {
                                r8 = null;
                            }
                        } else {
                            r8 = null;
                        }
                        if (z7) {
                            mgv = this.A03;
                        } else if (z5) {
                            mgv = MGV.A0l;
                        } else {
                            mgv = MGV.A09;
                        }
                        MGY mgy = MGY.A0z;
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        if (str3 != null) {
                            if (z3) {
                                f3 = 0.0f;
                            }
                            if (z9) {
                                if (z3) {
                                }
                            }
                        }
                        1Rt r39 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                        1QN r40 = 1QN.A07;
                        1RT r42 = 1RT.A03;
                        GqK gqK = GqK.A00;
                        c3489Ltt = new C3489Ltt(truncateAt, null, r39, r40, null, r42, mgy, mgv, gqK, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                        m90A0L = AbstractC5346Mmq.A0L(r60);
                        if (z3) {
                            c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                        } else {
                            c3247Lpz = c3489Ltt;
                        }
                        if (z5) {
                        }
                        if (str3 == null) {
                            if (z10) {
                                str = "";
                            } else {
                                c3489Ltt2 = null;
                            }
                            if (z5) {
                                c3247Lpz2 = c3489Ltt2;
                            } else {
                                c3247Lpz2 = c3489Ltt2;
                            }
                            if (z7) {
                                i2 = 4;
                            } else {
                                i2 = 4;
                            }
                            if (!z5) {
                            }
                            interfaceC6707NSb = this.A00;
                            if (z11) {
                                qJa2 = QJa.A00;
                                if (!z11) {
                                    qJa = qJa2;
                                }
                            } else {
                                qJa2 = QJa.A00;
                                if (!z11) {
                                    qJa = qJa2;
                                }
                            }
                            i3 = 8;
                            if (c3489Ltt2 == null) {
                                i3 = 4;
                                if (qJa2.isEmpty()) {
                                    if (z7) {
                                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                    } else {
                                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                    }
                                    arrayListA0z = 001.A0z();
                                    if (z7) {
                                        arrayListA0z.add(new C3672Lws());
                                    }
                                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                    if (!qJa2.isEmpty()) {
                                        if (c6403NEb != null) {
                                            mapA0N = 4NS.A0N();
                                        } else {
                                            mapA0N = 4NS.A0N();
                                        }
                                        1Rt r21 = 2H1.A0N(r7, Fv7.A0x(i3));
                                        long jA0d = 2J6.A0d(i2);
                                        MGY mgy2 = MGY.A0N;
                                        C5135MhZ c5135MhZ = A0B;
                                        float fMax = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                        L95 l95 = new L95(33, interfaceC6707NSb, r60, this);
                                        csz.A0j(mapA0N);
                                        C3089LnR c3089LnR = new C3089LnR();
                                        c3089LnR.A05 = qJa2;
                                        c3089LnR.A02 = r21;
                                        c3089LnR.A01 = jA0d;
                                        c3089LnR.A04 = mgy2;
                                        c3089LnR.A03 = c5135MhZ;
                                        c3089LnR.A00 = fMax;
                                        c3089LnR.A06 = mapA0N;
                                        c3089LnR.A07 = l95;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0z.add(c3089LnR);
                                    }
                                    if (!qJa.isEmpty()) {
                                        long j = C3299Lqp.A03;
                                        if (qJa2.isEmpty()) {
                                            jA09 = Fv3.A04(i3);
                                        } else {
                                            jA09 = 2J6.A09();
                                        }
                                        1Rt r13 = ANS.A0P(r7, jA09);
                                        C3299Lqp c3299Lqp = new C3299Lqp();
                                        c3299Lqp.A02 = qJa;
                                        c3299Lqp.A01 = c6403NEb;
                                        c3299Lqp.A00 = r13;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0z.add(c3299Lqp);
                                    }
                                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                                } else {
                                    if (z7) {
                                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                    } else {
                                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                    }
                                    arrayListA0z = 001.A0z();
                                    if (z7) {
                                        arrayListA0z.add(new C3672Lws());
                                    }
                                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                    if (!qJa2.isEmpty()) {
                                        if (c6403NEb != null) {
                                            mapA0N = 4NS.A0N();
                                        } else {
                                            mapA0N = 4NS.A0N();
                                        }
                                        1Rt r22 = 2H1.A0N(r7, Fv7.A0x(i3));
                                        long jA0d2 = 2J6.A0d(i2);
                                        MGY mgy3 = MGY.A0N;
                                        C5135MhZ c5135MhZ2 = A0B;
                                        float fMax2 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                        L95 l96 = new L95(33, interfaceC6707NSb, r60, this);
                                        csz.A0j(mapA0N);
                                        C3089LnR c3089LnR2 = new C3089LnR();
                                        c3089LnR2.A05 = qJa2;
                                        c3089LnR2.A02 = r22;
                                        c3089LnR2.A01 = jA0d2;
                                        c3089LnR2.A04 = mgy3;
                                        c3089LnR2.A03 = c5135MhZ2;
                                        c3089LnR2.A00 = fMax2;
                                        c3089LnR2.A06 = mapA0N;
                                        c3089LnR2.A07 = l96;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0z.add(c3089LnR2);
                                    }
                                    if (!qJa.isEmpty()) {
                                        long j2 = C3299Lqp.A03;
                                        if (qJa2.isEmpty()) {
                                            jA09 = Fv3.A04(i3);
                                        } else {
                                            jA09 = 2J6.A09();
                                        }
                                        1Rt r17 = ANS.A0P(r7, jA09);
                                        C3299Lqp c3299Lqp2 = new C3299Lqp();
                                        c3299Lqp2.A02 = qJa;
                                        c3299Lqp2.A01 = c6403NEb;
                                        c3299Lqp2.A00 = r17;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0z.add(c3299Lqp2);
                                    }
                                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                                }
                            } else {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r24 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d3 = 2J6.A0d(i2);
                                    MGY mgy4 = MGY.A0N;
                                    C5135MhZ c5135MhZ3 = A0B;
                                    float fMax3 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l97 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR3 = new C3089LnR();
                                    c3089LnR3.A05 = qJa2;
                                    c3089LnR3.A02 = r24;
                                    c3089LnR3.A01 = jA0d3;
                                    c3089LnR3.A04 = mgy4;
                                    c3089LnR3.A03 = c5135MhZ3;
                                    c3089LnR3.A00 = fMax3;
                                    c3089LnR3.A06 = mapA0N;
                                    c3089LnR3.A07 = l97;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR3);
                                }
                                if (!qJa.isEmpty()) {
                                    long j3 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r18 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp3 = new C3299Lqp();
                                    c3299Lqp3.A02 = qJa;
                                    c3299Lqp3.A01 = c6403NEb;
                                    c3299Lqp3.A00 = r18;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp3);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            }
                            if (z2) {
                            }
                            if (r8 == null) {
                                if (z7) {
                                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                                }
                                return c3247Lpz;
                            }
                            r14 = 2JS.A04;
                            2JR r19 = 2JR.A08;
                            1S9 r10 = 1S9.A06(A09);
                            1Rt r9 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                            ArrayList arrayListA0w = 18l.A0w(c3247Lpz);
                            arrayListA0w.add(r8);
                            r3 = new 2JV(r9, r10, (1S9) null, (1S9) null, (2JS) null, r14, r19, (5tT) null, (String) null, arrayListA0w, false);
                            if (z7) {
                                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                            }
                            return r3;
                        }
                        str = str3;
                        MGV mgv2 = MGV.A05;
                        MGY mgy5 = MGY.A2p;
                        if (z5) {
                            if (z7) {
                            }
                        }
                        c3489Ltt2 = new C3489Ltt(truncateAt, null, null, r40, null, r42, mgy5, mgv2, gqK, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                        if (z5) {
                            c3247Lpz2 = c3489Ltt2;
                        } else {
                            c3247Lpz2 = c3489Ltt2;
                        }
                        if (z7) {
                            i2 = 4;
                        } else {
                            i2 = 4;
                        }
                        if (!z5) {
                        }
                        interfaceC6707NSb = this.A00;
                        if (z11) {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        } else {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (qJa2.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r25 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d4 = 2J6.A0d(i2);
                                    MGY mgy6 = MGY.A0N;
                                    C5135MhZ c5135MhZ4 = A0B;
                                    float fMax4 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l98 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR4 = new C3089LnR();
                                    c3089LnR4.A05 = qJa2;
                                    c3089LnR4.A02 = r25;
                                    c3089LnR4.A01 = jA0d4;
                                    c3089LnR4.A04 = mgy6;
                                    c3089LnR4.A03 = c5135MhZ4;
                                    c3089LnR4.A00 = fMax4;
                                    c3089LnR4.A06 = mapA0N;
                                    c3089LnR4.A07 = l98;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR4);
                                }
                                if (!qJa.isEmpty()) {
                                    long j4 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r110 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp4 = new C3299Lqp();
                                    c3299Lqp4.A02 = qJa;
                                    c3299Lqp4.A01 = c6403NEb;
                                    c3299Lqp4.A00 = r110;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp4);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            } else {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r26 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d5 = 2J6.A0d(i2);
                                    MGY mgy7 = MGY.A0N;
                                    C5135MhZ c5135MhZ5 = A0B;
                                    float fMax5 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l99 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR5 = new C3089LnR();
                                    c3089LnR5.A05 = qJa2;
                                    c3089LnR5.A02 = r26;
                                    c3089LnR5.A01 = jA0d5;
                                    c3089LnR5.A04 = mgy7;
                                    c3089LnR5.A03 = c5135MhZ5;
                                    c3089LnR5.A00 = fMax5;
                                    c3089LnR5.A06 = mapA0N;
                                    c3089LnR5.A07 = l99;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR5);
                                }
                                if (!qJa.isEmpty()) {
                                    long j5 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r111 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp5 = new C3299Lqp();
                                    c3299Lqp5.A02 = qJa;
                                    c3299Lqp5.A01 = c6403NEb;
                                    c3299Lqp5.A00 = r111;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp5);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            }
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r27 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d6 = 2J6.A0d(i2);
                                MGY mgy8 = MGY.A0N;
                                C5135MhZ c5135MhZ6 = A0B;
                                float fMax6 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l910 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR6 = new C3089LnR();
                                c3089LnR6.A05 = qJa2;
                                c3089LnR6.A02 = r27;
                                c3089LnR6.A01 = jA0d6;
                                c3089LnR6.A04 = mgy8;
                                c3089LnR6.A03 = c5135MhZ6;
                                c3089LnR6.A00 = fMax6;
                                c3089LnR6.A06 = mapA0N;
                                c3089LnR6.A07 = l910;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR6);
                            }
                            if (!qJa.isEmpty()) {
                                long j6 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r112 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp6 = new C3299Lqp();
                                c3299Lqp6.A02 = qJa;
                                c3299Lqp6.A01 = c6403NEb;
                                c3299Lqp6.A00 = r112;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp6);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r14 = 2JS.A04;
                        2JR r113 = 2JR.A08;
                        1S9 r11 = 1S9.A06(A09);
                        1Rt r12 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w2 = 18l.A0w(c3247Lpz);
                        arrayListA0w2.add(r8);
                        r3 = new 2JV(r12, r11, (1S9) null, (1S9) null, (2JS) null, r14, r113, (5tT) null, (String) null, arrayListA0w2, false);
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                        }
                        return r3;
                    }
                    qJa = QJa.A00;
                    if (z7) {
                    }
                    r60.A09(-1119417633, 0);
                    drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                    if (z7) {
                        if (c6403NEb == null) {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        } else {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        }
                        f2 = 0.0f;
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        r23 = 1Rt.A02;
                        r7 = r23;
                    }
                    if (c6403NEb != null) {
                        function0 = c6403NEb.A0Z;
                        String str5 = c6403NEb.A0P;
                        if (function0 != null) {
                            r8 = null;
                        } else {
                            r8 = null;
                        }
                    } else {
                        r8 = null;
                    }
                    if (z7) {
                        mgv = this.A03;
                    } else if (z5) {
                        mgv = MGV.A0l;
                    } else {
                        mgv = MGV.A09;
                    }
                    MGY mgy9 = MGY.A0z;
                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                    if (str3 != null) {
                        if (z3) {
                            f3 = 0.0f;
                        }
                        if (z9) {
                            if (z3) {
                            }
                        }
                    }
                    1Rt r310 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                    1QN r41 = 1QN.A07;
                    1RT r43 = 1RT.A03;
                    GqK gqK2 = GqK.A00;
                    c3489Ltt = new C3489Ltt(truncateAt2, null, r310, r41, null, r43, mgy9, mgv, gqK2, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                    m90A0L = AbstractC5346Mmq.A0L(r60);
                    if (z3) {
                        c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                    } else {
                        c3247Lpz = c3489Ltt;
                    }
                    if (z5) {
                    }
                    if (str3 == null) {
                        if (z10) {
                            c3489Ltt2 = null;
                        } else {
                            str = "";
                        }
                        if (z5) {
                            c3247Lpz2 = c3489Ltt2;
                        } else {
                            c3247Lpz2 = c3489Ltt2;
                        }
                        if (z7) {
                            i2 = 4;
                        } else {
                            i2 = 4;
                        }
                        if (!z5) {
                        }
                        interfaceC6707NSb = this.A00;
                        if (z11) {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        } else {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (qJa2.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r28 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d7 = 2J6.A0d(i2);
                                    MGY mgy10 = MGY.A0N;
                                    C5135MhZ c5135MhZ7 = A0B;
                                    float fMax7 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l911 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR7 = new C3089LnR();
                                    c3089LnR7.A05 = qJa2;
                                    c3089LnR7.A02 = r28;
                                    c3089LnR7.A01 = jA0d7;
                                    c3089LnR7.A04 = mgy10;
                                    c3089LnR7.A03 = c5135MhZ7;
                                    c3089LnR7.A00 = fMax7;
                                    c3089LnR7.A06 = mapA0N;
                                    c3089LnR7.A07 = l911;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR7);
                                }
                                if (!qJa.isEmpty()) {
                                    long j7 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r114 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp7 = new C3299Lqp();
                                    c3299Lqp7.A02 = qJa;
                                    c3299Lqp7.A01 = c6403NEb;
                                    c3299Lqp7.A00 = r114;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp7);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            } else {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r29 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d8 = 2J6.A0d(i2);
                                    MGY mgy11 = MGY.A0N;
                                    C5135MhZ c5135MhZ8 = A0B;
                                    float fMax8 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l912 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR8 = new C3089LnR();
                                    c3089LnR8.A05 = qJa2;
                                    c3089LnR8.A02 = r29;
                                    c3089LnR8.A01 = jA0d8;
                                    c3089LnR8.A04 = mgy11;
                                    c3089LnR8.A03 = c5135MhZ8;
                                    c3089LnR8.A00 = fMax8;
                                    c3089LnR8.A06 = mapA0N;
                                    c3089LnR8.A07 = l912;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR8);
                                }
                                if (!qJa.isEmpty()) {
                                    long j8 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r115 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp8 = new C3299Lqp();
                                    c3299Lqp8.A02 = qJa;
                                    c3299Lqp8.A01 = c6403NEb;
                                    c3299Lqp8.A00 = r115;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp8);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            }
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r210 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d9 = 2J6.A0d(i2);
                                MGY mgy12 = MGY.A0N;
                                C5135MhZ c5135MhZ9 = A0B;
                                float fMax9 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l913 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR9 = new C3089LnR();
                                c3089LnR9.A05 = qJa2;
                                c3089LnR9.A02 = r210;
                                c3089LnR9.A01 = jA0d9;
                                c3089LnR9.A04 = mgy12;
                                c3089LnR9.A03 = c5135MhZ9;
                                c3089LnR9.A00 = fMax9;
                                c3089LnR9.A06 = mapA0N;
                                c3089LnR9.A07 = l913;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR9);
                            }
                            if (!qJa.isEmpty()) {
                                long j9 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r116 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp9 = new C3299Lqp();
                                c3299Lqp9.A02 = qJa;
                                c3299Lqp9.A01 = c6403NEb;
                                c3299Lqp9.A00 = r116;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp9);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r14 = 2JS.A04;
                        2JR r117 = 2JR.A08;
                        1S9 r118 = 1S9.A06(A09);
                        1Rt r119 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w3 = 18l.A0w(c3247Lpz);
                        arrayListA0w3.add(r8);
                        r3 = new 2JV(r119, r118, (1S9) null, (1S9) null, (2JS) null, r14, r117, (5tT) null, (String) null, arrayListA0w3, false);
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                        }
                        return r3;
                    }
                    str = str3;
                    MGV mgv3 = MGV.A05;
                    MGY mgy13 = MGY.A2p;
                    if (z5) {
                        if (z7) {
                        }
                    }
                    c3489Ltt2 = new C3489Ltt(truncateAt2, null, null, r41, null, r43, mgy13, mgv3, gqK2, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d10 = 2J6.A0d(i2);
                                MGY mgy14 = MGY.A0N;
                                C5135MhZ c5135MhZ10 = A0B;
                                float fMax10 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l914 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR10 = new C3089LnR();
                                c3089LnR10.A05 = qJa2;
                                c3089LnR10.A02 = r211;
                                c3089LnR10.A01 = jA0d10;
                                c3089LnR10.A04 = mgy14;
                                c3089LnR10.A03 = c5135MhZ10;
                                c3089LnR10.A00 = fMax10;
                                c3089LnR10.A06 = mapA0N;
                                c3089LnR10.A07 = l914;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR10);
                            }
                            if (!qJa.isEmpty()) {
                                long j10 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1110 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp10 = new C3299Lqp();
                                c3299Lqp10.A02 = qJa;
                                c3299Lqp10.A01 = c6403NEb;
                                c3299Lqp10.A00 = r1110;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp10);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r212 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11 = 2J6.A0d(i2);
                                MGY mgy15 = MGY.A0N;
                                C5135MhZ c5135MhZ11 = A0B;
                                float fMax11 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l915 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11 = new C3089LnR();
                                c3089LnR11.A05 = qJa2;
                                c3089LnR11.A02 = r212;
                                c3089LnR11.A01 = jA0d11;
                                c3089LnR11.A04 = mgy15;
                                c3089LnR11.A03 = c5135MhZ11;
                                c3089LnR11.A00 = fMax11;
                                c3089LnR11.A06 = mapA0N;
                                c3089LnR11.A07 = l915;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR11);
                            }
                            if (!qJa.isEmpty()) {
                                long j11 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp11 = new C3299Lqp();
                                c3299Lqp11.A02 = qJa;
                                c3299Lqp11.A01 = c6403NEb;
                                c3299Lqp11.A00 = r1111;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp11);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r213 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d12 = 2J6.A0d(i2);
                            MGY mgy16 = MGY.A0N;
                            C5135MhZ c5135MhZ12 = A0B;
                            float fMax12 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l916 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR12 = new C3089LnR();
                            c3089LnR12.A05 = qJa2;
                            c3089LnR12.A02 = r213;
                            c3089LnR12.A01 = jA0d12;
                            c3089LnR12.A04 = mgy16;
                            c3089LnR12.A03 = c5135MhZ12;
                            c3089LnR12.A00 = fMax12;
                            c3089LnR12.A06 = mapA0N;
                            c3089LnR12.A07 = l916;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR12);
                        }
                        if (!qJa.isEmpty()) {
                            long j12 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1112 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp12 = new C3299Lqp();
                            c3299Lqp12.A02 = qJa;
                            c3299Lqp12.A01 = c6403NEb;
                            c3299Lqp12.A00 = r1112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp12);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r1113 = 2JR.A08;
                    1S9 r1114 = 1S9.A06(A09);
                    1Rt r1115 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w4 = 18l.A0w(c3247Lpz);
                    arrayListA0w4.add(r8);
                    r3 = new 2JV(r1115, r1114, (1S9) null, (1S9) null, (2JS) null, r14, r1113, (5tT) null, (String) null, arrayListA0w4, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                str3 = null;
                if (!z6) {
                    if (qJa2 == null) {
                        if (qJa == null) {
                        }
                    }
                    if (z7) {
                    }
                    r60.A09(-1119417633, 0);
                    drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                    if (z7) {
                        if (c6403NEb == null) {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        } else {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        }
                        f2 = 0.0f;
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        r23 = 1Rt.A02;
                        r7 = r23;
                    }
                    if (c6403NEb != null) {
                        function0 = c6403NEb.A0Z;
                        String str6 = c6403NEb.A0P;
                        if (function0 != null) {
                            r8 = null;
                        } else {
                            r8 = null;
                        }
                    } else {
                        r8 = null;
                    }
                    if (z7) {
                        mgv = this.A03;
                    } else if (z5) {
                        mgv = MGV.A0l;
                    } else {
                        mgv = MGV.A09;
                    }
                    MGY mgy17 = MGY.A0z;
                    TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                    if (str3 != null) {
                        if (z3) {
                            f3 = 0.0f;
                        }
                        if (z9) {
                            if (z3) {
                            }
                        }
                    }
                    1Rt r311 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                    1QN r44 = 1QN.A07;
                    1RT r45 = 1RT.A03;
                    GqK gqK3 = GqK.A00;
                    c3489Ltt = new C3489Ltt(truncateAt3, null, r311, r44, null, r45, mgy17, mgv, gqK3, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                    m90A0L = AbstractC5346Mmq.A0L(r60);
                    if (z3) {
                        c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                    } else {
                        c3247Lpz = c3489Ltt;
                    }
                    if (z5) {
                    }
                    if (str3 == null) {
                        if (z10) {
                            c3489Ltt2 = null;
                        } else {
                            str = "";
                        }
                        if (z5) {
                            c3247Lpz2 = c3489Ltt2;
                        } else {
                            c3247Lpz2 = c3489Ltt2;
                        }
                        if (z7) {
                            i2 = 4;
                        } else {
                            i2 = 4;
                        }
                        if (!z5) {
                        }
                        interfaceC6707NSb = this.A00;
                        if (z11) {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        } else {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (qJa2.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r214 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d13 = 2J6.A0d(i2);
                                    MGY mgy18 = MGY.A0N;
                                    C5135MhZ c5135MhZ13 = A0B;
                                    float fMax13 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l917 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR13 = new C3089LnR();
                                    c3089LnR13.A05 = qJa2;
                                    c3089LnR13.A02 = r214;
                                    c3089LnR13.A01 = jA0d13;
                                    c3089LnR13.A04 = mgy18;
                                    c3089LnR13.A03 = c5135MhZ13;
                                    c3089LnR13.A00 = fMax13;
                                    c3089LnR13.A06 = mapA0N;
                                    c3089LnR13.A07 = l917;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR13);
                                }
                                if (!qJa.isEmpty()) {
                                    long j13 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r1116 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp13 = new C3299Lqp();
                                    c3299Lqp13.A02 = qJa;
                                    c3299Lqp13.A01 = c6403NEb;
                                    c3299Lqp13.A00 = r1116;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp13);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            } else {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r215 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d14 = 2J6.A0d(i2);
                                    MGY mgy19 = MGY.A0N;
                                    C5135MhZ c5135MhZ14 = A0B;
                                    float fMax14 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l918 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR14 = new C3089LnR();
                                    c3089LnR14.A05 = qJa2;
                                    c3089LnR14.A02 = r215;
                                    c3089LnR14.A01 = jA0d14;
                                    c3089LnR14.A04 = mgy19;
                                    c3089LnR14.A03 = c5135MhZ14;
                                    c3089LnR14.A00 = fMax14;
                                    c3089LnR14.A06 = mapA0N;
                                    c3089LnR14.A07 = l918;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR14);
                                }
                                if (!qJa.isEmpty()) {
                                    long j14 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r1117 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp14 = new C3299Lqp();
                                    c3299Lqp14.A02 = qJa;
                                    c3299Lqp14.A01 = c6403NEb;
                                    c3299Lqp14.A00 = r1117;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp14);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            }
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r216 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d15 = 2J6.A0d(i2);
                                MGY mgy110 = MGY.A0N;
                                C5135MhZ c5135MhZ15 = A0B;
                                float fMax15 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l919 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR15 = new C3089LnR();
                                c3089LnR15.A05 = qJa2;
                                c3089LnR15.A02 = r216;
                                c3089LnR15.A01 = jA0d15;
                                c3089LnR15.A04 = mgy110;
                                c3089LnR15.A03 = c5135MhZ15;
                                c3089LnR15.A00 = fMax15;
                                c3089LnR15.A06 = mapA0N;
                                c3089LnR15.A07 = l919;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR15);
                            }
                            if (!qJa.isEmpty()) {
                                long j15 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1118 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp15 = new C3299Lqp();
                                c3299Lqp15.A02 = qJa;
                                c3299Lqp15.A01 = c6403NEb;
                                c3299Lqp15.A00 = r1118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp15);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r14 = 2JS.A04;
                        2JR r1119 = 2JR.A08;
                        1S9 r11110 = 1S9.A06(A09);
                        1Rt r11111 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w5 = 18l.A0w(c3247Lpz);
                        arrayListA0w5.add(r8);
                        r3 = new 2JV(r11111, r11110, (1S9) null, (1S9) null, (2JS) null, r14, r1119, (5tT) null, (String) null, arrayListA0w5, false);
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                        }
                        return r3;
                    }
                    str = str3;
                    MGV mgv4 = MGV.A05;
                    MGY mgy111 = MGY.A2p;
                    if (z5) {
                        if (z7) {
                        }
                    }
                    c3489Ltt2 = new C3489Ltt(truncateAt3, null, null, r44, null, r45, mgy111, mgv4, gqK3, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r217 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d16 = 2J6.A0d(i2);
                                MGY mgy112 = MGY.A0N;
                                C5135MhZ c5135MhZ16 = A0B;
                                float fMax16 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9110 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR16 = new C3089LnR();
                                c3089LnR16.A05 = qJa2;
                                c3089LnR16.A02 = r217;
                                c3089LnR16.A01 = jA0d16;
                                c3089LnR16.A04 = mgy112;
                                c3089LnR16.A03 = c5135MhZ16;
                                c3089LnR16.A00 = fMax16;
                                c3089LnR16.A06 = mapA0N;
                                c3089LnR16.A07 = l9110;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR16);
                            }
                            if (!qJa.isEmpty()) {
                                long j16 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11112 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp16 = new C3299Lqp();
                                c3299Lqp16.A02 = qJa;
                                c3299Lqp16.A01 = c6403NEb;
                                c3299Lqp16.A00 = r11112;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp16);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r218 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d17 = 2J6.A0d(i2);
                                MGY mgy113 = MGY.A0N;
                                C5135MhZ c5135MhZ17 = A0B;
                                float fMax17 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9111 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR17 = new C3089LnR();
                                c3089LnR17.A05 = qJa2;
                                c3089LnR17.A02 = r218;
                                c3089LnR17.A01 = jA0d17;
                                c3089LnR17.A04 = mgy113;
                                c3089LnR17.A03 = c5135MhZ17;
                                c3089LnR17.A00 = fMax17;
                                c3089LnR17.A06 = mapA0N;
                                c3089LnR17.A07 = l9111;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR17);
                            }
                            if (!qJa.isEmpty()) {
                                long j17 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11113 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp17 = new C3299Lqp();
                                c3299Lqp17.A02 = qJa;
                                c3299Lqp17.A01 = c6403NEb;
                                c3299Lqp17.A00 = r11113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp17);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r219 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d18 = 2J6.A0d(i2);
                            MGY mgy114 = MGY.A0N;
                            C5135MhZ c5135MhZ18 = A0B;
                            float fMax18 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9112 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR18 = new C3089LnR();
                            c3089LnR18.A05 = qJa2;
                            c3089LnR18.A02 = r219;
                            c3089LnR18.A01 = jA0d18;
                            c3089LnR18.A04 = mgy114;
                            c3089LnR18.A03 = c5135MhZ18;
                            c3089LnR18.A00 = fMax18;
                            c3089LnR18.A06 = mapA0N;
                            c3089LnR18.A07 = l9112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR18);
                        }
                        if (!qJa.isEmpty()) {
                            long j18 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11114 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp18 = new C3299Lqp();
                            c3299Lqp18.A02 = qJa;
                            c3299Lqp18.A01 = c6403NEb;
                            c3299Lqp18.A00 = r11114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp18);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r11115 = 2JR.A08;
                    1S9 r11116 = 1S9.A06(A09);
                    1Rt r11117 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w6 = 18l.A0w(c3247Lpz);
                    arrayListA0w6.add(r8);
                    r3 = new 2JV(r11117, r11116, (1S9) null, (1S9) null, (2JS) null, r14, r11115, (5tT) null, (String) null, arrayListA0w6, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                qJa = QJa.A00;
                if (z7) {
                }
                r60.A09(-1119417633, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                if (z7) {
                    if (c6403NEb == null) {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    r23 = 1Rt.A02;
                    r7 = r23;
                }
                if (c6403NEb != null) {
                    function0 = c6403NEb.A0Z;
                    String str7 = c6403NEb.A0P;
                    if (function0 != null) {
                        r8 = null;
                    } else {
                        r8 = null;
                    }
                } else {
                    r8 = null;
                }
                if (z7) {
                    mgv = this.A03;
                } else if (z5) {
                    mgv = MGV.A0l;
                } else {
                    mgv = MGV.A09;
                }
                MGY mgy115 = MGY.A0z;
                TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                if (str3 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r312 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                1QN r46 = 1QN.A07;
                1RT r47 = 1RT.A03;
                GqK gqK4 = GqK.A00;
                c3489Ltt = new C3489Ltt(truncateAt4, null, r312, r46, null, r47, mgy115, mgv, gqK4, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                m90A0L = AbstractC5346Mmq.A0L(r60);
                if (z3) {
                    c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                } else {
                    c3247Lpz = c3489Ltt;
                }
                if (z5) {
                }
                if (str3 == null) {
                    if (z10) {
                        c3489Ltt2 = null;
                    } else {
                        str = "";
                    }
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2110 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d19 = 2J6.A0d(i2);
                                MGY mgy116 = MGY.A0N;
                                C5135MhZ c5135MhZ19 = A0B;
                                float fMax19 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9113 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR19 = new C3089LnR();
                                c3089LnR19.A05 = qJa2;
                                c3089LnR19.A02 = r2110;
                                c3089LnR19.A01 = jA0d19;
                                c3089LnR19.A04 = mgy116;
                                c3089LnR19.A03 = c5135MhZ19;
                                c3089LnR19.A00 = fMax19;
                                c3089LnR19.A06 = mapA0N;
                                c3089LnR19.A07 = l9113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR19);
                            }
                            if (!qJa.isEmpty()) {
                                long j19 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11118 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp19 = new C3299Lqp();
                                c3299Lqp19.A02 = qJa;
                                c3299Lqp19.A01 = c6403NEb;
                                c3299Lqp19.A00 = r11118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp19);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2111 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d110 = 2J6.A0d(i2);
                                MGY mgy117 = MGY.A0N;
                                C5135MhZ c5135MhZ110 = A0B;
                                float fMax110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9114 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR110 = new C3089LnR();
                                c3089LnR110.A05 = qJa2;
                                c3089LnR110.A02 = r2111;
                                c3089LnR110.A01 = jA0d110;
                                c3089LnR110.A04 = mgy117;
                                c3089LnR110.A03 = c5135MhZ110;
                                c3089LnR110.A00 = fMax110;
                                c3089LnR110.A06 = mapA0N;
                                c3089LnR110.A07 = l9114;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR110);
                            }
                            if (!qJa.isEmpty()) {
                                long j110 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11119 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp110 = new C3299Lqp();
                                c3299Lqp110.A02 = qJa;
                                c3299Lqp110.A01 = c6403NEb;
                                c3299Lqp110.A00 = r11119;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp110);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2112 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111 = 2J6.A0d(i2);
                            MGY mgy118 = MGY.A0N;
                            C5135MhZ c5135MhZ111 = A0B;
                            float fMax111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9115 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111 = new C3089LnR();
                            c3089LnR111.A05 = qJa2;
                            c3089LnR111.A02 = r2112;
                            c3089LnR111.A01 = jA0d111;
                            c3089LnR111.A04 = mgy118;
                            c3089LnR111.A03 = c5135MhZ111;
                            c3089LnR111.A00 = fMax111;
                            c3089LnR111.A06 = mapA0N;
                            c3089LnR111.A07 = l9115;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR111);
                        }
                        if (!qJa.isEmpty()) {
                            long j111 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111110 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp111 = new C3299Lqp();
                            c3299Lqp111.A02 = qJa;
                            c3299Lqp111.A01 = c6403NEb;
                            c3299Lqp111.A00 = r111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp111);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r111111 = 2JR.A08;
                    1S9 r111112 = 1S9.A06(A09);
                    1Rt r111113 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w7 = 18l.A0w(c3247Lpz);
                    arrayListA0w7.add(r8);
                    r3 = new 2JV(r111113, r111112, (1S9) null, (1S9) null, (2JS) null, r14, r111111, (5tT) null, (String) null, arrayListA0w7, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                str = str3;
                MGV mgv5 = MGV.A05;
                MGY mgy119 = MGY.A2p;
                if (z5) {
                    if (z7) {
                    }
                }
                c3489Ltt2 = new C3489Ltt(truncateAt4, null, null, r46, null, r47, mgy119, mgv5, gqK4, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2113 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d112 = 2J6.A0d(i2);
                            MGY mgy1110 = MGY.A0N;
                            C5135MhZ c5135MhZ112 = A0B;
                            float fMax112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9116 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR112 = new C3089LnR();
                            c3089LnR112.A05 = qJa2;
                            c3089LnR112.A02 = r2113;
                            c3089LnR112.A01 = jA0d112;
                            c3089LnR112.A04 = mgy1110;
                            c3089LnR112.A03 = c5135MhZ112;
                            c3089LnR112.A00 = fMax112;
                            c3089LnR112.A06 = mapA0N;
                            c3089LnR112.A07 = l9116;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR112);
                        }
                        if (!qJa.isEmpty()) {
                            long j112 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111114 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp112 = new C3299Lqp();
                            c3299Lqp112.A02 = qJa;
                            c3299Lqp112.A01 = c6403NEb;
                            c3299Lqp112.A00 = r111114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp112);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2114 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d113 = 2J6.A0d(i2);
                            MGY mgy1111 = MGY.A0N;
                            C5135MhZ c5135MhZ113 = A0B;
                            float fMax113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9117 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR113 = new C3089LnR();
                            c3089LnR113.A05 = qJa2;
                            c3089LnR113.A02 = r2114;
                            c3089LnR113.A01 = jA0d113;
                            c3089LnR113.A04 = mgy1111;
                            c3089LnR113.A03 = c5135MhZ113;
                            c3089LnR113.A00 = fMax113;
                            c3089LnR113.A06 = mapA0N;
                            c3089LnR113.A07 = l9117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR113);
                        }
                        if (!qJa.isEmpty()) {
                            long j113 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111115 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp113 = new C3299Lqp();
                            c3299Lqp113.A02 = qJa;
                            c3299Lqp113.A01 = c6403NEb;
                            c3299Lqp113.A00 = r111115;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp113);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2115 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d114 = 2J6.A0d(i2);
                        MGY mgy1112 = MGY.A0N;
                        C5135MhZ c5135MhZ114 = A0B;
                        float fMax114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9118 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR114 = new C3089LnR();
                        c3089LnR114.A05 = qJa2;
                        c3089LnR114.A02 = r2115;
                        c3089LnR114.A01 = jA0d114;
                        c3089LnR114.A04 = mgy1112;
                        c3089LnR114.A03 = c5135MhZ114;
                        c3089LnR114.A00 = fMax114;
                        c3089LnR114.A06 = mapA0N;
                        c3089LnR114.A07 = l9118;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR114);
                    }
                    if (!qJa.isEmpty()) {
                        long j114 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r111116 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp114 = new C3299Lqp();
                        c3299Lqp114.A02 = qJa;
                        c3299Lqp114.A01 = c6403NEb;
                        c3299Lqp114.A00 = r111116;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp114);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r111117 = 2JR.A08;
                1S9 r111118 = 1S9.A06(A09);
                1Rt r111119 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w8 = 18l.A0w(c3247Lpz);
                arrayListA0w8.add(r8);
                r3 = new 2JV(r111119, r111118, (1S9) null, (1S9) null, (2JS) null, r14, r111117, (5tT) null, (String) null, arrayListA0w8, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
                qJa2 = QJa.A00;
                if (z6) {
                    qJa = QJa.A00;
                } else if (qJa == null) {
                    qJa = QJa.A00;
                }
                if (z7) {
                }
                r60.A09(-1119417633, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                if (z7) {
                    if (c6403NEb == null) {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    r23 = 1Rt.A02;
                    r7 = r23;
                }
                if (c6403NEb != null) {
                    function0 = c6403NEb.A0Z;
                    String str8 = c6403NEb.A0P;
                    if (function0 != null) {
                        r8 = null;
                    } else {
                        r8 = null;
                    }
                } else {
                    r8 = null;
                }
                if (z7) {
                    mgv = this.A03;
                } else if (z5) {
                    mgv = MGV.A0l;
                } else {
                    mgv = MGV.A09;
                }
                MGY mgy1113 = MGY.A0z;
                TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                if (str3 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r313 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                1QN r48 = 1QN.A07;
                1RT r49 = 1RT.A03;
                GqK gqK5 = GqK.A00;
                c3489Ltt = new C3489Ltt(truncateAt5, null, r313, r48, null, r49, mgy1113, mgv, gqK5, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                m90A0L = AbstractC5346Mmq.A0L(r60);
                if (z3) {
                    c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                } else {
                    c3247Lpz = c3489Ltt;
                }
                if (z5) {
                }
                if (str3 == null) {
                    if (z10) {
                        c3489Ltt2 = null;
                    } else {
                        str = "";
                    }
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2116 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d115 = 2J6.A0d(i2);
                                MGY mgy1114 = MGY.A0N;
                                C5135MhZ c5135MhZ115 = A0B;
                                float fMax115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9119 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR115 = new C3089LnR();
                                c3089LnR115.A05 = qJa2;
                                c3089LnR115.A02 = r2116;
                                c3089LnR115.A01 = jA0d115;
                                c3089LnR115.A04 = mgy1114;
                                c3089LnR115.A03 = c5135MhZ115;
                                c3089LnR115.A00 = fMax115;
                                c3089LnR115.A06 = mapA0N;
                                c3089LnR115.A07 = l9119;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR115);
                            }
                            if (!qJa.isEmpty()) {
                                long j115 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111110 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp115 = new C3299Lqp();
                                c3299Lqp115.A02 = qJa;
                                c3299Lqp115.A01 = c6403NEb;
                                c3299Lqp115.A00 = r1111110;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp115);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2117 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d116 = 2J6.A0d(i2);
                                MGY mgy1115 = MGY.A0N;
                                C5135MhZ c5135MhZ116 = A0B;
                                float fMax116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91110 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR116 = new C3089LnR();
                                c3089LnR116.A05 = qJa2;
                                c3089LnR116.A02 = r2117;
                                c3089LnR116.A01 = jA0d116;
                                c3089LnR116.A04 = mgy1115;
                                c3089LnR116.A03 = c5135MhZ116;
                                c3089LnR116.A00 = fMax116;
                                c3089LnR116.A06 = mapA0N;
                                c3089LnR116.A07 = l91110;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR116);
                            }
                            if (!qJa.isEmpty()) {
                                long j116 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp116 = new C3299Lqp();
                                c3299Lqp116.A02 = qJa;
                                c3299Lqp116.A01 = c6403NEb;
                                c3299Lqp116.A00 = r1111111;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp116);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2118 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d117 = 2J6.A0d(i2);
                            MGY mgy1116 = MGY.A0N;
                            C5135MhZ c5135MhZ117 = A0B;
                            float fMax117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91111 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR117 = new C3089LnR();
                            c3089LnR117.A05 = qJa2;
                            c3089LnR117.A02 = r2118;
                            c3089LnR117.A01 = jA0d117;
                            c3089LnR117.A04 = mgy1116;
                            c3089LnR117.A03 = c5135MhZ117;
                            c3089LnR117.A00 = fMax117;
                            c3089LnR117.A06 = mapA0N;
                            c3089LnR117.A07 = l91111;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR117);
                        }
                        if (!qJa.isEmpty()) {
                            long j117 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111112 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp117 = new C3299Lqp();
                            c3299Lqp117.A02 = qJa;
                            c3299Lqp117.A01 = c6403NEb;
                            c3299Lqp117.A00 = r1111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp117);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r1111113 = 2JR.A08;
                    1S9 r1111114 = 1S9.A06(A09);
                    1Rt r1111115 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w9 = 18l.A0w(c3247Lpz);
                    arrayListA0w9.add(r8);
                    r3 = new 2JV(r1111115, r1111114, (1S9) null, (1S9) null, (2JS) null, r14, r1111113, (5tT) null, (String) null, arrayListA0w9, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                str = str3;
                MGV mgv6 = MGV.A05;
                MGY mgy1117 = MGY.A2p;
                if (z5) {
                    if (z7) {
                    }
                }
                c3489Ltt2 = new C3489Ltt(truncateAt5, null, null, r48, null, r49, mgy1117, mgv6, gqK5, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2119 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d118 = 2J6.A0d(i2);
                            MGY mgy1118 = MGY.A0N;
                            C5135MhZ c5135MhZ118 = A0B;
                            float fMax118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91112 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR118 = new C3089LnR();
                            c3089LnR118.A05 = qJa2;
                            c3089LnR118.A02 = r2119;
                            c3089LnR118.A01 = jA0d118;
                            c3089LnR118.A04 = mgy1118;
                            c3089LnR118.A03 = c5135MhZ118;
                            c3089LnR118.A00 = fMax118;
                            c3089LnR118.A06 = mapA0N;
                            c3089LnR118.A07 = l91112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR118);
                        }
                        if (!qJa.isEmpty()) {
                            long j118 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111116 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp118 = new C3299Lqp();
                            c3299Lqp118.A02 = qJa;
                            c3299Lqp118.A01 = c6403NEb;
                            c3299Lqp118.A00 = r1111116;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp118);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r21110 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d119 = 2J6.A0d(i2);
                            MGY mgy1119 = MGY.A0N;
                            C5135MhZ c5135MhZ119 = A0B;
                            float fMax119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91113 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR119 = new C3089LnR();
                            c3089LnR119.A05 = qJa2;
                            c3089LnR119.A02 = r21110;
                            c3089LnR119.A01 = jA0d119;
                            c3089LnR119.A04 = mgy1119;
                            c3089LnR119.A03 = c5135MhZ119;
                            c3089LnR119.A00 = fMax119;
                            c3089LnR119.A06 = mapA0N;
                            c3089LnR119.A07 = l91113;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR119);
                        }
                        if (!qJa.isEmpty()) {
                            long j119 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111117 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp119 = new C3299Lqp();
                            c3299Lqp119.A02 = qJa;
                            c3299Lqp119.A01 = c6403NEb;
                            c3299Lqp119.A00 = r1111117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp119);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r21111 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d1110 = 2J6.A0d(i2);
                        MGY mgy11110 = MGY.A0N;
                        C5135MhZ c5135MhZ1110 = A0B;
                        float fMax1110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91114 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR1110 = new C3089LnR();
                        c3089LnR1110.A05 = qJa2;
                        c3089LnR1110.A02 = r21111;
                        c3089LnR1110.A01 = jA0d1110;
                        c3089LnR1110.A04 = mgy11110;
                        c3089LnR1110.A03 = c5135MhZ1110;
                        c3089LnR1110.A00 = fMax1110;
                        c3089LnR1110.A06 = mapA0N;
                        c3089LnR1110.A07 = l91114;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR1110);
                    }
                    if (!qJa.isEmpty()) {
                        long j1110 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111118 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp1110 = new C3299Lqp();
                        c3299Lqp1110.A02 = qJa;
                        c3299Lqp1110.A01 = c6403NEb;
                        c3299Lqp1110.A00 = r1111118;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp1110);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r1111119 = 2JR.A08;
                1S9 r11111110 = 1S9.A06(A09);
                1Rt r11111111 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w10 = 18l.A0w(c3247Lpz);
                arrayListA0w10.add(r8);
                r3 = new 2JV(r11111111, r11111110, (1S9) null, (1S9) null, (2JS) null, r14, r1111119, (5tT) null, (String) null, arrayListA0w10, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
            }
            z4 = true;
            if (!c6403NEb.A1F) {
                z4 = false;
                if (c6403NEb != null) {
                    z5 = true;
                    if (!c6403NEb.A19) {
                    }
                }
            } else {
                z5 = true;
                if (!c6403NEb.A19) {
                }
            }
            if (z4 || !(z12 || z)) {
                z6 = false;
                z7 = false;
            } else {
                if (neu == null || (list2 = neu.A01) == null) {
                    arrayListA0z2 = QJa.A00;
                } else {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                        String str9 = ((MPG) next2).A00;
                        if (str9 != null && str9.equalsIgnoreCase("steps")) {
                            break;
                        }
                    }
                    MPG mpg = (MPG) next2;
                    if (mpg == null || (list3 = mpg.A02) == null) {
                        arrayListA0z2 = QJa.A00;
                    } else {
                        ArrayList arrayListA02 = 39B.A02(list3);
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            arrayListA02.add(C5307Mm5.A00(it3));
                        }
                        arrayListA0z2 = 001.A0z();
                        for (Object obj : arrayListA02) {
                            if (obj instanceof N5Z) {
                                arrayListA0z2.add(obj);
                            }
                        }
                    }
                }
                ListIterator listIteratorA0x = 18l.A0x(arrayListA0z2);
                z6 = false;
                N5Z n5z = (N5Z) (listIteratorA0x.hasPrevious() ? listIteratorA0x.previous() : null);
                if (n5z != null) {
                    String str10 = n5z.A00.A00.A00;
                    if (QJX.A19(str10)) {
                        str10 = null;
                    }
                    N6B n6b = n5z.A01;
                    if (n6b != null) {
                        str2 = n6b.A00.A00;
                        if (QJX.A19(str2)) {
                            str2 = null;
                        }
                    } else {
                        str2 = null;
                    }
                    if (str10 != null || str2 != null) {
                        qJa2 = n5z.A03;
                        qJa = n5z.A02;
                        z6 = true;
                        strA0o = str10;
                        str3 = str2;
                    } else if (z || z5) {
                        z6 = false;
                        z7 = false;
                    }
                    z7 = true;
                } else {
                    if (z) {
                    }
                    z6 = false;
                    z7 = false;
                }
            }
            if (!z2 && AbstractC5346Mmq.A0P(r60, MGU.A0V)) {
                z8 = true;
                z9 = true;
                if (z7) {
                }
                if (z6 || strA0o == null) {
                    strA0o = this.A04;
                }
                if (!z && z6) {
                    if (qJa2 == null) {
                        qJa2 = QJa.A00;
                        if (z6) {
                            qJa = QJa.A00;
                        }
                    }
                    if (z7) {
                    }
                    r60.A09(-1119417633, 0);
                    drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                    if (z7) {
                        if (c6403NEb == null) {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        } else {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        }
                        f2 = 0.0f;
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        r23 = 1Rt.A02;
                        r7 = r23;
                    }
                    if (c6403NEb != null) {
                        function0 = c6403NEb.A0Z;
                        String str11 = c6403NEb.A0P;
                        if (function0 != null) {
                            r8 = null;
                        } else {
                            r8 = null;
                        }
                    } else {
                        r8 = null;
                    }
                    if (z7) {
                        mgv = this.A03;
                    } else if (z5) {
                        mgv = MGV.A0l;
                    } else {
                        mgv = MGV.A09;
                    }
                    MGY mgy11111 = MGY.A0z;
                    TextUtils.TruncateAt truncateAt6 = TextUtils.TruncateAt.END;
                    if (str3 != null) {
                        if (z3) {
                            f3 = 0.0f;
                        }
                        if (z9) {
                            if (z3) {
                            }
                        }
                    }
                    1Rt r314 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                    1QN r410 = 1QN.A07;
                    1RT r411 = 1RT.A03;
                    GqK gqK6 = GqK.A00;
                    c3489Ltt = new C3489Ltt(truncateAt6, null, r314, r410, null, r411, mgy11111, mgv, gqK6, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                    m90A0L = AbstractC5346Mmq.A0L(r60);
                    if (z3) {
                        c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                    } else {
                        c3247Lpz = c3489Ltt;
                    }
                    if (z5) {
                    }
                    if (str3 == null) {
                        if (z10) {
                            c3489Ltt2 = null;
                        } else {
                            str = "";
                        }
                        if (z5) {
                            c3247Lpz2 = c3489Ltt2;
                        } else {
                            c3247Lpz2 = c3489Ltt2;
                        }
                        if (z7) {
                            i2 = 4;
                        } else {
                            i2 = 4;
                        }
                        if (!z5) {
                        }
                        interfaceC6707NSb = this.A00;
                        if (z11) {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        } else {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (qJa2.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21112 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1111 = 2J6.A0d(i2);
                                    MGY mgy11112 = MGY.A0N;
                                    C5135MhZ c5135MhZ1111 = A0B;
                                    float fMax1111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l91115 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1111 = new C3089LnR();
                                    c3089LnR1111.A05 = qJa2;
                                    c3089LnR1111.A02 = r21112;
                                    c3089LnR1111.A01 = jA0d1111;
                                    c3089LnR1111.A04 = mgy11112;
                                    c3089LnR1111.A03 = c5135MhZ1111;
                                    c3089LnR1111.A00 = fMax1111;
                                    c3089LnR1111.A06 = mapA0N;
                                    c3089LnR1111.A07 = l91115;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR1111);
                                }
                                if (!qJa.isEmpty()) {
                                    long j1111 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111112 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp1111 = new C3299Lqp();
                                    c3299Lqp1111.A02 = qJa;
                                    c3299Lqp1111.A01 = c6403NEb;
                                    c3299Lqp1111.A00 = r11111112;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp1111);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            } else {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21113 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1112 = 2J6.A0d(i2);
                                    MGY mgy11113 = MGY.A0N;
                                    C5135MhZ c5135MhZ1112 = A0B;
                                    float fMax1112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l91116 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1112 = new C3089LnR();
                                    c3089LnR1112.A05 = qJa2;
                                    c3089LnR1112.A02 = r21113;
                                    c3089LnR1112.A01 = jA0d1112;
                                    c3089LnR1112.A04 = mgy11113;
                                    c3089LnR1112.A03 = c5135MhZ1112;
                                    c3089LnR1112.A00 = fMax1112;
                                    c3089LnR1112.A06 = mapA0N;
                                    c3089LnR1112.A07 = l91116;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR1112);
                                }
                                if (!qJa.isEmpty()) {
                                    long j1112 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111113 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp1112 = new C3299Lqp();
                                    c3299Lqp1112.A02 = qJa;
                                    c3299Lqp1112.A01 = c6403NEb;
                                    c3299Lqp1112.A00 = r11111113;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp1112);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            }
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21114 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1113 = 2J6.A0d(i2);
                                MGY mgy11114 = MGY.A0N;
                                C5135MhZ c5135MhZ1113 = A0B;
                                float fMax1113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91117 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1113 = new C3089LnR();
                                c3089LnR1113.A05 = qJa2;
                                c3089LnR1113.A02 = r21114;
                                c3089LnR1113.A01 = jA0d1113;
                                c3089LnR1113.A04 = mgy11114;
                                c3089LnR1113.A03 = c5135MhZ1113;
                                c3089LnR1113.A00 = fMax1113;
                                c3089LnR1113.A06 = mapA0N;
                                c3089LnR1113.A07 = l91117;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1113);
                            }
                            if (!qJa.isEmpty()) {
                                long j1113 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111114 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1113 = new C3299Lqp();
                                c3299Lqp1113.A02 = qJa;
                                c3299Lqp1113.A01 = c6403NEb;
                                c3299Lqp1113.A00 = r11111114;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1113);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r14 = 2JS.A04;
                        2JR r11111115 = 2JR.A08;
                        1S9 r11111116 = 1S9.A06(A09);
                        1Rt r11111117 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w11 = 18l.A0w(c3247Lpz);
                        arrayListA0w11.add(r8);
                        r3 = new 2JV(r11111117, r11111116, (1S9) null, (1S9) null, (2JS) null, r14, r11111115, (5tT) null, (String) null, arrayListA0w11, false);
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                        }
                        return r3;
                    }
                    str = str3;
                    MGV mgv7 = MGV.A05;
                    MGY mgy11115 = MGY.A2p;
                    if (z5) {
                        if (z7) {
                        }
                    }
                    c3489Ltt2 = new C3489Ltt(truncateAt6, null, null, r410, null, r411, mgy11115, mgv7, gqK6, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21115 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1114 = 2J6.A0d(i2);
                                MGY mgy11116 = MGY.A0N;
                                C5135MhZ c5135MhZ1114 = A0B;
                                float fMax1114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91118 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1114 = new C3089LnR();
                                c3089LnR1114.A05 = qJa2;
                                c3089LnR1114.A02 = r21115;
                                c3089LnR1114.A01 = jA0d1114;
                                c3089LnR1114.A04 = mgy11116;
                                c3089LnR1114.A03 = c5135MhZ1114;
                                c3089LnR1114.A00 = fMax1114;
                                c3089LnR1114.A06 = mapA0N;
                                c3089LnR1114.A07 = l91118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1114);
                            }
                            if (!qJa.isEmpty()) {
                                long j1114 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111118 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1114 = new C3299Lqp();
                                c3299Lqp1114.A02 = qJa;
                                c3299Lqp1114.A01 = c6403NEb;
                                c3299Lqp1114.A00 = r11111118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1114);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21116 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1115 = 2J6.A0d(i2);
                                MGY mgy11117 = MGY.A0N;
                                C5135MhZ c5135MhZ1115 = A0B;
                                float fMax1115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91119 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1115 = new C3089LnR();
                                c3089LnR1115.A05 = qJa2;
                                c3089LnR1115.A02 = r21116;
                                c3089LnR1115.A01 = jA0d1115;
                                c3089LnR1115.A04 = mgy11117;
                                c3089LnR1115.A03 = c5135MhZ1115;
                                c3089LnR1115.A00 = fMax1115;
                                c3089LnR1115.A06 = mapA0N;
                                c3089LnR1115.A07 = l91119;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1115);
                            }
                            if (!qJa.isEmpty()) {
                                long j1115 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111119 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1115 = new C3299Lqp();
                                c3299Lqp1115.A02 = qJa;
                                c3299Lqp1115.A01 = c6403NEb;
                                c3299Lqp1115.A00 = r11111119;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1115);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r21117 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1116 = 2J6.A0d(i2);
                            MGY mgy11118 = MGY.A0N;
                            C5135MhZ c5135MhZ1116 = A0B;
                            float fMax1116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911110 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1116 = new C3089LnR();
                            c3089LnR1116.A05 = qJa2;
                            c3089LnR1116.A02 = r21117;
                            c3089LnR1116.A01 = jA0d1116;
                            c3089LnR1116.A04 = mgy11118;
                            c3089LnR1116.A03 = c5135MhZ1116;
                            c3089LnR1116.A00 = fMax1116;
                            c3089LnR1116.A06 = mapA0N;
                            c3089LnR1116.A07 = l911110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR1116);
                        }
                        if (!qJa.isEmpty()) {
                            long j1116 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111110 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp1116 = new C3299Lqp();
                            c3299Lqp1116.A02 = qJa;
                            c3299Lqp1116.A01 = c6403NEb;
                            c3299Lqp1116.A00 = r111111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp1116);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r111111111 = 2JR.A08;
                    1S9 r111111112 = 1S9.A06(A09);
                    1Rt r111111113 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w12 = 18l.A0w(c3247Lpz);
                    arrayListA0w12.add(r8);
                    r3 = new 2JV(r111111113, r111111112, (1S9) null, (1S9) null, (2JS) null, r14, r111111111, (5tT) null, (String) null, arrayListA0w12, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                str3 = null;
                if (!z6) {
                    qJa2 = QJa.A00;
                    if (z6) {
                    }
                    if (z7) {
                    }
                    r60.A09(-1119417633, 0);
                    drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                    if (z7) {
                        if (c6403NEb == null) {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        } else {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        }
                        f2 = 0.0f;
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        r23 = 1Rt.A02;
                        r7 = r23;
                    }
                    if (c6403NEb != null) {
                        function0 = c6403NEb.A0Z;
                        String str12 = c6403NEb.A0P;
                        if (function0 != null) {
                            r8 = null;
                        } else {
                            r8 = null;
                        }
                    } else {
                        r8 = null;
                    }
                    if (z7) {
                        mgv = this.A03;
                    } else if (z5) {
                        mgv = MGV.A0l;
                    } else {
                        mgv = MGV.A09;
                    }
                    MGY mgy11119 = MGY.A0z;
                    TextUtils.TruncateAt truncateAt7 = TextUtils.TruncateAt.END;
                    if (str3 != null) {
                        if (z3) {
                            f3 = 0.0f;
                        }
                        if (z9) {
                            if (z3) {
                            }
                        }
                    }
                    1Rt r315 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                    1QN r412 = 1QN.A07;
                    1RT r413 = 1RT.A03;
                    GqK gqK7 = GqK.A00;
                    c3489Ltt = new C3489Ltt(truncateAt7, null, r315, r412, null, r413, mgy11119, mgv, gqK7, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                    m90A0L = AbstractC5346Mmq.A0L(r60);
                    if (z3) {
                        c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                    } else {
                        c3247Lpz = c3489Ltt;
                    }
                    if (z5) {
                    }
                    if (str3 == null) {
                        if (z10) {
                            c3489Ltt2 = null;
                        } else {
                            str = "";
                        }
                        if (z5) {
                            c3247Lpz2 = c3489Ltt2;
                        } else {
                            c3247Lpz2 = c3489Ltt2;
                        }
                        if (z7) {
                            i2 = 4;
                        } else {
                            i2 = 4;
                        }
                        if (!z5) {
                        }
                        interfaceC6707NSb = this.A00;
                        if (z11) {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        } else {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (qJa2.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21118 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1117 = 2J6.A0d(i2);
                                    MGY mgy111110 = MGY.A0N;
                                    C5135MhZ c5135MhZ1117 = A0B;
                                    float fMax1117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l911111 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1117 = new C3089LnR();
                                    c3089LnR1117.A05 = qJa2;
                                    c3089LnR1117.A02 = r21118;
                                    c3089LnR1117.A01 = jA0d1117;
                                    c3089LnR1117.A04 = mgy111110;
                                    c3089LnR1117.A03 = c5135MhZ1117;
                                    c3089LnR1117.A00 = fMax1117;
                                    c3089LnR1117.A06 = mapA0N;
                                    c3089LnR1117.A07 = l911111;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR1117);
                                }
                                if (!qJa.isEmpty()) {
                                    long j1117 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r111111114 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp1117 = new C3299Lqp();
                                    c3299Lqp1117.A02 = qJa;
                                    c3299Lqp1117.A01 = c6403NEb;
                                    c3299Lqp1117.A00 = r111111114;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp1117);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            } else {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21119 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1118 = 2J6.A0d(i2);
                                    MGY mgy111111 = MGY.A0N;
                                    C5135MhZ c5135MhZ1118 = A0B;
                                    float fMax1118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l911112 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1118 = new C3089LnR();
                                    c3089LnR1118.A05 = qJa2;
                                    c3089LnR1118.A02 = r21119;
                                    c3089LnR1118.A01 = jA0d1118;
                                    c3089LnR1118.A04 = mgy111111;
                                    c3089LnR1118.A03 = c5135MhZ1118;
                                    c3089LnR1118.A00 = fMax1118;
                                    c3089LnR1118.A06 = mapA0N;
                                    c3089LnR1118.A07 = l911112;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR1118);
                                }
                                if (!qJa.isEmpty()) {
                                    long j1118 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r111111115 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp1118 = new C3299Lqp();
                                    c3299Lqp1118.A02 = qJa;
                                    c3299Lqp1118.A01 = c6403NEb;
                                    c3299Lqp1118.A00 = r111111115;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp1118);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            }
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211110 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1119 = 2J6.A0d(i2);
                                MGY mgy111112 = MGY.A0N;
                                C5135MhZ c5135MhZ1119 = A0B;
                                float fMax1119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911113 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1119 = new C3089LnR();
                                c3089LnR1119.A05 = qJa2;
                                c3089LnR1119.A02 = r211110;
                                c3089LnR1119.A01 = jA0d1119;
                                c3089LnR1119.A04 = mgy111112;
                                c3089LnR1119.A03 = c5135MhZ1119;
                                c3089LnR1119.A00 = fMax1119;
                                c3089LnR1119.A06 = mapA0N;
                                c3089LnR1119.A07 = l911113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1119);
                            }
                            if (!qJa.isEmpty()) {
                                long j1119 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111116 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1119 = new C3299Lqp();
                                c3299Lqp1119.A02 = qJa;
                                c3299Lqp1119.A01 = c6403NEb;
                                c3299Lqp1119.A00 = r111111116;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1119);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r14 = 2JS.A04;
                        2JR r111111117 = 2JR.A08;
                        1S9 r111111118 = 1S9.A06(A09);
                        1Rt r111111119 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w13 = 18l.A0w(c3247Lpz);
                        arrayListA0w13.add(r8);
                        r3 = new 2JV(r111111119, r111111118, (1S9) null, (1S9) null, (2JS) null, r14, r111111117, (5tT) null, (String) null, arrayListA0w13, false);
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                        }
                        return r3;
                    }
                    str = str3;
                    MGV mgv8 = MGV.A05;
                    MGY mgy111113 = MGY.A2p;
                    if (z5) {
                        if (z7) {
                        }
                    }
                    c3489Ltt2 = new C3489Ltt(truncateAt7, null, null, r412, null, r413, mgy111113, mgv8, gqK7, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211111 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11110 = 2J6.A0d(i2);
                                MGY mgy111114 = MGY.A0N;
                                C5135MhZ c5135MhZ11110 = A0B;
                                float fMax11110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911114 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11110 = new C3089LnR();
                                c3089LnR11110.A05 = qJa2;
                                c3089LnR11110.A02 = r211111;
                                c3089LnR11110.A01 = jA0d11110;
                                c3089LnR11110.A04 = mgy111114;
                                c3089LnR11110.A03 = c5135MhZ11110;
                                c3089LnR11110.A00 = fMax11110;
                                c3089LnR11110.A06 = mapA0N;
                                c3089LnR11110.A07 = l911114;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR11110);
                            }
                            if (!qJa.isEmpty()) {
                                long j11110 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111110 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp11110 = new C3299Lqp();
                                c3299Lqp11110.A02 = qJa;
                                c3299Lqp11110.A01 = c6403NEb;
                                c3299Lqp11110.A00 = r1111111110;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp11110);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211112 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11111 = 2J6.A0d(i2);
                                MGY mgy111115 = MGY.A0N;
                                C5135MhZ c5135MhZ11111 = A0B;
                                float fMax11111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911115 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11111 = new C3089LnR();
                                c3089LnR11111.A05 = qJa2;
                                c3089LnR11111.A02 = r211112;
                                c3089LnR11111.A01 = jA0d11111;
                                c3089LnR11111.A04 = mgy111115;
                                c3089LnR11111.A03 = c5135MhZ11111;
                                c3089LnR11111.A00 = fMax11111;
                                c3089LnR11111.A06 = mapA0N;
                                c3089LnR11111.A07 = l911115;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR11111);
                            }
                            if (!qJa.isEmpty()) {
                                long j11111 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111111 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp11111 = new C3299Lqp();
                                c3299Lqp11111.A02 = qJa;
                                c3299Lqp11111.A01 = c6403NEb;
                                c3299Lqp11111.A00 = r1111111111;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp11111);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211113 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11112 = 2J6.A0d(i2);
                            MGY mgy111116 = MGY.A0N;
                            C5135MhZ c5135MhZ11112 = A0B;
                            float fMax11112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911116 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11112 = new C3089LnR();
                            c3089LnR11112.A05 = qJa2;
                            c3089LnR11112.A02 = r211113;
                            c3089LnR11112.A01 = jA0d11112;
                            c3089LnR11112.A04 = mgy111116;
                            c3089LnR11112.A03 = c5135MhZ11112;
                            c3089LnR11112.A00 = fMax11112;
                            c3089LnR11112.A06 = mapA0N;
                            c3089LnR11112.A07 = l911116;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11112);
                        }
                        if (!qJa.isEmpty()) {
                            long j11112 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111112 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11112 = new C3299Lqp();
                            c3299Lqp11112.A02 = qJa;
                            c3299Lqp11112.A01 = c6403NEb;
                            c3299Lqp11112.A00 = r1111111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11112);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r1111111113 = 2JR.A08;
                    1S9 r1111111114 = 1S9.A06(A09);
                    1Rt r1111111115 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w14 = 18l.A0w(c3247Lpz);
                    arrayListA0w14.add(r8);
                    r3 = new 2JV(r1111111115, r1111111114, (1S9) null, (1S9) null, (2JS) null, r14, r1111111113, (5tT) null, (String) null, arrayListA0w14, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                if (qJa2 == null) {
                    qJa2 = QJa.A00;
                    if (z6) {
                    }
                }
                Integer numA0N = z7 ? AbstractC5346Mmq.A0N(r60, MGY.A10, null) : null;
                r60.A09(-1119417633, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                if (z7) {
                    if (c6403NEb == null && c6403NEb.A0l) {
                        fA03 = AbstractC5346Mmq.A03(r60, MGX.A1B);
                        fA04 = AbstractC5346Mmq.A03(r60, MGX.A1D);
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = 0.0f;
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    }
                    f2 = fA04;
                    if (!c6403NEb.A0m) {
                        f2 = 0.0f;
                    }
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    r23 = 1Rt.A02;
                    r7 = r23;
                }
                if (c6403NEb != null) {
                    function0 = c6403NEb.A0Z;
                    String str13 = c6403NEb.A0P;
                    if (function0 != null || str13 == null || !z3 || neu == null || (list = neu.A01) == null) {
                        r8 = null;
                    } else {
                        Iterator it4 = list.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it4.next();
                            String str14 = ((MPG) next).A00;
                            if (str14 != null && str14.equalsIgnoreCase("steps")) {
                                break;
                            }
                        }
                        MPG mpg2 = (MPG) next;
                        if (mpg2 == null || !mpg2.A03) {
                            r8 = null;
                        } else {
                            long jA08 = AbstractC5346Mmq.A08(r60, MGW.A0b);
                            1Rt r37 = 2QL.A04(2QL.A0Q(Fv4.A0S(r7, jA08), (1S9) null, (Float) null, ANR.A0i(), (Float) null));
                            ArrayList arrayListA0z3 = 001.A0z();
                            AbstractC1601L6u.A1R(Fv4.A0N(r4, 5H5.A00(r16, Fv4.A0S(r7, jA08))), 7HS.A1t, null, arrayListA0z3);
                            C3666Lwm c3666Lwm = new C3666Lwm();
                            c3666Lwm.A04 = r16;
                            c3666Lwm.A05 = r4;
                            c3666Lwm.A07 = function0;
                            c3666Lwm.A06 = str13;
                            c3666Lwm.A02 = -8.0f;
                            c3666Lwm.A03 = -8.0f;
                            c3666Lwm.A01 = -8.0f;
                            c3666Lwm.A00 = -8.0f;
                            c3666Lwm.A08 = false;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z3.add(c3666Lwm);
                            r8 = new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                        }
                    }
                } else {
                    r8 = null;
                }
                if (z7) {
                    mgv = this.A03;
                } else if (z5) {
                    mgv = MGV.A0l;
                } else {
                    mgv = MGV.A09;
                }
                MGY mgy111117 = MGY.A0z;
                TextUtils.TruncateAt truncateAt8 = TextUtils.TruncateAt.END;
                if (str3 != null) {
                    if (z3 && r8 == null) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        f = z3 ? 1.0f : 0.0f;
                    }
                }
                1Rt r316 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                1QN r414 = 1QN.A07;
                1RT r415 = 1RT.A03;
                GqK gqK8 = GqK.A00;
                c3489Ltt = new C3489Ltt(truncateAt8, null, r316, r414, null, r415, mgy111117, mgv, gqK8, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                m90A0L = AbstractC5346Mmq.A0L(r60);
                if (z3) {
                    c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                } else {
                    c3247Lpz = c3489Ltt;
                }
                if (z5 && z7) {
                    z10 = z ? false : true;
                }
                if (str3 == null) {
                    if (z10) {
                        c3489Ltt2 = null;
                    } else {
                        str = "";
                    }
                    if (z5 || !z3 || c3489Ltt2 == null) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = new C3247Lpz(c3489Ltt2, m90A0L);
                    }
                    if (z7 || !z8) {
                        i2 = 4;
                    } else {
                        2JS r416 = 2JS.A04;
                        ArrayList arrayListA0w15 = 18l.A0w(c3247Lpz);
                        i2 = 4;
                        AbstractC1601L6u.A1R(Fv6.A0V(Fv4.A0S(r7, 2J6.A0G()), 2J6.A07()), 7HS.A0y, AbstractC5346Mmq.A0N(r60, mgy111117, null), arrayListA0w15);
                        c3247Lpz = new 2JV(r7, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r416, (2JR) null, (5tT) null, (String) null, arrayListA0w15, false);
                    }
                    if (!z5 && z7) {
                        z11 = z ? false : true;
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11 || interfaceC6707NSb == null) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty() || !qJa.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty() && interfaceC6707NSb != null) {
                                if (c6403NEb != null || (mapA0N = c6403NEb.A0V) == null) {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211114 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11113 = 2J6.A0d(i2);
                                MGY mgy111118 = MGY.A0N;
                                C5135MhZ c5135MhZ11113 = A0B;
                                float fMax11113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911117 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11113 = new C3089LnR();
                                c3089LnR11113.A05 = qJa2;
                                c3089LnR11113.A02 = r211114;
                                c3089LnR11113.A01 = jA0d11113;
                                c3089LnR11113.A04 = mgy111118;
                                c3089LnR11113.A03 = c5135MhZ11113;
                                c3089LnR11113.A00 = fMax11113;
                                c3089LnR11113.A06 = mapA0N;
                                c3089LnR11113.A07 = l911117;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR11113);
                            }
                            if (!qJa.isEmpty()) {
                                long j11113 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111116 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp11113 = new C3299Lqp();
                                c3299Lqp11113.A02 = qJa;
                                c3299Lqp11113.A01 = c6403NEb;
                                c3299Lqp11113.A00 = r1111111116;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp11113);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211115 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11114 = 2J6.A0d(i2);
                            MGY mgy111119 = MGY.A0N;
                            C5135MhZ c5135MhZ11114 = A0B;
                            float fMax11114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911118 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11114 = new C3089LnR();
                            c3089LnR11114.A05 = qJa2;
                            c3089LnR11114.A02 = r211115;
                            c3089LnR11114.A01 = jA0d11114;
                            c3089LnR11114.A04 = mgy111119;
                            c3089LnR11114.A03 = c5135MhZ11114;
                            c3089LnR11114.A00 = fMax11114;
                            c3089LnR11114.A06 = mapA0N;
                            c3089LnR11114.A07 = l911118;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11114);
                        }
                        if (!qJa.isEmpty()) {
                            long j11114 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111117 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11114 = new C3299Lqp();
                            c3299Lqp11114.A02 = qJa;
                            c3299Lqp11114.A01 = c6403NEb;
                            c3299Lqp11114.A00 = r1111111117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11114);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2 || !(z9 || z4)) {
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r14 = 2JS.A04;
                        2JR r1111111118 = 2JR.A08;
                        1S9 r1111111119 = 1S9.A06(A09);
                        1Rt r11111111110 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w16 = 18l.A0w(c3247Lpz);
                        arrayListA0w16.add(r8);
                        r3 = new 2JV(r11111111110, r1111111119, (1S9) null, (1S9) null, (2JS) null, r14, r1111111118, (5tT) null, (String) null, arrayListA0w16, false);
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                        }
                        return r3;
                    }
                    C6527NLb c6527NLb = new C6527NLb(6, r60.A0D.A0L(0YG.class), neu, interfaceC6707NSb, this, r60, c6403NEb, z3);
                    1Rt r1 = r23;
                    if (!z7) {
                        1Rt r120 = 2QL.A0Q(r1, (1S9) null, fValueOf, (Float) null, (Float) null);
                        2JS r5 = 2JS.A04;
                        if (r8 != null) {
                            r20 = 2JR.A08;
                            r15 = 1S9.A06(A09);
                        } else {
                            r20 = null;
                            r15 = null;
                        }
                        ArrayList arrayListA0w17 = 18l.A0w(c3247Lpz);
                        if (z9) {
                            AbstractC1601L6u.A1R(2QL.A0R(Fv7.A0X(r7, AbstractC5346Mmq.A02(r60, MGW.A0a)), r5), 7HS.A0y, AbstractC5346Mmq.A0N(r60, MGY.A2p, null), arrayListA0w17);
                        }
                        if (r8 != null) {
                            arrayListA0w17.add(r8);
                        }
                        2JV r30 = new 2JV(r120, r15, (1S9) null, (1S9) null, (2JS) null, r5, r20, (5tT) null, (String) null, arrayListA0w17, false);
                        Y8J y8jA0m = AbstractC1601L6u.A0m();
                        C6612NOj c6612NOjA03 = C6612NOj.A03(c6527NLb, 160);
                        1Rt r6 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        if (str3 != null) {
                            strA0o = 0SF.A0o(strA0o, ". ", str3);
                        }
                        return AbstractC1600L6t.A0c(r30, Fv7.A0a(r6, strA0o), y8jA0m, c6612NOjA03, null);
                    }
                    1Rt r121 = Fv4.A0N(r31, 5H5.A00(r32, 2QL.A0Q(r1, (1S9) null, fValueOf, (Float) null, (Float) null)));
                    2JS r33 = 2JS.A04;
                    2JR r122 = r8 != null ? 2JR.A08 : null;
                    1S9 r123 = 1S9.A06(A09);
                    ArrayList arrayListA0w18 = 18l.A0w(c3247Lpz);
                    if (z9) {
                        AbstractC1601L6u.A1R(2QL.A0R(Fv7.A0X(r7, AbstractC5346Mmq.A02(r60, MGW.A0a)), r33), 7HS.A0y, AbstractC5346Mmq.A0N(r60, MGY.A2p, null), arrayListA0w18);
                    }
                    if (str3 != null) {
                        strA0o = 0SF.A0o(strA0o, ". ", str3);
                    }
                    float fA02 = r8 == null ? -8.0f : AbstractC5346Mmq.A02(r60, MGW.A0b) + 8.0f;
                    C3666Lwm c3666Lwm2 = new C3666Lwm();
                    c3666Lwm2.A04 = r32;
                    c3666Lwm2.A05 = r31;
                    c3666Lwm2.A07 = c6527NLb;
                    c3666Lwm2.A06 = strA0o;
                    c3666Lwm2.A02 = -8.0f;
                    c3666Lwm2.A03 = -8.0f;
                    c3666Lwm2.A01 = fA02;
                    c3666Lwm2.A00 = -8.0f;
                    c3666Lwm2.A08 = true;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Fv6.A1a(c3666Lwm2, r8, arrayListA0w18);
                    return new 2JV(r121, r123, (1S9) null, (1S9) null, (2JS) null, r33, r122, (5tT) null, (String) null, arrayListA0w18, false);
                }
                str = str3;
                MGV mgv9 = MGV.A05;
                MGY mgy1111110 = MGY.A2p;
                if (z5) {
                    i = z7 ? 2 : 1;
                }
                c3489Ltt2 = new C3489Ltt(truncateAt8, null, null, r414, null, r415, mgy1111110, mgv9, gqK8, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11115 = 2J6.A0d(i2);
                            MGY mgy1111111 = MGY.A0N;
                            C5135MhZ c5135MhZ11115 = A0B;
                            float fMax11115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911119 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11115 = new C3089LnR();
                            c3089LnR11115.A05 = qJa2;
                            c3089LnR11115.A02 = r211116;
                            c3089LnR11115.A01 = jA0d11115;
                            c3089LnR11115.A04 = mgy1111111;
                            c3089LnR11115.A03 = c5135MhZ11115;
                            c3089LnR11115.A00 = fMax11115;
                            c3089LnR11115.A06 = mapA0N;
                            c3089LnR11115.A07 = l911119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11115);
                        }
                        if (!qJa.isEmpty()) {
                            long j11115 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11115 = new C3299Lqp();
                            c3299Lqp11115.A02 = qJa;
                            c3299Lqp11115.A01 = c6403NEb;
                            c3299Lqp11115.A00 = r11111111111;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11115);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211117 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11116 = 2J6.A0d(i2);
                            MGY mgy1111112 = MGY.A0N;
                            C5135MhZ c5135MhZ11116 = A0B;
                            float fMax11116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111110 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11116 = new C3089LnR();
                            c3089LnR11116.A05 = qJa2;
                            c3089LnR11116.A02 = r211117;
                            c3089LnR11116.A01 = jA0d11116;
                            c3089LnR11116.A04 = mgy1111112;
                            c3089LnR11116.A03 = c5135MhZ11116;
                            c3089LnR11116.A00 = fMax11116;
                            c3089LnR11116.A06 = mapA0N;
                            c3089LnR11116.A07 = l9111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11116);
                        }
                        if (!qJa.isEmpty()) {
                            long j11116 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111112 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11116 = new C3299Lqp();
                            c3299Lqp11116.A02 = qJa;
                            c3299Lqp11116.A01 = c6403NEb;
                            c3299Lqp11116.A00 = r11111111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11116);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r211118 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d11117 = 2J6.A0d(i2);
                        MGY mgy1111113 = MGY.A0N;
                        C5135MhZ c5135MhZ11117 = A0B;
                        float fMax11117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR11117 = new C3089LnR();
                        c3089LnR11117.A05 = qJa2;
                        c3089LnR11117.A02 = r211118;
                        c3089LnR11117.A01 = jA0d11117;
                        c3089LnR11117.A04 = mgy1111113;
                        c3089LnR11117.A03 = c5135MhZ11117;
                        c3089LnR11117.A00 = fMax11117;
                        c3089LnR11117.A06 = mapA0N;
                        c3089LnR11117.A07 = l9111111;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR11117);
                    }
                    if (!qJa.isEmpty()) {
                        long j11117 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111113 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp11117 = new C3299Lqp();
                        c3299Lqp11117.A02 = qJa;
                        c3299Lqp11117.A01 = c6403NEb;
                        c3299Lqp11117.A00 = r11111111113;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp11117);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r11111111114 = 2JR.A08;
                1S9 r11111111115 = 1S9.A06(A09);
                1Rt r11111111116 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w19 = 18l.A0w(c3247Lpz);
                arrayListA0w19.add(r8);
                r3 = new 2JV(r11111111116, r11111111115, (1S9) null, (1S9) null, (2JS) null, r14, r11111111114, (5tT) null, (String) null, arrayListA0w19, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
                qJa = QJa.A00;
                if (z7) {
                }
                r60.A09(-1119417633, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                if (z7) {
                    if (c6403NEb == null) {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    r23 = 1Rt.A02;
                    r7 = r23;
                }
                if (c6403NEb != null) {
                    function0 = c6403NEb.A0Z;
                    String str15 = c6403NEb.A0P;
                    if (function0 != null) {
                        r8 = null;
                    } else {
                        r8 = null;
                    }
                } else {
                    r8 = null;
                }
                if (z7) {
                    mgv = this.A03;
                } else if (z5) {
                    mgv = MGV.A0l;
                } else {
                    mgv = MGV.A09;
                }
                MGY mgy1111114 = MGY.A0z;
                TextUtils.TruncateAt truncateAt9 = TextUtils.TruncateAt.END;
                if (str3 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r317 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                1QN r417 = 1QN.A07;
                1RT r418 = 1RT.A03;
                GqK gqK9 = GqK.A00;
                c3489Ltt = new C3489Ltt(truncateAt9, null, r317, r417, null, r418, mgy1111114, mgv, gqK9, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                m90A0L = AbstractC5346Mmq.A0L(r60);
                if (z3) {
                    c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                } else {
                    c3247Lpz = c3489Ltt;
                }
                if (z5) {
                }
                if (str3 == null) {
                    if (z10) {
                        c3489Ltt2 = null;
                    } else {
                        str = "";
                    }
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211119 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11118 = 2J6.A0d(i2);
                                MGY mgy1111115 = MGY.A0N;
                                C5135MhZ c5135MhZ11118 = A0B;
                                float fMax11118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9111112 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11118 = new C3089LnR();
                                c3089LnR11118.A05 = qJa2;
                                c3089LnR11118.A02 = r211119;
                                c3089LnR11118.A01 = jA0d11118;
                                c3089LnR11118.A04 = mgy1111115;
                                c3089LnR11118.A03 = c5135MhZ11118;
                                c3089LnR11118.A00 = fMax11118;
                                c3089LnR11118.A06 = mapA0N;
                                c3089LnR11118.A07 = l9111112;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR11118);
                            }
                            if (!qJa.isEmpty()) {
                                long j11118 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111117 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp11118 = new C3299Lqp();
                                c3299Lqp11118.A02 = qJa;
                                c3299Lqp11118.A01 = c6403NEb;
                                c3299Lqp11118.A00 = r11111111117;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp11118);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11119 = 2J6.A0d(i2);
                                MGY mgy1111116 = MGY.A0N;
                                C5135MhZ c5135MhZ11119 = A0B;
                                float fMax11119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9111113 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11119 = new C3089LnR();
                                c3089LnR11119.A05 = qJa2;
                                c3089LnR11119.A02 = r2111110;
                                c3089LnR11119.A01 = jA0d11119;
                                c3089LnR11119.A04 = mgy1111116;
                                c3089LnR11119.A03 = c5135MhZ11119;
                                c3089LnR11119.A00 = fMax11119;
                                c3089LnR11119.A06 = mapA0N;
                                c3089LnR11119.A07 = l9111113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR11119);
                            }
                            if (!qJa.isEmpty()) {
                                long j11119 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111118 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp11119 = new C3299Lqp();
                                c3299Lqp11119.A02 = qJa;
                                c3299Lqp11119.A01 = c6403NEb;
                                c3299Lqp11119.A00 = r11111111118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp11119);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111110 = 2J6.A0d(i2);
                            MGY mgy1111117 = MGY.A0N;
                            C5135MhZ c5135MhZ111110 = A0B;
                            float fMax111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111114 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111110 = new C3089LnR();
                            c3089LnR111110.A05 = qJa2;
                            c3089LnR111110.A02 = r2111111;
                            c3089LnR111110.A01 = jA0d111110;
                            c3089LnR111110.A04 = mgy1111117;
                            c3089LnR111110.A03 = c5135MhZ111110;
                            c3089LnR111110.A00 = fMax111110;
                            c3089LnR111110.A06 = mapA0N;
                            c3089LnR111110.A07 = l9111114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR111110);
                        }
                        if (!qJa.isEmpty()) {
                            long j111110 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111119 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp111110 = new C3299Lqp();
                            c3299Lqp111110.A02 = qJa;
                            c3299Lqp111110.A01 = c6403NEb;
                            c3299Lqp111110.A00 = r11111111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp111110);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r111111111110 = 2JR.A08;
                    1S9 r111111111111 = 1S9.A06(A09);
                    1Rt r111111111112 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w110 = 18l.A0w(c3247Lpz);
                    arrayListA0w110.add(r8);
                    r3 = new 2JV(r111111111112, r111111111111, (1S9) null, (1S9) null, (2JS) null, r14, r111111111110, (5tT) null, (String) null, arrayListA0w110, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                str = str3;
                MGV mgv10 = MGV.A05;
                MGY mgy1111118 = MGY.A2p;
                if (z5) {
                    if (z7) {
                    }
                }
                c3489Ltt2 = new C3489Ltt(truncateAt9, null, null, r417, null, r418, mgy1111118, mgv10, gqK9, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111111 = 2J6.A0d(i2);
                            MGY mgy1111119 = MGY.A0N;
                            C5135MhZ c5135MhZ111111 = A0B;
                            float fMax111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111115 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111111 = new C3089LnR();
                            c3089LnR111111.A05 = qJa2;
                            c3089LnR111111.A02 = r2111112;
                            c3089LnR111111.A01 = jA0d111111;
                            c3089LnR111111.A04 = mgy1111119;
                            c3089LnR111111.A03 = c5135MhZ111111;
                            c3089LnR111111.A00 = fMax111111;
                            c3089LnR111111.A06 = mapA0N;
                            c3089LnR111111.A07 = l9111115;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR111111);
                        }
                        if (!qJa.isEmpty()) {
                            long j111111 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111113 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp111111 = new C3299Lqp();
                            c3299Lqp111111.A02 = qJa;
                            c3299Lqp111111.A01 = c6403NEb;
                            c3299Lqp111111.A00 = r111111111113;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp111111);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111112 = 2J6.A0d(i2);
                            MGY mgy11111110 = MGY.A0N;
                            C5135MhZ c5135MhZ111112 = A0B;
                            float fMax111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111116 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111112 = new C3089LnR();
                            c3089LnR111112.A05 = qJa2;
                            c3089LnR111112.A02 = r2111113;
                            c3089LnR111112.A01 = jA0d111112;
                            c3089LnR111112.A04 = mgy11111110;
                            c3089LnR111112.A03 = c5135MhZ111112;
                            c3089LnR111112.A00 = fMax111112;
                            c3089LnR111112.A06 = mapA0N;
                            c3089LnR111112.A07 = l9111116;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR111112);
                        }
                        if (!qJa.isEmpty()) {
                            long j111112 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111114 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp111112 = new C3299Lqp();
                            c3299Lqp111112.A02 = qJa;
                            c3299Lqp111112.A01 = c6403NEb;
                            c3299Lqp111112.A00 = r111111111114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp111112);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111113 = 2J6.A0d(i2);
                        MGY mgy11111111 = MGY.A0N;
                        C5135MhZ c5135MhZ111113 = A0B;
                        float fMax111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111117 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111113 = new C3089LnR();
                        c3089LnR111113.A05 = qJa2;
                        c3089LnR111113.A02 = r2111114;
                        c3089LnR111113.A01 = jA0d111113;
                        c3089LnR111113.A04 = mgy11111111;
                        c3089LnR111113.A03 = c5135MhZ111113;
                        c3089LnR111113.A00 = fMax111113;
                        c3089LnR111113.A06 = mapA0N;
                        c3089LnR111113.A07 = l9111117;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111113);
                    }
                    if (!qJa.isEmpty()) {
                        long j111113 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r111111111115 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111113 = new C3299Lqp();
                        c3299Lqp111113.A02 = qJa;
                        c3299Lqp111113.A01 = c6403NEb;
                        c3299Lqp111113.A00 = r111111111115;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111113);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r111111111116 = 2JR.A08;
                1S9 r111111111117 = 1S9.A06(A09);
                1Rt r111111111118 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w111 = 18l.A0w(c3247Lpz);
                arrayListA0w111.add(r8);
                r3 = new 2JV(r111111111118, r111111111117, (1S9) null, (1S9) null, (2JS) null, r14, r111111111116, (5tT) null, (String) null, arrayListA0w111, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                if (z7) {
                }
                r60.A09(-1119417633, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                if (z7) {
                    if (c6403NEb == null) {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    r23 = 1Rt.A02;
                    r7 = r23;
                }
                if (c6403NEb != null) {
                    function0 = c6403NEb.A0Z;
                    String str16 = c6403NEb.A0P;
                    if (function0 != null) {
                        r8 = null;
                    } else {
                        r8 = null;
                    }
                } else {
                    r8 = null;
                }
                if (z7) {
                    mgv = this.A03;
                } else if (z5) {
                    mgv = MGV.A0l;
                } else {
                    mgv = MGV.A09;
                }
                MGY mgy11111112 = MGY.A0z;
                TextUtils.TruncateAt truncateAt10 = TextUtils.TruncateAt.END;
                if (str3 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r318 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                1QN r419 = 1QN.A07;
                1RT r4110 = 1RT.A03;
                GqK gqK10 = GqK.A00;
                c3489Ltt = new C3489Ltt(truncateAt10, null, r318, r419, null, r4110, mgy11111112, mgv, gqK10, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                m90A0L = AbstractC5346Mmq.A0L(r60);
                if (z3) {
                    c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                } else {
                    c3247Lpz = c3489Ltt;
                }
                if (z5) {
                }
                if (str3 == null) {
                    if (z10) {
                        c3489Ltt2 = null;
                    } else {
                        str = "";
                    }
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d111114 = 2J6.A0d(i2);
                                MGY mgy11111113 = MGY.A0N;
                                C5135MhZ c5135MhZ111114 = A0B;
                                float fMax111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9111118 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR111114 = new C3089LnR();
                                c3089LnR111114.A05 = qJa2;
                                c3089LnR111114.A02 = r2111115;
                                c3089LnR111114.A01 = jA0d111114;
                                c3089LnR111114.A04 = mgy11111113;
                                c3089LnR111114.A03 = c5135MhZ111114;
                                c3089LnR111114.A00 = fMax111114;
                                c3089LnR111114.A06 = mapA0N;
                                c3089LnR111114.A07 = l9111118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR111114);
                            }
                            if (!qJa.isEmpty()) {
                                long j111114 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111119 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp111114 = new C3299Lqp();
                                c3299Lqp111114.A02 = qJa;
                                c3299Lqp111114.A01 = c6403NEb;
                                c3299Lqp111114.A00 = r111111111119;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp111114);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d111115 = 2J6.A0d(i2);
                                MGY mgy11111114 = MGY.A0N;
                                C5135MhZ c5135MhZ111115 = A0B;
                                float fMax111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9111119 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR111115 = new C3089LnR();
                                c3089LnR111115.A05 = qJa2;
                                c3089LnR111115.A02 = r2111116;
                                c3089LnR111115.A01 = jA0d111115;
                                c3089LnR111115.A04 = mgy11111114;
                                c3089LnR111115.A03 = c5135MhZ111115;
                                c3089LnR111115.A00 = fMax111115;
                                c3089LnR111115.A06 = mapA0N;
                                c3089LnR111115.A07 = l9111119;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR111115);
                            }
                            if (!qJa.isEmpty()) {
                                long j111115 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111111110 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp111115 = new C3299Lqp();
                                c3299Lqp111115.A02 = qJa;
                                c3299Lqp111115.A01 = c6403NEb;
                                c3299Lqp111115.A00 = r1111111111110;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp111115);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111116 = 2J6.A0d(i2);
                            MGY mgy11111115 = MGY.A0N;
                            C5135MhZ c5135MhZ111116 = A0B;
                            float fMax111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91111110 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111116 = new C3089LnR();
                            c3089LnR111116.A05 = qJa2;
                            c3089LnR111116.A02 = r2111117;
                            c3089LnR111116.A01 = jA0d111116;
                            c3089LnR111116.A04 = mgy11111115;
                            c3089LnR111116.A03 = c5135MhZ111116;
                            c3089LnR111116.A00 = fMax111116;
                            c3089LnR111116.A06 = mapA0N;
                            c3089LnR111116.A07 = l91111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR111116);
                        }
                        if (!qJa.isEmpty()) {
                            long j111116 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp111116 = new C3299Lqp();
                            c3299Lqp111116.A02 = qJa;
                            c3299Lqp111116.A01 = c6403NEb;
                            c3299Lqp111116.A00 = r1111111111111;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp111116);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r1111111111112 = 2JR.A08;
                    1S9 r1111111111113 = 1S9.A06(A09);
                    1Rt r1111111111114 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w112 = 18l.A0w(c3247Lpz);
                    arrayListA0w112.add(r8);
                    r3 = new 2JV(r1111111111114, r1111111111113, (1S9) null, (1S9) null, (2JS) null, r14, r1111111111112, (5tT) null, (String) null, arrayListA0w112, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                str = str3;
                MGV mgv11 = MGV.A05;
                MGY mgy11111116 = MGY.A2p;
                if (z5) {
                    if (z7) {
                    }
                }
                c3489Ltt2 = new C3489Ltt(truncateAt10, null, null, r419, null, r4110, mgy11111116, mgv11, gqK10, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111117 = 2J6.A0d(i2);
                            MGY mgy11111117 = MGY.A0N;
                            C5135MhZ c5135MhZ111117 = A0B;
                            float fMax111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91111111 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111117 = new C3089LnR();
                            c3089LnR111117.A05 = qJa2;
                            c3089LnR111117.A02 = r2111118;
                            c3089LnR111117.A01 = jA0d111117;
                            c3089LnR111117.A04 = mgy11111117;
                            c3089LnR111117.A03 = c5135MhZ111117;
                            c3089LnR111117.A00 = fMax111117;
                            c3089LnR111117.A06 = mapA0N;
                            c3089LnR111117.A07 = l91111111;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR111117);
                        }
                        if (!qJa.isEmpty()) {
                            long j111117 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111115 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp111117 = new C3299Lqp();
                            c3299Lqp111117.A02 = qJa;
                            c3299Lqp111117.A01 = c6403NEb;
                            c3299Lqp111117.A00 = r1111111111115;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp111117);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111118 = 2J6.A0d(i2);
                            MGY mgy11111118 = MGY.A0N;
                            C5135MhZ c5135MhZ111118 = A0B;
                            float fMax111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91111112 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111118 = new C3089LnR();
                            c3089LnR111118.A05 = qJa2;
                            c3089LnR111118.A02 = r2111119;
                            c3089LnR111118.A01 = jA0d111118;
                            c3089LnR111118.A04 = mgy11111118;
                            c3089LnR111118.A03 = c5135MhZ111118;
                            c3089LnR111118.A00 = fMax111118;
                            c3089LnR111118.A06 = mapA0N;
                            c3089LnR111118.A07 = l91111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR111118);
                        }
                        if (!qJa.isEmpty()) {
                            long j111118 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111116 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp111118 = new C3299Lqp();
                            c3299Lqp111118.A02 = qJa;
                            c3299Lqp111118.A01 = c6403NEb;
                            c3299Lqp111118.A00 = r1111111111116;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp111118);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r21111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111119 = 2J6.A0d(i2);
                        MGY mgy11111119 = MGY.A0N;
                        C5135MhZ c5135MhZ111119 = A0B;
                        float fMax111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111113 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111119 = new C3089LnR();
                        c3089LnR111119.A05 = qJa2;
                        c3089LnR111119.A02 = r21111110;
                        c3089LnR111119.A01 = jA0d111119;
                        c3089LnR111119.A04 = mgy11111119;
                        c3089LnR111119.A03 = c5135MhZ111119;
                        c3089LnR111119.A00 = fMax111119;
                        c3089LnR111119.A06 = mapA0N;
                        c3089LnR111119.A07 = l91111113;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111119);
                    }
                    if (!qJa.isEmpty()) {
                        long j111119 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111117 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111119 = new C3299Lqp();
                        c3299Lqp111119.A02 = qJa;
                        c3299Lqp111119.A01 = c6403NEb;
                        c3299Lqp111119.A00 = r1111111111117;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111119);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r1111111111118 = 2JR.A08;
                1S9 r1111111111119 = 1S9.A06(A09);
                1Rt r11111111111110 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w113 = 18l.A0w(c3247Lpz);
                arrayListA0w113.add(r8);
                r3 = new 2JV(r11111111111110, r1111111111119, (1S9) null, (1S9) null, (2JS) null, r14, r1111111111118, (5tT) null, (String) null, arrayListA0w113, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
            }
            z8 = false;
            z9 = false;
            if (z6) {
                strA0o = this.A04;
            } else {
                strA0o = this.A04;
            }
            if (!z) {
                str3 = null;
                if (!z6) {
                    if (qJa2 == null) {
                        if (qJa == null) {
                        }
                    }
                    if (z7) {
                    }
                    r60.A09(-1119417633, 0);
                    drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                    if (z7) {
                        if (c6403NEb == null) {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        } else {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        }
                        f2 = 0.0f;
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        r23 = 1Rt.A02;
                        r7 = r23;
                    }
                    if (c6403NEb != null) {
                        function0 = c6403NEb.A0Z;
                        String str17 = c6403NEb.A0P;
                        if (function0 != null) {
                            r8 = null;
                        } else {
                            r8 = null;
                        }
                    } else {
                        r8 = null;
                    }
                    if (z7) {
                        mgv = this.A03;
                    } else if (z5) {
                        mgv = MGV.A0l;
                    } else {
                        mgv = MGV.A09;
                    }
                    MGY mgy111111110 = MGY.A0z;
                    TextUtils.TruncateAt truncateAt11 = TextUtils.TruncateAt.END;
                    if (str3 != null) {
                        if (z3) {
                            f3 = 0.0f;
                        }
                        if (z9) {
                            if (z3) {
                            }
                        }
                    }
                    1Rt r319 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                    1QN r4111 = 1QN.A07;
                    1RT r4112 = 1RT.A03;
                    GqK gqK11 = GqK.A00;
                    c3489Ltt = new C3489Ltt(truncateAt11, null, r319, r4111, null, r4112, mgy111111110, mgv, gqK11, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                    m90A0L = AbstractC5346Mmq.A0L(r60);
                    if (z3) {
                        c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                    } else {
                        c3247Lpz = c3489Ltt;
                    }
                    if (z5) {
                    }
                    if (str3 == null) {
                        if (z10) {
                            c3489Ltt2 = null;
                        } else {
                            str = "";
                        }
                        if (z5) {
                            c3247Lpz2 = c3489Ltt2;
                        } else {
                            c3247Lpz2 = c3489Ltt2;
                        }
                        if (z7) {
                            i2 = 4;
                        } else {
                            i2 = 4;
                        }
                        if (!z5) {
                        }
                        interfaceC6707NSb = this.A00;
                        if (z11) {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        } else {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (qJa2.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1111110 = 2J6.A0d(i2);
                                    MGY mgy111111111 = MGY.A0N;
                                    C5135MhZ c5135MhZ1111110 = A0B;
                                    float fMax1111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l91111114 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1111110 = new C3089LnR();
                                    c3089LnR1111110.A05 = qJa2;
                                    c3089LnR1111110.A02 = r21111111;
                                    c3089LnR1111110.A01 = jA0d1111110;
                                    c3089LnR1111110.A04 = mgy111111111;
                                    c3089LnR1111110.A03 = c5135MhZ1111110;
                                    c3089LnR1111110.A00 = fMax1111110;
                                    c3089LnR1111110.A06 = mapA0N;
                                    c3089LnR1111110.A07 = l91111114;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR1111110);
                                }
                                if (!qJa.isEmpty()) {
                                    long j1111110 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111111111111 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp1111110 = new C3299Lqp();
                                    c3299Lqp1111110.A02 = qJa;
                                    c3299Lqp1111110.A01 = c6403NEb;
                                    c3299Lqp1111110.A00 = r11111111111111;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp1111110);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            } else {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1111111 = 2J6.A0d(i2);
                                    MGY mgy111111112 = MGY.A0N;
                                    C5135MhZ c5135MhZ1111111 = A0B;
                                    float fMax1111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l91111115 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1111111 = new C3089LnR();
                                    c3089LnR1111111.A05 = qJa2;
                                    c3089LnR1111111.A02 = r21111112;
                                    c3089LnR1111111.A01 = jA0d1111111;
                                    c3089LnR1111111.A04 = mgy111111112;
                                    c3089LnR1111111.A03 = c5135MhZ1111111;
                                    c3089LnR1111111.A00 = fMax1111111;
                                    c3089LnR1111111.A06 = mapA0N;
                                    c3089LnR1111111.A07 = l91111115;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR1111111);
                                }
                                if (!qJa.isEmpty()) {
                                    long j1111111 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111111111112 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp1111111 = new C3299Lqp();
                                    c3299Lqp1111111.A02 = qJa;
                                    c3299Lqp1111111.A01 = c6403NEb;
                                    c3299Lqp1111111.A00 = r11111111111112;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp1111111);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            }
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111112 = 2J6.A0d(i2);
                                MGY mgy111111113 = MGY.A0N;
                                C5135MhZ c5135MhZ1111112 = A0B;
                                float fMax1111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91111116 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111112 = new C3089LnR();
                                c3089LnR1111112.A05 = qJa2;
                                c3089LnR1111112.A02 = r21111113;
                                c3089LnR1111112.A01 = jA0d1111112;
                                c3089LnR1111112.A04 = mgy111111113;
                                c3089LnR1111112.A03 = c5135MhZ1111112;
                                c3089LnR1111112.A00 = fMax1111112;
                                c3089LnR1111112.A06 = mapA0N;
                                c3089LnR1111112.A07 = l91111116;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1111112);
                            }
                            if (!qJa.isEmpty()) {
                                long j1111112 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111113 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1111112 = new C3299Lqp();
                                c3299Lqp1111112.A02 = qJa;
                                c3299Lqp1111112.A01 = c6403NEb;
                                c3299Lqp1111112.A00 = r11111111111113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1111112);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r14 = 2JS.A04;
                        2JR r11111111111114 = 2JR.A08;
                        1S9 r11111111111115 = 1S9.A06(A09);
                        1Rt r11111111111116 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w114 = 18l.A0w(c3247Lpz);
                        arrayListA0w114.add(r8);
                        r3 = new 2JV(r11111111111116, r11111111111115, (1S9) null, (1S9) null, (2JS) null, r14, r11111111111114, (5tT) null, (String) null, arrayListA0w114, false);
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                        }
                        return r3;
                    }
                    str = str3;
                    MGV mgv12 = MGV.A05;
                    MGY mgy111111114 = MGY.A2p;
                    if (z5) {
                        if (z7) {
                        }
                    }
                    c3489Ltt2 = new C3489Ltt(truncateAt11, null, null, r4111, null, r4112, mgy111111114, mgv12, gqK11, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111113 = 2J6.A0d(i2);
                                MGY mgy111111115 = MGY.A0N;
                                C5135MhZ c5135MhZ1111113 = A0B;
                                float fMax1111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91111117 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111113 = new C3089LnR();
                                c3089LnR1111113.A05 = qJa2;
                                c3089LnR1111113.A02 = r21111114;
                                c3089LnR1111113.A01 = jA0d1111113;
                                c3089LnR1111113.A04 = mgy111111115;
                                c3089LnR1111113.A03 = c5135MhZ1111113;
                                c3089LnR1111113.A00 = fMax1111113;
                                c3089LnR1111113.A06 = mapA0N;
                                c3089LnR1111113.A07 = l91111117;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1111113);
                            }
                            if (!qJa.isEmpty()) {
                                long j1111113 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111117 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1111113 = new C3299Lqp();
                                c3299Lqp1111113.A02 = qJa;
                                c3299Lqp1111113.A01 = c6403NEb;
                                c3299Lqp1111113.A00 = r11111111111117;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1111113);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111114 = 2J6.A0d(i2);
                                MGY mgy111111116 = MGY.A0N;
                                C5135MhZ c5135MhZ1111114 = A0B;
                                float fMax1111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91111118 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111114 = new C3089LnR();
                                c3089LnR1111114.A05 = qJa2;
                                c3089LnR1111114.A02 = r21111115;
                                c3089LnR1111114.A01 = jA0d1111114;
                                c3089LnR1111114.A04 = mgy111111116;
                                c3089LnR1111114.A03 = c5135MhZ1111114;
                                c3089LnR1111114.A00 = fMax1111114;
                                c3089LnR1111114.A06 = mapA0N;
                                c3089LnR1111114.A07 = l91111118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1111114);
                            }
                            if (!qJa.isEmpty()) {
                                long j1111114 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111118 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1111114 = new C3299Lqp();
                                c3299Lqp1111114.A02 = qJa;
                                c3299Lqp1111114.A01 = c6403NEb;
                                c3299Lqp1111114.A00 = r11111111111118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1111114);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r21111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1111115 = 2J6.A0d(i2);
                            MGY mgy111111117 = MGY.A0N;
                            C5135MhZ c5135MhZ1111115 = A0B;
                            float fMax1111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91111119 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1111115 = new C3089LnR();
                            c3089LnR1111115.A05 = qJa2;
                            c3089LnR1111115.A02 = r21111116;
                            c3089LnR1111115.A01 = jA0d1111115;
                            c3089LnR1111115.A04 = mgy111111117;
                            c3089LnR1111115.A03 = c5135MhZ1111115;
                            c3089LnR1111115.A00 = fMax1111115;
                            c3089LnR1111115.A06 = mapA0N;
                            c3089LnR1111115.A07 = l91111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR1111115);
                        }
                        if (!qJa.isEmpty()) {
                            long j1111115 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111119 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp1111115 = new C3299Lqp();
                            c3299Lqp1111115.A02 = qJa;
                            c3299Lqp1111115.A01 = c6403NEb;
                            c3299Lqp1111115.A00 = r11111111111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp1111115);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r111111111111110 = 2JR.A08;
                    1S9 r111111111111111 = 1S9.A06(A09);
                    1Rt r111111111111112 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w115 = 18l.A0w(c3247Lpz);
                    arrayListA0w115.add(r8);
                    r3 = new 2JV(r111111111111112, r111111111111111, (1S9) null, (1S9) null, (2JS) null, r14, r111111111111110, (5tT) null, (String) null, arrayListA0w115, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                qJa = QJa.A00;
                if (z7) {
                }
                r60.A09(-1119417633, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                if (z7) {
                    if (c6403NEb == null) {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    r23 = 1Rt.A02;
                    r7 = r23;
                }
                if (c6403NEb != null) {
                    function0 = c6403NEb.A0Z;
                    String str18 = c6403NEb.A0P;
                    if (function0 != null) {
                        r8 = null;
                    } else {
                        r8 = null;
                    }
                } else {
                    r8 = null;
                }
                if (z7) {
                    mgv = this.A03;
                } else if (z5) {
                    mgv = MGV.A0l;
                } else {
                    mgv = MGV.A09;
                }
                MGY mgy111111118 = MGY.A0z;
                TextUtils.TruncateAt truncateAt12 = TextUtils.TruncateAt.END;
                if (str3 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r3110 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                1QN r4113 = 1QN.A07;
                1RT r4114 = 1RT.A03;
                GqK gqK12 = GqK.A00;
                c3489Ltt = new C3489Ltt(truncateAt12, null, r3110, r4113, null, r4114, mgy111111118, mgv, gqK12, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                m90A0L = AbstractC5346Mmq.A0L(r60);
                if (z3) {
                    c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                } else {
                    c3247Lpz = c3489Ltt;
                }
                if (z5) {
                }
                if (str3 == null) {
                    if (z10) {
                        c3489Ltt2 = null;
                    } else {
                        str = "";
                    }
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111116 = 2J6.A0d(i2);
                                MGY mgy111111119 = MGY.A0N;
                                C5135MhZ c5135MhZ1111116 = A0B;
                                float fMax1111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111110 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111116 = new C3089LnR();
                                c3089LnR1111116.A05 = qJa2;
                                c3089LnR1111116.A02 = r21111117;
                                c3089LnR1111116.A01 = jA0d1111116;
                                c3089LnR1111116.A04 = mgy111111119;
                                c3089LnR1111116.A03 = c5135MhZ1111116;
                                c3089LnR1111116.A00 = fMax1111116;
                                c3089LnR1111116.A06 = mapA0N;
                                c3089LnR1111116.A07 = l911111110;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1111116);
                            }
                            if (!qJa.isEmpty()) {
                                long j1111116 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111111113 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1111116 = new C3299Lqp();
                                c3299Lqp1111116.A02 = qJa;
                                c3299Lqp1111116.A01 = c6403NEb;
                                c3299Lqp1111116.A00 = r111111111111113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1111116);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111117 = 2J6.A0d(i2);
                                MGY mgy1111111110 = MGY.A0N;
                                C5135MhZ c5135MhZ1111117 = A0B;
                                float fMax1111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111111 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111117 = new C3089LnR();
                                c3089LnR1111117.A05 = qJa2;
                                c3089LnR1111117.A02 = r21111118;
                                c3089LnR1111117.A01 = jA0d1111117;
                                c3089LnR1111117.A04 = mgy1111111110;
                                c3089LnR1111117.A03 = c5135MhZ1111117;
                                c3089LnR1111117.A00 = fMax1111117;
                                c3089LnR1111117.A06 = mapA0N;
                                c3089LnR1111117.A07 = l911111111;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1111117);
                            }
                            if (!qJa.isEmpty()) {
                                long j1111117 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111111114 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1111117 = new C3299Lqp();
                                c3299Lqp1111117.A02 = qJa;
                                c3299Lqp1111117.A01 = c6403NEb;
                                c3299Lqp1111117.A00 = r111111111111114;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1111117);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r21111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1111118 = 2J6.A0d(i2);
                            MGY mgy1111111111 = MGY.A0N;
                            C5135MhZ c5135MhZ1111118 = A0B;
                            float fMax1111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111112 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1111118 = new C3089LnR();
                            c3089LnR1111118.A05 = qJa2;
                            c3089LnR1111118.A02 = r21111119;
                            c3089LnR1111118.A01 = jA0d1111118;
                            c3089LnR1111118.A04 = mgy1111111111;
                            c3089LnR1111118.A03 = c5135MhZ1111118;
                            c3089LnR1111118.A00 = fMax1111118;
                            c3089LnR1111118.A06 = mapA0N;
                            c3089LnR1111118.A07 = l911111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR1111118);
                        }
                        if (!qJa.isEmpty()) {
                            long j1111118 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111111115 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp1111118 = new C3299Lqp();
                            c3299Lqp1111118.A02 = qJa;
                            c3299Lqp1111118.A01 = c6403NEb;
                            c3299Lqp1111118.A00 = r111111111111115;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp1111118);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r111111111111116 = 2JR.A08;
                    1S9 r111111111111117 = 1S9.A06(A09);
                    1Rt r111111111111118 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w116 = 18l.A0w(c3247Lpz);
                    arrayListA0w116.add(r8);
                    r3 = new 2JV(r111111111111118, r111111111111117, (1S9) null, (1S9) null, (2JS) null, r14, r111111111111116, (5tT) null, (String) null, arrayListA0w116, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                str = str3;
                MGV mgv13 = MGV.A05;
                MGY mgy1111111112 = MGY.A2p;
                if (z5) {
                    if (z7) {
                    }
                }
                c3489Ltt2 = new C3489Ltt(truncateAt12, null, null, r4113, null, r4114, mgy1111111112, mgv13, gqK12, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1111119 = 2J6.A0d(i2);
                            MGY mgy1111111113 = MGY.A0N;
                            C5135MhZ c5135MhZ1111119 = A0B;
                            float fMax1111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111113 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1111119 = new C3089LnR();
                            c3089LnR1111119.A05 = qJa2;
                            c3089LnR1111119.A02 = r211111110;
                            c3089LnR1111119.A01 = jA0d1111119;
                            c3089LnR1111119.A04 = mgy1111111113;
                            c3089LnR1111119.A03 = c5135MhZ1111119;
                            c3089LnR1111119.A00 = fMax1111119;
                            c3089LnR1111119.A06 = mapA0N;
                            c3089LnR1111119.A07 = l911111113;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR1111119);
                        }
                        if (!qJa.isEmpty()) {
                            long j1111119 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111111119 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp1111119 = new C3299Lqp();
                            c3299Lqp1111119.A02 = qJa;
                            c3299Lqp1111119.A01 = c6403NEb;
                            c3299Lqp1111119.A00 = r111111111111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp1111119);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111110 = 2J6.A0d(i2);
                            MGY mgy1111111114 = MGY.A0N;
                            C5135MhZ c5135MhZ11111110 = A0B;
                            float fMax11111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111114 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111110 = new C3089LnR();
                            c3089LnR11111110.A05 = qJa2;
                            c3089LnR11111110.A02 = r211111111;
                            c3089LnR11111110.A01 = jA0d11111110;
                            c3089LnR11111110.A04 = mgy1111111114;
                            c3089LnR11111110.A03 = c5135MhZ11111110;
                            c3089LnR11111110.A00 = fMax11111110;
                            c3089LnR11111110.A06 = mapA0N;
                            c3089LnR11111110.A07 = l911111114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11111110);
                        }
                        if (!qJa.isEmpty()) {
                            long j11111110 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111110 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11111110 = new C3299Lqp();
                            c3299Lqp11111110.A02 = qJa;
                            c3299Lqp11111110.A01 = c6403NEb;
                            c3299Lqp11111110.A00 = r1111111111111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11111110);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r211111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d11111111 = 2J6.A0d(i2);
                        MGY mgy1111111115 = MGY.A0N;
                        C5135MhZ c5135MhZ11111111 = A0B;
                        float fMax11111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l911111115 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR11111111 = new C3089LnR();
                        c3089LnR11111111.A05 = qJa2;
                        c3089LnR11111111.A02 = r211111112;
                        c3089LnR11111111.A01 = jA0d11111111;
                        c3089LnR11111111.A04 = mgy1111111115;
                        c3089LnR11111111.A03 = c5135MhZ11111111;
                        c3089LnR11111111.A00 = fMax11111111;
                        c3089LnR11111111.A06 = mapA0N;
                        c3089LnR11111111.A07 = l911111115;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR11111111);
                    }
                    if (!qJa.isEmpty()) {
                        long j11111111 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111111111 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp11111111 = new C3299Lqp();
                        c3299Lqp11111111.A02 = qJa;
                        c3299Lqp11111111.A01 = c6403NEb;
                        c3299Lqp11111111.A00 = r1111111111111111;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp11111111);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r1111111111111112 = 2JR.A08;
                1S9 r1111111111111113 = 1S9.A06(A09);
                1Rt r1111111111111114 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w117 = 18l.A0w(c3247Lpz);
                arrayListA0w117.add(r8);
                r3 = new 2JV(r1111111111111114, r1111111111111113, (1S9) null, (1S9) null, (2JS) null, r14, r1111111111111112, (5tT) null, (String) null, arrayListA0w117, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
            }
            str3 = null;
            if (!z6) {
                if (qJa2 == null) {
                    if (qJa == null) {
                    }
                }
                if (z7) {
                }
                r60.A09(-1119417633, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                if (z7) {
                    if (c6403NEb == null) {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    r23 = 1Rt.A02;
                    r7 = r23;
                }
                if (c6403NEb != null) {
                    function0 = c6403NEb.A0Z;
                    String str19 = c6403NEb.A0P;
                    if (function0 != null) {
                        r8 = null;
                    } else {
                        r8 = null;
                    }
                } else {
                    r8 = null;
                }
                if (z7) {
                    mgv = this.A03;
                } else if (z5) {
                    mgv = MGV.A0l;
                } else {
                    mgv = MGV.A09;
                }
                MGY mgy1111111116 = MGY.A0z;
                TextUtils.TruncateAt truncateAt13 = TextUtils.TruncateAt.END;
                if (str3 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r3111 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                1QN r4115 = 1QN.A07;
                1RT r4116 = 1RT.A03;
                GqK gqK13 = GqK.A00;
                c3489Ltt = new C3489Ltt(truncateAt13, null, r3111, r4115, null, r4116, mgy1111111116, mgv, gqK13, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                m90A0L = AbstractC5346Mmq.A0L(r60);
                if (z3) {
                    c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                } else {
                    c3247Lpz = c3489Ltt;
                }
                if (z5) {
                }
                if (str3 == null) {
                    if (z10) {
                        c3489Ltt2 = null;
                    } else {
                        str = "";
                    }
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11111112 = 2J6.A0d(i2);
                                MGY mgy1111111117 = MGY.A0N;
                                C5135MhZ c5135MhZ11111112 = A0B;
                                float fMax11111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111116 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11111112 = new C3089LnR();
                                c3089LnR11111112.A05 = qJa2;
                                c3089LnR11111112.A02 = r211111113;
                                c3089LnR11111112.A01 = jA0d11111112;
                                c3089LnR11111112.A04 = mgy1111111117;
                                c3089LnR11111112.A03 = c5135MhZ11111112;
                                c3089LnR11111112.A00 = fMax11111112;
                                c3089LnR11111112.A06 = mapA0N;
                                c3089LnR11111112.A07 = l911111116;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR11111112);
                            }
                            if (!qJa.isEmpty()) {
                                long j11111112 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111111111115 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp11111112 = new C3299Lqp();
                                c3299Lqp11111112.A02 = qJa;
                                c3299Lqp11111112.A01 = c6403NEb;
                                c3299Lqp11111112.A00 = r1111111111111115;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp11111112);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11111113 = 2J6.A0d(i2);
                                MGY mgy1111111118 = MGY.A0N;
                                C5135MhZ c5135MhZ11111113 = A0B;
                                float fMax11111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111117 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11111113 = new C3089LnR();
                                c3089LnR11111113.A05 = qJa2;
                                c3089LnR11111113.A02 = r211111114;
                                c3089LnR11111113.A01 = jA0d11111113;
                                c3089LnR11111113.A04 = mgy1111111118;
                                c3089LnR11111113.A03 = c5135MhZ11111113;
                                c3089LnR11111113.A00 = fMax11111113;
                                c3089LnR11111113.A06 = mapA0N;
                                c3089LnR11111113.A07 = l911111117;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR11111113);
                            }
                            if (!qJa.isEmpty()) {
                                long j11111113 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111111111116 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp11111113 = new C3299Lqp();
                                c3299Lqp11111113.A02 = qJa;
                                c3299Lqp11111113.A01 = c6403NEb;
                                c3299Lqp11111113.A00 = r1111111111111116;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp11111113);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111114 = 2J6.A0d(i2);
                            MGY mgy1111111119 = MGY.A0N;
                            C5135MhZ c5135MhZ11111114 = A0B;
                            float fMax11111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111118 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111114 = new C3089LnR();
                            c3089LnR11111114.A05 = qJa2;
                            c3089LnR11111114.A02 = r211111115;
                            c3089LnR11111114.A01 = jA0d11111114;
                            c3089LnR11111114.A04 = mgy1111111119;
                            c3089LnR11111114.A03 = c5135MhZ11111114;
                            c3089LnR11111114.A00 = fMax11111114;
                            c3089LnR11111114.A06 = mapA0N;
                            c3089LnR11111114.A07 = l911111118;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11111114);
                        }
                        if (!qJa.isEmpty()) {
                            long j11111114 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111117 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11111114 = new C3299Lqp();
                            c3299Lqp11111114.A02 = qJa;
                            c3299Lqp11111114.A01 = c6403NEb;
                            c3299Lqp11111114.A00 = r1111111111111117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11111114);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r1111111111111118 = 2JR.A08;
                    1S9 r1111111111111119 = 1S9.A06(A09);
                    1Rt r11111111111111110 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w118 = 18l.A0w(c3247Lpz);
                    arrayListA0w118.add(r8);
                    r3 = new 2JV(r11111111111111110, r1111111111111119, (1S9) null, (1S9) null, (2JS) null, r14, r1111111111111118, (5tT) null, (String) null, arrayListA0w118, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                str = str3;
                MGV mgv14 = MGV.A05;
                MGY mgy11111111110 = MGY.A2p;
                if (z5) {
                    if (z7) {
                    }
                }
                c3489Ltt2 = new C3489Ltt(truncateAt13, null, null, r4115, null, r4116, mgy11111111110, mgv14, gqK13, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111115 = 2J6.A0d(i2);
                            MGY mgy11111111111 = MGY.A0N;
                            C5135MhZ c5135MhZ11111115 = A0B;
                            float fMax11111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111119 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111115 = new C3089LnR();
                            c3089LnR11111115.A05 = qJa2;
                            c3089LnR11111115.A02 = r211111116;
                            c3089LnR11111115.A01 = jA0d11111115;
                            c3089LnR11111115.A04 = mgy11111111111;
                            c3089LnR11111115.A03 = c5135MhZ11111115;
                            c3089LnR11111115.A00 = fMax11111115;
                            c3089LnR11111115.A06 = mapA0N;
                            c3089LnR11111115.A07 = l911111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11111115);
                        }
                        if (!qJa.isEmpty()) {
                            long j11111115 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111111 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11111115 = new C3299Lqp();
                            c3299Lqp11111115.A02 = qJa;
                            c3299Lqp11111115.A01 = c6403NEb;
                            c3299Lqp11111115.A00 = r11111111111111111;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11111115);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111116 = 2J6.A0d(i2);
                            MGY mgy11111111112 = MGY.A0N;
                            C5135MhZ c5135MhZ11111116 = A0B;
                            float fMax11111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111110 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111116 = new C3089LnR();
                            c3089LnR11111116.A05 = qJa2;
                            c3089LnR11111116.A02 = r211111117;
                            c3089LnR11111116.A01 = jA0d11111116;
                            c3089LnR11111116.A04 = mgy11111111112;
                            c3089LnR11111116.A03 = c5135MhZ11111116;
                            c3089LnR11111116.A00 = fMax11111116;
                            c3089LnR11111116.A06 = mapA0N;
                            c3089LnR11111116.A07 = l9111111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11111116);
                        }
                        if (!qJa.isEmpty()) {
                            long j11111116 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111112 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11111116 = new C3299Lqp();
                            c3299Lqp11111116.A02 = qJa;
                            c3299Lqp11111116.A01 = c6403NEb;
                            c3299Lqp11111116.A00 = r11111111111111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11111116);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r211111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d11111117 = 2J6.A0d(i2);
                        MGY mgy11111111113 = MGY.A0N;
                        C5135MhZ c5135MhZ11111117 = A0B;
                        float fMax11111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111111 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR11111117 = new C3089LnR();
                        c3089LnR11111117.A05 = qJa2;
                        c3089LnR11111117.A02 = r211111118;
                        c3089LnR11111117.A01 = jA0d11111117;
                        c3089LnR11111117.A04 = mgy11111111113;
                        c3089LnR11111117.A03 = c5135MhZ11111117;
                        c3089LnR11111117.A00 = fMax11111117;
                        c3089LnR11111117.A06 = mapA0N;
                        c3089LnR11111117.A07 = l9111111111;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR11111117);
                    }
                    if (!qJa.isEmpty()) {
                        long j11111117 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111111111113 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp11111117 = new C3299Lqp();
                        c3299Lqp11111117.A02 = qJa;
                        c3299Lqp11111117.A01 = c6403NEb;
                        c3299Lqp11111117.A00 = r11111111111111113;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp11111117);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r11111111111111114 = 2JR.A08;
                1S9 r11111111111111115 = 1S9.A06(A09);
                1Rt r11111111111111116 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w119 = 18l.A0w(c3247Lpz);
                arrayListA0w119.add(r8);
                r3 = new 2JV(r11111111111111116, r11111111111111115, (1S9) null, (1S9) null, (2JS) null, r14, r11111111111111114, (5tT) null, (String) null, arrayListA0w119, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
            }
            qJa = QJa.A00;
            if (z7) {
            }
            r60.A09(-1119417633, 0);
            drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
            if (z7) {
                if (c6403NEb == null) {
                    fA03 = 0.0f;
                    fA04 = 0.0f;
                    if (c6403NEb == null) {
                        f2 = fA04;
                        if (!c6403NEb.A0m) {
                        }
                    }
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    fA03 = 0.0f;
                    fA04 = 0.0f;
                    if (c6403NEb == null) {
                        f2 = fA04;
                        if (!c6403NEb.A0m) {
                        }
                    }
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                }
                f2 = 0.0f;
                r7 = 1Rt.A02;
                r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
            } else {
                r23 = 1Rt.A02;
                r7 = r23;
            }
            if (c6403NEb != null) {
                function0 = c6403NEb.A0Z;
                String str110 = c6403NEb.A0P;
                if (function0 != null) {
                    r8 = null;
                } else {
                    r8 = null;
                }
            } else {
                r8 = null;
            }
            if (z7) {
                mgv = this.A03;
            } else if (z5) {
                mgv = MGV.A0l;
            } else {
                mgv = MGV.A09;
            }
            MGY mgy11111111114 = MGY.A0z;
            TextUtils.TruncateAt truncateAt14 = TextUtils.TruncateAt.END;
            if (str3 != null) {
                if (z3) {
                    f3 = 0.0f;
                }
                if (z9) {
                    if (z3) {
                    }
                }
            }
            1Rt r3112 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
            1QN r4117 = 1QN.A07;
            1RT r4118 = 1RT.A03;
            GqK gqK14 = GqK.A00;
            c3489Ltt = new C3489Ltt(truncateAt14, null, r3112, r4117, null, r4118, mgy11111111114, mgv, gqK14, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
            m90A0L = AbstractC5346Mmq.A0L(r60);
            if (z3) {
                c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
            } else {
                c3247Lpz = c3489Ltt;
            }
            if (z5) {
            }
            if (str3 == null) {
                if (z10) {
                    c3489Ltt2 = null;
                } else {
                    str = "";
                }
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111118 = 2J6.A0d(i2);
                            MGY mgy11111111115 = MGY.A0N;
                            C5135MhZ c5135MhZ11111118 = A0B;
                            float fMax11111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111112 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111118 = new C3089LnR();
                            c3089LnR11111118.A05 = qJa2;
                            c3089LnR11111118.A02 = r211111119;
                            c3089LnR11111118.A01 = jA0d11111118;
                            c3089LnR11111118.A04 = mgy11111111115;
                            c3089LnR11111118.A03 = c5135MhZ11111118;
                            c3089LnR11111118.A00 = fMax11111118;
                            c3089LnR11111118.A06 = mapA0N;
                            c3089LnR11111118.A07 = l9111111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11111118);
                        }
                        if (!qJa.isEmpty()) {
                            long j11111118 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111117 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11111118 = new C3299Lqp();
                            c3299Lqp11111118.A02 = qJa;
                            c3299Lqp11111118.A01 = c6403NEb;
                            c3299Lqp11111118.A00 = r11111111111111117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11111118);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111119 = 2J6.A0d(i2);
                            MGY mgy11111111116 = MGY.A0N;
                            C5135MhZ c5135MhZ11111119 = A0B;
                            float fMax11111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111113 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111119 = new C3089LnR();
                            c3089LnR11111119.A05 = qJa2;
                            c3089LnR11111119.A02 = r2111111110;
                            c3089LnR11111119.A01 = jA0d11111119;
                            c3089LnR11111119.A04 = mgy11111111116;
                            c3089LnR11111119.A03 = c5135MhZ11111119;
                            c3089LnR11111119.A00 = fMax11111119;
                            c3089LnR11111119.A06 = mapA0N;
                            c3089LnR11111119.A07 = l9111111113;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11111119);
                        }
                        if (!qJa.isEmpty()) {
                            long j11111119 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111118 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11111119 = new C3299Lqp();
                            c3299Lqp11111119.A02 = qJa;
                            c3299Lqp11111119.A01 = c6403NEb;
                            c3299Lqp11111119.A00 = r11111111111111118;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11111119);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111110 = 2J6.A0d(i2);
                        MGY mgy11111111117 = MGY.A0N;
                        C5135MhZ c5135MhZ111111110 = A0B;
                        float fMax111111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111114 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111110 = new C3089LnR();
                        c3089LnR111111110.A05 = qJa2;
                        c3089LnR111111110.A02 = r2111111111;
                        c3089LnR111111110.A01 = jA0d111111110;
                        c3089LnR111111110.A04 = mgy11111111117;
                        c3089LnR111111110.A03 = c5135MhZ111111110;
                        c3089LnR111111110.A00 = fMax111111110;
                        c3089LnR111111110.A06 = mapA0N;
                        c3089LnR111111110.A07 = l9111111114;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111111110);
                    }
                    if (!qJa.isEmpty()) {
                        long j111111110 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111111111119 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111111110 = new C3299Lqp();
                        c3299Lqp111111110.A02 = qJa;
                        c3299Lqp111111110.A01 = c6403NEb;
                        c3299Lqp111111110.A00 = r11111111111111119;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111111110);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r111111111111111110 = 2JR.A08;
                1S9 r111111111111111111 = 1S9.A06(A09);
                1Rt r111111111111111112 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w1110 = 18l.A0w(c3247Lpz);
                arrayListA0w1110.add(r8);
                r3 = new 2JV(r111111111111111112, r111111111111111111, (1S9) null, (1S9) null, (2JS) null, r14, r111111111111111110, (5tT) null, (String) null, arrayListA0w1110, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
            }
            str = str3;
            MGV mgv15 = MGV.A05;
            MGY mgy11111111118 = MGY.A2p;
            if (z5) {
                if (z7) {
                }
            }
            c3489Ltt2 = new C3489Ltt(truncateAt14, null, null, r4117, null, r4118, mgy11111111118, mgv15, gqK14, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
            if (z5) {
                c3247Lpz2 = c3489Ltt2;
            } else {
                c3247Lpz2 = c3489Ltt2;
            }
            if (z7) {
                i2 = 4;
            } else {
                i2 = 4;
            }
            if (!z5) {
            }
            interfaceC6707NSb = this.A00;
            if (z11) {
                qJa2 = QJa.A00;
                if (!z11) {
                    qJa = qJa2;
                }
            } else {
                qJa2 = QJa.A00;
                if (!z11) {
                    qJa = qJa2;
                }
            }
            i3 = 8;
            if (c3489Ltt2 == null) {
                i3 = 4;
                if (qJa2.isEmpty()) {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111 = 2J6.A0d(i2);
                        MGY mgy11111111119 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111 = A0B;
                        float fMax111111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111115 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111 = new C3089LnR();
                        c3089LnR111111111.A05 = qJa2;
                        c3089LnR111111111.A02 = r2111111112;
                        c3089LnR111111111.A01 = jA0d111111111;
                        c3089LnR111111111.A04 = mgy11111111119;
                        c3089LnR111111111.A03 = c5135MhZ111111111;
                        c3089LnR111111111.A00 = fMax111111111;
                        c3089LnR111111111.A06 = mapA0N;
                        c3089LnR111111111.A07 = l9111111115;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111111111);
                    }
                    if (!qJa.isEmpty()) {
                        long j111111111 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r111111111111111113 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111111111 = new C3299Lqp();
                        c3299Lqp111111111.A02 = qJa;
                        c3299Lqp111111111.A01 = c6403NEb;
                        c3299Lqp111111111.A00 = r111111111111111113;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111111111);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111112 = 2J6.A0d(i2);
                        MGY mgy111111111110 = MGY.A0N;
                        C5135MhZ c5135MhZ111111112 = A0B;
                        float fMax111111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111116 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111112 = new C3089LnR();
                        c3089LnR111111112.A05 = qJa2;
                        c3089LnR111111112.A02 = r2111111113;
                        c3089LnR111111112.A01 = jA0d111111112;
                        c3089LnR111111112.A04 = mgy111111111110;
                        c3089LnR111111112.A03 = c5135MhZ111111112;
                        c3089LnR111111112.A00 = fMax111111112;
                        c3089LnR111111112.A06 = mapA0N;
                        c3089LnR111111112.A07 = l9111111116;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111111112);
                    }
                    if (!qJa.isEmpty()) {
                        long j111111112 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r111111111111111114 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111111112 = new C3299Lqp();
                        c3299Lqp111111112.A02 = qJa;
                        c3299Lqp111111112.A01 = c6403NEb;
                        c3299Lqp111111112.A00 = r111111111111111114;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111111112);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
            } else {
                if (z7) {
                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                } else {
                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                }
                arrayListA0z = 001.A0z();
                if (z7) {
                    arrayListA0z.add(new C3672Lws());
                }
                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                if (!qJa2.isEmpty()) {
                    if (c6403NEb != null) {
                        mapA0N = 4NS.A0N();
                    } else {
                        mapA0N = 4NS.A0N();
                    }
                    1Rt r2111111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                    long jA0d111111113 = 2J6.A0d(i2);
                    MGY mgy111111111111 = MGY.A0N;
                    C5135MhZ c5135MhZ111111113 = A0B;
                    float fMax111111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                    L95 l9111111117 = new L95(33, interfaceC6707NSb, r60, this);
                    csz.A0j(mapA0N);
                    C3089LnR c3089LnR111111113 = new C3089LnR();
                    c3089LnR111111113.A05 = qJa2;
                    c3089LnR111111113.A02 = r2111111114;
                    c3089LnR111111113.A01 = jA0d111111113;
                    c3089LnR111111113.A04 = mgy111111111111;
                    c3089LnR111111113.A03 = c5135MhZ111111113;
                    c3089LnR111111113.A00 = fMax111111113;
                    c3089LnR111111113.A06 = mapA0N;
                    c3089LnR111111113.A07 = l9111111117;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3089LnR111111113);
                }
                if (!qJa.isEmpty()) {
                    long j111111113 = C3299Lqp.A03;
                    if (qJa2.isEmpty()) {
                        jA09 = Fv3.A04(i3);
                    } else {
                        jA09 = 2J6.A09();
                    }
                    1Rt r111111111111111115 = ANS.A0P(r7, jA09);
                    C3299Lqp c3299Lqp111111113 = new C3299Lqp();
                    c3299Lqp111111113.A02 = qJa;
                    c3299Lqp111111113.A01 = c6403NEb;
                    c3299Lqp111111113.A00 = r111111111111111115;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3299Lqp111111113);
                }
                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (z2) {
            }
            if (r8 == null) {
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                }
                return c3247Lpz;
            }
            r14 = 2JS.A04;
            2JR r111111111111111116 = 2JR.A08;
            1S9 r111111111111111117 = 1S9.A06(A09);
            1Rt r111111111111111118 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
            ArrayList arrayListA0w1111 = 18l.A0w(c3247Lpz);
            arrayListA0w1111.add(r8);
            r3 = new 2JV(r111111111111111118, r111111111111111117, (1S9) null, (1S9) null, (2JS) null, r14, r111111111111111116, (5tT) null, (String) null, arrayListA0w1111, false);
            if (z7) {
                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
            }
            return r3;
            qJa2 = QJa.A00;
            if (z6) {
                qJa = QJa.A00;
            } else if (qJa == null) {
                qJa = QJa.A00;
            }
            if (z7) {
            }
            r60.A09(-1119417633, 0);
            drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
            if (z7) {
                if (c6403NEb == null) {
                    fA03 = 0.0f;
                    fA04 = 0.0f;
                    if (c6403NEb == null) {
                        f2 = fA04;
                        if (!c6403NEb.A0m) {
                        }
                    }
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    fA03 = 0.0f;
                    fA04 = 0.0f;
                    if (c6403NEb == null) {
                        f2 = fA04;
                        if (!c6403NEb.A0m) {
                        }
                    }
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                }
                f2 = 0.0f;
                r7 = 1Rt.A02;
                r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
            } else {
                r23 = 1Rt.A02;
                r7 = r23;
            }
            if (c6403NEb != null) {
                function0 = c6403NEb.A0Z;
                String str111 = c6403NEb.A0P;
                if (function0 != null) {
                    r8 = null;
                } else {
                    r8 = null;
                }
            } else {
                r8 = null;
            }
            if (z7) {
                mgv = this.A03;
            } else if (z5) {
                mgv = MGV.A0l;
            } else {
                mgv = MGV.A09;
            }
            MGY mgy111111111112 = MGY.A0z;
            TextUtils.TruncateAt truncateAt15 = TextUtils.TruncateAt.END;
            if (str3 != null) {
                if (z3) {
                    f3 = 0.0f;
                }
                if (z9) {
                    if (z3) {
                    }
                }
            }
            1Rt r3113 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
            1QN r4119 = 1QN.A07;
            1RT r41110 = 1RT.A03;
            GqK gqK15 = GqK.A00;
            c3489Ltt = new C3489Ltt(truncateAt15, null, r3113, r4119, null, r41110, mgy111111111112, mgv, gqK15, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
            m90A0L = AbstractC5346Mmq.A0L(r60);
            if (z3) {
                c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
            } else {
                c3247Lpz = c3489Ltt;
            }
            if (z5) {
            }
            if (str3 == null) {
                if (z10) {
                    c3489Ltt2 = null;
                } else {
                    str = "";
                }
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111111114 = 2J6.A0d(i2);
                            MGY mgy111111111113 = MGY.A0N;
                            C5135MhZ c5135MhZ111111114 = A0B;
                            float fMax111111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111118 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111111114 = new C3089LnR();
                            c3089LnR111111114.A05 = qJa2;
                            c3089LnR111111114.A02 = r2111111115;
                            c3089LnR111111114.A01 = jA0d111111114;
                            c3089LnR111111114.A04 = mgy111111111113;
                            c3089LnR111111114.A03 = c5135MhZ111111114;
                            c3089LnR111111114.A00 = fMax111111114;
                            c3089LnR111111114.A06 = mapA0N;
                            c3089LnR111111114.A07 = l9111111118;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR111111114);
                        }
                        if (!qJa.isEmpty()) {
                            long j111111114 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111111111119 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp111111114 = new C3299Lqp();
                            c3299Lqp111111114.A02 = qJa;
                            c3299Lqp111111114.A01 = c6403NEb;
                            c3299Lqp111111114.A00 = r111111111111111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp111111114);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111111115 = 2J6.A0d(i2);
                            MGY mgy111111111114 = MGY.A0N;
                            C5135MhZ c5135MhZ111111115 = A0B;
                            float fMax111111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111119 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111111115 = new C3089LnR();
                            c3089LnR111111115.A05 = qJa2;
                            c3089LnR111111115.A02 = r2111111116;
                            c3089LnR111111115.A01 = jA0d111111115;
                            c3089LnR111111115.A04 = mgy111111111114;
                            c3089LnR111111115.A03 = c5135MhZ111111115;
                            c3089LnR111111115.A00 = fMax111111115;
                            c3089LnR111111115.A06 = mapA0N;
                            c3089LnR111111115.A07 = l9111111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR111111115);
                        }
                        if (!qJa.isEmpty()) {
                            long j111111115 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111111110 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp111111115 = new C3299Lqp();
                            c3299Lqp111111115.A02 = qJa;
                            c3299Lqp111111115.A01 = c6403NEb;
                            c3299Lqp111111115.A00 = r1111111111111111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp111111115);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111116 = 2J6.A0d(i2);
                        MGY mgy111111111115 = MGY.A0N;
                        C5135MhZ c5135MhZ111111116 = A0B;
                        float fMax111111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111111110 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111116 = new C3089LnR();
                        c3089LnR111111116.A05 = qJa2;
                        c3089LnR111111116.A02 = r2111111117;
                        c3089LnR111111116.A01 = jA0d111111116;
                        c3089LnR111111116.A04 = mgy111111111115;
                        c3089LnR111111116.A03 = c5135MhZ111111116;
                        c3089LnR111111116.A00 = fMax111111116;
                        c3089LnR111111116.A06 = mapA0N;
                        c3089LnR111111116.A07 = l91111111110;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111111116);
                    }
                    if (!qJa.isEmpty()) {
                        long j111111116 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111111111111 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111111116 = new C3299Lqp();
                        c3299Lqp111111116.A02 = qJa;
                        c3299Lqp111111116.A01 = c6403NEb;
                        c3299Lqp111111116.A00 = r1111111111111111111;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111111116);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r1111111111111111112 = 2JR.A08;
                1S9 r1111111111111111113 = 1S9.A06(A09);
                1Rt r1111111111111111114 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w1112 = 18l.A0w(c3247Lpz);
                arrayListA0w1112.add(r8);
                r3 = new 2JV(r1111111111111111114, r1111111111111111113, (1S9) null, (1S9) null, (2JS) null, r14, r1111111111111111112, (5tT) null, (String) null, arrayListA0w1112, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
            }
            str = str3;
            MGV mgv16 = MGV.A05;
            MGY mgy111111111116 = MGY.A2p;
            if (z5) {
                if (z7) {
                }
            }
            c3489Ltt2 = new C3489Ltt(truncateAt15, null, null, r4119, null, r41110, mgy111111111116, mgv16, gqK15, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
            if (z5) {
                c3247Lpz2 = c3489Ltt2;
            } else {
                c3247Lpz2 = c3489Ltt2;
            }
            if (z7) {
                i2 = 4;
            } else {
                i2 = 4;
            }
            if (!z5) {
            }
            interfaceC6707NSb = this.A00;
            if (z11) {
                qJa2 = QJa.A00;
                if (!z11) {
                    qJa = qJa2;
                }
            } else {
                qJa2 = QJa.A00;
                if (!z11) {
                    qJa = qJa2;
                }
            }
            i3 = 8;
            if (c3489Ltt2 == null) {
                i3 = 4;
                if (qJa2.isEmpty()) {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111117 = 2J6.A0d(i2);
                        MGY mgy111111111117 = MGY.A0N;
                        C5135MhZ c5135MhZ111111117 = A0B;
                        float fMax111111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111111111 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111117 = new C3089LnR();
                        c3089LnR111111117.A05 = qJa2;
                        c3089LnR111111117.A02 = r2111111118;
                        c3089LnR111111117.A01 = jA0d111111117;
                        c3089LnR111111117.A04 = mgy111111111117;
                        c3089LnR111111117.A03 = c5135MhZ111111117;
                        c3089LnR111111117.A00 = fMax111111117;
                        c3089LnR111111117.A06 = mapA0N;
                        c3089LnR111111117.A07 = l91111111111;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111111117);
                    }
                    if (!qJa.isEmpty()) {
                        long j111111117 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111111111115 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111111117 = new C3299Lqp();
                        c3299Lqp111111117.A02 = qJa;
                        c3299Lqp111111117.A01 = c6403NEb;
                        c3299Lqp111111117.A00 = r1111111111111111115;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111111117);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111118 = 2J6.A0d(i2);
                        MGY mgy111111111118 = MGY.A0N;
                        C5135MhZ c5135MhZ111111118 = A0B;
                        float fMax111111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111111112 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111118 = new C3089LnR();
                        c3089LnR111111118.A05 = qJa2;
                        c3089LnR111111118.A02 = r2111111119;
                        c3089LnR111111118.A01 = jA0d111111118;
                        c3089LnR111111118.A04 = mgy111111111118;
                        c3089LnR111111118.A03 = c5135MhZ111111118;
                        c3089LnR111111118.A00 = fMax111111118;
                        c3089LnR111111118.A06 = mapA0N;
                        c3089LnR111111118.A07 = l91111111112;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111111118);
                    }
                    if (!qJa.isEmpty()) {
                        long j111111118 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111111111116 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111111118 = new C3299Lqp();
                        c3299Lqp111111118.A02 = qJa;
                        c3299Lqp111111118.A01 = c6403NEb;
                        c3299Lqp111111118.A00 = r1111111111111111116;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111111118);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
            } else {
                if (z7) {
                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                } else {
                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                }
                arrayListA0z = 001.A0z();
                if (z7) {
                    arrayListA0z.add(new C3672Lws());
                }
                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                if (!qJa2.isEmpty()) {
                    if (c6403NEb != null) {
                        mapA0N = 4NS.A0N();
                    } else {
                        mapA0N = 4NS.A0N();
                    }
                    1Rt r21111111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                    long jA0d111111119 = 2J6.A0d(i2);
                    MGY mgy111111111119 = MGY.A0N;
                    C5135MhZ c5135MhZ111111119 = A0B;
                    float fMax111111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                    L95 l91111111113 = new L95(33, interfaceC6707NSb, r60, this);
                    csz.A0j(mapA0N);
                    C3089LnR c3089LnR111111119 = new C3089LnR();
                    c3089LnR111111119.A05 = qJa2;
                    c3089LnR111111119.A02 = r21111111110;
                    c3089LnR111111119.A01 = jA0d111111119;
                    c3089LnR111111119.A04 = mgy111111111119;
                    c3089LnR111111119.A03 = c5135MhZ111111119;
                    c3089LnR111111119.A00 = fMax111111119;
                    c3089LnR111111119.A06 = mapA0N;
                    c3089LnR111111119.A07 = l91111111113;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3089LnR111111119);
                }
                if (!qJa.isEmpty()) {
                    long j111111119 = C3299Lqp.A03;
                    if (qJa2.isEmpty()) {
                        jA09 = Fv3.A04(i3);
                    } else {
                        jA09 = 2J6.A09();
                    }
                    1Rt r1111111111111111117 = ANS.A0P(r7, jA09);
                    C3299Lqp c3299Lqp111111119 = new C3299Lqp();
                    c3299Lqp111111119.A02 = qJa;
                    c3299Lqp111111119.A01 = c6403NEb;
                    c3299Lqp111111119.A00 = r1111111111111111117;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3299Lqp111111119);
                }
                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (z2) {
            }
            if (r8 == null) {
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                }
                return c3247Lpz;
            }
            r14 = 2JS.A04;
            2JR r1111111111111111118 = 2JR.A08;
            1S9 r1111111111111111119 = 1S9.A06(A09);
            1Rt r11111111111111111110 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
            ArrayList arrayListA0w1113 = 18l.A0w(c3247Lpz);
            arrayListA0w1113.add(r8);
            r3 = new 2JV(r11111111111111111110, r1111111111111111119, (1S9) null, (1S9) null, (2JS) null, r14, r1111111111111111118, (5tT) null, (String) null, arrayListA0w1113, false);
            if (z7) {
                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
            }
            return r3;
            z5 = false;
            if (z4) {
                z6 = false;
                z7 = false;
            } else {
                z6 = false;
                z7 = false;
            }
            if (!z2) {
                z8 = false;
                z9 = false;
            } else {
                z8 = false;
                z9 = false;
            }
            if (z6) {
                strA0o = this.A04;
            } else {
                strA0o = this.A04;
            }
            if (!z) {
                str3 = null;
                if (!z6) {
                    if (qJa2 == null) {
                        if (qJa == null) {
                        }
                    }
                    if (z7) {
                    }
                    r60.A09(-1119417633, 0);
                    drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                    if (z7) {
                        if (c6403NEb == null) {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        } else {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                        }
                        f2 = 0.0f;
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        r23 = 1Rt.A02;
                        r7 = r23;
                    }
                    if (c6403NEb != null) {
                        function0 = c6403NEb.A0Z;
                        String str112 = c6403NEb.A0P;
                        if (function0 != null) {
                            r8 = null;
                        } else {
                            r8 = null;
                        }
                    } else {
                        r8 = null;
                    }
                    if (z7) {
                        mgv = this.A03;
                    } else if (z5) {
                        mgv = MGV.A0l;
                    } else {
                        mgv = MGV.A09;
                    }
                    MGY mgy1111111111110 = MGY.A0z;
                    TextUtils.TruncateAt truncateAt16 = TextUtils.TruncateAt.END;
                    if (str3 != null) {
                        if (z3) {
                            f3 = 0.0f;
                        }
                        if (z9) {
                            if (z3) {
                            }
                        }
                    }
                    1Rt r3114 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                    1QN r41111 = 1QN.A07;
                    1RT r41112 = 1RT.A03;
                    GqK gqK16 = GqK.A00;
                    c3489Ltt = new C3489Ltt(truncateAt16, null, r3114, r41111, null, r41112, mgy1111111111110, mgv, gqK16, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                    m90A0L = AbstractC5346Mmq.A0L(r60);
                    if (z3) {
                        c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                    } else {
                        c3247Lpz = c3489Ltt;
                    }
                    if (z5) {
                    }
                    if (str3 == null) {
                        if (z10) {
                            c3489Ltt2 = null;
                        } else {
                            str = "";
                        }
                        if (z5) {
                            c3247Lpz2 = c3489Ltt2;
                        } else {
                            c3247Lpz2 = c3489Ltt2;
                        }
                        if (z7) {
                            i2 = 4;
                        } else {
                            i2 = 4;
                        }
                        if (!z5) {
                        }
                        interfaceC6707NSb = this.A00;
                        if (z11) {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        } else {
                            qJa2 = QJa.A00;
                            if (!z11) {
                                qJa = qJa2;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (qJa2.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21111111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1111111110 = 2J6.A0d(i2);
                                    MGY mgy1111111111111 = MGY.A0N;
                                    C5135MhZ c5135MhZ1111111110 = A0B;
                                    float fMax1111111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l91111111114 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1111111110 = new C3089LnR();
                                    c3089LnR1111111110.A05 = qJa2;
                                    c3089LnR1111111110.A02 = r21111111111;
                                    c3089LnR1111111110.A01 = jA0d1111111110;
                                    c3089LnR1111111110.A04 = mgy1111111111111;
                                    c3089LnR1111111110.A03 = c5135MhZ1111111110;
                                    c3089LnR1111111110.A00 = fMax1111111110;
                                    c3089LnR1111111110.A06 = mapA0N;
                                    c3089LnR1111111110.A07 = l91111111114;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR1111111110);
                                }
                                if (!qJa.isEmpty()) {
                                    long j1111111110 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111111111111111111 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp1111111110 = new C3299Lqp();
                                    c3299Lqp1111111110.A02 = qJa;
                                    c3299Lqp1111111110.A01 = c6403NEb;
                                    c3299Lqp1111111110.A00 = r11111111111111111111;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp1111111110);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            } else {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3672Lws());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!qJa2.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21111111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1111111111 = 2J6.A0d(i2);
                                    MGY mgy1111111111112 = MGY.A0N;
                                    C5135MhZ c5135MhZ1111111111 = A0B;
                                    float fMax1111111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l91111111115 = new L95(33, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1111111111 = new C3089LnR();
                                    c3089LnR1111111111.A05 = qJa2;
                                    c3089LnR1111111111.A02 = r21111111112;
                                    c3089LnR1111111111.A01 = jA0d1111111111;
                                    c3089LnR1111111111.A04 = mgy1111111111112;
                                    c3089LnR1111111111.A03 = c5135MhZ1111111111;
                                    c3089LnR1111111111.A00 = fMax1111111111;
                                    c3089LnR1111111111.A06 = mapA0N;
                                    c3089LnR1111111111.A07 = l91111111115;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR1111111111);
                                }
                                if (!qJa.isEmpty()) {
                                    long j1111111111 = C3299Lqp.A03;
                                    if (qJa2.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111111111111111112 = ANS.A0P(r7, jA09);
                                    C3299Lqp c3299Lqp1111111111 = new C3299Lqp();
                                    c3299Lqp1111111111.A02 = qJa;
                                    c3299Lqp1111111111.A01 = c6403NEb;
                                    c3299Lqp1111111111.A00 = r11111111111111111112;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3299Lqp1111111111);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            }
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111111112 = 2J6.A0d(i2);
                                MGY mgy1111111111113 = MGY.A0N;
                                C5135MhZ c5135MhZ1111111112 = A0B;
                                float fMax1111111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91111111116 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111111112 = new C3089LnR();
                                c3089LnR1111111112.A05 = qJa2;
                                c3089LnR1111111112.A02 = r21111111113;
                                c3089LnR1111111112.A01 = jA0d1111111112;
                                c3089LnR1111111112.A04 = mgy1111111111113;
                                c3089LnR1111111112.A03 = c5135MhZ1111111112;
                                c3089LnR1111111112.A00 = fMax1111111112;
                                c3089LnR1111111112.A06 = mapA0N;
                                c3089LnR1111111112.A07 = l91111111116;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1111111112);
                            }
                            if (!qJa.isEmpty()) {
                                long j1111111112 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111111111113 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1111111112 = new C3299Lqp();
                                c3299Lqp1111111112.A02 = qJa;
                                c3299Lqp1111111112.A01 = c6403NEb;
                                c3299Lqp1111111112.A00 = r11111111111111111113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1111111112);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r14 = 2JS.A04;
                        2JR r11111111111111111114 = 2JR.A08;
                        1S9 r11111111111111111115 = 1S9.A06(A09);
                        1Rt r11111111111111111116 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w1114 = 18l.A0w(c3247Lpz);
                        arrayListA0w1114.add(r8);
                        r3 = new 2JV(r11111111111111111116, r11111111111111111115, (1S9) null, (1S9) null, (2JS) null, r14, r11111111111111111114, (5tT) null, (String) null, arrayListA0w1114, false);
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                        }
                        return r3;
                    }
                    str = str3;
                    MGV mgv17 = MGV.A05;
                    MGY mgy1111111111114 = MGY.A2p;
                    if (z5) {
                        if (z7) {
                        }
                    }
                    c3489Ltt2 = new C3489Ltt(truncateAt16, null, null, r41111, null, r41112, mgy1111111111114, mgv17, gqK16, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111111113 = 2J6.A0d(i2);
                                MGY mgy1111111111115 = MGY.A0N;
                                C5135MhZ c5135MhZ1111111113 = A0B;
                                float fMax1111111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91111111117 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111111113 = new C3089LnR();
                                c3089LnR1111111113.A05 = qJa2;
                                c3089LnR1111111113.A02 = r21111111114;
                                c3089LnR1111111113.A01 = jA0d1111111113;
                                c3089LnR1111111113.A04 = mgy1111111111115;
                                c3089LnR1111111113.A03 = c5135MhZ1111111113;
                                c3089LnR1111111113.A00 = fMax1111111113;
                                c3089LnR1111111113.A06 = mapA0N;
                                c3089LnR1111111113.A07 = l91111111117;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1111111113);
                            }
                            if (!qJa.isEmpty()) {
                                long j1111111113 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111111111117 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1111111113 = new C3299Lqp();
                                c3299Lqp1111111113.A02 = qJa;
                                c3299Lqp1111111113.A01 = c6403NEb;
                                c3299Lqp1111111113.A00 = r11111111111111111117;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1111111113);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111111114 = 2J6.A0d(i2);
                                MGY mgy1111111111116 = MGY.A0N;
                                C5135MhZ c5135MhZ1111111114 = A0B;
                                float fMax1111111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91111111118 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111111114 = new C3089LnR();
                                c3089LnR1111111114.A05 = qJa2;
                                c3089LnR1111111114.A02 = r21111111115;
                                c3089LnR1111111114.A01 = jA0d1111111114;
                                c3089LnR1111111114.A04 = mgy1111111111116;
                                c3089LnR1111111114.A03 = c5135MhZ1111111114;
                                c3089LnR1111111114.A00 = fMax1111111114;
                                c3089LnR1111111114.A06 = mapA0N;
                                c3089LnR1111111114.A07 = l91111111118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1111111114);
                            }
                            if (!qJa.isEmpty()) {
                                long j1111111114 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111111111118 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1111111114 = new C3299Lqp();
                                c3299Lqp1111111114.A02 = qJa;
                                c3299Lqp1111111114.A01 = c6403NEb;
                                c3299Lqp1111111114.A00 = r11111111111111111118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1111111114);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r21111111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1111111115 = 2J6.A0d(i2);
                            MGY mgy1111111111117 = MGY.A0N;
                            C5135MhZ c5135MhZ1111111115 = A0B;
                            float fMax1111111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91111111119 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1111111115 = new C3089LnR();
                            c3089LnR1111111115.A05 = qJa2;
                            c3089LnR1111111115.A02 = r21111111116;
                            c3089LnR1111111115.A01 = jA0d1111111115;
                            c3089LnR1111111115.A04 = mgy1111111111117;
                            c3089LnR1111111115.A03 = c5135MhZ1111111115;
                            c3089LnR1111111115.A00 = fMax1111111115;
                            c3089LnR1111111115.A06 = mapA0N;
                            c3089LnR1111111115.A07 = l91111111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR1111111115);
                        }
                        if (!qJa.isEmpty()) {
                            long j1111111115 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111111119 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp1111111115 = new C3299Lqp();
                            c3299Lqp1111111115.A02 = qJa;
                            c3299Lqp1111111115.A01 = c6403NEb;
                            c3299Lqp1111111115.A00 = r11111111111111111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp1111111115);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r111111111111111111110 = 2JR.A08;
                    1S9 r111111111111111111111 = 1S9.A06(A09);
                    1Rt r111111111111111111112 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w1115 = 18l.A0w(c3247Lpz);
                    arrayListA0w1115.add(r8);
                    r3 = new 2JV(r111111111111111111112, r111111111111111111111, (1S9) null, (1S9) null, (2JS) null, r14, r111111111111111111110, (5tT) null, (String) null, arrayListA0w1115, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                qJa = QJa.A00;
                if (z7) {
                }
                r60.A09(-1119417633, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                if (z7) {
                    if (c6403NEb == null) {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    r23 = 1Rt.A02;
                    r7 = r23;
                }
                if (c6403NEb != null) {
                    function0 = c6403NEb.A0Z;
                    String str113 = c6403NEb.A0P;
                    if (function0 != null) {
                        r8 = null;
                    } else {
                        r8 = null;
                    }
                } else {
                    r8 = null;
                }
                if (z7) {
                    mgv = this.A03;
                } else if (z5) {
                    mgv = MGV.A0l;
                } else {
                    mgv = MGV.A09;
                }
                MGY mgy1111111111118 = MGY.A0z;
                TextUtils.TruncateAt truncateAt17 = TextUtils.TruncateAt.END;
                if (str3 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r3115 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                1QN r41113 = 1QN.A07;
                1RT r41114 = 1RT.A03;
                GqK gqK17 = GqK.A00;
                c3489Ltt = new C3489Ltt(truncateAt17, null, r3115, r41113, null, r41114, mgy1111111111118, mgv, gqK17, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                m90A0L = AbstractC5346Mmq.A0L(r60);
                if (z3) {
                    c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                } else {
                    c3247Lpz = c3489Ltt;
                }
                if (z5) {
                }
                if (str3 == null) {
                    if (z10) {
                        c3489Ltt2 = null;
                    } else {
                        str = "";
                    }
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111111116 = 2J6.A0d(i2);
                                MGY mgy1111111111119 = MGY.A0N;
                                C5135MhZ c5135MhZ1111111116 = A0B;
                                float fMax1111111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111111110 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111111116 = new C3089LnR();
                                c3089LnR1111111116.A05 = qJa2;
                                c3089LnR1111111116.A02 = r21111111117;
                                c3089LnR1111111116.A01 = jA0d1111111116;
                                c3089LnR1111111116.A04 = mgy1111111111119;
                                c3089LnR1111111116.A03 = c5135MhZ1111111116;
                                c3089LnR1111111116.A00 = fMax1111111116;
                                c3089LnR1111111116.A06 = mapA0N;
                                c3089LnR1111111116.A07 = l911111111110;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1111111116);
                            }
                            if (!qJa.isEmpty()) {
                                long j1111111116 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111111111111113 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1111111116 = new C3299Lqp();
                                c3299Lqp1111111116.A02 = qJa;
                                c3299Lqp1111111116.A01 = c6403NEb;
                                c3299Lqp1111111116.A00 = r111111111111111111113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1111111116);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111111117 = 2J6.A0d(i2);
                                MGY mgy11111111111110 = MGY.A0N;
                                C5135MhZ c5135MhZ1111111117 = A0B;
                                float fMax1111111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111111111 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111111117 = new C3089LnR();
                                c3089LnR1111111117.A05 = qJa2;
                                c3089LnR1111111117.A02 = r21111111118;
                                c3089LnR1111111117.A01 = jA0d1111111117;
                                c3089LnR1111111117.A04 = mgy11111111111110;
                                c3089LnR1111111117.A03 = c5135MhZ1111111117;
                                c3089LnR1111111117.A00 = fMax1111111117;
                                c3089LnR1111111117.A06 = mapA0N;
                                c3089LnR1111111117.A07 = l911111111111;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR1111111117);
                            }
                            if (!qJa.isEmpty()) {
                                long j1111111117 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111111111111114 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp1111111117 = new C3299Lqp();
                                c3299Lqp1111111117.A02 = qJa;
                                c3299Lqp1111111117.A01 = c6403NEb;
                                c3299Lqp1111111117.A00 = r111111111111111111114;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp1111111117);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r21111111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1111111118 = 2J6.A0d(i2);
                            MGY mgy11111111111111 = MGY.A0N;
                            C5135MhZ c5135MhZ1111111118 = A0B;
                            float fMax1111111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111111112 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1111111118 = new C3089LnR();
                            c3089LnR1111111118.A05 = qJa2;
                            c3089LnR1111111118.A02 = r21111111119;
                            c3089LnR1111111118.A01 = jA0d1111111118;
                            c3089LnR1111111118.A04 = mgy11111111111111;
                            c3089LnR1111111118.A03 = c5135MhZ1111111118;
                            c3089LnR1111111118.A00 = fMax1111111118;
                            c3089LnR1111111118.A06 = mapA0N;
                            c3089LnR1111111118.A07 = l911111111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR1111111118);
                        }
                        if (!qJa.isEmpty()) {
                            long j1111111118 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111111111111115 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp1111111118 = new C3299Lqp();
                            c3299Lqp1111111118.A02 = qJa;
                            c3299Lqp1111111118.A01 = c6403NEb;
                            c3299Lqp1111111118.A00 = r111111111111111111115;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp1111111118);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r111111111111111111116 = 2JR.A08;
                    1S9 r111111111111111111117 = 1S9.A06(A09);
                    1Rt r111111111111111111118 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w1116 = 18l.A0w(c3247Lpz);
                    arrayListA0w1116.add(r8);
                    r3 = new 2JV(r111111111111111111118, r111111111111111111117, (1S9) null, (1S9) null, (2JS) null, r14, r111111111111111111116, (5tT) null, (String) null, arrayListA0w1116, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                str = str3;
                MGV mgv18 = MGV.A05;
                MGY mgy11111111111112 = MGY.A2p;
                if (z5) {
                    if (z7) {
                    }
                }
                c3489Ltt2 = new C3489Ltt(truncateAt17, null, null, r41113, null, r41114, mgy11111111111112, mgv18, gqK17, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1111111119 = 2J6.A0d(i2);
                            MGY mgy11111111111113 = MGY.A0N;
                            C5135MhZ c5135MhZ1111111119 = A0B;
                            float fMax1111111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111111113 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1111111119 = new C3089LnR();
                            c3089LnR1111111119.A05 = qJa2;
                            c3089LnR1111111119.A02 = r211111111110;
                            c3089LnR1111111119.A01 = jA0d1111111119;
                            c3089LnR1111111119.A04 = mgy11111111111113;
                            c3089LnR1111111119.A03 = c5135MhZ1111111119;
                            c3089LnR1111111119.A00 = fMax1111111119;
                            c3089LnR1111111119.A06 = mapA0N;
                            c3089LnR1111111119.A07 = l911111111113;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR1111111119);
                        }
                        if (!qJa.isEmpty()) {
                            long j1111111119 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111111111111119 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp1111111119 = new C3299Lqp();
                            c3299Lqp1111111119.A02 = qJa;
                            c3299Lqp1111111119.A01 = c6403NEb;
                            c3299Lqp1111111119.A00 = r111111111111111111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp1111111119);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111111110 = 2J6.A0d(i2);
                            MGY mgy11111111111114 = MGY.A0N;
                            C5135MhZ c5135MhZ11111111110 = A0B;
                            float fMax11111111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111111114 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111111110 = new C3089LnR();
                            c3089LnR11111111110.A05 = qJa2;
                            c3089LnR11111111110.A02 = r211111111111;
                            c3089LnR11111111110.A01 = jA0d11111111110;
                            c3089LnR11111111110.A04 = mgy11111111111114;
                            c3089LnR11111111110.A03 = c5135MhZ11111111110;
                            c3089LnR11111111110.A00 = fMax11111111110;
                            c3089LnR11111111110.A06 = mapA0N;
                            c3089LnR11111111110.A07 = l911111111114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11111111110);
                        }
                        if (!qJa.isEmpty()) {
                            long j11111111110 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111111111110 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11111111110 = new C3299Lqp();
                            c3299Lqp11111111110.A02 = qJa;
                            c3299Lqp11111111110.A01 = c6403NEb;
                            c3299Lqp11111111110.A00 = r1111111111111111111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11111111110);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r211111111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d11111111111 = 2J6.A0d(i2);
                        MGY mgy11111111111115 = MGY.A0N;
                        C5135MhZ c5135MhZ11111111111 = A0B;
                        float fMax11111111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l911111111115 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR11111111111 = new C3089LnR();
                        c3089LnR11111111111.A05 = qJa2;
                        c3089LnR11111111111.A02 = r211111111112;
                        c3089LnR11111111111.A01 = jA0d11111111111;
                        c3089LnR11111111111.A04 = mgy11111111111115;
                        c3089LnR11111111111.A03 = c5135MhZ11111111111;
                        c3089LnR11111111111.A00 = fMax11111111111;
                        c3089LnR11111111111.A06 = mapA0N;
                        c3089LnR11111111111.A07 = l911111111115;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR11111111111);
                    }
                    if (!qJa.isEmpty()) {
                        long j11111111111 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111111111111111 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp11111111111 = new C3299Lqp();
                        c3299Lqp11111111111.A02 = qJa;
                        c3299Lqp11111111111.A01 = c6403NEb;
                        c3299Lqp11111111111.A00 = r1111111111111111111111;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp11111111111);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r1111111111111111111112 = 2JR.A08;
                1S9 r1111111111111111111113 = 1S9.A06(A09);
                1Rt r1111111111111111111114 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w1117 = 18l.A0w(c3247Lpz);
                arrayListA0w1117.add(r8);
                r3 = new 2JV(r1111111111111111111114, r1111111111111111111113, (1S9) null, (1S9) null, (2JS) null, r14, r1111111111111111111112, (5tT) null, (String) null, arrayListA0w1117, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
            }
            str3 = null;
            if (!z6) {
                if (qJa2 == null) {
                    if (qJa == null) {
                    }
                }
                if (z7) {
                }
                r60.A09(-1119417633, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
                if (z7) {
                    if (c6403NEb == null) {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    r23 = 1Rt.A02;
                    r7 = r23;
                }
                if (c6403NEb != null) {
                    function0 = c6403NEb.A0Z;
                    String str114 = c6403NEb.A0P;
                    if (function0 != null) {
                        r8 = null;
                    } else {
                        r8 = null;
                    }
                } else {
                    r8 = null;
                }
                if (z7) {
                    mgv = this.A03;
                } else if (z5) {
                    mgv = MGV.A0l;
                } else {
                    mgv = MGV.A09;
                }
                MGY mgy11111111111116 = MGY.A0z;
                TextUtils.TruncateAt truncateAt18 = TextUtils.TruncateAt.END;
                if (str3 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r3116 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
                1QN r41115 = 1QN.A07;
                1RT r41116 = 1RT.A03;
                GqK gqK18 = GqK.A00;
                c3489Ltt = new C3489Ltt(truncateAt18, null, r3116, r41115, null, r41116, mgy11111111111116, mgv, gqK18, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                m90A0L = AbstractC5346Mmq.A0L(r60);
                if (z3) {
                    c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
                } else {
                    c3247Lpz = c3489Ltt;
                }
                if (z5) {
                }
                if (str3 == null) {
                    if (z10) {
                        c3489Ltt2 = null;
                    } else {
                        str = "";
                    }
                    if (z5) {
                        c3247Lpz2 = c3489Ltt2;
                    } else {
                        c3247Lpz2 = c3489Ltt2;
                    }
                    if (z7) {
                        i2 = 4;
                    } else {
                        i2 = 4;
                    }
                    if (!z5) {
                    }
                    interfaceC6707NSb = this.A00;
                    if (z11) {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    } else {
                        qJa2 = QJa.A00;
                        if (!z11) {
                            qJa = qJa2;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (qJa2.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211111111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11111111112 = 2J6.A0d(i2);
                                MGY mgy11111111111117 = MGY.A0N;
                                C5135MhZ c5135MhZ11111111112 = A0B;
                                float fMax11111111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111111116 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11111111112 = new C3089LnR();
                                c3089LnR11111111112.A05 = qJa2;
                                c3089LnR11111111112.A02 = r211111111113;
                                c3089LnR11111111112.A01 = jA0d11111111112;
                                c3089LnR11111111112.A04 = mgy11111111111117;
                                c3089LnR11111111112.A03 = c5135MhZ11111111112;
                                c3089LnR11111111112.A00 = fMax11111111112;
                                c3089LnR11111111112.A06 = mapA0N;
                                c3089LnR11111111112.A07 = l911111111116;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR11111111112);
                            }
                            if (!qJa.isEmpty()) {
                                long j11111111112 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111111111111111115 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp11111111112 = new C3299Lqp();
                                c3299Lqp11111111112.A02 = qJa;
                                c3299Lqp11111111112.A01 = c6403NEb;
                                c3299Lqp11111111112.A00 = r1111111111111111111115;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp11111111112);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3672Lws());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!qJa2.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211111111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11111111113 = 2J6.A0d(i2);
                                MGY mgy11111111111118 = MGY.A0N;
                                C5135MhZ c5135MhZ11111111113 = A0B;
                                float fMax11111111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111111117 = new L95(33, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11111111113 = new C3089LnR();
                                c3089LnR11111111113.A05 = qJa2;
                                c3089LnR11111111113.A02 = r211111111114;
                                c3089LnR11111111113.A01 = jA0d11111111113;
                                c3089LnR11111111113.A04 = mgy11111111111118;
                                c3089LnR11111111113.A03 = c5135MhZ11111111113;
                                c3089LnR11111111113.A00 = fMax11111111113;
                                c3089LnR11111111113.A06 = mapA0N;
                                c3089LnR11111111113.A07 = l911111111117;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3089LnR11111111113);
                            }
                            if (!qJa.isEmpty()) {
                                long j11111111113 = C3299Lqp.A03;
                                if (qJa2.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111111111111111116 = ANS.A0P(r7, jA09);
                                C3299Lqp c3299Lqp11111111113 = new C3299Lqp();
                                c3299Lqp11111111113.A02 = qJa;
                                c3299Lqp11111111113.A01 = c6403NEb;
                                c3299Lqp11111111113.A00 = r1111111111111111111116;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3299Lqp11111111113);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111111114 = 2J6.A0d(i2);
                            MGY mgy11111111111119 = MGY.A0N;
                            C5135MhZ c5135MhZ11111111114 = A0B;
                            float fMax11111111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111111118 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111111114 = new C3089LnR();
                            c3089LnR11111111114.A05 = qJa2;
                            c3089LnR11111111114.A02 = r211111111115;
                            c3089LnR11111111114.A01 = jA0d11111111114;
                            c3089LnR11111111114.A04 = mgy11111111111119;
                            c3089LnR11111111114.A03 = c5135MhZ11111111114;
                            c3089LnR11111111114.A00 = fMax11111111114;
                            c3089LnR11111111114.A06 = mapA0N;
                            c3089LnR11111111114.A07 = l911111111118;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11111111114);
                        }
                        if (!qJa.isEmpty()) {
                            long j11111111114 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111111111117 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11111111114 = new C3299Lqp();
                            c3299Lqp11111111114.A02 = qJa;
                            c3299Lqp11111111114.A01 = c6403NEb;
                            c3299Lqp11111111114.A00 = r1111111111111111111117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11111111114);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r14 = 2JS.A04;
                    2JR r1111111111111111111118 = 2JR.A08;
                    1S9 r1111111111111111111119 = 1S9.A06(A09);
                    1Rt r11111111111111111111110 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w1118 = 18l.A0w(c3247Lpz);
                    arrayListA0w1118.add(r8);
                    r3 = new 2JV(r11111111111111111111110, r1111111111111111111119, (1S9) null, (1S9) null, (2JS) null, r14, r1111111111111111111118, (5tT) null, (String) null, arrayListA0w1118, false);
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                    }
                    return r3;
                }
                str = str3;
                MGV mgv19 = MGV.A05;
                MGY mgy111111111111110 = MGY.A2p;
                if (z5) {
                    if (z7) {
                    }
                }
                c3489Ltt2 = new C3489Ltt(truncateAt18, null, null, r41115, null, r41116, mgy111111111111110, mgv19, gqK18, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111111115 = 2J6.A0d(i2);
                            MGY mgy111111111111111 = MGY.A0N;
                            C5135MhZ c5135MhZ11111111115 = A0B;
                            float fMax11111111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111111119 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111111115 = new C3089LnR();
                            c3089LnR11111111115.A05 = qJa2;
                            c3089LnR11111111115.A02 = r211111111116;
                            c3089LnR11111111115.A01 = jA0d11111111115;
                            c3089LnR11111111115.A04 = mgy111111111111111;
                            c3089LnR11111111115.A03 = c5135MhZ11111111115;
                            c3089LnR11111111115.A00 = fMax11111111115;
                            c3089LnR11111111115.A06 = mapA0N;
                            c3089LnR11111111115.A07 = l911111111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11111111115);
                        }
                        if (!qJa.isEmpty()) {
                            long j11111111115 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111111111111 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11111111115 = new C3299Lqp();
                            c3299Lqp11111111115.A02 = qJa;
                            c3299Lqp11111111115.A01 = c6403NEb;
                            c3299Lqp11111111115.A00 = r11111111111111111111111;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11111111115);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111111116 = 2J6.A0d(i2);
                            MGY mgy111111111111112 = MGY.A0N;
                            C5135MhZ c5135MhZ11111111116 = A0B;
                            float fMax11111111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111111110 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111111116 = new C3089LnR();
                            c3089LnR11111111116.A05 = qJa2;
                            c3089LnR11111111116.A02 = r211111111117;
                            c3089LnR11111111116.A01 = jA0d11111111116;
                            c3089LnR11111111116.A04 = mgy111111111111112;
                            c3089LnR11111111116.A03 = c5135MhZ11111111116;
                            c3089LnR11111111116.A00 = fMax11111111116;
                            c3089LnR11111111116.A06 = mapA0N;
                            c3089LnR11111111116.A07 = l9111111111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11111111116);
                        }
                        if (!qJa.isEmpty()) {
                            long j11111111116 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111111111112 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11111111116 = new C3299Lqp();
                            c3299Lqp11111111116.A02 = qJa;
                            c3299Lqp11111111116.A01 = c6403NEb;
                            c3299Lqp11111111116.A00 = r11111111111111111111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11111111116);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r211111111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d11111111117 = 2J6.A0d(i2);
                        MGY mgy111111111111113 = MGY.A0N;
                        C5135MhZ c5135MhZ11111111117 = A0B;
                        float fMax11111111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111111111 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR11111111117 = new C3089LnR();
                        c3089LnR11111111117.A05 = qJa2;
                        c3089LnR11111111117.A02 = r211111111118;
                        c3089LnR11111111117.A01 = jA0d11111111117;
                        c3089LnR11111111117.A04 = mgy111111111111113;
                        c3089LnR11111111117.A03 = c5135MhZ11111111117;
                        c3089LnR11111111117.A00 = fMax11111111117;
                        c3089LnR11111111117.A06 = mapA0N;
                        c3089LnR11111111117.A07 = l9111111111111;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR11111111117);
                    }
                    if (!qJa.isEmpty()) {
                        long j11111111117 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111111111111111113 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp11111111117 = new C3299Lqp();
                        c3299Lqp11111111117.A02 = qJa;
                        c3299Lqp11111111117.A01 = c6403NEb;
                        c3299Lqp11111111117.A00 = r11111111111111111111113;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp11111111117);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r11111111111111111111114 = 2JR.A08;
                1S9 r11111111111111111111115 = 1S9.A06(A09);
                1Rt r11111111111111111111116 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w1119 = 18l.A0w(c3247Lpz);
                arrayListA0w1119.add(r8);
                r3 = new 2JV(r11111111111111111111116, r11111111111111111111115, (1S9) null, (1S9) null, (2JS) null, r14, r11111111111111111111114, (5tT) null, (String) null, arrayListA0w1119, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
            }
            qJa = QJa.A00;
            if (z7) {
            }
            r60.A09(-1119417633, 0);
            drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
            if (z7) {
                if (c6403NEb == null) {
                    fA03 = 0.0f;
                    fA04 = 0.0f;
                    if (c6403NEb == null) {
                        f2 = fA04;
                        if (!c6403NEb.A0m) {
                        }
                    }
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    fA03 = 0.0f;
                    fA04 = 0.0f;
                    if (c6403NEb == null) {
                        f2 = fA04;
                        if (!c6403NEb.A0m) {
                        }
                    }
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                }
                f2 = 0.0f;
                r7 = 1Rt.A02;
                r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
            } else {
                r23 = 1Rt.A02;
                r7 = r23;
            }
            if (c6403NEb != null) {
                function0 = c6403NEb.A0Z;
                String str115 = c6403NEb.A0P;
                if (function0 != null) {
                    r8 = null;
                } else {
                    r8 = null;
                }
            } else {
                r8 = null;
            }
            if (z7) {
                mgv = this.A03;
            } else if (z5) {
                mgv = MGV.A0l;
            } else {
                mgv = MGV.A09;
            }
            MGY mgy111111111111114 = MGY.A0z;
            TextUtils.TruncateAt truncateAt19 = TextUtils.TruncateAt.END;
            if (str3 != null) {
                if (z3) {
                    f3 = 0.0f;
                }
                if (z9) {
                    if (z3) {
                    }
                }
            }
            1Rt r3117 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
            1QN r41117 = 1QN.A07;
            1RT r41118 = 1RT.A03;
            GqK gqK19 = GqK.A00;
            c3489Ltt = new C3489Ltt(truncateAt19, null, r3117, r41117, null, r41118, mgy111111111111114, mgv, gqK19, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
            m90A0L = AbstractC5346Mmq.A0L(r60);
            if (z3) {
                c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
            } else {
                c3247Lpz = c3489Ltt;
            }
            if (z5) {
            }
            if (str3 == null) {
                if (z10) {
                    c3489Ltt2 = null;
                } else {
                    str = "";
                }
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111111118 = 2J6.A0d(i2);
                            MGY mgy111111111111115 = MGY.A0N;
                            C5135MhZ c5135MhZ11111111118 = A0B;
                            float fMax11111111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111111112 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111111118 = new C3089LnR();
                            c3089LnR11111111118.A05 = qJa2;
                            c3089LnR11111111118.A02 = r211111111119;
                            c3089LnR11111111118.A01 = jA0d11111111118;
                            c3089LnR11111111118.A04 = mgy111111111111115;
                            c3089LnR11111111118.A03 = c5135MhZ11111111118;
                            c3089LnR11111111118.A00 = fMax11111111118;
                            c3089LnR11111111118.A06 = mapA0N;
                            c3089LnR11111111118.A07 = l9111111111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11111111118);
                        }
                        if (!qJa.isEmpty()) {
                            long j11111111118 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111111111117 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11111111118 = new C3299Lqp();
                            c3299Lqp11111111118.A02 = qJa;
                            c3299Lqp11111111118.A01 = c6403NEb;
                            c3299Lqp11111111118.A00 = r11111111111111111111117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11111111118);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111111119 = 2J6.A0d(i2);
                            MGY mgy111111111111116 = MGY.A0N;
                            C5135MhZ c5135MhZ11111111119 = A0B;
                            float fMax11111111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111111113 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111111119 = new C3089LnR();
                            c3089LnR11111111119.A05 = qJa2;
                            c3089LnR11111111119.A02 = r2111111111110;
                            c3089LnR11111111119.A01 = jA0d11111111119;
                            c3089LnR11111111119.A04 = mgy111111111111116;
                            c3089LnR11111111119.A03 = c5135MhZ11111111119;
                            c3089LnR11111111119.A00 = fMax11111111119;
                            c3089LnR11111111119.A06 = mapA0N;
                            c3089LnR11111111119.A07 = l9111111111113;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR11111111119);
                        }
                        if (!qJa.isEmpty()) {
                            long j11111111119 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111111111118 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp11111111119 = new C3299Lqp();
                            c3299Lqp11111111119.A02 = qJa;
                            c3299Lqp11111111119.A01 = c6403NEb;
                            c3299Lqp11111111119.A00 = r11111111111111111111118;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp11111111119);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111110 = 2J6.A0d(i2);
                        MGY mgy111111111111117 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111110 = A0B;
                        float fMax111111111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111111114 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111110 = new C3089LnR();
                        c3089LnR111111111110.A05 = qJa2;
                        c3089LnR111111111110.A02 = r2111111111111;
                        c3089LnR111111111110.A01 = jA0d111111111110;
                        c3089LnR111111111110.A04 = mgy111111111111117;
                        c3089LnR111111111110.A03 = c5135MhZ111111111110;
                        c3089LnR111111111110.A00 = fMax111111111110;
                        c3089LnR111111111110.A06 = mapA0N;
                        c3089LnR111111111110.A07 = l9111111111114;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111111111110);
                    }
                    if (!qJa.isEmpty()) {
                        long j111111111110 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111111111111111119 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111111111110 = new C3299Lqp();
                        c3299Lqp111111111110.A02 = qJa;
                        c3299Lqp111111111110.A01 = c6403NEb;
                        c3299Lqp111111111110.A00 = r11111111111111111111119;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111111111110);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r111111111111111111111110 = 2JR.A08;
                1S9 r111111111111111111111111 = 1S9.A06(A09);
                1Rt r111111111111111111111112 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w11110 = 18l.A0w(c3247Lpz);
                arrayListA0w11110.add(r8);
                r3 = new 2JV(r111111111111111111111112, r111111111111111111111111, (1S9) null, (1S9) null, (2JS) null, r14, r111111111111111111111110, (5tT) null, (String) null, arrayListA0w11110, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
            }
            str = str3;
            MGV mgv110 = MGV.A05;
            MGY mgy111111111111118 = MGY.A2p;
            if (z5) {
                if (z7) {
                }
            }
            c3489Ltt2 = new C3489Ltt(truncateAt19, null, null, r41117, null, r41118, mgy111111111111118, mgv110, gqK19, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
            if (z5) {
                c3247Lpz2 = c3489Ltt2;
            } else {
                c3247Lpz2 = c3489Ltt2;
            }
            if (z7) {
                i2 = 4;
            } else {
                i2 = 4;
            }
            if (!z5) {
            }
            interfaceC6707NSb = this.A00;
            if (z11) {
                qJa2 = QJa.A00;
                if (!z11) {
                    qJa = qJa2;
                }
            } else {
                qJa2 = QJa.A00;
                if (!z11) {
                    qJa = qJa2;
                }
            }
            i3 = 8;
            if (c3489Ltt2 == null) {
                i3 = 4;
                if (qJa2.isEmpty()) {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111111 = 2J6.A0d(i2);
                        MGY mgy111111111111119 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111111 = A0B;
                        float fMax111111111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111111115 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111111 = new C3089LnR();
                        c3089LnR111111111111.A05 = qJa2;
                        c3089LnR111111111111.A02 = r2111111111112;
                        c3089LnR111111111111.A01 = jA0d111111111111;
                        c3089LnR111111111111.A04 = mgy111111111111119;
                        c3089LnR111111111111.A03 = c5135MhZ111111111111;
                        c3089LnR111111111111.A00 = fMax111111111111;
                        c3089LnR111111111111.A06 = mapA0N;
                        c3089LnR111111111111.A07 = l9111111111115;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111111111111);
                    }
                    if (!qJa.isEmpty()) {
                        long j111111111111 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r111111111111111111111113 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111111111111 = new C3299Lqp();
                        c3299Lqp111111111111.A02 = qJa;
                        c3299Lqp111111111111.A01 = c6403NEb;
                        c3299Lqp111111111111.A00 = r111111111111111111111113;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111111111111);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111112 = 2J6.A0d(i2);
                        MGY mgy1111111111111110 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111112 = A0B;
                        float fMax111111111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111111116 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111112 = new C3089LnR();
                        c3089LnR111111111112.A05 = qJa2;
                        c3089LnR111111111112.A02 = r2111111111113;
                        c3089LnR111111111112.A01 = jA0d111111111112;
                        c3089LnR111111111112.A04 = mgy1111111111111110;
                        c3089LnR111111111112.A03 = c5135MhZ111111111112;
                        c3089LnR111111111112.A00 = fMax111111111112;
                        c3089LnR111111111112.A06 = mapA0N;
                        c3089LnR111111111112.A07 = l9111111111116;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111111111112);
                    }
                    if (!qJa.isEmpty()) {
                        long j111111111112 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r111111111111111111111114 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111111111112 = new C3299Lqp();
                        c3299Lqp111111111112.A02 = qJa;
                        c3299Lqp111111111112.A01 = c6403NEb;
                        c3299Lqp111111111112.A00 = r111111111111111111111114;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111111111112);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
            } else {
                if (z7) {
                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                } else {
                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                }
                arrayListA0z = 001.A0z();
                if (z7) {
                    arrayListA0z.add(new C3672Lws());
                }
                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                if (!qJa2.isEmpty()) {
                    if (c6403NEb != null) {
                        mapA0N = 4NS.A0N();
                    } else {
                        mapA0N = 4NS.A0N();
                    }
                    1Rt r2111111111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                    long jA0d111111111113 = 2J6.A0d(i2);
                    MGY mgy1111111111111111 = MGY.A0N;
                    C5135MhZ c5135MhZ111111111113 = A0B;
                    float fMax111111111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                    L95 l9111111111117 = new L95(33, interfaceC6707NSb, r60, this);
                    csz.A0j(mapA0N);
                    C3089LnR c3089LnR111111111113 = new C3089LnR();
                    c3089LnR111111111113.A05 = qJa2;
                    c3089LnR111111111113.A02 = r2111111111114;
                    c3089LnR111111111113.A01 = jA0d111111111113;
                    c3089LnR111111111113.A04 = mgy1111111111111111;
                    c3089LnR111111111113.A03 = c5135MhZ111111111113;
                    c3089LnR111111111113.A00 = fMax111111111113;
                    c3089LnR111111111113.A06 = mapA0N;
                    c3089LnR111111111113.A07 = l9111111111117;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3089LnR111111111113);
                }
                if (!qJa.isEmpty()) {
                    long j111111111113 = C3299Lqp.A03;
                    if (qJa2.isEmpty()) {
                        jA09 = Fv3.A04(i3);
                    } else {
                        jA09 = 2J6.A09();
                    }
                    1Rt r111111111111111111111115 = ANS.A0P(r7, jA09);
                    C3299Lqp c3299Lqp111111111113 = new C3299Lqp();
                    c3299Lqp111111111113.A02 = qJa;
                    c3299Lqp111111111113.A01 = c6403NEb;
                    c3299Lqp111111111113.A00 = r111111111111111111111115;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3299Lqp111111111113);
                }
                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (z2) {
            }
            if (r8 == null) {
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                }
                return c3247Lpz;
            }
            r14 = 2JS.A04;
            2JR r111111111111111111111116 = 2JR.A08;
            1S9 r111111111111111111111117 = 1S9.A06(A09);
            1Rt r111111111111111111111118 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
            ArrayList arrayListA0w11111 = 18l.A0w(c3247Lpz);
            arrayListA0w11111.add(r8);
            r3 = new 2JV(r111111111111111111111118, r111111111111111111111117, (1S9) null, (1S9) null, (2JS) null, r14, r111111111111111111111116, (5tT) null, (String) null, arrayListA0w11111, false);
            if (z7) {
                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
            }
            return r3;
            qJa2 = QJa.A00;
            if (z6) {
                qJa = QJa.A00;
            } else if (qJa == null) {
                qJa = QJa.A00;
            }
            if (z7) {
            }
            r60.A09(-1119417633, 0);
            drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 50), new Object[]{numA0N});
            if (z7) {
                if (c6403NEb == null) {
                    fA03 = 0.0f;
                    fA04 = 0.0f;
                    if (c6403NEb == null) {
                        f2 = fA04;
                        if (!c6403NEb.A0m) {
                        }
                    }
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                } else {
                    fA03 = 0.0f;
                    fA04 = 0.0f;
                    if (c6403NEb == null) {
                        f2 = fA04;
                        if (!c6403NEb.A0m) {
                        }
                    }
                    r7 = 1Rt.A02;
                    r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
                }
                f2 = 0.0f;
                r7 = 1Rt.A02;
                r23 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0A));
            } else {
                r23 = 1Rt.A02;
                r7 = r23;
            }
            if (c6403NEb != null) {
                function0 = c6403NEb.A0Z;
                String str116 = c6403NEb.A0P;
                if (function0 != null) {
                    r8 = null;
                } else {
                    r8 = null;
                }
            } else {
                r8 = null;
            }
            if (z7) {
                mgv = this.A03;
            } else if (z5) {
                mgv = MGV.A0l;
            } else {
                mgv = MGV.A09;
            }
            MGY mgy1111111111111112 = MGY.A0z;
            TextUtils.TruncateAt truncateAt110 = TextUtils.TruncateAt.END;
            if (str3 != null) {
                if (z3) {
                    f3 = 0.0f;
                }
                if (z9) {
                    if (z3) {
                    }
                }
            }
            1Rt r3118 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 161);
            1QN r41119 = 1QN.A07;
            1RT r411110 = 1RT.A03;
            GqK gqK110 = GqK.A00;
            c3489Ltt = new C3489Ltt(truncateAt110, null, r3118, r41119, null, r411110, mgy1111111111111112, mgv, gqK110, strA0o, null, null, null, null, null, 1, 0, 0, false, false, false, false);
            m90A0L = AbstractC5346Mmq.A0L(r60);
            if (z3) {
                c3247Lpz = new C3247Lpz(c3489Ltt, m90A0L);
            } else {
                c3247Lpz = c3489Ltt;
            }
            if (z5) {
            }
            if (str3 == null) {
                if (z10) {
                    c3489Ltt2 = null;
                } else {
                    str = "";
                }
                if (z5) {
                    c3247Lpz2 = c3489Ltt2;
                } else {
                    c3247Lpz2 = c3489Ltt2;
                }
                if (z7) {
                    i2 = 4;
                } else {
                    i2 = 4;
                }
                if (!z5) {
                }
                interfaceC6707NSb = this.A00;
                if (z11) {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                } else {
                    qJa2 = QJa.A00;
                    if (!z11) {
                        qJa = qJa2;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (qJa2.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111111111114 = 2J6.A0d(i2);
                            MGY mgy1111111111111113 = MGY.A0N;
                            C5135MhZ c5135MhZ111111111114 = A0B;
                            float fMax111111111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111111118 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111111111114 = new C3089LnR();
                            c3089LnR111111111114.A05 = qJa2;
                            c3089LnR111111111114.A02 = r2111111111115;
                            c3089LnR111111111114.A01 = jA0d111111111114;
                            c3089LnR111111111114.A04 = mgy1111111111111113;
                            c3089LnR111111111114.A03 = c5135MhZ111111111114;
                            c3089LnR111111111114.A00 = fMax111111111114;
                            c3089LnR111111111114.A06 = mapA0N;
                            c3089LnR111111111114.A07 = l9111111111118;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR111111111114);
                        }
                        if (!qJa.isEmpty()) {
                            long j111111111114 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111111111111111119 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp111111111114 = new C3299Lqp();
                            c3299Lqp111111111114.A02 = qJa;
                            c3299Lqp111111111114.A01 = c6403NEb;
                            c3299Lqp111111111114.A00 = r111111111111111111111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp111111111114);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3672Lws());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!qJa2.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111111111115 = 2J6.A0d(i2);
                            MGY mgy1111111111111114 = MGY.A0N;
                            C5135MhZ c5135MhZ111111111115 = A0B;
                            float fMax111111111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111111119 = new L95(33, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111111111115 = new C3089LnR();
                            c3089LnR111111111115.A05 = qJa2;
                            c3089LnR111111111115.A02 = r2111111111116;
                            c3089LnR111111111115.A01 = jA0d111111111115;
                            c3089LnR111111111115.A04 = mgy1111111111111114;
                            c3089LnR111111111115.A03 = c5135MhZ111111111115;
                            c3089LnR111111111115.A00 = fMax111111111115;
                            c3089LnR111111111115.A06 = mapA0N;
                            c3089LnR111111111115.A07 = l9111111111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3089LnR111111111115);
                        }
                        if (!qJa.isEmpty()) {
                            long j111111111115 = C3299Lqp.A03;
                            if (qJa2.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111111111111110 = ANS.A0P(r7, jA09);
                            C3299Lqp c3299Lqp111111111115 = new C3299Lqp();
                            c3299Lqp111111111115.A02 = qJa;
                            c3299Lqp111111111115.A01 = c6403NEb;
                            c3299Lqp111111111115.A00 = r1111111111111111111111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3299Lqp111111111115);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111116 = 2J6.A0d(i2);
                        MGY mgy1111111111111115 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111116 = A0B;
                        float fMax111111111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111111111110 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111116 = new C3089LnR();
                        c3089LnR111111111116.A05 = qJa2;
                        c3089LnR111111111116.A02 = r2111111111117;
                        c3089LnR111111111116.A01 = jA0d111111111116;
                        c3089LnR111111111116.A04 = mgy1111111111111115;
                        c3089LnR111111111116.A03 = c5135MhZ111111111116;
                        c3089LnR111111111116.A00 = fMax111111111116;
                        c3089LnR111111111116.A06 = mapA0N;
                        c3089LnR111111111116.A07 = l91111111111110;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111111111116);
                    }
                    if (!qJa.isEmpty()) {
                        long j111111111116 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111111111111111111 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111111111116 = new C3299Lqp();
                        c3299Lqp111111111116.A02 = qJa;
                        c3299Lqp111111111116.A01 = c6403NEb;
                        c3299Lqp111111111116.A00 = r1111111111111111111111111;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111111111116);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r14 = 2JS.A04;
                2JR r1111111111111111111111112 = 2JR.A08;
                1S9 r1111111111111111111111113 = 1S9.A06(A09);
                1Rt r1111111111111111111111114 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w11112 = 18l.A0w(c3247Lpz);
                arrayListA0w11112.add(r8);
                r3 = new 2JV(r1111111111111111111111114, r1111111111111111111111113, (1S9) null, (1S9) null, (2JS) null, r14, r1111111111111111111111112, (5tT) null, (String) null, arrayListA0w11112, false);
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
                }
                return r3;
            }
            str = str3;
            MGV mgv111 = MGV.A05;
            MGY mgy1111111111111116 = MGY.A2p;
            if (z5) {
                if (z7) {
                }
            }
            c3489Ltt2 = new C3489Ltt(truncateAt110, null, null, r41119, null, r411110, mgy1111111111111116, mgv111, gqK110, str, null, null, null, null, null, i, 1, 0, false, false, false, false);
            if (z5) {
                c3247Lpz2 = c3489Ltt2;
            } else {
                c3247Lpz2 = c3489Ltt2;
            }
            if (z7) {
                i2 = 4;
            } else {
                i2 = 4;
            }
            if (!z5) {
            }
            interfaceC6707NSb = this.A00;
            if (z11) {
                qJa2 = QJa.A00;
                if (!z11) {
                    qJa = qJa2;
                }
            } else {
                qJa2 = QJa.A00;
                if (!z11) {
                    qJa = qJa2;
                }
            }
            i3 = 8;
            if (c3489Ltt2 == null) {
                i3 = 4;
                if (qJa2.isEmpty()) {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111117 = 2J6.A0d(i2);
                        MGY mgy1111111111111117 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111117 = A0B;
                        float fMax111111111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111111111111 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111117 = new C3089LnR();
                        c3089LnR111111111117.A05 = qJa2;
                        c3089LnR111111111117.A02 = r2111111111118;
                        c3089LnR111111111117.A01 = jA0d111111111117;
                        c3089LnR111111111117.A04 = mgy1111111111111117;
                        c3089LnR111111111117.A03 = c5135MhZ111111111117;
                        c3089LnR111111111117.A00 = fMax111111111117;
                        c3089LnR111111111117.A06 = mapA0N;
                        c3089LnR111111111117.A07 = l91111111111111;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111111111117);
                    }
                    if (!qJa.isEmpty()) {
                        long j111111111117 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111111111111111115 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111111111117 = new C3299Lqp();
                        c3299Lqp111111111117.A02 = qJa;
                        c3299Lqp111111111117.A01 = c6403NEb;
                        c3299Lqp111111111117.A00 = r1111111111111111111111115;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111111111117);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                } else {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3672Lws());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!qJa2.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111118 = 2J6.A0d(i2);
                        MGY mgy1111111111111118 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111118 = A0B;
                        float fMax111111111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111111111112 = new L95(33, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111118 = new C3089LnR();
                        c3089LnR111111111118.A05 = qJa2;
                        c3089LnR111111111118.A02 = r2111111111119;
                        c3089LnR111111111118.A01 = jA0d111111111118;
                        c3089LnR111111111118.A04 = mgy1111111111111118;
                        c3089LnR111111111118.A03 = c5135MhZ111111111118;
                        c3089LnR111111111118.A00 = fMax111111111118;
                        c3089LnR111111111118.A06 = mapA0N;
                        c3089LnR111111111118.A07 = l91111111111112;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3089LnR111111111118);
                    }
                    if (!qJa.isEmpty()) {
                        long j111111111118 = C3299Lqp.A03;
                        if (qJa2.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111111111111111116 = ANS.A0P(r7, jA09);
                        C3299Lqp c3299Lqp111111111118 = new C3299Lqp();
                        c3299Lqp111111111118.A02 = qJa;
                        c3299Lqp111111111118.A01 = c6403NEb;
                        c3299Lqp111111111118.A00 = r1111111111111111111111116;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3299Lqp111111111118);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
            } else {
                if (z7) {
                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                } else {
                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                }
                arrayListA0z = 001.A0z();
                if (z7) {
                    arrayListA0z.add(new C3672Lws());
                }
                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                if (!qJa2.isEmpty()) {
                    if (c6403NEb != null) {
                        mapA0N = 4NS.A0N();
                    } else {
                        mapA0N = 4NS.A0N();
                    }
                    1Rt r21111111111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                    long jA0d111111111119 = 2J6.A0d(i2);
                    MGY mgy1111111111111119 = MGY.A0N;
                    C5135MhZ c5135MhZ111111111119 = A0B;
                    float fMax111111111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                    L95 l91111111111113 = new L95(33, interfaceC6707NSb, r60, this);
                    csz.A0j(mapA0N);
                    C3089LnR c3089LnR111111111119 = new C3089LnR();
                    c3089LnR111111111119.A05 = qJa2;
                    c3089LnR111111111119.A02 = r21111111111110;
                    c3089LnR111111111119.A01 = jA0d111111111119;
                    c3089LnR111111111119.A04 = mgy1111111111111119;
                    c3089LnR111111111119.A03 = c5135MhZ111111111119;
                    c3089LnR111111111119.A00 = fMax111111111119;
                    c3089LnR111111111119.A06 = mapA0N;
                    c3089LnR111111111119.A07 = l91111111111113;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3089LnR111111111119);
                }
                if (!qJa.isEmpty()) {
                    long j111111111119 = C3299Lqp.A03;
                    if (qJa2.isEmpty()) {
                        jA09 = Fv3.A04(i3);
                    } else {
                        jA09 = 2J6.A09();
                    }
                    1Rt r1111111111111111111111117 = ANS.A0P(r7, jA09);
                    C3299Lqp c3299Lqp111111111119 = new C3299Lqp();
                    c3299Lqp111111111119.A02 = qJa;
                    c3299Lqp111111111119.A01 = c6403NEb;
                    c3299Lqp111111111119.A00 = r1111111111111111111111117;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3299Lqp111111111119);
                }
                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (z2) {
            }
            if (r8 == null) {
                if (z7) {
                    return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                }
                return c3247Lpz;
            }
            r14 = 2JS.A04;
            2JR r1111111111111111111111118 = 2JR.A08;
            1S9 r1111111111111111111111119 = 1S9.A06(A09);
            1Rt r11111111111111111111111110 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
            ArrayList arrayListA0w11113 = 18l.A0w(c3247Lpz);
            arrayListA0w11113.add(r8);
            r3 = new 2JV(r11111111111111111111111110, r1111111111111111111111119, (1S9) null, (1S9) null, (2JS) null, r14, r1111111111111111111111118, (5tT) null, (String) null, arrayListA0w11113, false);
            if (z7) {
                return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, 18l.A0w(r3), false);
            }
            return r3;
        } catch (Throwable th) {
            r60.A07();
            throw th;
        }
    }
}
