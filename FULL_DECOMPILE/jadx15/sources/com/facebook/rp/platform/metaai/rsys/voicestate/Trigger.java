package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.18k;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Trigger extends DataClassSuper {

    @SerializedName("event")
    public final String event;

    public Trigger(String str) {
        this.event = str;
    }

    public static /* synthetic */ Trigger copy$default(Trigger trigger, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = trigger.event;
        }
        return new Trigger(str);
    }

    public final String component1() {
        return this.event;
    }

    public final Trigger copy(String str) {
        return new Trigger(str);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof Trigger) && csz.areEqual(this.event, ((Trigger) obj).event));
    }

    public final String getEvent() {
        return this.event;
    }

    public int hashCode() {
        String str = this.event;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return 18k.A0x("Trigger(event=", this.event);
    }

    public /* synthetic */ Trigger(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public Trigger() {
        this(null);
    }
}
