package com.meta.metaai.shared.quota.impl;

import X.0Up;
import X.18k;
import X.1G9;
import X.1GE;
import X.1vc;
import X.3CK;
import X.5Bx;
import X.5Jf;
import X.5zU;
import X.AbstractC4297MJu;
import X.C4401MOc;
import X.C4764MbH;
import X.C5282Ml9;
import X.C6446NHt;
import X.Dhh;
import X.Hg7;
import X.InterfaceC6694NRo;
import X.InterfaceC6751NTv;
import X.N70;
import X.N71;
import X.N72;
import X.N73;
import X.N76;
import X.NHo;
import X.NHq;
import X.NHr;
import X.NI7;
import X.csz;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class BenefitQuotaGate implements InterfaceC6751NTv {
    public static final N76 Companion = new N76();
    public AbstractC4297MJu A00;
    public BenefitQuotaFetcher A01;
    public C4764MbH A02;
    public C5282Ml9 A03;
    public AtomicBoolean A04;
    public AtomicBoolean A05;
    public AtomicBoolean A06;
    public AtomicBoolean A07;
    public AtomicBoolean A08;
    public AtomicBoolean A09;
    public AtomicBoolean A0A;
    public AtomicInteger A0B;
    public 5zU A0C;
    public volatile 5Jf A0D;

    public static final void A00(C4401MOc c4401MOc, BenefitQuotaGate benefitQuotaGate, Function0 function0) {
        if (Dhh.A1Z(benefitQuotaGate.A08)) {
            5zU r1 = benefitQuotaGate.A0C;
            3CK r0 = 1GE.A00;
            1G9.A06(1vc.A00, new NHr(function0, benefitQuotaGate, c4401MOc, null, 6), r1);
        } else if (function0 != null) {
            benefitQuotaGate.A04.set(false);
        }
    }

    public static final void A01(BenefitQuotaGate benefitQuotaGate, Function0 function0) {
        5zU r4 = benefitQuotaGate.A0C;
        3CK r0 = 1GE.A00;
        1G9.A06(1vc.A00, new NHo(function0, benefitQuotaGate, null, 24), r4);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:18:? A[RETURN, SYNTHETIC] */
    public static final void A02(BenefitQuotaGate benefitQuotaGate, Function0 function0) {
        C4401MOc c4401MOc;
        InterfaceC6694NRo interfaceC6694NRo = (InterfaceC6694NRo) benefitQuotaGate.A01.A07.getValue();
        if (!(interfaceC6694NRo instanceof N71)) {
            if (interfaceC6694NRo instanceof N72) {
                c4401MOc = ((N72) interfaceC6694NRo).A00;
            }
            if (function0 != null) {
                A01(benefitQuotaGate, function0);
            }
        }
        c4401MOc = ((N71) interfaceC6694NRo).A00;
        if (c4401MOc != null && (!c4401MOc.A00.A04)) {
            if (function0 != null) {
                benefitQuotaGate.A04.set(false);
            }
            A00(c4401MOc, benefitQuotaGate, function0);
            return;
        }
        if (function0 != null) {
            A01(benefitQuotaGate, function0);
        }
    }

    public static final void A03(BenefitQuotaGate benefitQuotaGate, Function0 function0, Function1 function1, int i) {
        C4401MOc c4401MOc;
        InterfaceC6694NRo interfaceC6694NRo = (InterfaceC6694NRo) benefitQuotaGate.A01.A07.getValue();
        if (!(interfaceC6694NRo instanceof N71)) {
            if (interfaceC6694NRo instanceof N72) {
                c4401MOc = ((N72) interfaceC6694NRo).A00;
            }
            A04(benefitQuotaGate, function0, function1, i, i);
        }
        c4401MOc = ((N71) interfaceC6694NRo).A00;
        if (c4401MOc != null && (!c4401MOc.A00.A04)) {
            benefitQuotaGate.A04.set(false);
            A00(c4401MOc, benefitQuotaGate, null);
            return;
        }
        A04(benefitQuotaGate, function0, function1, i, i);
    }

    public static final void A04(BenefitQuotaGate benefitQuotaGate, Function0 function0, Function1 function1, int i, int i2) {
        5zU r1 = benefitQuotaGate.A0C;
        3CK r0 = 1GE.A00;
        1G9.A06(1vc.A00, new Hg7(benefitQuotaGate, (5Bx) null, function0, function1, i, i2), r1);
    }

    public final void A05(Context context, boolean z) {
        csz.A0q(context, 0);
        if (this.A0A.get()) {
            return;
        }
        if (!this.A06.compareAndSet(false, true)) {
            if (z) {
                this.A07.set(true);
                return;
            }
            return;
        }
        this.A07.set(false);
        BenefitQuotaFetcher benefitQuotaFetcher = this.A01;
        if (benefitQuotaFetcher == null) {
            benefitQuotaFetcher = null;
        }
        int i = z ? 3 : 1;
        5zU r1 = this.A0C;
        3CK r0 = 1GE.A00;
        1G9.A06(1vc.A00, new NI7(context, benefitQuotaFetcher, this, null, i), r1);
    }

    @Override // X.InterfaceC6751NTv
    public void Arz(Function0 function0) {
        this.A01.A02();
        if (this.A04.compareAndSet(false, true)) {
            this.A0B.set(0);
            Dhh.A1Q(this.A0D);
            5zU r1 = this.A0C;
            3CK r0 = 1GE.A00;
            this.A0D = 1G9.A04(1vc.A00, new NHq(function0, this, null, 7, true), r1);
        }
    }

    @Override // X.InterfaceC6751NTv
    public void As0(Function0 function0, Function1 function1, int i) {
        if (this.A04.compareAndSet(false, true)) {
            this.A0B.set(0);
            Dhh.A1Q(this.A0D);
            this.A01.A02();
            5zU r1 = this.A0C;
            3CK r0 = 1GE.A00;
            this.A0D = 1G9.A04(1vc.A00, new C6446NHt(this, (5Bx) null, function0, function1, i), r1);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6751NTv
    public boolean Dxz() throws 0Up {
        C4401MOc c4401MOc;
        InterfaceC6694NRo interfaceC6694NRo = (InterfaceC6694NRo) this.A01.A07.getValue();
        if (interfaceC6694NRo instanceof N72) {
            c4401MOc = ((N72) interfaceC6694NRo).A00;
        } else {
            if (!(interfaceC6694NRo instanceof N71)) {
                if ((interfaceC6694NRo instanceof N70) || (interfaceC6694NRo instanceof N73)) {
                    return false;
                }
                throw 18k.A1A();
            }
            c4401MOc = ((N71) interfaceC6694NRo).A00;
            if (c4401MOc == null) {
                return false;
            }
        }
        return !c4401MOc.A00.A04;
    }

    @Override // X.InterfaceC6751NTv
    public void ELv() {
        this.A01.A02();
    }

    @Override // X.InterfaceC6751NTv
    public void Ez1() {
        BenefitQuotaFetcher benefitQuotaFetcher = this.A01;
        if (benefitQuotaFetcher == null) {
            benefitQuotaFetcher = null;
        }
        5zU r3 = this.A0C;
        3CK r0 = 1GE.A00;
        1G9.A06(1vc.A00, new NHo(benefitQuotaFetcher, this, null, 25), r3);
    }

    @Override // X.InterfaceC6751NTv
    public void FRg() {
        this.A01.A02();
    }
}
