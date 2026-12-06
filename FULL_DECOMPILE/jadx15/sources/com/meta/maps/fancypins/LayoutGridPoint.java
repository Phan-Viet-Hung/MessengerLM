package com.meta.maps.fancypins;

import X.39G;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v9 com.meta.maps.fancypins.LayoutGridPoint[], still in use, count: 1, list:
  (r0v9 com.meta.maps.fancypins.LayoutGridPoint[]) from 0x007c: INVOKE (r0v9 com.meta.maps.fancypins.LayoutGridPoint[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LayoutGridPoint {
    TOP_LEFT("topLeft"),
    TOP_CENTER("topCenter"),
    TOP_RIGHT("topRight"),
    CENTER_LEFT("centerLeft"),
    CENTER("center"),
    CENTER_RIGHT("centerRight"),
    BOTTOM_LEFT("bottomLeft"),
    BOTTOM_CENTER("bottomCenter"),
    BOTTOM_RIGHT("bottomRight");

    public static final /* synthetic */ EnumEntries $ENTRIES;
    public final String jsonValue;

    static {
        $ENTRIES = 39G.A00(layoutGridPointArr);
    }

    public LayoutGridPoint(String str) {
        super(str, i);
        this.jsonValue = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LayoutGridPoint valueOf(String str) {
        return (LayoutGridPoint) Enum.valueOf(LayoutGridPoint.class, str);
    }

    public static LayoutGridPoint[] values() {
        return (LayoutGridPoint[]) $VALUES.clone();
    }

    public final String getJsonValue$xplat_maps_sdk_packages_fancypins_fancypins_kotlin() {
        return this.jsonValue;
    }
}
