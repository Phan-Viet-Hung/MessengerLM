package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementType;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: X.LdT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2518LdT extends DataClassSuper {
    public final int A00;
    public final aaE A01;
    public final StatusElementModel A02;
    public final StatusElementType A03;
    public final Float A04;
    public final Long A05;
    public final List A06;
    public final List A07;
    public final List A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    public C2518LdT(aaE aae, StatusElementModel statusElementModel, StatusElementType statusElementType, Float f, Long l, List list, List list2, List list3, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        csz.A0n(list);
        csz.A0f(list3);
        this.A07 = list;
        this.A08 = list2;
        this.A06 = list3;
        this.A03 = statusElementType;
        this.A02 = statusElementModel;
        this.A0A = z;
        this.A0B = z2;
        this.A0E = z3;
        this.A0G = z4;
        this.A0F = z5;
        this.A0D = z6;
        this.A0H = z7;
        this.A0C = z8;
        this.A00 = i;
        this.A01 = aae;
        this.A05 = l;
        this.A04 = f;
        this.A09 = z9;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2518LdT) {
                C2518LdT c2518LdT = (C2518LdT) obj;
                if (!csz.areEqual(this.A07, c2518LdT.A07) || !csz.areEqual(this.A08, c2518LdT.A08) || !csz.areEqual(this.A06, c2518LdT.A06) || this.A03 != c2518LdT.A03 || !csz.areEqual(this.A02, c2518LdT.A02) || this.A0A != c2518LdT.A0A || this.A0B != c2518LdT.A0B || this.A0E != c2518LdT.A0E || this.A0G != c2518LdT.A0G || this.A0F != c2518LdT.A0F || this.A0D != c2518LdT.A0D || this.A0H != c2518LdT.A0H || this.A0C != c2518LdT.A0C || this.A00 != c2518LdT.A00 || this.A01 != c2518LdT.A01 || !csz.areEqual(this.A05, c2518LdT.A05) || !csz.areEqual(this.A04, c2518LdT.A04) || this.A09 != c2518LdT.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A09, (((((((2n6.A03(this.A0C, 2n6.A03(this.A0H, 2n6.A03(this.A0D, 2n6.A03(this.A0F, 2n6.A03(this.A0G, 2n6.A03(this.A0E, 2n6.A03(this.A0B, 2n6.A03(this.A0A, (((002.A05(this.A06, 002.A05(this.A08, 18k.A07(this.A07))) + 002.A04(this.A03)) * 31) + 002.A04(this.A02)) * 31)))))))) + this.A00) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A05)) * 31) + 18l.A04(this.A04)) * 31);
    }

    public String toString() {
        List list = this.A07;
        List list2 = this.A08;
        List list3 = this.A06;
        StatusElementType statusElementType = this.A03;
        StatusElementModel statusElementModel = this.A02;
        boolean z = this.A0A;
        boolean z2 = this.A0B;
        boolean z3 = this.A0E;
        boolean z4 = this.A0G;
        boolean z5 = this.A0F;
        boolean z6 = this.A0D;
        boolean z7 = this.A0H;
        boolean z8 = this.A0C;
        int i = this.A00;
        aaE aae = this.A01;
        Long l = this.A05;
        Float f = this.A04;
        boolean z9 = this.A09;
        StringBuilder sbA0t = 001.A0t(list, "StatusBubbleUiModel(elements=");
        sbA0t.append(", emojis=");
        sbA0t.append(list2);
        sbA0t.append(", colors=");
        sbA0t.append(list3);
        sbA0t.append(", activeStatusElementType=");
        sbA0t.append(statusElementType);
        sbA0t.append(", activeStatusElement=");
        sbA0t.append(statusElementModel);
        sbA0t.append(", isComposer=");
        sbA0t.append(z);
        sbA0t.append(", isCreationDefaultState=");
        sbA0t.append(z2);
        sbA0t.append(", showRemoveButton=");
        sbA0t.append(z3);
        sbA0t.append(", useRedesignedActivityBubble=");
        sbA0t.append(z4);
        sbA0t.append(", useFbDesign=");
        sbA0t.append(z5);
        sbA0t.append(", showPersistentEmojiPlaceholders=");
        sbA0t.append(z6);
        sbA0t.append(", useStaticHeight=");
        sbA0t.append(z7);
        sbA0t.append(", shouldMakeMentionsClickable=");
        sbA0t.append(z8);
        sbA0t.append(", brightnessPercentage=");
        sbA0t.append(i);
        sbA0t.append(", defaultActivityColor=");
        sbA0t.append(aae);
        sbA0t.append(", statusId=");
        sbA0t.append(l);
        sbA0t.append(", maxContainerHeightDp=");
        sbA0t.append(f);
        return 7Bt.A0w(", expandSideBubbles=", sbA0t, z9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2518LdT() {
        0V3[] r0 = StatusElementModel.StatusActivityElementModel.A0B;
        List listSingletonList = Collections.singletonList(new StatusElementModel.StatusActivityElementModel((StatusElementType) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, 18l.A0f(), (List) null, false, false));
        QJa qJa = QJa.A00;
        this(null, null, null, null, null, listSingletonList, qJa, qJa, 50, false, true, false, false, false, false, false, true, false);
    }
}
