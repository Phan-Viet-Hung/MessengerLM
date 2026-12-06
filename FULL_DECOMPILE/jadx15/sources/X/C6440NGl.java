package X;

import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NGl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6440NGl extends Vuz implements fum {
    public final int $t;
    public int A00;
    public final Object A01;
    public final boolean A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6440NGl(Object obj, 5Bx r3, int i, boolean z, boolean z2) {
        super(2, r3);
        this.$t = i;
        this.A03 = z;
        this.A01 = obj;
        this.A02 = z2;
    }

    public final 5Bx create(Object obj, 5Bx r8) {
        boolean z;
        Object obj2;
        boolean z2;
        int i;
        switch (this.$t) {
            case 0:
                z = this.A03;
                z2 = this.A02;
                obj2 = this.A01;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                z = this.A03;
                obj2 = this.A01;
                z2 = this.A02;
                i = 1;
                break;
            default:
                obj2 = this.A01;
                z2 = this.A02;
                z = this.A03;
                i = 2;
                break;
        }
        return new C6440NGl(obj2, r8, i, z, z2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:38:0x008c A[RETURN] */
    public final Object invokeSuspend(Object obj) throws 0S4 {
        XeN xeN;
        Float f;
        Object objA01;
        switch (this.$t) {
            case 0:
                1HI r5 = 1HI.A02;
                int i = this.A00;
                if (i == 0) {
                    04M.A01(obj);
                    if (this.A03 && this.A02) {
                        this.A00 = 1;
                        if (1yl.A01(this, 3000L) == r5) {
                            return r5;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                }
                18l.A1V(false, (Function1) this.A01);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r6 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(obj);
                } else {
                    04M.A01(obj);
                    if (this.A03) {
                        boolean z = this.A02;
                        xeN = (XeN) this.A01;
                        if (z) {
                            Float f2 = new Float(1.0f);
                            Xoa xoa = new Xoa(EXC.A01, 3200, 0);
                            this.A00 = 2;
                            objA01 = XeN.A01(xeN, xoa, f2, XeN.A00(xeN), this);
                        } else {
                            f = new Float(1.0f);
                            this.A00 = 3;
                        }
                        if (objA01 == r6) {
                            return r6;
                        }
                    } else {
                        xeN = (XeN) this.A01;
                        f = new Float(0.0f);
                        this.A00 = 1;
                    }
                    objA01 = xeN.A04(f, this);
                    if (objA01 == r6) {
                        return r6;
                    }
                }
                break;
            default:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                M6T m6t = (M6T) this.A01;
                m6t.A02 = EnumC4235MHk.DISMISS_UPLOAD_SUCCESS;
                C6151N3z c6151N3z = new C6151N3z(this.A02 ? N4B.A00 : N4C.A00);
                C5177MiI c5177MiI = m6t.A09;
                if (c5177MiI == null) {
                    AbstractC1600L6t.A1F();
                    throw 0S4.createAndThrow();
                }
                c5177MiI.A03(c6151N3z);
                if (this.A03) {
                    m6t.A0E = NIE.A05(m6t, Fv6.A16(m6t.A0E), 1GE.A00, ViewModelKt.getViewModelScope(m6t), 84);
                }
                break;
                break;
        }
        return Unit.INSTANCE;
    }
}
