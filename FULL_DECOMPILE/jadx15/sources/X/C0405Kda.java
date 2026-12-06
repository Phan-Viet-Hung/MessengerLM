package X;

import android.os.Bundle;
import app.hushmessenger.extension.TonePalette;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.threading.chats.data.MetaAiFolderGraphQLRepository;
import com.facebook.messaging.photobucket.share.ShareMomentBottomSheetFragment;
import com.facebook.messaging.photobucket.share.ShareMomentViewModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kda, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0405Kda implements Sen {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C0405Kda(MetaAiFolderGraphQLRepository metaAiFolderGraphQLRepository, 1G5 r2, 5Bi r3, int i) {
        this.$t = i;
        if (i != 0) {
            this.A00 = r3;
            this.A02 = metaAiFolderGraphQLRepository;
            this.A01 = r2;
        } else {
            this.A01 = r2;
            this.A02 = metaAiFolderGraphQLRepository;
            this.A00 = r3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:33:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x010c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:? A[LOOP:0: B:26:0x00b4->B:40:?, LOOP_END, SYNTHETIC] */
    public final Object A00(List list, 5Bx r15) {
        KeG keG;
        List listA1T;
        Iterator it;
        Iterator it2;
        5jS r2;
        J1T j1t;
        5jS r3;
        J1U j1u;
        if (r15 instanceof KeG) {
            keG = (KeG) r15;
            if (keG.$t == 1) {
                int i = keG.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    keG.A00 = i - Integer.MIN_VALUE;
                } else {
                    keG = new KeG(this, r15, 1);
                }
            } else {
                keG = new KeG(this, r15, 1);
            }
        } else {
            keG = new KeG(this, r15, 1);
        }
        Object obj = keG.A07;
        1HI r4 = 1HI.A02;
        int i2 = keG.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                it = (Iterator) keG.A04;
                listA1T = (List) keG.A03;
                list = (List) keG.A01;
                04M.A01(obj);
            } else if (i2 == 2) {
                it2 = (Iterator) keG.A04;
                list = (List) keG.A01;
                04M.A01(obj);
                while (it2.hasNext()) {
                    Scg scg = (Scg) it2.next();
                    r3 = (5jS) this.A02;
                    csz.A0n(scg);
                    j1u = new J1U();
                    j1u.A00 = scg;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    keG.A01 = list;
                    keG.A02 = null;
                    keG.A03 = null;
                    keG.A04 = it2;
                    keG.A05 = null;
                    keG.A06 = null;
                    keG.A00 = 2;
                    if (r3.Fch(j1u, keG) == r4) {
                        return r4;
                    }
                }
                r2 = (5jS) this.A02;
                csz.A0n(list);
                j1t = new J1T();
                j1t.A00 = list;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                keG.A01 = null;
                keG.A02 = null;
                keG.A03 = null;
                keG.A04 = null;
                keG.A05 = null;
                keG.A06 = null;
                keG.A00 = 3;
                if (r2.Fch(j1t, keG) == r4) {
                    return r4;
                }
            } else {
                if (i2 != 3) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
            return Unit.INSTANCE;
        }
        04M.A01(obj);
        1G5 r1 = (1G5) this.A01;
        List listA1T2 = QJb.A1T(list, QJb.A1Z((Iterable) r1.element));
        listA1T = QJb.A1T((Iterable) r1.element, QJb.A1Z(list));
        it = listA1T2.iterator();
        while (it.hasNext()) {
            Scg scg2 = (Scg) it.next();
            5zU r12 = (5zU) this.A00;
            5jS r10 = (5jS) this.A02;
            1Gc r0 = 1G9.A05(new Kf7(r10, scg2, (5Bx) null, 23), r12);
            csz.A0n(scg2);
            J1V j1v = new J1V();
            j1v.A01 = scg2;
            j1v.A00 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            keG.A01 = list;
            keG.A02 = null;
            keG.A03 = listA1T;
            keG.A04 = it;
            keG.A05 = null;
            keG.A06 = null;
            keG.A00 = 1;
            if (r10.Fch(j1v, keG) == r4) {
                return r4;
            }
        }
        it2 = listA1T.iterator();
        while (it2.hasNext()) {
            Scg scg3 = (Scg) it2.next();
            r3 = (5jS) this.A02;
            csz.A0n(scg3);
            j1u = new J1U();
            j1u.A00 = scg3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            keG.A01 = list;
            keG.A02 = null;
            keG.A03 = null;
            keG.A04 = it2;
            keG.A05 = null;
            keG.A06 = null;
            keG.A00 = 2;
            if (r3.Fch(j1u, keG) == r4) {
                return r4;
            }
        }
        r2 = (5jS) this.A02;
        csz.A0n(list);
        j1t = new J1T();
        j1t.A00 = list;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        keG.A01 = null;
        keG.A02 = null;
        keG.A03 = null;
        keG.A04 = null;
        keG.A05 = null;
        keG.A06 = null;
        keG.A00 = 3;
        if (r2.Fch(j1t, keG) == r4) {
            return r4;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:89:0x0231 A[RETURN] */
    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r12) throws 0Up {
        ArrayList arrayListA0z;
        Object objEmit;
        InterfaceC0862Kqr interfaceC0862KqrDf0;
        ImmutableList<L66> immutableListBlT;
        String name;
        5jS r1;
        KmU kmUA01;
        Object value;
        ArrayList arrayListA0z2;
        switch (this.$t) {
            case 0:
                IrT irT = (KmU) obj;
                ((1G5) this.A01).element = irT;
                MetaAiFolderGraphQLRepository metaAiFolderGraphQLRepository = (MetaAiFolderGraphQLRepository) this.A02;
                if (irT instanceof IrT) {
                    List list = irT.A00;
                    metaAiFolderGraphQLRepository.A0D = list;
                    LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(list));
                    for (Object obj2 : list) {
                        linkedHashMapA0m.put(((IqL) obj2).A03, obj2);
                    }
                    metaAiFolderGraphQLRepository.A01.keySet().retainAll(linkedHashMapA0m.keySet());
                    Yoq yoq = metaAiFolderGraphQLRepository.A0C;
                    do {
                        value = yoq.getValue();
                        arrayListA0z2 = 001.A0z();
                        for (Object obj3 : (List) value) {
                            IrQ irQ = (KmT) obj3;
                            if (irQ instanceof IrS) {
                                String str = ((IrS) irQ).A01;
                                if (str == null || !linkedHashMapA0m.containsKey(str)) {
                                    arrayListA0z2.add(obj3);
                                }
                            } else if (irQ instanceof IrR) {
                                IrR irR = (IrR) irQ;
                                IqL iqL = (IqL) linkedHashMapA0m.get(irR.A00);
                                if (!csz.areEqual(iqL != null ? iqL.A05 : null, irR.A01)) {
                                    arrayListA0z2.add(obj3);
                                }
                            } else if (!(irQ instanceof IrP)) {
                                if (!(irQ instanceof IrQ)) {
                                    throw 18k.A1A();
                                }
                                IrQ irQ2 = irQ;
                                IqL iqL2 = (IqL) linkedHashMapA0m.get(irQ2.A01);
                                if ((iqL2 != null ? iqL2.A01 : null) != irQ2.A00) {
                                    arrayListA0z2.add(obj3);
                                }
                            } else if (linkedHashMapA0m.containsKey(((IrP) irQ).A00)) {
                                arrayListA0z2.add(obj3);
                            }
                        }
                    } while (!yoq.AYl(value, arrayListA0z2));
                }
                r1 = (5jS) this.A00;
                kmUA01 = MetaAiFolderGraphQLRepository.A01(irT, (List) metaAiFolderGraphQLRepository.A0C.getValue());
                objEmit = r1.Fch(kmUA01, r12);
                if (objEmit == 1HI.A02) {
                    return objEmit;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                r1 = (5jS) this.A00;
                kmUA01 = MetaAiFolderGraphQLRepository.A01((KmU) ((1G5) this.A01).element, (List) obj);
                objEmit = r1.Fch(kmUA01, r12);
                if (objEmit == 1HI.A02) {
                    return objEmit;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                InterfaceC0863Kqs interfaceC0863Kqs = (InterfaceC0863Kqs) obj;
                ConcurrentHashMap concurrentHashMap = ((MetaAiFolderGraphQLRepository) this.A02).A01;
                if (interfaceC0863Kqs == null || (interfaceC0862KqrDf0 = interfaceC0863Kqs.Df0()) == null || (immutableListBlT = interfaceC0862KqrDf0.BlT()) == null) {
                    arrayListA0z = QJa.A00;
                } else {
                    arrayListA0z = 001.A0z();
                    for (L66 l66 : immutableListBlT) {
                        String id = l66.getId();
                        if (id != null && (name = l66.getName()) != null) {
                            GrR grRBu3 = l66.Bu3();
                            if (grRBu3 != null) {
                                concurrentHashMap.put(id, grRBu3);
                            } else {
                                grRBu3 = (GrR) concurrentHashMap.get(id);
                                if (grRBu3 == null) {
                                    grRBu3 = GrR.A04;
                                }
                            }
                            String strBVl = l66.BVl();
                            String strBzO = l66.BzO();
                            int iD57 = l66.D57();
                            IqL iqL3 = new IqL();
                            iqL3.A03 = id;
                            iqL3.A05 = name;
                            iqL3.A01 = grRBu3;
                            iqL3.A02 = strBVl;
                            iqL3.A04 = strBzO;
                            iqL3.A00 = iD57;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(iqL3);
                        }
                    }
                }
                IrT irT2 = new IrT(arrayListA0z);
                ((1G5) this.A01).element = irT2;
                objEmit = ((Sen) this.A00).emit(irT2, r12);
                if (objEmit == 1HI.A02) {
                    return objEmit;
                }
                return Unit.INSTANCE;
            case 3:
                return A00((List) obj, r12);
            default:
                Iqf iqf = (Iqf) obj;
                ShareMomentBottomSheetFragment shareMomentBottomSheetFragment = (ShareMomentBottomSheetFragment) this.A02;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                shareMomentBottomSheetFragment.A24().A12(shareMomentBottomSheetFragment.A23(shareMomentBottomSheetFragment.A24().A0B));
                Set set = iqf.A04;
                1G5 r2 = (1G5) this.A00;
                if (!csz.areEqual(set, r2.element)) {
                    r2.element = set;
                    LithoView lithoView = shareMomentBottomSheetFragment.A00;
                    if (lithoView != null) {
                        lithoView.A12(new C0088KQq(shareMomentBottomSheetFragment).Ac0(lithoView.A0B, 18m.A0H()));
                    }
                }
                JHt jHt = iqf.A01;
                1G5 r3 = (1G5) this.A01;
                if (!csz.areEqual(jHt, r3.element)) {
                    r3.element = jHt;
                    if (jHt instanceof J2P) {
                        HqA.A14(shareMomentBottomSheetFragment.requireContext(), shareMomentBottomSheetFragment.getString(2132034778), 0);
                        shareMomentBottomSheetFragment.getParentFragmentManager().A1T("share_participants_added", new Bundle(0));
                        ((ShareMomentViewModel) shareMomentBottomSheetFragment.A01.getValue()).A0a.Fpa(J2N.A00);
                        shareMomentBottomSheetFragment.A1O();
                    } else {
                        if (jHt instanceof J2M) {
                            HqA.A14(shareMomentBottomSheetFragment.requireContext(), shareMomentBottomSheetFragment.getString(2132034777), 0);
                            ((ShareMomentViewModel) shareMomentBottomSheetFragment.A01.getValue()).A0a.Fpa(J2N.A00);
                        }
                        LithoView lithoView2 = shareMomentBottomSheetFragment.A00;
                        if (lithoView2 != null) {
                            lithoView2.A12(new C0088KQq(shareMomentBottomSheetFragment).Ac0(lithoView2.A0B, 18m.A0H()));
                        }
                    }
                }
                return Unit.INSTANCE;
        }
    }

    public C0405Kda(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A00 = obj3;
    }
}
