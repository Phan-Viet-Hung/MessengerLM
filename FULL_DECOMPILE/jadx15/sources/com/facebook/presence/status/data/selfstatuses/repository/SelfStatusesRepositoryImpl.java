package com.facebook.presence.status.data.selfstatuses.repository;

import X.001;
import X.002;
import X.04M;
import X.0Rv;
import X.0Up;
import X.0V3;
import X.0ZN;
import X.0sS;
import X.18k;
import X.18l;
import X.19I;
import X.1F0;
import X.1G5;
import X.1HI;
import X.4HW;
import X.4NS;
import X.55j;
import X.5Bx;
import X.5h8;
import X.5wn;
import X.7Br;
import X.7Bt;
import X.7I8;
import X.8iS;
import X.ANR;
import X.AbstractC1600L6t;
import X.C5034Mfl;
import X.C6367NCr;
import X.C6436NGe;
import X.C6437NGf;
import X.Dhh;
import X.FwU;
import X.NVG;
import X.NVH;
import X.NVI;
import X.NVJ;
import X.NYZ;
import X.QJZ;
import X.Qm2;
import X.Qt3;
import X.Scg;
import X.Yoq;
import X.csz;
import X.fvE;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.ui.consumption.reactions.NotesReactionsManager;
import com.facebook.presence.status.deletion.mutator.StatusDeletionMutationUseCase;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class SelfStatusesRepositoryImpl {
    public FbUserSession A00;
    public 19I A01;
    public 19I A02;
    public 19I A03;
    public 19I A04;
    public 19I A05;
    public 0V3 A06;
    public Scg A07;
    public Scg A08;
    public Scg A09;
    public Yoq A0A;
    public Yoq A0B;
    public Yoq A0C;
    public boolean A0D;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final List A00(55j r1) throws 0Up {
        Object obj;
        if (r1 instanceof 5h8) {
            obj = ((5h8) r1).A00;
        } else if (r1 instanceof 5wn) {
            obj = ((5wn) r1).A00;
        } else {
            if (!(r1 instanceof Qt3)) {
                throw 18k.A1A();
            }
            obj = ((Qt3) r1).A00;
        }
        return (List) obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    public Object A01(String str, 5Bx r7) {
        C6436NGe c6436NGeA00;
        if (r7 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r7;
            if (c6436NGeA00.$t == 2) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r7, 2);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r7, 2);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r7, 2);
        }
        Object obj = c6436NGeA00.A02;
        1HI r2 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(obj);
            StatusDeletionMutationUseCase statusDeletionMutationUseCase = (StatusDeletionMutationUseCase) 19I.A0F(this.A03);
            FbUserSession fbUserSession = this.A00;
            C6436NGe.A02(c6436NGeA00);
            if (statusDeletionMutationUseCase.A00(fbUserSession, str, c6436NGeA00) == r2) {
                return r2;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public Object A02(Collection collection, 5Bx r13) {
        boolean z;
        C6436NGe c6436NGeA00;
        Object value;
        Map map;
        LinkedHashMap linkedHashMapA14;
        List list;
        if (r13 instanceof C6436NGe) {
            z = ((C6436NGe) r13).$t == 3;
        }
        if (z) {
            c6436NGeA00 = (C6436NGe) r13;
            int i = c6436NGeA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6436NGeA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r13, 3);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r13, 3);
        }
        Object objA00 = c6436NGeA00.A02;
        1HI r4 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                if (collection.isEmpty()) {
                    return QJZ.A00;
                }
                NotesReactionsManager notesReactionsManager = (NotesReactionsManager) 18k.A0q(this.A06);
                c6436NGeA00.A01 = null;
                c6436NGeA00.A00 = 1;
                objA00 = 1F0.A00(c6436NGeA00, new FwU(notesReactionsManager, (5Bx) null, collection, 38));
                if (objA00 == r4) {
                    return r4;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
            }
            Map map2 = (Map) objA00;
            Yoq yoq = this.A0B;
            do {
                value = yoq.getValue();
                map = (Map) value;
                linkedHashMapA14 = 7Bt.A14(map2);
                Iterator itA17 = 001.A17(map2);
                while (itA17.hasNext()) {
                    Map.Entry entryA1A = 001.A1A(itA17);
                    Object key = entryA1A.getKey();
                    Object key2 = entryA1A.getKey();
                    8iS r2 = (8iS) entryA1A.getValue();
                    8iS r1 = (8iS) map.get(key2);
                    if (r2.A02.isEmpty() && r1 != null && (list = r1.A02) != null && ANR.A1Y(list)) {
                        r2 = r1;
                    }
                    linkedHashMapA14.put(key, r2);
                }
            } while (!yoq.AYl(value, 4NS.A0B(map, linkedHashMapA14)));
            return map2.keySet();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            0sS.A0H("SelfStatusesRepositoryImpl", "Failed to fetch self status reactions", e2);
            return QJZ.A00;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Multi-variable type inference failed */
    public Object A03(5Bx r15) {
        C6437NGf c6437NGfA00;
        Object obj;
        Object objA00;
        1G5 r1;
        5h8 qt3;
        Object value;
        LinkedHashMap linkedHashMapA13;
        NVI nviAvi;
        NoteWithUserInfo noteWithUserInfoA00;
        int i;
        if (r15 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r15;
            if (c6437NGfA00.$t == 6) {
                i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    int i2 = i - Integer.MIN_VALUE;
                    c6437NGfA00.A00 = i2;
                    obj = i2;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r15, 6);
                    obj = i;
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r15, 6);
                obj = i;
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r15, 6);
            obj = i;
        }
        Object obj2 = c6437NGfA00.A04;
        1HI r4 = 1HI.A02;
        int i3 = c6437NGfA00.A00;
        try {
            if (i3 == 0) {
                04M.A01(obj2);
                Yoq yoq = this.A0C;
                55j r2 = (55j) yoq.getValue();
                objA00 = A00(r2);
                Dhh.A1I(yoq, new 5wn(objA00));
                r1 = 7Br.A1D();
                C5034Mfl c5034Mfl = (C5034Mfl) 19I.A0F(this.A04);
                FbUserSessionImpl fbUserSessionImpl = this.A00;
                fvE fveA00 = C5034Mfl.A00(0ZN.A00(), fbUserSessionImpl, c5034Mfl, 18l.A0f(), Long.parseLong(fbUserSessionImpl.A02), false);
                C6367NCr c6367NCrA00 = C6367NCr.A00(r1, 42);
                c6437NGfA00.A01 = r2;
                c6437NGfA00.A02 = objA00;
                c6437NGfA00.A03 = r1;
                c6437NGfA00.A00 = 1;
                if (fveA00.collect(c6367NCrA00, c6437NGfA00) == r4) {
                    return r4;
                }
            } else {
                if (i3 != 1) {
                    throw 18k.A0i();
                }
                r1 = (1G5) c6437NGfA00.A03;
                objA00 = c6437NGfA00.A02;
                Object obj3 = c6437NGfA00.A01;
                04M.A01(obj2);
            }
            5h8 r3 = (55j) r1.element;
            if (r3 == null || (r3 instanceof 5wn)) {
                qt3 = new 5h8(objA00, 001.A0Q("Self active statuses request completed without a result"));
            } else if (r3 instanceof 5h8) {
                qt3 = new 5h8(objA00, r3.A01);
            } else {
                if (!(r3 instanceof Qt3)) {
                    throw 18k.A1A();
                }
                NVJ nvj = (NVJ) ((Qt3) r3).A00;
                FbUserSession fbUserSession = this.A00;
                csz.A0n(nvj);
                csz.A0o(fbUserSession);
                NYZ nyzBkC = nvj.BkC();
                if (nyzBkC == null || (nviAvi = nyzBkC.Avi()) == null) {
                    qt3 = new 5h8(objA00, 001.A0Q("Self active statuses response has no connection"));
                } else {
                    ImmutableList immutableListBZF = nviAvi.BZF();
                    ArrayList arrayListA0z = 001.A0z();
                    Iterator it = immutableListBZF.iterator();
                    while (it.hasNext()) {
                        NVG nvgCPf = ((NVH) it.next()).CPf();
                        if (nvgCPf != null && (noteWithUserInfoA00 = 7I8.A00(fbUserSession, nvgCPf.AFW())) != null) {
                            arrayListA0z.add(new Qm2(noteWithUserInfoA00, 0Rv.A00, AbstractC1600L6t.A10(noteWithUserInfoA00.A00)));
                        }
                    }
                    qt3 = new Qt3(arrayListA0z);
                }
            }
            Dhh.A1I(this.A0C, qt3);
            if (qt3 instanceof Qt3) {
                Iterable iterable = (Iterable) ((Qt3) qt3).A00;
                LinkedHashSet linkedHashSetA18 = 4HW.A18();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strA00 = ((Qm2) it2.next()).A00();
                    if (strA00 != null) {
                        linkedHashSetA18.add(strA00);
                    }
                }
                Yoq yoq2 = this.A0B;
                do {
                    value = yoq2.getValue();
                    linkedHashMapA13 = 18k.A13();
                    Iterator itA17 = 001.A17((Map) value);
                    while (itA17.hasNext()) {
                        Map.Entry entryA1A = 001.A1A(itA17);
                        if (linkedHashSetA18.contains(001.A0p(entryA1A))) {
                            002.A0j(linkedHashMapA13, entryA1A);
                        }
                    }
                } while (!yoq2.AYl(value, linkedHashMapA13));
            }
            return qt3;
        } catch (CancellationException e) {
            this.A0C.Fpa(obj);
            throw e;
        } catch (Exception e2) {
            0sS.A0H("SelfStatusesRepositoryImpl", "Failed to fetch self active statuses", e2);
            5h8 r5 = new 5h8((Object) 6, e2);
            Dhh.A1I(this.A0C, r5);
            return r5;
        }
    }
}
