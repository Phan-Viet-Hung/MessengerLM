package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NCb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6352NCb implements Scg {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C6352NCb(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017e  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x010c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0145  */
    public Object collect(Sen sen, 5Bx r9) {
        C6437NGf c6437NGfA00;
        Object obj;
        1HI r3;
        int i;
        Scg scg;
        Object obj2;
        int i2;
        Object obj3;
        int i3;
        C6358NCh c6358NCh;
        switch (this.$t) {
            case 0:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 8) {
                        int i4 = c6437NGfA00.A00;
                        if ((i4 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i4 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 8);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 8);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 8);
                }
                obj = c6437NGfA00.A04;
                r3 = 1HI.A02;
                int i5 = c6437NGfA00.A00;
                i = 1;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                obj2 = this.A01;
                i2 = 12;
                c6358NCh = new C6358NCh(sen, obj2, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6358NCh, c6437NGfA00) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 14) {
                        int i6 = c6437NGfA00.A00;
                        if ((i6 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i6 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 14);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 14);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 14);
                }
                obj = c6437NGfA00.A04;
                r3 = 1HI.A02;
                int i7 = c6437NGfA00.A00;
                i = 1;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A01;
                obj3 = this.A00;
                i3 = 15;
                c6358NCh = new C6358NCh(obj3, sen, i3);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6358NCh, c6437NGfA00) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 15) {
                        int i8 = c6437NGfA00.A00;
                        if ((i8 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i8 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 15);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 15);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 15);
                }
                obj = c6437NGfA00.A04;
                r3 = 1HI.A02;
                int i9 = c6437NGfA00.A00;
                i = 1;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A01;
                obj3 = this.A00;
                i3 = 16;
                c6358NCh = new C6358NCh(obj3, sen, i3);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6358NCh, c6437NGfA00) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            case 3:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 19) {
                        int i10 = c6437NGfA00.A00;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i10 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 19);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 19);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 19);
                }
                obj = c6437NGfA00.A04;
                r3 = 1HI.A02;
                int i11 = c6437NGfA00.A00;
                i = 1;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                obj2 = this.A01;
                i2 = 21;
                c6358NCh = new C6358NCh(sen, obj2, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6358NCh, c6437NGfA00) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            case 4:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 27) {
                        int i12 = c6437NGfA00.A00;
                        if ((i12 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i12 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 27);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 27);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 27);
                }
                obj = c6437NGfA00.A04;
                r3 = 1HI.A02;
                int i13 = c6437NGfA00.A00;
                i = 1;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                obj2 = this.A01;
                i2 = 22;
                c6358NCh = new C6358NCh(sen, obj2, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6358NCh, c6437NGfA00) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            case 5:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 28) {
                        int i14 = c6437NGfA00.A00;
                        if ((i14 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i14 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 28);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 28);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 28);
                }
                obj = c6437NGfA00.A04;
                r3 = 1HI.A02;
                int i15 = c6437NGfA00.A00;
                i = 1;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                obj2 = this.A01;
                i2 = 23;
                c6358NCh = new C6358NCh(sen, obj2, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6358NCh, c6437NGfA00) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            default:
                if (r9 instanceof C6437NGf) {
                    c6437NGfA00 = (C6437NGf) r9;
                    if (c6437NGfA00.$t == 35) {
                        int i16 = c6437NGfA00.A00;
                        if ((i16 & Integer.MIN_VALUE) != 0) {
                            c6437NGfA00.A00 = i16 - Integer.MIN_VALUE;
                        } else {
                            c6437NGfA00 = C6437NGf.A00(this, r9, 35);
                        }
                    } else {
                        c6437NGfA00 = C6437NGf.A00(this, r9, 35);
                    }
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r9, 35);
                }
                obj = c6437NGfA00.A04;
                r3 = 1HI.A02;
                int i17 = c6437NGfA00.A00;
                i = 1;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                obj2 = this.A01;
                i2 = 24;
                c6358NCh = new C6358NCh(sen, obj2, i2);
                C6437NGf.A02(c6437NGfA00, i);
                if (scg.collect(c6358NCh, c6437NGfA00) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
        }
    }
}
