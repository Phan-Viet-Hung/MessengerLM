package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.18k;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MemoryDisclosure extends DataClassSuper {

    @SerializedName("disclosure_text")
    public final String disclosureText;

    public MemoryDisclosure(String str) {
        this.disclosureText = str;
    }

    public static /* synthetic */ MemoryDisclosure copy$default(MemoryDisclosure memoryDisclosure, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memoryDisclosure.disclosureText;
        }
        return new MemoryDisclosure(str);
    }

    public final String component1() {
        return this.disclosureText;
    }

    public final MemoryDisclosure copy(String str) {
        return new MemoryDisclosure(str);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MemoryDisclosure) && csz.areEqual(this.disclosureText, ((MemoryDisclosure) obj).disclosureText));
    }

    public final String getDisclosureText() {
        return this.disclosureText;
    }

    public int hashCode() {
        String str = this.disclosureText;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return 18k.A0x("MemoryDisclosure(disclosureText=", this.disclosureText);
    }
}
