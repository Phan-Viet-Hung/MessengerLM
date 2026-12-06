package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQH {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public Integer A0F;
    public String A0G;
    public java.util.Map A0H;
    public Function0 A0I;
    public Function1 A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQH) {
                MQH mqh = (MQH) obj;
                if (this.A0N != mqh.A0N || this.A0A != mqh.A0A || this.A0B != mqh.A0B || this.A0O != mqh.A0O || !csz.areEqual(this.A0F, mqh.A0F) || this.A0D != mqh.A0D || this.A0E != mqh.A0E || !csz.areEqual(this.A0H, mqh.A0H) || this.A0L != mqh.A0L || this.A0S != mqh.A0S || this.A0P != mqh.A0P || this.A0Q != mqh.A0Q || !csz.areEqual(this.A0I, mqh.A0I) || this.A0M != mqh.A0M || Float.compare(this.A01, mqh.A01) != 0 || Float.compare(this.A00, mqh.A00) != 0 || Float.compare(this.A02, mqh.A02) != 0 || this.A08 != mqh.A08 || this.A09 != mqh.A09 || this.A0C != mqh.A0C || Float.compare(this.A03, mqh.A03) != 0 || this.A04 != mqh.A04 || this.A06 != mqh.A06 || this.A07 != mqh.A07 || this.A05 != mqh.A05 || this.A0K != mqh.A0K || !csz.A11() || !csz.areEqual(this.A0J, mqh.A0J) || !csz.areEqual(this.A0G, mqh.A0G) || this.A0R != mqh.A0R) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0R, (AbstractC1600L6t.A06(AbstractC1600L6t.A06(2n6.A03(this.A0K, AbstractC1600L6t.A06((((((18o.A01((((((18o.A01(18o.A01(18o.A01(2n6.A03(this.A0M, 002.A05(this.A0I, 2n6.A03(this.A0Q, 2n6.A03(this.A0P, 2n6.A03(this.A0S, 2n6.A03(this.A0L, (((((((2n6.A03(this.A0O, (((4HW.A0A(this.A0N) + this.A0A) * 31) + this.A0B) * 31) + 002.A04(this.A0F)) * 31) + this.A0D) * 31) + this.A0E) * 31) + 002.A04(this.A0H)) * 31)))))) * 31, this.A01), this.A00), this.A02) + this.A08) * 31) + this.A09) * 31) + this.A0C) * 31, this.A03) + this.A04) * 31) + this.A06) * 31) + this.A07) * 31, this.A05) * 31) * 31, 002.A04(this.A0J)), 2n6.A00()) + 4HW.A07(this.A0G)) * 31);
    }

    public String toString() {
        boolean z = this.A0N;
        int i = this.A0A;
        int i2 = this.A0B;
        boolean z2 = this.A0O;
        Integer num = this.A0F;
        int i3 = this.A0D;
        int i4 = this.A0E;
        java.util.Map map = this.A0H;
        boolean z3 = this.A0L;
        boolean z4 = this.A0S;
        boolean z5 = this.A0P;
        boolean z6 = this.A0Q;
        Function0 function0 = this.A0I;
        boolean z7 = this.A0M;
        float f = this.A01;
        float f2 = this.A00;
        float f3 = this.A02;
        int i5 = this.A08;
        int i6 = this.A09;
        int i7 = this.A0C;
        float f4 = this.A03;
        int i8 = this.A04;
        int i9 = this.A06;
        int i10 = this.A07;
        int i11 = this.A05;
        boolean z8 = this.A0K;
        Function1 function1 = this.A0J;
        String str = this.A0G;
        boolean z9 = this.A0R;
        StringBuilder sbA0u = 18l.A0u("MetaAIRichResponseMapViewConfig(isDarkMode=", z);
        sbA0u.append(", mapMarkerColor=");
        sbA0u.append(i);
        sbA0u.append(", mapMarkerTextColor=");
        sbA0u.append(i2);
        sbA0u.append(", isInteractableMap=");
        sbA0u.append(z2);
        sbA0u.append(", selectedMarkerIndex=");
        sbA0u.append(num);
        sbA0u.append(", selectedMarkerColor=");
        sbA0u.append(i3);
        sbA0u.append(", selectedMarkerTextColor=");
        sbA0u.append(i4);
        sbA0u.append(", mapPlaceIdToImageUrl=");
        sbA0u.append(map);
        sbA0u.append(", expectsImageMarkers=");
        sbA0u.append(z3);
        sbA0u.append(", useDotMarkers=");
        sbA0u.append(z4);
        sbA0u.append(", isMarkerAnimationEnabled=");
        sbA0u.append(z5);
        sbA0u.append(", showMarkerLabels=");
        sbA0u.append(z6);
        sbA0u.append(", pricePillMarkersEnabled=");
        sbA0u.append(function0);
        sbA0u.append(", hideMarkerLabelsForPills=");
        sbA0u.append(z7);
        sbA0u.append(", labelHaloColor=");
        sbA0u.append(0);
        sbA0u.append(", labelHaloWidth=");
        sbA0u.append(f);
        sbA0u.append(", labelHaloBlur=");
        sbA0u.append(f2);
        sbA0u.append(", labelOffset=");
        sbA0u.append(f3);
        sbA0u.append(", imageMarkerPlaceholderBgColor=");
        sbA0u.append(i5);
        sbA0u.append(", imageMarkerPlaceholderIconColor=");
        sbA0u.append(i6);
        sbA0u.append(", markerShadowAlpha=");
        sbA0u.append(i7);
        sbA0u.append(", markerShadowBlurRadius=");
        sbA0u.append(f4);
        sbA0u.append(", attributionGravity=");
        sbA0u.append(i8);
        sbA0u.append(", attributionMarginStartDp=");
        sbA0u.append(i9);
        sbA0u.append(", attributionMarginTopDp=");
        sbA0u.append(i10);
        sbA0u.append(", attributionMarginEndDp=");
        sbA0u.append(i11);
        sbA0u.append(", attributionTintColor=");
        sbA0u.append(0);
        sbA0u.append(", attributionSizeDp=");
        sbA0u.append(0);
        sbA0u.append(", attributionEnabled=");
        sbA0u.append(z8);
        sbA0u.append(", onAttributionDialogReady=");
        sbA0u.append((Object) null);
        sbA0u.append(", onResourceLoadEvent=");
        sbA0u.append(function1);
        sbA0u.append(", initialZoomLevel=");
        sbA0u.append((Object) null);
        sbA0u.append(", fitCameraToPlaces=");
        sbA0u.append(false);
        sbA0u.append(", radiusCircle=");
        sbA0u.append((Object) null);
        sbA0u.append(", polylineEncodedString=");
        sbA0u.append(str);
        return 7Bt.A0w(", showMarkers=", sbA0u, z9);
    }
}
