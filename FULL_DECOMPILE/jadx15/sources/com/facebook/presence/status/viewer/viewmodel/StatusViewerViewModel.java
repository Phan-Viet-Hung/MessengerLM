package com.facebook.presence.status.viewer.viewmodel;

import X.001;
import X.04M;
import X.0I6;
import X.0S4;
import X.18k;
import X.18m;
import X.19H;
import X.19I;
import X.19h;
import X.1G9;
import X.1HI;
import X.1Zw;
import X.39B;
import X.3Bd;
import X.3Bf;
import X.4HW;
import X.4NS;
import X.55j;
import X.5Bx;
import X.5Jf;
import X.5h8;
import X.5wn;
import X.8iS;
import X.AbstractC1602L6v;
import X.C2426Lbn;
import X.C2447LcE;
import X.C2451LcI;
import X.C2503LdE;
import X.C2518LdT;
import X.C2546LeU;
import X.C2547LeV;
import X.C2548LeW;
import X.C5196MjY;
import X.C5326MmW;
import X.Dhg;
import X.Dhq;
import X.Fuk;
import X.NGZ;
import X.NIC;
import X.QJa;
import X.QJb;
import X.Qm2;
import X.Qt3;
import X.Yoq;
import X.csz;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.graphql.repository.GraphQLNotesRepository;
import com.facebook.presence.status.data.common.repository.StatusRepositoryImpl;
import com.facebook.presence.status.data.selfstatuses.repository.SelfStatusesRepositoryImpl;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusViewerViewModel extends ViewModel {
    public FbUserSession A00;
    public 55j A01;
    public Note A02;
    public GraphQLNotesRepository A03;
    public StatusRepositoryImpl A04;
    public Qm2 A05;
    public SelfStatusesRepositoryImpl A06;
    public C2447LcE A07;
    public C2503LdE A08;
    public User A09;
    public List A0A;
    public Map A0B;
    public boolean A0C;
    public boolean A0D;
    public final Map A0I;
    public final Map A0J;
    public final Map A0K;
    public final Set A0L;
    public final Set A0M;
    public final Yoq A0N;
    public final Yoq A0O;
    public final Fuk A0P;
    public final Fuk A0Q;
    public final 19I A0H = 19h.A00(98874);
    public final 19I A0G = 19H.A00(147715);
    public final 19I A0F = 19H.A00(82143);
    public final 19I A0E = 19h.A00(131419);

    public StatusViewerViewModel() {
        3Bf r1 = 3Bd.A00((Object) null);
        this.A0O = r1;
        this.A0I = 18k.A13();
        this.A0Q = Dhg.A10((5Jf) null, r1);
        3Bf r2 = 3Bd.A00((Object) null);
        this.A0N = r2;
        this.A0K = 18k.A13();
        this.A0J = 18k.A13();
        this.A08 = new C2503LdE(null, 0, null);
        this.A01 = new 5wn((Object) null);
        this.A0A = QJa.A00;
        this.A0B = 4NS.A0N();
        this.A0L = 4HW.A18();
        this.A0M = 4HW.A18();
        this.A0P = Dhg.A10((5Jf) null, r2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public static final Object A00(StatusViewerViewModel statusViewerViewModel, 5Bx r6, Function0 function0, Function1 function1) {
        boolean z;
        NGZ ngz;
        if (r6 instanceof NGZ) {
            z = ((NGZ) r6).$t == 7;
        }
        if (z) {
            ngz = (NGZ) r6;
            int i = ngz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngz.A00 = i - Integer.MIN_VALUE;
            } else {
                ngz = new NGZ(statusViewerViewModel, r6, 7);
            }
        } else {
            ngz = new NGZ(statusViewerViewModel, r6, 7);
        }
        Object obj = ngz.A03;
        1HI r2 = 1HI.A02;
        int i2 = ngz.A00;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                return obj;
            }
            04M.A01(obj);
            ngz.A01 = function0;
            ngz.A02 = null;
            ngz.A00 = 1;
            Object objInvoke = function1.invoke(ngz);
            return objInvoke == r2 ? r2 : objInvoke;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            if (18m.A1b(function0)) {
                throw e2;
            }
            ((C5326MmW) 19I.A0F(statusViewerViewModel.A0E)).A0C("carousel_fetch_fail");
            throw e2;
        }
    }

    public static final List A01(55j r1) {
        Object obj;
        if (r1 instanceof 5wn) {
            obj = ((5wn) r1).A00;
        } else if (r1 instanceof 5h8) {
            obj = ((5h8) r1).A00;
        } else {
            if (!(r1 instanceof Qt3)) {
                throw 18k.A1A();
            }
            obj = ((Qt3) r1).A00;
        }
        return (List) obj;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fc A[LOOP:1: B:55:0x00e2->B:61:0x00fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ff A[EDGE_INSN: B:62:0x00ff->B:14:0x002f BREAK  A[LOOP:1: B:55:0x00e2->B:61:0x00fc]] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f8 A[SYNTHETIC] */
    public static final void A02(StatusViewerViewModel statusViewerViewModel) {
        Object obj;
        List listA01;
        String str;
        Iterator it;
        C2447LcE c2447LcE = statusViewerViewModel.A07;
        if (c2447LcE != null) {
            C2503LdE c2503LdE = statusViewerViewModel.A08;
            List list = statusViewerViewModel.A0A;
            int iA04 = -1;
            if (!list.isEmpty()) {
                String str2 = c2503LdE.A01;
                if (str2 == null) {
                    str = c2503LdE.A02;
                    if (str != null) {
                        iA04 = 1Zw.A04(c2503LdE.A00, 0, 18k.A0C(list));
                        break;
                    }
                    it = list.iterator();
                    iA04 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            if (csz.areEqual(((Qm2) it.next()).A00(), str)) {
                                if (iA04 < 0) {
                                    break;
                                } else {
                                    break;
                                }
                            }
                            iA04++;
                        }
                        iA04 = 1Zw.A04(c2503LdE.A00, 0, 18k.A0C(list));
                        break;
                    }
                }
                Iterator it2 = list.iterator();
                iA04 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        if (!csz.areEqual(((Qm2) it2.next()).A02, str2)) {
                            iA04++;
                        } else if (iA04 < 0) {
                        }
                    }
                    str = c2503LdE.A02;
                    if (str != null) {
                        iA04 = 1Zw.A04(c2503LdE.A00, 0, 18k.A0C(list));
                        break;
                    }
                    it = list.iterator();
                    iA04 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            if (csz.areEqual(((Qm2) it.next()).A00(), str)) {
                                if (iA04 < 0) {
                                    break;
                                } else {
                                    break;
                                }
                            }
                            iA04++;
                        }
                        iA04 = 1Zw.A04(c2503LdE.A00, 0, 18k.A0C(list));
                        break;
                    }
                }
            }
            Qm2 qm2 = (Qm2) QJb.A13(statusViewerViewModel.A0A, iA04);
            if (qm2 != null) {
                String str3 = statusViewerViewModel.A08.A02;
                boolean z = false;
                if (str3 != null && (listA01 = A01(statusViewerViewModel.A01)) != null && (!(listA01 instanceof Collection) || !listA01.isEmpty())) {
                    Iterator it3 = listA01.iterator();
                    while (it3.hasNext()) {
                        if (str3.equals(((Qm2) it3.next()).A00())) {
                            z = true;
                            break;
                        }
                    }
                }
                C2503LdE c2503LdE2 = statusViewerViewModel.A08;
                if (c2503LdE2.A01 != null || c2503LdE2.A02 == null || z) {
                    statusViewerViewModel.A08 = new C2503LdE(qm2.A02, iA04, null);
                }
                String str4 = qm2.A02;
                String strA00 = qm2.A00();
                8iS r0 = strA00 != null ? (8iS) statusViewerViewModel.A0B.get(strA00) : null;
                csz.A0o(str4);
                C2426Lbn c2426Lbn = new C2426Lbn();
                c2426Lbn.A02 = c2447LcE;
                c2426Lbn.A03 = str4;
                c2426Lbn.A01 = qm2;
                c2426Lbn.A00 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Yoq yoq = statusViewerViewModel.A0N;
                55j r1 = statusViewerViewModel.A01;
                if (r1 instanceof 5wn) {
                    C2548LeW c2548LeW = new C2548LeW();
                    c2548LeW.A00 = c2426Lbn;
                    obj = c2548LeW;
                } else if (r1 instanceof 5h8) {
                    C2547LeV c2547LeV = new C2547LeV();
                    c2547LeV.A00 = c2426Lbn;
                    obj = c2547LeV;
                } else {
                    if (!(r1 instanceof Qt3)) {
                        throw 18k.A1A();
                    }
                    C2546LeU c2546LeU = new C2546LeU();
                    c2546LeU.A00 = c2426Lbn;
                    obj = c2546LeU;
                }
                AbstractC1602L6v.A1P(yoq, obj);
            }
        }
    }

    public static final void A03(StatusViewerViewModel statusViewerViewModel, Throwable th) {
        if (statusViewerViewModel.A0D) {
            return;
        }
        statusViewerViewModel.A0D = true;
        try {
            0I6 r0 = AbstractC1602L6v.A0W(statusViewerViewModel.A0F).A01("status_carousel_fetch_failed", "StatusViewerViewModel", (String) null, "Fetching the owner's statuses failed; the viewer shows only the launch status");
            if (r0 != null) {
                r0.Ffh(th);
                r0.report();
            }
        } catch (Throwable th2) {
            04M.A00(th2);
        }
    }

    public static final void A04(StatusViewerViewModel statusViewerViewModel, List list) {
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA00 = ((Qm2) it.next()).A00();
            if (strA00 != null) {
                arrayListA0z.add(strA00);
            }
        }
        List listA1K = QJb.A1K(arrayListA0z);
        ArrayList arrayListA0z2 = 001.A0z();
        for (Object obj : listA1K) {
            if (!statusViewerViewModel.A0L.contains(obj) && !statusViewerViewModel.A0M.contains(obj)) {
                arrayListA0z2.add(obj);
            }
        }
        if (arrayListA0z2.isEmpty()) {
            return;
        }
        statusViewerViewModel.A0M.addAll(arrayListA0z2);
        1G9.A07(new NIC(arrayListA0z2, statusViewerViewModel, (5Bx) null, 33), ViewModelKt.getViewModelScope(statusViewerViewModel));
    }

    public static final void A05(StatusViewerViewModel statusViewerViewModel, List list, boolean z) {
        String strA0h;
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Qm2 qm2 = (Qm2) it.next();
            String strA00 = qm2.A00();
            if (strA00 != null) {
                String str = qm2.A02;
                if (!strA00.equals(str) || (strA0h = 001.A0h(strA00, statusViewerViewModel.A0J)) == null) {
                    strA0h = str;
                }
                statusViewerViewModel.A0J.put(strA00, strA0h);
                if (!csz.areEqual(str, strA0h)) {
                    NoteWithUserInfo noteWithUserInfo = qm2.A00;
                    Integer num = qm2.A01;
                    18m.A1A(strA0h, noteWithUserInfo, num);
                    qm2 = new Qm2(noteWithUserInfo, num, strA0h);
                }
            }
            arrayListA02.add(qm2);
        }
        if (z) {
            Set setKeySet = statusViewerViewModel.A0J.keySet();
            LinkedHashSet linkedHashSetA18 = 4HW.A18();
            Iterator it2 = arrayListA02.iterator();
            while (it2.hasNext()) {
                String strA01 = ((Qm2) it2.next()).A00();
                if (strA01 != null) {
                    linkedHashSetA18.add(strA01);
                }
            }
            setKeySet.retainAll(linkedHashSetA18);
        }
        if (arrayListA02.equals(statusViewerViewModel.A0A)) {
            return;
        }
        statusViewerViewModel.A0A = arrayListA02;
        Map map = statusViewerViewModel.A0K;
        map.clear();
        LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(arrayListA02));
        for (Object obj : arrayListA02) {
            linkedHashMapA0m.put(((Qm2) obj).A02, obj);
        }
        map.putAll(linkedHashMapA0m);
        User user = statusViewerViewModel.A09;
        if (user != null) {
            List<Qm2> listA1M = QJb.A1M(arrayListA02);
            ArrayList arrayListA03 = 39B.A02(listA1M);
            for (Qm2 qm3 : listA1M) {
                FbUserSession fbUserSession = statusViewerViewModel.A00;
                if (fbUserSession == null) {
                    18k.A1I();
                } else {
                    csz.A0n(qm3);
                    String str2 = qm3.A02;
                    Note note = qm3.A00.A00;
                    C2518LdT c2518LdTA00 = C5196MjY.A00(fbUserSession, note, null);
                    Long l = note.A0E;
                    boolean z2 = note.A0U;
                    csz.A0n(str2);
                    C2451LcI c2451LcI = new C2451LcI();
                    c2451LcI.A02 = str2;
                    c2451LcI.A00 = c2518LdTA00;
                    c2451LcI.A01 = l;
                    c2451LcI.A03 = z2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA03.add(c2451LcI);
                }
            }
            C2447LcE c2447LcE = new C2447LcE();
            c2447LcE.A00 = user;
            c2447LcE.A01 = arrayListA03;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            statusViewerViewModel.A07 = c2447LcE;
            return;
        }
        csz.A0x("initialUser");
        throw 0S4.createAndThrow();
    }

    public final NoteWithUserInfo A06(String str) {
        NoteWithUserInfo noteWithUserInfo;
        csz.A0n(str);
        Qm2 qm2 = (Qm2) this.A0K.get(str);
        return (qm2 == null || (noteWithUserInfo = qm2.A00) == null) ? (NoteWithUserInfo) this.A0I.get(str) : noteWithUserInfo;
    }
}
