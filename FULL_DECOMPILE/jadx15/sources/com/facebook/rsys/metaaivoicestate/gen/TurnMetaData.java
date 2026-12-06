package com.facebook.rsys.metaaivoicestate.gen;

import X.001;
import X.002;
import X.18l;
import X.18o;
import X.656;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class TurnMetaData {
    public static 656 CONVERTER = C5556Mro.A00(31);
    public static long sMcfTypeId;
    public final Long endOfUserSpeechNtp;
    public final String integrityFailure;
    public final Boolean isRambleModeCreateIntentDetected;
    public final ArrayList postIds;
    public final Long startOfUserInterruptNtp;
    public final Long startOfUserSpeechNtp;
    public final String turnUuid;

    public TurnMetaData(String str, Long l, Long l2, String str2, Long l3, ArrayList arrayList, Boolean bool) {
        str.getClass();
        this.turnUuid = str;
        this.startOfUserSpeechNtp = l;
        this.endOfUserSpeechNtp = l2;
        this.integrityFailure = str2;
        this.startOfUserInterruptNtp = l3;
        this.postIds = arrayList;
        this.isRambleModeCreateIntentDetected = bool;
    }

    public static native TurnMetaData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TurnMetaData) {
                TurnMetaData turnMetaData = (TurnMetaData) obj;
                if (this.turnUuid.equals(turnMetaData.turnUuid)) {
                    Long l = this.startOfUserSpeechNtp;
                    Long l2 = turnMetaData.startOfUserSpeechNtp;
                    if (l != null ? l.equals(l2) : l2 == null) {
                        Long l3 = this.endOfUserSpeechNtp;
                        Long l4 = turnMetaData.endOfUserSpeechNtp;
                        if (l3 == null) {
                            if (l4 != null) {
                                return false;
                            }
                        } else if (l3.equals(l4)) {
                        }
                        String str = this.integrityFailure;
                        String str2 = turnMetaData.integrityFailure;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                        Long l5 = this.startOfUserInterruptNtp;
                        Long l6 = turnMetaData.startOfUserInterruptNtp;
                        if (l5 == null) {
                            if (l6 != null) {
                                return false;
                            }
                        } else if (l5.equals(l6)) {
                        }
                        ArrayList arrayList = this.postIds;
                        ArrayList arrayList2 = turnMetaData.postIds;
                        if (arrayList == null) {
                            if (arrayList2 != null) {
                                return false;
                            }
                        } else if (arrayList.equals(arrayList2)) {
                        }
                        Boolean bool = this.isRambleModeCreateIntentDetected;
                        Boolean bool2 = turnMetaData.isRambleModeCreateIntentDetected;
                        if (bool == null) {
                            if (bool2 != null) {
                                return false;
                            }
                        } else if (bool.equals(bool2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((ANT.A08(this.turnUuid) + 002.A04(this.startOfUserSpeechNtp)) * 31) + 002.A04(this.endOfUserSpeechNtp)) * 31) + 18o.A03(this.integrityFailure)) * 31) + 002.A04(this.startOfUserInterruptNtp)) * 31) + 002.A04(this.postIds)) * 31) + 18l.A04(this.isRambleModeCreateIntentDetected);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("TurnMetaData{turnUuid=");
        sbA0v.append(this.turnUuid);
        sbA0v.append(",startOfUserSpeechNtp=");
        sbA0v.append(this.startOfUserSpeechNtp);
        sbA0v.append(",endOfUserSpeechNtp=");
        sbA0v.append(this.endOfUserSpeechNtp);
        sbA0v.append(",integrityFailure=");
        sbA0v.append(this.integrityFailure);
        sbA0v.append(",startOfUserInterruptNtp=");
        sbA0v.append(this.startOfUserInterruptNtp);
        sbA0v.append(",postIds=");
        sbA0v.append(this.postIds);
        sbA0v.append(",isRambleModeCreateIntentDetected=");
        return ANT.A0j(this.isRambleModeCreateIntentDetected, sbA0v);
    }
}
