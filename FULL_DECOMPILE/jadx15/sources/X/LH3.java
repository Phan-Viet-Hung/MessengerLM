package X;

import com.facebook.common.callercontext.CallerContext;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class LH3 extends AbstractC5347Mmr implements InterfaceC6740NTi {
    public C5036Mfn A00;
    public 2Ib A01;
    public final 1PS A02;
    public final 1PW A03;

    public LH3(1PS r2) {
        this.A02 = r2;
        if (r2.A0B == null) {
            throw 001.A0Q("Android Context is required!");
        }
        this.A03 = r2.A0E;
    }

    public static final 2Ib A08(LH3 lh3) {
        2Ib r0 = lh3.A01;
        if (r0 != null) {
            return r0;
        }
        2Ib r1 = 2IW.A00(lh3.A02);
        lh3.A01 = r1;
        return r1;
    }

    public static void A09(CallerContext callerContext, LH3 lh3, AbstractCollection abstractCollection) {
        1Jx r0 = lh3.A0D(callerContext);
        if (r0 != null) {
            abstractCollection.add(r0);
        }
    }

    private String A0E() {
        if (this instanceof C1839LHr) {
            return "FDSPressedStateExperimental";
        }
        if (this instanceof C1821LGn) {
            return "FDSIndeterminateProgressRing";
        }
        if (this instanceof AbstractC1828LGu) {
            return "FDSIcon";
        }
        if (this instanceof C1826LGs) {
            return "FDSText";
        }
        if (this instanceof AbstractC1833LGz) {
            return "FDSButton";
        }
        if (this instanceof AbstractC1831LGx) {
            return ((AbstractC1831LGx) this) instanceof LI2 ? "FDSInstantFeedbackProfilePhotoAddOn" : "FDSProfilePhoto";
        }
        if (this instanceof C1829LGv) {
            return "FDSTextPairing";
        }
        if (this instanceof C1808LGa) {
            return "FDSTextPairingGlimmer";
        }
        if (this instanceof C1813LGf) {
            return "FDSTextInput";
        }
        if (this instanceof LGR) {
            return "FDSTable";
        }
        if (this instanceof C1809LGb) {
            return "FDSDeterminateProgressRing";
        }
        if (this instanceof LGZ) {
            return "FDSProfilePhoto";
        }
        if (this instanceof LH2) {
            return "FDSAppAttributionBadge";
        }
        if (this instanceof LGY) {
            return "FDSBaselineAlignedRow";
        }
        if (this instanceof AbstractC1819LGl) {
            return "FDSContainedIcon";
        }
        if (this instanceof C1818LGk) {
            return "FDSCardDecorator";
        }
        if (this instanceof C1811LGd) {
            return "JavaFDSNullState";
        }
        if (this instanceof C1822LGo) {
            return "FDSInstantFeedback";
        }
        if (this instanceof LGP) {
            return "FDSInstantFeedbackErrorAddOn";
        }
        if (this instanceof C1827LGt) {
            return "FDSFacepile";
        }
        if (this instanceof C1810LGc) {
            return "JavaFDSFailedLoadingState";
        }
        if (this instanceof LGX) {
            return "FDSInternalSwitch";
        }
        if (this instanceof LGW) {
            return "FDSInternalRadioButton";
        }
        if (this instanceof LGV) {
            return "FDSInternalCheckBox";
        }
        if (this instanceof C1812LGe) {
            return "FDSContextualMessage";
        }
        if (this instanceof C1814LGg) {
            return "FDSHeader";
        }
        if (this instanceof C1832LGy) {
            return "FDSToggleButton";
        }
        if (this instanceof AbstractC1830LGw) {
            return "FDSListCell";
        }
        if (this instanceof C1823LGp) {
            return "FDSContainedIconButton";
        }
        if (this instanceof C1815LGh) {
            return "FDSButtonGroup";
        }
        if (this instanceof LH0) {
            return "FDSToggleListCell";
        }
        if (this instanceof LGT) {
            return "FDSPersistentCTA";
        }
        if (this instanceof LGU) {
            return "FDSListCellGlimmer";
        }
        if (this instanceof AbstractC1824LGq) {
            return "FDSInternalIconButton";
        }
        if (this instanceof AbstractC1817LGj) {
            return "FDSInternalBottomSheetHeader";
        }
        if (this instanceof AbstractC1825LGr) {
            return "FDSInternalActionTextButton";
        }
        if (this instanceof AbstractC1816LGi) {
            return "FDSIconToggleButton";
        }
        if (this instanceof LGS) {
            return "FDSContextRow";
        }
        return this instanceof LH1 ? "FDSInternalActionCell" : "ColoredAddOnIcon";
    }

    public final C5077MgZ A0A(ady adyVar) {
        V68 v68 = (InterfaceC6752NTz) 19I.A0F(A0B().A02);
        if (v68 == null || adyVar == null) {
            return null;
        }
        return V68.A04(v68, adyVar) ? C5077MgZ.A02 : new C5077MgZ(adyVar);
    }

    public final C5036Mfn A0B() {
        C5036Mfn c5036Mfn = this.A00;
        if (c5036Mfn != null) {
            return c5036Mfn;
        }
        C5036Mfn c5036Mfn2 = new C5036Mfn(this.A02);
        this.A00 = c5036Mfn2;
        return c5036Mfn2;
    }

    public abstract 3DF A0C(C4439MPo c4439MPo);

    public final 1Jx A0D(CallerContext callerContext) {
        if (callerContext == null) {
            super.A00 = true;
        }
        if (callerContext == null) {
            return null;
        }
        1PS r2 = this.A02;
        C4697Ma5 c4697Ma5 = new C4697Ma5(4MF.A00(4sq.A01(r2)), r2);
        c4697Ma5.A03 = null;
        c4697Ma5.A00 = callerContext;
        c4697Ma5.A04 = A0E();
        3DF r0 = ASx(c4697Ma5.A00());
        if (r0 != null) {
            return r0.A22();
        }
        return null;
    }

    public void A0F() {
        A08(this).A0H();
    }

    public final void A0G(float f) {
        A08(this).A0z(this.A03.A03(f));
    }

    public final void A0H(float f) {
        A08(this).A18(this.A03.A03(f));
    }

    public void A0I(int i) {
        if (this instanceof C1823LGp) {
            C1823LGp c1823LGp = (C1823LGp) this;
            c1823LGp.A05 = AbstractC5347Mmr.A0M(c1823LGp, i);
        } else {
            if (!(this instanceof AbstractC1825LGr)) {
                A0P(this.A02.A0B.getResources().getString(2132023767));
                return;
            }
            AbstractC1825LGr abstractC1825LGr = (AbstractC1825LGr) this;
            String strA0M = AbstractC5347Mmr.A0M(abstractC1825LGr, i);
            if (strA0M == null) {
                ((AbstractC5347Mmr) abstractC1825LGr).A00 = true;
                strA0M = null;
            }
            abstractC1825LGr.A04 = strA0M;
        }
    }

    public final void A0J(1Rt r2) {
        if (r2 != null) {
            2Ib r0 = this.A01;
            if (r0 == null) {
                r0 = 2IW.A00(this.A02);
                this.A01 = r0;
            }
            2Ii.A00(r0, r2);
        }
    }

    @Override // X.InterfaceC6740NTi
    /* JADX INFO: renamed from: A0K, reason: merged with bridge method [inline-methods] */
    public void AAd(2JS r2) {
        csz.A0n(r2);
        A08(this).A1X(r2);
    }

    public void A0L(2J8 r2, float f) {
        if (this instanceof C1826LGs) {
            ((C1826LGs) this).A0X(r2, f);
        } else {
            csz.A0n(r2);
            A0M(r2, this.A03.A03(f));
        }
    }

    public void A0M(2J8 r2, int i) {
        csz.A0n(r2);
        A08(this).A1d(r2, i);
    }

    public void A0N(2J8 r2, int i) {
        A0M(r2, this.A03.A06(i));
    }

    public final void A0O(2ZX r2) {
        A08(this).A1k(r2);
    }

    public void A0P(CharSequence charSequence) {
        A08(this).A1m(charSequence);
    }

    public void A0Q(Object obj) {
        if (this instanceof C1813LGf) {
            ((C1813LGf) this).A07 = obj;
        } else {
            A08(this).A1n(obj);
        }
    }

    public void A0R(String str) {
        if (this instanceof AbstractC1820LGm) {
            ((AbstractC1820LGm) this).A0D = str;
        } else if (this instanceof AbstractC1830LGw) {
            ((AbstractC1830LGw) this).A0E = str;
        } else {
            A08(this).A1o(str);
        }
    }

    public final void A0S(String str) {
        A08(this).A1q(str);
    }

    public final void A0T(boolean z) {
        A08(this).A1t(z);
    }

    public final void A0U(boolean z) {
        A08(this).A1y(z);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0159 A[PHI: r4 r5
      0x0159: PHI (r4v2 ??) = (r4v1 ??), (r4v3 ??) binds: [B:105:0x0155, B:76:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x0159: PHI (r5v1 boolean) = (r5v0 boolean), (r5v2 boolean) binds: [B:105:0x0155, B:76:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[PHI: r4
      0x00a0: PHI (r4v9 ??) = (r4v6 ??), (r4v6 ??), (r4v10 ??) binds: [B:34:0x0098, B:36:0x009e, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.LGh, X.Mmr] */
    /* JADX WARN: Type inference failed for: r4v10, types: [X.LGz] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.Mmr] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.LGy, X.Mmr] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v9, types: [X.Mmr] */
    @Override // X.InterfaceC6740NTi
    public 3DF ASx(C4439MPo c4439MPo) {
        ?? r4;
        boolean z;
        NU0 nu0;
        NU0 nu1;
        MEC mecDAZ;
        NU0 nu2;
        MEC mecDAZ2;
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        ?? r5;
        CharSequence charSequence2;
        2Ib r2;
        csz.A0n(c4439MPo);
        1G5 r3 = 7Br.A1D();
        r3.element = c4439MPo;
        if (this instanceof AbstractC1833LGz) {
            r5 = (AbstractC1833LGz) this;
            if (r5.A09 == null && r5.A08 == null) {
                r5.A00 = true;
            }
        } else if (this instanceof C1829LGv) {
            C1829LGv c1829LGv = (C1829LGv) this;
            CharSequence charSequence3 = c1829LGv.A07;
            if ((charSequence3 == null || charSequence3.length() == 0) && ((charSequence2 = c1829LGv.A06) == null || charSequence2.length() == 0)) {
                charSequence = c1829LGv.A08;
                r5 = c1829LGv;
                if (charSequence != null || charSequence.length() == 0) {
                    r5.A00 = true;
                }
            }
        } else if (this instanceof C1827LGt) {
            C1827LGt c1827LGt = (C1827LGt) this;
            ImmutableList immutableList = c1827LGt.A08;
            if (immutableList != null) {
                DPY dpyA0V = 18l.A0V(immutableList);
                while (dpyA0V.hasNext()) {
                    C4278MJb c4278MJb = (C4278MJb) dpyA0V.next();
                    if (c1827LGt.A0B) {
                        LI0 li0 = c4278MJb.A00;
                        if (li0.A0D != null) {
                            ((AbstractC5347Mmr) c1827LGt).A00 = true;
                        }
                        if (li0.A0A != null) {
                            ((AbstractC5347Mmr) c1827LGt).A00 = true;
                        }
                    }
                }
            }
        } else if (this instanceof C1812LGe) {
            C1812LGe c1812LGe = (C1812LGe) this;
            CharSequence charSequence4 = c1812LGe.A05.A02;
            if (charSequence4 == null || charSequence4.length() == 0) {
                charSequence = c1812LGe.A04.A02;
                r5 = c1812LGe;
                if (charSequence != null) {
                    r5.A00 = true;
                } else {
                    r5.A00 = true;
                }
            }
        } else if (this instanceof C1832LGy) {
            r4 = (C1832LGy) this;
            z = true;
            if (r4.A09 != null) {
                z2 = r4.A0A != null;
            }
            if (r4.A07 != null) {
                z3 = r4.A08 != null;
            }
            if (r4.A00 == null) {
                if (!z2) {
                    r4.A00 = true;
                    if (!z3) {
                        r4.A00 = z;
                    }
                }
            } else if (!z2) {
                if (!z3) {
                    r4.A00 = z;
                }
            }
        } else if (this instanceof C1815LGh) {
            r4 = (C1815LGh) this;
            z = true;
            if (!18m.A1V((Object) null, true) && (nu1 = r4.A05) != null && (mecDAZ = nu1.DAZ()) != null && mecDAZ.isPrimary && (nu2 = r4.A06) != null && (mecDAZ2 = nu2.DAZ()) != null && mecDAZ2.isPrimary) {
                r4.A00 = true;
            }
            NU0 nu3 = r4.A05;
            EnumC4139MDi enumC4139MDiDYn = nu3 != null ? nu3.DYn() : null;
            EnumC4139MDi enumC4139MDi = EnumC4139MDi.A02;
            if (enumC4139MDiDYn == enumC4139MDi && (nu0 = r4.A06) != null && nu0.DYn() == enumC4139MDi) {
                r4.A00 = z;
            }
        }
        if (!super.A00) {
            1PS r6 = this.A02;
            1kA r7 = 1kA.A00();
            NTL ntl = r7.A00;
            2Ib r1 = (3DF) (ntl.E2A() ? A0C(((C4439MPo) r3.element).A02().A00()) : ntl.G0H(A0E(), L89.A00(r3, r7, this, 5)));
            String strA0E = A0E();
            csz.A0n(r6);
            csz.A0f(strA0E);
            if (r1 != null) {
                if (1K3.A00) {
                    r2 = 2IW.A00(r6);
                    1Jx r0 = r1.A22();
                    csz.A0a(r0);
                    C2664Lga c2664Lga = new C2664Lga();
                    c2664Lga.A00 = r0;
                    c2664Lga.A01 = strA0E;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r2.A24(c2664Lga);
                } else {
                    r2 = r1;
                }
                2Ib r8 = this.A01;
                if (r8 == null) {
                    return r2;
                }
                r8.A24(r2.A22());
                return r8;
            }
        }
        return null;
    }

    @Override // X.InterfaceC6740NTi
    public /* bridge */ /* synthetic */ void Aqo(float f) {
        A08(this).A0R(f);
    }

    @Override // X.InterfaceC6740NTi
    public int B81(C4439MPo c4439MPo) {
        EnumC4090MBk enumC4090MBk;
        if (this instanceof C1829LGv) {
            C1829LGv c1829LGv = (C1829LGv) this;
            csz.A0n(c4439MPo);
            EnumC4090MBk enumC4090MBk2 = c1829LGv.A00;
            if (enumC4090MBk2 == null) {
                throw new UnsupportedOperationException("hierarchyLevel not set");
            }
            1PS r4 = ((LH3) c1829LGv).A02;
            4MF r3 = c4439MPo.A04;
            int iA00 = MR0.A00(r3, AbstractC5179MiO.A02(enumC4090MBk2, c1829LGv.A0A), r4);
            return c1829LGv.A04 == EnumC4059MAe.TOP ? iA00 + MR0.A00(r3, C1829LGv.A02(enumC4090MBk2), r4) + ((LH3) c1829LGv).A03.A03(C1829LGv.A00(enumC4090MBk2, r4)) : iA00;
        }
        if (this instanceof C1826LGs) {
            C1826LGs c1826LGs = (C1826LGs) this;
            csz.A0n(c4439MPo);
            1PS r2 = ((LH3) c1826LGs).A02;
            4MF r1 = c4439MPo.A04;
            MEL mel = c1826LGs.A03;
            if (mel != null) {
                return MR0.A00(r1, mel, r2);
            }
            throw 001.A0P();
        }
        if (!(this instanceof AbstractC1824LGq)) {
            if (!(this instanceof AbstractC1825LGr)) {
                return 0;
            }
            AbstractC1825LGr abstractC1825LGr = (AbstractC1825LGr) this;
            csz.A0n(c4439MPo);
            1PS r5 = ((LH3) abstractC1825LGr).A02;
            4MF r6 = c4439MPo.A04;
            MCZ mcz = abstractC1825LGr.A00;
            if ((mcz == null || (enumC4090MBk = mcz.hierarchyLevel) == null) && (enumC4090MBk = c4439MPo.A02) == null) {
                enumC4090MBk = EnumC4090MBk.LEVEL_3;
            }
            return MR0.A00(r6, AbstractC1825LGr.A00(enumC4090MBk), r5);
        }
        AbstractC1824LGq abstractC1824LGq = (AbstractC1824LGq) this;
        csz.A0n(c4439MPo);
        1PS r7 = ((LH3) abstractC1824LGq).A02;
        4MF r8 = c4439MPo.A04;
        EnumC4090MBk enumC4090MBk3 = c4439MPo.A02;
        if (enumC4090MBk3 == null) {
            enumC4090MBk3 = EnumC4090MBk.LEVEL_3;
        }
        int iA01 = MR0.A00(r8, AbstractC5179MiO.A02(enumC4090MBk3, 0Rv.A00), r7);
        1PW r9 = ((LH3) abstractC1824LGq).A03;
        EnumC4149MDs enumC4149MDs = abstractC1824LGq.A02;
        if (enumC4149MDs == null) {
            throw 001.A0P();
        }
        EnumC4248MHx enumC4248MHx = enumC4149MDs.iconSize;
        csz.A0n(enumC4248MHx);
        return r9.A03(enumC4248MHx.mSizeDp / 2.0f) + Math.round(iA01 / 2.0f);
    }

    @Override // X.InterfaceC6740NTi
    public /* bridge */ /* synthetic */ void EFa(2J8 r2, float f) {
        if (this instanceof C1826LGs) {
            ((C1826LGs) this).A0X(r2, f);
        } else {
            A0L(r2, f);
        }
    }

    @Override // X.InterfaceC6740NTi
    public /* bridge */ /* synthetic */ void EFd(2J8 r2, int i) {
        if (this instanceof C1826LGs) {
            ((C1826LGs) this).A0M(r2, i);
        } else {
            A0M(r2, i);
        }
    }

    @Override // X.InterfaceC6740NTi
    public /* bridge */ /* synthetic */ void EH4(float f) {
        A08(this).A0X(f);
    }

    @Override // X.InterfaceC6740NTi
    public /* bridge */ /* synthetic */ void EIr(float f) {
        A08(this).A0a(f);
    }

    @Override // X.InterfaceC6740NTi
    public /* bridge */ /* synthetic */ void G6J(Object obj) {
        if (this instanceof C1813LGf) {
            ((C1813LGf) this).A07 = obj;
        } else {
            A0Q(obj);
        }
    }
}
