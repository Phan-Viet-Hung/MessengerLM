package com.facebook.messaging.wellbeing.ixt.model;

import X.2nh;
import X.SeK;
import X.csz;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
public final class MessengerIXTDefaultInputType implements SeK {
    public final String A00;
    public final String A01;
    public final String A02;

    public MessengerIXTDefaultInputType(String str, String str2, String str3) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
    }

    public String B0V() {
        return "com.bloks.www.msg.ixt.triggers.default";
    }

    public String BMN() {
        return null;
    }

    public String Cxo() {
        return null;
    }

    public String DM1() {
        return this.A01;
    }

    public String DM4() {
        return this.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerIXTDefaultInputType) {
                MessengerIXTDefaultInputType messengerIXTDefaultInputType = (MessengerIXTDefaultInputType) obj;
                if (!csz.A11() || !csz.areEqual(this.A00, messengerIXTDefaultInputType.A00) || !csz.areEqual(this.A01, messengerIXTDefaultInputType.A01) || !csz.areEqual(this.A02, messengerIXTDefaultInputType.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2nh.A04(this.A02, 2nh.A04(this.A01, 2nh.A04(this.A00, 2nh.A03("com.bloks.www.msg.ixt.triggers.default") * 31) * 31));
    }
}
