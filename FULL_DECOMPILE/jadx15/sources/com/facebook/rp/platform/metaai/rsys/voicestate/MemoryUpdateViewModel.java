package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.001;
import X.002;
import X.18l;
import X.18n;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MemoryUpdateViewModel extends DataClassSuper {

    @SerializedName("memory_disclosure")
    public final MemoryDisclosure memoryDisclosure;

    @SerializedName("memory_update")
    public final MemoryUpdate memoryUpdate;

    public MemoryUpdateViewModel(MemoryDisclosure memoryDisclosure, MemoryUpdate memoryUpdate) {
        this.memoryDisclosure = memoryDisclosure;
        this.memoryUpdate = memoryUpdate;
    }

    public static /* synthetic */ MemoryUpdateViewModel copy$default(MemoryUpdateViewModel memoryUpdateViewModel, MemoryDisclosure memoryDisclosure, MemoryUpdate memoryUpdate, int i, Object obj) {
        if ((i & 1) != 0) {
            memoryDisclosure = memoryUpdateViewModel.memoryDisclosure;
        }
        if ((i & 2) != 0) {
            memoryUpdate = memoryUpdateViewModel.memoryUpdate;
        }
        return new MemoryUpdateViewModel(memoryDisclosure, memoryUpdate);
    }

    public final MemoryDisclosure component1() {
        return this.memoryDisclosure;
    }

    public final MemoryUpdate component2() {
        return this.memoryUpdate;
    }

    public final MemoryUpdateViewModel copy(MemoryDisclosure memoryDisclosure, MemoryUpdate memoryUpdate) {
        return new MemoryUpdateViewModel(memoryDisclosure, memoryUpdate);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MemoryUpdateViewModel) {
                MemoryUpdateViewModel memoryUpdateViewModel = (MemoryUpdateViewModel) obj;
                if (!csz.areEqual(this.memoryDisclosure, memoryUpdateViewModel.memoryDisclosure) || !csz.areEqual(this.memoryUpdate, memoryUpdateViewModel.memoryUpdate)) {
                }
            }
            return false;
        }
        return true;
    }

    public final MemoryDisclosure getMemoryDisclosure() {
        return this.memoryDisclosure;
    }

    public final MemoryUpdate getMemoryUpdate() {
        return this.memoryUpdate;
    }

    public int hashCode() {
        return (002.A04(this.memoryDisclosure) * 31) + 18l.A04(this.memoryUpdate);
    }

    public String toString() {
        return 18n.A0U(this.memoryUpdate, ", memoryUpdate=", 001.A0t(this.memoryDisclosure, "MemoryUpdateViewModel(memoryDisclosure="));
    }
}
