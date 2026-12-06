package X;

import app.hushmessenger.extension.TonePalette;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KdS implements Scg {
    public final int $t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public KdS(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x010b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0145  */
    /* JADX WARN: Code duplicated, block: B:99:0x017f  */
    public Object collect(Sen sen, 5Bx r8) {
        KeK keK;
        Object obj;
        1HI r3;
        Scg scg;
        Object obj2;
        int i;
        KdV kdV;
        switch (this.$t) {
            case 0:
                if (r8 instanceof KeK) {
                    keK = (KeK) r8;
                    if (keK.$t == 3) {
                        int i2 = keK.A00;
                        if ((i2 & Integer.MIN_VALUE) != 0) {
                            keK.A00 = i2 - Integer.MIN_VALUE;
                        } else {
                            keK = new KeK(this, r8, 3);
                        }
                    } else {
                        keK = new KeK(this, r8, 3);
                    }
                } else {
                    keK = new KeK(this, r8, 3);
                }
                obj = keK.A04;
                r3 = 1HI.A02;
                int i3 = keK.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                kdV = new KdV(sen, this.A01, 1);
                KeK.A01(keK);
                if (scg.collect(kdV, keK) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (r8 instanceof KeK) {
                    keK = (KeK) r8;
                    if (keK.$t == 6) {
                        int i4 = keK.A00;
                        if ((i4 & Integer.MIN_VALUE) != 0) {
                            keK.A00 = i4 - Integer.MIN_VALUE;
                        } else {
                            keK = new KeK(this, r8, 6);
                        }
                    } else {
                        keK = new KeK(this, r8, 6);
                    }
                } else {
                    keK = new KeK(this, r8, 6);
                }
                obj = keK.A04;
                r3 = 1HI.A02;
                int i5 = keK.A00;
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
                i = 2;
                kdV = new KdV(sen, obj2, i);
                KeK.A01(keK);
                if (scg.collect(kdV, keK) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (r8 instanceof KeK) {
                    keK = (KeK) r8;
                    if (keK.$t == 8) {
                        int i6 = keK.A00;
                        if ((i6 & Integer.MIN_VALUE) != 0) {
                            keK.A00 = i6 - Integer.MIN_VALUE;
                        } else {
                            keK = new KeK(this, r8, 8);
                        }
                    } else {
                        keK = new KeK(this, r8, 8);
                    }
                } else {
                    keK = new KeK(this, r8, 8);
                }
                obj = keK.A04;
                r3 = 1HI.A02;
                int i7 = keK.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                obj2 = this.A01;
                i = 3;
                kdV = new KdV(sen, obj2, i);
                KeK.A01(keK);
                if (scg.collect(kdV, keK) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            case 3:
                if (r8 instanceof KeK) {
                    keK = (KeK) r8;
                    if (keK.$t == 11) {
                        int i8 = keK.A00;
                        if ((i8 & Integer.MIN_VALUE) != 0) {
                            keK.A00 = i8 - Integer.MIN_VALUE;
                        } else {
                            keK = new KeK(this, r8, 11);
                        }
                    } else {
                        keK = new KeK(this, r8, 11);
                    }
                } else {
                    keK = new KeK(this, r8, 11);
                }
                obj = keK.A04;
                r3 = 1HI.A02;
                int i9 = keK.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                04M.A01(obj);
                scg = (Scg) this.A00;
                obj2 = this.A01;
                i = 6;
                kdV = new KdV(sen, obj2, i);
                KeK.A01(keK);
                if (scg.collect(kdV, keK) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            case 4:
                if (r8 instanceof KeK) {
                    keK = (KeK) r8;
                    if (keK.$t == 12) {
                        int i10 = keK.A00;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            keK.A00 = i10 - Integer.MIN_VALUE;
                        } else {
                            keK = new KeK(this, r8, 12);
                        }
                    } else {
                        keK = new KeK(this, r8, 12);
                    }
                } else {
                    keK = new KeK(this, r8, 12);
                }
                obj = keK.A04;
                r3 = 1HI.A02;
                int i11 = keK.A00;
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
                i = 8;
                kdV = new KdV(sen, obj2, i);
                KeK.A01(keK);
                if (scg.collect(kdV, keK) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            case 5:
                if (r8 instanceof KeK) {
                    keK = (KeK) r8;
                    if (keK.$t == 16) {
                        int i12 = keK.A00;
                        if ((i12 & Integer.MIN_VALUE) != 0) {
                            keK.A00 = i12 - Integer.MIN_VALUE;
                        } else {
                            keK = new KeK(this, r8, 16);
                        }
                    } else {
                        keK = new KeK(this, r8, 16);
                    }
                } else {
                    keK = new KeK(this, r8, 16);
                }
                obj = keK.A04;
                r3 = 1HI.A02;
                int i13 = keK.A00;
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
                i = 14;
                kdV = new KdV(sen, obj2, i);
                KeK.A01(keK);
                if (scg.collect(kdV, keK) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
            default:
                if (r8 instanceof KeK) {
                    keK = (KeK) r8;
                    if (keK.$t == 17) {
                        int i14 = keK.A00;
                        if ((i14 & Integer.MIN_VALUE) != 0) {
                            keK.A00 = i14 - Integer.MIN_VALUE;
                        } else {
                            keK = new KeK(this, r8, 17);
                        }
                    } else {
                        keK = new KeK(this, r8, 17);
                    }
                } else {
                    keK = new KeK(this, r8, 17);
                }
                obj = keK.A04;
                r3 = 1HI.A02;
                int i15 = keK.A00;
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
                i = 15;
                kdV = new KdV(sen, obj2, i);
                KeK.A01(keK);
                if (scg.collect(kdV, keK) == r3) {
                    return r3;
                }
                return Unit.INSTANCE;
        }
    }
}
