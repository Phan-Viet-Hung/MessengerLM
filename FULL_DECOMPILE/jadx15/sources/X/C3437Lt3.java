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

/* JADX INFO: renamed from: X.Lt3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3437Lt3 extends 1NX {
    public static final long A09;
    public static final MGV A0A = MGV.A02;
    public static final long A0B;
    public static final C5135MhZ A0C;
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
        A0B = jA0T;
        A09 = jA0T;
        A0C = C5135MhZ.A00();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0180 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0182  */
    /* JADX WARN: Code duplicated, block: B:111:0x0188 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x018a  */
    /* JADX WARN: Code duplicated, block: B:114:0x018e A[DONT_INVERT, PHI: r29
      0x018e: PHI (r29v7 java.lang.String) = (r29v2 java.lang.String), (r29v1 java.lang.String) binds: [B:113:0x018c, B:111:0x0188] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:115:0x0190 A[PHI: r29
      0x0190: PHI (r29v6 java.lang.String) = (r29v2 java.lang.String), (r29v7 java.lang.String) binds: [B:113:0x018c, B:114:0x018e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x0194 A[DONT_INVERT, PHI: r29 r34
      0x0194: PHI (r29v3 java.lang.String) = (r29v6 java.lang.String), (r29v7 java.lang.String) binds: [B:116:0x0192, B:114:0x018e] A[DONT_GENERATE, DONT_INLINE]
      0x0194: PHI (r34v2 java.util.List) = (r34v7 java.util.List), (r34v1 java.util.List) binds: [B:116:0x0192, B:114:0x018e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x0196 A[PHI: r29 r34
      0x0196: PHI (r29v5 java.lang.String) = (r29v3 java.lang.String), (r29v6 java.lang.String) binds: [B:117:0x0194, B:116:0x0192] A[DONT_GENERATE, DONT_INLINE]
      0x0196: PHI (r34v6 java.util.List) = (r34v2 java.util.List), (r34v7 java.util.List) binds: [B:117:0x0194, B:116:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x019a  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:123:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:124:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:134:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e5 A[PHI: r14 r16
      0x01e5: PHI (r14v16 float) = (r14v13 float), (r14v17 float) binds: [B:142:0x0218, B:136:0x01d9] A[DONT_GENERATE, DONT_INLINE]
      0x01e5: PHI (r16v12 float) = (r16v9 float), (r16v13 float) binds: [B:142:0x0218, B:136:0x01d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x01ec A[PHI: r14 r16
      0x01ec: PHI (r14v15 float) = (r14v13 float), (r14v16 float) binds: [B:142:0x0218, B:138:0x01ea] A[DONT_GENERATE, DONT_INLINE]
      0x01ec: PHI (r16v11 float) = (r16v9 float), (r16v12 float) binds: [B:142:0x0218, B:138:0x01ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:141:0x0215  */
    /* JADX WARN: Code duplicated, block: B:144:0x021b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0221  */
    /* JADX WARN: Code duplicated, block: B:148:0x0227 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x02c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:171:0x02d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:176:0x02da A[PHI: r21
      0x02da: PHI (r21v1 float) = (r21v0 float), (r21v8 float), (r21v8 float) binds: [B:169:0x02cc, B:173:0x02d4, B:175:0x02d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:179:0x0323  */
    /* JADX WARN: Code duplicated, block: B:181:0x032a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:184:0x032f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0332 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x0334  */
    /* JADX WARN: Code duplicated, block: B:189:0x0337 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:193:0x0342 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x0384 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:199:0x0389  */
    /* JADX WARN: Code duplicated, block: B:202:0x0390 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x0396  */
    /* JADX WARN: Code duplicated, block: B:207:0x039e  */
    /* JADX WARN: Code duplicated, block: B:209:0x03a4 A[DONT_INVERT, PHI: r22
      0x03a4: PHI (r22v3 int) = (r22v2 int), (r22v8 int), (r22v8 int) binds: [B:204:0x0394, B:206:0x039c, B:208:0x03a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:210:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:213:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:216:0x03c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[EDGE_INSN: B:21:0x0040->B:22:0x0042 BREAK  A[LOOP:0: B:30:0x0057->B:301:?]] */
    /* JADX WARN: Code duplicated, block: B:220:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:224:0x0424  */
    /* JADX WARN: Code duplicated, block: B:226:0x042c  */
    /* JADX WARN: Code duplicated, block: B:230:0x0465 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:249:0x04fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:252:0x051a  */
    /* JADX WARN: Code duplicated, block: B:254:0x0543  */
    /* JADX WARN: Code duplicated, block: B:256:0x0558  */
    /* JADX WARN: Code duplicated, block: B:257:0x055e  */
    /* JADX WARN: Code duplicated, block: B:259:0x0561  */
    /* JADX WARN: Code duplicated, block: B:261:0x056d  */
    /* JADX WARN: Code duplicated, block: B:263:0x0571  */
    /* JADX WARN: Code duplicated, block: B:264:0x0575  */
    /* JADX WARN: Code duplicated, block: B:265:0x0579  */
    /* JADX WARN: Code duplicated, block: B:266:0x057c  */
    /* JADX WARN: Code duplicated, block: B:267:0x057f  */
    /* JADX WARN: Code duplicated, block: B:270:0x0587  */
    /* JADX WARN: Code duplicated, block: B:272:0x058b  */
    /* JADX WARN: Code duplicated, block: B:274:0x059a  */
    /* JADX WARN: Code duplicated, block: B:275:0x059d  */
    /* JADX WARN: Code duplicated, block: B:276:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:278:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:293:0x063f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba A[PHI: r28
      0x00ba: PHI (r28v3 boolean) = (r28v0 boolean), (r28v4 boolean) binds: [B:48:0x00b8, B:46:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /* JADX WARN: Code duplicated, block: B:82:0x012a  */
    /* JADX WARN: Code duplicated, block: B:83:0x012e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0150 A[PHI: r8
      0x0150: PHI (r8v13 java.lang.String) = (r8v9 java.lang.String), (r8v14 java.lang.String) binds: [B:125:0x01b5, B:90:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x0154  */
    /* JADX WARN: Code duplicated, block: B:95:0x015e A[PHI: r7 r8
      0x015e: PHI (r7v8 java.lang.String) = (r7v6 java.lang.String), (r7v9 java.lang.String) binds: [B:128:0x01b9, B:94:0x015c] A[DONT_GENERATE, DONT_INLINE]
      0x015e: PHI (r8v12 java.lang.String) = (r8v10 java.lang.String), (r8v13 java.lang.String) binds: [B:128:0x01b9, B:94:0x015c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x0164 A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:174:0x02d6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:257:0x055e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:270:0x0587, please report this as an issue */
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
        1Rt r24;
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
        2JS r18;
        2JV r12;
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
        String str3;
        List list2;
        List list3;
        N6B n6b;
        List list4;
        Object next2;
        List list5;
        String str4 = null;
        List list6 = null;
        List list7 = null;
        String strA0o = null;
        csz.A0q(r60, 0);
        C6403NEb c6403NEb = this.A02;
        if (c6403NEb != null) {
            z = c6403NEb.A1Q;
        }
        NEU neu = this.A05;
        if (neu != null && this.A00 != null && c6403NEb != null && ((!z || c6403NEb.A0k) && c6403NEb.A0u)) {
            List list8 = neu.A01;
            if (!(list8 instanceof Collection) || !list8.isEmpty()) {
                Iterator it = list8.iterator();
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
        r60.A09(-784044370, 0);
        try {
            C6565NMn.A01(r60, this, new Object[]{neu, Boolean.valueOf(z3), c6403NEb}, 49, z3);
            r60.A07();
            r60.A09(-784044369, 0);
            float f3 = 1.0f;
            Float fValueOf = Float.valueOf(1.0f);
            1PX r31 = Fv4.A0K(r60, fValueOf);
            r60.A09(-784044368, 0);
            1PX r30 = Fv4.A0K(r60, fValueOf);
            r60.A09(-784044367, 0);
            1PX r19 = Fv4.A0K(r60, fValueOf);
            r60.A09(-784044366, 0);
            1PX r16 = Fv4.A0K(r60, fValueOf);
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
                    str4 = null;
                    if (!z6) {
                        if (list7 == null) {
                            if (list6 == null) {
                            }
                        }
                        if (z7) {
                        }
                        r60.A09(-784044365, 0);
                        drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                                r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                            } else {
                                fA03 = 0.0f;
                                fA04 = 0.0f;
                                if (c6403NEb == null) {
                                    f2 = fA04;
                                    if (!c6403NEb.A0m) {
                                    }
                                }
                                r7 = 1Rt.A02;
                                r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                            }
                            f2 = 0.0f;
                            r7 = 1Rt.A02;
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        } else {
                            r24 = 1Rt.A02;
                            r7 = r24;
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
                        MGY mgy = MGY.A0z;
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        if (str4 != null) {
                            if (z3) {
                                f3 = 0.0f;
                            }
                            if (z9) {
                                if (z3) {
                                }
                            }
                        }
                        1Rt r39 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                        if (str4 == null) {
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
                                list7 = QJa.A00;
                                if (!z11) {
                                    list6 = list7;
                                }
                            } else {
                                list7 = QJa.A00;
                                if (!z11) {
                                    list6 = list7;
                                }
                            }
                            i3 = 8;
                            if (c3489Ltt2 == null) {
                                i3 = 4;
                                if (list7.isEmpty()) {
                                    if (z7) {
                                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                    } else {
                                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                    }
                                    arrayListA0z = 001.A0z();
                                    if (z7) {
                                        arrayListA0z.add(new C3671Lwr());
                                    }
                                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                    if (!list7.isEmpty()) {
                                        if (c6403NEb != null) {
                                            mapA0N = 4NS.A0N();
                                        } else {
                                            mapA0N = 4NS.A0N();
                                        }
                                        1Rt r21 = 2H1.A0N(r7, Fv7.A0x(i3));
                                        long jA0d = 2J6.A0d(i2);
                                        MGY mgy2 = MGY.A0N;
                                        C5135MhZ c5135MhZ = A0C;
                                        float fMax = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                        L95 l95 = new L95(32, interfaceC6707NSb, r60, this);
                                        csz.A0j(mapA0N);
                                        C3089LnR c3089LnR = new C3089LnR();
                                        c3089LnR.A05 = list7;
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
                                    if (!list6.isEmpty()) {
                                        long j = C3385LsD.A06;
                                        if (list7.isEmpty()) {
                                            jA09 = Fv3.A04(i3);
                                        } else {
                                            jA09 = 2J6.A09();
                                        }
                                        1Rt r14 = ANS.A0P(r7, jA09);
                                        C3385LsD c3385LsD = new C3385LsD();
                                        c3385LsD.A03 = list6;
                                        c3385LsD.A02 = c6403NEb;
                                        c3385LsD.A04 = false;
                                        c3385LsD.A05 = false;
                                        c3385LsD.A00 = 12.0f;
                                        c3385LsD.A01 = r14;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0z.add(c3385LsD);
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
                                        arrayListA0z.add(new C3671Lwr());
                                    }
                                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                    if (!list7.isEmpty()) {
                                        if (c6403NEb != null) {
                                            mapA0N = 4NS.A0N();
                                        } else {
                                            mapA0N = 4NS.A0N();
                                        }
                                        1Rt r22 = 2H1.A0N(r7, Fv7.A0x(i3));
                                        long jA0d2 = 2J6.A0d(i2);
                                        MGY mgy3 = MGY.A0N;
                                        C5135MhZ c5135MhZ2 = A0C;
                                        float fMax2 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                        L95 l96 = new L95(32, interfaceC6707NSb, r60, this);
                                        csz.A0j(mapA0N);
                                        C3089LnR c3089LnR2 = new C3089LnR();
                                        c3089LnR2.A05 = list7;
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
                                    if (!list6.isEmpty()) {
                                        long j2 = C3385LsD.A06;
                                        if (list7.isEmpty()) {
                                            jA09 = Fv3.A04(i3);
                                        } else {
                                            jA09 = 2J6.A09();
                                        }
                                        1Rt r17 = ANS.A0P(r7, jA09);
                                        C3385LsD c3385LsD2 = new C3385LsD();
                                        c3385LsD2.A03 = list6;
                                        c3385LsD2.A02 = c6403NEb;
                                        c3385LsD2.A04 = false;
                                        c3385LsD2.A05 = false;
                                        c3385LsD2.A00 = 12.0f;
                                        c3385LsD2.A01 = r17;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0z.add(c3385LsD2);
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
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r23 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d3 = 2J6.A0d(i2);
                                    MGY mgy4 = MGY.A0N;
                                    C5135MhZ c5135MhZ3 = A0C;
                                    float fMax3 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l97 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR3 = new C3089LnR();
                                    c3089LnR3.A05 = list7;
                                    c3089LnR3.A02 = r23;
                                    c3089LnR3.A01 = jA0d3;
                                    c3089LnR3.A04 = mgy4;
                                    c3089LnR3.A03 = c5135MhZ3;
                                    c3089LnR3.A00 = fMax3;
                                    c3089LnR3.A06 = mapA0N;
                                    c3089LnR3.A07 = l97;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3089LnR3);
                                }
                                if (!list6.isEmpty()) {
                                    long j3 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r110 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD3 = new C3385LsD();
                                    c3385LsD3.A03 = list6;
                                    c3385LsD3.A02 = c6403NEb;
                                    c3385LsD3.A04 = false;
                                    c3385LsD3.A05 = false;
                                    c3385LsD3.A00 = 12.0f;
                                    c3385LsD3.A01 = r110;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD3);
                                }
                                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                            }
                            if (z2) {
                            }
                            if (r8 == null) {
                                if (z7) {
                                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                                }
                                return c3247Lpz;
                            }
                            r18 = 2JS.A04;
                            2JR r111 = 2JR.A08;
                            1S9 r112 = 1S9.A06(A09);
                            1Rt r13 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                            ArrayList arrayListA0w = 18l.A0w(c3247Lpz);
                            arrayListA0w.add(r8);
                            r12 = new 2JV(r13, r112, (1S9) null, (1S9) null, (2JS) null, r18, r111, (5tT) null, (String) null, arrayListA0w, false);
                            if (z7) {
                                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                            }
                            return r12;
                        }
                        str = str4;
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
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        } else {
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (list7.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r25 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d4 = 2J6.A0d(i2);
                                    MGY mgy6 = MGY.A0N;
                                    C5135MhZ c5135MhZ4 = A0C;
                                    float fMax4 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l98 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR4 = new C3089LnR();
                                    c3089LnR4.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j4 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r113 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD4 = new C3385LsD();
                                    c3385LsD4.A03 = list6;
                                    c3385LsD4.A02 = c6403NEb;
                                    c3385LsD4.A04 = false;
                                    c3385LsD4.A05 = false;
                                    c3385LsD4.A00 = 12.0f;
                                    c3385LsD4.A01 = r113;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD4);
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
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r26 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d5 = 2J6.A0d(i2);
                                    MGY mgy7 = MGY.A0N;
                                    C5135MhZ c5135MhZ5 = A0C;
                                    float fMax5 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l99 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR5 = new C3089LnR();
                                    c3089LnR5.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j5 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r114 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD5 = new C3385LsD();
                                    c3385LsD5.A03 = list6;
                                    c3385LsD5.A02 = c6403NEb;
                                    c3385LsD5.A04 = false;
                                    c3385LsD5.A05 = false;
                                    c3385LsD5.A00 = 12.0f;
                                    c3385LsD5.A01 = r114;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD5);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r27 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d6 = 2J6.A0d(i2);
                                MGY mgy8 = MGY.A0N;
                                C5135MhZ c5135MhZ6 = A0C;
                                float fMax6 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l910 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR6 = new C3089LnR();
                                c3089LnR6.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j6 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r115 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD6 = new C3385LsD();
                                c3385LsD6.A03 = list6;
                                c3385LsD6.A02 = c6403NEb;
                                c3385LsD6.A04 = false;
                                c3385LsD6.A05 = false;
                                c3385LsD6.A00 = 12.0f;
                                c3385LsD6.A01 = r115;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD6);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r18 = 2JS.A04;
                        2JR r116 = 2JR.A08;
                        1S9 r117 = 1S9.A06(A09);
                        1Rt r118 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w2 = 18l.A0w(c3247Lpz);
                        arrayListA0w2.add(r8);
                        r12 = new 2JV(r118, r117, (1S9) null, (1S9) null, (2JS) null, r18, r116, (5tT) null, (String) null, arrayListA0w2, false);
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                        }
                        return r12;
                    }
                    list6 = QJa.A00;
                    if (z7) {
                    }
                    r60.A09(-784044365, 0);
                    drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        } else {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        }
                        f2 = 0.0f;
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        r24 = 1Rt.A02;
                        r7 = r24;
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
                    MGY mgy9 = MGY.A0z;
                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                    if (str4 != null) {
                        if (z3) {
                            f3 = 0.0f;
                        }
                        if (z9) {
                            if (z3) {
                            }
                        }
                    }
                    1Rt r310 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                    if (str4 == null) {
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
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        } else {
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (list7.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r28 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d7 = 2J6.A0d(i2);
                                    MGY mgy10 = MGY.A0N;
                                    C5135MhZ c5135MhZ7 = A0C;
                                    float fMax7 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l911 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR7 = new C3089LnR();
                                    c3089LnR7.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j7 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r119 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD7 = new C3385LsD();
                                    c3385LsD7.A03 = list6;
                                    c3385LsD7.A02 = c6403NEb;
                                    c3385LsD7.A04 = false;
                                    c3385LsD7.A05 = false;
                                    c3385LsD7.A00 = 12.0f;
                                    c3385LsD7.A01 = r119;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD7);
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
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r29 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d8 = 2J6.A0d(i2);
                                    MGY mgy11 = MGY.A0N;
                                    C5135MhZ c5135MhZ8 = A0C;
                                    float fMax8 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l912 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR8 = new C3089LnR();
                                    c3089LnR8.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j8 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r1110 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD8 = new C3385LsD();
                                    c3385LsD8.A03 = list6;
                                    c3385LsD8.A02 = c6403NEb;
                                    c3385LsD8.A04 = false;
                                    c3385LsD8.A05 = false;
                                    c3385LsD8.A00 = 12.0f;
                                    c3385LsD8.A01 = r1110;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD8);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r210 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d9 = 2J6.A0d(i2);
                                MGY mgy12 = MGY.A0N;
                                C5135MhZ c5135MhZ9 = A0C;
                                float fMax9 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l913 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR9 = new C3089LnR();
                                c3089LnR9.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j9 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD9 = new C3385LsD();
                                c3385LsD9.A03 = list6;
                                c3385LsD9.A02 = c6403NEb;
                                c3385LsD9.A04 = false;
                                c3385LsD9.A05 = false;
                                c3385LsD9.A00 = 12.0f;
                                c3385LsD9.A01 = r1111;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD9);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r18 = 2JS.A04;
                        2JR r1112 = 2JR.A08;
                        1S9 r1113 = 1S9.A06(A09);
                        1Rt r1114 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w3 = 18l.A0w(c3247Lpz);
                        arrayListA0w3.add(r8);
                        r12 = new 2JV(r1114, r1113, (1S9) null, (1S9) null, (2JS) null, r18, r1112, (5tT) null, (String) null, arrayListA0w3, false);
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                        }
                        return r12;
                    }
                    str = str4;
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d10 = 2J6.A0d(i2);
                                MGY mgy14 = MGY.A0N;
                                C5135MhZ c5135MhZ10 = A0C;
                                float fMax10 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l914 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR10 = new C3089LnR();
                                c3089LnR10.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j10 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1115 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD10 = new C3385LsD();
                                c3385LsD10.A03 = list6;
                                c3385LsD10.A02 = c6403NEb;
                                c3385LsD10.A04 = false;
                                c3385LsD10.A05 = false;
                                c3385LsD10.A00 = 12.0f;
                                c3385LsD10.A01 = r1115;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD10);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r212 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11 = 2J6.A0d(i2);
                                MGY mgy15 = MGY.A0N;
                                C5135MhZ c5135MhZ11 = A0C;
                                float fMax11 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l915 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11 = new C3089LnR();
                                c3089LnR11.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j11 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1116 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD11 = new C3385LsD();
                                c3385LsD11.A03 = list6;
                                c3385LsD11.A02 = c6403NEb;
                                c3385LsD11.A04 = false;
                                c3385LsD11.A05 = false;
                                c3385LsD11.A00 = 12.0f;
                                c3385LsD11.A01 = r1116;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD11);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r213 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d12 = 2J6.A0d(i2);
                            MGY mgy16 = MGY.A0N;
                            C5135MhZ c5135MhZ12 = A0C;
                            float fMax12 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l916 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR12 = new C3089LnR();
                            c3089LnR12.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j12 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1117 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD12 = new C3385LsD();
                            c3385LsD12.A03 = list6;
                            c3385LsD12.A02 = c6403NEb;
                            c3385LsD12.A04 = false;
                            c3385LsD12.A05 = false;
                            c3385LsD12.A00 = 12.0f;
                            c3385LsD12.A01 = r1117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD12);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r1118 = 2JR.A08;
                    1S9 r1119 = 1S9.A06(A09);
                    1Rt r11110 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w4 = 18l.A0w(c3247Lpz);
                    arrayListA0w4.add(r8);
                    r12 = new 2JV(r11110, r1119, (1S9) null, (1S9) null, (2JS) null, r18, r1118, (5tT) null, (String) null, arrayListA0w4, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                str4 = null;
                if (!z6) {
                    if (list7 == null) {
                        if (list6 == null) {
                        }
                    }
                    if (z7) {
                    }
                    r60.A09(-784044365, 0);
                    drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        } else {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        }
                        f2 = 0.0f;
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        r24 = 1Rt.A02;
                        r7 = r24;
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
                    MGY mgy17 = MGY.A0z;
                    TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                    if (str4 != null) {
                        if (z3) {
                            f3 = 0.0f;
                        }
                        if (z9) {
                            if (z3) {
                            }
                        }
                    }
                    1Rt r311 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                    if (str4 == null) {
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
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        } else {
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (list7.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r214 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d13 = 2J6.A0d(i2);
                                    MGY mgy18 = MGY.A0N;
                                    C5135MhZ c5135MhZ13 = A0C;
                                    float fMax13 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l917 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR13 = new C3089LnR();
                                    c3089LnR13.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j13 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD13 = new C3385LsD();
                                    c3385LsD13.A03 = list6;
                                    c3385LsD13.A02 = c6403NEb;
                                    c3385LsD13.A04 = false;
                                    c3385LsD13.A05 = false;
                                    c3385LsD13.A00 = 12.0f;
                                    c3385LsD13.A01 = r11111;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD13);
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
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r215 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d14 = 2J6.A0d(i2);
                                    MGY mgy19 = MGY.A0N;
                                    C5135MhZ c5135MhZ14 = A0C;
                                    float fMax14 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l918 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR14 = new C3089LnR();
                                    c3089LnR14.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j14 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11112 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD14 = new C3385LsD();
                                    c3385LsD14.A03 = list6;
                                    c3385LsD14.A02 = c6403NEb;
                                    c3385LsD14.A04 = false;
                                    c3385LsD14.A05 = false;
                                    c3385LsD14.A00 = 12.0f;
                                    c3385LsD14.A01 = r11112;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD14);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r216 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d15 = 2J6.A0d(i2);
                                MGY mgy110 = MGY.A0N;
                                C5135MhZ c5135MhZ15 = A0C;
                                float fMax15 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l919 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR15 = new C3089LnR();
                                c3089LnR15.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j15 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11113 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD15 = new C3385LsD();
                                c3385LsD15.A03 = list6;
                                c3385LsD15.A02 = c6403NEb;
                                c3385LsD15.A04 = false;
                                c3385LsD15.A05 = false;
                                c3385LsD15.A00 = 12.0f;
                                c3385LsD15.A01 = r11113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD15);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r18 = 2JS.A04;
                        2JR r11114 = 2JR.A08;
                        1S9 r11115 = 1S9.A06(A09);
                        1Rt r11116 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w5 = 18l.A0w(c3247Lpz);
                        arrayListA0w5.add(r8);
                        r12 = new 2JV(r11116, r11115, (1S9) null, (1S9) null, (2JS) null, r18, r11114, (5tT) null, (String) null, arrayListA0w5, false);
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                        }
                        return r12;
                    }
                    str = str4;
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r217 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d16 = 2J6.A0d(i2);
                                MGY mgy112 = MGY.A0N;
                                C5135MhZ c5135MhZ16 = A0C;
                                float fMax16 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9110 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR16 = new C3089LnR();
                                c3089LnR16.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j16 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11117 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD16 = new C3385LsD();
                                c3385LsD16.A03 = list6;
                                c3385LsD16.A02 = c6403NEb;
                                c3385LsD16.A04 = false;
                                c3385LsD16.A05 = false;
                                c3385LsD16.A00 = 12.0f;
                                c3385LsD16.A01 = r11117;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD16);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r218 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d17 = 2J6.A0d(i2);
                                MGY mgy113 = MGY.A0N;
                                C5135MhZ c5135MhZ17 = A0C;
                                float fMax17 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9111 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR17 = new C3089LnR();
                                c3089LnR17.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j17 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11118 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD17 = new C3385LsD();
                                c3385LsD17.A03 = list6;
                                c3385LsD17.A02 = c6403NEb;
                                c3385LsD17.A04 = false;
                                c3385LsD17.A05 = false;
                                c3385LsD17.A00 = 12.0f;
                                c3385LsD17.A01 = r11118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD17);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r219 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d18 = 2J6.A0d(i2);
                            MGY mgy114 = MGY.A0N;
                            C5135MhZ c5135MhZ18 = A0C;
                            float fMax18 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9112 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR18 = new C3089LnR();
                            c3089LnR18.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j18 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11119 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD18 = new C3385LsD();
                            c3385LsD18.A03 = list6;
                            c3385LsD18.A02 = c6403NEb;
                            c3385LsD18.A04 = false;
                            c3385LsD18.A05 = false;
                            c3385LsD18.A00 = 12.0f;
                            c3385LsD18.A01 = r11119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD18);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r111110 = 2JR.A08;
                    1S9 r111111 = 1S9.A06(A09);
                    1Rt r111112 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w6 = 18l.A0w(c3247Lpz);
                    arrayListA0w6.add(r8);
                    r12 = new 2JV(r111112, r111111, (1S9) null, (1S9) null, (2JS) null, r18, r111110, (5tT) null, (String) null, arrayListA0w6, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                list6 = QJa.A00;
                if (z7) {
                }
                r60.A09(-784044365, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    r24 = 1Rt.A02;
                    r7 = r24;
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
                MGY mgy115 = MGY.A0z;
                TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                if (str4 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r312 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                if (str4 == null) {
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2110 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d19 = 2J6.A0d(i2);
                                MGY mgy116 = MGY.A0N;
                                C5135MhZ c5135MhZ19 = A0C;
                                float fMax19 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9113 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR19 = new C3089LnR();
                                c3089LnR19.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j19 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111113 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD19 = new C3385LsD();
                                c3385LsD19.A03 = list6;
                                c3385LsD19.A02 = c6403NEb;
                                c3385LsD19.A04 = false;
                                c3385LsD19.A05 = false;
                                c3385LsD19.A00 = 12.0f;
                                c3385LsD19.A01 = r111113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD19);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2111 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d110 = 2J6.A0d(i2);
                                MGY mgy117 = MGY.A0N;
                                C5135MhZ c5135MhZ110 = A0C;
                                float fMax110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9114 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR110 = new C3089LnR();
                                c3089LnR110.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j110 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111114 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD110 = new C3385LsD();
                                c3385LsD110.A03 = list6;
                                c3385LsD110.A02 = c6403NEb;
                                c3385LsD110.A04 = false;
                                c3385LsD110.A05 = false;
                                c3385LsD110.A00 = 12.0f;
                                c3385LsD110.A01 = r111114;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD110);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2112 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111 = 2J6.A0d(i2);
                            MGY mgy118 = MGY.A0N;
                            C5135MhZ c5135MhZ111 = A0C;
                            float fMax111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9115 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111 = new C3089LnR();
                            c3089LnR111.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j111 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111115 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD111 = new C3385LsD();
                            c3385LsD111.A03 = list6;
                            c3385LsD111.A02 = c6403NEb;
                            c3385LsD111.A04 = false;
                            c3385LsD111.A05 = false;
                            c3385LsD111.A00 = 12.0f;
                            c3385LsD111.A01 = r111115;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD111);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r111116 = 2JR.A08;
                    1S9 r111117 = 1S9.A06(A09);
                    1Rt r111118 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w7 = 18l.A0w(c3247Lpz);
                    arrayListA0w7.add(r8);
                    r12 = new 2JV(r111118, r111117, (1S9) null, (1S9) null, (2JS) null, r18, r111116, (5tT) null, (String) null, arrayListA0w7, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                str = str4;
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2113 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d112 = 2J6.A0d(i2);
                            MGY mgy1110 = MGY.A0N;
                            C5135MhZ c5135MhZ112 = A0C;
                            float fMax112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9116 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR112 = new C3089LnR();
                            c3089LnR112.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j112 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111119 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD112 = new C3385LsD();
                            c3385LsD112.A03 = list6;
                            c3385LsD112.A02 = c6403NEb;
                            c3385LsD112.A04 = false;
                            c3385LsD112.A05 = false;
                            c3385LsD112.A00 = 12.0f;
                            c3385LsD112.A01 = r111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD112);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2114 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d113 = 2J6.A0d(i2);
                            MGY mgy1111 = MGY.A0N;
                            C5135MhZ c5135MhZ113 = A0C;
                            float fMax113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9117 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR113 = new C3089LnR();
                            c3089LnR113.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j113 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111110 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD113 = new C3385LsD();
                            c3385LsD113.A03 = list6;
                            c3385LsD113.A02 = c6403NEb;
                            c3385LsD113.A04 = false;
                            c3385LsD113.A05 = false;
                            c3385LsD113.A00 = 12.0f;
                            c3385LsD113.A01 = r1111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD113);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2115 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d114 = 2J6.A0d(i2);
                        MGY mgy1112 = MGY.A0N;
                        C5135MhZ c5135MhZ114 = A0C;
                        float fMax114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9118 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR114 = new C3089LnR();
                        c3089LnR114.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j114 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD114 = new C3385LsD();
                        c3385LsD114.A03 = list6;
                        c3385LsD114.A02 = c6403NEb;
                        c3385LsD114.A04 = false;
                        c3385LsD114.A05 = false;
                        c3385LsD114.A00 = 12.0f;
                        c3385LsD114.A01 = r1111111;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD114);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r1111112 = 2JR.A08;
                1S9 r1111113 = 1S9.A06(A09);
                1Rt r1111114 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w8 = 18l.A0w(c3247Lpz);
                arrayListA0w8.add(r8);
                r12 = new 2JV(r1111114, r1111113, (1S9) null, (1S9) null, (2JS) null, r18, r1111112, (5tT) null, (String) null, arrayListA0w8, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
                list7 = QJa.A00;
                if (z6) {
                    list6 = QJa.A00;
                } else if (list6 == null) {
                    list6 = QJa.A00;
                }
                if (z7) {
                }
                r60.A09(-784044365, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    r24 = 1Rt.A02;
                    r7 = r24;
                }
                if (c6403NEb != null) {
                    function0 = c6403NEb.A0Z;
                    String str9 = c6403NEb.A0P;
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
                if (str4 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r313 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                if (str4 == null) {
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2116 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d115 = 2J6.A0d(i2);
                                MGY mgy1114 = MGY.A0N;
                                C5135MhZ c5135MhZ115 = A0C;
                                float fMax115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9119 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR115 = new C3089LnR();
                                c3089LnR115.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j115 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111115 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD115 = new C3385LsD();
                                c3385LsD115.A03 = list6;
                                c3385LsD115.A02 = c6403NEb;
                                c3385LsD115.A04 = false;
                                c3385LsD115.A05 = false;
                                c3385LsD115.A00 = 12.0f;
                                c3385LsD115.A01 = r1111115;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD115);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2117 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d116 = 2J6.A0d(i2);
                                MGY mgy1115 = MGY.A0N;
                                C5135MhZ c5135MhZ116 = A0C;
                                float fMax116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91110 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR116 = new C3089LnR();
                                c3089LnR116.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j116 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111116 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD116 = new C3385LsD();
                                c3385LsD116.A03 = list6;
                                c3385LsD116.A02 = c6403NEb;
                                c3385LsD116.A04 = false;
                                c3385LsD116.A05 = false;
                                c3385LsD116.A00 = 12.0f;
                                c3385LsD116.A01 = r1111116;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD116);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2118 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d117 = 2J6.A0d(i2);
                            MGY mgy1116 = MGY.A0N;
                            C5135MhZ c5135MhZ117 = A0C;
                            float fMax117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91111 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR117 = new C3089LnR();
                            c3089LnR117.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j117 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111117 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD117 = new C3385LsD();
                            c3385LsD117.A03 = list6;
                            c3385LsD117.A02 = c6403NEb;
                            c3385LsD117.A04 = false;
                            c3385LsD117.A05 = false;
                            c3385LsD117.A00 = 12.0f;
                            c3385LsD117.A01 = r1111117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD117);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r1111118 = 2JR.A08;
                    1S9 r1111119 = 1S9.A06(A09);
                    1Rt r11111110 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w9 = 18l.A0w(c3247Lpz);
                    arrayListA0w9.add(r8);
                    r12 = new 2JV(r11111110, r1111119, (1S9) null, (1S9) null, (2JS) null, r18, r1111118, (5tT) null, (String) null, arrayListA0w9, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                str = str4;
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2119 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d118 = 2J6.A0d(i2);
                            MGY mgy1118 = MGY.A0N;
                            C5135MhZ c5135MhZ118 = A0C;
                            float fMax118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91112 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR118 = new C3089LnR();
                            c3089LnR118.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j118 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD118 = new C3385LsD();
                            c3385LsD118.A03 = list6;
                            c3385LsD118.A02 = c6403NEb;
                            c3385LsD118.A04 = false;
                            c3385LsD118.A05 = false;
                            c3385LsD118.A00 = 12.0f;
                            c3385LsD118.A01 = r11111111;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD118);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r21110 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d119 = 2J6.A0d(i2);
                            MGY mgy1119 = MGY.A0N;
                            C5135MhZ c5135MhZ119 = A0C;
                            float fMax119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91113 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR119 = new C3089LnR();
                            c3089LnR119.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j119 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111112 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD119 = new C3385LsD();
                            c3385LsD119.A03 = list6;
                            c3385LsD119.A02 = c6403NEb;
                            c3385LsD119.A04 = false;
                            c3385LsD119.A05 = false;
                            c3385LsD119.A00 = 12.0f;
                            c3385LsD119.A01 = r11111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD119);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r21111 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d1110 = 2J6.A0d(i2);
                        MGY mgy11110 = MGY.A0N;
                        C5135MhZ c5135MhZ1110 = A0C;
                        float fMax1110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91114 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR1110 = new C3089LnR();
                        c3089LnR1110.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j1110 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111113 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD1110 = new C3385LsD();
                        c3385LsD1110.A03 = list6;
                        c3385LsD1110.A02 = c6403NEb;
                        c3385LsD1110.A04 = false;
                        c3385LsD1110.A05 = false;
                        c3385LsD1110.A00 = 12.0f;
                        c3385LsD1110.A01 = r11111113;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD1110);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r11111114 = 2JR.A08;
                1S9 r11111115 = 1S9.A06(A09);
                1Rt r11111116 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w10 = 18l.A0w(c3247Lpz);
                arrayListA0w10.add(r8);
                r12 = new 2JV(r11111116, r11111115, (1S9) null, (1S9) null, (2JS) null, r18, r11111114, (5tT) null, (String) null, arrayListA0w10, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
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
                if (neu == null || (list4 = neu.A01) == null) {
                    arrayListA0z2 = QJa.A00;
                } else {
                    Iterator it2 = list4.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                        String str10 = ((MPG) next2).A00;
                        if (str10 != null && str10.equalsIgnoreCase("steps")) {
                            break;
                        }
                    }
                    MPG mpg = (MPG) next2;
                    if (mpg == null || (list5 = mpg.A02) == null) {
                        arrayListA0z2 = QJa.A00;
                    } else {
                        ArrayList arrayListA02 = 39B.A02(list5);
                        Iterator it3 = list5.iterator();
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
                    str2 = n5z.A00.A00.A00;
                    if (QJX.A19(str2)) {
                        str2 = null;
                        if (n5z != null) {
                            n6b = n5z.A01;
                            if (n6b != null) {
                                str3 = n6b.A00.A00;
                                if (!QJX.A19(str3)) {
                                }
                            }
                        }
                        if (str2 == null) {
                            z6 = true;
                            strA0o = str2;
                            str4 = str3;
                            list7 = list3;
                            list6 = list2;
                        } else {
                            z6 = true;
                            strA0o = str2;
                            str4 = str3;
                            list7 = list3;
                            list6 = list2;
                        }
                        z7 = true;
                    } else {
                        n6b = n5z.A01;
                        if (n6b != null) {
                            str3 = n6b.A00.A00;
                            if (!QJX.A19(str3)) {
                            }
                        }
                        if (str2 == null || str3 != null) {
                            z6 = true;
                            strA0o = str2;
                            str4 = str3;
                            list7 = list3;
                            list6 = list2;
                        } else if (!z || z5) {
                            z6 = false;
                            z7 = false;
                        }
                        z7 = true;
                    }
                    list3 = n5z.A03;
                    list2 = n5z.A02;
                    if (str2 == null) {
                        z6 = true;
                        strA0o = str2;
                        str4 = str3;
                        list7 = list3;
                        list6 = list2;
                    } else {
                        z6 = true;
                        strA0o = str2;
                        str4 = str3;
                        list7 = list3;
                        list6 = list2;
                    }
                    z7 = true;
                } else {
                    str2 = null;
                    if (n5z != null) {
                        n6b = n5z.A01;
                        if (n6b != null) {
                            str3 = n6b.A00.A00;
                            if (!QJX.A19(str3)) {
                                list3 = n5z.A03;
                                list2 = n5z.A02;
                            }
                        }
                    }
                    if (str2 == null) {
                        z6 = true;
                        strA0o = str2;
                        str4 = str3;
                        list7 = list3;
                        list6 = list2;
                    } else {
                        z6 = true;
                        strA0o = str2;
                        str4 = str3;
                        list7 = list3;
                        list6 = list2;
                    }
                    z7 = true;
                }
                str3 = null;
                if (n5z == null) {
                    list2 = QJa.A00;
                    list3 = list2;
                } else {
                    list3 = n5z.A03;
                    list2 = n5z.A02;
                }
                if (str2 == null) {
                    z6 = true;
                    strA0o = str2;
                    str4 = str3;
                    list7 = list3;
                    list6 = list2;
                } else {
                    z6 = true;
                    strA0o = str2;
                    str4 = str3;
                    list7 = list3;
                    list6 = list2;
                }
                z7 = true;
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
                    if (list7 == null) {
                        list7 = QJa.A00;
                        if (z6) {
                            list6 = QJa.A00;
                        }
                    }
                    if (z7) {
                    }
                    r60.A09(-784044365, 0);
                    drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        } else {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        }
                        f2 = 0.0f;
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        r24 = 1Rt.A02;
                        r7 = r24;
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
                    if (str4 != null) {
                        if (z3) {
                            f3 = 0.0f;
                        }
                        if (z9) {
                            if (z3) {
                            }
                        }
                    }
                    1Rt r314 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                    if (str4 == null) {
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
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        } else {
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (list7.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21112 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1111 = 2J6.A0d(i2);
                                    MGY mgy11112 = MGY.A0N;
                                    C5135MhZ c5135MhZ1111 = A0C;
                                    float fMax1111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l91115 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1111 = new C3089LnR();
                                    c3089LnR1111.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j1111 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111117 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD1111 = new C3385LsD();
                                    c3385LsD1111.A03 = list6;
                                    c3385LsD1111.A02 = c6403NEb;
                                    c3385LsD1111.A04 = false;
                                    c3385LsD1111.A05 = false;
                                    c3385LsD1111.A00 = 12.0f;
                                    c3385LsD1111.A01 = r11111117;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD1111);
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
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21113 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1112 = 2J6.A0d(i2);
                                    MGY mgy11113 = MGY.A0N;
                                    C5135MhZ c5135MhZ1112 = A0C;
                                    float fMax1112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l91116 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1112 = new C3089LnR();
                                    c3089LnR1112.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j1112 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111118 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD1112 = new C3385LsD();
                                    c3385LsD1112.A03 = list6;
                                    c3385LsD1112.A02 = c6403NEb;
                                    c3385LsD1112.A04 = false;
                                    c3385LsD1112.A05 = false;
                                    c3385LsD1112.A00 = 12.0f;
                                    c3385LsD1112.A01 = r11111118;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD1112);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21114 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1113 = 2J6.A0d(i2);
                                MGY mgy11114 = MGY.A0N;
                                C5135MhZ c5135MhZ1113 = A0C;
                                float fMax1113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91117 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1113 = new C3089LnR();
                                c3089LnR1113.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1113 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111119 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1113 = new C3385LsD();
                                c3385LsD1113.A03 = list6;
                                c3385LsD1113.A02 = c6403NEb;
                                c3385LsD1113.A04 = false;
                                c3385LsD1113.A05 = false;
                                c3385LsD1113.A00 = 12.0f;
                                c3385LsD1113.A01 = r11111119;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1113);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r18 = 2JS.A04;
                        2JR r111111110 = 2JR.A08;
                        1S9 r111111111 = 1S9.A06(A09);
                        1Rt r111111112 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w11 = 18l.A0w(c3247Lpz);
                        arrayListA0w11.add(r8);
                        r12 = new 2JV(r111111112, r111111111, (1S9) null, (1S9) null, (2JS) null, r18, r111111110, (5tT) null, (String) null, arrayListA0w11, false);
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                        }
                        return r12;
                    }
                    str = str4;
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21115 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1114 = 2J6.A0d(i2);
                                MGY mgy11116 = MGY.A0N;
                                C5135MhZ c5135MhZ1114 = A0C;
                                float fMax1114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91118 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1114 = new C3089LnR();
                                c3089LnR1114.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1114 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111113 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1114 = new C3385LsD();
                                c3385LsD1114.A03 = list6;
                                c3385LsD1114.A02 = c6403NEb;
                                c3385LsD1114.A04 = false;
                                c3385LsD1114.A05 = false;
                                c3385LsD1114.A00 = 12.0f;
                                c3385LsD1114.A01 = r111111113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1114);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21116 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1115 = 2J6.A0d(i2);
                                MGY mgy11117 = MGY.A0N;
                                C5135MhZ c5135MhZ1115 = A0C;
                                float fMax1115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91119 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1115 = new C3089LnR();
                                c3089LnR1115.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1115 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111114 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1115 = new C3385LsD();
                                c3385LsD1115.A03 = list6;
                                c3385LsD1115.A02 = c6403NEb;
                                c3385LsD1115.A04 = false;
                                c3385LsD1115.A05 = false;
                                c3385LsD1115.A00 = 12.0f;
                                c3385LsD1115.A01 = r111111114;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1115);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r21117 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1116 = 2J6.A0d(i2);
                            MGY mgy11118 = MGY.A0N;
                            C5135MhZ c5135MhZ1116 = A0C;
                            float fMax1116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911110 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1116 = new C3089LnR();
                            c3089LnR1116.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j1116 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111115 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD1116 = new C3385LsD();
                            c3385LsD1116.A03 = list6;
                            c3385LsD1116.A02 = c6403NEb;
                            c3385LsD1116.A04 = false;
                            c3385LsD1116.A05 = false;
                            c3385LsD1116.A00 = 12.0f;
                            c3385LsD1116.A01 = r111111115;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD1116);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r111111116 = 2JR.A08;
                    1S9 r111111117 = 1S9.A06(A09);
                    1Rt r111111118 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w12 = 18l.A0w(c3247Lpz);
                    arrayListA0w12.add(r8);
                    r12 = new 2JV(r111111118, r111111117, (1S9) null, (1S9) null, (2JS) null, r18, r111111116, (5tT) null, (String) null, arrayListA0w12, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                str4 = null;
                if (!z6) {
                    list7 = QJa.A00;
                    if (z6) {
                    }
                    if (z7) {
                    }
                    r60.A09(-784044365, 0);
                    drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        } else {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        }
                        f2 = 0.0f;
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        r24 = 1Rt.A02;
                        r7 = r24;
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
                    if (str4 != null) {
                        if (z3) {
                            f3 = 0.0f;
                        }
                        if (z9) {
                            if (z3) {
                            }
                        }
                    }
                    1Rt r315 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                    if (str4 == null) {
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
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        } else {
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (list7.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21118 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1117 = 2J6.A0d(i2);
                                    MGY mgy111110 = MGY.A0N;
                                    C5135MhZ c5135MhZ1117 = A0C;
                                    float fMax1117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l911111 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1117 = new C3089LnR();
                                    c3089LnR1117.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j1117 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r111111119 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD1117 = new C3385LsD();
                                    c3385LsD1117.A03 = list6;
                                    c3385LsD1117.A02 = c6403NEb;
                                    c3385LsD1117.A04 = false;
                                    c3385LsD1117.A05 = false;
                                    c3385LsD1117.A00 = 12.0f;
                                    c3385LsD1117.A01 = r111111119;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD1117);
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
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21119 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1118 = 2J6.A0d(i2);
                                    MGY mgy111111 = MGY.A0N;
                                    C5135MhZ c5135MhZ1118 = A0C;
                                    float fMax1118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l911112 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1118 = new C3089LnR();
                                    c3089LnR1118.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j1118 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r1111111110 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD1118 = new C3385LsD();
                                    c3385LsD1118.A03 = list6;
                                    c3385LsD1118.A02 = c6403NEb;
                                    c3385LsD1118.A04 = false;
                                    c3385LsD1118.A05 = false;
                                    c3385LsD1118.A00 = 12.0f;
                                    c3385LsD1118.A01 = r1111111110;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD1118);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211110 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1119 = 2J6.A0d(i2);
                                MGY mgy111112 = MGY.A0N;
                                C5135MhZ c5135MhZ1119 = A0C;
                                float fMax1119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911113 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1119 = new C3089LnR();
                                c3089LnR1119.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1119 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111111 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1119 = new C3385LsD();
                                c3385LsD1119.A03 = list6;
                                c3385LsD1119.A02 = c6403NEb;
                                c3385LsD1119.A04 = false;
                                c3385LsD1119.A05 = false;
                                c3385LsD1119.A00 = 12.0f;
                                c3385LsD1119.A01 = r1111111111;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1119);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r18 = 2JS.A04;
                        2JR r1111111112 = 2JR.A08;
                        1S9 r1111111113 = 1S9.A06(A09);
                        1Rt r1111111114 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w13 = 18l.A0w(c3247Lpz);
                        arrayListA0w13.add(r8);
                        r12 = new 2JV(r1111111114, r1111111113, (1S9) null, (1S9) null, (2JS) null, r18, r1111111112, (5tT) null, (String) null, arrayListA0w13, false);
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                        }
                        return r12;
                    }
                    str = str4;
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211111 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11110 = 2J6.A0d(i2);
                                MGY mgy111114 = MGY.A0N;
                                C5135MhZ c5135MhZ11110 = A0C;
                                float fMax11110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911114 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11110 = new C3089LnR();
                                c3089LnR11110.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j11110 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111115 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD11110 = new C3385LsD();
                                c3385LsD11110.A03 = list6;
                                c3385LsD11110.A02 = c6403NEb;
                                c3385LsD11110.A04 = false;
                                c3385LsD11110.A05 = false;
                                c3385LsD11110.A00 = 12.0f;
                                c3385LsD11110.A01 = r1111111115;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD11110);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211112 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11111 = 2J6.A0d(i2);
                                MGY mgy111115 = MGY.A0N;
                                C5135MhZ c5135MhZ11111 = A0C;
                                float fMax11111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911115 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11111 = new C3089LnR();
                                c3089LnR11111.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j11111 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111116 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD11111 = new C3385LsD();
                                c3385LsD11111.A03 = list6;
                                c3385LsD11111.A02 = c6403NEb;
                                c3385LsD11111.A04 = false;
                                c3385LsD11111.A05 = false;
                                c3385LsD11111.A00 = 12.0f;
                                c3385LsD11111.A01 = r1111111116;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD11111);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211113 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11112 = 2J6.A0d(i2);
                            MGY mgy111116 = MGY.A0N;
                            C5135MhZ c5135MhZ11112 = A0C;
                            float fMax11112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911116 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11112 = new C3089LnR();
                            c3089LnR11112.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11112 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111117 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11112 = new C3385LsD();
                            c3385LsD11112.A03 = list6;
                            c3385LsD11112.A02 = c6403NEb;
                            c3385LsD11112.A04 = false;
                            c3385LsD11112.A05 = false;
                            c3385LsD11112.A00 = 12.0f;
                            c3385LsD11112.A01 = r1111111117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11112);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r1111111118 = 2JR.A08;
                    1S9 r1111111119 = 1S9.A06(A09);
                    1Rt r11111111110 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w14 = 18l.A0w(c3247Lpz);
                    arrayListA0w14.add(r8);
                    r12 = new 2JV(r11111111110, r1111111119, (1S9) null, (1S9) null, (2JS) null, r18, r1111111118, (5tT) null, (String) null, arrayListA0w14, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                if (list7 == null) {
                    list7 = QJa.A00;
                    if (z6) {
                    }
                }
                Integer numA0N = z7 ? AbstractC5346Mmq.A0N(r60, MGY.A10, null) : null;
                r60.A09(-784044365, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    }
                    f2 = fA04;
                    if (!c6403NEb.A0m) {
                        f2 = 0.0f;
                    }
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    r24 = 1Rt.A02;
                    r7 = r24;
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
                            AbstractC1601L6u.A1R(Fv4.A0N(r16, 5H5.A00(r19, Fv4.A0S(r7, jA08))), 7HS.A1t, null, arrayListA0z3);
                            C3665Lwl c3665Lwl = new C3665Lwl();
                            c3665Lwl.A04 = r19;
                            c3665Lwl.A05 = r16;
                            c3665Lwl.A07 = function0;
                            c3665Lwl.A06 = str13;
                            c3665Lwl.A02 = -8.0f;
                            c3665Lwl.A03 = -8.0f;
                            c3665Lwl.A01 = -8.0f;
                            c3665Lwl.A00 = -8.0f;
                            c3665Lwl.A08 = false;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z3.add(c3665Lwl);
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
                if (str4 != null) {
                    if (z3 && r8 == null) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        f = z3 ? 1.0f : 0.0f;
                    }
                }
                1Rt r316 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                if (str4 == null) {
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty() || !list6.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty() && interfaceC6707NSb != null) {
                                if (c6403NEb != null || (mapA0N = c6403NEb.A0V) == null) {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211114 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11113 = 2J6.A0d(i2);
                                MGY mgy111118 = MGY.A0N;
                                C5135MhZ c5135MhZ11113 = A0C;
                                float fMax11113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911117 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11113 = new C3089LnR();
                                c3089LnR11113.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j11113 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD11113 = new C3385LsD();
                                c3385LsD11113.A03 = list6;
                                c3385LsD11113.A02 = c6403NEb;
                                c3385LsD11113.A04 = false;
                                c3385LsD11113.A05 = false;
                                c3385LsD11113.A00 = 12.0f;
                                c3385LsD11113.A01 = r11111111111;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD11113);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211115 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11114 = 2J6.A0d(i2);
                            MGY mgy111119 = MGY.A0N;
                            C5135MhZ c5135MhZ11114 = A0C;
                            float fMax11114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911118 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11114 = new C3089LnR();
                            c3089LnR11114.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11114 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111112 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11114 = new C3385LsD();
                            c3385LsD11114.A03 = list6;
                            c3385LsD11114.A02 = c6403NEb;
                            c3385LsD11114.A04 = false;
                            c3385LsD11114.A05 = false;
                            c3385LsD11114.A00 = 12.0f;
                            c3385LsD11114.A01 = r11111111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11114);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2 || !(z9 || z4)) {
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r18 = 2JS.A04;
                        2JR r11111111113 = 2JR.A08;
                        1S9 r11111111114 = 1S9.A06(A09);
                        1Rt r11111111115 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w16 = 18l.A0w(c3247Lpz);
                        arrayListA0w16.add(r8);
                        r12 = new 2JV(r11111111115, r11111111114, (1S9) null, (1S9) null, (2JS) null, r18, r11111111113, (5tT) null, (String) null, arrayListA0w16, false);
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                        }
                        return r12;
                    }
                    C6527NLb c6527NLb = new C6527NLb(5, r60.A0D.A0L(0YG.class), neu, interfaceC6707NSb, this, r60, c6403NEb, z3);
                    1Rt r1 = r24;
                    if (!z7) {
                        1Rt r120 = 2QL.A0Q(r1, (1S9) null, fValueOf, (Float) null, (Float) null);
                        2JS r2 = 2JS.A04;
                        if (r8 != null) {
                            r20 = 2JR.A08;
                            r15 = 1S9.A06(A09);
                        } else {
                            r20 = null;
                            r15 = null;
                        }
                        ArrayList arrayListA0w17 = 18l.A0w(c3247Lpz);
                        if (z9) {
                            AbstractC1601L6u.A1R(2QL.A0R(Fv7.A0X(r7, AbstractC5346Mmq.A02(r60, MGW.A0a)), r2), 7HS.A0y, AbstractC5346Mmq.A0N(r60, MGY.A2p, null), arrayListA0w17);
                        }
                        if (r8 != null) {
                            arrayListA0w17.add(r8);
                        }
                        2JV r9 = new 2JV(r120, r15, (1S9) null, (1S9) null, (2JS) null, r2, r20, (5tT) null, (String) null, arrayListA0w17, false);
                        Y8J y8jA0m = AbstractC1601L6u.A0m();
                        C6612NOj c6612NOjA03 = C6612NOj.A03(c6527NLb, 157);
                        1Rt r4 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        if (str4 != null) {
                            strA0o = 0SF.A0o(strA0o, ". ", str4);
                        }
                        return AbstractC1600L6t.A0c(r9, Fv7.A0a(r4, strA0o), y8jA0m, c6612NOjA03, null);
                    }
                    1Rt r121 = Fv4.A0N(r30, 5H5.A00(r31, 2QL.A0Q(r1, (1S9) null, fValueOf, (Float) null, (Float) null)));
                    2JS r5 = 2JS.A04;
                    2JR r122 = r8 != null ? 2JR.A08 : null;
                    1S9 r123 = 1S9.A06(A09);
                    ArrayList arrayListA0w18 = 18l.A0w(c3247Lpz);
                    if (z9) {
                        AbstractC1601L6u.A1R(2QL.A0R(Fv7.A0X(r7, AbstractC5346Mmq.A02(r60, MGW.A0a)), r5), 7HS.A0y, AbstractC5346Mmq.A0N(r60, MGY.A2p, null), arrayListA0w18);
                    }
                    if (str4 != null) {
                        strA0o = 0SF.A0o(strA0o, ". ", str4);
                    }
                    float fA02 = r8 == null ? -8.0f : AbstractC5346Mmq.A02(r60, MGW.A0b) + 8.0f;
                    C3665Lwl c3665Lwl2 = new C3665Lwl();
                    c3665Lwl2.A04 = r31;
                    c3665Lwl2.A05 = r30;
                    c3665Lwl2.A07 = c6527NLb;
                    c3665Lwl2.A06 = strA0o;
                    c3665Lwl2.A02 = -8.0f;
                    c3665Lwl2.A03 = -8.0f;
                    c3665Lwl2.A01 = fA02;
                    c3665Lwl2.A00 = -8.0f;
                    c3665Lwl2.A08 = true;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Fv6.A1a(c3665Lwl2, r8, arrayListA0w18);
                    return new 2JV(r121, r123, (1S9) null, (1S9) null, (2JS) null, r5, r122, (5tT) null, (String) null, arrayListA0w18, false);
                }
                str = str4;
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11115 = 2J6.A0d(i2);
                            MGY mgy1111111 = MGY.A0N;
                            C5135MhZ c5135MhZ11115 = A0C;
                            float fMax11115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911119 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11115 = new C3089LnR();
                            c3089LnR11115.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11115 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111116 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11115 = new C3385LsD();
                            c3385LsD11115.A03 = list6;
                            c3385LsD11115.A02 = c6403NEb;
                            c3385LsD11115.A04 = false;
                            c3385LsD11115.A05 = false;
                            c3385LsD11115.A00 = 12.0f;
                            c3385LsD11115.A01 = r11111111116;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11115);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211117 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11116 = 2J6.A0d(i2);
                            MGY mgy1111112 = MGY.A0N;
                            C5135MhZ c5135MhZ11116 = A0C;
                            float fMax11116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111110 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11116 = new C3089LnR();
                            c3089LnR11116.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11116 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111117 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11116 = new C3385LsD();
                            c3385LsD11116.A03 = list6;
                            c3385LsD11116.A02 = c6403NEb;
                            c3385LsD11116.A04 = false;
                            c3385LsD11116.A05 = false;
                            c3385LsD11116.A00 = 12.0f;
                            c3385LsD11116.A01 = r11111111117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11116);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r211118 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d11117 = 2J6.A0d(i2);
                        MGY mgy1111113 = MGY.A0N;
                        C5135MhZ c5135MhZ11117 = A0C;
                        float fMax11117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR11117 = new C3089LnR();
                        c3089LnR11117.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j11117 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111118 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD11117 = new C3385LsD();
                        c3385LsD11117.A03 = list6;
                        c3385LsD11117.A02 = c6403NEb;
                        c3385LsD11117.A04 = false;
                        c3385LsD11117.A05 = false;
                        c3385LsD11117.A00 = 12.0f;
                        c3385LsD11117.A01 = r11111111118;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD11117);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r11111111119 = 2JR.A08;
                1S9 r111111111110 = 1S9.A06(A09);
                1Rt r111111111111 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w19 = 18l.A0w(c3247Lpz);
                arrayListA0w19.add(r8);
                r12 = new 2JV(r111111111111, r111111111110, (1S9) null, (1S9) null, (2JS) null, r18, r11111111119, (5tT) null, (String) null, arrayListA0w19, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
                list6 = QJa.A00;
                if (z7) {
                }
                r60.A09(-784044365, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    r24 = 1Rt.A02;
                    r7 = r24;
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
                if (str4 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r317 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                if (str4 == null) {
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211119 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11118 = 2J6.A0d(i2);
                                MGY mgy1111115 = MGY.A0N;
                                C5135MhZ c5135MhZ11118 = A0C;
                                float fMax11118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9111112 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11118 = new C3089LnR();
                                c3089LnR11118.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j11118 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111112 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD11118 = new C3385LsD();
                                c3385LsD11118.A03 = list6;
                                c3385LsD11118.A02 = c6403NEb;
                                c3385LsD11118.A04 = false;
                                c3385LsD11118.A05 = false;
                                c3385LsD11118.A00 = 12.0f;
                                c3385LsD11118.A01 = r111111111112;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD11118);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11119 = 2J6.A0d(i2);
                                MGY mgy1111116 = MGY.A0N;
                                C5135MhZ c5135MhZ11119 = A0C;
                                float fMax11119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9111113 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11119 = new C3089LnR();
                                c3089LnR11119.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j11119 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111113 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD11119 = new C3385LsD();
                                c3385LsD11119.A03 = list6;
                                c3385LsD11119.A02 = c6403NEb;
                                c3385LsD11119.A04 = false;
                                c3385LsD11119.A05 = false;
                                c3385LsD11119.A00 = 12.0f;
                                c3385LsD11119.A01 = r111111111113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD11119);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111110 = 2J6.A0d(i2);
                            MGY mgy1111117 = MGY.A0N;
                            C5135MhZ c5135MhZ111110 = A0C;
                            float fMax111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111114 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111110 = new C3089LnR();
                            c3089LnR111110.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j111110 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111114 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD111110 = new C3385LsD();
                            c3385LsD111110.A03 = list6;
                            c3385LsD111110.A02 = c6403NEb;
                            c3385LsD111110.A04 = false;
                            c3385LsD111110.A05 = false;
                            c3385LsD111110.A00 = 12.0f;
                            c3385LsD111110.A01 = r111111111114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD111110);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r111111111115 = 2JR.A08;
                    1S9 r111111111116 = 1S9.A06(A09);
                    1Rt r111111111117 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w110 = 18l.A0w(c3247Lpz);
                    arrayListA0w110.add(r8);
                    r12 = new 2JV(r111111111117, r111111111116, (1S9) null, (1S9) null, (2JS) null, r18, r111111111115, (5tT) null, (String) null, arrayListA0w110, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                str = str4;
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111111 = 2J6.A0d(i2);
                            MGY mgy1111119 = MGY.A0N;
                            C5135MhZ c5135MhZ111111 = A0C;
                            float fMax111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111115 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111111 = new C3089LnR();
                            c3089LnR111111.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j111111 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111118 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD111111 = new C3385LsD();
                            c3385LsD111111.A03 = list6;
                            c3385LsD111111.A02 = c6403NEb;
                            c3385LsD111111.A04 = false;
                            c3385LsD111111.A05 = false;
                            c3385LsD111111.A00 = 12.0f;
                            c3385LsD111111.A01 = r111111111118;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD111111);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111112 = 2J6.A0d(i2);
                            MGY mgy11111110 = MGY.A0N;
                            C5135MhZ c5135MhZ111112 = A0C;
                            float fMax111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111116 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111112 = new C3089LnR();
                            c3089LnR111112.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j111112 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111119 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD111112 = new C3385LsD();
                            c3385LsD111112.A03 = list6;
                            c3385LsD111112.A02 = c6403NEb;
                            c3385LsD111112.A04 = false;
                            c3385LsD111112.A05 = false;
                            c3385LsD111112.A00 = 12.0f;
                            c3385LsD111112.A01 = r111111111119;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD111112);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111113 = 2J6.A0d(i2);
                        MGY mgy11111111 = MGY.A0N;
                        C5135MhZ c5135MhZ111113 = A0C;
                        float fMax111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111117 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111113 = new C3089LnR();
                        c3089LnR111113.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111113 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111110 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111113 = new C3385LsD();
                        c3385LsD111113.A03 = list6;
                        c3385LsD111113.A02 = c6403NEb;
                        c3385LsD111113.A04 = false;
                        c3385LsD111113.A05 = false;
                        c3385LsD111113.A00 = 12.0f;
                        c3385LsD111113.A01 = r1111111111110;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111113);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r1111111111111 = 2JR.A08;
                1S9 r1111111111112 = 1S9.A06(A09);
                1Rt r1111111111113 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w111 = 18l.A0w(c3247Lpz);
                arrayListA0w111.add(r8);
                r12 = new 2JV(r1111111111113, r1111111111112, (1S9) null, (1S9) null, (2JS) null, r18, r1111111111111, (5tT) null, (String) null, arrayListA0w111, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
                if (list6 == null) {
                    list6 = QJa.A00;
                }
                if (z7) {
                }
                r60.A09(-784044365, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    r24 = 1Rt.A02;
                    r7 = r24;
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
                if (str4 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r318 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                if (str4 == null) {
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d111114 = 2J6.A0d(i2);
                                MGY mgy11111113 = MGY.A0N;
                                C5135MhZ c5135MhZ111114 = A0C;
                                float fMax111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9111118 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR111114 = new C3089LnR();
                                c3089LnR111114.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j111114 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111111114 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD111114 = new C3385LsD();
                                c3385LsD111114.A03 = list6;
                                c3385LsD111114.A02 = c6403NEb;
                                c3385LsD111114.A04 = false;
                                c3385LsD111114.A05 = false;
                                c3385LsD111114.A00 = 12.0f;
                                c3385LsD111114.A01 = r1111111111114;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD111114);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r2111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d111115 = 2J6.A0d(i2);
                                MGY mgy11111114 = MGY.A0N;
                                C5135MhZ c5135MhZ111115 = A0C;
                                float fMax111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l9111119 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR111115 = new C3089LnR();
                                c3089LnR111115.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j111115 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r1111111111115 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD111115 = new C3385LsD();
                                c3385LsD111115.A03 = list6;
                                c3385LsD111115.A02 = c6403NEb;
                                c3385LsD111115.A04 = false;
                                c3385LsD111115.A05 = false;
                                c3385LsD111115.A00 = 12.0f;
                                c3385LsD111115.A01 = r1111111111115;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD111115);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111116 = 2J6.A0d(i2);
                            MGY mgy11111115 = MGY.A0N;
                            C5135MhZ c5135MhZ111116 = A0C;
                            float fMax111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91111110 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111116 = new C3089LnR();
                            c3089LnR111116.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j111116 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111116 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD111116 = new C3385LsD();
                            c3385LsD111116.A03 = list6;
                            c3385LsD111116.A02 = c6403NEb;
                            c3385LsD111116.A04 = false;
                            c3385LsD111116.A05 = false;
                            c3385LsD111116.A00 = 12.0f;
                            c3385LsD111116.A01 = r1111111111116;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD111116);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r1111111111117 = 2JR.A08;
                    1S9 r1111111111118 = 1S9.A06(A09);
                    1Rt r1111111111119 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w112 = 18l.A0w(c3247Lpz);
                    arrayListA0w112.add(r8);
                    r12 = new 2JV(r1111111111119, r1111111111118, (1S9) null, (1S9) null, (2JS) null, r18, r1111111111117, (5tT) null, (String) null, arrayListA0w112, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                str = str4;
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111117 = 2J6.A0d(i2);
                            MGY mgy11111117 = MGY.A0N;
                            C5135MhZ c5135MhZ111117 = A0C;
                            float fMax111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91111111 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111117 = new C3089LnR();
                            c3089LnR111117.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j111117 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111110 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD111117 = new C3385LsD();
                            c3385LsD111117.A03 = list6;
                            c3385LsD111117.A02 = c6403NEb;
                            c3385LsD111117.A04 = false;
                            c3385LsD111117.A05 = false;
                            c3385LsD111117.A00 = 12.0f;
                            c3385LsD111117.A01 = r11111111111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD111117);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111118 = 2J6.A0d(i2);
                            MGY mgy11111118 = MGY.A0N;
                            C5135MhZ c5135MhZ111118 = A0C;
                            float fMax111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91111112 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111118 = new C3089LnR();
                            c3089LnR111118.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j111118 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD111118 = new C3385LsD();
                            c3385LsD111118.A03 = list6;
                            c3385LsD111118.A02 = c6403NEb;
                            c3385LsD111118.A04 = false;
                            c3385LsD111118.A05 = false;
                            c3385LsD111118.A00 = 12.0f;
                            c3385LsD111118.A01 = r11111111111111;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD111118);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r21111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111119 = 2J6.A0d(i2);
                        MGY mgy11111119 = MGY.A0N;
                        C5135MhZ c5135MhZ111119 = A0C;
                        float fMax111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111113 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111119 = new C3089LnR();
                        c3089LnR111119.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111119 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111111112 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111119 = new C3385LsD();
                        c3385LsD111119.A03 = list6;
                        c3385LsD111119.A02 = c6403NEb;
                        c3385LsD111119.A04 = false;
                        c3385LsD111119.A05 = false;
                        c3385LsD111119.A00 = 12.0f;
                        c3385LsD111119.A01 = r11111111111112;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111119);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r11111111111113 = 2JR.A08;
                1S9 r11111111111114 = 1S9.A06(A09);
                1Rt r11111111111115 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w113 = 18l.A0w(c3247Lpz);
                arrayListA0w113.add(r8);
                r12 = new 2JV(r11111111111115, r11111111111114, (1S9) null, (1S9) null, (2JS) null, r18, r11111111111113, (5tT) null, (String) null, arrayListA0w113, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
            }
            z8 = false;
            z9 = false;
            if (z6) {
                strA0o = this.A04;
            } else {
                strA0o = this.A04;
            }
            if (!z) {
                str4 = null;
                if (!z6) {
                    if (list7 == null) {
                        if (list6 == null) {
                        }
                    }
                    if (z7) {
                    }
                    r60.A09(-784044365, 0);
                    drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        } else {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        }
                        f2 = 0.0f;
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        r24 = 1Rt.A02;
                        r7 = r24;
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
                    if (str4 != null) {
                        if (z3) {
                            f3 = 0.0f;
                        }
                        if (z9) {
                            if (z3) {
                            }
                        }
                    }
                    1Rt r319 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                    if (str4 == null) {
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
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        } else {
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (list7.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1111110 = 2J6.A0d(i2);
                                    MGY mgy111111111 = MGY.A0N;
                                    C5135MhZ c5135MhZ1111110 = A0C;
                                    float fMax1111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l91111114 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1111110 = new C3089LnR();
                                    c3089LnR1111110.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j1111110 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111111111116 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD1111110 = new C3385LsD();
                                    c3385LsD1111110.A03 = list6;
                                    c3385LsD1111110.A02 = c6403NEb;
                                    c3385LsD1111110.A04 = false;
                                    c3385LsD1111110.A05 = false;
                                    c3385LsD1111110.A00 = 12.0f;
                                    c3385LsD1111110.A01 = r11111111111116;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD1111110);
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
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1111111 = 2J6.A0d(i2);
                                    MGY mgy111111112 = MGY.A0N;
                                    C5135MhZ c5135MhZ1111111 = A0C;
                                    float fMax1111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l91111115 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1111111 = new C3089LnR();
                                    c3089LnR1111111.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j1111111 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111111111117 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD1111111 = new C3385LsD();
                                    c3385LsD1111111.A03 = list6;
                                    c3385LsD1111111.A02 = c6403NEb;
                                    c3385LsD1111111.A04 = false;
                                    c3385LsD1111111.A05 = false;
                                    c3385LsD1111111.A00 = 12.0f;
                                    c3385LsD1111111.A01 = r11111111111117;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD1111111);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111112 = 2J6.A0d(i2);
                                MGY mgy111111113 = MGY.A0N;
                                C5135MhZ c5135MhZ1111112 = A0C;
                                float fMax1111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91111116 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111112 = new C3089LnR();
                                c3089LnR1111112.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1111112 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111118 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1111112 = new C3385LsD();
                                c3385LsD1111112.A03 = list6;
                                c3385LsD1111112.A02 = c6403NEb;
                                c3385LsD1111112.A04 = false;
                                c3385LsD1111112.A05 = false;
                                c3385LsD1111112.A00 = 12.0f;
                                c3385LsD1111112.A01 = r11111111111118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1111112);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r18 = 2JS.A04;
                        2JR r11111111111119 = 2JR.A08;
                        1S9 r111111111111110 = 1S9.A06(A09);
                        1Rt r111111111111111 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w114 = 18l.A0w(c3247Lpz);
                        arrayListA0w114.add(r8);
                        r12 = new 2JV(r111111111111111, r111111111111110, (1S9) null, (1S9) null, (2JS) null, r18, r11111111111119, (5tT) null, (String) null, arrayListA0w114, false);
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                        }
                        return r12;
                    }
                    str = str4;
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111113 = 2J6.A0d(i2);
                                MGY mgy111111115 = MGY.A0N;
                                C5135MhZ c5135MhZ1111113 = A0C;
                                float fMax1111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91111117 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111113 = new C3089LnR();
                                c3089LnR1111113.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1111113 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111111112 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1111113 = new C3385LsD();
                                c3385LsD1111113.A03 = list6;
                                c3385LsD1111113.A02 = c6403NEb;
                                c3385LsD1111113.A04 = false;
                                c3385LsD1111113.A05 = false;
                                c3385LsD1111113.A00 = 12.0f;
                                c3385LsD1111113.A01 = r111111111111112;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1111113);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111114 = 2J6.A0d(i2);
                                MGY mgy111111116 = MGY.A0N;
                                C5135MhZ c5135MhZ1111114 = A0C;
                                float fMax1111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91111118 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111114 = new C3089LnR();
                                c3089LnR1111114.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1111114 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111111113 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1111114 = new C3385LsD();
                                c3385LsD1111114.A03 = list6;
                                c3385LsD1111114.A02 = c6403NEb;
                                c3385LsD1111114.A04 = false;
                                c3385LsD1111114.A05 = false;
                                c3385LsD1111114.A00 = 12.0f;
                                c3385LsD1111114.A01 = r111111111111113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1111114);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r21111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1111115 = 2J6.A0d(i2);
                            MGY mgy111111117 = MGY.A0N;
                            C5135MhZ c5135MhZ1111115 = A0C;
                            float fMax1111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91111119 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1111115 = new C3089LnR();
                            c3089LnR1111115.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j1111115 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111111114 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD1111115 = new C3385LsD();
                            c3385LsD1111115.A03 = list6;
                            c3385LsD1111115.A02 = c6403NEb;
                            c3385LsD1111115.A04 = false;
                            c3385LsD1111115.A05 = false;
                            c3385LsD1111115.A00 = 12.0f;
                            c3385LsD1111115.A01 = r111111111111114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD1111115);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r111111111111115 = 2JR.A08;
                    1S9 r111111111111116 = 1S9.A06(A09);
                    1Rt r111111111111117 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w115 = 18l.A0w(c3247Lpz);
                    arrayListA0w115.add(r8);
                    r12 = new 2JV(r111111111111117, r111111111111116, (1S9) null, (1S9) null, (2JS) null, r18, r111111111111115, (5tT) null, (String) null, arrayListA0w115, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                list6 = QJa.A00;
                if (z7) {
                }
                r60.A09(-784044365, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    r24 = 1Rt.A02;
                    r7 = r24;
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
                if (str4 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r3110 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                if (str4 == null) {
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111116 = 2J6.A0d(i2);
                                MGY mgy111111119 = MGY.A0N;
                                C5135MhZ c5135MhZ1111116 = A0C;
                                float fMax1111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111110 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111116 = new C3089LnR();
                                c3089LnR1111116.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1111116 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111111118 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1111116 = new C3385LsD();
                                c3385LsD1111116.A03 = list6;
                                c3385LsD1111116.A02 = c6403NEb;
                                c3385LsD1111116.A04 = false;
                                c3385LsD1111116.A05 = false;
                                c3385LsD1111116.A00 = 12.0f;
                                c3385LsD1111116.A01 = r111111111111118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1111116);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111117 = 2J6.A0d(i2);
                                MGY mgy1111111110 = MGY.A0N;
                                C5135MhZ c5135MhZ1111117 = A0C;
                                float fMax1111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111111 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111117 = new C3089LnR();
                                c3089LnR1111117.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1111117 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111111119 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1111117 = new C3385LsD();
                                c3385LsD1111117.A03 = list6;
                                c3385LsD1111117.A02 = c6403NEb;
                                c3385LsD1111117.A04 = false;
                                c3385LsD1111117.A05 = false;
                                c3385LsD1111117.A00 = 12.0f;
                                c3385LsD1111117.A01 = r111111111111119;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1111117);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r21111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1111118 = 2J6.A0d(i2);
                            MGY mgy1111111111 = MGY.A0N;
                            C5135MhZ c5135MhZ1111118 = A0C;
                            float fMax1111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111112 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1111118 = new C3089LnR();
                            c3089LnR1111118.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j1111118 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111110 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD1111118 = new C3385LsD();
                            c3385LsD1111118.A03 = list6;
                            c3385LsD1111118.A02 = c6403NEb;
                            c3385LsD1111118.A04 = false;
                            c3385LsD1111118.A05 = false;
                            c3385LsD1111118.A00 = 12.0f;
                            c3385LsD1111118.A01 = r1111111111111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD1111118);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r1111111111111111 = 2JR.A08;
                    1S9 r1111111111111112 = 1S9.A06(A09);
                    1Rt r1111111111111113 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w116 = 18l.A0w(c3247Lpz);
                    arrayListA0w116.add(r8);
                    r12 = new 2JV(r1111111111111113, r1111111111111112, (1S9) null, (1S9) null, (2JS) null, r18, r1111111111111111, (5tT) null, (String) null, arrayListA0w116, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                str = str4;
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1111119 = 2J6.A0d(i2);
                            MGY mgy1111111113 = MGY.A0N;
                            C5135MhZ c5135MhZ1111119 = A0C;
                            float fMax1111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111113 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1111119 = new C3089LnR();
                            c3089LnR1111119.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j1111119 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111114 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD1111119 = new C3385LsD();
                            c3385LsD1111119.A03 = list6;
                            c3385LsD1111119.A02 = c6403NEb;
                            c3385LsD1111119.A04 = false;
                            c3385LsD1111119.A05 = false;
                            c3385LsD1111119.A00 = 12.0f;
                            c3385LsD1111119.A01 = r1111111111111114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD1111119);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111110 = 2J6.A0d(i2);
                            MGY mgy1111111114 = MGY.A0N;
                            C5135MhZ c5135MhZ11111110 = A0C;
                            float fMax11111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111114 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111110 = new C3089LnR();
                            c3089LnR11111110.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11111110 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111115 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11111110 = new C3385LsD();
                            c3385LsD11111110.A03 = list6;
                            c3385LsD11111110.A02 = c6403NEb;
                            c3385LsD11111110.A04 = false;
                            c3385LsD11111110.A05 = false;
                            c3385LsD11111110.A00 = 12.0f;
                            c3385LsD11111110.A01 = r1111111111111115;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11111110);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r211111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d11111111 = 2J6.A0d(i2);
                        MGY mgy1111111115 = MGY.A0N;
                        C5135MhZ c5135MhZ11111111 = A0C;
                        float fMax11111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l911111115 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR11111111 = new C3089LnR();
                        c3089LnR11111111.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j11111111 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111111116 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD11111111 = new C3385LsD();
                        c3385LsD11111111.A03 = list6;
                        c3385LsD11111111.A02 = c6403NEb;
                        c3385LsD11111111.A04 = false;
                        c3385LsD11111111.A05 = false;
                        c3385LsD11111111.A00 = 12.0f;
                        c3385LsD11111111.A01 = r1111111111111116;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD11111111);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r1111111111111117 = 2JR.A08;
                1S9 r1111111111111118 = 1S9.A06(A09);
                1Rt r1111111111111119 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w117 = 18l.A0w(c3247Lpz);
                arrayListA0w117.add(r8);
                r12 = new 2JV(r1111111111111119, r1111111111111118, (1S9) null, (1S9) null, (2JS) null, r18, r1111111111111117, (5tT) null, (String) null, arrayListA0w117, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
            }
            str4 = null;
            if (!z6) {
                if (list7 == null) {
                    if (list6 == null) {
                    }
                }
                if (z7) {
                }
                r60.A09(-784044365, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    r24 = 1Rt.A02;
                    r7 = r24;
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
                if (str4 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r3111 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                if (str4 == null) {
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11111112 = 2J6.A0d(i2);
                                MGY mgy1111111117 = MGY.A0N;
                                C5135MhZ c5135MhZ11111112 = A0C;
                                float fMax11111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111116 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11111112 = new C3089LnR();
                                c3089LnR11111112.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j11111112 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111111110 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD11111112 = new C3385LsD();
                                c3385LsD11111112.A03 = list6;
                                c3385LsD11111112.A02 = c6403NEb;
                                c3385LsD11111112.A04 = false;
                                c3385LsD11111112.A05 = false;
                                c3385LsD11111112.A00 = 12.0f;
                                c3385LsD11111112.A01 = r11111111111111110;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD11111112);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11111113 = 2J6.A0d(i2);
                                MGY mgy1111111118 = MGY.A0N;
                                C5135MhZ c5135MhZ11111113 = A0C;
                                float fMax11111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111117 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11111113 = new C3089LnR();
                                c3089LnR11111113.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j11111113 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111111111 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD11111113 = new C3385LsD();
                                c3385LsD11111113.A03 = list6;
                                c3385LsD11111113.A02 = c6403NEb;
                                c3385LsD11111113.A04 = false;
                                c3385LsD11111113.A05 = false;
                                c3385LsD11111113.A00 = 12.0f;
                                c3385LsD11111113.A01 = r11111111111111111;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD11111113);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111114 = 2J6.A0d(i2);
                            MGY mgy1111111119 = MGY.A0N;
                            C5135MhZ c5135MhZ11111114 = A0C;
                            float fMax11111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111118 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111114 = new C3089LnR();
                            c3089LnR11111114.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11111114 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111112 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11111114 = new C3385LsD();
                            c3385LsD11111114.A03 = list6;
                            c3385LsD11111114.A02 = c6403NEb;
                            c3385LsD11111114.A04 = false;
                            c3385LsD11111114.A05 = false;
                            c3385LsD11111114.A00 = 12.0f;
                            c3385LsD11111114.A01 = r11111111111111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11111114);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r11111111111111113 = 2JR.A08;
                    1S9 r11111111111111114 = 1S9.A06(A09);
                    1Rt r11111111111111115 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w118 = 18l.A0w(c3247Lpz);
                    arrayListA0w118.add(r8);
                    r12 = new 2JV(r11111111111111115, r11111111111111114, (1S9) null, (1S9) null, (2JS) null, r18, r11111111111111113, (5tT) null, (String) null, arrayListA0w118, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                str = str4;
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111115 = 2J6.A0d(i2);
                            MGY mgy11111111111 = MGY.A0N;
                            C5135MhZ c5135MhZ11111115 = A0C;
                            float fMax11111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111119 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111115 = new C3089LnR();
                            c3089LnR11111115.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11111115 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111116 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11111115 = new C3385LsD();
                            c3385LsD11111115.A03 = list6;
                            c3385LsD11111115.A02 = c6403NEb;
                            c3385LsD11111115.A04 = false;
                            c3385LsD11111115.A05 = false;
                            c3385LsD11111115.A00 = 12.0f;
                            c3385LsD11111115.A01 = r11111111111111116;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11111115);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111116 = 2J6.A0d(i2);
                            MGY mgy11111111112 = MGY.A0N;
                            C5135MhZ c5135MhZ11111116 = A0C;
                            float fMax11111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111110 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111116 = new C3089LnR();
                            c3089LnR11111116.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11111116 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111117 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11111116 = new C3385LsD();
                            c3385LsD11111116.A03 = list6;
                            c3385LsD11111116.A02 = c6403NEb;
                            c3385LsD11111116.A04 = false;
                            c3385LsD11111116.A05 = false;
                            c3385LsD11111116.A00 = 12.0f;
                            c3385LsD11111116.A01 = r11111111111111117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11111116);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r211111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d11111117 = 2J6.A0d(i2);
                        MGY mgy11111111113 = MGY.A0N;
                        C5135MhZ c5135MhZ11111117 = A0C;
                        float fMax11111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111111 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR11111117 = new C3089LnR();
                        c3089LnR11111117.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j11111117 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111111111118 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD11111117 = new C3385LsD();
                        c3385LsD11111117.A03 = list6;
                        c3385LsD11111117.A02 = c6403NEb;
                        c3385LsD11111117.A04 = false;
                        c3385LsD11111117.A05 = false;
                        c3385LsD11111117.A00 = 12.0f;
                        c3385LsD11111117.A01 = r11111111111111118;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD11111117);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r11111111111111119 = 2JR.A08;
                1S9 r111111111111111110 = 1S9.A06(A09);
                1Rt r111111111111111111 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w119 = 18l.A0w(c3247Lpz);
                arrayListA0w119.add(r8);
                r12 = new 2JV(r111111111111111111, r111111111111111110, (1S9) null, (1S9) null, (2JS) null, r18, r11111111111111119, (5tT) null, (String) null, arrayListA0w119, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
            }
            list6 = QJa.A00;
            if (z7) {
            }
            r60.A09(-784044365, 0);
            drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    fA03 = 0.0f;
                    fA04 = 0.0f;
                    if (c6403NEb == null) {
                        f2 = fA04;
                        if (!c6403NEb.A0m) {
                        }
                    }
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                }
                f2 = 0.0f;
                r7 = 1Rt.A02;
                r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
            } else {
                r24 = 1Rt.A02;
                r7 = r24;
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
            if (str4 != null) {
                if (z3) {
                    f3 = 0.0f;
                }
                if (z9) {
                    if (z3) {
                    }
                }
            }
            1Rt r3112 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
            if (str4 == null) {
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111118 = 2J6.A0d(i2);
                            MGY mgy11111111115 = MGY.A0N;
                            C5135MhZ c5135MhZ11111118 = A0C;
                            float fMax11111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111112 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111118 = new C3089LnR();
                            c3089LnR11111118.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11111118 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111111111112 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11111118 = new C3385LsD();
                            c3385LsD11111118.A03 = list6;
                            c3385LsD11111118.A02 = c6403NEb;
                            c3385LsD11111118.A04 = false;
                            c3385LsD11111118.A05 = false;
                            c3385LsD11111118.A00 = 12.0f;
                            c3385LsD11111118.A01 = r111111111111111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11111118);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111119 = 2J6.A0d(i2);
                            MGY mgy11111111116 = MGY.A0N;
                            C5135MhZ c5135MhZ11111119 = A0C;
                            float fMax11111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111113 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111119 = new C3089LnR();
                            c3089LnR11111119.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11111119 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111111111113 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11111119 = new C3385LsD();
                            c3385LsD11111119.A03 = list6;
                            c3385LsD11111119.A02 = c6403NEb;
                            c3385LsD11111119.A04 = false;
                            c3385LsD11111119.A05 = false;
                            c3385LsD11111119.A00 = 12.0f;
                            c3385LsD11111119.A01 = r111111111111111113;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11111119);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111110 = 2J6.A0d(i2);
                        MGY mgy11111111117 = MGY.A0N;
                        C5135MhZ c5135MhZ111111110 = A0C;
                        float fMax111111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111114 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111110 = new C3089LnR();
                        c3089LnR111111110.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111111110 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r111111111111111114 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111111110 = new C3385LsD();
                        c3385LsD111111110.A03 = list6;
                        c3385LsD111111110.A02 = c6403NEb;
                        c3385LsD111111110.A04 = false;
                        c3385LsD111111110.A05 = false;
                        c3385LsD111111110.A00 = 12.0f;
                        c3385LsD111111110.A01 = r111111111111111114;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111111110);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r111111111111111115 = 2JR.A08;
                1S9 r111111111111111116 = 1S9.A06(A09);
                1Rt r111111111111111117 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w1110 = 18l.A0w(c3247Lpz);
                arrayListA0w1110.add(r8);
                r12 = new 2JV(r111111111111111117, r111111111111111116, (1S9) null, (1S9) null, (2JS) null, r18, r111111111111111115, (5tT) null, (String) null, arrayListA0w1110, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
            }
            str = str4;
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
                list7 = QJa.A00;
                if (!z11) {
                    list6 = list7;
                }
            } else {
                list7 = QJa.A00;
                if (!z11) {
                    list6 = list7;
                }
            }
            i3 = 8;
            if (c3489Ltt2 == null) {
                i3 = 4;
                if (list7.isEmpty()) {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111 = 2J6.A0d(i2);
                        MGY mgy11111111119 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111 = A0C;
                        float fMax111111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111115 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111 = new C3089LnR();
                        c3089LnR111111111.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111111111 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r111111111111111118 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111111111 = new C3385LsD();
                        c3385LsD111111111.A03 = list6;
                        c3385LsD111111111.A02 = c6403NEb;
                        c3385LsD111111111.A04 = false;
                        c3385LsD111111111.A05 = false;
                        c3385LsD111111111.A00 = 12.0f;
                        c3385LsD111111111.A01 = r111111111111111118;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111111111);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111112 = 2J6.A0d(i2);
                        MGY mgy111111111110 = MGY.A0N;
                        C5135MhZ c5135MhZ111111112 = A0C;
                        float fMax111111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111116 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111112 = new C3089LnR();
                        c3089LnR111111112.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111111112 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r111111111111111119 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111111112 = new C3385LsD();
                        c3385LsD111111112.A03 = list6;
                        c3385LsD111111112.A02 = c6403NEb;
                        c3385LsD111111112.A04 = false;
                        c3385LsD111111112.A05 = false;
                        c3385LsD111111112.A00 = 12.0f;
                        c3385LsD111111112.A01 = r111111111111111119;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111111112);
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
                    arrayListA0z.add(new C3671Lwr());
                }
                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                if (!list7.isEmpty()) {
                    if (c6403NEb != null) {
                        mapA0N = 4NS.A0N();
                    } else {
                        mapA0N = 4NS.A0N();
                    }
                    1Rt r2111111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                    long jA0d111111113 = 2J6.A0d(i2);
                    MGY mgy111111111111 = MGY.A0N;
                    C5135MhZ c5135MhZ111111113 = A0C;
                    float fMax111111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                    L95 l9111111117 = new L95(32, interfaceC6707NSb, r60, this);
                    csz.A0j(mapA0N);
                    C3089LnR c3089LnR111111113 = new C3089LnR();
                    c3089LnR111111113.A05 = list7;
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
                if (!list6.isEmpty()) {
                    long j111111113 = C3385LsD.A06;
                    if (list7.isEmpty()) {
                        jA09 = Fv3.A04(i3);
                    } else {
                        jA09 = 2J6.A09();
                    }
                    1Rt r1111111111111111110 = ANS.A0P(r7, jA09);
                    C3385LsD c3385LsD111111113 = new C3385LsD();
                    c3385LsD111111113.A03 = list6;
                    c3385LsD111111113.A02 = c6403NEb;
                    c3385LsD111111113.A04 = false;
                    c3385LsD111111113.A05 = false;
                    c3385LsD111111113.A00 = 12.0f;
                    c3385LsD111111113.A01 = r1111111111111111110;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3385LsD111111113);
                }
                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (z2) {
            }
            if (r8 == null) {
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                }
                return c3247Lpz;
            }
            r18 = 2JS.A04;
            2JR r1111111111111111111 = 2JR.A08;
            1S9 r1111111111111111112 = 1S9.A06(A09);
            1Rt r1111111111111111113 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
            ArrayList arrayListA0w1111 = 18l.A0w(c3247Lpz);
            arrayListA0w1111.add(r8);
            r12 = new 2JV(r1111111111111111113, r1111111111111111112, (1S9) null, (1S9) null, (2JS) null, r18, r1111111111111111111, (5tT) null, (String) null, arrayListA0w1111, false);
            if (z7) {
                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
            }
            return r12;
            list7 = QJa.A00;
            if (z6) {
                list6 = QJa.A00;
            } else if (list6 == null) {
                list6 = QJa.A00;
            }
            if (z7) {
            }
            r60.A09(-784044365, 0);
            drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    fA03 = 0.0f;
                    fA04 = 0.0f;
                    if (c6403NEb == null) {
                        f2 = fA04;
                        if (!c6403NEb.A0m) {
                        }
                    }
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                }
                f2 = 0.0f;
                r7 = 1Rt.A02;
                r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
            } else {
                r24 = 1Rt.A02;
                r7 = r24;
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
            if (str4 != null) {
                if (z3) {
                    f3 = 0.0f;
                }
                if (z9) {
                    if (z3) {
                    }
                }
            }
            1Rt r3113 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
            if (str4 == null) {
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111111114 = 2J6.A0d(i2);
                            MGY mgy111111111113 = MGY.A0N;
                            C5135MhZ c5135MhZ111111114 = A0C;
                            float fMax111111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111118 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111111114 = new C3089LnR();
                            c3089LnR111111114.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j111111114 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111111114 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD111111114 = new C3385LsD();
                            c3385LsD111111114.A03 = list6;
                            c3385LsD111111114.A02 = c6403NEb;
                            c3385LsD111111114.A04 = false;
                            c3385LsD111111114.A05 = false;
                            c3385LsD111111114.A00 = 12.0f;
                            c3385LsD111111114.A01 = r1111111111111111114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD111111114);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111111115 = 2J6.A0d(i2);
                            MGY mgy111111111114 = MGY.A0N;
                            C5135MhZ c5135MhZ111111115 = A0C;
                            float fMax111111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111119 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111111115 = new C3089LnR();
                            c3089LnR111111115.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j111111115 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111111115 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD111111115 = new C3385LsD();
                            c3385LsD111111115.A03 = list6;
                            c3385LsD111111115.A02 = c6403NEb;
                            c3385LsD111111115.A04 = false;
                            c3385LsD111111115.A05 = false;
                            c3385LsD111111115.A00 = 12.0f;
                            c3385LsD111111115.A01 = r1111111111111111115;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD111111115);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111116 = 2J6.A0d(i2);
                        MGY mgy111111111115 = MGY.A0N;
                        C5135MhZ c5135MhZ111111116 = A0C;
                        float fMax111111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111111110 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111116 = new C3089LnR();
                        c3089LnR111111116.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111111116 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111111111116 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111111116 = new C3385LsD();
                        c3385LsD111111116.A03 = list6;
                        c3385LsD111111116.A02 = c6403NEb;
                        c3385LsD111111116.A04 = false;
                        c3385LsD111111116.A05 = false;
                        c3385LsD111111116.A00 = 12.0f;
                        c3385LsD111111116.A01 = r1111111111111111116;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111111116);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r1111111111111111117 = 2JR.A08;
                1S9 r1111111111111111118 = 1S9.A06(A09);
                1Rt r1111111111111111119 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w1112 = 18l.A0w(c3247Lpz);
                arrayListA0w1112.add(r8);
                r12 = new 2JV(r1111111111111111119, r1111111111111111118, (1S9) null, (1S9) null, (2JS) null, r18, r1111111111111111117, (5tT) null, (String) null, arrayListA0w1112, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
            }
            str = str4;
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
                list7 = QJa.A00;
                if (!z11) {
                    list6 = list7;
                }
            } else {
                list7 = QJa.A00;
                if (!z11) {
                    list6 = list7;
                }
            }
            i3 = 8;
            if (c3489Ltt2 == null) {
                i3 = 4;
                if (list7.isEmpty()) {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111117 = 2J6.A0d(i2);
                        MGY mgy111111111117 = MGY.A0N;
                        C5135MhZ c5135MhZ111111117 = A0C;
                        float fMax111111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111111111 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111117 = new C3089LnR();
                        c3089LnR111111117.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111111117 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111111111111110 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111111117 = new C3385LsD();
                        c3385LsD111111117.A03 = list6;
                        c3385LsD111111117.A02 = c6403NEb;
                        c3385LsD111111117.A04 = false;
                        c3385LsD111111117.A05 = false;
                        c3385LsD111111117.A00 = 12.0f;
                        c3385LsD111111117.A01 = r11111111111111111110;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111111117);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111118 = 2J6.A0d(i2);
                        MGY mgy111111111118 = MGY.A0N;
                        C5135MhZ c5135MhZ111111118 = A0C;
                        float fMax111111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111111112 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111118 = new C3089LnR();
                        c3089LnR111111118.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111111118 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111111111111111 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111111118 = new C3385LsD();
                        c3385LsD111111118.A03 = list6;
                        c3385LsD111111118.A02 = c6403NEb;
                        c3385LsD111111118.A04 = false;
                        c3385LsD111111118.A05 = false;
                        c3385LsD111111118.A00 = 12.0f;
                        c3385LsD111111118.A01 = r11111111111111111111;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111111118);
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
                    arrayListA0z.add(new C3671Lwr());
                }
                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                if (!list7.isEmpty()) {
                    if (c6403NEb != null) {
                        mapA0N = 4NS.A0N();
                    } else {
                        mapA0N = 4NS.A0N();
                    }
                    1Rt r21111111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                    long jA0d111111119 = 2J6.A0d(i2);
                    MGY mgy111111111119 = MGY.A0N;
                    C5135MhZ c5135MhZ111111119 = A0C;
                    float fMax111111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                    L95 l91111111113 = new L95(32, interfaceC6707NSb, r60, this);
                    csz.A0j(mapA0N);
                    C3089LnR c3089LnR111111119 = new C3089LnR();
                    c3089LnR111111119.A05 = list7;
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
                if (!list6.isEmpty()) {
                    long j111111119 = C3385LsD.A06;
                    if (list7.isEmpty()) {
                        jA09 = Fv3.A04(i3);
                    } else {
                        jA09 = 2J6.A09();
                    }
                    1Rt r11111111111111111112 = ANS.A0P(r7, jA09);
                    C3385LsD c3385LsD111111119 = new C3385LsD();
                    c3385LsD111111119.A03 = list6;
                    c3385LsD111111119.A02 = c6403NEb;
                    c3385LsD111111119.A04 = false;
                    c3385LsD111111119.A05 = false;
                    c3385LsD111111119.A00 = 12.0f;
                    c3385LsD111111119.A01 = r11111111111111111112;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3385LsD111111119);
                }
                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (z2) {
            }
            if (r8 == null) {
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                }
                return c3247Lpz;
            }
            r18 = 2JS.A04;
            2JR r11111111111111111113 = 2JR.A08;
            1S9 r11111111111111111114 = 1S9.A06(A09);
            1Rt r11111111111111111115 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
            ArrayList arrayListA0w1113 = 18l.A0w(c3247Lpz);
            arrayListA0w1113.add(r8);
            r12 = new 2JV(r11111111111111111115, r11111111111111111114, (1S9) null, (1S9) null, (2JS) null, r18, r11111111111111111113, (5tT) null, (String) null, arrayListA0w1113, false);
            if (z7) {
                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
            }
            return r12;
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
                str4 = null;
                if (!z6) {
                    if (list7 == null) {
                        if (list6 == null) {
                        }
                    }
                    if (z7) {
                    }
                    r60.A09(-784044365, 0);
                    drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        } else {
                            fA03 = 0.0f;
                            fA04 = 0.0f;
                            if (c6403NEb == null) {
                                f2 = fA04;
                                if (!c6403NEb.A0m) {
                                }
                            }
                            r7 = 1Rt.A02;
                            r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                        }
                        f2 = 0.0f;
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        r24 = 1Rt.A02;
                        r7 = r24;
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
                    if (str4 != null) {
                        if (z3) {
                            f3 = 0.0f;
                        }
                        if (z9) {
                            if (z3) {
                            }
                        }
                    }
                    1Rt r3114 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                    if (str4 == null) {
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
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        } else {
                            list7 = QJa.A00;
                            if (!z11) {
                                list6 = list7;
                            }
                        }
                        i3 = 8;
                        if (c3489Ltt2 == null) {
                            i3 = 4;
                            if (list7.isEmpty()) {
                                if (z7) {
                                    r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                                } else {
                                    r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                                }
                                arrayListA0z = 001.A0z();
                                if (z7) {
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21111111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1111111110 = 2J6.A0d(i2);
                                    MGY mgy1111111111111 = MGY.A0N;
                                    C5135MhZ c5135MhZ1111111110 = A0C;
                                    float fMax1111111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l91111111114 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1111111110 = new C3089LnR();
                                    c3089LnR1111111110.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j1111111110 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111111111111111116 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD1111111110 = new C3385LsD();
                                    c3385LsD1111111110.A03 = list6;
                                    c3385LsD1111111110.A02 = c6403NEb;
                                    c3385LsD1111111110.A04 = false;
                                    c3385LsD1111111110.A05 = false;
                                    c3385LsD1111111110.A00 = 12.0f;
                                    c3385LsD1111111110.A01 = r11111111111111111116;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD1111111110);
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
                                    arrayListA0z.add(new C3671Lwr());
                                }
                                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                                if (!list7.isEmpty()) {
                                    if (c6403NEb != null) {
                                        mapA0N = 4NS.A0N();
                                    } else {
                                        mapA0N = 4NS.A0N();
                                    }
                                    1Rt r21111111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                                    long jA0d1111111111 = 2J6.A0d(i2);
                                    MGY mgy1111111111112 = MGY.A0N;
                                    C5135MhZ c5135MhZ1111111111 = A0C;
                                    float fMax1111111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                    L95 l91111111115 = new L95(32, interfaceC6707NSb, r60, this);
                                    csz.A0j(mapA0N);
                                    C3089LnR c3089LnR1111111111 = new C3089LnR();
                                    c3089LnR1111111111.A05 = list7;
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
                                if (!list6.isEmpty()) {
                                    long j1111111111 = C3385LsD.A06;
                                    if (list7.isEmpty()) {
                                        jA09 = Fv3.A04(i3);
                                    } else {
                                        jA09 = 2J6.A09();
                                    }
                                    1Rt r11111111111111111117 = ANS.A0P(r7, jA09);
                                    C3385LsD c3385LsD1111111111 = new C3385LsD();
                                    c3385LsD1111111111.A03 = list6;
                                    c3385LsD1111111111.A02 = c6403NEb;
                                    c3385LsD1111111111.A04 = false;
                                    c3385LsD1111111111.A05 = false;
                                    c3385LsD1111111111.A00 = 12.0f;
                                    c3385LsD1111111111.A01 = r11111111111111111117;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c3385LsD1111111111);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111111112 = 2J6.A0d(i2);
                                MGY mgy1111111111113 = MGY.A0N;
                                C5135MhZ c5135MhZ1111111112 = A0C;
                                float fMax1111111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91111111116 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111111112 = new C3089LnR();
                                c3089LnR1111111112.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1111111112 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111111111118 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1111111112 = new C3385LsD();
                                c3385LsD1111111112.A03 = list6;
                                c3385LsD1111111112.A02 = c6403NEb;
                                c3385LsD1111111112.A04 = false;
                                c3385LsD1111111112.A05 = false;
                                c3385LsD1111111112.A00 = 12.0f;
                                c3385LsD1111111112.A01 = r11111111111111111118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1111111112);
                            }
                            c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        }
                        if (z2) {
                        }
                        if (r8 == null) {
                            if (z7) {
                                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                            }
                            return c3247Lpz;
                        }
                        r18 = 2JS.A04;
                        2JR r11111111111111111119 = 2JR.A08;
                        1S9 r111111111111111111110 = 1S9.A06(A09);
                        1Rt r111111111111111111111 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                        ArrayList arrayListA0w1114 = 18l.A0w(c3247Lpz);
                        arrayListA0w1114.add(r8);
                        r12 = new 2JV(r111111111111111111111, r111111111111111111110, (1S9) null, (1S9) null, (2JS) null, r18, r11111111111111111119, (5tT) null, (String) null, arrayListA0w1114, false);
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                        }
                        return r12;
                    }
                    str = str4;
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111111113 = 2J6.A0d(i2);
                                MGY mgy1111111111115 = MGY.A0N;
                                C5135MhZ c5135MhZ1111111113 = A0C;
                                float fMax1111111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91111111117 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111111113 = new C3089LnR();
                                c3089LnR1111111113.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1111111113 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111111111111112 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1111111113 = new C3385LsD();
                                c3385LsD1111111113.A03 = list6;
                                c3385LsD1111111113.A02 = c6403NEb;
                                c3385LsD1111111113.A04 = false;
                                c3385LsD1111111113.A05 = false;
                                c3385LsD1111111113.A00 = 12.0f;
                                c3385LsD1111111113.A01 = r111111111111111111112;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1111111113);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111111114 = 2J6.A0d(i2);
                                MGY mgy1111111111116 = MGY.A0N;
                                C5135MhZ c5135MhZ1111111114 = A0C;
                                float fMax1111111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l91111111118 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111111114 = new C3089LnR();
                                c3089LnR1111111114.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1111111114 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111111111111113 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1111111114 = new C3385LsD();
                                c3385LsD1111111114.A03 = list6;
                                c3385LsD1111111114.A02 = c6403NEb;
                                c3385LsD1111111114.A04 = false;
                                c3385LsD1111111114.A05 = false;
                                c3385LsD1111111114.A00 = 12.0f;
                                c3385LsD1111111114.A01 = r111111111111111111113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1111111114);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r21111111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1111111115 = 2J6.A0d(i2);
                            MGY mgy1111111111117 = MGY.A0N;
                            C5135MhZ c5135MhZ1111111115 = A0C;
                            float fMax1111111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l91111111119 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1111111115 = new C3089LnR();
                            c3089LnR1111111115.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j1111111115 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111111111111114 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD1111111115 = new C3385LsD();
                            c3385LsD1111111115.A03 = list6;
                            c3385LsD1111111115.A02 = c6403NEb;
                            c3385LsD1111111115.A04 = false;
                            c3385LsD1111111115.A05 = false;
                            c3385LsD1111111115.A00 = 12.0f;
                            c3385LsD1111111115.A01 = r111111111111111111114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD1111111115);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r111111111111111111115 = 2JR.A08;
                    1S9 r111111111111111111116 = 1S9.A06(A09);
                    1Rt r111111111111111111117 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w1115 = 18l.A0w(c3247Lpz);
                    arrayListA0w1115.add(r8);
                    r12 = new 2JV(r111111111111111111117, r111111111111111111116, (1S9) null, (1S9) null, (2JS) null, r18, r111111111111111111115, (5tT) null, (String) null, arrayListA0w1115, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                list6 = QJa.A00;
                if (z7) {
                }
                r60.A09(-784044365, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    r24 = 1Rt.A02;
                    r7 = r24;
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
                if (str4 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r3115 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                if (str4 == null) {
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111111116 = 2J6.A0d(i2);
                                MGY mgy1111111111119 = MGY.A0N;
                                C5135MhZ c5135MhZ1111111116 = A0C;
                                float fMax1111111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111111110 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111111116 = new C3089LnR();
                                c3089LnR1111111116.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1111111116 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111111111111118 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1111111116 = new C3385LsD();
                                c3385LsD1111111116.A03 = list6;
                                c3385LsD1111111116.A02 = c6403NEb;
                                c3385LsD1111111116.A04 = false;
                                c3385LsD1111111116.A05 = false;
                                c3385LsD1111111116.A00 = 12.0f;
                                c3385LsD1111111116.A01 = r111111111111111111118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1111111116);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r21111111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d1111111117 = 2J6.A0d(i2);
                                MGY mgy11111111111110 = MGY.A0N;
                                C5135MhZ c5135MhZ1111111117 = A0C;
                                float fMax1111111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111111111 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR1111111117 = new C3089LnR();
                                c3089LnR1111111117.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j1111111117 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r111111111111111111119 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD1111111117 = new C3385LsD();
                                c3385LsD1111111117.A03 = list6;
                                c3385LsD1111111117.A02 = c6403NEb;
                                c3385LsD1111111117.A04 = false;
                                c3385LsD1111111117.A05 = false;
                                c3385LsD1111111117.A00 = 12.0f;
                                c3385LsD1111111117.A01 = r111111111111111111119;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD1111111117);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r21111111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1111111118 = 2J6.A0d(i2);
                            MGY mgy11111111111111 = MGY.A0N;
                            C5135MhZ c5135MhZ1111111118 = A0C;
                            float fMax1111111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111111112 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1111111118 = new C3089LnR();
                            c3089LnR1111111118.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j1111111118 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111111111110 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD1111111118 = new C3385LsD();
                            c3385LsD1111111118.A03 = list6;
                            c3385LsD1111111118.A02 = c6403NEb;
                            c3385LsD1111111118.A04 = false;
                            c3385LsD1111111118.A05 = false;
                            c3385LsD1111111118.A00 = 12.0f;
                            c3385LsD1111111118.A01 = r1111111111111111111110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD1111111118);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r1111111111111111111111 = 2JR.A08;
                    1S9 r1111111111111111111112 = 1S9.A06(A09);
                    1Rt r1111111111111111111113 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w1116 = 18l.A0w(c3247Lpz);
                    arrayListA0w1116.add(r8);
                    r12 = new 2JV(r1111111111111111111113, r1111111111111111111112, (1S9) null, (1S9) null, (2JS) null, r18, r1111111111111111111111, (5tT) null, (String) null, arrayListA0w1116, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                str = str4;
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d1111111119 = 2J6.A0d(i2);
                            MGY mgy11111111111113 = MGY.A0N;
                            C5135MhZ c5135MhZ1111111119 = A0C;
                            float fMax1111111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111111113 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR1111111119 = new C3089LnR();
                            c3089LnR1111111119.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j1111111119 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111111111114 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD1111111119 = new C3385LsD();
                            c3385LsD1111111119.A03 = list6;
                            c3385LsD1111111119.A02 = c6403NEb;
                            c3385LsD1111111119.A04 = false;
                            c3385LsD1111111119.A05 = false;
                            c3385LsD1111111119.A00 = 12.0f;
                            c3385LsD1111111119.A01 = r1111111111111111111114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD1111111119);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111111110 = 2J6.A0d(i2);
                            MGY mgy11111111111114 = MGY.A0N;
                            C5135MhZ c5135MhZ11111111110 = A0C;
                            float fMax11111111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111111114 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111111110 = new C3089LnR();
                            c3089LnR11111111110.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11111111110 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111111111115 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11111111110 = new C3385LsD();
                            c3385LsD11111111110.A03 = list6;
                            c3385LsD11111111110.A02 = c6403NEb;
                            c3385LsD11111111110.A04 = false;
                            c3385LsD11111111110.A05 = false;
                            c3385LsD11111111110.A00 = 12.0f;
                            c3385LsD11111111110.A01 = r1111111111111111111115;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11111111110);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r211111111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d11111111111 = 2J6.A0d(i2);
                        MGY mgy11111111111115 = MGY.A0N;
                        C5135MhZ c5135MhZ11111111111 = A0C;
                        float fMax11111111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l911111111115 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR11111111111 = new C3089LnR();
                        c3089LnR11111111111.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j11111111111 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111111111111116 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD11111111111 = new C3385LsD();
                        c3385LsD11111111111.A03 = list6;
                        c3385LsD11111111111.A02 = c6403NEb;
                        c3385LsD11111111111.A04 = false;
                        c3385LsD11111111111.A05 = false;
                        c3385LsD11111111111.A00 = 12.0f;
                        c3385LsD11111111111.A01 = r1111111111111111111116;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD11111111111);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r1111111111111111111117 = 2JR.A08;
                1S9 r1111111111111111111118 = 1S9.A06(A09);
                1Rt r1111111111111111111119 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w1117 = 18l.A0w(c3247Lpz);
                arrayListA0w1117.add(r8);
                r12 = new 2JV(r1111111111111111111119, r1111111111111111111118, (1S9) null, (1S9) null, (2JS) null, r18, r1111111111111111111117, (5tT) null, (String) null, arrayListA0w1117, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
            }
            str4 = null;
            if (!z6) {
                if (list7 == null) {
                    if (list6 == null) {
                    }
                }
                if (z7) {
                }
                r60.A09(-784044365, 0);
                drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    } else {
                        fA03 = 0.0f;
                        fA04 = 0.0f;
                        if (c6403NEb == null) {
                            f2 = fA04;
                            if (!c6403NEb.A0m) {
                            }
                        }
                        r7 = 1Rt.A02;
                        r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                    }
                    f2 = 0.0f;
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    r24 = 1Rt.A02;
                    r7 = r24;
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
                if (str4 != null) {
                    if (z3) {
                        f3 = 0.0f;
                    }
                    if (z9) {
                        if (z3) {
                        }
                    }
                }
                1Rt r3116 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
                if (str4 == null) {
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
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    } else {
                        list7 = QJa.A00;
                        if (!z11) {
                            list6 = list7;
                        }
                    }
                    i3 = 8;
                    if (c3489Ltt2 == null) {
                        i3 = 4;
                        if (list7.isEmpty()) {
                            if (z7) {
                                r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                            } else {
                                r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                            }
                            arrayListA0z = 001.A0z();
                            if (z7) {
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211111111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11111111112 = 2J6.A0d(i2);
                                MGY mgy11111111111117 = MGY.A0N;
                                C5135MhZ c5135MhZ11111111112 = A0C;
                                float fMax11111111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111111116 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11111111112 = new C3089LnR();
                                c3089LnR11111111112.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j11111111112 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111111111111110 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD11111111112 = new C3385LsD();
                                c3385LsD11111111112.A03 = list6;
                                c3385LsD11111111112.A02 = c6403NEb;
                                c3385LsD11111111112.A04 = false;
                                c3385LsD11111111112.A05 = false;
                                c3385LsD11111111112.A00 = 12.0f;
                                c3385LsD11111111112.A01 = r11111111111111111111110;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD11111111112);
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
                                arrayListA0z.add(new C3671Lwr());
                            }
                            Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                            if (!list7.isEmpty()) {
                                if (c6403NEb != null) {
                                    mapA0N = 4NS.A0N();
                                } else {
                                    mapA0N = 4NS.A0N();
                                }
                                1Rt r211111111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                                long jA0d11111111113 = 2J6.A0d(i2);
                                MGY mgy11111111111118 = MGY.A0N;
                                C5135MhZ c5135MhZ11111111113 = A0C;
                                float fMax11111111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                                L95 l911111111117 = new L95(32, interfaceC6707NSb, r60, this);
                                csz.A0j(mapA0N);
                                C3089LnR c3089LnR11111111113 = new C3089LnR();
                                c3089LnR11111111113.A05 = list7;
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
                            if (!list6.isEmpty()) {
                                long j11111111113 = C3385LsD.A06;
                                if (list7.isEmpty()) {
                                    jA09 = Fv3.A04(i3);
                                } else {
                                    jA09 = 2J6.A09();
                                }
                                1Rt r11111111111111111111111 = ANS.A0P(r7, jA09);
                                C3385LsD c3385LsD11111111113 = new C3385LsD();
                                c3385LsD11111111113.A03 = list6;
                                c3385LsD11111111113.A02 = c6403NEb;
                                c3385LsD11111111113.A04 = false;
                                c3385LsD11111111113.A05 = false;
                                c3385LsD11111111113.A00 = 12.0f;
                                c3385LsD11111111113.A01 = r11111111111111111111111;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c3385LsD11111111113);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111111114 = 2J6.A0d(i2);
                            MGY mgy11111111111119 = MGY.A0N;
                            C5135MhZ c5135MhZ11111111114 = A0C;
                            float fMax11111111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111111118 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111111114 = new C3089LnR();
                            c3089LnR11111111114.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11111111114 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111111111112 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11111111114 = new C3385LsD();
                            c3385LsD11111111114.A03 = list6;
                            c3385LsD11111111114.A02 = c6403NEb;
                            c3385LsD11111111114.A04 = false;
                            c3385LsD11111111114.A05 = false;
                            c3385LsD11111111114.A00 = 12.0f;
                            c3385LsD11111111114.A01 = r11111111111111111111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11111111114);
                        }
                        c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    if (z2) {
                    }
                    if (r8 == null) {
                        if (z7) {
                            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                        }
                        return c3247Lpz;
                    }
                    r18 = 2JS.A04;
                    2JR r11111111111111111111113 = 2JR.A08;
                    1S9 r11111111111111111111114 = 1S9.A06(A09);
                    1Rt r11111111111111111111115 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0w1118 = 18l.A0w(c3247Lpz);
                    arrayListA0w1118.add(r8);
                    r12 = new 2JV(r11111111111111111111115, r11111111111111111111114, (1S9) null, (1S9) null, (2JS) null, r18, r11111111111111111111113, (5tT) null, (String) null, arrayListA0w1118, false);
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                    }
                    return r12;
                }
                str = str4;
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111111115 = 2J6.A0d(i2);
                            MGY mgy111111111111111 = MGY.A0N;
                            C5135MhZ c5135MhZ11111111115 = A0C;
                            float fMax11111111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l911111111119 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111111115 = new C3089LnR();
                            c3089LnR11111111115.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11111111115 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111111111116 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11111111115 = new C3385LsD();
                            c3385LsD11111111115.A03 = list6;
                            c3385LsD11111111115.A02 = c6403NEb;
                            c3385LsD11111111115.A04 = false;
                            c3385LsD11111111115.A05 = false;
                            c3385LsD11111111115.A00 = 12.0f;
                            c3385LsD11111111115.A01 = r11111111111111111111116;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11111111115);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111111116 = 2J6.A0d(i2);
                            MGY mgy111111111111112 = MGY.A0N;
                            C5135MhZ c5135MhZ11111111116 = A0C;
                            float fMax11111111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111111110 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111111116 = new C3089LnR();
                            c3089LnR11111111116.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11111111116 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r11111111111111111111117 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11111111116 = new C3385LsD();
                            c3385LsD11111111116.A03 = list6;
                            c3385LsD11111111116.A02 = c6403NEb;
                            c3385LsD11111111116.A04 = false;
                            c3385LsD11111111116.A05 = false;
                            c3385LsD11111111116.A00 = 12.0f;
                            c3385LsD11111111116.A01 = r11111111111111111111117;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11111111116);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r211111111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d11111111117 = 2J6.A0d(i2);
                        MGY mgy111111111111113 = MGY.A0N;
                        C5135MhZ c5135MhZ11111111117 = A0C;
                        float fMax11111111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111111111 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR11111111117 = new C3089LnR();
                        c3089LnR11111111117.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j11111111117 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111111111111111118 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD11111111117 = new C3385LsD();
                        c3385LsD11111111117.A03 = list6;
                        c3385LsD11111111117.A02 = c6403NEb;
                        c3385LsD11111111117.A04 = false;
                        c3385LsD11111111117.A05 = false;
                        c3385LsD11111111117.A00 = 12.0f;
                        c3385LsD11111111117.A01 = r11111111111111111111118;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD11111111117);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r11111111111111111111119 = 2JR.A08;
                1S9 r111111111111111111111110 = 1S9.A06(A09);
                1Rt r111111111111111111111111 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w1119 = 18l.A0w(c3247Lpz);
                arrayListA0w1119.add(r8);
                r12 = new 2JV(r111111111111111111111111, r111111111111111111111110, (1S9) null, (1S9) null, (2JS) null, r18, r11111111111111111111119, (5tT) null, (String) null, arrayListA0w1119, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
            }
            list6 = QJa.A00;
            if (z7) {
            }
            r60.A09(-784044365, 0);
            drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    fA03 = 0.0f;
                    fA04 = 0.0f;
                    if (c6403NEb == null) {
                        f2 = fA04;
                        if (!c6403NEb.A0m) {
                        }
                    }
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                }
                f2 = 0.0f;
                r7 = 1Rt.A02;
                r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
            } else {
                r24 = 1Rt.A02;
                r7 = r24;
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
            if (str4 != null) {
                if (z3) {
                    f3 = 0.0f;
                }
                if (z9) {
                    if (z3) {
                    }
                }
            }
            1Rt r3117 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
            if (str4 == null) {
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r211111111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111111118 = 2J6.A0d(i2);
                            MGY mgy111111111111115 = MGY.A0N;
                            C5135MhZ c5135MhZ11111111118 = A0C;
                            float fMax11111111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111111112 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111111118 = new C3089LnR();
                            c3089LnR11111111118.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11111111118 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111111111111111112 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11111111118 = new C3385LsD();
                            c3385LsD11111111118.A03 = list6;
                            c3385LsD11111111118.A02 = c6403NEb;
                            c3385LsD11111111118.A04 = false;
                            c3385LsD11111111118.A05 = false;
                            c3385LsD11111111118.A00 = 12.0f;
                            c3385LsD11111111118.A01 = r111111111111111111111112;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11111111118);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d11111111119 = 2J6.A0d(i2);
                            MGY mgy111111111111116 = MGY.A0N;
                            C5135MhZ c5135MhZ11111111119 = A0C;
                            float fMax11111111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111111113 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR11111111119 = new C3089LnR();
                            c3089LnR11111111119.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j11111111119 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r111111111111111111111113 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD11111111119 = new C3385LsD();
                            c3385LsD11111111119.A03 = list6;
                            c3385LsD11111111119.A02 = c6403NEb;
                            c3385LsD11111111119.A04 = false;
                            c3385LsD11111111119.A05 = false;
                            c3385LsD11111111119.A00 = 12.0f;
                            c3385LsD11111111119.A01 = r111111111111111111111113;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD11111111119);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111111 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111110 = 2J6.A0d(i2);
                        MGY mgy111111111111117 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111110 = A0C;
                        float fMax111111111110 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111111114 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111110 = new C3089LnR();
                        c3089LnR111111111110.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111111111110 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r111111111111111111111114 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111111111110 = new C3385LsD();
                        c3385LsD111111111110.A03 = list6;
                        c3385LsD111111111110.A02 = c6403NEb;
                        c3385LsD111111111110.A04 = false;
                        c3385LsD111111111110.A05 = false;
                        c3385LsD111111111110.A00 = 12.0f;
                        c3385LsD111111111110.A01 = r111111111111111111111114;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111111111110);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r111111111111111111111115 = 2JR.A08;
                1S9 r111111111111111111111116 = 1S9.A06(A09);
                1Rt r111111111111111111111117 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w11110 = 18l.A0w(c3247Lpz);
                arrayListA0w11110.add(r8);
                r12 = new 2JV(r111111111111111111111117, r111111111111111111111116, (1S9) null, (1S9) null, (2JS) null, r18, r111111111111111111111115, (5tT) null, (String) null, arrayListA0w11110, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
            }
            str = str4;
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
                list7 = QJa.A00;
                if (!z11) {
                    list6 = list7;
                }
            } else {
                list7 = QJa.A00;
                if (!z11) {
                    list6 = list7;
                }
            }
            i3 = 8;
            if (c3489Ltt2 == null) {
                i3 = 4;
                if (list7.isEmpty()) {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111112 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111111 = 2J6.A0d(i2);
                        MGY mgy111111111111119 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111111 = A0C;
                        float fMax111111111111 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111111115 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111111 = new C3089LnR();
                        c3089LnR111111111111.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111111111111 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r111111111111111111111118 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111111111111 = new C3385LsD();
                        c3385LsD111111111111.A03 = list6;
                        c3385LsD111111111111.A02 = c6403NEb;
                        c3385LsD111111111111.A04 = false;
                        c3385LsD111111111111.A05 = false;
                        c3385LsD111111111111.A00 = 12.0f;
                        c3385LsD111111111111.A01 = r111111111111111111111118;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111111111111);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111113 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111112 = 2J6.A0d(i2);
                        MGY mgy1111111111111110 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111112 = A0C;
                        float fMax111111111112 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l9111111111116 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111112 = new C3089LnR();
                        c3089LnR111111111112.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111111111112 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r111111111111111111111119 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111111111112 = new C3385LsD();
                        c3385LsD111111111112.A03 = list6;
                        c3385LsD111111111112.A02 = c6403NEb;
                        c3385LsD111111111112.A04 = false;
                        c3385LsD111111111112.A05 = false;
                        c3385LsD111111111112.A00 = 12.0f;
                        c3385LsD111111111112.A01 = r111111111111111111111119;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111111111112);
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
                    arrayListA0z.add(new C3671Lwr());
                }
                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                if (!list7.isEmpty()) {
                    if (c6403NEb != null) {
                        mapA0N = 4NS.A0N();
                    } else {
                        mapA0N = 4NS.A0N();
                    }
                    1Rt r2111111111114 = 2H1.A0N(r7, Fv7.A0x(i3));
                    long jA0d111111111113 = 2J6.A0d(i2);
                    MGY mgy1111111111111111 = MGY.A0N;
                    C5135MhZ c5135MhZ111111111113 = A0C;
                    float fMax111111111113 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                    L95 l9111111111117 = new L95(32, interfaceC6707NSb, r60, this);
                    csz.A0j(mapA0N);
                    C3089LnR c3089LnR111111111113 = new C3089LnR();
                    c3089LnR111111111113.A05 = list7;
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
                if (!list6.isEmpty()) {
                    long j111111111113 = C3385LsD.A06;
                    if (list7.isEmpty()) {
                        jA09 = Fv3.A04(i3);
                    } else {
                        jA09 = 2J6.A09();
                    }
                    1Rt r1111111111111111111111110 = ANS.A0P(r7, jA09);
                    C3385LsD c3385LsD111111111113 = new C3385LsD();
                    c3385LsD111111111113.A03 = list6;
                    c3385LsD111111111113.A02 = c6403NEb;
                    c3385LsD111111111113.A04 = false;
                    c3385LsD111111111113.A05 = false;
                    c3385LsD111111111113.A00 = 12.0f;
                    c3385LsD111111111113.A01 = r1111111111111111111111110;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3385LsD111111111113);
                }
                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (z2) {
            }
            if (r8 == null) {
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                }
                return c3247Lpz;
            }
            r18 = 2JS.A04;
            2JR r1111111111111111111111111 = 2JR.A08;
            1S9 r1111111111111111111111112 = 1S9.A06(A09);
            1Rt r1111111111111111111111113 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
            ArrayList arrayListA0w11111 = 18l.A0w(c3247Lpz);
            arrayListA0w11111.add(r8);
            r12 = new 2JV(r1111111111111111111111113, r1111111111111111111111112, (1S9) null, (1S9) null, (2JS) null, r18, r1111111111111111111111111, (5tT) null, (String) null, arrayListA0w11111, false);
            if (z7) {
                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
            }
            return r12;
            list7 = QJa.A00;
            if (z6) {
                list6 = QJa.A00;
            } else if (list6 == null) {
                list6 = QJa.A00;
            }
            if (z7) {
            }
            r60.A09(-784044365, 0);
            drawableA00 = AbstractC5189MiZ.A00(r60, C6568NMq.A01(numA0N, r60, 48), new Object[]{numA0N});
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
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                } else {
                    fA03 = 0.0f;
                    fA04 = 0.0f;
                    if (c6403NEb == null) {
                        f2 = fA04;
                        if (!c6403NEb.A0m) {
                        }
                    }
                    r7 = 1Rt.A02;
                    r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
                }
                f2 = 0.0f;
                r7 = 1Rt.A02;
                r24 = 20Y.A02(drawableA00, Fv6.A0X(2H1.A0n(2QL.A01(r7), Fv7.A0w(4.0f - fA03), Fv7.A0w(4.0f - f2), Fv7.A0w(4.0f - fA04)), A0B));
            } else {
                r24 = 1Rt.A02;
                r7 = r24;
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
            if (str4 != null) {
                if (z3) {
                    f3 = 0.0f;
                }
                if (z9) {
                    if (z3) {
                    }
                }
            }
            1Rt r3118 = C6612NOj.A01(2QL.A0Q(r7, (1S9) null, Float.valueOf(f), Float.valueOf(f3), (Float) null), this, 158);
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
            if (str4 == null) {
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
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                } else {
                    list7 = QJa.A00;
                    if (!z11) {
                        list6 = list7;
                    }
                }
                i3 = 8;
                if (c3489Ltt2 == null) {
                    i3 = 4;
                    if (list7.isEmpty()) {
                        if (z7) {
                            r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                        } else {
                            r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                        }
                        arrayListA0z = 001.A0z();
                        if (z7) {
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111111115 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111111111114 = 2J6.A0d(i2);
                            MGY mgy1111111111111113 = MGY.A0N;
                            C5135MhZ c5135MhZ111111111114 = A0C;
                            float fMax111111111114 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111111118 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111111111114 = new C3089LnR();
                            c3089LnR111111111114.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j111111111114 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111111111111114 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD111111111114 = new C3385LsD();
                            c3385LsD111111111114.A03 = list6;
                            c3385LsD111111111114.A02 = c6403NEb;
                            c3385LsD111111111114.A04 = false;
                            c3385LsD111111111114.A05 = false;
                            c3385LsD111111111114.A00 = 12.0f;
                            c3385LsD111111111114.A01 = r1111111111111111111111114;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD111111111114);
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
                            arrayListA0z.add(new C3671Lwr());
                        }
                        Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                        if (!list7.isEmpty()) {
                            if (c6403NEb != null) {
                                mapA0N = 4NS.A0N();
                            } else {
                                mapA0N = 4NS.A0N();
                            }
                            1Rt r2111111111116 = 2H1.A0N(r7, Fv7.A0x(i3));
                            long jA0d111111111115 = 2J6.A0d(i2);
                            MGY mgy1111111111111114 = MGY.A0N;
                            C5135MhZ c5135MhZ111111111115 = A0C;
                            float fMax111111111115 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                            L95 l9111111111119 = new L95(32, interfaceC6707NSb, r60, this);
                            csz.A0j(mapA0N);
                            C3089LnR c3089LnR111111111115 = new C3089LnR();
                            c3089LnR111111111115.A05 = list7;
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
                        if (!list6.isEmpty()) {
                            long j111111111115 = C3385LsD.A06;
                            if (list7.isEmpty()) {
                                jA09 = Fv3.A04(i3);
                            } else {
                                jA09 = 2J6.A09();
                            }
                            1Rt r1111111111111111111111115 = ANS.A0P(r7, jA09);
                            C3385LsD c3385LsD111111111115 = new C3385LsD();
                            c3385LsD111111111115.A03 = list6;
                            c3385LsD111111111115.A02 = c6403NEb;
                            c3385LsD111111111115.A04 = false;
                            c3385LsD111111111115.A05 = false;
                            c3385LsD111111111115.A00 = 12.0f;
                            c3385LsD111111111115.A01 = r1111111111111111111111115;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c3385LsD111111111115);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111117 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111116 = 2J6.A0d(i2);
                        MGY mgy1111111111111115 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111116 = A0C;
                        float fMax111111111116 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111111111110 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111116 = new C3089LnR();
                        c3089LnR111111111116.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111111111116 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r1111111111111111111111116 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111111111116 = new C3385LsD();
                        c3385LsD111111111116.A03 = list6;
                        c3385LsD111111111116.A02 = c6403NEb;
                        c3385LsD111111111116.A04 = false;
                        c3385LsD111111111116.A05 = false;
                        c3385LsD111111111116.A00 = 12.0f;
                        c3385LsD111111111116.A01 = r1111111111111111111111116;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111111111116);
                    }
                    c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (z2) {
                }
                if (r8 == null) {
                    if (z7) {
                        return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                    }
                    return c3247Lpz;
                }
                r18 = 2JS.A04;
                2JR r1111111111111111111111117 = 2JR.A08;
                1S9 r1111111111111111111111118 = 1S9.A06(A09);
                1Rt r1111111111111111111111119 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0w11112 = 18l.A0w(c3247Lpz);
                arrayListA0w11112.add(r8);
                r12 = new 2JV(r1111111111111111111111119, r1111111111111111111111118, (1S9) null, (1S9) null, (2JS) null, r18, r1111111111111111111111117, (5tT) null, (String) null, arrayListA0w11112, false);
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
                }
                return r12;
            }
            str = str4;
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
                list7 = QJa.A00;
                if (!z11) {
                    list6 = list7;
                }
            } else {
                list7 = QJa.A00;
                if (!z11) {
                    list6 = list7;
                }
            }
            i3 = 8;
            if (c3489Ltt2 == null) {
                i3 = 4;
                if (list7.isEmpty()) {
                    if (z7) {
                        r36 = 2QL.A0Q(r7, (1S9) null, fValueOf, fValueOf, (Float) null);
                    } else {
                        r36 = 2QL.A0Q(r7, (1S9) null, Float.valueOf(z9 ? 1.0f : 0.0f), fValueOf, (Float) null);
                    }
                    arrayListA0z = 001.A0z();
                    if (z7) {
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111118 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111117 = 2J6.A0d(i2);
                        MGY mgy1111111111111117 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111117 = A0C;
                        float fMax111111111117 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111111111111 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111117 = new C3089LnR();
                        c3089LnR111111111117.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111111111117 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111111111111111111110 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111111111117 = new C3385LsD();
                        c3385LsD111111111117.A03 = list6;
                        c3385LsD111111111117.A02 = c6403NEb;
                        c3385LsD111111111117.A04 = false;
                        c3385LsD111111111117.A05 = false;
                        c3385LsD111111111117.A00 = 12.0f;
                        c3385LsD111111111117.A01 = r11111111111111111111111110;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111111111117);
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
                        arrayListA0z.add(new C3671Lwr());
                    }
                    Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                    if (!list7.isEmpty()) {
                        if (c6403NEb != null) {
                            mapA0N = 4NS.A0N();
                        } else {
                            mapA0N = 4NS.A0N();
                        }
                        1Rt r2111111111119 = 2H1.A0N(r7, Fv7.A0x(i3));
                        long jA0d111111111118 = 2J6.A0d(i2);
                        MGY mgy1111111111111118 = MGY.A0N;
                        C5135MhZ c5135MhZ111111111118 = A0C;
                        float fMax111111111118 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                        L95 l91111111111112 = new L95(32, interfaceC6707NSb, r60, this);
                        csz.A0j(mapA0N);
                        C3089LnR c3089LnR111111111118 = new C3089LnR();
                        c3089LnR111111111118.A05 = list7;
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
                    if (!list6.isEmpty()) {
                        long j111111111118 = C3385LsD.A06;
                        if (list7.isEmpty()) {
                            jA09 = Fv3.A04(i3);
                        } else {
                            jA09 = 2J6.A09();
                        }
                        1Rt r11111111111111111111111111 = ANS.A0P(r7, jA09);
                        C3385LsD c3385LsD111111111118 = new C3385LsD();
                        c3385LsD111111111118.A03 = list6;
                        c3385LsD111111111118.A02 = c6403NEb;
                        c3385LsD111111111118.A04 = false;
                        c3385LsD111111111118.A05 = false;
                        c3385LsD111111111118.A00 = 12.0f;
                        c3385LsD111111111118.A01 = r11111111111111111111111111;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3385LsD111111111118);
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
                    arrayListA0z.add(new C3671Lwr());
                }
                Fv6.A1a(c3247Lpz, c3247Lpz2, arrayListA0z);
                if (!list7.isEmpty()) {
                    if (c6403NEb != null) {
                        mapA0N = 4NS.A0N();
                    } else {
                        mapA0N = 4NS.A0N();
                    }
                    1Rt r21111111111110 = 2H1.A0N(r7, Fv7.A0x(i3));
                    long jA0d111111111119 = 2J6.A0d(i2);
                    MGY mgy1111111111111119 = MGY.A0N;
                    C5135MhZ c5135MhZ111111111119 = A0C;
                    float fMax111111111119 = Math.max(19.0f, AbstractC5346Mmq.A02(r60, MGW.A0V) + 6.0f);
                    L95 l91111111111113 = new L95(32, interfaceC6707NSb, r60, this);
                    csz.A0j(mapA0N);
                    C3089LnR c3089LnR111111111119 = new C3089LnR();
                    c3089LnR111111111119.A05 = list7;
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
                if (!list6.isEmpty()) {
                    long j111111111119 = C3385LsD.A06;
                    if (list7.isEmpty()) {
                        jA09 = Fv3.A04(i3);
                    } else {
                        jA09 = 2J6.A09();
                    }
                    1Rt r11111111111111111111111112 = ANS.A0P(r7, jA09);
                    C3385LsD c3385LsD111111111119 = new C3385LsD();
                    c3385LsD111111111119.A03 = list6;
                    c3385LsD111111111119.A02 = c6403NEb;
                    c3385LsD111111111119.A04 = false;
                    c3385LsD111111111119.A05 = false;
                    c3385LsD111111111119.A00 = 12.0f;
                    c3385LsD111111111119.A01 = r11111111111111111111111112;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3385LsD111111111119);
                }
                c3247Lpz = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (z2) {
            }
            if (r8 == null) {
                if (z7) {
                    return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3247Lpz), false);
                }
                return c3247Lpz;
            }
            r18 = 2JS.A04;
            2JR r11111111111111111111111113 = 2JR.A08;
            1S9 r11111111111111111111111114 = 1S9.A06(A09);
            1Rt r11111111111111111111111115 = 2QL.A0Q(r7, (1S9) null, fValueOf, (Float) null, (Float) null);
            ArrayList arrayListA0w11113 = 18l.A0w(c3247Lpz);
            arrayListA0w11113.add(r8);
            r12 = new 2JV(r11111111111111111111111115, r11111111111111111111111114, (1S9) null, (1S9) null, (2JS) null, r18, r11111111111111111111111113, (5tT) null, (String) null, arrayListA0w11113, false);
            if (z7) {
                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, 18l.A0w(r12), false);
            }
            return r12;
        } catch (Throwable th) {
            r60.A07();
            throw th;
        }
    }
}
