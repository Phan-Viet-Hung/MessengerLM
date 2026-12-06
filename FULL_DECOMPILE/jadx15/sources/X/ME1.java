package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 X.ME1[], still in use, count: 1, list:
  (r0v1 X.ME1[]) from 0x0108: INVOKE (r1v2 X.39G) = (r0v1 X.ME1[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G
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
public final class ME1 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0(2132028008, "AWAITING_PAYMENT", "Default"),
    A03(2132028018, "PAID", "Default"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2(2132028016, "NEEDS_SHIPPING", "Default"),
    A04(2132028020, "SHIPPED", "Default"),
    /* JADX INFO: Fake field, exist only in values array */
    EF68(2132028009, "CASH_ON_DELIVERY", "Default"),
    /* JADX INFO: Fake field, exist only in values array */
    EF82(2132028010, "COMPLETED", "Default"),
    /* JADX INFO: Fake field, exist only in values array */
    EF97(2132028014, "HOME_TOUR_SCHEDULED", "Rentals"),
    /* JADX INFO: Fake field, exist only in values array */
    EF110(2132028013, "HOME_TOUR_COMPLETED", "Rentals"),
    /* JADX INFO: Fake field, exist only in values array */
    EF128(2132028022, "TEST_DRIVE_SCHEDULED", "Vehicles"),
    /* JADX INFO: Fake field, exist only in values array */
    EF143(2132028021, "TEST_DRIVE_COMPLETED", "Vehicles"),
    /* JADX INFO: Fake field, exist only in values array */
    EF161(2132028007, "APPLICATION_RECEIVED", "Rentals"),
    /* JADX INFO: Fake field, exist only in values array */
    EF177(2132028011, "DEPOSIT_RECEIVED", "Rentals"),
    /* JADX INFO: Fake field, exist only in values array */
    EF193(2132028015, "LEASE_SIGNED", "Rentals"),
    /* JADX INFO: Fake field, exist only in values array */
    EF209(2132028017, "NOT_PURSUING", "Rentals"),
    /* JADX INFO: Fake field, exist only in values array */
    EF223(2132028017, "NOT_PURSUING", "Vehicles"),
    /* JADX INFO: Fake field, exist only in values array */
    EF237(2132028012, "FOLLOW_UP_SCHEDULED", "Vehicles"),
    /* JADX INFO: Fake field, exist only in values array */
    EF255(2132028019, "SALE_PENDING", "Vehicles");

    public static final java.util.Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public final String labelCategory;
    public final String labelType;
    public final int statusLabelId;

    static {
        39G<ME1> r1 = 39G.A00(me1Arr);
        A01 = r1;
        A00 = 001.A12();
        for (ME1 me1 : r1) {
            A00.put(me1.labelType, me1);
        }
    }

    public ME1(int i, String str, String str2) {
        super(str, i);
        this.statusLabelId = i;
        this.labelType = str;
        this.labelCategory = str2;
    }

    public static ME1 valueOf(String str) {
        return (ME1) Enum.valueOf(ME1.class, str);
    }

    public static ME1[] values() {
        return (ME1[]) A02.clone();
    }
}
