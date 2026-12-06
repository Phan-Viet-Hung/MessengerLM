package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NCa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6351NCa implements Scg {
    public final int $t;
    public final Object A00;

    public C6351NCa(Scg scg, int i) {
        this.$t = i;
        this.A00 = scg;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    /* JADX WARN: Code duplicated, block: B:85:0x013c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0162 A[RETURN] */
    public Object collect(Sen sen, 5Bx r9) {
        C6437NGf c6437NGfA00;
        Object obj;
        1HI r6;
        int i;
        Scg scg;
        int i2;
        Sen senA00;
        switch (this.$t) {
            case 0:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 0) {
                        int i3 = c6437NGfA00.A00;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i3 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 0);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 0);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 0);
                }
                obj = c6437NGfA00.A04;
                r6 = 1HI.A02;
                int i4 = c6437NGfA00.A00;
                i = 1;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                senA00 = new c7z(sen, 0);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(senA00, c6437NGfA00) == r6) {
                    return r6;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 10) {
                        int i5 = c6437NGfA00.A00;
                        if ((i5 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i5 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 10);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 10);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 10);
                }
                obj = c6437NGfA00.A04;
                r6 = 1HI.A02;
                int i6 = c6437NGfA00.A00;
                i = 1;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                senA00 = C6367NCr.A00(sen, 62);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(senA00, c6437NGfA00) == r6) {
                    return r6;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 20) {
                        int i7 = c6437NGfA00.A00;
                        if ((i7 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i7 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 20);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 20);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 20);
                }
                obj = c6437NGfA00.A04;
                r6 = 1HI.A02;
                int i8 = c6437NGfA00.A00;
                i = 1;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                i2 = 2;
                senA00 = new C6357NCg(sen, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(senA00, c6437NGfA00) == r6) {
                    return r6;
                }
                return Unit.INSTANCE;
            case 3:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 21) {
                        int i9 = c6437NGfA00.A00;
                        if ((i9 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i9 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 21);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 21);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 21);
                }
                obj = c6437NGfA00.A04;
                r6 = 1HI.A02;
                int i10 = c6437NGfA00.A00;
                i = 1;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                i2 = 3;
                senA00 = new C6357NCg(sen, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(senA00, c6437NGfA00) == r6) {
                    return r6;
                }
                return Unit.INSTANCE;
            case 4:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 33) {
                        int i11 = c6437NGfA00.A00;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i11 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 33);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 33);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 33);
                }
                obj = c6437NGfA00.A04;
                r6 = 1HI.A02;
                int i12 = c6437NGfA00.A00;
                i = 1;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                i2 = 10;
                senA00 = new C6357NCg(sen, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(senA00, c6437NGfA00) == r6) {
                    return r6;
                }
                return Unit.INSTANCE;
            default:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 34) {
                        int i13 = c6437NGfA00.A00;
                        if ((i13 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i13 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 34);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 34);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 34);
                }
                obj = c6437NGfA00.A04;
                r6 = 1HI.A02;
                int i14 = c6437NGfA00.A00;
                i = 1;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                i2 = 16;
                senA00 = new C6357NCg(sen, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(senA00, c6437NGfA00) == r6) {
                    return r6;
                }
                return Unit.INSTANCE;
        }
    }
}
