package X;

import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MiI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5177MiI {
    public NRR A00;
    public final InterfaceC6707NSb A01;
    public final MEmuDataRepository A02;
    public final C4801Mbs A03;
    public final ImagineMEmuParams A04;
    public final 0V3 A05;
    public final Fuk A06;
    public final Fuk A07;
    public final NRR A08;
    public final Yoq A09;
    public final Yoq A0A;

    public C5177MiI(InterfaceC6707NSb interfaceC6707NSb, MEmuDataRepository mEmuDataRepository, C4801Mbs c4801Mbs, ImagineMEmuParams imagineMEmuParams) {
        NRR c6143N3r;
        csz.A0q(interfaceC6707NSb, 1);
        csz.A0q(c4801Mbs, 3);
        this.A04 = imagineMEmuParams;
        this.A01 = interfaceC6707NSb;
        this.A02 = mEmuDataRepository;
        this.A03 = c4801Mbs;
        this.A05 = 0Uz.A00(0Rv.A0C, C6558NMg.A02(this, 88));
        C3916M4g c3916M4g = C3916M4g.A00;
        int iIntValue = this.A04.A05.intValue();
        if (iIntValue == 2) {
            c6143N3r = new C6143N3r(N3Z.A00, N45.A00, false, true);
        } else if (iIntValue == 3) {
            c6143N3r = C6144N3s.A00;
        } else if (iIntValue == 5) {
            c6143N3r = C6149N3x.A00;
        } else if (iIntValue == 4) {
            C6142N3q c6142N3q = new C6142N3q();
            c6142N3q.A00 = false;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6143N3r = c6142N3q;
        } else {
            C6141N3p c6141N3p = new C6141N3p();
            c6141N3p.A00 = false;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6143N3r = c6141N3p;
        }
        NRR nrr = c6143N3r;
        this.A08 = nrr;
        3Bf r0 = 3Bd.A00(nrr);
        this.A0A = r0;
        this.A07 = Dhg.A10((5Jf) null, r0);
        3Bf r1 = 3Bd.A00(nrr);
        this.A09 = r1;
        this.A06 = Dhg.A10((5Jf) null, r1);
        this.A00 = nrr;
    }

    private final boolean A00() {
        return this.A03.A04.getValue() == MB2.MODE_LIKENESS;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    public final void A01() {
        NRP nrp;
        Object c6150N3y;
        NRR nrr = this.A00;
        if (!(nrr instanceof C6143N3r)) {
            if (nrr instanceof C6144N3s) {
                if (!A00()) {
                    if (18m.A1a(this.A05)) {
                        c6150N3y = new C6150N3y(this.A02.A02);
                    } else {
                        nrp = N3W.A00;
                    }
                }
                c6150N3y = new C6143N3r(nrp, N45.A00, false, false);
            } else if (!(nrr instanceof C6148N3w)) {
                c6150N3y = C6146N3u.A00;
            }
            nrp = C6126N3a.A00;
            c6150N3y = new C6143N3r(nrp, N45.A00, false, false);
        } else if (((C6143N3r) nrr).A00 instanceof C6127N3b) {
            nrp = C6126N3a.A00;
            c6150N3y = new C6143N3r(nrp, N45.A00, false, false);
        } else if (A00()) {
            C6142N3q c6142N3q = new C6142N3q();
            c6142N3q.A00 = false;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6150N3y = c6142N3q;
        } else {
            c6150N3y = C6146N3u.A00;
        }
        A03((NRR) c6150N3y);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e7  */
    public final void A02(anl anlVar) {
        NRR c6151N3z;
        NRR c6150N3y;
        NRR c6150N3y2;
        NRP nrp;
        NRP nrp2;
        NRS nrs;
        NRP nrp3;
        Object c6151N3z2;
        Object obj;
        NRR nrr = this.A00;
        if (!(nrr instanceof C6146N3u)) {
            if (nrr instanceof C6141N3p) {
                if (!((C6141N3p) nrr).A00) {
                    nrp3 = N3Z.A00;
                } else if (A00()) {
                    nrp3 = C6126N3a.A00;
                } else {
                    nrp3 = N3W.A00;
                }
                c6151N3z2 = new C6143N3r(nrp3, N45.A00, false, false);
            } else if (nrr instanceof C6142N3q) {
                if (((C6142N3q) nrr).A00) {
                    nrp3 = C6126N3a.A00;
                } else {
                    nrp3 = N3Z.A00;
                }
                c6151N3z2 = new C6143N3r(nrp3, N45.A00, false, false);
            } else if (nrr instanceof C6143N3r) {
                C6143N3r c6143N3r = (C6143N3r) nrr;
                NRP nrp4 = c6143N3r.A00;
                if (nrp4.equals(N3Z.A00)) {
                    if (A00()) {
                        nrp = C6126N3a.A00;
                    } else {
                        nrp = N3W.A00;
                    }
                    nrp2 = nrp;
                    if (nrp4 instanceof N3X) {
                        nrs = N47.A00;
                    } else {
                        nrs = c6143N3r.A01;
                    }
                    c6150N3y2 = new C6143N3r(nrp2, nrs, c6143N3r.A02, c6143N3r.A03);
                } else {
                    if (nrp4.equals(N3X.A00)) {
                        nrp = N3W.A00;
                    } else if (nrp4.equals(N3W.A00)) {
                        nrp = C6126N3a.A00;
                    } else {
                        if (nrp4.equals(C6126N3a.A00)) {
                            if (A00()) {
                                nrp = C6127N3b.A00;
                            } else if (!18k.A1Y(AbstractC1600L6t.A0W(this.A01), 36318793213097922L)) {
                                N3V n3v = new N3V();
                                n3v.A00 = false;
                                n3v.A01 = false;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                nrp2 = n3v;
                            }
                            if (nrp4 instanceof N3X) {
                                nrs = N47.A00;
                            } else {
                                nrs = c6143N3r.A01;
                            }
                            c6150N3y2 = new C6143N3r(nrp2, nrs, c6143N3r.A02, c6143N3r.A03);
                        } else if (!nrp4.equals(C6127N3b.A00) && !(nrp4 instanceof N3V)) {
                            C3916M4g c3916M4g = C3916M4g.A00;
                            c6150N3y2 = 18m.A1a(this.A05) ? new C6150N3y(this.A02.A08()) : C6144N3s.A00;
                        }
                        nrp = N3Y.A00;
                    }
                    nrp2 = nrp;
                    if (nrp4 instanceof N3X) {
                        nrs = N47.A00;
                    } else {
                        nrs = c6143N3r.A01;
                    }
                    c6150N3y2 = new C6143N3r(nrp2, nrs, c6143N3r.A02, c6143N3r.A03);
                }
                c6151N3z = c6150N3y2;
            } else if (nrr instanceof C6144N3s) {
                C4801Mbs c4801Mbs = this.A03;
                boolean zA1a = 18m.A1a(c4801Mbs.A02);
                if (anlVar != null && anlVar.A05 && 18m.A1a(c4801Mbs.A03) && !this.A04.A0P) {
                    c6150N3y = C6149N3x.A00;
                } else if (!zA1a || this.A04.A0P) {
                    c6150N3y = 18m.A1a(this.A05) ? new C6150N3y(this.A02.A08()) : new C6151N3z(N4D.A00);
                } else {
                    c6150N3y = C6148N3w.A00;
                }
                c6151N3z = c6150N3y;
            } else if (nrr instanceof C6149N3x) {
                c6151N3z = (!18m.A1a(this.A03.A02) || this.A04.A0P) ? new C6151N3z(N4D.A00) : C6148N3w.A00;
            } else if ((nrr instanceof C6150N3y) || (nrr instanceof C6148N3w)) {
                c6151N3z2 = new C6151N3z(N4D.A00);
            } else {
                c6151N3z2 = nrr instanceof C6151N3z ? C6147N3v.A00 : C6145N3t.A00;
            }
            A03(c6151N3z);
        }
        if (this.A04.A05 == 0Rv.A0Y) {
            C6142N3q c6142N3q = new C6142N3q();
            c6142N3q.A00 = false;
            obj = c6142N3q;
        } else {
            C6141N3p c6141N3p = new C6141N3p();
            c6141N3p.A00 = false;
            obj = c6141N3p;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c6151N3z2 = obj;
        c6151N3z = (NRR) c6151N3z2;
        A03(c6151N3z);
    }

    public final void A03(NRR nrr) {
        if (this.A00.getClass() != nrr.getClass()) {
            while (!AbstractC1601L6u.A1b(nrr, this.A09)) {
            }
        }
        this.A00 = nrr;
        while (!AbstractC1601L6u.A1b(nrr, this.A0A)) {
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5177MiI) {
                C5177MiI c5177MiI = (C5177MiI) obj;
                if (!this.A04.equals(c5177MiI.A04) || !this.A01.equals(c5177MiI.A01) || !this.A02.equals(c5177MiI.A02) || !this.A03.equals(c5177MiI.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 002.A05(this.A02, 002.A05(this.A01, 18k.A07(this.A04))));
    }

    public String toString() {
        ImagineMEmuParams imagineMEmuParams = this.A04;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        MEmuDataRepository mEmuDataRepository = this.A02;
        C4801Mbs c4801Mbs = this.A03;
        StringBuilder sbA0t = 001.A0t(imagineMEmuParams, "MEmuNavigationManager(params=");
        sbA0t.append(", foaUserSession=");
        sbA0t.append(interfaceC6707NSb);
        sbA0t.append(", repository=");
        sbA0t.append(mEmuDataRepository);
        return 18n.A0U(c4801Mbs, ", featureLevelGating=", sbA0t);
    }
}
