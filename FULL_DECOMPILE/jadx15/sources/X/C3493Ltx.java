package X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.status.common.bubble.color.StatusColorPalette;
import com.facebook.presence.status.data.model.StatusAudioAssetStatus;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ltx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3493Ltx extends 1NX {
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final Note A02;
    public final GDF A03;
    public final C5326MmW A04;
    public final User A05;
    public final Function0 A06;
    public final Function0 A07;
    public final Function1 A08;
    public final Function1 A09;
    public final fum A0A;
    public final boolean A0B;
    public final MontageBucketPreview A0C;
    public final MontageBucketPreview A0D;
    public final String A0E;
    public final List A0F;
    public final Function0 A0G;
    public final Function0 A0H;
    public final Function0 A0I;
    public final Function0 A0J;
    public final Function0 A0K;
    public final Function0 A0L;
    public final Function0 A0M;
    public final Function1 A0N;
    public final Fuk A0O;
    public final boolean A0P;
    public final boolean A0Q;

    public C3493Ltx(FbUserSession fbUserSession, MontageBucketPreview montageBucketPreview, MontageBucketPreview montageBucketPreview2, MigColorScheme migColorScheme, Note note, GDF gdf, C5326MmW c5326MmW, User user, String str, List list, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, Function1 function9, Function1 function10, Function1 function11, fum fumVar, Fuk fuk, boolean z, boolean z2, boolean z3) {
        this.A00 = fbUserSession;
        this.A01 = migColorScheme;
        this.A05 = user;
        this.A02 = note;
        this.A0F = list;
        this.A03 = gdf;
        this.A0O = fuk;
        this.A0D = montageBucketPreview;
        this.A0G = function0;
        this.A0H = function1;
        this.A0K = function2;
        this.A0A = fumVar;
        this.A09 = function9;
        this.A0P = z;
        this.A0L = function3;
        this.A0N = function10;
        this.A0Q = z2;
        this.A0C = montageBucketPreview2;
        this.A0I = function4;
        this.A08 = function11;
        this.A07 = function5;
        this.A06 = function6;
        this.A0B = z3;
        this.A04 = c5326MmW;
        this.A0E = str;
        this.A0M = function7;
        this.A0J = function8;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0306  */
    /* JADX WARN: Code duplicated, block: B:103:0x03ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:105:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:112:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0266 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00db  */
    /* JADX WARN: Code duplicated, block: B:51:0x0150  */
    /* JADX WARN: Code duplicated, block: B:53:0x0154  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x0240  */
    /* JADX WARN: Code duplicated, block: B:74:0x024c  */
    /* JADX WARN: Code duplicated, block: B:78:0x025c  */
    /* JADX WARN: Code duplicated, block: B:81:0x027b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0281  */
    /* JADX WARN: Code duplicated, block: B:86:0x028f A[LOOP:1: B:84:0x0289->B:86:0x028f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x02a1 A[LOOP:2: B:88:0x029b->B:90:0x02a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:94:0x02db  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x02e3  */
    public 1Jx render(2Gk r84) {
        boolean z;
        C2426Lbn c2426LbnBXI;
        Qm2 qm2;
        Note note;
        User user;
        C2447LcE c2447LcE;
        8iS r5;
        List list;
        String str;
        String str2;
        ArrayList arrayListA0z;
        MigColorScheme migColorScheme;
        FbUserSession fbUserSession;
        boolean z2;
        Function0 function0;
        ArrayList arrayListA0z2;
        Note note2;
        List list2;
        C3620Lw1 gbm;
        ArrayList arrayListA0z3;
        Iterator it;
        ArrayList arrayListA0z4;
        Iterator it2;
        boolean z3;
        QJa qJaA01;
        float fA00;
        Function0 function1;
        Integer num;
        Function0 function2;
        List list3;
        Iterator it3;
        StatusElementModel statusElementModelA0X;
        StatusAudioAssetStatus statusAudioAssetStatus;
        StatusAudioAssetStatus statusAudioAssetStatus2;
        Integer num2;
        String str3;
        NoteWithUserInfo noteWithUserInfo;
        NoteWithUserInfo noteWithUserInfo2;
        csz.A0q(r84, 0);
        r84.A09(554401722, 0);
        try {
            NSN nsn = (NSN) 4a9.A01(r84, this.A0O);
            r84.A07();
            r84.A09(554401723, 0);
            java.util.Map map = (java.util.Map) 4a9.A01(r84, AbstractC4592MVr.A01);
            r84.A07();
            if (nsn != null) {
                z = true;
                c2426LbnBXI = nsn.BXI();
                if (c2426LbnBXI != null) {
                    qm2 = c2426LbnBXI.A01;
                    if (qm2 == null || (noteWithUserInfo2 = qm2.A00) == null || (note = noteWithUserInfo2.A00) == null) {
                    }
                    if (qm2 != null || (noteWithUserInfo = qm2.A00) == null || (user = noteWithUserInfo.A01) == null) {
                        user = this.A05;
                    }
                    if (c2426LbnBXI != null) {
                        c2447LcE = c2426LbnBXI.A02;
                        r5 = c2426LbnBXI.A00;
                    } else {
                        c2447LcE = null;
                        r5 = null;
                    }
                    if (z) {
                        if (r5 != null) {
                            list = r5.A02;
                            str3 = r5.A00;
                            str2 = str3;
                            if (str3 == null) {
                                str = r5.A01;
                            }
                        } else {
                            list = null;
                            str2 = null;
                        }
                        r84.A09(554401724, 0);
                        C1664L9f.A04(r84, qm2, this, new Object[]{qm2}, 26);
                        20X r20 = Fv3.A0R(r84);
                        1Rt r6 = 20Y.A0c(r20, false);
                        Float fValueOf = Float.valueOf(1.0f);
                        1Rt r73 = 2QR.A07(2QL.A0Q(r6, (1S9) null, fValueOf, (Float) null, (Float) null), L8W.A03(this, 148), 0.0f, 0.0f);
                        arrayListA0z = 001.A0z();
                        migColorScheme = this.A01;
                        fbUserSession = this.A00;
                        Long l = note.A0E;
                        MontageBucketPreview montageBucketPreview = this.A0D;
                        Function0 function3 = this.A0G;
                        if (z) {
                            Yoq yoq = MVD.A00;
                            if (qm2 != null || qm2.A00() == null || (num2 = qm2.A01) == 0Rv.A0C) {
                                z2 = false;
                            } else {
                                z2 = true;
                                if (num2 == 0Rv.A0N) {
                                    z2 = false;
                                }
                            }
                        } else {
                            z2 = true;
                        }
                        function0 = this.A0L;
                        Function1 function4 = this.A0N;
                        boolean z4 = this.A0Q;
                        MontageBucketPreview montageBucketPreview2 = this.A0C;
                        L8W l8wA03 = L8W.A03(this, 149);
                        18m.A0r(1, migColorScheme, user, fbUserSession);
                        csz.A0i(function3);
                        C3630LwC c3630LwC = new C3630LwC();
                        c3630LwC.A03 = migColorScheme;
                        c3630LwC.A04 = user;
                        c3630LwC.A00 = fbUserSession;
                        c3630LwC.A05 = l;
                        c3630LwC.A02 = montageBucketPreview;
                        c3630LwC.A09 = function3;
                        c3630LwC.A0G = z2;
                        c3630LwC.A0B = null;
                        c3630LwC.A0C = function0;
                        c3630LwC.A0E = function4;
                        c3630LwC.A0A = null;
                        c3630LwC.A0F = false;
                        c3630LwC.A07 = null;
                        c3630LwC.A08 = null;
                        c3630LwC.A06 = null;
                        c3630LwC.A0H = false;
                        c3630LwC.A01 = montageBucketPreview2;
                        c3630LwC.A0I = z4;
                        c3630LwC.A0D = l8wA03;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3630LwC);
                        1Rt r63 = 2QL.A0Q(r20, (1S9) null, fValueOf, (Float) null, (Float) null);
                        2JS r67 = 2JS.A04;
                        arrayListA0z2 = 001.A0z();
                        if (c2447LcE != null) {
                            String str4 = c2426LbnBXI.A03;
                            L8W l8wA04 = function0 != null ? L8W.A03(function0, 150) : null;
                            boolean z5 = this.A0B;
                            boolean z6 = this.A0P;
                            C5326MmW c5326MmW = this.A04;
                            L7H l7hA02 = L7H.A02(this, 38);
                            L7H l7hA03 = L7H.A02(this, 39);
                            L8W l8wA05 = L8W.A03(this, 151);
                            L7B l7bA06 = L7B.A06(99);
                            C3170Lok c3170Lok = new C3170Lok();
                            c3170Lok.A01 = fbUserSession;
                            c3170Lok.A04 = c2447LcE;
                            c3170Lok.A02 = migColorScheme;
                            c3170Lok.A05 = str4;
                            c3170Lok.A0C = l7hA02;
                            c3170Lok.A0A = l7hA03;
                            c3170Lok.A0B = null;
                            c3170Lok.A08 = l8wA04;
                            c3170Lok.A09 = l8wA05;
                            c3170Lok.A0D = z5;
                            c3170Lok.A00 = 1.0f;
                            c3170Lok.A0E = z6;
                            c3170Lok.A03 = c5326MmW;
                            c3170Lok.A06 = null;
                            c3170Lok.A07 = l7bA06;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z2.add(c3170Lok);
                        } else {
                            note2 = this.A02;
                            list2 = note2.A0R;
                            if (list2 != null) {
                                arrayListA0z3 = 001.A0z();
                                it = list2.iterator();
                                while (it.hasNext()) {
                                    AbstractC1604L6x.A1X(arrayListA0z3, it);
                                }
                                arrayListA0z4 = 001.A0z();
                                it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    7Bt.A1U(arrayListA0z4, it2);
                                }
                                if (list2.isEmpty()) {
                                    gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, note2, (NotePromptResponse) null, this.A03, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, true, false, true, false);
                                } else {
                                    z3 = note2.A0W;
                                    qJaA01 = note2.A0Q;
                                    if (z3) {
                                        if (qJaA01 == null) {
                                            qJaA01 = QJa.A00;
                                        }
                                    } else if (qJaA01 == null) {
                                        qJaA01 = StatusColorPalette.A01(fbUserSession, (aaE) null, arrayListA0z4, arrayListA0z3, false);
                                    }
                                    Context context = r84.A0D.A0B;
                                    fA00 = ((((7Bs.A0D(context).heightPixels / 18m.A00(context)) * 0.6f) - 24.0f) - 52.0f) - 102.0f;
                                    if (fA00 < 0.0f) {
                                        fA00 = 0.0f;
                                    }
                                    C2518LdT c2518LdT = new C2518LdT(null, null, null, Float.valueOf(fA00), Long.valueOf(note2.A05), arrayListA0z3, arrayListA0z4, qJaA01, 50, false, true, false, false, false, false, false, true, false);
                                    boolean z7 = this.A0B;
                                    User user2 = this.A05;
                                    Function1 function5 = this.A08;
                                    Function0 function6 = this.A06;
                                    C5326MmW c5326MmW2 = this.A04;
                                    4NT r34 = 4NS.A0N();
                                    gbm = new C3620Lw1(fbUserSession, migColorScheme, c2518LdT, c5326MmW2, user2, null, null, r34, r34, L7B.A06(37), L7B.A06(38), null, null, null, null, function6, null, null, L82.A01(14), L82.A01(15), function5, null, null, null, NPT.A01(20), NPT.A01(21), null, null, null, null, 1.0f, true, z7, true, false, false);
                                }
                            } else {
                                gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, note2, (NotePromptResponse) null, this.A03, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, true, false, true, false);
                            }
                            arrayListA0z2.add(gbm);
                        }
                        arrayListA0z.add(new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, r67, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                        function1 = this.A0M;
                        if (function1 != null && (function2 = this.A0J) != null) {
                            list3 = note.A0R;
                            csz.A0q(map, 1);
                            if (list3 != null && (!(list3 instanceof Collection) || !list3.isEmpty())) {
                                it3 = list3.iterator();
                                while (it3.hasNext()) {
                                    statusElementModelA0X = AbstractC1600L6t.A0X(it3);
                                    if (statusElementModelA0X instanceof StatusElementModel$StatusAudioElementModel) {
                                        StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = (StatusElementModel$StatusAudioElementModel) statusElementModelA0X;
                                        statusAudioAssetStatus = statusElementModel$StatusAudioElementModel.A00;
                                        statusAudioAssetStatus2 = StatusAudioAssetStatus.FAILED;
                                        if (statusAudioAssetStatus != statusAudioAssetStatus2 || map.get(statusElementModel$StatusAudioElementModel.A02) == statusAudioAssetStatus2) {
                                            csz.A0q(function1, 0);
                                            C2681Lgr c2681Lgr = new C2681Lgr();
                                            c2681Lgr.A01 = function1;
                                            c2681Lgr.A00 = function2;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA0z.add(c2681Lgr);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        GDF gdf = this.A03;
                        Long lValueOf = Long.valueOf(note.A04);
                        Function0 function7 = this.A0I;
                        Function0 function8 = this.A0H;
                        Function0 function9 = this.A0K;
                        if (qm2 != null) {
                            num = qm2.A01;
                        } else {
                            num = null;
                        }
                        csz.A0f(gdf);
                        csz.A0k(function8);
                        csz.A0l(function9);
                        C3567LvA c3567LvA = new C3567LvA();
                        c3567LvA.A00 = fbUserSession;
                        c3567LvA.A06 = list;
                        c3567LvA.A02 = gdf;
                        c3567LvA.A01 = note;
                        c3567LvA.A04 = lValueOf;
                        c3567LvA.A08 = function7;
                        c3567LvA.A07 = function8;
                        c3567LvA.A09 = function9;
                        c3567LvA.A0A = z;
                        c3567LvA.A05 = str2;
                        c3567LvA.A03 = num;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3567LvA);
                        return new 2IP(r73, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    list = this.A0F;
                    str = this.A0E;
                    str2 = str;
                    r84.A09(554401724, 0);
                    C1664L9f.A04(r84, qm2, this, new Object[]{qm2}, 26);
                    20X r21 = Fv3.A0R(r84);
                    1Rt r7 = 20Y.A0c(r21, false);
                    Float fValueOf2 = Float.valueOf(1.0f);
                    1Rt r74 = 2QR.A07(2QL.A0Q(r7, (1S9) null, fValueOf2, (Float) null, (Float) null), L8W.A03(this, 148), 0.0f, 0.0f);
                    arrayListA0z = 001.A0z();
                    migColorScheme = this.A01;
                    fbUserSession = this.A00;
                    Long l2 = note.A0E;
                    MontageBucketPreview montageBucketPreview3 = this.A0D;
                    Function0 function10 = this.A0G;
                    if (z) {
                        Yoq yoq2 = MVD.A00;
                        if (qm2 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = true;
                    }
                    function0 = this.A0L;
                    Function1 function11 = this.A0N;
                    boolean z8 = this.A0Q;
                    MontageBucketPreview montageBucketPreview4 = this.A0C;
                    L8W l8wA06 = L8W.A03(this, 149);
                    18m.A0r(1, migColorScheme, user, fbUserSession);
                    csz.A0i(function10);
                    C3630LwC c3630LwC2 = new C3630LwC();
                    c3630LwC2.A03 = migColorScheme;
                    c3630LwC2.A04 = user;
                    c3630LwC2.A00 = fbUserSession;
                    c3630LwC2.A05 = l2;
                    c3630LwC2.A02 = montageBucketPreview3;
                    c3630LwC2.A09 = function10;
                    c3630LwC2.A0G = z2;
                    c3630LwC2.A0B = null;
                    c3630LwC2.A0C = function0;
                    c3630LwC2.A0E = function11;
                    c3630LwC2.A0A = null;
                    c3630LwC2.A0F = false;
                    c3630LwC2.A07 = null;
                    c3630LwC2.A08 = null;
                    c3630LwC2.A06 = null;
                    c3630LwC2.A0H = false;
                    c3630LwC2.A01 = montageBucketPreview4;
                    c3630LwC2.A0I = z8;
                    c3630LwC2.A0D = l8wA06;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3630LwC2);
                    1Rt r64 = 2QL.A0Q(r21, (1S9) null, fValueOf2, (Float) null, (Float) null);
                    2JS r68 = 2JS.A04;
                    arrayListA0z2 = 001.A0z();
                    if (c2447LcE != null) {
                        String str5 = c2426LbnBXI.A03;
                        if (function0 != null) {
                        }
                        boolean z9 = this.A0B;
                        boolean z10 = this.A0P;
                        C5326MmW c5326MmW3 = this.A04;
                        L7H l7hA04 = L7H.A02(this, 38);
                        L7H l7hA05 = L7H.A02(this, 39);
                        L8W l8wA07 = L8W.A03(this, 151);
                        L7B l7bA07 = L7B.A06(99);
                        C3170Lok c3170Lok2 = new C3170Lok();
                        c3170Lok2.A01 = fbUserSession;
                        c3170Lok2.A04 = c2447LcE;
                        c3170Lok2.A02 = migColorScheme;
                        c3170Lok2.A05 = str5;
                        c3170Lok2.A0C = l7hA04;
                        c3170Lok2.A0A = l7hA05;
                        c3170Lok2.A0B = null;
                        c3170Lok2.A08 = l8wA04;
                        c3170Lok2.A09 = l8wA07;
                        c3170Lok2.A0D = z9;
                        c3170Lok2.A00 = 1.0f;
                        c3170Lok2.A0E = z10;
                        c3170Lok2.A03 = c5326MmW3;
                        c3170Lok2.A06 = null;
                        c3170Lok2.A07 = l7bA07;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z2.add(c3170Lok2);
                    } else {
                        note2 = this.A02;
                        list2 = note2.A0R;
                        if (list2 != null) {
                            arrayListA0z3 = 001.A0z();
                            it = list2.iterator();
                            while (it.hasNext()) {
                                AbstractC1604L6x.A1X(arrayListA0z3, it);
                            }
                            arrayListA0z4 = 001.A0z();
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                7Bt.A1U(arrayListA0z4, it2);
                            }
                            if (list2.isEmpty()) {
                                z3 = note2.A0W;
                                qJaA01 = note2.A0Q;
                                if (z3) {
                                    if (qJaA01 == null) {
                                        qJaA01 = QJa.A00;
                                    }
                                } else if (qJaA01 == null) {
                                    qJaA01 = StatusColorPalette.A01(fbUserSession, (aaE) null, arrayListA0z4, arrayListA0z3, false);
                                }
                                Context context2 = r84.A0D.A0B;
                                fA00 = ((((7Bs.A0D(context2).heightPixels / 18m.A00(context2)) * 0.6f) - 24.0f) - 52.0f) - 102.0f;
                                if (fA00 < 0.0f) {
                                    fA00 = 0.0f;
                                }
                                C2518LdT c2518LdT2 = new C2518LdT(null, null, null, Float.valueOf(fA00), Long.valueOf(note2.A05), arrayListA0z3, arrayListA0z4, qJaA01, 50, false, true, false, false, false, false, false, true, false);
                                boolean z11 = this.A0B;
                                User user3 = this.A05;
                                Function1 function12 = this.A08;
                                Function0 function13 = this.A06;
                                C5326MmW c5326MmW4 = this.A04;
                                4NT r35 = 4NS.A0N();
                                gbm = new C3620Lw1(fbUserSession, migColorScheme, c2518LdT2, c5326MmW4, user3, null, null, r35, r35, L7B.A06(37), L7B.A06(38), null, null, null, null, function13, null, null, L82.A01(14), L82.A01(15), function12, null, null, null, NPT.A01(20), NPT.A01(21), null, null, null, null, 1.0f, true, z11, true, false, false);
                            } else {
                                gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, note2, (NotePromptResponse) null, this.A03, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, true, false, true, false);
                            }
                        } else {
                            gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, note2, (NotePromptResponse) null, this.A03, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, true, false, true, false);
                        }
                        arrayListA0z2.add(gbm);
                    }
                    arrayListA0z.add(new 2IP(r64, (1S9) null, (1S9) null, (2JS) null, r68, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    function1 = this.A0M;
                    if (function1 != null) {
                        list3 = note.A0R;
                        csz.A0q(map, 1);
                        if (list3 != null) {
                            it3 = list3.iterator();
                            while (it3.hasNext()) {
                                statusElementModelA0X = AbstractC1600L6t.A0X(it3);
                                if (statusElementModelA0X instanceof StatusElementModel$StatusAudioElementModel) {
                                    StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel2 = (StatusElementModel$StatusAudioElementModel) statusElementModelA0X;
                                    statusAudioAssetStatus = statusElementModel$StatusAudioElementModel2.A00;
                                    statusAudioAssetStatus2 = StatusAudioAssetStatus.FAILED;
                                    if (statusAudioAssetStatus != statusAudioAssetStatus2) {
                                    }
                                    csz.A0q(function1, 0);
                                    C2681Lgr c2681Lgr2 = new C2681Lgr();
                                    c2681Lgr2.A01 = function1;
                                    c2681Lgr2.A00 = function2;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c2681Lgr2);
                                    break;
                                }
                            }
                        }
                    }
                    GDF gdf2 = this.A03;
                    Long lValueOf2 = Long.valueOf(note.A04);
                    Function0 function14 = this.A0I;
                    Function0 function15 = this.A0H;
                    Function0 function16 = this.A0K;
                    if (qm2 != null) {
                        num = qm2.A01;
                    } else {
                        num = null;
                    }
                    csz.A0f(gdf2);
                    csz.A0k(function15);
                    csz.A0l(function16);
                    C3567LvA c3567LvA2 = new C3567LvA();
                    c3567LvA2.A00 = fbUserSession;
                    c3567LvA2.A06 = list;
                    c3567LvA2.A02 = gdf2;
                    c3567LvA2.A01 = note;
                    c3567LvA2.A04 = lValueOf2;
                    c3567LvA2.A08 = function14;
                    c3567LvA2.A07 = function15;
                    c3567LvA2.A09 = function16;
                    c3567LvA2.A0A = z;
                    c3567LvA2.A05 = str2;
                    c3567LvA2.A03 = num;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3567LvA2);
                    return new 2IP(r74, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                note = this.A02;
                if (qm2 != null) {
                    user = this.A05;
                } else {
                    user = this.A05;
                }
                if (c2426LbnBXI != null) {
                    c2447LcE = c2426LbnBXI.A02;
                    r5 = c2426LbnBXI.A00;
                } else {
                    c2447LcE = null;
                    r5 = null;
                }
                if (z) {
                    if (r5 != null) {
                        list = r5.A02;
                        str3 = r5.A00;
                        str2 = str3;
                        if (str3 == null) {
                            str = r5.A01;
                        }
                    } else {
                        list = null;
                        str2 = null;
                    }
                    r84.A09(554401724, 0);
                    C1664L9f.A04(r84, qm2, this, new Object[]{qm2}, 26);
                    20X r22 = Fv3.A0R(r84);
                    1Rt r8 = 20Y.A0c(r22, false);
                    Float fValueOf3 = Float.valueOf(1.0f);
                    1Rt r75 = 2QR.A07(2QL.A0Q(r8, (1S9) null, fValueOf3, (Float) null, (Float) null), L8W.A03(this, 148), 0.0f, 0.0f);
                    arrayListA0z = 001.A0z();
                    migColorScheme = this.A01;
                    fbUserSession = this.A00;
                    Long l3 = note.A0E;
                    MontageBucketPreview montageBucketPreview5 = this.A0D;
                    Function0 function17 = this.A0G;
                    if (z) {
                        Yoq yoq3 = MVD.A00;
                        if (qm2 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = true;
                    }
                    function0 = this.A0L;
                    Function1 function18 = this.A0N;
                    boolean z12 = this.A0Q;
                    MontageBucketPreview montageBucketPreview6 = this.A0C;
                    L8W l8wA08 = L8W.A03(this, 149);
                    18m.A0r(1, migColorScheme, user, fbUserSession);
                    csz.A0i(function17);
                    C3630LwC c3630LwC3 = new C3630LwC();
                    c3630LwC3.A03 = migColorScheme;
                    c3630LwC3.A04 = user;
                    c3630LwC3.A00 = fbUserSession;
                    c3630LwC3.A05 = l3;
                    c3630LwC3.A02 = montageBucketPreview5;
                    c3630LwC3.A09 = function17;
                    c3630LwC3.A0G = z2;
                    c3630LwC3.A0B = null;
                    c3630LwC3.A0C = function0;
                    c3630LwC3.A0E = function18;
                    c3630LwC3.A0A = null;
                    c3630LwC3.A0F = false;
                    c3630LwC3.A07 = null;
                    c3630LwC3.A08 = null;
                    c3630LwC3.A06 = null;
                    c3630LwC3.A0H = false;
                    c3630LwC3.A01 = montageBucketPreview6;
                    c3630LwC3.A0I = z12;
                    c3630LwC3.A0D = l8wA08;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3630LwC3);
                    1Rt r65 = 2QL.A0Q(r22, (1S9) null, fValueOf3, (Float) null, (Float) null);
                    2JS r69 = 2JS.A04;
                    arrayListA0z2 = 001.A0z();
                    if (c2447LcE != null) {
                        String str6 = c2426LbnBXI.A03;
                        if (function0 != null) {
                        }
                        boolean z13 = this.A0B;
                        boolean z14 = this.A0P;
                        C5326MmW c5326MmW5 = this.A04;
                        L7H l7hA06 = L7H.A02(this, 38);
                        L7H l7hA07 = L7H.A02(this, 39);
                        L8W l8wA09 = L8W.A03(this, 151);
                        L7B l7bA08 = L7B.A06(99);
                        C3170Lok c3170Lok3 = new C3170Lok();
                        c3170Lok3.A01 = fbUserSession;
                        c3170Lok3.A04 = c2447LcE;
                        c3170Lok3.A02 = migColorScheme;
                        c3170Lok3.A05 = str6;
                        c3170Lok3.A0C = l7hA06;
                        c3170Lok3.A0A = l7hA07;
                        c3170Lok3.A0B = null;
                        c3170Lok3.A08 = l8wA04;
                        c3170Lok3.A09 = l8wA09;
                        c3170Lok3.A0D = z13;
                        c3170Lok3.A00 = 1.0f;
                        c3170Lok3.A0E = z14;
                        c3170Lok3.A03 = c5326MmW5;
                        c3170Lok3.A06 = null;
                        c3170Lok3.A07 = l7bA08;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z2.add(c3170Lok3);
                    } else {
                        note2 = this.A02;
                        list2 = note2.A0R;
                        if (list2 != null) {
                            arrayListA0z3 = 001.A0z();
                            it = list2.iterator();
                            while (it.hasNext()) {
                                AbstractC1604L6x.A1X(arrayListA0z3, it);
                            }
                            arrayListA0z4 = 001.A0z();
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                7Bt.A1U(arrayListA0z4, it2);
                            }
                            if (list2.isEmpty()) {
                                z3 = note2.A0W;
                                qJaA01 = note2.A0Q;
                                if (z3) {
                                    if (qJaA01 == null) {
                                        qJaA01 = QJa.A00;
                                    }
                                } else if (qJaA01 == null) {
                                    qJaA01 = StatusColorPalette.A01(fbUserSession, (aaE) null, arrayListA0z4, arrayListA0z3, false);
                                }
                                Context context3 = r84.A0D.A0B;
                                fA00 = ((((7Bs.A0D(context3).heightPixels / 18m.A00(context3)) * 0.6f) - 24.0f) - 52.0f) - 102.0f;
                                if (fA00 < 0.0f) {
                                    fA00 = 0.0f;
                                }
                                C2518LdT c2518LdT3 = new C2518LdT(null, null, null, Float.valueOf(fA00), Long.valueOf(note2.A05), arrayListA0z3, arrayListA0z4, qJaA01, 50, false, true, false, false, false, false, false, true, false);
                                boolean z15 = this.A0B;
                                User user4 = this.A05;
                                Function1 function19 = this.A08;
                                Function0 function110 = this.A06;
                                C5326MmW c5326MmW6 = this.A04;
                                4NT r36 = 4NS.A0N();
                                gbm = new C3620Lw1(fbUserSession, migColorScheme, c2518LdT3, c5326MmW6, user4, null, null, r36, r36, L7B.A06(37), L7B.A06(38), null, null, null, null, function110, null, null, L82.A01(14), L82.A01(15), function19, null, null, null, NPT.A01(20), NPT.A01(21), null, null, null, null, 1.0f, true, z15, true, false, false);
                            } else {
                                gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, note2, (NotePromptResponse) null, this.A03, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, true, false, true, false);
                            }
                        } else {
                            gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, note2, (NotePromptResponse) null, this.A03, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, true, false, true, false);
                        }
                        arrayListA0z2.add(gbm);
                    }
                    arrayListA0z.add(new 2IP(r65, (1S9) null, (1S9) null, (2JS) null, r69, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    function1 = this.A0M;
                    if (function1 != null) {
                        list3 = note.A0R;
                        csz.A0q(map, 1);
                        if (list3 != null) {
                            it3 = list3.iterator();
                            while (it3.hasNext()) {
                                statusElementModelA0X = AbstractC1600L6t.A0X(it3);
                                if (statusElementModelA0X instanceof StatusElementModel$StatusAudioElementModel) {
                                    StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel3 = (StatusElementModel$StatusAudioElementModel) statusElementModelA0X;
                                    statusAudioAssetStatus = statusElementModel$StatusAudioElementModel3.A00;
                                    statusAudioAssetStatus2 = StatusAudioAssetStatus.FAILED;
                                    if (statusAudioAssetStatus != statusAudioAssetStatus2) {
                                    }
                                    csz.A0q(function1, 0);
                                    C2681Lgr c2681Lgr3 = new C2681Lgr();
                                    c2681Lgr3.A01 = function1;
                                    c2681Lgr3.A00 = function2;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z.add(c2681Lgr3);
                                    break;
                                }
                            }
                        }
                    }
                    GDF gdf3 = this.A03;
                    Long lValueOf3 = Long.valueOf(note.A04);
                    Function0 function111 = this.A0I;
                    Function0 function112 = this.A0H;
                    Function0 function113 = this.A0K;
                    if (qm2 != null) {
                        num = qm2.A01;
                    } else {
                        num = null;
                    }
                    csz.A0f(gdf3);
                    csz.A0k(function112);
                    csz.A0l(function113);
                    C3567LvA c3567LvA3 = new C3567LvA();
                    c3567LvA3.A00 = fbUserSession;
                    c3567LvA3.A06 = list;
                    c3567LvA3.A02 = gdf3;
                    c3567LvA3.A01 = note;
                    c3567LvA3.A04 = lValueOf3;
                    c3567LvA3.A08 = function111;
                    c3567LvA3.A07 = function112;
                    c3567LvA3.A09 = function113;
                    c3567LvA3.A0A = z;
                    c3567LvA3.A05 = str2;
                    c3567LvA3.A03 = num;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3567LvA3);
                    return new 2IP(r75, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                list = this.A0F;
                str = this.A0E;
                str2 = str;
                r84.A09(554401724, 0);
                C1664L9f.A04(r84, qm2, this, new Object[]{qm2}, 26);
                20X r23 = Fv3.A0R(r84);
                1Rt r9 = 20Y.A0c(r23, false);
                Float fValueOf4 = Float.valueOf(1.0f);
                1Rt r76 = 2QR.A07(2QL.A0Q(r9, (1S9) null, fValueOf4, (Float) null, (Float) null), L8W.A03(this, 148), 0.0f, 0.0f);
                arrayListA0z = 001.A0z();
                migColorScheme = this.A01;
                fbUserSession = this.A00;
                Long l4 = note.A0E;
                MontageBucketPreview montageBucketPreview7 = this.A0D;
                Function0 function114 = this.A0G;
                if (z) {
                    Yoq yoq4 = MVD.A00;
                    if (qm2 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = true;
                }
                function0 = this.A0L;
                Function1 function115 = this.A0N;
                boolean z16 = this.A0Q;
                MontageBucketPreview montageBucketPreview8 = this.A0C;
                L8W l8wA010 = L8W.A03(this, 149);
                18m.A0r(1, migColorScheme, user, fbUserSession);
                csz.A0i(function114);
                C3630LwC c3630LwC4 = new C3630LwC();
                c3630LwC4.A03 = migColorScheme;
                c3630LwC4.A04 = user;
                c3630LwC4.A00 = fbUserSession;
                c3630LwC4.A05 = l4;
                c3630LwC4.A02 = montageBucketPreview7;
                c3630LwC4.A09 = function114;
                c3630LwC4.A0G = z2;
                c3630LwC4.A0B = null;
                c3630LwC4.A0C = function0;
                c3630LwC4.A0E = function115;
                c3630LwC4.A0A = null;
                c3630LwC4.A0F = false;
                c3630LwC4.A07 = null;
                c3630LwC4.A08 = null;
                c3630LwC4.A06 = null;
                c3630LwC4.A0H = false;
                c3630LwC4.A01 = montageBucketPreview8;
                c3630LwC4.A0I = z16;
                c3630LwC4.A0D = l8wA010;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3630LwC4);
                1Rt r66 = 2QL.A0Q(r23, (1S9) null, fValueOf4, (Float) null, (Float) null);
                2JS r610 = 2JS.A04;
                arrayListA0z2 = 001.A0z();
                if (c2447LcE != null) {
                    String str7 = c2426LbnBXI.A03;
                    if (function0 != null) {
                    }
                    boolean z17 = this.A0B;
                    boolean z18 = this.A0P;
                    C5326MmW c5326MmW7 = this.A04;
                    L7H l7hA08 = L7H.A02(this, 38);
                    L7H l7hA09 = L7H.A02(this, 39);
                    L8W l8wA011 = L8W.A03(this, 151);
                    L7B l7bA09 = L7B.A06(99);
                    C3170Lok c3170Lok4 = new C3170Lok();
                    c3170Lok4.A01 = fbUserSession;
                    c3170Lok4.A04 = c2447LcE;
                    c3170Lok4.A02 = migColorScheme;
                    c3170Lok4.A05 = str7;
                    c3170Lok4.A0C = l7hA08;
                    c3170Lok4.A0A = l7hA09;
                    c3170Lok4.A0B = null;
                    c3170Lok4.A08 = l8wA04;
                    c3170Lok4.A09 = l8wA011;
                    c3170Lok4.A0D = z17;
                    c3170Lok4.A00 = 1.0f;
                    c3170Lok4.A0E = z18;
                    c3170Lok4.A03 = c5326MmW7;
                    c3170Lok4.A06 = null;
                    c3170Lok4.A07 = l7bA09;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c3170Lok4);
                } else {
                    note2 = this.A02;
                    list2 = note2.A0R;
                    if (list2 != null) {
                        arrayListA0z3 = 001.A0z();
                        it = list2.iterator();
                        while (it.hasNext()) {
                            AbstractC1604L6x.A1X(arrayListA0z3, it);
                        }
                        arrayListA0z4 = 001.A0z();
                        it2 = list2.iterator();
                        while (it2.hasNext()) {
                            7Bt.A1U(arrayListA0z4, it2);
                        }
                        if (list2.isEmpty()) {
                            z3 = note2.A0W;
                            qJaA01 = note2.A0Q;
                            if (z3) {
                                if (qJaA01 == null) {
                                    qJaA01 = QJa.A00;
                                }
                            } else if (qJaA01 == null) {
                                qJaA01 = StatusColorPalette.A01(fbUserSession, (aaE) null, arrayListA0z4, arrayListA0z3, false);
                            }
                            Context context4 = r84.A0D.A0B;
                            fA00 = ((((7Bs.A0D(context4).heightPixels / 18m.A00(context4)) * 0.6f) - 24.0f) - 52.0f) - 102.0f;
                            if (fA00 < 0.0f) {
                                fA00 = 0.0f;
                            }
                            C2518LdT c2518LdT4 = new C2518LdT(null, null, null, Float.valueOf(fA00), Long.valueOf(note2.A05), arrayListA0z3, arrayListA0z4, qJaA01, 50, false, true, false, false, false, false, false, true, false);
                            boolean z19 = this.A0B;
                            User user5 = this.A05;
                            Function1 function116 = this.A08;
                            Function0 function117 = this.A06;
                            C5326MmW c5326MmW8 = this.A04;
                            4NT r37 = 4NS.A0N();
                            gbm = new C3620Lw1(fbUserSession, migColorScheme, c2518LdT4, c5326MmW8, user5, null, null, r37, r37, L7B.A06(37), L7B.A06(38), null, null, null, null, function117, null, null, L82.A01(14), L82.A01(15), function116, null, null, null, NPT.A01(20), NPT.A01(21), null, null, null, null, 1.0f, true, z19, true, false, false);
                        } else {
                            gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, note2, (NotePromptResponse) null, this.A03, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, true, false, true, false);
                        }
                    } else {
                        gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, note2, (NotePromptResponse) null, this.A03, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, true, false, true, false);
                    }
                    arrayListA0z2.add(gbm);
                }
                arrayListA0z.add(new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, r610, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                function1 = this.A0M;
                if (function1 != null) {
                    list3 = note.A0R;
                    csz.A0q(map, 1);
                    if (list3 != null) {
                        it3 = list3.iterator();
                        while (it3.hasNext()) {
                            statusElementModelA0X = AbstractC1600L6t.A0X(it3);
                            if (statusElementModelA0X instanceof StatusElementModel$StatusAudioElementModel) {
                                StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel4 = (StatusElementModel$StatusAudioElementModel) statusElementModelA0X;
                                statusAudioAssetStatus = statusElementModel$StatusAudioElementModel4.A00;
                                statusAudioAssetStatus2 = StatusAudioAssetStatus.FAILED;
                                if (statusAudioAssetStatus != statusAudioAssetStatus2) {
                                }
                                csz.A0q(function1, 0);
                                C2681Lgr c2681Lgr4 = new C2681Lgr();
                                c2681Lgr4.A01 = function1;
                                c2681Lgr4.A00 = function2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c2681Lgr4);
                                break;
                            }
                        }
                    }
                }
                GDF gdf4 = this.A03;
                Long lValueOf4 = Long.valueOf(note.A04);
                Function0 function118 = this.A0I;
                Function0 function119 = this.A0H;
                Function0 function1110 = this.A0K;
                if (qm2 != null) {
                    num = qm2.A01;
                } else {
                    num = null;
                }
                csz.A0f(gdf4);
                csz.A0k(function119);
                csz.A0l(function1110);
                C3567LvA c3567LvA4 = new C3567LvA();
                c3567LvA4.A00 = fbUserSession;
                c3567LvA4.A06 = list;
                c3567LvA4.A02 = gdf4;
                c3567LvA4.A01 = note;
                c3567LvA4.A04 = lValueOf4;
                c3567LvA4.A08 = function118;
                c3567LvA4.A07 = function119;
                c3567LvA4.A09 = function1110;
                c3567LvA4.A0A = z;
                c3567LvA4.A05 = str2;
                c3567LvA4.A03 = num;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3567LvA4);
                return new 2IP(r76, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            z = false;
            c2426LbnBXI = null;
            qm2 = null;
            note = this.A02;
            if (qm2 != null) {
                user = this.A05;
            } else {
                user = this.A05;
            }
            if (c2426LbnBXI != null) {
                c2447LcE = c2426LbnBXI.A02;
                r5 = c2426LbnBXI.A00;
            } else {
                c2447LcE = null;
                r5 = null;
            }
            if (z) {
                if (r5 != null) {
                    list = r5.A02;
                    str3 = r5.A00;
                    str2 = str3;
                    if (str3 == null) {
                        str = r5.A01;
                    }
                } else {
                    list = null;
                    str2 = null;
                }
                r84.A09(554401724, 0);
                C1664L9f.A04(r84, qm2, this, new Object[]{qm2}, 26);
                20X r24 = Fv3.A0R(r84);
                1Rt r10 = 20Y.A0c(r24, false);
                Float fValueOf5 = Float.valueOf(1.0f);
                1Rt r77 = 2QR.A07(2QL.A0Q(r10, (1S9) null, fValueOf5, (Float) null, (Float) null), L8W.A03(this, 148), 0.0f, 0.0f);
                arrayListA0z = 001.A0z();
                migColorScheme = this.A01;
                fbUserSession = this.A00;
                Long l5 = note.A0E;
                MontageBucketPreview montageBucketPreview9 = this.A0D;
                Function0 function1111 = this.A0G;
                if (z) {
                    Yoq yoq5 = MVD.A00;
                    if (qm2 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = true;
                }
                function0 = this.A0L;
                Function1 function1112 = this.A0N;
                boolean z110 = this.A0Q;
                MontageBucketPreview montageBucketPreview10 = this.A0C;
                L8W l8wA012 = L8W.A03(this, 149);
                18m.A0r(1, migColorScheme, user, fbUserSession);
                csz.A0i(function1111);
                C3630LwC c3630LwC5 = new C3630LwC();
                c3630LwC5.A03 = migColorScheme;
                c3630LwC5.A04 = user;
                c3630LwC5.A00 = fbUserSession;
                c3630LwC5.A05 = l5;
                c3630LwC5.A02 = montageBucketPreview9;
                c3630LwC5.A09 = function1111;
                c3630LwC5.A0G = z2;
                c3630LwC5.A0B = null;
                c3630LwC5.A0C = function0;
                c3630LwC5.A0E = function1112;
                c3630LwC5.A0A = null;
                c3630LwC5.A0F = false;
                c3630LwC5.A07 = null;
                c3630LwC5.A08 = null;
                c3630LwC5.A06 = null;
                c3630LwC5.A0H = false;
                c3630LwC5.A01 = montageBucketPreview10;
                c3630LwC5.A0I = z110;
                c3630LwC5.A0D = l8wA012;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3630LwC5);
                1Rt r611 = 2QL.A0Q(r24, (1S9) null, fValueOf5, (Float) null, (Float) null);
                2JS r612 = 2JS.A04;
                arrayListA0z2 = 001.A0z();
                if (c2447LcE != null) {
                    String str8 = c2426LbnBXI.A03;
                    if (function0 != null) {
                    }
                    boolean z111 = this.A0B;
                    boolean z112 = this.A0P;
                    C5326MmW c5326MmW9 = this.A04;
                    L7H l7hA010 = L7H.A02(this, 38);
                    L7H l7hA011 = L7H.A02(this, 39);
                    L8W l8wA013 = L8W.A03(this, 151);
                    L7B l7bA010 = L7B.A06(99);
                    C3170Lok c3170Lok5 = new C3170Lok();
                    c3170Lok5.A01 = fbUserSession;
                    c3170Lok5.A04 = c2447LcE;
                    c3170Lok5.A02 = migColorScheme;
                    c3170Lok5.A05 = str8;
                    c3170Lok5.A0C = l7hA010;
                    c3170Lok5.A0A = l7hA011;
                    c3170Lok5.A0B = null;
                    c3170Lok5.A08 = l8wA04;
                    c3170Lok5.A09 = l8wA013;
                    c3170Lok5.A0D = z111;
                    c3170Lok5.A00 = 1.0f;
                    c3170Lok5.A0E = z112;
                    c3170Lok5.A03 = c5326MmW9;
                    c3170Lok5.A06 = null;
                    c3170Lok5.A07 = l7bA010;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c3170Lok5);
                } else {
                    note2 = this.A02;
                    list2 = note2.A0R;
                    if (list2 != null) {
                        arrayListA0z3 = 001.A0z();
                        it = list2.iterator();
                        while (it.hasNext()) {
                            AbstractC1604L6x.A1X(arrayListA0z3, it);
                        }
                        arrayListA0z4 = 001.A0z();
                        it2 = list2.iterator();
                        while (it2.hasNext()) {
                            7Bt.A1U(arrayListA0z4, it2);
                        }
                        if (list2.isEmpty()) {
                            z3 = note2.A0W;
                            qJaA01 = note2.A0Q;
                            if (z3) {
                                if (qJaA01 == null) {
                                    qJaA01 = QJa.A00;
                                }
                            } else if (qJaA01 == null) {
                                qJaA01 = StatusColorPalette.A01(fbUserSession, (aaE) null, arrayListA0z4, arrayListA0z3, false);
                            }
                            Context context5 = r84.A0D.A0B;
                            fA00 = ((((7Bs.A0D(context5).heightPixels / 18m.A00(context5)) * 0.6f) - 24.0f) - 52.0f) - 102.0f;
                            if (fA00 < 0.0f) {
                                fA00 = 0.0f;
                            }
                            C2518LdT c2518LdT5 = new C2518LdT(null, null, null, Float.valueOf(fA00), Long.valueOf(note2.A05), arrayListA0z3, arrayListA0z4, qJaA01, 50, false, true, false, false, false, false, false, true, false);
                            boolean z113 = this.A0B;
                            User user6 = this.A05;
                            Function1 function1113 = this.A08;
                            Function0 function1114 = this.A06;
                            C5326MmW c5326MmW10 = this.A04;
                            4NT r38 = 4NS.A0N();
                            gbm = new C3620Lw1(fbUserSession, migColorScheme, c2518LdT5, c5326MmW10, user6, null, null, r38, r38, L7B.A06(37), L7B.A06(38), null, null, null, null, function1114, null, null, L82.A01(14), L82.A01(15), function1113, null, null, null, NPT.A01(20), NPT.A01(21), null, null, null, null, 1.0f, true, z113, true, false, false);
                        } else {
                            gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, note2, (NotePromptResponse) null, this.A03, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, true, false, true, false);
                        }
                    } else {
                        gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, note2, (NotePromptResponse) null, this.A03, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, true, false, true, false);
                    }
                    arrayListA0z2.add(gbm);
                }
                arrayListA0z.add(new 2IP(r611, (1S9) null, (1S9) null, (2JS) null, r612, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                function1 = this.A0M;
                if (function1 != null) {
                    list3 = note.A0R;
                    csz.A0q(map, 1);
                    if (list3 != null) {
                        it3 = list3.iterator();
                        while (it3.hasNext()) {
                            statusElementModelA0X = AbstractC1600L6t.A0X(it3);
                            if (statusElementModelA0X instanceof StatusElementModel$StatusAudioElementModel) {
                                StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel5 = (StatusElementModel$StatusAudioElementModel) statusElementModelA0X;
                                statusAudioAssetStatus = statusElementModel$StatusAudioElementModel5.A00;
                                statusAudioAssetStatus2 = StatusAudioAssetStatus.FAILED;
                                if (statusAudioAssetStatus != statusAudioAssetStatus2) {
                                }
                                csz.A0q(function1, 0);
                                C2681Lgr c2681Lgr5 = new C2681Lgr();
                                c2681Lgr5.A01 = function1;
                                c2681Lgr5.A00 = function2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c2681Lgr5);
                                break;
                            }
                        }
                    }
                }
                GDF gdf5 = this.A03;
                Long lValueOf5 = Long.valueOf(note.A04);
                Function0 function1115 = this.A0I;
                Function0 function1116 = this.A0H;
                Function0 function1117 = this.A0K;
                if (qm2 != null) {
                    num = qm2.A01;
                } else {
                    num = null;
                }
                csz.A0f(gdf5);
                csz.A0k(function1116);
                csz.A0l(function1117);
                C3567LvA c3567LvA5 = new C3567LvA();
                c3567LvA5.A00 = fbUserSession;
                c3567LvA5.A06 = list;
                c3567LvA5.A02 = gdf5;
                c3567LvA5.A01 = note;
                c3567LvA5.A04 = lValueOf5;
                c3567LvA5.A08 = function1115;
                c3567LvA5.A07 = function1116;
                c3567LvA5.A09 = function1117;
                c3567LvA5.A0A = z;
                c3567LvA5.A05 = str2;
                c3567LvA5.A03 = num;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3567LvA5);
                return new 2IP(r77, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            list = this.A0F;
            str = this.A0E;
            str2 = str;
            r84.A09(554401724, 0);
            C1664L9f.A04(r84, qm2, this, new Object[]{qm2}, 26);
            20X r25 = Fv3.A0R(r84);
            1Rt r11 = 20Y.A0c(r25, false);
            Float fValueOf6 = Float.valueOf(1.0f);
            1Rt r78 = 2QR.A07(2QL.A0Q(r11, (1S9) null, fValueOf6, (Float) null, (Float) null), L8W.A03(this, 148), 0.0f, 0.0f);
            arrayListA0z = 001.A0z();
            migColorScheme = this.A01;
            fbUserSession = this.A00;
            Long l6 = note.A0E;
            MontageBucketPreview montageBucketPreview11 = this.A0D;
            Function0 function1118 = this.A0G;
            if (z) {
                Yoq yoq6 = MVD.A00;
                if (qm2 != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
            } else {
                z2 = true;
            }
            function0 = this.A0L;
            Function1 function1119 = this.A0N;
            boolean z114 = this.A0Q;
            MontageBucketPreview montageBucketPreview12 = this.A0C;
            L8W l8wA014 = L8W.A03(this, 149);
            18m.A0r(1, migColorScheme, user, fbUserSession);
            csz.A0i(function1118);
            C3630LwC c3630LwC6 = new C3630LwC();
            c3630LwC6.A03 = migColorScheme;
            c3630LwC6.A04 = user;
            c3630LwC6.A00 = fbUserSession;
            c3630LwC6.A05 = l6;
            c3630LwC6.A02 = montageBucketPreview11;
            c3630LwC6.A09 = function1118;
            c3630LwC6.A0G = z2;
            c3630LwC6.A0B = null;
            c3630LwC6.A0C = function0;
            c3630LwC6.A0E = function1119;
            c3630LwC6.A0A = null;
            c3630LwC6.A0F = false;
            c3630LwC6.A07 = null;
            c3630LwC6.A08 = null;
            c3630LwC6.A06 = null;
            c3630LwC6.A0H = false;
            c3630LwC6.A01 = montageBucketPreview12;
            c3630LwC6.A0I = z114;
            c3630LwC6.A0D = l8wA014;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3630LwC6);
            1Rt r613 = 2QL.A0Q(r25, (1S9) null, fValueOf6, (Float) null, (Float) null);
            2JS r614 = 2JS.A04;
            arrayListA0z2 = 001.A0z();
            if (c2447LcE != null) {
                String str9 = c2426LbnBXI.A03;
                if (function0 != null) {
                }
                boolean z115 = this.A0B;
                boolean z116 = this.A0P;
                C5326MmW c5326MmW11 = this.A04;
                L7H l7hA012 = L7H.A02(this, 38);
                L7H l7hA013 = L7H.A02(this, 39);
                L8W l8wA015 = L8W.A03(this, 151);
                L7B l7bA011 = L7B.A06(99);
                C3170Lok c3170Lok6 = new C3170Lok();
                c3170Lok6.A01 = fbUserSession;
                c3170Lok6.A04 = c2447LcE;
                c3170Lok6.A02 = migColorScheme;
                c3170Lok6.A05 = str9;
                c3170Lok6.A0C = l7hA012;
                c3170Lok6.A0A = l7hA013;
                c3170Lok6.A0B = null;
                c3170Lok6.A08 = l8wA04;
                c3170Lok6.A09 = l8wA015;
                c3170Lok6.A0D = z115;
                c3170Lok6.A00 = 1.0f;
                c3170Lok6.A0E = z116;
                c3170Lok6.A03 = c5326MmW11;
                c3170Lok6.A06 = null;
                c3170Lok6.A07 = l7bA011;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3170Lok6);
            } else {
                note2 = this.A02;
                list2 = note2.A0R;
                if (list2 != null) {
                    arrayListA0z3 = 001.A0z();
                    it = list2.iterator();
                    while (it.hasNext()) {
                        AbstractC1604L6x.A1X(arrayListA0z3, it);
                    }
                    arrayListA0z4 = 001.A0z();
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        7Bt.A1U(arrayListA0z4, it2);
                    }
                    if (list2.isEmpty()) {
                        z3 = note2.A0W;
                        qJaA01 = note2.A0Q;
                        if (z3) {
                            if (qJaA01 == null) {
                                qJaA01 = QJa.A00;
                            }
                        } else if (qJaA01 == null) {
                            qJaA01 = StatusColorPalette.A01(fbUserSession, (aaE) null, arrayListA0z4, arrayListA0z3, false);
                        }
                        Context context6 = r84.A0D.A0B;
                        fA00 = ((((7Bs.A0D(context6).heightPixels / 18m.A00(context6)) * 0.6f) - 24.0f) - 52.0f) - 102.0f;
                        if (fA00 < 0.0f) {
                            fA00 = 0.0f;
                        }
                        C2518LdT c2518LdT6 = new C2518LdT(null, null, null, Float.valueOf(fA00), Long.valueOf(note2.A05), arrayListA0z3, arrayListA0z4, qJaA01, 50, false, true, false, false, false, false, false, true, false);
                        boolean z117 = this.A0B;
                        User user7 = this.A05;
                        Function1 function11110 = this.A08;
                        Function0 function11111 = this.A06;
                        C5326MmW c5326MmW12 = this.A04;
                        4NT r39 = 4NS.A0N();
                        gbm = new C3620Lw1(fbUserSession, migColorScheme, c2518LdT6, c5326MmW12, user7, null, null, r39, r39, L7B.A06(37), L7B.A06(38), null, null, null, null, function11111, null, null, L82.A01(14), L82.A01(15), function11110, null, null, null, NPT.A01(20), NPT.A01(21), null, null, null, null, 1.0f, true, z117, true, false, false);
                    } else {
                        gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, note2, (NotePromptResponse) null, this.A03, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, true, false, true, false);
                    }
                } else {
                    gbm = new Gbm((LifecycleCoroutineScope) null, fbUserSession, (1i4) null, (1Rt) null, migColorScheme, note2, (NotePromptResponse) null, this.A03, (InterfaceC6737NTf) null, (Integer) null, (Function0) null, (Function0) null, (Function0) null, Integer.MAX_VALUE, true, false, true, false);
                }
                arrayListA0z2.add(gbm);
            }
            arrayListA0z.add(new 2IP(r613, (1S9) null, (1S9) null, (2JS) null, r614, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            function1 = this.A0M;
            if (function1 != null) {
                list3 = note.A0R;
                csz.A0q(map, 1);
                if (list3 != null) {
                    it3 = list3.iterator();
                    while (it3.hasNext()) {
                        statusElementModelA0X = AbstractC1600L6t.A0X(it3);
                        if (statusElementModelA0X instanceof StatusElementModel$StatusAudioElementModel) {
                            StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel6 = (StatusElementModel$StatusAudioElementModel) statusElementModelA0X;
                            statusAudioAssetStatus = statusElementModel$StatusAudioElementModel6.A00;
                            statusAudioAssetStatus2 = StatusAudioAssetStatus.FAILED;
                            if (statusAudioAssetStatus != statusAudioAssetStatus2) {
                            }
                            csz.A0q(function1, 0);
                            C2681Lgr c2681Lgr6 = new C2681Lgr();
                            c2681Lgr6.A01 = function1;
                            c2681Lgr6.A00 = function2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c2681Lgr6);
                            break;
                        }
                    }
                }
            }
            GDF gdf6 = this.A03;
            Long lValueOf6 = Long.valueOf(note.A04);
            Function0 function11112 = this.A0I;
            Function0 function11113 = this.A0H;
            Function0 function11114 = this.A0K;
            if (qm2 != null) {
                num = qm2.A01;
            } else {
                num = null;
            }
            csz.A0f(gdf6);
            csz.A0k(function11113);
            csz.A0l(function11114);
            C3567LvA c3567LvA6 = new C3567LvA();
            c3567LvA6.A00 = fbUserSession;
            c3567LvA6.A06 = list;
            c3567LvA6.A02 = gdf6;
            c3567LvA6.A01 = note;
            c3567LvA6.A04 = lValueOf6;
            c3567LvA6.A08 = function11112;
            c3567LvA6.A07 = function11113;
            c3567LvA6.A09 = function11114;
            c3567LvA6.A0A = z;
            c3567LvA6.A05 = str2;
            c3567LvA6.A03 = num;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3567LvA6);
            return new 2IP(r78, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r84.A07();
            throw th;
        }
    }
}
