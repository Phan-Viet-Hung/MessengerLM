package com.facebook.fds.attributeselector;

import X.001;
import X.0Up;
import X.18k;
import X.18m;
import X.1Jx;
import X.1Rt;
import X.1S9;
import X.2Gk;
import X.2H1;
import X.2Jv;
import X.2QL;
import X.4MH;
import X.4zV;
import X.5O7;
import X.65P;
import X.66C;
import X.7Bs;
import X.ANS;
import X.AU3;
import X.AU4;
import X.AbstractC1600L6t;
import X.AbstractC3495Ltz;
import X.C1836LHj;
import X.Dhq;
import X.EnumC4104MBy;
import X.Fv3;
import X.Fv6;
import X.HqD;
import X.MAH;
import X.MAL;
import X.MAM;
import X.MAV;
import X.MBE;
import X.MDS;
import X.MIB;
import X.MIC;
import X.MM5;
import X.NQJ;
import X.NQK;
import X.csz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSAttributeSelectorHScroll extends AbstractC3495Ltz {
    public final String accessibilityName;
    public final boolean actionsSticky;
    public final C1836LHj fdsStyle;
    public final MAM itemShape;
    public final MIC itemSize;
    public final List items;
    public final MIB leadingAction;
    public final MAL parentContentType;
    public final Integer selectedItemIndex;
    public final MIB trailingAction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FDSAttributeSelectorHScroll(List list, MIC mic, String str, Integer num, MAL mal, MAM mam, MIB mib, MIB mib2, boolean z, C1836LHj c1836LHj) {
        super("FDSAttributeSelectorHScroll");
        HqD.A1P(list, mic, str, mal);
        csz.A0i(mam);
        this.items = list;
        this.itemSize = mic;
        this.accessibilityName = str;
        this.selectedItemIndex = num;
        this.parentContentType = mal;
        this.itemShape = mam;
        this.leadingAction = mib;
        this.trailingAction = mib2;
        this.actionsSticky = z;
        this.fdsStyle = c1836LHj;
    }

    /* JADX INFO: renamed from: buildStickyAction-LSOct7c, reason: not valid java name */
    private final 1Jx m288buildStickyActionLSOct7c(65P r9, MIB mib, boolean z, long j, 4zV r14) {
        1S9 r4;
        long jA07;
        1S9 r0;
        1S9 r1;
        1Rt r7 = AbstractC1600L6t.A0S();
        1S9 r2 = null;
        if (z) {
            jA07 = ANS.A07();
            r4 = 1S9.A06(jA07);
            r0 = null;
        } else {
            r4 = null;
            jA07 = ANS.A07();
            r0 = 1S9.A06(jA07);
        }
        1Rt r3 = 2QL.A0O(r7, r4, 1S9.A06(jA07), r0, 1S9.A06(jA07));
        if (z) {
            r1 = 1S9.A06(j);
        } else {
            r1 = null;
            r2 = 1S9.A06(j);
        }
        2Jv.A00(r14, 2H1.A0h(r3, r1, r2));
        throw 001.A0U("getIcon");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final EnumC4104MBy getContainedIconColor(MAL mal) throws 0Up {
        int iOrdinal = mal.ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            return EnumC4104MBy.DEFAULT;
        }
        if (iOrdinal == 1) {
            return EnumC4104MBy.MEDIA_OVERLAY;
        }
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final MDS getContainedIconSize(MIC mic) throws 0Up {
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final NQK getContentType(NQJ nqj) throws 0Up {
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final MBE getItemParentContentType(MAL mal) throws 0Up {
        int iOrdinal = mal.ordinal();
        if (iOrdinal == 0) {
            return MBE.ON_SURFACE;
        }
        if (iOrdinal == 2) {
            return MBE.ON_MEDIA;
        }
        if (iOrdinal == 1) {
            return MBE.ON_COLOR;
        }
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final MAV getShape(MAM mam) throws 0Up {
        int iOrdinal = mam.ordinal();
        if (iOrdinal == 0) {
            return MAV.ROUND;
        }
        if (iOrdinal == 1) {
            return MAV.SQUARE;
        }
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final MAH getSize(MIC mic) throws 0Up {
        throw 18k.A1A();
    }

    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r7, MM5 mm5) {
        boolean zA1Q = 18m.A1Q(r7, mm5);
        int iA08 = mm5.A00().A08(4MH.A0J);
        1Rt r2 = 2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        if (iA08 > 0) {
            AU4 au4 = AU3.A00;
            r2 = Fv6.A0U(r2, Fv3.A04(iA08));
        }
        C1836LHj c1836LHj = this.fdsStyle;
        r2.A00(c1836LHj != null ? c1836LHj.A01 : null);
        this.items.size();
        List list = this.items;
        new ArrayList(Dhq.A0N(list));
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next();
            throw 001.A0U("getLabel");
        }
        r7.A09(117214774, 0);
        try {
            5O7 r1 = 66C.A00(r7);
            r7.A07();
            5O7.A00(r1, 0);
            5O7.A00(r1, zA1Q ? 1 : 0);
            5O7.A00(r1, 2);
            r7.A09(117214775, 0);
            throw 18k.A1A();
        } catch (Throwable th) {
            r7.A07();
            throw th;
        }
    }

    public /* synthetic */ FDSAttributeSelectorHScroll(List list, MIC mic, String str, Integer num, MAL mal, MAM mam, MIB mib, MIB mib2, boolean z, C1836LHj c1836LHj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, mic, str, (i & 8) != 0 ? null : num, (i & 16) != 0 ? MAL.ON_SURFACE : mal, (i & 32) != 0 ? MAM.ROUND : mam, (i & 64) != 0 ? null : mib, (i & 128) != 0 ? null : mib2, (i & 256) != 0 ? false : z, (i & 512) != 0 ? null : c1836LHj);
    }
}
