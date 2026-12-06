package X;

import android.os.Bundle;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LdV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2520LdV extends DataClassSuper {
    public final 2lG A00;
    public final 8eU A01;
    public final MsgrNoteEntryPoint A02;
    public final String A03;

    public C2520LdV(2lG r1, 8eU r2, MsgrNoteEntryPoint msgrNoteEntryPoint, String str) {
        this.A02 = msgrNoteEntryPoint;
        this.A01 = r2;
        this.A00 = r1;
        this.A03 = str;
    }

    public static final C2520LdV A00(Bundle bundle) {
        Enum r5;
        Enum r2;
        if (bundle != null) {
            String string = bundle.getString("status_entry_point");
            if (string != null) {
                for (Enum r6 : MsgrNoteEntryPoint.values()) {
                    if (AbstractC1601L6u.A1a(r6, string)) {
                        String string2 = bundle.getString("status_original_entry_point");
                        if (string2 == null) {
                            r5 = null;
                            break;
                        }
                        Enum[] enumArrValues = 8eU.values();
                        int length = enumArrValues.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                r5 = null;
                                break;
                            }
                            r5 = enumArrValues[i];
                            if (AbstractC1601L6u.A1a(r5, string2)) {
                                break;
                            }
                            i++;
                        }
                        String string3 = bundle.getString("status_button_entry_point");
                        if (string3 != null) {
                            Enum[] enumArrValues2 = 2lG.values();
                            int length2 = enumArrValues2.length;
                            for (int i2 = 0; i2 < length2; i2++) {
                                r2 = enumArrValues2[i2];
                                if (!AbstractC1601L6u.A1a(r2, string3)) {
                                }
                            }
                            r2 = null;
                        } else {
                            r2 = null;
                        }
                        return new C2520LdV(r2, r5, r6, bundle.getString("status_creation_entry_point"));
                    }
                }
            }
        }
        return null;
    }

    public final void A01(Bundle bundle) {
        bundle.putString("status_entry_point", this.A02.name());
        8eU r0 = this.A01;
        bundle.putString("status_original_entry_point", r0 != null ? r0.name() : null);
        2lG r1 = this.A00;
        bundle.putString("status_button_entry_point", r1 != null ? r1.name() : null);
        bundle.putString("status_creation_entry_point", this.A03);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2520LdV) {
                C2520LdV c2520LdV = (C2520LdV) obj;
                if (this.A02 != c2520LdV.A02 || this.A01 != c2520LdV.A01 || this.A00 != c2520LdV.A00 || !csz.areEqual(this.A03, c2520LdV.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((18k.A07(this.A02) + 002.A04(this.A01)) * 31) + 002.A04(this.A00)) * 31) + 4HW.A07(this.A03);
    }

    public String toString() {
        MsgrNoteEntryPoint msgrNoteEntryPoint = this.A02;
        8eU r4 = this.A01;
        2lG r3 = this.A00;
        String str = this.A03;
        StringBuilder sbA0t = 001.A0t(msgrNoteEntryPoint, "StatusEntryPoint(entrypoint=");
        sbA0t.append(", originalEntrypoint=");
        sbA0t.append(r4);
        sbA0t.append(", actionContextButtonEntrypoint=");
        sbA0t.append(r3);
        return 4HX.A0l(", creationEntryPoint=", str, sbA0t);
    }
}
