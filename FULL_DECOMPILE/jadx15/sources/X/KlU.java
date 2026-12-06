package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.plugins.threadview.threadpreviewhintcard.PublicChannelsThreadPreviewHintCardImplementation;
import com.facebook.xapp.messaging.modularsync.thread.util.ThreadPkToFbIdConverter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlU extends Vuw implements Function1 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlU(int i, long j, Object obj, Object obj2, Object obj3) {
        super(1);
        this.$t = i;
        this.A03 = obj;
        this.A01 = obj3;
        this.A00 = j;
        this.A02 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x021a A[Catch: all -> 0x0238, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:38:0x0139, B:41:0x0149, B:43:0x014f, B:45:0x0155, B:47:0x015c, B:48:0x0160, B:50:0x0164, B:51:0x016d, B:53:0x0177, B:55:0x0180, B:57:0x0184, B:95:0x020a, B:101:0x021a, B:62:0x0190, B:68:0x019c, B:73:0x01a4, B:75:0x01a9, B:76:0x01b7, B:79:0x01bd, B:81:0x01c9, B:83:0x01d5, B:84:0x01dc, B:85:0x01de, B:87:0x01eb, B:88:0x01f8, B:90:0x01fc, B:92:0x0200, B:94:0x0206), top: B:105:0x0139, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0190 A[Catch: all -> 0x0238, TryCatch #0 {, blocks: (B:38:0x0139, B:41:0x0149, B:43:0x014f, B:45:0x0155, B:47:0x015c, B:48:0x0160, B:50:0x0164, B:51:0x016d, B:53:0x0177, B:55:0x0180, B:57:0x0184, B:95:0x020a, B:101:0x021a, B:62:0x0190, B:68:0x019c, B:73:0x01a4, B:75:0x01a9, B:76:0x01b7, B:79:0x01bd, B:81:0x01c9, B:83:0x01d5, B:84:0x01dc, B:85:0x01de, B:87:0x01eb, B:88:0x01f8, B:90:0x01fc, B:92:0x0200, B:94:0x0206), top: B:105:0x0139, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0196  */
    /* JADX WARN: Code duplicated, block: B:66:0x0199  */
    /* JADX WARN: Code duplicated, block: B:67:0x019b  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a9 A[Catch: all -> 0x0238, TryCatch #0 {, blocks: (B:38:0x0139, B:41:0x0149, B:43:0x014f, B:45:0x0155, B:47:0x015c, B:48:0x0160, B:50:0x0164, B:51:0x016d, B:53:0x0177, B:55:0x0180, B:57:0x0184, B:95:0x020a, B:101:0x021a, B:62:0x0190, B:68:0x019c, B:73:0x01a4, B:75:0x01a9, B:76:0x01b7, B:79:0x01bd, B:81:0x01c9, B:83:0x01d5, B:84:0x01dc, B:85:0x01de, B:87:0x01eb, B:88:0x01f8, B:90:0x01fc, B:92:0x0200, B:94:0x0206), top: B:105:0x0139, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x01d5 A[Catch: all -> 0x0238, TryCatch #0 {, blocks: (B:38:0x0139, B:41:0x0149, B:43:0x014f, B:45:0x0155, B:47:0x015c, B:48:0x0160, B:50:0x0164, B:51:0x016d, B:53:0x0177, B:55:0x0180, B:57:0x0184, B:95:0x020a, B:101:0x021a, B:62:0x0190, B:68:0x019c, B:73:0x01a4, B:75:0x01a9, B:76:0x01b7, B:79:0x01bd, B:81:0x01c9, B:83:0x01d5, B:84:0x01dc, B:85:0x01de, B:87:0x01eb, B:88:0x01f8, B:90:0x01fc, B:92:0x0200, B:94:0x0206), top: B:105:0x0139, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01fc A[Catch: all -> 0x0238, TryCatch #0 {, blocks: (B:38:0x0139, B:41:0x0149, B:43:0x014f, B:45:0x0155, B:47:0x015c, B:48:0x0160, B:50:0x0164, B:51:0x016d, B:53:0x0177, B:55:0x0180, B:57:0x0184, B:95:0x020a, B:101:0x021a, B:62:0x0190, B:68:0x019c, B:73:0x01a4, B:75:0x01a9, B:76:0x01b7, B:79:0x01bd, B:81:0x01c9, B:83:0x01d5, B:84:0x01dc, B:85:0x01de, B:87:0x01eb, B:88:0x01f8, B:90:0x01fc, B:92:0x0200, B:94:0x0206), top: B:105:0x0139, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0200 A[Catch: all -> 0x0238, TryCatch #0 {, blocks: (B:38:0x0139, B:41:0x0149, B:43:0x014f, B:45:0x0155, B:47:0x015c, B:48:0x0160, B:50:0x0164, B:51:0x016d, B:53:0x0177, B:55:0x0180, B:57:0x0184, B:95:0x020a, B:101:0x021a, B:62:0x0190, B:68:0x019c, B:73:0x01a4, B:75:0x01a9, B:76:0x01b7, B:79:0x01bd, B:81:0x01c9, B:83:0x01d5, B:84:0x01dc, B:85:0x01de, B:87:0x01eb, B:88:0x01f8, B:90:0x01fc, B:92:0x0200, B:94:0x0206), top: B:105:0x0139, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0206 A[Catch: all -> 0x0238, TryCatch #0 {, blocks: (B:38:0x0139, B:41:0x0149, B:43:0x014f, B:45:0x0155, B:47:0x015c, B:48:0x0160, B:50:0x0164, B:51:0x016d, B:53:0x0177, B:55:0x0180, B:57:0x0184, B:95:0x020a, B:101:0x021a, B:62:0x0190, B:68:0x019c, B:73:0x01a4, B:75:0x01a9, B:76:0x01b7, B:79:0x01bd, B:81:0x01c9, B:83:0x01d5, B:84:0x01dc, B:85:0x01de, B:87:0x01eb, B:88:0x01f8, B:90:0x01fc, B:92:0x0200, B:94:0x0206), top: B:105:0x0139, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x020a A[Catch: all -> 0x0238, PHI: r2
      0x020a: PHI (r2v4 long) = (r2v1 long), (r2v7 long), (r2v8 long) binds: [B:93:0x0204, B:60:0x018c, B:61:0x018e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:38:0x0139, B:41:0x0149, B:43:0x014f, B:45:0x0155, B:47:0x015c, B:48:0x0160, B:50:0x0164, B:51:0x016d, B:53:0x0177, B:55:0x0180, B:57:0x0184, B:95:0x020a, B:101:0x021a, B:62:0x0190, B:68:0x019c, B:73:0x01a4, B:75:0x01a9, B:76:0x01b7, B:79:0x01bd, B:81:0x01c9, B:83:0x01d5, B:84:0x01dc, B:85:0x01de, B:87:0x01eb, B:88:0x01f8, B:90:0x01fc, B:92:0x0200, B:94:0x0206), top: B:105:0x0139, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0213  */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x01a0, please report this as an issue */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int iOrdinal;
        boolean z;
        boolean z2;
        Jkf jkf;
        long j;
        Boolean boolValueOf;
        long j2;
        long j3;
        long jAZ8;
        switch (this.$t) {
            case 0:
                Xuu xuu = (Xuu) obj;
                Dk5 dk5 = (Dk5) this.A03;
                F0l f0l = (F0l) dk5.A02.getValue();
                if (f0l != null) {
                    FtG ftG = f0l.A01;
                    long j4 = dk5.A00;
                    int i = (int) (j4 >> 32);
                    if (i == 0 || ((int) (j4 & 4294967295L)) == 0) {
                        long jFloatToRawIntBits = Float.floatToRawIntBits(1.0f);
                        jAZ8 = (jFloatToRawIntBits << 32) | (jFloatToRawIntBits & 4294967295L);
                    } else {
                        jAZ8 = ftG.AZ8(X7Q.A00(j4), X7Q.A00(this.A00));
                    }
                    long jAAb = f0l.A00.AAb(((Yj5) this.A02).C3O(), (((long) 20T.A01(((int) (j4 & 4294967295L)) * Float.intBitsToFloat((int) (jAZ8 & 4294967295L)))) & 4294967295L) | (((long) 20T.A01(i * Float.intBitsToFloat((int) (jAZ8 >> 32)))) << 32), this.A00);
                    xuu.A0A((XtP) this.A01, new Fe8(jAZ8, 0), (int) (jAAb >> 32), (int) (jAAb & 4294967295L));
                } else {
                    xuu.A09((XtP) this.A01, 0, 0);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                dx2 dx2Var = (dx2) obj;
                csz.A0n(dx2Var);
                e9B e9b = (e9B) 19I.A0F(((PublicChannelsThreadPreviewHintCardImplementation) this.A03).A06);
                long j5 = this.A00;
                e9b.A02(j5);
                boolean z3 = dx2Var == dx2.A03 || dx2Var == dx2.A02;
                BqQ bqQ = (BqQ) this.A02;
                if (z3) {
                    bqQ.A07(j5);
                } else {
                    bqQ.A08(j5);
                }
                ((Function1) this.A01).invoke(dx2Var != dx2.A04 ? dx2Var.name() : null);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                JEM jem = (JEM) obj;
                csz.A0q(jem, 0);
                K1f k1f = (K1f) this.A03;
                long j6 = this.A00;
                Object obj2 = ((1G5) this.A02).element;
                long j7 = ((7M1) this.A01).element;
                synchronized (k1f.A04) {
                    Jor jor = (Jor) k1f.A05.get(Long.valueOf(j6));
                    if (jor != null && jor == obj2 && j7 > jor.A05) {
                        jor.A05 = j7;
                        if (jor.A01 > 0) {
                            jor.A0D = true;
                            if (jem == JEM.A04) {
                                jor.A0A = true;
                            }
                        } else if (jem == JEM.A04) {
                            jor.A0A = true;
                            jor.A0E = true;
                            jor.A0C = true;
                        } else {
                            long jA00 = 19I.A00(k1f.A00);
                            boolean z4 = jor.A0E;
                            if (z4) {
                                iOrdinal = jem.ordinal();
                                if (iOrdinal == 0) {
                                    z = true;
                                } else if (iOrdinal == 1) {
                                    z = false;
                                } else {
                                    K1f.A01(k1f, j6);
                                }
                                if (!jor.A0A) {
                                    if (z4) {
                                    }
                                }
                                jor.A0E = true;
                                if (z2) {
                                    jor.A04 = Math.max(jor.A04, 600000 + jA00);
                                    jor.A0A = false;
                                }
                                jkf = jor.A07;
                                if (jkf != null) {
                                    boolValueOf = Boolean.valueOf(z);
                                    if (!boolValueOf.equals(jor.A08)) {
                                        0sS.A0F("MsysFbBlockOutcome", "The server did not apply a Facebook block or unblock");
                                    }
                                    jor.A08 = boolValueOf;
                                    JpL.A00(jkf.A01.A00, z, jkf.A00.A07);
                                }
                                if (jor.A00 == 1) {
                                    j = jor.A04;
                                    if (jA00 >= j) {
                                        j2 = 1 + jA00;
                                        j3 = jor.A03;
                                        if (j2 <= j3) {
                                            jor.A03 = j;
                                            1G9.A07(new SU4(jor, k1f, (5Bx) null, Math.max(j - jA00, 0L), j6), 1Ef.A02(1EX.A00()));
                                        } else {
                                            jor.A03 = j;
                                            1G9.A07(new SU4(jor, k1f, (5Bx) null, Math.max(j - jA00, 0L), j6), 1Ef.A02(1EX.A00()));
                                        }
                                    }
                                } else {
                                    j = jor.A04;
                                    if (jA00 >= j) {
                                        j2 = 1 + jA00;
                                        j3 = jor.A03;
                                        if (j2 <= j3) {
                                            jor.A03 = j;
                                            1G9.A07(new SU4(jor, k1f, (5Bx) null, Math.max(j - jA00, 0L), j6), 1Ef.A02(1EX.A00()));
                                        } else {
                                            jor.A03 = j;
                                            1G9.A07(new SU4(jor, k1f, (5Bx) null, Math.max(j - jA00, 0L), j6), 1Ef.A02(1EX.A00()));
                                        }
                                    }
                                }
                                K1f.A01(k1f, j6);
                            } else {
                                j = jor.A02 + 5000;
                                if (jA00 < j || !jor.A09) {
                                    long j8 = jor.A04;
                                    if (jA00 >= j8) {
                                        iOrdinal = jem.ordinal();
                                        if (iOrdinal == 0) {
                                            z = true;
                                        } else if (iOrdinal == 1) {
                                            z = false;
                                        } else {
                                            K1f.A01(k1f, j6);
                                        }
                                        if (!jor.A0A) {
                                            z2 = z4 ? false : true;
                                        }
                                        jor.A0E = true;
                                        if (z2) {
                                            jor.A04 = Math.max(jor.A04, 600000 + jA00);
                                            jor.A0A = false;
                                        }
                                        jkf = jor.A07;
                                        if (jkf != null && (z2 || !Boolean.valueOf(z).equals(jor.A08))) {
                                            boolValueOf = Boolean.valueOf(z);
                                            if (!boolValueOf.equals(jor.A08)) {
                                                0sS.A0F("MsysFbBlockOutcome", "The server did not apply a Facebook block or unblock");
                                            }
                                            jor.A08 = boolValueOf;
                                            try {
                                                JpL.A00(jkf.A01.A00, z, jkf.A00.A07);
                                            } catch (RuntimeException e) {
                                                0sS.A0E("MsysFbBlockOutcome", 0SF.A0b("Reporting a block state failed: ", 001.A0d(e)));
                                            }
                                        }
                                        if (jor.A00 == 1 || !jor.A0C) {
                                            j = jor.A04;
                                            if (jA00 >= j) {
                                            }
                                        }
                                        K1f.A01(k1f, j6);
                                    } else if (jA00 >= j) {
                                        j = j8;
                                    }
                                    j2 = 1 + jA00;
                                    j3 = jor.A03;
                                    if (j2 <= j3 || j3 > j) {
                                        jor.A03 = j;
                                        1G9.A07(new SU4(jor, k1f, (5Bx) null, Math.max(j - jA00, 0L), j6), 1Ef.A02(1EX.A00()));
                                    }
                                } else {
                                    iOrdinal = jem.ordinal();
                                    if (iOrdinal == 0) {
                                        z = true;
                                    } else if (iOrdinal == 1) {
                                        z = false;
                                    } else {
                                        K1f.A01(k1f, j6);
                                    }
                                    if (!jor.A0A) {
                                        if (z4) {
                                        }
                                    }
                                    jor.A0E = true;
                                    if (z2) {
                                        jor.A04 = Math.max(jor.A04, 600000 + jA00);
                                        jor.A0A = false;
                                    }
                                    jkf = jor.A07;
                                    if (jkf != null) {
                                        boolValueOf = Boolean.valueOf(z);
                                        if (!boolValueOf.equals(jor.A08)) {
                                            0sS.A0F("MsysFbBlockOutcome", "The server did not apply a Facebook block or unblock");
                                        }
                                        jor.A08 = boolValueOf;
                                        JpL.A00(jkf.A01.A00, z, jkf.A00.A07);
                                    }
                                    if (jor.A00 == 1) {
                                        j = jor.A04;
                                        if (jA00 >= j) {
                                            j2 = 1 + jA00;
                                            j3 = jor.A03;
                                            if (j2 <= j3) {
                                                jor.A03 = j;
                                                1G9.A07(new SU4(jor, k1f, (5Bx) null, Math.max(j - jA00, 0L), j6), 1Ef.A02(1EX.A00()));
                                            } else {
                                                jor.A03 = j;
                                                1G9.A07(new SU4(jor, k1f, (5Bx) null, Math.max(j - jA00, 0L), j6), 1Ef.A02(1EX.A00()));
                                            }
                                        }
                                    } else {
                                        j = jor.A04;
                                        if (jA00 >= j) {
                                            j2 = 1 + jA00;
                                            j3 = jor.A03;
                                            if (j2 <= j3) {
                                                jor.A03 = j;
                                                1G9.A07(new SU4(jor, k1f, (5Bx) null, Math.max(j - jA00, 0L), j6), 1Ef.A02(1EX.A00()));
                                            } else {
                                                jor.A03 = j;
                                                1G9.A07(new SU4(jor, k1f, (5Bx) null, Math.max(j - jA00, 0L), j6), 1Ef.A02(1EX.A00()));
                                            }
                                        }
                                    }
                                    K1f.A01(k1f, j6);
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                e3h e3hVar = (e3h) obj;
                csz.A0n(e3hVar);
                e7V e7v = (e7V) this.A03;
                Q5k q5kA02 = ((ThreadPkToFbIdConverter) 18k.A0n(e7v.A02)).A02((ThreadKey) this.A02, e3hVar.A00, e3hVar.A01);
                if (!(q5kA02 instanceof 6HG)) {
                    ((fum) this.A01).invoke(q5kA02, (Object) null);
                } else {
                    String str = e3hVar.A02;
                    if (str != null) {
                        e7v.A04.put(Long.valueOf(this.A00), str);
                    }
                    ((fum) this.A01).invoke(q5kA02, str);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
