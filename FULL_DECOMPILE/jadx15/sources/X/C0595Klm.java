package X;

import android.text.style.ClickableSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Klm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0595Klm extends Vuw implements Function1 {
    public final /* synthetic */ 2Ae $childContext;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ PH8 $componentHelper;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ 2Bn $impressionTracker;
    public final /* synthetic */ boolean $isConnectedToInternet;
    public final /* synthetic */ AtomicBoolean $isShowingLoadingShimmer;
    public final /* synthetic */ 1IX $listItemBuilder;
    public final /* synthetic */ String $query;
    public final /* synthetic */ AtomicInteger $searchResultCount;
    public final /* synthetic */ OdE $searchSurface;
    public final /* synthetic */ String $threadFbId;
    public final /* synthetic */ ThreadSummary $threadSummary;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0595Klm(FbUserSession fbUserSession, 2Ae r3, OdE odE, 2Bn r5, ThreadSummary threadSummary, PH8 ph8, MigColorScheme migColorScheme, 1IX r9, String str, String str2, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, boolean z) {
        super(1);
        this.$childContext = r3;
        this.$fbUserSession = fbUserSession;
        this.$query = str;
        this.$threadSummary = threadSummary;
        this.$threadFbId = str2;
        this.$componentHelper = ph8;
        this.$colorScheme = migColorScheme;
        this.$isConnectedToInternet = z;
        this.$impressionTracker = r5;
        this.$listItemBuilder = r9;
        this.$searchSurface = odE;
        this.$searchResultCount = atomicInteger;
        this.$isShowingLoadingShimmer = atomicBoolean;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x0106 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x0242  */
    /* JADX WARN: Code duplicated, block: B:95:0x024f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0253 A[ADDED_TO_REGION] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        L3Y l3yCGF;
        PaginableList paginableListCGh;
        PaginableList paginableListWithMetadata;
        int size;
        2kY r6;
        Isv ong;
        String strA0i;
        1Jx r0;
        2kX r1;
        InterfaceC1353Kym interfaceC1353KymCPS;
        37K r15;
        String cachedNullableString;
        H6M h6m = (H6M) obj;
        csz.A0q(h6m, 0);
        2Ae r4 = this.$childContext;
        csz.A0p(r4);
        FbUserSession fbUserSession = this.$fbUserSession;
        String str = this.$query;
        ThreadSummary threadSummary = this.$threadSummary;
        String str2 = this.$threadFbId;
        PH8 ph8 = this.$componentHelper;
        MigColorScheme migColorScheme = this.$colorScheme;
        boolean z2 = this.$isConnectedToInternet;
        2Bn r2 = this.$impressionTracker;
        1IX r3 = this.$listItemBuilder;
        OdE odE = this.$searchSurface;
        AtomicInteger atomicInteger = this.$searchResultCount;
        AtomicBoolean atomicBoolean = this.$isShowingLoadingShimmer;
        Object obj2 = h6m.A03;
        InterfaceC1355Kyo interfaceC1355Kyo = obj2 instanceof InterfaceC1355Kyo ? (InterfaceC1355Kyo) obj2 : null;
        GqY gqY = h6m.A01;
        T2w t2w = h6m.A00;
        2CX r5 = new 2CX();
        csz.A0p(gqY);
        boolean z3 = false;
        if ((gqY == GqY.A04 || gqY == GqY.A01) && (interfaceC1355Kyo == null || interfaceC1355Kyo.CGF() == null)) {
            z = ((4pq) 195.A02(114691)).AlH(fbUserSession);
        }
        atomicBoolean.set(z);
        if (!z) {
            int iOrdinal = gqY.ordinal();
            if (iOrdinal == 1 || iOrdinal == 2) {
                if (interfaceC1355Kyo != null) {
                    l3yCGF = interfaceC1355Kyo.CGF();
                    if (l3yCGF != null) {
                        paginableListCGh = l3yCGF.CGh();
                        if (paginableListCGh != null) {
                            ImmutableList.Builder builder = ImmutableList.builder();
                            DPY dpyA0V = 18l.A0V(((RrW) paginableListCGh).list);
                            while (dpyA0V.hasNext()) {
                                QGy qGy = (QGy) dpyA0V.next();
                                if (qGy != null && (interfaceC1353KymCPS = qGy.CPS()) != null && (r15 = interfaceC1353KymCPS.APH()) != null && (cachedNullableString = r15.getCachedNullableString(-1690722221)) != null && cachedNullableString.length() != 0) {
                                    builder.add(qGy);
                                }
                            }
                            paginableListWithMetadata = PaginableList.withMetadata(builder.build(), paginableListCGh);
                            ImmutableList immutableList = ((RrW) paginableListWithMetadata).list;
                            size = immutableList != null ? immutableList.size() : 0;
                            int i = atomicInteger.get();
                            if (paginableListWithMetadata != null && i != size) {
                                atomicInteger.set(size);
                            }
                            if (l3yCGF == null && paginableListWithMetadata != null && size > 0) {
                                if ((((RrW) paginableListWithMetadata).hasNextPage || ((RrW) paginableListWithMetadata).isLoadingNext) && ((4pq) 195.A02(114691)).AlH(fbUserSession)) {
                                    z3 = true;
                                }
                                2kY r11 = 2kX.A00(r4);
                                InterfaceC1354Kyn interfaceC1354KynCus = l3yCGF.Cus();
                                if (interfaceC1354KynCus == null) {
                                    throw 001.A0P();
                                }
                                int count = interfaceC1354KynCus.getCount();
                                if (count >= 100) {
                                    ph8.A07.DRE();
                                    if (18k.A1Y(18k.A0X(ph8.A02, 0), 72341530032088113L)) {
                                        strA0i = 4HX.A0i(r4.A04(), 100, 2131886331);
                                    } else {
                                        strA0i = 4HX.A0i(r4.A04(), count, 2131886330);
                                    }
                                } else {
                                    strA0i = 4HX.A0i(r4.A04(), count, 2131886330);
                                }
                                csz.A0p(strA0i);
                                2Qm r7 = Fv7.A0s(r4, strA0i);
                                r7.A2R(PH8.A0H);
                                r7.A26();
                                r7.A2S(18m.A0H());
                                Fv5.A1K(r7, 2QH.A06);
                                Fv5.A1I(r7, 2QH.A05);
                                r7.A1m(strA0i);
                                r7.A1z(true);
                                r11.A05(ANR.A0V(r7));
                                r11.A07("MessageListSectionHeader");
                                r5.A00(r11);
                                Tnn tnn = new Tnn();
                                tnn.A06 = paginableListWithMetadata;
                                tnn.A0B = new 2LP((1PS) null, (Function0) null, new Q42(r4, r3, fbUserSession, r2, threadSummary, odE, ph8, str2, str, 1));
                                tnn.A09 = new 2LP((1PS) null, (Function0) null, HqP.A01(134));
                                tnn.A0F = t2w;
                                tnn.A00 = 10;
                                tnn.A02 = 7;
                                tnn.A0H = true;
                                if (z3) {
                                    Integer num = 0Rv.A01;
                                    Integer num2 = 0Rv.A0C;
                                    String string = ((1PS) r4).A0B.getString(2132024450);
                                    csz.A0n(string);
                                    r0 = new IzN(2Jv.A02(2Jv.A07(1Rt.A02, string)), num, num2).makeShallowCopy();
                                } else {
                                    r0 = null;
                                }
                                tnn.A07 = r0;
                                tnn.A0J = z3;
                                ((3DI) tnn).A07 = "MessageListContentKey";
                                1QV r8 = tnn.A0E;
                                if (r8 == null) {
                                    r8 = Tnn.A04(tnn, r4);
                                }
                                tnn.A0E = r8;
                                1QV r9 = tnn.A0C;
                                if (r9 == null) {
                                    r9 = Tnn.A00(tnn, r4);
                                }
                                tnn.A0C = r9;
                                1QV r10 = tnn.A0D;
                                if (r10 == null) {
                                    r10 = Tnn.A01(tnn, r4);
                                }
                                tnn.A0D = r10;
                                r5.A01(tnn);
                                if (gqY == GqY.A01) {
                                    2kY r12 = 2kX.A00(r4);
                                    r12.A07("MessageListPaginationSpinnerKey");
                                    GFy gFyA04 = GcO.A04(r4);
                                    gFyA04.A25(fbUserSession);
                                    gFyA04.A26(migColorScheme);
                                    r12.A05(gFyA04.A23());
                                    r1 = r12.A03();
                                } else {
                                    r1 = null;
                                }
                                r5.A01(r1);
                            } else if (gqY == GqY.A03 && z2 && paginableListCGh != null) {
                                r6 = 2kX.A00(r4);
                                ong = new ONG((ClickableSpan) null, fbUserSession, (2Sh) null, (5K4) null, (K5e) null, Ped.A00, (Q5b) null, (Q5c) null, migColorScheme, (Integer) null, str, false, true);
                            }
                        }
                        int i2 = atomicInteger.get();
                        if (paginableListWithMetadata != null) {
                            atomicInteger.set(size);
                        }
                        if (l3yCGF == null) {
                            if (gqY == GqY.A03) {
                                r6 = 2kX.A00(r4);
                                ong = new ONG((ClickableSpan) null, fbUserSession, (2Sh) null, (5K4) null, (K5e) null, Ped.A00, (Q5b) null, (Q5c) null, migColorScheme, (Integer) null, str, false, true);
                            }
                        } else if (gqY == GqY.A03) {
                            r6 = 2kX.A00(r4);
                            ong = new ONG((ClickableSpan) null, fbUserSession, (2Sh) null, (5K4) null, (K5e) null, Ped.A00, (Q5b) null, (Q5c) null, migColorScheme, (Integer) null, str, false, true);
                        }
                    }
                    paginableListWithMetadata = null;
                    int i3 = atomicInteger.get();
                    if (paginableListWithMetadata != null) {
                        atomicInteger.set(size);
                    }
                    if (l3yCGF == null) {
                        if (gqY == GqY.A03) {
                            r6 = 2kX.A00(r4);
                            ong = new ONG((ClickableSpan) null, fbUserSession, (2Sh) null, (5K4) null, (K5e) null, Ped.A00, (Q5b) null, (Q5c) null, migColorScheme, (Integer) null, str, false, true);
                        }
                    } else if (gqY == GqY.A03) {
                        r6 = 2kX.A00(r4);
                        ong = new ONG((ClickableSpan) null, fbUserSession, (2Sh) null, (5K4) null, (K5e) null, Ped.A00, (Q5b) null, (Q5c) null, migColorScheme, (Integer) null, str, false, true);
                    }
                } else {
                    l3yCGF = null;
                }
                paginableListCGh = null;
                paginableListWithMetadata = null;
                int i4 = atomicInteger.get();
                if (paginableListWithMetadata != null) {
                    atomicInteger.set(size);
                }
                if (l3yCGF == null) {
                    if (gqY == GqY.A03) {
                        r6 = 2kX.A00(r4);
                        ong = new ONG((ClickableSpan) null, fbUserSession, (2Sh) null, (5K4) null, (K5e) null, Ped.A00, (Q5b) null, (Q5c) null, migColorScheme, (Integer) null, str, false, true);
                    }
                } else if (gqY == GqY.A03) {
                    r6 = 2kX.A00(r4);
                    ong = new ONG((ClickableSpan) null, fbUserSession, (2Sh) null, (5K4) null, (K5e) null, Ped.A00, (Q5b) null, (Q5c) null, migColorScheme, (Integer) null, str, false, true);
                }
            }
            return r5.A00;
        }
        r6 = 2kX.A00(r4);
        r6.A07("MessageListLoadingShimmerKey");
        csz.A0q(migColorScheme, 0);
        ong = new Isv();
        ong.A00 = migColorScheme;
        ong.A01 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r6.A05(ong);
        r5.A00(r6);
        return r5.A00;
    }
}
