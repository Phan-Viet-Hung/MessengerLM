package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.closefriendsfeed.badging.CloseFriendsFeedBadgeDataSource;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.sharedcontent.plugins.media.tabcontent.SharedMediaTabContentImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.common.mailbox.threadtheme.fetch.MailboxThreadThemeExtKt;
import com.facebook.xapp.messaging.feature.communitymessaging.category.model.CommunityCategory;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KdV implements Sen {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public KdV(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:101:0x020c  */
    /* JADX WARN: Code duplicated, block: B:111:0x022d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0290  */
    /* JADX WARN: Code duplicated, block: B:139:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:168:0x0363  */
    /* JADX WARN: Code duplicated, block: B:178:0x0384  */
    /* JADX WARN: Code duplicated, block: B:189:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:18:0x003a  */
    /* JADX WARN: Code duplicated, block: B:200:0x0401  */
    /* JADX WARN: Code duplicated, block: B:210:0x0448  */
    /* JADX WARN: Code duplicated, block: B:220:0x0469  */
    /* JADX WARN: Code duplicated, block: B:300:0x0615  */
    /* JADX WARN: Code duplicated, block: B:312:0x063d  */
    /* JADX WARN: Code duplicated, block: B:331:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:341:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:373:0x0794 A[PHI: r0 r1 r2
      0x0794: PHI (r0v176 X.KeA) = (r0v5 X.KeA), (r0v5 X.KeA), (r0v5 X.KeA), (r0v150 X.KeA), (r0v187 X.KeA), (r0v187 X.KeA), (r0v187 X.KeA) binds: [B:346:0x070a, B:348:0x0712, B:350:0x0718, B:402:0x0794, B:22:0x0053, B:24:0x005b, B:26:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x0794: PHI (r1v55 X.Sen) = (r1v2 X.Sen), (r1v2 X.Sen), (r1v2 X.Sen), (r1v49 X.Sen), (r1v61 X.Sen), (r1v61 X.Sen), (r1v61 X.Sen) binds: [B:346:0x070a, B:348:0x0712, B:350:0x0718, B:402:0x0794, B:22:0x0053, B:24:0x005b, B:26:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x0794: PHI (r2v32 X.1HI) = (r2v0 X.1HI), (r2v0 X.1HI), (r2v0 X.1HI), (r2v26 X.1HI), (r2v37 X.1HI), (r2v37 X.1HI), (r2v37 X.1HI) binds: [B:346:0x070a, B:348:0x0712, B:350:0x0718, B:402:0x0794, B:22:0x0053, B:24:0x005b, B:26:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:378:0x07a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Code duplicated, block: B:90:0x01cd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v18, types: [X.5wn] */
    /* JADX WARN: Type inference failed for: r5v19, types: [X.Qt3] */
    /* JADX WARN: Type inference failed for: r5v20, types: [X.5h8] */
    /* JADX WARN: Type inference failed for: r5v30, types: [X.5wn] */
    /* JADX WARN: Type inference failed for: r5v33, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v39, types: [X.J0E, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v41, types: [X.J0H] */
    /* JADX WARN: Type inference failed for: r5v42, types: [X.J0G] */
    /* JADX WARN: Type inference failed for: r5v44, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64 */
    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r20) throws Throwable {
        boolean z;
        KeA keA;
        Object objA00;
        1HI r2;
        Sen sen;
        8Jm r4;
        L1L l1l;
        L45 l45DdJ;
        boolean zDBa;
        ImmutableList immutableListBZF;
        ArrayList arrayListA0z;
        L6Z l6zBwM;
        L1J l1jALV;
        L1I l1iDES;
        boolean z2;
        KeG keG;
        Sen sen2;
        Object objEmit;
        boolean z3;
        List list;
        boolean z4;
        Object objA0z;
        IoC ioC;
        IqO iqO;
        Object obj2;
        boolean z5;
        KeB keB;
        boolean z6;
        CommunityCategory communityCategory;
        boolean z7;
        KeA keA2;
        InterfaceC0967KsY interfaceC0967KsY;
        InterfaceC0966KsX interfaceC0966KsXDUM;
        L5L l5lCFw;
        boolean z8;
        boolean z9;
        boolean z10;
        L1F l1f;
        L44 l44DdI;
        ImmutableList immutableListBZF2;
        L6X l6xBwL;
        L1D l1dALU;
        L1C l1cDER;
        switch (this.$t) {
            case 0:
                J3M j3m = (J3M) this.A01;
                LithoView lithoView = (LithoView) this.A00;
                1y8 r5 = j3m.A05;
                FbUserSession fbUserSession = j3m.A01;
                if (fbUserSession == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                boolean zA12 = r5.A12(fbUserSession, String.valueOf(j3m.A00));
                FbUserSession fbUserSession2 = j3m.A01;
                if (fbUserSession2 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                boolean zA0M = 1y8.A0M(fbUserSession2, String.valueOf(j3m.A00));
                19I.A0H(j3m.A04);
                FbUserSession fbUserSession3 = j3m.A01;
                if (fbUserSession3 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                boolean zA00 = 5PB.A00(fbUserSession3, String.valueOf(j3m.A00));
                ComponentTree componentTree = lithoView.A01;
                if (componentTree != null) {
                    FbUserSession fbUserSession4 = j3m.A01;
                    if (fbUserSession4 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    MigColorScheme migColorScheme = j3m.A03;
                    if (migColorScheme == null) {
                        Fv3.A1B();
                        throw 0S4.createAndThrow();
                    }
                    Iqk iqk = (Iqk) HqB.A0O(j3m).A05.getValue();
                    KmF kmFA02 = KmF.A02(j3m, 3);
                    Hsm hsmA04 = Hsm.A04(j3m, 53);
                    C0576Kkt c0576Kkt = new C0576Kkt(j3m, zA12, zA0M, zA00);
                    Hsm hsmA05 = Hsm.A04(j3m, 54);
                    Hsm hsmA06 = Hsm.A04(j3m, 55);
                    csz.A0h(iqk);
                    Ix6 ix6 = new Ix6();
                    ix6.A00 = fbUserSession4;
                    ix6.A09 = zA12;
                    ix6.A08 = zA00;
                    ix6.A02 = migColorScheme;
                    ix6.A01 = iqk;
                    ix6.A07 = kmFA02;
                    ix6.A06 = hsmA04;
                    ix6.A04 = c0576Kkt;
                    ix6.A05 = hsmA05;
                    ix6.A03 = hsmA06;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    componentTree.A0U(ix6);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (r20 instanceof KeA) {
                    z9 = ((KeA) r20).$t == 2;
                }
                if (z9) {
                    keA = (KeA) r20;
                    int i = keA.A00;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        keA.A00 = i - Integer.MIN_VALUE;
                    } else {
                        keA = new KeA(this, r20, 2);
                    }
                } else {
                    keA = new KeA(this, r20, 2);
                }
                objA00 = keA.A01;
                r2 = 1HI.A02;
                int i2 = keA.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA00);
                    return Unit.INSTANCE;
                }
                04M.A01(objA00);
                sen = (Sen) this.A00;
                Iterator it = ((IrT) obj).A00.iterator();
                do {
                    if (it.hasNext()) {
                        objA0z = it.next();
                    } else {
                        objA0z = 0;
                    }
                    objEmit = KeA.A00(objA0z, keA, sen);
                    if (objEmit == r2) {
                        return r2;
                    }
                    return Unit.INSTANCE;
                } while (!csz.areEqual(((IqL) objA0z).A03, ((Hw9) this.A01).A03));
                objEmit = KeA.A00(objA0z, keA, sen);
                if (objEmit == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (r20 instanceof KeA) {
                    z8 = ((KeA) r20).$t == 4;
                }
                if (z8) {
                    keA = (KeA) r20;
                    int i3 = keA.A00;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        keA.A00 = i3 - Integer.MIN_VALUE;
                    } else {
                        keA = new KeA(this, r20, 4);
                    }
                } else {
                    keA = new KeA(this, r20, 4);
                }
                objA00 = keA.A01;
                r2 = 1HI.A02;
                int i4 = keA.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA00);
                    return Unit.INSTANCE;
                }
                04M.A01(objA00);
                sen = (Sen) this.A00;
                Object obj3 = ((04J) obj).value;
                String str = (String) ((Dlr) this.A01).A03.getValue();
                Throwable thA00 = 04J.A00(obj3);
                if (thA00 == null) {
                    List list2 = (List) obj3;
                    if (list2.isEmpty()) {
                        objA0z = QJX.A19(str) ? J0G.A00 : J0H.A00;
                    } else {
                        J0F j0f = new J0F();
                        j0f.A00 = list2;
                        objA0z = j0f;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                } else {
                    String message = thA00.getMessage();
                    if (message == null) {
                        message = "Search failed";
                    }
                    objA0z = new J0E();
                    ((J0E) objA0z).A00 = message;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                objEmit = KeA.A00(objA0z, keA, sen);
                if (objEmit == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 3:
                if (r20 instanceof KeA) {
                    z7 = ((KeA) r20).$t == 5;
                }
                if (z7) {
                    keA2 = (KeA) r20;
                    int i5 = keA2.A00;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        keA2.A00 = i5 - Integer.MIN_VALUE;
                    } else {
                        keA2 = new KeA(this, r20, 5);
                    }
                } else {
                    keA2 = new KeA(this, r20, 5);
                }
                objA00 = keA2.A01;
                r2 = 1HI.A02;
                int i6 = keA2.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA00);
                } else {
                    04M.A01(objA00);
                    Sen sen3 = (Sen) this.A00;
                    63B r6 = (63B) obj;
                    if (r6 != null && (interfaceC0967KsY = (InterfaceC0967KsY) r6.Cue()) != null && (interfaceC0966KsXDUM = interfaceC0967KsY.DUM()) != null && (l5lCFw = interfaceC0966KsXDUM.CFw()) != null) {
                        int iDKh = l5lCFw.DKh();
                        ImmutableList<L2C> immutableListB7D = l5lCFw.B7D();
                        ArrayList arrayListA02 = 39B.A02(immutableListB7D);
                        for (L2C l2c : immutableListB7D) {
                            18l.A1P(l2c.B7E(), Integer.valueOf(l2c.getCount()), arrayListA02);
                        }
                        9eB r0 = CloseFriendsFeedBadgeDataSource.A00(l5lCFw.Dp2() ? Integer.valueOf(l5lCFw.CvE()) : null, arrayListA02, iDKh);
                        keA2.A00 = 1;
                        objEmit = sen3.emit(r0, keA2);
                        if (objEmit == r2) {
                            return r2;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 4:
                I0k i0k = (I0k) this.A01;
                int i7 = I0k.A0k;
                i0k.A07 = (CommunityCategory) obj;
                Bundle bundle = (Bundle) this.A00;
                if (bundle == null || (communityCategory = (CommunityCategory) bundle.getParcelable("channel_category")) == null) {
                    communityCategory = i0k.A07;
                }
                i0k.A06 = communityCategory;
                I0k.A0B(i0k);
                return Unit.INSTANCE;
            case 5:
                5jn r1 = ((FbSharedPreferences) this.A01).edit();
                r1.FP0((1Dh) this.A00, obj);
                r1.commitImmediately();
                return Unit.INSTANCE;
            case 6:
                if (r20 instanceof KeA) {
                    z6 = ((KeA) r20).$t == 6;
                }
                if (z6) {
                    keA = (KeA) r20;
                    int i8 = keA.A00;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        keA.A00 = i8 - Integer.MIN_VALUE;
                    } else {
                        keA = new KeA(this, r20, 6);
                    }
                } else {
                    keA = new KeA(this, r20, 6);
                }
                objA00 = keA.A01;
                r2 = 1HI.A02;
                int i9 = keA.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA00);
                    return Unit.INSTANCE;
                }
                04M.A01(objA00);
                sen = (Sen) this.A00;
                List<Ip9> list3 = (List) obj;
                19I.A0H(((JhT) this.A01).A00);
                csz.A0n(list3);
                objA0z = 001.A0z();
                for (Ip9 ip9 : list3) {
                    Long lA1S = Skh.A1S(ip9.A02);
                    if (lA1S != null) {
                        objA0z.add(new IqI(lA1S.longValue(), ip9.A00, ip9.A03, ip9.A01, ip9.A04));
                    }
                }
                objEmit = KeA.A00(objA0z, keA, sen);
                if (objEmit == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 7:
                if (r20 instanceof KeB) {
                    z5 = ((KeB) r20).$t == 6;
                }
                if (z5) {
                    keB = (KeB) r20;
                    int i10 = keB.A00;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        keB.A00 = i10 - Integer.MIN_VALUE;
                    } else {
                        keB = new KeB(this, r20, 6);
                    }
                } else {
                    keB = new KeB(this, r20, 6);
                }
                objA00 = keB.A02;
                r2 = 1HI.A02;
                int i11 = keB.A00;
                if (i11 == 0) {
                    04M.A01(objA00);
                    5jS r3 = (5jS) this.A01;
                    Scg scg = (Scg) this.A00;
                    csz.A0n(scg);
                    J1W j1w = new J1W();
                    j1w.A01 = scg;
                    j1w.A00 = obj;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    keB.A01 = null;
                    keB.A00 = 1;
                    if (r3.Fch(j1w, keB) == r2) {
                        return r2;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA00);
                        return Unit.INSTANCE;
                    }
                    04M.A01(objA00);
                }
                keB.A01 = null;
                keB.A00 = 2;
                objEmit = 1xW.A00(keB);
                if (objEmit == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 8:
                if (r20 instanceof KeA) {
                    z4 = ((KeA) r20).$t == 7;
                }
                if (z4) {
                    keA = (KeA) r20;
                    int i12 = keA.A00;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        keA.A00 = i12 - Integer.MIN_VALUE;
                    } else {
                        keA = new KeA(this, r20, 7);
                    }
                } else {
                    keA = new KeA(this, r20, 7);
                }
                objA00 = keA.A01;
                r2 = 1HI.A02;
                int i13 = keA.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA00);
                    return Unit.INSTANCE;
                }
                04M.A01(objA00);
                sen = (Sen) this.A00;
                List list4 = (List) obj;
                csz.A0n(list4);
                if (list4.isEmpty()) {
                    objA0z = new 5wn((Object) null);
                } else {
                    ArrayList arrayListA0z2 = 001.A0z();
                    Iterator it2 = list4.iterator();
                    while (true) {
                        IqO iqOA00 = null;
                        if (it2.hasNext()) {
                            IoC ioC2 = (IoC) ResourceCoroutineExtKt.A01((55j) it2.next());
                            if (ioC2 != null && (obj2 = ioC2.A00) != null) {
                                arrayListA0z2.add(obj2);
                            }
                        } else {
                            if (!arrayListA0z2.isEmpty() && (iqO = (IqO) QJb.A10(arrayListA0z2)) != null) {
                                ArrayList arrayListA0z3 = 001.A0z();
                                Iterator it3 = arrayListA0z2.iterator();
                                while (it3.hasNext()) {
                                    QJc.A1p(((IqO) it3.next()).A06, arrayListA0z3);
                                }
                                iqOA00 = IqO.A00(iqO, arrayListA0z3);
                            }
                            Object obj4 = null;
                            if (iqOA00 != null) {
                                ArrayList arrayListA0z4 = 001.A0z();
                                for (Object obj5 : list4) {
                                    if (obj5 instanceof Qt3) {
                                        arrayListA0z4.add(obj5);
                                    }
                                }
                                Qt3 qt3 = (Qt3) QJb.A10(arrayListA0z4);
                                if (qt3 != null && (ioC = (IoC) qt3.A00) != null) {
                                    obj4 = ioC.A01;
                                }
                                Ioa ioa = new Ioa();
                                ioa.A00 = iqOA00;
                                ioa.A01 = obj4;
                                ioa.A02 = list4;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                obj4 = ioa;
                            }
                            ArrayList arrayListA0z5 = 001.A0z();
                            for (Object obj6 : list4) {
                                if (obj6 instanceof 5h8) {
                                    arrayListA0z5.add(obj6);
                                }
                            }
                            5h8 r7 = (5h8) QJb.A0y(arrayListA0z5);
                            if (r7 != null) {
                                objA0z = new 5h8(obj4, r7.A01);
                            } else {
                                ArrayList arrayListA0z6 = 001.A0z();
                                for (Object obj7 : list4) {
                                    if (obj7 instanceof 5wn) {
                                        arrayListA0z6.add(obj7);
                                    }
                                }
                                objA0z = (QJb.A0y(arrayListA0z6) != null || obj4 == null) ? new 5wn(obj4) : new Qt3(obj4);
                            }
                        }
                    }
                }
                objEmit = KeA.A00(objA0z, keA, sen);
                if (objEmit == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 9:
                boolean zA1V = 001.A1V(obj);
                Hva hva = (Hva) this.A01;
                3Bf r8 = hva.A09;
                Iq9 iq9 = (Iq9) r8.getValue();
                3Bf.A00((Object) null, new Iq9(iq9.A00, iq9.A02, zA1V), r8);
                IqO iqO2 = (IqO) this.A00;
                Yoq yoq = hva.A0B;
                String str2 = zA1V ? null : iqO2.A05;
                Io0 io0 = new Io0();
                io0.A00 = str2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Dhg.A1K(yoq, (Object) null, io0);
                return Unit.INSTANCE;
            case 10:
                C5248MkY.A01((View) this.A00, Fv4.A0m((Fragment) this.A01, 001.A00(obj)), 0).A03();
                return Unit.INSTANCE;
            case 11:
                SharedMediaTabContentImplementation.A02((LifecycleOwner) this.A00, (SharedMediaTabContentImplementation) this.A01);
                return Unit.INSTANCE;
            case 12:
                Iry iry = (Iry) obj;
                HtJ htJ = (HtJ) this.A01;
                Object obj8 = this.A00;
                synchronized (htJ) {
                    z3 = false;
                    if (htJ.A0s == obj8 && (list = htJ.A0p) != null) {
                        ArrayList arrayListA0z7 = 001.A0z();
                        for (Object obj9 : list) {
                            ANS.A1I(((IpG) obj9).A03, iry.A00, obj9, arrayListA0z7);
                        }
                        htJ.A0p = arrayListA0z7;
                        z3 = true;
                    }
                }
                if (z3) {
                    HtJ.A00(htJ.A04, htJ, 0Rv.A0Y, (Integer) null);
                }
                return Unit.INSTANCE;
            case 13:
                if (r20 instanceof KeG) {
                    z2 = ((KeG) r20).$t == 4;
                }
                if (z2) {
                    keG = (KeG) r20;
                    int i14 = keG.A00;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        keG.A00 = i14 - Integer.MIN_VALUE;
                    } else {
                        keG = new KeG(this, r20, 4);
                    }
                } else {
                    keG = new KeG(this, r20, 4);
                }
                objA00 = keG.A07;
                r2 = 1HI.A02;
                int i15 = keG.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        if (i15 == 2) {
                            sen2 = (Sen) keG.A06;
                            04M.A01(objA00);
                        } else if (i15 != 3) {
                            throw 18k.A0i();
                        }
                    }
                    04M.A01(objA00);
                    return Unit.INSTANCE;
                }
                04M.A01(objA00);
                sen2 = (Sen) this.A00;
                Number number = (Number) obj;
                if (number != null) {
                    long jLongValue = number.longValue();
                    if (jLongValue >= 0) {
                        9Q5 r9 = (9Q5) 1DJ.A06(((JPG) this.A01).A00, 98815);
                        keG.A01 = null;
                        keG.A02 = null;
                        keG.A03 = null;
                        keG.A04 = null;
                        keG.A05 = null;
                        keG.A06 = sen2;
                        keG.A00 = 2;
                        objA00 = MailboxThreadThemeExtKt.A00(r9, keG, jLongValue);
                        if (objA00 == r2) {
                            return r2;
                        }
                    }
                    if (objEmit == r2) {
                        return r2;
                    }
                    return Unit.INSTANCE;
                }
                keG.A01 = null;
                keG.A02 = null;
                keG.A03 = null;
                keG.A04 = null;
                keG.A00 = 1;
                objEmit = sen2.emit((Object) null, keG);
                if (objEmit == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
                74P r10 = (74P) objA00;
                CompositeThreadThemeInfo compositeThreadThemeInfoA03 = r10 != null ? ANx.A03((0AM) 19I.A0F(((JPG) this.A01).A02), r10) : null;
                keG.A01 = null;
                keG.A02 = null;
                keG.A03 = null;
                keG.A04 = null;
                keG.A05 = null;
                keG.A06 = null;
                keG.A00 = 3;
                objEmit = sen2.emit(compositeThreadThemeInfoA03, keG);
                if (objEmit == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 14:
                if (r20 instanceof KeA) {
                    z = ((KeA) r20).$t == 10;
                }
                if (z) {
                    keA = (KeA) r20;
                    int i16 = keA.A00;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        keA.A00 = i16 - Integer.MIN_VALUE;
                    } else {
                        keA = new KeA(this, r20, 10);
                    }
                } else {
                    keA = new KeA(this, r20, 10);
                }
                objA00 = keA.A01;
                r2 = 1HI.A02;
                int i17 = keA.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA00);
                    return Unit.INSTANCE;
                }
                04M.A01(objA00);
                sen = (Sen) this.A00;
                r4 = (afs) obj;
                if (!(r4 instanceof 8Jm)) {
                    if (!(r4 instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    throw ((Throwable) ((M4F) r4).A00);
                }
                63B r11 = (63B) r4.A00;
                if (r11 == null || (l1l = (L1L) r11.Cue()) == null || (l45DdJ = l1l.DdJ()) == null) {
                    objA0z = 0;
                } else {
                    HRe hRe = (HRe) this.A01;
                    zDBa = l45DdJ.DBa();
                    L1K l1kCu7 = l45DdJ.Cu7();
                    if (l1kCu7 == null || (l1jALV = l1kCu7.ALV()) == null || (l1iDES = l1jALV.DES()) == null || (immutableListBZF = l1iDES.BZF()) == null) {
                        immutableListBZF = QJa.A00;
                    }
                    arrayListA0z = 001.A0z();
                    Iterator it4 = immutableListBZF.iterator();
                    while (it4.hasNext()) {
                        L1G l1gCPy = ((L1H) it4.next()).CPy();
                        if (l1gCPy != null && (l6zBwM = l1gCPy.BwM()) != null) {
                            String uri = l6zBwM.getUri();
                            String strCCB = l6zBwM.CCB();
                            String strDEr = l6zBwM.DEr();
                            String strCuN = l6zBwM.CuN();
                            if (strCuN == null) {
                                strCuN = l6zBwM.Csh();
                            }
                            GpF gpFA00 = HRe.A00(hRe, uri, strCCB, strDEr, strCuN, HRe.A02(l6zBwM.DKO(), l6zBwM.BAP()), l6zBwM.Czh(), l6zBwM.getWidth(), l6zBwM.getHeight());
                            if (gpFA00 != null) {
                                arrayListA0z.add(gpFA00);
                            }
                        }
                    }
                    JNj jNj = new JNj();
                    jNj.A01 = zDBa;
                    jNj.A00 = arrayListA0z;
                    objA0z = jNj;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                objEmit = KeA.A00(objA0z, keA, sen);
                if (objEmit == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            default:
                if (r20 instanceof KeA) {
                    z10 = ((KeA) r20).$t == 11;
                }
                if (z10) {
                    keA = (KeA) r20;
                    int i18 = keA.A00;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        keA.A00 = i18 - Integer.MIN_VALUE;
                    } else {
                        keA = new KeA(this, r20, 11);
                    }
                } else {
                    keA = new KeA(this, r20, 11);
                }
                objA00 = keA.A01;
                r2 = 1HI.A02;
                int i19 = keA.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA00);
                    return Unit.INSTANCE;
                }
                04M.A01(objA00);
                sen = (Sen) this.A00;
                r4 = (afs) obj;
                if (!(r4 instanceof 8Jm)) {
                    if (!(r4 instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    throw ((Throwable) ((M4F) r4).A00);
                }
                63B r12 = (63B) r4.A00;
                if (r12 == null || (l1f = (L1F) r12.Cue()) == null || (l44DdI = l1f.DdI()) == null) {
                    objA0z = 0;
                } else {
                    HRe hRe2 = (HRe) this.A01;
                    zDBa = l44DdI.DBa();
                    L1E l1eCu6 = l44DdI.Cu6();
                    if (l1eCu6 == null || (l1dALU = l1eCu6.ALU()) == null || (l1cDER = l1dALU.DER()) == null || (immutableListBZF2 = l1cDER.BZF()) == null) {
                        immutableListBZF2 = QJa.A00;
                    }
                    arrayListA0z = 001.A0z();
                    Iterator it5 = immutableListBZF2.iterator();
                    while (it5.hasNext()) {
                        L1A l1aCPx = ((L1B) it5.next()).CPx();
                        if (l1aCPx != null && (l6xBwL = l1aCPx.BwL()) != null) {
                            String uri2 = l6xBwL.getUri();
                            String strCCB2 = l6xBwL.CCB();
                            String strDEr2 = l6xBwL.DEr();
                            String strCuN2 = l6xBwL.CuN();
                            if (strCuN2 == null) {
                                strCuN2 = l6xBwL.Csh();
                            }
                            GpF gpFA01 = HRe.A00(hRe2, uri2, strCCB2, strDEr2, strCuN2, HRe.A02(l6xBwL.DKO(), l6xBwL.BAP()), (String) null, l6xBwL.getWidth(), l6xBwL.getHeight());
                            if (gpFA01 != null) {
                                arrayListA0z.add(gpFA01);
                            }
                        }
                    }
                    JNj jNj2 = new JNj();
                    jNj2.A01 = zDBa;
                    jNj2.A00 = arrayListA0z;
                    objA0z = jNj2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                objEmit = KeA.A00(objA0z, keA, sen);
                if (objEmit == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
        }
    }
}
