package X;

import android.graphics.Bitmap;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.shared.quota.impl.BenefitQuotaGate;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NHt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6446NHt extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final int A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6446NHt(BenefitQuotaGate benefitQuotaGate, 5Bx r3, Function0 function0, Function1 function1, int i) {
        super(2, r3);
        this.$t = 4;
        this.A02 = benefitQuotaGate;
        this.A03 = i;
        this.A04 = function1;
        this.A01 = function0;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        C4331MLc c4331MLc;
        int i;
        Bitmap bitmap;
        int i2;
        C4828McK c4828McK;
        ImagineGenerationImageRepository imagineGenerationImageRepository;
        int i3;
        int i4;
        switch (this.$t) {
            case 0:
                c4828McK = (C4828McK) this.A04;
                imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A02;
                i3 = this.A03;
                i4 = 0;
                C6446NHt c6446NHt = new C6446NHt(imagineGenerationImageRepository, c4828McK, r11, i3, i4);
                c6446NHt.A01 = obj;
                return c6446NHt;
            case TonePalette.NEUTRAL /* 1 */:
                c4828McK = (C4828McK) this.A04;
                imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A02;
                i3 = this.A03;
                i4 = 1;
                C6446NHt c6446NHt2 = new C6446NHt(imagineGenerationImageRepository, c4828McK, r11, i3, i4);
                c6446NHt2.A01 = obj;
                return c6446NHt2;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                c4331MLc = (C4331MLc) this.A01;
                i = this.A03;
                bitmap = (Bitmap) this.A04;
                i2 = 2;
                C6446NHt c6446NHt3 = new C6446NHt(bitmap, c4331MLc, r11, i, i2);
                c6446NHt3.A02 = obj;
                return c6446NHt3;
            case 3:
                c4331MLc = (C4331MLc) this.A01;
                i = this.A03;
                bitmap = (Bitmap) this.A04;
                i2 = 3;
                C6446NHt c6446NHt4 = new C6446NHt(bitmap, c4331MLc, r11, i, i2);
                c6446NHt4.A02 = obj;
                return c6446NHt4;
            default:
                BenefitQuotaGate benefitQuotaGate = (BenefitQuotaGate) this.A02;
                int i5 = this.A03;
                return new C6446NHt(benefitQuotaGate, r11, (Function0) this.A01, (Function1) this.A04, i5);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:43:0x0114 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x0115  */
    /* JADX WARN: Code duplicated, block: B:55:0x0149  */
    public final Object invokeSuspend(Object obj) throws 0Up {
        5zU r1;
        fr0 fr0Var;
        1HI r0;
        Object objA00;
        BenefitQuotaGate benefitQuotaGate;
        int i;
        Function1 function1;
        Object obj2;
        switch (this.$t) {
            case 0:
                5Bi r5 = (5Bi) this.A01;
                r0 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    NHl nHl = new NHl((ImagineGenerationImageRepository) this.A02, (C4828McK) this.A04, (5Bx) null, r5, this.A03, 1);
                    this.A01 = null;
                    this.A00 = 1;
                    objA00 = 1F0.A00(this, nHl);
                    if (objA00 == r0) {
                        return r0;
                    }
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                5Bi r6 = (5Bi) this.A01;
                r0 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    NHl nHl2 = new NHl((ImagineGenerationImageRepository) this.A02, (C4828McK) this.A04, (5Bx) null, r6, this.A03, 2);
                    this.A01 = null;
                    this.A00 = 1;
                    objA00 = 1F0.A00(this, nHl2);
                    if (objA00 == r0) {
                        return r0;
                    }
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r1 = (5zU) this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                1F0.A06(r1);
                fr0Var = (fr0) QJb.A13(((C4331MLc) this.A01).A02, this.A03);
                if (fr0Var != null) {
                    fr0Var.FiV((Bitmap) this.A04);
                }
                return Unit.INSTANCE;
            case 3:
                r1 = (5zU) this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                1F0.A06(r1);
                fr0Var = (fr0) QJb.A13(((C4331MLc) this.A01).A02, this.A03);
                if (fr0Var != null) {
                    fr0Var.FiV((Bitmap) this.A04);
                }
                return Unit.INSTANCE;
            default:
                1HI r2 = 1HI.A02;
                try {
                    if (this.A00 != 0) {
                        04M.A01(obj);
                    } else {
                        04M.A01(obj);
                        BenefitQuotaGate benefitQuotaGate2 = (BenefitQuotaGate) this.A02;
                        long j = benefitQuotaGate2.A02.A01;
                        NIF nif = new NIF(benefitQuotaGate2, null, 63);
                        this.A00 = 1;
                        obj = 7Hy.A02(this, nif, j);
                        if (obj == r2) {
                            return r2;
                        }
                    }
                    InterfaceC6694NRo interfaceC6694NRo = (InterfaceC6694NRo) obj;
                    if (interfaceC6694NRo instanceof N72) {
                        C4401MOc c4401MOc = ((N72) interfaceC6694NRo).A00;
                        if (!c4401MOc.A00.A04) {
                            ((BenefitQuotaGate) this.A02).A04.set(false);
                            BenefitQuotaGate.A00(c4401MOc, (BenefitQuotaGate) this.A02, null);
                        } else {
                            BenefitQuotaGate benefitQuotaGate3 = (BenefitQuotaGate) this.A02;
                            int i2 = this.A03;
                            BenefitQuotaGate.A04(benefitQuotaGate3, (Function0) this.A01, (Function1) this.A04, i2, i2);
                        }
                    } else {
                        if (interfaceC6694NRo instanceof N70) {
                            benefitQuotaGate = (BenefitQuotaGate) this.A02;
                            i = this.A03;
                            function1 = (Function1) this.A04;
                            obj2 = this.A01;
                        } else if (interfaceC6694NRo instanceof N73) {
                            BenefitQuotaGate benefitQuotaGate4 = (BenefitQuotaGate) this.A02;
                            int i3 = this.A03;
                            BenefitQuotaGate.A04(benefitQuotaGate4, (Function0) this.A01, (Function1) this.A04, i3, i3);
                        } else {
                            if (!(interfaceC6694NRo instanceof N71) && interfaceC6694NRo != null) {
                                throw 18k.A1A();
                            }
                            benefitQuotaGate = (BenefitQuotaGate) this.A02;
                            i = this.A03;
                            function1 = (Function1) this.A04;
                            obj2 = this.A01;
                        }
                        BenefitQuotaGate.A03(benefitQuotaGate, (Function0) obj2, function1, i);
                    }
                } catch (CancellationException e) {
                    ((BenefitQuotaGate) this.A02).A04.set(false);
                    throw e;
                } catch (Exception e2) {
                    0sS.A0H("BenefitQuotaGate", "waitForQuotaWithCount: exception", e2);
                    BenefitQuotaGate benefitQuotaGate5 = (BenefitQuotaGate) this.A02;
                    int i4 = this.A03;
                    Function1 function2 = (Function1) this.A04;
                    Function0 function0 = (Function0) this.A01;
                    e2.getMessage();
                    BenefitQuotaGate.A03(benefitQuotaGate5, function0, function2, i4);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6446NHt(ImagineGenerationImageRepository imagineGenerationImageRepository, C4828McK c4828McK, 5Bx r4, int i, int i2) {
        super(2, r4);
        this.$t = i2;
        this.A04 = c4828McK;
        this.A02 = imagineGenerationImageRepository;
        this.A03 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6446NHt(Bitmap bitmap, C4331MLc c4331MLc, 5Bx r4, int i, int i2) {
        super(2, r4);
        this.$t = i2;
        this.A01 = c4331MLc;
        this.A03 = i;
        this.A04 = bitmap;
    }
}
