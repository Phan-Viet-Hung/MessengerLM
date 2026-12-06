package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LzA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3813LzA extends 3DI {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A02;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A03;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A04;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A05;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A06;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2Bn A07;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public P7n A08;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C1638L8f A09;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MigColorScheme A0A;

    @Comparable(type = 5)
    @Prop(resType = iHq.A09)
    public ImmutableList A0B;

    public C3813LzA() {
        super("MontageGridLayout");
        this.A00 = -1;
    }

    public 2CY A0H(2Ae r7) {
        C3778Lyb c3778Lyb = (C3778Lyb) ((3DI) this).A03;
        ImmutableList immutableList = this.A0B;
        int i = this.A00;
        boolean z = c3778Lyb.A00;
        csz.A0n(r7);
        if (z && i != -1) {
            int i2 = i + 1;
            int i3 = (int) ((Fv5.A0A(r7).densityDpi / 160.0f) * 100.0f);
            3DI r0 = r7.A0V();
            2BG r1 = r7.A02;
            if (r0 != null && r1 != null) {
                r1.A0T(r0.A06, i2, i3);
            }
        }
        2CY r4 = new 2CY();
        2kk r3 = new 2kk();
        r3.A05 = immutableList;
        r3.A01 = 61V.A08(r7, C3813LzA.class, "MontageGridLayout");
        r3.A00 = 61V.A09(r7, C3813LzA.class, "MontageGridLayout");
        r3.A02 = 61V.A0A(r7, C3813LzA.class, "MontageGridLayout");
        r4.A00.add(r3);
        return r4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0059  */
    public Object A0I(5nA r22, Object obj) {
        1Jx r1;
        boolean zEquals;
        int i = r22.A01;
        if (i != 239257522) {
            if (i == 851046848) {
                4Zn r2 = (4Zn) obj;
                Object obj2 = r2.A01;
                Object obj3 = r2.A00;
                csz.A0o(obj2);
                csz.A0f(obj3);
                zEquals = obj2.equals(obj3);
            } else {
                if (i != 947264300) {
                    return null;
                }
                2l1 r3 = (2l1) obj;
                C3813LzA c3813LzA = r22.A00.A01;
                Nmk nmk = (Nmk) r3.A01;
                Nmk nmk2 = (Nmk) r3.A00;
                FbUserSession fbUserSession = c3813LzA.A06;
                csz.A0o(fbUserSession);
                csz.A0q(nmk, 2);
                csz.A0q(nmk2, 3);
                1DJ.A06(fbUserSession, 147605);
                MC1 mc1 = nmk.A01;
                int iOrdinal = mc1.ordinal();
                if (iOrdinal == 2 || iOrdinal == 3) {
                    MC1 mc2 = nmk2.A01;
                    if (mc2 == MC1.READ_MONTAGE || mc2 == MC1.UNREAD_MONTAGE) {
                        MontageBucketPreview montageBucketPreview = nmk.A02;
                        if (montageBucketPreview == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        MontageBucketPreview montageBucketPreview2 = nmk2.A02;
                        if (montageBucketPreview2 == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        if (montageBucketPreview.A05.equals(montageBucketPreview2.A05) && montageBucketPreview.A02 == montageBucketPreview2.A02 && nmk.A06 == nmk2.A06) {
                            zEquals = true;
                        }
                    }
                    zEquals = false;
                } else if (mc1 == nmk2.A01) {
                    zEquals = true;
                } else {
                    zEquals = false;
                }
            }
            return Boolean.valueOf(zEquals);
        }
        1K1 r0 = r22.A00;
        C3813LzA c3813LzA2 = r0.A01;
        1PS r14 = r0.A00;
        Nmk nmk3 = (Nmk) ((2lE) obj).A01;
        C3813LzA c3813LzA3 = c3813LzA2;
        C1638L8f c1638L8f = c3813LzA3.A09;
        2Bn r4 = c3813LzA3.A07;
        MigColorScheme migColorScheme = c3813LzA3.A0A;
        int i2 = c3813LzA3.A05;
        int i3 = c3813LzA3.A03;
        int i4 = c3813LzA3.A04;
        int i5 = c3813LzA3.A01;
        int i6 = c3813LzA3.A02;
        FbUserSession fbUserSession2 = c3813LzA3.A06;
        csz.A0q(r14, 0);
        7Bs.A17(1, c1638L8f, r4, migColorScheme);
        csz.A0m(fbUserSession2);
        csz.A0d(nmk3);
        19H.A02(131390);
        MC1 mc3 = nmk3.A01;
        boolean zA1Y = 18k.A1Y(1B2.A06(), 72342406204238713L);
        NTN ntn = c1638L8f.A00;
        double d = i2;
        double d2 = i3;
        if (ntn == null) {
            throw 001.A0Q("No Listener provided for Montage: ");
        }
        int iOrdinal2 = mc3.ordinal();
        if (iOrdinal2 == 1) {
            C3722Lxh c3722Lxh = new C3722Lxh();
            C2594LfR c2594LfR = new C2594LfR(c3722Lxh, r14, 0);
            7et r5 = C2594LfR.A02(c2594LfR, c3722Lxh, r14);
            r5.A04(0AL.A00(r14.A0B, 500.0f));
            c2594LfR.A00.A01 = r5.A00();
            c2594LfR.A0M();
            C2922Lkk c2922Lkk = new C2922Lkk();
            c2922Lkk.A03 = (int) d;
            c2922Lkk.A01 = (int) d2;
            c2922Lkk.A02 = i4;
            c2922Lkk.A00 = i6;
            c2922Lkk.A04 = migColorScheme;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2594LfR.A00.A00 = c2922Lkk.makeShallowCopy();
            c2594LfR.A0B();
            r1 = c2594LfR.A00;
        } else if (iOrdinal2 == 0) {
            Lf2 lf2A04 = C3766LyP.A04(r14);
            C3766LyP c3766LyP = lf2A04.A01;
            c3766LyP.A04 = fbUserSession2;
            BitSet bitSet = lf2A04.A02;
            bitSet.set(0);
            c3766LyP.A05 = nmk3;
            bitSet.set(3);
            c3766LyP.A06 = ntn;
            c3766LyP.A07 = migColorScheme;
            bitSet.set(2);
            c3766LyP.A01 = d;
            bitSet.set(6);
            c3766LyP.A00 = d2;
            bitSet.set(4);
            c3766LyP.A03 = i4;
            bitSet.set(5);
            c3766LyP.A02 = i5;
            bitSet.set(1);
            3DF.A05(bitSet, lf2A04.A03, 7);
            lf2A04.A0B();
            r1 = lf2A04.A01;
        } else {
            if (iOrdinal2 != 4 && iOrdinal2 != 2 && iOrdinal2 != 3) {
                throw 18n.A0O(nmk3, "Unknown item type for model: ");
            }
            L8P l8p = new L8P(r14, new L8O());
            r1 = l8p.A01;
            r1.A06 = nmk3;
            BitSet bitSet2 = l8p.A02;
            bitSet2.set(4);
            r1.A07 = ntn;
            r1.A05 = r4;
            l8p.A1s(0SF.A0V("page", 0));
            l8p.A1W(2mH.A02);
            r1.A08 = migColorScheme;
            bitSet2.set(3);
            r1.A01 = d;
            bitSet2.set(7);
            r1.A00 = d2;
            bitSet2.set(5);
            r1.A03 = i4;
            bitSet2.set(6);
            r1.A02 = i5;
            bitSet2.set(2);
            r1.A04 = fbUserSession2;
            bitSet2.set(0);
            r1.A09 = 001.A12();
            bitSet2.set(1);
            r1.A0A = zA1Y;
            ANS.A1C(l8p, bitSet2, l8p.A03, 8);
        }
        csz.A0a(r1);
        2kr r6 = new 2kr();
        r6.A00(1);
        r6.A00 = r1;
        return new 2ks(r6);
    }

    public void A0M(2vS r2, 2vS r3) {
        ((C3778Lyb) r3).A00 = ((C3778Lyb) r2).A00;
    }

    public void A0P(2Cg r8, 2Ae r9, int i, int i2, int i3, long j, boolean z, boolean z2) {
        int i4;
        FbUserSession fbUserSession = this.A06;
        csz.A0o(fbUserSession);
        8SI r6 = (8SI) 1DJ.A06(fbUserSession, 147910);
        8SK r4 = (8SK) 1DJ.A06(fbUserSession, 147909);
        if (8SI.A00(r6).isMarkerOn(5505216)) {
            8SI.A00(r6).markerPoint(5505216, "tray_items_rendered");
            AtomicBoolean atomicBoolean = r6.A00;
            if (atomicBoolean.get()) {
                8SI.A00(r6).markerEnd(5505216, (short) 2);
                atomicBoolean.set(false);
            }
        }
        synchronized (r4) {
            if (8SK.A01(r4).isMarkerOn(5510782)) {
                8SK.A01(r4).markerPoint(5510782, "tray_items_rendered");
                A0U a0u = r4.A06;
                if (a0u == null || a0u.A01().size() <= 0) {
                    A0U a0u2 = r4.A06;
                    if (a0u2 != null) {
                        synchronized (a0u2) {
                            i4 = a0u2.A01;
                        }
                    } else {
                        i4 = 0;
                    }
                    8SK.A01(r4).markerAnnotate(5510782, 7Bq.A00(1708), i4);
                    8SK.A01(r4).markerAnnotate(5510782, "end_reason", "non_empty_with_tiles");
                    8SK.A01(r4).markerEnd(5510782, (short) 2);
                    8SK.A02(r4);
                    r4.A02.set(false);
                } else {
                    a0u.A02();
                }
            } else {
                0sS.A0E("PeopleMontageTrayRenderTTILogger", "markMontageTilesRendered called before starting marker");
            }
        }
        Pj9 pj9 = (Pj9) 1DJ.A06(fbUserSession, 149364);
        synchronized (pj9) {
            A0U a0u3 = pj9.A02;
            if (a0u3 != null) {
                a0u3.A02();
            }
        }
    }

    public void A0S(2Ae r3) {
        ((C3778Lyb) ((3DI) this).A03).A00 = false;
    }

    public void A0U(2Ae r4) {
        csz.A0q(r4, 0);
        if (r4.A0V() != null) {
            r4.A0T(new 2of(new Object[0], 0), "updateState:MontageGridLayout.setIsDataBound");
        }
    }

    public void A0V(2Ae r2) {
        P7n p7n = this.A08;
        if (p7n != null) {
            p7n.A00();
        }
    }

    public /* bridge */ /* synthetic */ 2vS A0b() {
        return new C3778Lyb();
    }

    public /* bridge */ /* synthetic */ 3DI A0d(boolean z) {
        3DI r1 = super.A0d(z);
        if (!z) {
            r1.A03 = new C3778Lyb();
        }
        return r1;
    }

    public boolean A0f(3DI r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C3813LzA c3813LzA = (C3813LzA) r5;
                FbUserSession fbUserSession = this.A06;
                FbUserSession fbUserSession2 = c3813LzA.A06;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A00 == c3813LzA.A00) {
                    2Bn r1 = this.A07;
                    2Bn r0 = c3813LzA.A07;
                    if (r1 != null) {
                        if (!r1.equals(r0)) {
                            return false;
                        }
                    } else if (r0 != null) {
                        return false;
                    }
                    if (this.A01 == c3813LzA.A01) {
                        C1638L8f c1638L8f = this.A09;
                        C1638L8f c1638L8f2 = c3813LzA.A09;
                        if (c1638L8f != null) {
                            if (!c1638L8f.equals(c1638L8f2)) {
                                return false;
                            }
                        } else if (c1638L8f2 != null) {
                            return false;
                        }
                        MigColorScheme migColorScheme = this.A0A;
                        MigColorScheme migColorScheme2 = c3813LzA.A0A;
                        if (migColorScheme != null) {
                            if (!migColorScheme.equals(migColorScheme2)) {
                                return false;
                            }
                        } else if (migColorScheme2 != null) {
                            return false;
                        }
                        ImmutableList immutableList = this.A0B;
                        ImmutableList immutableList2 = c3813LzA.A0B;
                        if (immutableList != null) {
                            if (!immutableList.equals(immutableList2)) {
                                return false;
                            }
                        } else if (immutableList2 != null) {
                            return false;
                        }
                        if (this.A02 == c3813LzA.A02) {
                            P7n p7n = this.A08;
                            P7n p7n2 = c3813LzA.A08;
                            if (p7n != null) {
                                if (!p7n.equals(p7n2)) {
                                    return false;
                                }
                            } else if (p7n2 != null) {
                                return false;
                            }
                            if (this.A03 != c3813LzA.A03 || this.A04 != c3813LzA.A04 || this.A05 != c3813LzA.A05) {
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
